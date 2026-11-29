package com.example.domain

import com.example.data.GrammarCategory
import com.example.data.GrammarDrill
import com.example.data.Sm2Item
import com.example.data.SpeakingDrill
import org.json.JSONArray
import org.json.JSONObject
import kotlin.math.abs
import kotlin.math.max
import kotlin.math.min
import kotlin.math.roundToInt

enum class WordAuditStatus {
    NATIVE_MATCH,
    PHONETIC_DRIFT,
    MISSED_OR_TRAP
}

data class AuditedWord(
    val targetWord: String,
    val spokenWord: String?,
    val status: WordAuditStatus,
    val microDiagnostic: String?
)

data class SpeakingAuditResult(
    val wordAudits: List<AuditedWord>,
    val accuracyPercent: Int,
    val estimatedWpm: Int,
    val detectedFillers: List<String>,
    val socraticDiagnostics: List<String>,
    val estimatedBandTenths: Int,
    val weakWordsToDrill: List<String>
)

data class WeakWordReplacement(
    val weakWord: String,
    val c1C2Upgrades: List<String>,
    val explanation: String
)

data class WritingAuditResult(
    val wordCount: Int,
    val sentenceCount: Int,
    val c1C2AcademicDensityPercent: Int,
    val syntacticRangeScore: Int,
    val cohesionScore: Int,
    val estimatedBandTenths: Int,
    val detectedAdvancedStructures: List<String>,
    val detectedWeakWords: List<WeakWordReplacement>,
    val examinerFeedback: List<String>
)

object LocalNlpAndProceduralEngine {

    private val b2WeakFillers = mapOf(
        "very" to listOf("profoundly", "markedly", "precipitously", "exponentially"),
        "good" to listOf("efficacious", "salutary", "beneficial", "advantageous"),
        "bad" to listOf("deleterious", "detrimental", "pernicious", "adverse"),
        "big" to listOf("substantial", "far-reaching", "monumental", "pronounced"),
        "small" to listOf("marginal", "negligible", "incremental", "modest"),
        "thing" to listOf("phenomenon", "determinant", "dimension", "imperative"),
        "things" to listOf("considerations", "ramifications", "parameters", "facets"),
        "think" to listOf("posit", "contend", "postulate", "maintain"),
        "many" to listOf("a multitude of", "myriad", "manifold", "pervasive"),
        "lot" to listOf("a preponderance of", "substantial", "considerable"),
        "get" to listOf("acquire", "attain", "garner", "procure"),
        "make" to listOf("engender", "precipitate", "catalyze", "foster"),
        "show" to listOf("elucidate", "corroborate", "demonstrate", "underscore"),
        "problem" to listOf("predicament", "conundrum", "impediment", "pathology"),
        "important" to listOf("paramount", "indispensable", "pivotal", "imperative")
    )

    private val c1C2AcademicLexicon = setOf(
        "albeit", "notwithstanding", "insofar", "ubiquitous", "proliferation", "exacerbate",
        "exacerbates", "mitigate", "mitigated", "systemic", "repercussions", "socioeconomic",
        "disparities", "empirical", "hypothesis", "plausible", "methodological", "tenuous",
        "epistemic", "consensus", "ostensibly", "benevolent", "rhetoric", "disproportionately",
        "conflate", "causation", "trajectory", "scrutinizing", "bureaucracy", "entrenched",
        "paradigm", "anthropogenic", "elucidates", "dissonance", "reciprocity", "disparate",
        "precipitously", "neuroplasticity", "cosmopolitanism", "engenders", "atomization",
        "commodification", "pedagogical", "autonomy", "meritocratic", "redistributive",
        "polarization", "deleterious", "corroborates", "inextricable", "nexus", "circumscribe",
        "statutory", "metacognitive", "irrevocable", "attrition", "prophylactic", "recidivism",
        "precarity", "homogenization", "agglomeration", "moratorium", "stratification",
        "opacity", "adjudication", "caprice", "monopolistic", "insolvency", "trilemma",
        "subterranean", "senescence", "gerontocratic", "panoptic", "paternalism"
    )

    private val spokenFillers = setOf(
        "um", "uh", "erm", "like", "basically", "actually", "literally", "stuff", "thing", "very"
    )

    fun auditSpokenAttempt(
        drill: SpeakingDrill,
        spokenTranscript: String,
        durationSeconds: Float
    ): SpeakingAuditResult {
        val targetTokens = tokenize(drill.targetSentence)
        val spokenTokens = tokenize(spokenTranscript)

        val safeDuration = max(2.0f, durationSeconds)
        val wpm = ((spokenTokens.size / safeDuration) * 60f).roundToInt().coerceIn(0, 240)

        val fillersFound = spokenTokens.filter { it in spokenFillers }.distinct()
        val usedSpokenIndices = mutableSetOf<Int>()
        val audits = mutableListOf<AuditedWord>()
        val diagnostics = mutableListOf<String>()
        val weakWords = mutableListOf<String>()

        for (target in targetTokens) {
            var bestIdx = -1
            var bestStatus = WordAuditStatus.MISSED_OR_TRAP

            for ((idx, spoken) in spokenTokens.withIndex()) {
                if (idx in usedSpokenIndices) continue
                if (spoken == target) {
                    bestIdx = idx
                    bestStatus = WordAuditStatus.NATIVE_MATCH
                    break
                }
                val dist = levenshtein(target, spoken)
                val maxLen = max(target.length, spoken.length)
                val skelMatch = phoneticSkeleton(target) == phoneticSkeleton(spoken)
                if (skelMatch || (maxLen >= 4 && dist <= 2)) {
                    bestIdx = idx
                    bestStatus = WordAuditStatus.PHONETIC_DRIFT
                }
            }

            if (bestIdx != -1) {
                usedSpokenIndices.add(bestIdx)
            }

            val spokenMatch = if (bestIdx != -1) spokenTokens[bestIdx] else null
            val microNote = when (bestStatus) {
                WordAuditStatus.NATIVE_MATCH -> null
                WordAuditStatus.PHONETIC_DRIFT -> diagnosePhoneticDrift(target, spokenMatch ?: "")
                WordAuditStatus.MISSED_OR_TRAP -> {
                    if (target.length >= 5 || target in drill.targetKeywords) {
                        "Omitted or distorted C1/C2 anchor '$target'. Check nuclear stress and syllable reduction."
                    } else null
                }
            }

            if (bestStatus != WordAuditStatus.NATIVE_MATCH && (target.length >= 5 || target in drill.targetKeywords)) {
                weakWords.add(target)
            }
            if (microNote != null && diagnostics.size < 4) {
                diagnostics.add(microNote)
            }

            audits.add(
                AuditedWord(
                    targetWord = target,
                    spokenWord = spokenMatch,
                    status = bestStatus,
                    microDiagnostic = microNote
                )
            )
        }

        val nativeCount = audits.count { it.status == WordAuditStatus.NATIVE_MATCH }
        val driftCount = audits.count { it.status == WordAuditStatus.PHONETIC_DRIFT }
        val total = max(1, audits.size)
        val weightedAccuracy = (((nativeCount * 1.0 + driftCount * 0.6) / total) * 100.0).roundToInt().coerceIn(0, 100)

        if (wpm in 1..105) {
            diagnostics.add("Cadence Alert ($wpm WPM): IELTS Band 8.5–9.0 requires 130–160 WPM stress-timed flow. Link function words into prosodic chunks.")
        } else if (wpm > 175) {
            diagnostics.add("Cadence Alert ($wpm WPM): Rushed delivery obscures nuclear stress and consonant clusters. Pause at '|' breath-group boundaries.")
        }
        if (fillersFound.isNotEmpty()) {
            diagnostics.add("Register Drop: Detected B2 fillers (${fillersFound.joinToString(", ")}). Replace vocalized pauses with silent breath-group transitions.")
        }
        if (diagnostics.isEmpty()) {
            diagnostics.add("Band 9.0 Prosodic Precision: Clean C-V catenation, accurate schwa reduction, and authoritative nuclear stress.")
        }

        val rawBandTenths = when {
            weightedAccuracy >= 92 && fillersFound.isEmpty() && wpm in 120..170 -> 90
            weightedAccuracy >= 84 && fillersFound.size <= 1 -> 85
            weightedAccuracy >= 74 -> 80
            weightedAccuracy >= 62 -> 75
            weightedAccuracy >= 48 -> 70
            else -> 65
        }

        return SpeakingAuditResult(
            wordAudits = audits,
            accuracyPercent = weightedAccuracy,
            estimatedWpm = wpm,
            detectedFillers = fillersFound,
            socraticDiagnostics = diagnostics,
            estimatedBandTenths = rawBandTenths,
            weakWordsToDrill = weakWords.distinct()
        )
    }

    private fun diagnosePhoneticDrift(target: String, spoken: String): String {
        return when {
            target.startsWith("st") || target.startsWith("sp") || target.startsWith("sc") ->
                "Cluster Drift on '$target' (heard '$spoken'): Avoid epenthetic /e/ before initial /s/-clusters; initiate airflow directly on unvoiced /s/."
            target.contains("th") ->
                "Dental Fricative Drift on '$target' (heard '$spoken'): Maintain interdental tongue placement for /θ/ and /ð/ rather than alveolar /t/ or /d/."
            target.endsWith("ed") ->
                "Morphophonemic -ed Ending on '$target' (heard '$spoken'): Assimilate past suffix to /t/, /d/, or /ɪd/ without adding an extra syllable after non-alveolar stops."
            target.length >= 8 ->
                "Polysyllabic Stress Drift on '$target' (heard '$spoken'): Anchor primary stress and reduce unstressed vowels to schwa /ə/."
            else ->
                "Vowel Quality Drift on '$target' (heard '$spoken'): Contrast tense /iː/ vs. lax /ɪ/ and maintain crisp final consonant closure."
        }
    }

    fun auditWritingSample(text: String): WritingAuditResult {
        val trimmed = text.trim()
        if (trimmed.isEmpty()) {
            return WritingAuditResult(
                wordCount = 0,
                sentenceCount = 0,
                c1C2AcademicDensityPercent = 0,
                syntacticRangeScore = 0,
                cohesionScore = 0,
                estimatedBandTenths = 60,
                detectedAdvancedStructures = emptyList(),
                detectedWeakWords = emptyList(),
                examinerFeedback = listOf("Begin typing or insert a diagnostic C1/C2 draft to run the real-time Examiner Audit.")
            )
        }

        val words = tokenize(trimmed)
        val wordCount = words.size
        val sentences = trimmed.split(Regex("[.!?]+")).map { it.trim() }.filter { it.isNotEmpty() }
        val sentenceCount = max(1, sentences.size)

        val academicMatches = words.count { it in c1C2AcademicLexicon || it.length >= 10 }
        val academicDensity = ((academicMatches.toDouble() / max(1, wordCount)) * 100.0).roundToInt().coerceIn(0, 100)

        val lower = trimmed.lowercase()
        val structures = mutableListOf<String>()

        if (Regex("\\b(not only|seldom|rarely|never before|little did|not until|scarcely had|no sooner|only by)\\b").containsMatchIn(lower)) {
            structures.add("Negative / Restrictive Inversion")
        }
        if (Regex("\\b(were [a-z]+ to|had [a-z]+ (not )?[a-z]+ed|should policymakers|should international)\\b").containsMatchIn(lower)) {
            structures.add("Counterfactual Subjunctive")
        }
        if (Regex("\\b(it is precisely|what (underpins|warrants|exacerbates|distinguishes|undermines))\\b").containsMatchIn(lower)) {
            structures.add("Cleft / Pseudo-Cleft Emphasis")
        }
        if (Regex("\\b(albeit|notwithstanding|insofar as|ostensibly|arguably|to the extent that)\\b").containsMatchIn(lower)) {
            structures.add("Epistemic Hedging & Concession")
        }
        if (Regex("\\b([a-z]+tion of|[a-z]+ment of|proliferation of|commodification of|erosion of)\\b").containsMatchIn(lower)) {
            structures.add("Academic Nominalization")
        }
        if (Regex("\\b(consequently|conversely|whereas|thereby|henceforth|nonetheless|simultaneously)\\b").containsMatchIn(lower)) {
            structures.add("C1/C2 Discourse Cohesion Marker")
        }

        val weakFound = mutableListOf<WeakWordReplacement>()
        for ((weak, upgrades) in b2WeakFillers) {
            if (words.contains(weak)) {
                weakFound.add(
                    WeakWordReplacement(
                        weakWord = weak,
                        c1C2Upgrades = upgrades,
                        explanation = "B2 Register Drop ('$weak'): Upgrade to precise C1/C2 academic collocation (${upgrades.take(2).joinToString(" / ")})."
                    )
                )
            }
        }

        val syntacticScore = min(100, (structures.size * 18) + min(28, (wordCount / sentenceCount)))
        val cohesionMarkersCount = Regex("\\b(notwithstanding|albeit|insofar|consequently|conversely|whereas|furthermore|moreover|thereby|nevertheless)\\b")
            .findAll(lower).count()
        val cohesionScore = min(100, 45 + (cohesionMarkersCount * 14) + (if (sentenceCount >= 3) 15 else 0))

        val penalty = weakFound.size * 3
        val bandTenths = when {
            structures.size >= 3 && academicDensity >= 16 && weakFound.isEmpty() && wordCount >= 45 -> 90
            structures.size >= 2 && academicDensity >= 12 && weakFound.size <= 1 -> 85
            structures.size >= 1 && academicDensity >= 9 -> (80 - min(5, penalty))
            academicDensity >= 6 -> (75 - min(5, penalty))
            else -> 65
        }.coerceIn(60, 90)

        val feedback = mutableListOf<String>()
        if (structures.isEmpty()) {
            feedback.add("Syntactic Gap: No C1/C2 inversions, clefts, or subjunctives detected. Deploy 'Not only does...', 'Were policymakers to...', or 'It is precisely... that...' to unlock Band 8.5+.")
        } else {
            feedback.add("Syntactic Strength: Verified ${structures.size} advanced C1/C2 grammatical constructions (${structures.joinToString(", ")}).")
        }
        if (weakFound.isNotEmpty()) {
            feedback.add("Lexical Register Alert: ${weakFound.size} B2 weak words detected. Tap any highlighted amber chip below to inject an instant C1/C2 upgrade.")
        } else {
            feedback.add("Lexical Resource: Zero B2 weak fillers detected; high academic register density ($academicDensity%).")
        }

        return WritingAuditResult(
            wordCount = wordCount,
            sentenceCount = sentenceCount,
            c1C2AcademicDensityPercent = academicDensity,
            syntacticRangeScore = syntacticScore,
            cohesionScore = cohesionScore,
            estimatedBandTenths = bandTenths,
            detectedAdvancedStructures = structures,
            detectedWeakWords = weakFound,
            examinerFeedback = feedback
        )
    }

    private val proceduralSubjects = listOf(
        Triple("regulatory authorities", "enforced antitrust mandates", "monopolistic consolidation proliferated"),
        Triple("central banks", "curbed speculative liquidity", "asset inflation destabilized housing markets"),
        Triple("municipal planners", "prioritized inclusionary zoning", "spatial segregation intensified across megacities"),
        Triple("bioethics committees", "instituted a germline moratorium", "commercial augmentation outpaced statutory oversight"),
        Triple("educational ministries", "reformed rote assessment paradigms", "metacognitive autonomy stagnated in secondary schools"),
        Triple("multilateral treaties", "levied carbon border adjustments", "industrial free-riding undermined decarbonization"),
        Triple("algorithmic auditors", "scrutinized training datasets", "predictive sentencing codified historical bias"),
        Triple("public health agencies", "subsidized prophylactic interventions", "tertiary hospital infrastructure reached saturation"),
        Triple("sovereign wealth funds", "divested from extractive hydrocarbons", "renewable grid parity accelerated globally"),
        Triple("epidemiological models", "accounted for asymptomatic vectors", "containment protocols proved adequate")
    )

    fun generateProceduralGrammarDrills(seedOffset: Int, count: Int = 10): List<GrammarDrill> {
        val generated = mutableListOf<GrammarDrill>()
        val categories = GrammarCategory.entries
        for (i in 0 until count) {
            val idx = (seedOffset + i) % proceduralSubjects.size
            val (subject, actionPast, resultClause) = proceduralSubjects[idx]
            val category = categories[(seedOffset + i) % categories.size]
            val drillId = "proc_${seedOffset}_$i"

            val drill = when (category) {
                GrammarCategory.NEGATIVE_INVERSION -> GrammarDrill(
                    id = drillId,
                    category = category,
                    b2BaseSentence = "Only after $subject $actionPast did $resultClause.",
                    instruction = "Transform into a fronted 'Not until...' restrictive inversion:",
                    targetC2Sentence = "Not until $subject $actionPast did ${resultClause.replace("ed ", " ")}.",
                    acceptableVariants = listOf(
                        "Not until $subject $actionPast did $resultClause",
                        "Seldom have $subject $actionPast"
                    ),
                    requiredTrigger = "not until",
                    socraticDiagnostic = "Procedural Matrix [Negative Inversion]: Fronting 'Not until [Subordinate Clause]' requires auxiliary inversion ('did / have / was') in the main matrix clause.",
                    ipaChunk = "/nɒt ʌnˈtɪl ... dɪd/",
                    isProcedural = true
                )
                GrammarCategory.COUNTERFACTUAL -> GrammarDrill(
                    id = drillId,
                    category = category,
                    b2BaseSentence = "If $subject had $actionPast earlier, $resultClause would have been mitigated.",
                    instruction = "Rewrite as an 'If'-less Third Conditional counterfactual subjunctive starting with 'Had...':",
                    targetC2Sentence = "Had $subject $actionPast earlier, $resultClause would have been mitigated.",
                    acceptableVariants = listOf(
                        "Had $subject $actionPast earlier, $resultClause would have been mitigated"
                    ),
                    requiredTrigger = "had $subject",
                    socraticDiagnostic = "Procedural Matrix [Counterfactual Subjunctive]: Fronting 'Had + [$subject] + [Past Participle]' eliminates 'if' and signals C2 academic register.",
                    ipaChunk = "/hæd ... wʊd‿əv bɪn ˈmɪtɪɡeɪtɪd/",
                    isProcedural = true
                )
                GrammarCategory.CLEFT_EMPHASIS -> GrammarDrill(
                    id = drillId,
                    category = category,
                    b2BaseSentence = "The failure of $subject to act explained why $resultClause.",
                    instruction = "Reframe as an emphatic It-cleft starting with 'It was precisely the failure of...':",
                    targetC2Sentence = "It was precisely the failure of $subject to act that ensured $resultClause.",
                    acceptableVariants = listOf(
                        "It was precisely the failure of $subject to act that ensured $resultClause",
                        "It was precisely the failure of $subject that ensured $resultClause"
                    ),
                    requiredTrigger = "it was precisely",
                    socraticDiagnostic = "Procedural Matrix [Cleft Emphasis]: 'It was precisely [Noun Phrase] that [Clause]' isolates causal responsibility for IELTS Band 9.0 coherence.",
                    ipaChunk = "/ɪt wɒz prɪˈsaɪsli ... ðət/",
                    isProcedural = true
                )
                GrammarCategory.PARTICIPLE_NOMINAL -> GrammarDrill(
                    id = drillId,
                    category = category,
                    b2BaseSentence = "Because $subject had $actionPast, they reshaped the institutional landscape.",
                    instruction = "Compress the causal clause into a perfect participle clause ('Having...'):",
                    targetC2Sentence = "Having $actionPast, $subject reshaped the institutional landscape.",
                    acceptableVariants = listOf(
                        "Having $actionPast, $subject reshaped the institutional landscape"
                    ),
                    requiredTrigger = "having ",
                    socraticDiagnostic = "Procedural Matrix [Perfect Participle]: 'Having + [Past Participle]' expresses anterior causality concisely without finite subordinating conjunctions.",
                    ipaChunk = "/ˈhævɪŋ ... rɪˈʃeɪpt/",
                    isProcedural = true
                )
                GrammarCategory.EPISTEMIC_HEDGING -> GrammarDrill(
                    id = drillId,
                    category = category,
                    b2BaseSentence = "Even though $subject $actionPast, $resultClause.",
                    instruction = "Elevate register using a concessive 'Notwithstanding the fact that...' or 'Albeit...' construction:",
                    targetC2Sentence = "Notwithstanding the fact that $subject $actionPast, $resultClause.",
                    acceptableVariants = listOf(
                        "Notwithstanding the fact that $subject $actionPast, $resultClause",
                        "Insofar as $subject $actionPast, $resultClause"
                    ),
                    requiredTrigger = "notwithstanding",
                    socraticDiagnostic = "Procedural Matrix [Epistemic Concession]: 'Notwithstanding' frames counter-arguments authoritatively before pivoting to your main thesis.",
                    ipaChunk = "/ˌnɒtwɪθˈstændɪŋ ðə fækt ðət/",
                    isProcedural = true
                )
            }
            generated.add(drill)
        }
        return generated
    }

    data class Sm2UpdateOutput(
        val efHundredths: Long,
        val intervalDays: Long,
        val repetitions: Long,
        val nextReviewEpochDay: Long
    )

    fun calculateSm2NextSchedule(
        current: Sm2Item,
        qualityRating: Int,
        todayEpochDay: Long
    ): Sm2UpdateOutput {
        val q = qualityRating.coerceIn(0, 5)
        val currentEf = current.efHundredths / 100.0
        val newEf = max(
            1.30,
            min(3.50, currentEf + (0.1 - (5 - q) * (0.08 + (5 - q) * 0.02)))
        )
        val newEfHundredths = (newEf * 100.0).roundToInt().toLong().coerceIn(130L, 350L)

        val (newReps, newInterval) = if (q < 3) {
            0L to 1L
        } else {
            val reps = current.repetitions + 1L
            val interval = when (reps) {
                1L -> 1L
                2L -> 3L
                else -> (current.intervalDays * newEf).roundToInt().toLong().coerceIn(4L, 3650L)
            }
            reps to interval
        }

        return Sm2UpdateOutput(
            efHundredths = newEfHundredths,
            intervalDays = newInterval,
            repetitions = newReps,
            nextReviewEpochDay = (todayEpochDay + newInterval).coerceIn(0L, 100000L)
        )
    }

    fun exportVaultToJson(items: List<Sm2Item>): String {
        val array = JSONArray()
        for (item in items) {
            val obj = JSONObject().apply {
                put("module", item.module)
                put("targetPhrase", item.targetPhrase)
                put("diagnosticNote", item.diagnosticNote)
                put("ipa", item.ipa)
                put("efHundredths", item.efHundredths)
                put("intervalDays", item.intervalDays)
                put("repetitions", item.repetitions)
                put("nextReviewEpochDay", item.nextReviewEpochDay)
            }
            array.put(obj)
        }
        return JSONObject().apply {
            put("app", "Lexis Studio C1/C2")
            put("version", 1)
            put("items", array)
        }.toString(2)
    }

    fun parseImportedVaultJson(jsonString: String): List<Sm2Item> {
        val root = JSONObject(jsonString)
        val array = root.getJSONArray("items")
        val list = mutableListOf<Sm2Item>()
        for (i in 0 until array.length()) {
            val obj = array.getJSONObject(i)
            list.add(
                Sm2Item(
                    module = obj.optString("module", "SPEAKING"),
                    targetPhrase = obj.optString("targetPhrase", ""),
                    diagnosticNote = obj.optString("diagnosticNote", ""),
                    ipa = obj.optString("ipa", ""),
                    efHundredths = obj.optLong("efHundredths", 250L),
                    intervalDays = obj.optLong("intervalDays", 1L),
                    repetitions = obj.optLong("repetitions", 0L),
                    nextReviewEpochDay = obj.optLong("nextReviewEpochDay", 0L)
                )
            )
        }
        return list.filter { it.targetPhrase.isNotBlank() }
    }

    fun tokenize(text: String): List<String> =
        text.lowercase()
            .replace(Regex("[^a-z0-9'\\s-]"), " ")
            .split(Regex("\\s+"))
            .filter { it.isNotBlank() }

    fun phoneticSkeleton(word: String): String {
        val w = word.lowercase().trim()
        if (w.isEmpty()) return ""
        val first = w.first()
        val consonants = w.drop(1)
            .replace("ph", "f")
            .replace("tion", "shn")
            .replace("sion", "zhn")
            .replace("ght", "t")
            .replace("ck", "k")
            .replace(Regex("[aeiouy]"), "")
            .replace(Regex("(.)\\1+"), "$1")
        return "$first$consonants"
    }

    fun levenshtein(a: String, b: String): Int {
        if (a == b) return 0
        if (a.isEmpty()) return b.length
        if (b.isEmpty()) return a.length
        if (abs(a.length - b.length) > 6) return abs(a.length - b.length)

        val prev = IntArray(b.length + 1) { it }
        val curr = IntArray(b.length + 1)
        for (i in 1..a.length) {
            curr[0] = i
            for (j in 1..b.length) {
                val cost = if (a[i - 1] == b[j - 1]) 0 else 1
                curr[j] = min(min(curr[j - 1] + 1, prev[j] + 1), prev[j - 1] + cost)
            }
            System.arraycopy(curr, 0, prev, 0, b.length + 1)
        }
        return prev[b.length]
    }
}
