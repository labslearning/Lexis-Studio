package com.example.ui.screens

import android.Manifest
import android.content.pm.PackageManager
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.automirrored.filled.VolumeUp
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.BookmarkAdd
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Lightbulb
import androidx.compose.material.icons.filled.Mic
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Stop
import androidx.compose.material.icons.filled.Timer
import androidx.compose.material.icons.filled.TouchApp
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.audio.ProsodyAndSpeechEngine
import com.example.audio.TtsAccent
import com.example.audio.TtsSpeed
import com.example.data.CuratedCorpus
import com.example.data.SpeakingDomain
import com.example.domain.LocalNlpAndProceduralEngine
import com.example.domain.SpeakingAuditResult
import com.example.domain.WordAuditStatus
import com.example.ui.theme.AmberContainer
import com.example.ui.theme.AmberDrift
import com.example.ui.theme.CrimsonContainer
import com.example.ui.theme.CrimsonTrap
import com.example.ui.theme.CyanContainer
import com.example.ui.theme.CyanProsody
import com.example.ui.theme.EmeraldContainer
import com.example.ui.theme.EmeraldNative
import com.example.ui.theme.ObsidianBorder
import com.example.ui.theme.ObsidianSurface
import com.example.ui.theme.ObsidianSurfaceElevated
import com.example.ui.theme.OnAmberContainer
import com.example.ui.theme.OnCrimsonContainer
import com.example.ui.theme.OnCyanContainer
import com.example.ui.theme.OnEmeraldContainer
import com.example.ui.theme.TextSecondary
import com.example.viewmodel.AiCoachUiState
import com.example.viewmodel.LexisStudioViewModel
import kotlinx.coroutines.delay

@Composable
fun StepBadgeHeader(
    stepNumber: String,
    title: String,
    subtitle: String,
    accentColor: Color = CyanProsody
) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(10.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        Surface(
            color = accentColor.copy(alpha = 0.2f),
            shape = RoundedCornerShape(10.dp),
            modifier = Modifier.border(1.dp, accentColor, RoundedCornerShape(10.dp))
        ) {
            Text(
                text = "PASO $stepNumber",
                style = MaterialTheme.typography.labelMedium,
                color = accentColor,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
            )
        }
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = title,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = subtitle,
                style = MaterialTheme.typography.bodyMedium,
                color = TextSecondary
            )
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun SpeakingLabScreen(
    viewModel: LexisStudioViewModel,
    speechEngine: ProsodyAndSpeechEngine
) {
    val context = LocalContext.current
    val selectedAccent by speechEngine.selectedAccent.collectAsStateWithLifecycle()
    val selectedSpeed by speechEngine.selectedSpeed.collectAsStateWithLifecycle()
    val waveformBars by speechEngine.waveformBars.collectAsStateWithLifecycle()
    val isRecording by speechEngine.isRecording.collectAsStateWithLifecycle()
    val isSpeaking by speechEngine.isSpeaking.collectAsStateWithLifecycle()
    val liveTranscript by speechEngine.liveTranscript.collectAsStateWithLifecycle()
    val aiCoachState by viewModel.aiCoachState.collectAsStateWithLifecycle()

    var selectedDomain by rememberSaveable { mutableStateOf<SpeakingDomain?>(null) }
    val filteredDrills = remember(selectedDomain) {
        if (selectedDomain == null) CuratedCorpus.speakingDrills
        else CuratedCorpus.speakingDrills.filter { it.domain == selectedDomain }
    }
    var currentIndex by rememberSaveable { mutableIntStateOf(0) }
    val currentDrill = filteredDrills.getOrElse(currentIndex % filteredDrills.size) {
        CuratedCorpus.speakingDrills.first()
    }

    var transcriptInput by rememberSaveable(currentDrill.id) { mutableStateOf("") }
    var showManualInput by rememberSaveable(currentDrill.id) { mutableStateOf(false) }
    var showIpaDetails by rememberSaveable { mutableStateOf(false) }
    var auditResult by remember(currentDrill.id) { mutableStateOf<SpeakingAuditResult?>(null) }
    var micStatusNote by remember(currentDrill.id) {
        mutableStateOf("Pulsa 'Grabar Mi Voz' y lee la frase en voz alta, o usa los botones de prueba rápida.")
    }

    LaunchedEffect(liveTranscript) {
        if (liveTranscript.isNotBlank()) {
            transcriptInput = liveTranscript
        }
    }

    val micPermissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission()
    ) { granted ->
        if (granted) {
            speechEngine.startRecordingSession(
                onTranscriptReady = { text, duration ->
                    transcriptInput = text
                    auditResult = LocalNlpAndProceduralEngine.auditSpokenAttempt(currentDrill, text, duration)
                },
                onStatusMessage = { msg -> micStatusNote = msg }
            )
        } else {
            showManualInput = true
            micStatusNote = "Permiso de micrófono no concedido. Usa los botones de simulación o escribe abajo para evaluar."
        }
    }

    val sentenceWords = remember(currentDrill.id) {
        currentDrill.targetSentence.split(" ").filter { it.isNotBlank() }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 16.dp, vertical = 12.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Top Exercise Selector & Category Chips
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .horizontalScroll(rememberScrollState()),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            FilterChip(
                selected = selectedDomain == null,
                onClick = { selectedDomain = null; currentIndex = 0 },
                label = { Text("Todas las Frases (20)") },
                modifier = Modifier.testTag("filter_all_speaking")
            )
            SpeakingDomain.entries.forEach { domain ->
                FilterChip(
                    selected = selectedDomain == domain,
                    onClick = { selectedDomain = domain; currentIndex = 0 },
                    label = { Text(domain.label) }
                )
            }
        }

        // =========================================================================
        // PASO 1: ESCUCHA Y EXPLORA CADA PALABRA
        // =========================================================================
        Card(
            colors = CardDefaults.cardColors(containerColor = ObsidianSurfaceElevated),
            shape = RoundedCornerShape(18.dp),
            modifier = Modifier
                .fillMaxWidth()
                .border(1.dp, CyanProsody.copy(alpha = 0.5f), RoundedCornerShape(18.dp))
        ) {
            Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    StepBadgeHeader(
                        stepNumber = "1",
                        title = "Escucha la Pronunciación Natural",
                        subtitle = "Toca el botón azul para oír la frase o toca cualquier palabra suelta",
                        accentColor = CyanProsody
                    )
                }

                // Navigation between drills
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Surface(color = CyanContainer, shape = RoundedCornerShape(8.dp)) {
                        Text(
                            text = "Frase #${(currentIndex % filteredDrills.size) + 1} de ${filteredDrills.size} • ${currentDrill.domain.label}",
                            style = MaterialTheme.typography.labelSmall,
                            color = OnCyanContainer,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
                        )
                    }
                    Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        OutlinedButton(
                            onClick = {
                                currentIndex = if (currentIndex > 0) currentIndex - 1 else filteredDrills.size - 1
                            },
                            modifier = Modifier.testTag("prev_speaking_drill_button")
                        ) {
                            Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Anterior", modifier = Modifier.size(16.dp))
                            Spacer(Modifier.width(4.dp))
                            Text("Anterior")
                        }
                        Button(
                            onClick = {
                                currentIndex = (currentIndex + 1) % filteredDrills.size
                            },
                            modifier = Modifier.testTag("next_speaking_drill_button")
                        ) {
                            Text("Siguiente")
                            Spacer(Modifier.width(4.dp))
                            Icon(Icons.AutoMirrored.Filled.ArrowForward, contentDescription = "Siguiente", modifier = Modifier.size(16.dp))
                        }
                    }
                }

                // Interactive Word-by-Word Tappable Sentence
                Surface(
                    color = ObsidianSurface,
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .border(1.dp, ObsidianBorder, RoundedCornerShape(14.dp))
                ) {
                    Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Default.TouchApp,
                                contentDescription = "Toca una palabra",
                                tint = CyanProsody,
                                modifier = Modifier.size(16.dp)
                            )
                            Text(
                                text = "Toca cualquier palabra para escucharla despacio:",
                                style = MaterialTheme.typography.labelSmall,
                                color = CyanProsody
                            )
                        }

                        FlowRow(
                            horizontalArrangement = Arrangement.spacedBy(6.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            sentenceWords.forEach { word ->
                                val clean = word.lowercase().replace(Regex("[^a-z]"), "")
                                val isKey = clean in currentDrill.targetKeywords
                                Surface(
                                    color = if (isKey) CyanContainer.copy(alpha = 0.65f) else ObsidianSurfaceElevated,
                                    shape = RoundedCornerShape(8.dp),
                                    modifier = Modifier
                                        .border(
                                            width = 1.dp,
                                            color = if (isKey) CyanProsody else ObsidianBorder,
                                            shape = RoundedCornerShape(8.dp)
                                        )
                                        .clickable { speechEngine.speakWordSlowly(word) }
                                ) {
                                    Text(
                                        text = word,
                                        style = MaterialTheme.typography.titleMedium,
                                        color = if (isKey) OnCyanContainer else MaterialTheme.colorScheme.onSurface,
                                        fontWeight = if (isKey) FontWeight.Bold else FontWeight.Medium,
                                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                                    )
                                }
                            }
                        }
                    }
                }

                // Main Play Button + Accent & Speed Controls
                Button(
                    onClick = {
                        if (isSpeaking) speechEngine.stopSpeaking()
                        else speechEngine.speak(currentDrill.prosodicChunks)
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = CyanProsody),
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(50.dp)
                        .testTag("shadow_tts_button")
                ) {
                    Icon(
                        imageVector = if (isSpeaking) Icons.Default.Stop else Icons.AutoMirrored.Filled.VolumeUp,
                        contentDescription = "Escuchar Frase"
                    )
                    Spacer(Modifier.width(8.dp))
                    Text(
                        text = if (isSpeaking) "Detener Audio" else "Escuchar Frase Completa (Ritmo Natural)",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    TtsAccent.entries.forEach { accent ->
                        FilterChip(
                            selected = selectedAccent == accent,
                            onClick = { speechEngine.setAccent(accent) },
                            label = { Text(accent.shortLabel, style = MaterialTheme.typography.labelSmall) },
                            modifier = Modifier.weight(1f)
                        )
                    }
                    TtsSpeed.entries.forEach { speed ->
                        FilterChip(
                            selected = selectedSpeed == speed,
                            onClick = { speechEngine.setSpeed(speed) },
                            label = { Text(speed.label, style = MaterialTheme.typography.labelSmall) },
                            modifier = Modifier.weight(1.2f)
                        )
                    }
                }

                // Coach Tip Card (Always clear and helpful)
                Surface(
                    color = EmeraldContainer.copy(alpha = 0.35f),
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Icon(Icons.Default.Lightbulb, contentDescription = "Consejo", tint = EmeraldNative, modifier = Modifier.size(18.dp))
                            Text(
                                text = "CONSEJO DE PRONUNCIACIÓN (BAND 9.0)",
                                style = MaterialTheme.typography.labelSmall,
                                color = EmeraldNative
                            )
                        }
                        Text(
                            text = currentDrill.coachFocus,
                            style = MaterialTheme.typography.bodyMedium,
                            color = OnEmeraldContainer
                        )
                        Text(
                            text = "Trampa común a evitar: ${currentDrill.l1TrapDiagnostic}",
                            style = MaterialTheme.typography.bodyMedium,
                            color = OnAmberContainer
                        )
                        OutlinedButton(
                            onClick = { showIpaDetails = !showIpaDetails },
                            modifier = Modifier.align(Alignment.End)
                        ) {
                            Text(
                                text = if (showIpaDetails) "Ocultar IPA y Pausas" else "Ver Transcripción IPA y Pausas",
                                style = MaterialTheme.typography.labelSmall
                            )
                        }
                        AnimatedVisibility(visible = showIpaDetails) {
                            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                Text(
                                    text = "Grupos de respiración: ${currentDrill.prosodicChunks}",
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = OnCyanContainer
                                )
                                Text(
                                    text = "IPA: ${currentDrill.ipa}",
                                    style = MaterialTheme.typography.labelMedium,
                                    color = CyanProsody
                                )
                            }
                        }
                    }
                }
            }
        }

        // =========================================================================
        // PASO 2: TU TURNO (HABLA O PRUEBA UN INTENTO)
        // =========================================================================
        Card(
            colors = CardDefaults.cardColors(containerColor = ObsidianSurface),
            shape = RoundedCornerShape(18.dp),
            modifier = Modifier
                .fillMaxWidth()
                .border(1.dp, EmeraldNative.copy(alpha = 0.45f), RoundedCornerShape(18.dp))
        ) {
            Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                StepBadgeHeader(
                    stepNumber = "2",
                    title = "Tu Turno: Practica en Voz Alta",
                    subtitle = "Graba tu voz con el micrófono o simula un intento para ver el análisis",
                    accentColor = EmeraldNative
                )

                // Live Waveform Visualizer
                Canvas(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(56.dp)
                        .clip(RoundedCornerShape(12.dp))
                        .background(ObsidianSurfaceElevated)
                        .padding(horizontal = 10.dp, vertical = 8.dp)
                ) {
                    val barCount = waveformBars.size
                    val totalWidth = size.width
                    val barWidth = (totalWidth / (barCount * 1.45f)).coerceAtLeast(4f)
                    val gap = (totalWidth - barWidth * barCount) / (barCount - 1).coerceAtLeast(1)

                    waveformBars.forEachIndexed { idx, value ->
                        val clamped = value.coerceIn(0.10f, 1.0f)
                        val barHeight = size.height * clamped
                        val x = idx * (barWidth + gap)
                        val y = (size.height - barHeight) / 2f
                        drawRoundRect(
                            brush = Brush.verticalGradient(
                                colors = if (isRecording) listOf(CrimsonTrap, AmberDrift)
                                else listOf(EmeraldNative, CyanProsody)
                            ),
                            topLeft = Offset(x, y),
                            size = Size(barWidth, barHeight),
                            cornerRadius = CornerRadius(4f, 4f)
                        )
                    }
                }

                // Big Microphone Button
                Button(
                    onClick = {
                        if (isRecording) {
                            val elapsed = speechEngine.stopRecordingSession()
                            val attemptText = transcriptInput.ifBlank { currentDrill.targetSentence }
                            val res = LocalNlpAndProceduralEngine.auditSpokenAttempt(
                                drill = currentDrill,
                                spokenTranscript = attemptText,
                                durationSeconds = elapsed
                            )
                            auditResult = res
                            viewModel.logMasteryTelemetry(
                                module = "SPEAKING",
                                bandScoreTenths = res.estimatedBandTenths,
                                summary = "Speaking Drill ${currentDrill.id}: ${res.accuracyPercent}% precisión"
                            )
                        } else {
                            val hasPerm = ContextCompat.checkSelfPermission(
                                context,
                                Manifest.permission.RECORD_AUDIO
                            ) == PackageManager.PERMISSION_GRANTED
                            if (hasPerm) {
                                speechEngine.startRecordingSession(
                                    onTranscriptReady = { text, duration ->
                                        transcriptInput = text
                                        auditResult = LocalNlpAndProceduralEngine.auditSpokenAttempt(
                                            currentDrill,
                                            text,
                                            duration
                                        )
                                    },
                                    onStatusMessage = { msg -> micStatusNote = msg }
                                )
                            } else {
                                micPermissionLauncher.launch(Manifest.permission.RECORD_AUDIO)
                            }
                        }
                    },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = if (isRecording) CrimsonTrap else EmeraldNative
                    ),
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(54.dp)
                        .testTag("record_mic_button")
                ) {
                    Icon(
                        imageVector = if (isRecording) Icons.Default.Stop else Icons.Default.Mic,
                        contentDescription = "Grabar Mi Voz"
                    )
                    Spacer(Modifier.width(8.dp))
                    Text(
                        text = if (isRecording) "Detener Grabación y Evaluar" else "Grabar Mi Voz Ahora",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                }

                Text(
                    text = micStatusNote,
                    style = MaterialTheme.typography.bodyMedium,
                    color = TextSecondary
                )

                // Quick Interactive Simulation Buttons (for Emulator or Silent Testing)
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    OutlinedButton(
                        onClick = {
                            transcriptInput = currentDrill.targetSentence
                            val res = LocalNlpAndProceduralEngine.auditSpokenAttempt(
                                drill = currentDrill,
                                spokenTranscript = currentDrill.targetSentence,
                                durationSeconds = 8.2f
                            )
                            auditResult = res
                            viewModel.logMasteryTelemetry(
                                module = "SPEAKING",
                                bandScoreTenths = res.estimatedBandTenths,
                                summary = "Pronunciación C2 verificada: Band ${res.estimatedBandTenths / 10.0}"
                            )
                        },
                        modifier = Modifier
                            .weight(1f)
                            .testTag("audit_delivery_button")
                    ) {
                        Text("Probar Intento C2", style = MaterialTheme.typography.labelMedium)
                    }

                    OutlinedButton(
                        onClick = {
                            val words = currentDrill.targetSentence.split(" ")
                            val drifted = words.mapIndexed { idx, w ->
                                when {
                                    idx == 0 -> "Um basically $w"
                                    w.startsWith("st", ignoreCase = true) -> "e$w"
                                    w.length >= 9 -> w.dropLast(2)
                                    else -> w
                                }
                            }.joinToString(" ")
                            transcriptInput = drifted
                            auditResult = LocalNlpAndProceduralEngine.auditSpokenAttempt(
                                drill = currentDrill,
                                spokenTranscript = drifted,
                                durationSeconds = 11.5f
                            )
                        },
                        modifier = Modifier
                            .weight(1f)
                            .testTag("simulate_l1_drift_button")
                    ) {
                        Text("Simular Error B2", style = MaterialTheme.typography.labelMedium)
                    }

                    OutlinedButton(
                        onClick = { showManualInput = !showManualInput }
                    ) {
                        Text(if (showManualInput) "Ocultar Caja" else "Escribir", style = MaterialTheme.typography.labelMedium)
                    }
                }

                AnimatedVisibility(visible = showManualInput) {
                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        OutlinedTextField(
                            value = transcriptInput,
                            onValueChange = { transcriptInput = it },
                            label = { Text("Escribe o edita tu transcripción para evaluarla") },
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("speaking_transcript_input"),
                            minLines = 2
                        )
                        Button(
                            onClick = {
                                val res = LocalNlpAndProceduralEngine.auditSpokenAttempt(
                                    drill = currentDrill,
                                    spokenTranscript = transcriptInput.ifBlank { currentDrill.targetSentence },
                                    durationSeconds = 8.5f
                                )
                                auditResult = res
                            },
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Icon(Icons.Default.CheckCircle, contentDescription = "Evaluar")
                            Spacer(Modifier.width(6.dp))
                            Text("Evaluar Transcripción")
                        }
                    }
                }
            }
        }

        // =========================================================================
        // PASO 3: RESULTADO Y DIAGNÓSTICO PALABRA POR PALABRA
        // =========================================================================
        auditResult?.let { result ->
            Card(
                colors = CardDefaults.cardColors(containerColor = ObsidianSurfaceElevated),
                shape = RoundedCornerShape(18.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .border(1.dp, EmeraldNative, RoundedCornerShape(18.dp))
            ) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    StepBadgeHeader(
                        stepNumber = "3",
                        title = "Tu Evaluación de Pronunciación",
                        subtitle = "Verde = Perfecto • Ámbar = Sonido a pulir (tócala para oírla) • Rojo = Omitida",
                        accentColor = EmeraldNative
                    )

                    Surface(
                        color = EmeraldContainer,
                        shape = RoundedCornerShape(10.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(12.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "Banda IELTS Estimada: ${String.format("%.1f", result.estimatedBandTenths / 10.0)}",
                                style = MaterialTheme.typography.titleMedium,
                                color = OnEmeraldContainer,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = "${result.accuracyPercent}% Precisión • ${result.estimatedWpm} WPM",
                                style = MaterialTheme.typography.labelLarge,
                                color = OnEmeraldContainer
                            )
                        }
                    }

                    FlowRow(
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        result.wordAudits.forEach { wordAudit ->
                            val (bg, fg) = when (wordAudit.status) {
                                WordAuditStatus.NATIVE_MATCH -> EmeraldContainer to OnEmeraldContainer
                                WordAuditStatus.PHONETIC_DRIFT -> AmberContainer to OnAmberContainer
                                WordAuditStatus.MISSED_OR_TRAP -> CrimsonContainer to OnCrimsonContainer
                            }
                            Surface(
                                color = bg,
                                shape = RoundedCornerShape(8.dp),
                                modifier = Modifier.clickable {
                                    speechEngine.speakWordSlowly(wordAudit.targetWord)
                                }
                            ) {
                                Text(
                                    text = wordAudit.targetWord,
                                    style = MaterialTheme.typography.labelLarge,
                                    color = fg,
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                                )
                            }
                        }
                    }

                    result.socraticDiagnostics.forEach { diag ->
                        Text(
                            text = "• $diag",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        OutlinedButton(
                            onClick = {
                                viewModel.enqueueSm2Weakness(
                                    module = "SPEAKING",
                                    targetPhrase = currentDrill.targetSentence,
                                    diagnosticNote = currentDrill.l1TrapDiagnostic,
                                    ipa = currentDrill.ipa
                                )
                            },
                            modifier = Modifier
                                .weight(1f)
                                .testTag("save_speaking_to_sm2_button")
                        ) {
                            Icon(Icons.Default.BookmarkAdd, contentDescription = "Guardar en Repaso")
                            Spacer(Modifier.width(6.dp))
                            Text("Guardar en Repaso")
                        }
                        Button(
                            onClick = {
                                viewModel.streamLiveSocraticCoaching(
                                    userUtteranceOrDraft = transcriptInput.ifBlank { currentDrill.targetSentence },
                                    contextMode = "Speaking Prosody Lab (${currentDrill.domain.label})"
                                )
                            },
                            colors = ButtonDefaults.buttonColors(containerColor = CyanProsody),
                            modifier = Modifier
                                .weight(1f)
                                .testTag("ask_ai_prosody_coach_button")
                        ) {
                            Icon(Icons.Default.AutoAwesome, contentDescription = "Coach IA")
                            Spacer(Modifier.width(6.dp))
                            Text("Consejo Tutor IA")
                        }
                    }

                    AiCoachInlinePanel(aiCoachState = aiCoachState, speechEngine = speechEngine)
                }
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun WritingStudioScreen(
    viewModel: LexisStudioViewModel,
    speechEngine: ProsodyAndSpeechEngine
) {
    val prompts = CuratedCorpus.writingPrompts
    var promptIndex by rememberSaveable { mutableIntStateOf(0) }
    val currentPrompt = prompts[promptIndex % prompts.size]

    var essayText by rememberSaveable(currentPrompt.id) {
        mutableStateOf(
            "Ostensibly, the deployment of predictive algorithms in high-stakes adjudication promises to eradicate human caprice, but many people think it has a very bad effect on fairness. Not only does algorithmic opacity codify systemic bias, but it also makes a big problem for regulatory oversight."
        )
    }
    var showModelComparison by rememberSaveable { mutableStateOf(false) }

    val auditResult = remember(essayText) {
        LocalNlpAndProceduralEngine.auditWritingSample(essayText)
    }

    val aiCoachState by viewModel.aiCoachState.collectAsStateWithLifecycle()
    val structuredReport by viewModel.structuredReport.collectAsStateWithLifecycle()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 16.dp, vertical = 12.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // =========================================================================
        // PASO 1: TEMA DE EXAMEN Y FRASES C2 RECOMENDADAS
        // =========================================================================
        Card(
            colors = CardDefaults.cardColors(containerColor = ObsidianSurfaceElevated),
            shape = RoundedCornerShape(18.dp),
            modifier = Modifier
                .fillMaxWidth()
                .border(1.dp, CyanProsody.copy(alpha = 0.45f), RoundedCornerShape(18.dp))
        ) {
            Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                StepBadgeHeader(
                    stepNumber = "1",
                    title = "Tema Oficial (${currentPrompt.examType})",
                    subtitle = "Lee la pregunta y toca cualquier colocación C2 para insertarla en tu texto",
                    accentColor = CyanProsody
                )

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Surface(color = CyanContainer, shape = RoundedCornerShape(8.dp)) {
                        Text(
                            text = "${currentPrompt.domain} (#${promptIndex + 1}/${prompts.size})",
                            style = MaterialTheme.typography.labelSmall,
                            color = OnCyanContainer,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                        )
                    }
                    Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        OutlinedButton(
                            onClick = { promptIndex = if (promptIndex > 0) promptIndex - 1 else prompts.size - 1 }
                        ) {
                            Text("Anterior")
                        }
                        Button(
                            onClick = { promptIndex = (promptIndex + 1) % prompts.size },
                            modifier = Modifier.testTag("next_writing_prompt_button")
                        ) {
                            Text("Otro Tema")
                        }
                    }
                }

                Text(
                    text = currentPrompt.promptText,
                    style = MaterialTheme.typography.bodyLarge,
                    fontWeight = FontWeight.Medium
                )

                Text(
                    text = "Vocabulario C2 de Alto Nivel (Toca para insertar y escuchar):",
                    style = MaterialTheme.typography.labelSmall,
                    color = CyanProsody
                )
                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    currentPrompt.keyCollocations.forEach { collocation ->
                        Surface(
                            color = ObsidianSurface,
                            shape = RoundedCornerShape(8.dp),
                            modifier = Modifier
                                .border(1.dp, CyanProsody.copy(alpha = 0.4f), RoundedCornerShape(8.dp))
                                .clickable {
                                    essayText = "${essayText.trim()} $collocation"
                                    speechEngine.speak(collocation)
                                }
                        ) {
                            Text(
                                text = "+ $collocation",
                                style = MaterialTheme.typography.labelMedium,
                                color = OnCyanContainer,
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                            )
                        }
                    }
                }
            }
        }

        // =========================================================================
        // PASO 2: ESCRIBE Y MEJORA PALABRAS BÁSICAS (B2 -> C2 EN 1 TOQUE)
        // =========================================================================
        Card(
            colors = CardDefaults.cardColors(containerColor = ObsidianSurface),
            shape = RoundedCornerShape(18.dp),
            modifier = Modifier
                .fillMaxWidth()
                .border(1.dp, AmberDrift.copy(alpha = 0.45f), RoundedCornerShape(18.dp))
        ) {
            Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                StepBadgeHeader(
                    stepNumber = "2",
                    title = "Escribe o Corrige tu Párrafo",
                    subtitle = "El detector marca en ámbar las palabras básicas (B2) para que las subas a C2 con 1 toque",
                    accentColor = AmberDrift
                )

                OutlinedTextField(
                    value = essayText,
                    onValueChange = { essayText = it },
                    label = { Text("Tu Párrafo Académico (${auditResult.wordCount} palabras)") },
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("writing_essay_input"),
                    minLines = 5
                )

                if (auditResult.detectedWeakWords.isNotEmpty()) {
                    Text(
                        text = "⚠ Palabras Básicas B2 Detectadas (Toca un botón verde para reemplazar en tu texto):",
                        style = MaterialTheme.typography.labelMedium,
                        color = AmberDrift
                    )
                    auditResult.detectedWeakWords.forEach { weakItem ->
                        Card(
                            colors = CardDefaults.cardColors(containerColor = AmberContainer.copy(alpha = 0.4f)),
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                                Text(
                                    text = "Palabra débil encontrada: \"${weakItem.weakWord}\"",
                                    style = MaterialTheme.typography.titleMedium,
                                    color = OnAmberContainer
                                )
                                FlowRow(
                                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                                    verticalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    weakItem.c1C2Upgrades.forEach { upgrade ->
                                        Button(
                                            onClick = {
                                                essayText = essayText.replaceFirst(
                                                    Regex("\\b${Regex.escape(weakItem.weakWord)}\\b", RegexOption.IGNORE_CASE),
                                                    upgrade
                                                )
                                                speechEngine.speakWordSlowly(upgrade)
                                            },
                                            colors = ButtonDefaults.buttonColors(containerColor = EmeraldNative)
                                        ) {
                                            Text(
                                                text = "Cambiar a \"$upgrade\"",
                                                style = MaterialTheme.typography.labelMedium
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    }
                } else if (auditResult.wordCount > 10) {
                    Surface(
                        color = EmeraldContainer,
                        shape = RoundedCornerShape(10.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            text = "✓ ¡Excelente! Cero palabras débiles B2 en tu borrador. Tu registro léxico es 100% académico.",
                            style = MaterialTheme.typography.bodyMedium,
                            color = OnEmeraldContainer,
                            modifier = Modifier.padding(12.dp)
                        )
                    }
                }
            }
        }

        // =========================================================================
        // PASO 3: RESULTADO DEL EXAMINADOR Y MODELO BAND 9.0
        // =========================================================================
        Card(
            colors = CardDefaults.cardColors(containerColor = ObsidianSurfaceElevated),
            shape = RoundedCornerShape(18.dp),
            modifier = Modifier
                .fillMaxWidth()
                .border(1.dp, EmeraldNative.copy(alpha = 0.45f), RoundedCornerShape(18.dp))
        ) {
            Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                StepBadgeHeader(
                    stepNumber = "3",
                    title = "Calificación y Respuesta Modelo Band 9.0",
                    subtitle = "Revisa tu puntuación en tiempo real o pide una reescritura C2 a Gemini AI",
                    accentColor = EmeraldNative
                )

                Surface(
                    color = EmeraldContainer,
                    shape = RoundedCornerShape(10.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(12.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "Nota Estimada: Band ${String.format("%.1f", auditResult.estimatedBandTenths / 10.0)}",
                            style = MaterialTheme.typography.titleMedium,
                            color = OnEmeraldContainer,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = "${auditResult.detectedAdvancedStructures.size} estructuras C2",
                            style = MaterialTheme.typography.labelLarge,
                            color = OnEmeraldContainer
                        )
                    }
                }

                Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    MetricProgressBar(
                        label = "Densidad de Vocabulario C1/C2",
                        valuePercent = (auditResult.c1C2AcademicDensityPercent * 4).coerceAtMost(100),
                        displayValue = "${auditResult.c1C2AcademicDensityPercent}%"
                    )
                    MetricProgressBar(
                        label = "Complejidad Gramatical (Inversiones / Subjuntivos)",
                        valuePercent = auditResult.syntacticRangeScore,
                        displayValue = "${auditResult.syntacticRangeScore}/100"
                    )
                    MetricProgressBar(
                        label = "Cohesión y Conectores Académicos",
                        valuePercent = auditResult.cohesionScore,
                        displayValue = "${auditResult.cohesionScore}/100"
                    )
                }

                if (auditResult.detectedAdvancedStructures.isNotEmpty()) {
                    FlowRow(
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        auditResult.detectedAdvancedStructures.forEach { struct ->
                            Surface(color = EmeraldContainer, shape = RoundedCornerShape(6.dp)) {
                                Text(
                                    text = "✓ $struct",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = OnEmeraldContainer,
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                                )
                            }
                        }
                    }
                }

                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    OutlinedButton(
                        onClick = { showModelComparison = !showModelComparison },
                        modifier = Modifier.testTag("reveal_band9_model_button")
                    ) {
                        Icon(Icons.Default.Visibility, contentDescription = "Ver Modelo Band 9.0")
                        Spacer(Modifier.width(6.dp))
                        Text(if (showModelComparison) "Ocultar Modelo Band 9.0" else "Ver Párrafo Modelo Band 9.0")
                    }

                    Button(
                        onClick = {
                            viewModel.runStructuredAiExaminerAudit(
                                userDraft = essayText,
                                promptTopic = currentPrompt.promptText
                            )
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = CyanProsody),
                        modifier = Modifier.testTag("run_ai_examiner_audit_button")
                    ) {
                        Icon(Icons.Default.AutoAwesome, contentDescription = "Corrección IA")
                        Spacer(Modifier.width(6.dp))
                        Text("Corrección Profunda Gemini 3.8")
                    }
                }

                AnimatedVisibility(visible = showModelComparison) {
                    Card(
                        colors = CardDefaults.cardColors(containerColor = ObsidianSurface),
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .border(1.dp, CyanProsody, RoundedCornerShape(12.dp))
                    ) {
                        Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = "EJEMPLO OFICIAL BAND 9.0 / TOEFL 120",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = CyanProsody
                                )
                                Button(
                                    onClick = { speechEngine.speak(currentPrompt.band9ModelParagraph) },
                                    colors = ButtonDefaults.buttonColors(containerColor = CyanProsody)
                                ) {
                                    Icon(Icons.AutoMirrored.Filled.VolumeUp, contentDescription = "Escuchar Modelo")
                                    Spacer(Modifier.width(4.dp))
                                    Text("Escuchar")
                                }
                            }
                            Text(
                                text = currentPrompt.band9ModelParagraph,
                                style = MaterialTheme.typography.bodyLarge,
                                color = OnEmeraldContainer
                            )
                        }
                    }
                }

                structuredReport?.let { report ->
                    Card(
                        colors = CardDefaults.cardColors(containerColor = ObsidianSurface),
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .border(1.dp, EmeraldNative, RoundedCornerShape(12.dp))
                    ) {
                        Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = "REESCRITURA BAND 9.0 POR GEMINI AI • ${report.overallBand}",
                                    style = MaterialTheme.typography.labelMedium,
                                    color = EmeraldNative
                                )
                                OutlinedButton(onClick = { speechEngine.speak(report.c2Rewrite) }) {
                                    Icon(Icons.AutoMirrored.Filled.VolumeUp, contentDescription = "Escuchar Reescritura")
                                    Spacer(Modifier.width(4.dp))
                                    Text("Oír")
                                }
                            }
                            Text(
                                text = report.c2Rewrite,
                                style = MaterialTheme.typography.bodyLarge,
                                color = OnCyanContainer
                            )
                            Text(
                                text = "Diagnóstico: ${report.prosodyAndRegisterCritique}",
                                style = MaterialTheme.typography.bodyMedium
                            )
                        }
                    }
                }

                AiCoachInlinePanel(aiCoachState = aiCoachState, speechEngine = speechEngine)
            }
        }
    }
}

@Composable
fun MetricProgressBar(
    label: String,
    valuePercent: Int,
    displayValue: String
) {
    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(text = label, style = MaterialTheme.typography.labelSmall, color = TextSecondary)
            Text(text = displayValue, style = MaterialTheme.typography.labelSmall, color = CyanProsody)
        }
        LinearProgressIndicator(
            progress = { (valuePercent / 100f).coerceIn(0f, 1f) },
            modifier = Modifier
                .fillMaxWidth()
                .height(7.dp)
                .clip(RoundedCornerShape(4.dp)),
            color = EmeraldNative,
            trackColor = ObsidianSurface
        )
    }
}

@Composable
fun AiCoachInlinePanel(
    aiCoachState: AiCoachUiState,
    speechEngine: ProsodyAndSpeechEngine
) {
    when (aiCoachState) {
        is AiCoachUiState.Idle -> {}
        is AiCoachUiState.Loading -> {
            Text(
                text = "El Tutor Gemini está analizando tu respuesta...",
                style = MaterialTheme.typography.labelMedium,
                color = CyanProsody
            )
        }
        is AiCoachUiState.Streaming -> {
            Card(
                colors = CardDefaults.cardColors(containerColor = ObsidianSurface),
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Text(
                        text = "TUTOR GEMINI EN VIVO",
                        style = MaterialTheme.typography.labelSmall,
                        color = CyanProsody
                    )
                    Text(text = aiCoachState.text, style = MaterialTheme.typography.bodyMedium)
                }
            }
        }
        is AiCoachUiState.Success -> {
            Card(
                colors = CardDefaults.cardColors(containerColor = ObsidianSurface),
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "RESPUESTA DEL TUTOR GEMINI",
                            style = MaterialTheme.typography.labelSmall,
                            color = EmeraldNative
                        )
                        OutlinedButton(onClick = { speechEngine.speak(aiCoachState.text) }) {
                            Icon(Icons.AutoMirrored.Filled.VolumeUp, contentDescription = "Escuchar Tutor IA")
                            Spacer(Modifier.width(4.dp))
                            Text("Escuchar")
                        }
                    }
                    Text(text = aiCoachState.text, style = MaterialTheme.typography.bodyMedium)
                }
            }
        }
        is AiCoachUiState.Error -> {
            Surface(
                color = CrimsonContainer,
                shape = RoundedCornerShape(10.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier.padding(12.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Icon(Icons.Default.Warning, contentDescription = "Error IA", tint = OnCrimsonContainer)
                    Text(
                        text = aiCoachState.message,
                        style = MaterialTheme.typography.bodyMedium,
                        color = OnCrimsonContainer
                    )
                }
            }
        }
    }
}
