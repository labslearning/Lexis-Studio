package com.example.viewmodel

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.CuratedCorpus
import com.example.data.GrammarDrill
import com.example.data.LexisCloudRepository
import com.example.data.Sm2Item
import com.example.data.TelemetryLog
import com.example.domain.LocalNlpAndProceduralEngine
import com.google.firebase.Firebase
import com.google.firebase.ai.ai
import com.google.firebase.ai.type.Schema
import com.google.firebase.ai.type.generationConfig
import com.google.firebase.firestore.FirebaseFirestoreException
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.TimeoutCancellationException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import kotlinx.coroutines.withTimeout
import org.json.JSONObject

private const val TAG = "LexisStudioVM"

sealed interface CloudUiState<out T> {
    data object Loading : CloudUiState<Nothing>
    data class Success<T>(val data: T) : CloudUiState<T>
    data class Error(val message: String) : CloudUiState<Nothing>
}

sealed interface AiCoachUiState {
    data object Idle : AiCoachUiState
    data object Loading : AiCoachUiState
    data class Streaming(val text: String) : AiCoachUiState
    data class Success(val text: String) : AiCoachUiState
    data class Error(val message: String) : AiCoachUiState
}

data class StructuredAiExaminerReport(
    val overallBand: String,
    val c2Rewrite: String,
    val prosodyAndRegisterCritique: String,
    val targetCollocations: List<String>
)

class LexisStudioViewModel(
    private val repository: LexisCloudRepository,
    private val currentUserId: String
) : ViewModel() {

    val todayEpochDay: Long = System.currentTimeMillis() / (1000L * 60L * 60L * 24L)

    val sm2ItemsState: StateFlow<CloudUiState<List<Sm2Item>>> =
        repository.observeSm2Items(currentUserId)
            .map<List<Sm2Item>, CloudUiState<List<Sm2Item>>> { CloudUiState.Success(it) }
            .catch { error ->
                val firestoreError = generateSequence(error) { it.cause }
                    .filterIsInstance<FirebaseFirestoreException>()
                    .firstOrNull()
                if (firestoreError == null && error is CancellationException) throw error
                val rootError = firestoreError ?: error
                Log.w(TAG, "Error observing SM-2 items", rootError)
                emit(CloudUiState.Error(rootError.message ?: "Failed to load SM-2 Error Vault"))
            }
            .stateIn(
                scope = viewModelScope,
                started = SharingStarted.WhileSubscribed(5000L),
                initialValue = CloudUiState.Loading
            )

    val telemetryState: StateFlow<CloudUiState<List<TelemetryLog>>> =
        repository.observeTelemetryLogs(currentUserId)
            .map<List<TelemetryLog>, CloudUiState<List<TelemetryLog>>> { CloudUiState.Success(it) }
            .catch { error ->
                val firestoreError = generateSequence(error) { it.cause }
                    .filterIsInstance<FirebaseFirestoreException>()
                    .firstOrNull()
                if (firestoreError == null && error is CancellationException) throw error
                val rootError = firestoreError ?: error
                Log.w(TAG, "Error observing telemetry logs", rootError)
                emit(CloudUiState.Error(rootError.message ?: "Failed to load telemetry logs"))
            }
            .stateIn(
                scope = viewModelScope,
                started = SharingStarted.WhileSubscribed(5000L),
                initialValue = CloudUiState.Loading
            )

    private var proceduralSeed = 1
    private val _grammarDrills = MutableStateFlow(CuratedCorpus.grammarDrills)
    val grammarDrills: StateFlow<List<GrammarDrill>> = _grammarDrills.asStateFlow()

    private val _statusBanner = MutableStateFlow<String?>(null)
    val statusBanner: StateFlow<String?> = _statusBanner.asStateFlow()

    fun dismissBanner() {
        _statusBanner.value = null
    }

    fun generateTenNewProceduralDrills() {
        val fresh = LocalNlpAndProceduralEngine.generateProceduralGrammarDrills(
            seedOffset = proceduralSeed * 7,
            count = 10
        )
        proceduralSeed++
        _grammarDrills.value = fresh + CuratedCorpus.grammarDrills
        _statusBanner.value = "Synthesized 10 fresh C1/C2 procedural syntax drills from local rule matrices."
    }

    fun enqueueSm2Weakness(
        module: String,
        targetPhrase: String,
        diagnosticNote: String,
        ipa: String
    ) {
        viewModelScope.launch {
            val result = repository.addSm2Item(
                module = module,
                targetPhrase = targetPhrase,
                diagnosticNote = diagnosticNote,
                ipa = ipa,
                currentEpochDay = todayEpochDay
            )
            result.onSuccess {
                _statusBanner.value = "Added to SM-2 Daily Weakness Queue: '${targetPhrase.take(36)}...'"
            }.onFailure { e ->
                _statusBanner.value = e.localizedMessage ?: "Failed to save SM-2 item."
            }
        }
    }

    fun recordSm2Review(item: Sm2Item, qualityRating: Int) {
        viewModelScope.launch {
            val schedule = LocalNlpAndProceduralEngine.calculateSm2NextSchedule(
                current = item,
                qualityRating = qualityRating,
                todayEpochDay = todayEpochDay
            )
            val result = repository.updateSm2Review(
                itemId = item.id,
                efHundredths = schedule.efHundredths,
                intervalDays = schedule.intervalDays,
                repetitions = schedule.repetitions,
                nextReviewEpochDay = schedule.nextReviewEpochDay
            )
            result.onSuccess {
                val efFormatted = String.format("%.2f", schedule.efHundredths / 100.0)
                _statusBanner.value = "SM-2 Updated • Next interval: ${schedule.intervalDays}d (EF $efFormatted)"
            }.onFailure { e ->
                _statusBanner.value = e.localizedMessage ?: "Failed to update SM-2 schedule."
            }
        }
    }

    fun deleteSm2Item(itemId: String) {
        viewModelScope.launch {
            repository.deleteSm2Item(itemId).onFailure { e ->
                _statusBanner.value = e.localizedMessage ?: "Failed to delete SM-2 item."
            }
        }
    }

    fun logMasteryTelemetry(module: String, bandScoreTenths: Int, summary: String) {
        viewModelScope.launch {
            repository.logTelemetry(
                module = module,
                bandScoreTenths = bandScoreTenths.toLong(),
                summary = summary
            )
        }
    }

    fun importVaultJson(jsonString: String) {
        viewModelScope.launch {
            try {
                val parsed = LocalNlpAndProceduralEngine.parseImportedVaultJson(jsonString)
                for (item in parsed) {
                    repository.addSm2Item(
                        module = item.module,
                        targetPhrase = item.targetPhrase,
                        diagnosticNote = item.diagnosticNote,
                        ipa = item.ipa,
                        currentEpochDay = todayEpochDay
                    )
                }
                _statusBanner.value = "Imported ${parsed.size} SM-2 items into your cloud-synced Error Vault."
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                _statusBanner.value = "Invalid JSON format: ${e.localizedMessage ?: "Check JSON payload"}"
            }
        }
    }

    fun seedStarterWeaknessQueueIfNeeded() {
        viewModelScope.launch {
            repository.addSm2Item(
                module = "SPEAKING",
                targetPhrase = "Not only does cognitive load theory stipulate that working memory is finite...",
                diagnosticNote = "Practice C-V catenation across 'Not_only' and reduce 'does' to /dəz/.",
                ipa = "/nɒt‿ˈəʊnli dəz ˈkɒɡnətɪv ˈləʊd/",
                currentEpochDay = todayEpochDay
            )
            repository.addSm2Item(
                module = "GRAMMAR",
                targetPhrase = "Had policymakers intervened earlier, systemic repercussions might have been mitigated.",
                diagnosticNote = "Third conditional counterfactual inversion drops 'if' and fronts 'Had'.",
                ipa = "/hæd ˈpɒlɪsɪˌmeɪkəz ˌɪntəˈviːnd/",
                currentEpochDay = todayEpochDay
            )
            repository.addSm2Item(
                module = "LEXICAL",
                targetPhrase = "Exacerbate structural socioeconomic polarization",
                diagnosticNote = "C2 collocation replacing B2 'make the gap between rich and poor bigger'.",
                ipa = "/ɪɡˈzæsəbeɪt ˈstrʌktʃərəl ˌpəʊləraɪˈzeɪʃən/",
                currentEpochDay = todayEpochDay
            )
            _statusBanner.value = "Seeded 3 high-yield C1/C2 anchor items into your SM-2 Weakness Queue."
        }
    }

    private val fastCoachModel by lazy {
        Firebase.ai.generativeModel("gemini-3.5-flash-lite")
    }

    private val structuredExaminerSchema = Schema.obj(
        properties = mapOf(
            "overallBand" to Schema.string(description = "Estimated IELTS Band (e.g., Band 8.5 / TOEFL 116)"),
            "c2Rewrite" to Schema.string(description = "A Band 9.0 C2 academic rewrite of the learner's response using inversions or clefts"),
            "prosodyAndRegisterCritique" to Schema.string(description = "Socratic diagnostic on phonology, lexical register, and syntactic range"),
            "targetCollocations" to Schema.array(
                items = Schema.string(),
                description = "3 high-value C2 academic collocations to memorize"
            )
        )
    )

    private val structuredExaminerModel by lazy {
        Firebase.ai.generativeModel(
            modelName = "gemini-3.8-flash",
            generationConfig = generationConfig {
                responseMimeType = "application/json"
                responseSchema = structuredExaminerSchema
            }
        )
    }

    private val _aiCoachState = MutableStateFlow<AiCoachUiState>(AiCoachUiState.Idle)
    val aiCoachState: StateFlow<AiCoachUiState> = _aiCoachState.asStateFlow()

    private val _structuredReport = MutableStateFlow<StructuredAiExaminerReport?>(null)
    val structuredReport: StateFlow<StructuredAiExaminerReport?> = _structuredReport.asStateFlow()

    fun streamLiveSocraticCoaching(userUtteranceOrDraft: String, contextMode: String) {
        if (userUtteranceOrDraft.isBlank()) return
        viewModelScope.launch {
            _aiCoachState.value = AiCoachUiState.Loading
            val accumulated = StringBuilder()
            val prompt = """
                You are an Elite IELTS Band 9.0 & TOEFL iBT 118+ Lead Examiner in 'Lexis Studio'.
                Context Module: $contextMode
                Learner Input: "$userUtteranceOrDraft"
                
                Provide a brisk, high-density Socratic coaching response:
                1. Identify any B2 register drops, phonological traps, or missed syntactic inversions.
                2. Provide a Band 9.0 C2 upgrade with IPA prosodic chunking (mark primary stress ˈ and linking _).
                3. Pose one follow-up C2 IELTS Part 3 abstract question to continue the live dialogue.
            """.trimIndent()
            try {
                withTimeout(60_000L) {
                    fastCoachModel.generateContentStream(prompt).collect { chunk ->
                        val text = chunk.text.orEmpty()
                        accumulated.append(text)
                        _aiCoachState.value = AiCoachUiState.Streaming(accumulated.toString())
                    }
                }
                if (accumulated.isNotBlank()) {
                    _aiCoachState.value = AiCoachUiState.Success(accumulated.toString())
                } else {
                    _aiCoachState.value = AiCoachUiState.Error("Model returned an empty response.")
                }
            } catch (e: TimeoutCancellationException) {
                Log.e(TAG, "AI Coaching stream timed out", e)
                _aiCoachState.value = AiCoachUiState.Error("Coaching stream timed out after 60 seconds. Please try again.")
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Log.e(TAG, "Firebase AI coaching stream failed", e)
                _aiCoachState.value = AiCoachUiState.Error(e.localizedMessage ?: "AI Coaching request failed.")
            }
        }
    }

    fun runStructuredAiExaminerAudit(userDraft: String, promptTopic: String) {
        if (userDraft.isBlank()) return
        viewModelScope.launch {
            _aiCoachState.value = AiCoachUiState.Loading
            _structuredReport.value = null
            val prompt = """
                Evaluate this IELTS Task 2 / TOEFL Academic response on the topic: "$promptTopic".
                Learner text: "$userDraft"
                Return a rigorous Band 9.0 C2 rewrite, Socratic critique, and 3 C2 academic collocations.
            """.trimIndent()
            try {
                val response = withTimeout(60_000L) {
                    structuredExaminerModel.generateContent(prompt)
                }
                val jsonString = response.text ?: throw IllegalStateException("Model returned empty JSON response.")
                val json = JSONObject(jsonString)
                val band = json.optString("overallBand", "Band 8.5")
                val rewrite = json.optString("c2Rewrite", "")
                val critique = json.optString("prosodyAndRegisterCritique", "")
                val collocationsArr = json.optJSONArray("targetCollocations")
                val collocations = mutableListOf<String>()
                if (collocationsArr != null) {
                    for (i in 0 until collocationsArr.length()) {
                        collocations.add(collocationsArr.getString(i))
                    }
                }
                val report = StructuredAiExaminerReport(
                    overallBand = band,
                    c2Rewrite = rewrite,
                    prosodyAndRegisterCritique = critique,
                    targetCollocations = collocations
                )
                _structuredReport.value = report
                _aiCoachState.value = AiCoachUiState.Success("Completed Deep AI Examiner Audit ($band)")
            } catch (e: TimeoutCancellationException) {
                Log.e(TAG, "Structured AI audit timed out", e)
                _aiCoachState.value = AiCoachUiState.Error("AI Examiner Audit timed out after 60 seconds.")
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Log.e(TAG, "Structured AI audit failed", e)
                _aiCoachState.value = AiCoachUiState.Error(e.localizedMessage ?: "Structured AI Examiner Audit failed.")
            }
        }
    }
}
