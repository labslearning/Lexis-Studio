package com.example.audio

import android.annotation.SuppressLint
import android.content.Context
import android.content.Intent
import android.media.AudioAttributes
import android.media.AudioFormat
import android.media.AudioRecord
import android.media.AudioTrack
import android.media.MediaRecorder
import android.os.Bundle
import android.speech.RecognitionListener
import android.speech.RecognizerIntent
import android.speech.SpeechRecognizer
import android.speech.tts.TextToSpeech
import android.speech.tts.UtteranceProgressListener
import android.speech.tts.Voice
import android.util.Log
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch
import java.util.Locale
import kotlin.math.PI
import kotlin.math.abs
import kotlin.math.sin
import kotlin.math.sqrt

enum class TtsAccent(val label: String, val shortLabel: String, val tag: String, val locale: Locale) {
    UK_RP("Británico (IELTS)", "UK 🇬🇧", "en-GB", Locale.UK),
    US_GEN("Americano (TOEFL)", "US 🇺🇸", "en-US", Locale.US),
    AU_ACAD("Australiano (IELTS)", "AU 🇦🇺", "en-AU", Locale("en", "AU"))
}

enum class TtsSpeed(val label: String, val rate: Float) {
    PHONETIC("Lento (0.78x)", 0.78f),
    NATURAL("Natural (0.94x)", 0.94f),
    EXAM_FAST("Examen (1.08x)", 1.08f)
}

class ProsodyAndSpeechEngine(
    private val context: Context,
    private val scope: CoroutineScope
) {
    private var tts: TextToSpeech? = null
    private var isTtsReady = false

    private val _selectedAccent = MutableStateFlow(TtsAccent.UK_RP)
    val selectedAccent: StateFlow<TtsAccent> = _selectedAccent.asStateFlow()

    private val _selectedSpeed = MutableStateFlow(TtsSpeed.NATURAL)
    val selectedSpeed: StateFlow<TtsSpeed> = _selectedSpeed.asStateFlow()

    private val _waveformBars = MutableStateFlow(List(32) { 0.12f })
    val waveformBars: StateFlow<List<Float>> = _waveformBars.asStateFlow()

    private val _isRecording = MutableStateFlow(false)
    val isRecording: StateFlow<Boolean> = _isRecording.asStateFlow()

    private val _isSpeaking = MutableStateFlow(false)
    val isSpeaking: StateFlow<Boolean> = _isSpeaking.asStateFlow()

    private val _currentNarratingTag = MutableStateFlow<String?>(null)
    val currentNarratingTag: StateFlow<String?> = _currentNarratingTag.asStateFlow()

    private val _liveTranscript = MutableStateFlow("")
    val liveTranscript: StateFlow<String> = _liveTranscript.asStateFlow()

    private val _isFocusDronePlaying = MutableStateFlow(false)
    val isFocusDronePlaying: StateFlow<Boolean> = _isFocusDronePlaying.asStateFlow()

    private var speechRecognizer: SpeechRecognizer? = null
    private var audioRecordJob: Job? = null
    private var focusDroneJob: Job? = null
    private var speakingAnimJob: Job? = null
    private var bilingualNarrationJob: Job? = null
    private var recordingStartMs: Long = 0L

    init {
        try {
            tts = TextToSpeech(context.applicationContext) { status ->
                if (status == TextToSpeech.SUCCESS) {
                    isTtsReady = true
                    tts?.setOnUtteranceProgressListener(object : UtteranceProgressListener() {
                        override fun onStart(utteranceId: String?) {
                            _isSpeaking.value = true
                        }
                        override fun onDone(utteranceId: String?) {
                            _isSpeaking.value = false
                            if (bilingualNarrationJob?.isActive != true) {
                                _currentNarratingTag.value = null
                            }
                        }
                        @Deprecated("Deprecated in Java")
                        override fun onError(utteranceId: String?) {
                            _isSpeaking.value = false
                            _currentNarratingTag.value = null
                        }
                    })
                    selectBestNeuralVoice(_selectedAccent.value)
                }
            }
        } catch (e: Exception) {
            Log.w("ProsodyEngine", "TTS initialization warning: ${e.message}")
        }
    }

    fun setAccent(accent: TtsAccent) {
        _selectedAccent.value = accent
        selectBestNeuralVoice(accent)
    }

    fun setSpeed(speed: TtsSpeed) {
        _selectedSpeed.value = speed
        applyRateAndPitch()
    }

    private fun selectBestNeuralVoice(accent: TtsAccent) {
        if (!isTtsReady) return
        val engine = tts ?: return
        try {
            engine.language = accent.locale
            val availableVoices = engine.voices?.filter { v ->
                v.locale.language.equals(accent.locale.language, ignoreCase = true) &&
                    (v.locale.country.equals(accent.locale.country, ignoreCase = true) || v.name.contains(accent.tag, ignoreCase = true)) &&
                    !v.isNetworkConnectionRequired
            }.orEmpty()

            // Pick highest quality neural/wavenet local voice available on the Android system
            val bestVoice: Voice? = availableVoices.maxByOrNull { v ->
                var score = v.quality
                val lowerName = v.name.lowercase()
                if (lowerName.contains("neural") || lowerName.contains("wavenet") || lowerName.contains("x-")) {
                    score += 200
                }
                if (lowerName.contains("local")) {
                    score += 100
                }
                if (v.latency <= Voice.LATENCY_NORMAL) {
                    score += 50
                }
                score
            }
            if (bestVoice != null) {
                engine.voice = bestVoice
            }
            applyRateAndPitch()
        } catch (e: Exception) {
            Log.w("ProsodyEngine", "Voice selection fallback: ${e.message}")
            applyRateAndPitch()
        }
    }

    private fun selectSpanishPedagogicalVoice(slow: Boolean = false) {
        if (!isTtsReady) return
        val engine = tts ?: return
        try {
            val esLocale = Locale("es", "US")
            val setRes = engine.setLanguage(esLocale)
            if (setRes == TextToSpeech.LANG_MISSING_DATA || setRes == TextToSpeech.LANG_NOT_SUPPORTED) {
                engine.setLanguage(Locale("es", "ES"))
            }
            val esVoices = engine.voices?.filter { v ->
                v.locale.language.equals("es", ignoreCase = true) && !v.isNetworkConnectionRequired
            }.orEmpty()
            val bestEs = esVoices.maxByOrNull { v ->
                var score = v.quality
                val lowerName = v.name.lowercase()
                if (lowerName.contains("neural") || lowerName.contains("wavenet") || lowerName.contains("x-")) {
                    score += 200
                }
                if (lowerName.contains("local")) score += 100
                score
            }
            if (bestEs != null) {
                engine.voice = bestEs
            }
            engine.setPitch(0.98f)
            engine.setSpeechRate(if (slow) 0.82f else 0.96f)
        } catch (e: Exception) {
            Log.w("ProsodyEngine", "Spanish voice fallback: ${e.message}")
        }
    }

    private fun sanitizePedagogicalNarrationText(raw: String): String {
        return raw
            .replace(Regex("[👨‍🏫🧠📋🎯💡⚠️✅❌🔊🐢🎧🎙️🇪🇸🇬🇧🇺🇸🔥⚡•|]"), " ")
            .replace("MCER", "M C E R")
            .replace("L1", "español")
            .replace("L2", "inglés")
            .replace(" -> ", " pasa a ser ")
            .replace("→", ", ")
            .replace(Regex("\\s+"), " ")
            .trim()
    }

    /**
     * Narrates a theory explanation in Spanish (or toggles off if the same sectionTag is currently playing).
     */
    fun speakTheoryExplanationEs(
        spanishText: String,
        slow: Boolean = false,
        sectionTag: String = "theory_es"
    ) {
        if (!isTtsReady) return
        if (_isSpeaking.value && _currentNarratingTag.value == sectionTag) {
            stopSpeaking()
            return
        }
        bilingualNarrationJob?.cancel()
        val cleaned = sanitizePedagogicalNarrationText(spanishText)
        if (cleaned.isEmpty()) return

        _currentNarratingTag.value = sectionTag
        selectSpanishPedagogicalVoice(slow)
        val params = Bundle().apply {
            putFloat(TextToSpeech.Engine.KEY_PARAM_VOLUME, 1.0f)
        }
        tts?.speak(cleaned, TextToSpeech.QUEUE_FLUSH, params, "miller_es_${System.currentTimeMillis()}")
        animateSyntheticProsodyEnvelope(cleaned)
    }

    /**
     * Narrates a complete bilingual theory block: first Profesor Miller explains the rule in Spanish,
     * and then pronounces the English model sentences with native prosody.
     */
    fun speakBilingualTheorySegment(
        spanishExplanation: String,
        englishExamples: List<String>,
        slow: Boolean = false,
        sectionTag: String = "theory_bilingual"
    ) {
        if (!isTtsReady) return
        if (_isSpeaking.value && _currentNarratingTag.value == sectionTag) {
            stopSpeaking()
            return
        }
        bilingualNarrationJob?.cancel()
        val cleanEs = sanitizePedagogicalNarrationText(spanishExplanation)
        val cleanEnList = englishExamples.map {
            it.replace(Regex("^[+\\-?]\\s*"), "").replace("_", " ").trim()
        }.filter { it.isNotBlank() }

        _currentNarratingTag.value = sectionTag
        bilingualNarrationJob = scope.launch(Dispatchers.Main) {
            try {
                if (cleanEs.isNotEmpty()) {
                    selectSpanishPedagogicalVoice(slow)
                    val params = Bundle().apply {
                        putFloat(TextToSpeech.Engine.KEY_PARAM_VOLUME, 1.0f)
                    }
                    tts?.speak(cleanEs, TextToSpeech.QUEUE_FLUSH, params, "bilingual_es_${System.currentTimeMillis()}")
                    animateSyntheticProsodyEnvelope(cleanEs)
                    val waitMs = ((cleanEs.length * (if (slow) 74L else 58L))).coerceIn(1800L, 16000L)
                    delay(waitMs)
                }
                for (enSentence in cleanEnList) {
                    if (!isActive || _currentNarratingTag.value != sectionTag) break
                    selectBestNeuralVoice(_selectedAccent.value)
                    tts?.setSpeechRate(if (slow) 0.78f else _selectedSpeed.value.rate)
                    val params = Bundle().apply {
                        putFloat(TextToSpeech.Engine.KEY_PARAM_VOLUME, 1.0f)
                    }
                    tts?.speak(enSentence, TextToSpeech.QUEUE_FLUSH, params, "bilingual_en_${System.currentTimeMillis()}")
                    animateSyntheticProsodyEnvelope(enSentence)
                    val waitEnMs = (enSentence.length * (if (slow) 85L else 68L)).coerceIn(1400L, 5500L)
                    delay(waitEnMs)
                }
            } finally {
                if (_currentNarratingTag.value == sectionTag) {
                    _currentNarratingTag.value = null
                }
            }
        }
    }

    private fun applyRateAndPitch() {
        if (!isTtsReady) return
        try {
            // Slightly warmer, human academic pitch (0.97f) avoids metallic/robotic shrillness
            tts?.setPitch(0.97f)
            tts?.setSpeechRate(_selectedSpeed.value.rate)
        } catch (e: Exception) {
            Log.w("ProsodyEngine", "Failed to apply TTS rate/pitch: ${e.message}")
        }
    }

    /**
     * Speaks full sentences with natural prosodic breath-group pauses using SSML
     * so clauses and stress groups flow like a human examiner rather than a flat robot.
     */
    fun speak(text: String) {
        if (!isTtsReady) return
        bilingualNarrationJob?.cancel()
        _currentNarratingTag.value = "en_phrase"
        selectBestNeuralVoice(_selectedAccent.value)

        val cleaned = text
            .replace("_", " ")
            .replace("ˈ", "")
            .replace("ˌ", "")
            .trim()

        // Convert prosodic chunk markers '|' and punctuation into natural human breath pauses via SSML
        val ssmlBody = cleaned
            .replace("&", " and ")
            .replace("<", "")
            .replace(">", "")
            .replace("|", "<break time=\"180ms\"/>")
            .replace(";", ";<break time=\"240ms\"/>")
            .replace(",", ",<break time=\"140ms\"/>")

        val ssml = "<speak><prosody rate=\"${(_selectedSpeed.value.rate * 100).toInt()}%\" pitch=\"-1st\">$ssmlBody</prosody></speak>"
        val params = Bundle().apply {
            putFloat(TextToSpeech.Engine.KEY_PARAM_VOLUME, 1.0f)
        }
        tts?.speak(ssml, TextToSpeech.QUEUE_FLUSH, params, "lexis_ssml_${System.currentTimeMillis()}")
        animateSyntheticProsodyEnvelope(cleaned)
    }

    /**
     * Speaks a single clicked word slowly and clearly for isolated pronunciation practice.
     */
    fun speakWordSlowly(word: String) {
        if (!isTtsReady) return
        bilingualNarrationJob?.cancel()
        val cleanWord = word.replace(Regex("[^a-zA-Z'\\-\\s,.?!]"), "").trim()
        if (cleanWord.isEmpty()) return
        try {
            _currentNarratingTag.value = "en_slow"
            selectBestNeuralVoice(_selectedAccent.value)
            tts?.setPitch(0.98f)
            tts?.setSpeechRate(0.78f)
            tts?.speak(cleanWord, TextToSpeech.QUEUE_FLUSH, null, "lexis_word_${System.currentTimeMillis()}")
            animateSyntheticProsodyEnvelope(cleanWord)
        } catch (_: Exception) {}
    }

    fun stopSpeaking() {
        try {
            bilingualNarrationJob?.cancel()
            tts?.stop()
            _isSpeaking.value = false
            _currentNarratingTag.value = null
            speakingAnimJob?.cancel()
            _waveformBars.value = List(32) { 0.12f }
        } catch (_: Exception) {}
    }

    private fun animateSyntheticProsodyEnvelope(text: String) {
        if (_isRecording.value) return
        speakingAnimJob?.cancel()
        speakingAnimJob = scope.launch {
            _isSpeaking.value = true
            val steps = (text.length / 2).coerceIn(8, 36)
            for (step in 0 until steps) {
                if (_isRecording.value || !_isSpeaking.value) break
                val bars = List(32) { idx ->
                    val phase = (step * 0.42 + idx * 0.32)
                    val base = 0.16f + 0.52f * abs(sin(phase)).toFloat()
                    val stressPeak = if ((idx + step) % 6 == 0) 0.24f else 0f
                    (base + stressPeak).coerceIn(0.10f, 0.96f)
                }
                _waveformBars.value = bars
                delay(75L)
            }
            _isSpeaking.value = false
            if (!_isRecording.value) {
                _waveformBars.value = List(32) { 0.12f }
            }
        }
    }

    @SuppressLint("MissingPermission")
    fun startRecordingSession(
        onTranscriptReady: (transcript: String, durationSec: Float) -> Unit,
        onStatusMessage: (String) -> Unit
    ) {
        if (_isRecording.value) return
        stopSpeaking()
        _isRecording.value = true
        _liveTranscript.value = ""
        recordingStartMs = System.currentTimeMillis()

        audioRecordJob = scope.launch(Dispatchers.Default) {
            val sampleRate = 16000
            val minBuf = AudioRecord.getMinBufferSize(
                sampleRate,
                AudioFormat.CHANNEL_IN_MONO,
                AudioFormat.ENCODING_PCM_16BIT
            )
            var recorder: AudioRecord? = null
            try {
                if (minBuf > 0) {
                    recorder = AudioRecord(
                        MediaRecorder.AudioSource.MIC,
                        sampleRate,
                        AudioFormat.CHANNEL_IN_MONO,
                        AudioFormat.ENCODING_PCM_16BIT,
                        minBuf * 2
                    )
                    if (recorder.state == AudioRecord.STATE_INITIALIZED) {
                        recorder.startRecording()
                    }
                }
                val buffer = ShortArray(512)
                val rollingBars = MutableList(32) { 0.14f }
                var tick = 0
                while (isActive && _isRecording.value) {
                    val read = if (recorder?.recordingState == AudioRecord.RECORDSTATE_RECORDING) {
                        recorder.read(buffer, 0, buffer.size)
                    } else 0

                    val normalizedEnergy = if (read > 0) {
                        var sum = 0.0
                        for (i in 0 until read) {
                            val s = buffer[i] / 32768.0
                            sum += s * s
                        }
                        val rms = sqrt(sum / read).toFloat()
                        (rms * 6.5f).coerceIn(0.12f, 0.98f)
                    } else {
                        (0.18f + 0.35f * abs(sin(tick * 0.32))).toFloat()
                    }
                    rollingBars.removeAt(0)
                    rollingBars.add(normalizedEnergy)
                    _waveformBars.value = rollingBars.toList()
                    tick++
                    delay(55L)
                }
            } catch (e: Exception) {
                Log.w("ProsodyEngine", "AudioRecord prosody loop info: ${e.message}")
            } finally {
                try {
                    recorder?.stop()
                    recorder?.release()
                } catch (_: Exception) {}
            }
        }

        scope.launch(Dispatchers.Main) {
            try {
                if (!SpeechRecognizer.isRecognitionAvailable(context)) {
                    onStatusMessage("Micrófono de emulador sin motor de voz local: escribe o usa un ejemplo en la caja de práctica y pulsa 'Evaluar Mi Pronunciación'.")
                    return@launch
                }
                speechRecognizer?.destroy()
                speechRecognizer = SpeechRecognizer.createSpeechRecognizer(context).apply {
                    setRecognitionListener(object : RecognitionListener {
                        override fun onReadyForSpeech(params: Bundle?) {
                            onStatusMessage("Escuchando tu voz... Lee la oración en voz alta con ritmo natural.")
                        }
                        override fun onBeginningOfSpeech() {}
                        override fun onRmsChanged(rmsdB: Float) {}
                        override fun onBufferReceived(buffer: ByteArray?) {}
                        override fun onEndOfSpeech() {}
                        override fun onError(error: Int) {
                            Log.d("ProsodyEngine", "SpeechRecognizer code: $error")
                        }
                        override fun onResults(results: Bundle?) {
                            val matches = results?.getStringArrayList(SpeechRecognizer.RESULTS_RECOGNITION)
                            val text = matches?.firstOrNull().orEmpty()
                            if (text.isNotBlank()) {
                                _liveTranscript.value = text
                                val elapsedSec = ((System.currentTimeMillis() - recordingStartMs) / 1000f).coerceAtLeast(2.5f)
                                stopRecordingSession()
                                onTranscriptReady(text, elapsedSec)
                            }
                        }
                        override fun onPartialResults(partialResults: Bundle?) {
                            val partial = partialResults
                                ?.getStringArrayList(SpeechRecognizer.RESULTS_RECOGNITION)
                                ?.firstOrNull()
                                .orEmpty()
                            if (partial.isNotBlank()) {
                                _liveTranscript.value = partial
                            }
                        }
                        override fun onEvent(eventType: Int, params: Bundle?) {}
                    })
                }
                val intent = Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH).apply {
                    putExtra(RecognizerIntent.EXTRA_LANGUAGE_MODEL, RecognizerIntent.LANGUAGE_MODEL_FREE_FORM)
                    putExtra(RecognizerIntent.EXTRA_LANGUAGE, _selectedAccent.value.tag)
                    putExtra(RecognizerIntent.EXTRA_PARTIAL_RESULTS, true)
                }
                speechRecognizer?.startListening(intent)
            } catch (e: Exception) {
                Log.w("ProsodyEngine", "SpeechRecognizer start warning: ${e.message}")
            }
        }
    }

    fun stopRecordingSession(): Float {
        val elapsedSec = ((System.currentTimeMillis() - recordingStartMs) / 1000f).coerceAtLeast(2.5f)
        _isRecording.value = false
        audioRecordJob?.cancel()
        _waveformBars.value = List(32) { 0.12f }
        scope.launch(Dispatchers.Main) {
            try {
                speechRecognizer?.stopListening()
                speechRecognizer?.destroy()
                speechRecognizer = null
            } catch (_: Exception) {}
        }
        return elapsedSec
    }

    /**
     * Warm Ambient Lo-Fi Rhodes Chord Progression (Fmaj7 -> Em7 -> Dm7 -> Cmaj7)
     * with soft bell envelope instead of a raw sine wave drone.
     */
    fun toggleCognitiveFocusMusic() {
        if (_isFocusDronePlaying.value) {
            _isFocusDronePlaying.value = false
            focusDroneJob?.cancel()
            return
        }
        _isFocusDronePlaying.value = true
        focusDroneJob = scope.launch(Dispatchers.Default) {
            val sampleRate = 22050
            val bufferSamples = sampleRate / 5
            val pcmBuffer = ShortArray(bufferSamples * 2)
            var track: AudioTrack? = null
            try {
                track = AudioTrack.Builder()
                    .setAudioAttributes(
                        AudioAttributes.Builder()
                            .setUsage(AudioAttributes.USAGE_MEDIA)
                            .setContentType(AudioAttributes.CONTENT_TYPE_MUSIC)
                            .build()
                    )
                    .setAudioFormat(
                        AudioFormat.Builder()
                            .setEncoding(AudioFormat.ENCODING_PCM_16BIT)
                            .setSampleRate(sampleRate)
                            .setChannelMask(AudioFormat.CHANNEL_OUT_STEREO)
                            .build()
                    )
                    .setBufferSizeInBytes(pcmBuffer.size * 2)
                    .setTransferMode(AudioTrack.MODE_STREAM)
                    .build()

                // Warm Ambient Chords (frequencies in Hz)
                val chords = listOf(
                    doubleArrayOf(174.61, 220.00, 261.63, 329.63), // Fmaj7
                    doubleArrayOf(164.81, 196.00, 246.94, 293.66), // Em7
                    doubleArrayOf(146.83, 174.61, 220.00, 261.63), // Dm7
                    doubleArrayOf(130.81, 164.81, 196.00, 246.94)  // Cmaj7
                )

                track.play()
                var sampleIndex = 0L
                while (isActive && _isFocusDronePlaying.value) {
                    for (i in 0 until bufferSamples) {
                        val t = (sampleIndex + i).toDouble() / sampleRate
                        val chordIdx = ((t / 4.0).toInt()) % chords.size
                        val chord = chords[chordIdx]
                        val beatPhase = (t % 4.0) / 4.0
                        // Smooth fade-in and fade-out envelope per 4-second chord bar
                        val env = sin(PI * beatPhase) * 0.85

                        var sigL = 0.0
                        var sigR = 0.0
                        for (n in chord.indices) {
                            val freq = chord[n]
                            val voice = sin(2.0 * PI * freq * t) * 0.22
                            if (n % 2 == 0) sigL += voice else sigR += voice
                        }
                        val outL = (sigL * env * 1600).toInt().coerceIn(-32000, 32000).toShort()
                        val outR = (sigR * env * 1600).toInt().coerceIn(-32000, 32000).toShort()
                        pcmBuffer[i * 2] = outL
                        pcmBuffer[i * 2 + 1] = outR
                    }
                    sampleIndex += bufferSamples
                    track.write(pcmBuffer, 0, pcmBuffer.size)
                }
            } catch (e: Exception) {
                Log.w("ProsodyEngine", "Focus music stopped: ${e.message}")
            } finally {
                try {
                    track?.stop()
                    track?.release()
                } catch (_: Exception) {}
            }
        }
    }

    fun release() {
        stopRecordingSession()
        stopSpeaking()
        _isFocusDronePlaying.value = false
        focusDroneJob?.cancel()
        try {
            tts?.stop()
            tts?.shutdown()
        } catch (_: Exception) {}
    }
}
