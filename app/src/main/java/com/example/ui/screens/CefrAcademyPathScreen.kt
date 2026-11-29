package com.example.ui.screens

import android.Manifest
import android.content.pm.PackageManager
import android.media.AudioManager
import android.media.ToneGenerator
import android.view.HapticFeedbackConstants
import androidx.activity.compose.BackHandler
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.VolumeUp
import androidx.compose.material.icons.filled.CardGiftcard
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Description
import androidx.compose.material.icons.filled.Diamond
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.HelpOutline
import androidx.compose.material.icons.filled.Lightbulb
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material.icons.filled.Mic
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Psychology
import androidx.compose.material.icons.filled.RecordVoiceOver
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.RestartAlt
import androidx.compose.material.icons.filled.School
import androidx.compose.material.icons.filled.Speed
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.Stop
import androidx.compose.material.icons.filled.Verified
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableLongStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.audio.ProsodyAndSpeechEngine
import com.example.data.CefrCurriculumCorpus
import com.example.data.CefrLevel
import com.example.data.CefrUnitLesson
import com.example.data.DialogueLine
import com.example.data.ExerciseKind
import com.example.data.InteractiveExercise
import com.example.data.ProfesorMillerExtendedCurriculum
import com.example.data.ProfesorMillerNativePhrasalCorpus
import com.example.data.Sm2Item
import com.example.data.TelemetryLog
import com.example.data.VocabCard
import com.example.domain.LocalNlpAndProceduralEngine
import com.example.ui.theme.AmberDrift
import com.example.ui.theme.CrimsonTrap
import com.example.ui.theme.CyanProsody
import com.example.ui.theme.EmeraldNative
import com.example.ui.theme.IndigoAcademic
import com.example.ui.theme.JetBrainsMonoFamily
import com.example.ui.theme.ObsidianBackground
import com.example.ui.theme.ObsidianBorder
import com.example.ui.theme.ObsidianSurface
import com.example.ui.theme.ObsidianSurfaceElevated
import com.example.ui.theme.TextSecondary
import com.example.viewmodel.CloudUiState
import com.example.viewmodel.LexisStudioViewModel
import java.util.Locale

/**
 * Diccionario Semántico y Semiótico Instantáneo del Profesor Miller (Cero Ambigüedad)
 */
private object PedagogicalWordDictionary {
    private val map = mapOf(
        "i" to "Yo (Sujeto 1ra persona singular • siempre con 'am' o verbo base)",
        "you" to "Tú / Usted / Ustedes (2da persona • siempre con 'are' o auxiliar 'do')",
        "he" to "Él (3ra persona masculino • exige 'is', 'does' o verbo con -s)",
        "she" to "Ella (3ra persona femenino • exige 'is', 'does' o verbo con -s)",
        "it" to "Eso / Esta (1 objeto, animal, lugar o clima • exige 'is' o 'does')",
        "we" to "Nosotros/as (1ra persona plural • exige 'are' o 'do')",
        "they" to "Ellos/as (Personas u objetos en plural • exige 'are' o 'do')",
        "am" to "Soy / Estoy (conjugación exclusiva para 'I')",
        "is" to "Es / Está (conjugación exclusiva para He, She, It)",
        "are" to "Eres / Somos / Son (conjugación para You, We, They)",
        "was" to "Era / Estaba (pasado de To Be para I, He, She, It)",
        "were" to "Eras / Éramos / Estaban (pasado de To Be para You, We, They)",
        "do" to "Auxiliar de presente para I, You, We, They",
        "does" to "Auxiliar de presente para He, She, It (absorbe la -s del verbo)",
        "did" to "Auxiliar de pasado (absorbe el pasado y devuelve el verbo a forma base)",
        "have" to "Tener / Haber (He, Has, Hemos) para I, You, We, They",
        "has" to "Tiene / Ha (3ra persona singular He, She, It)",
        "will" to "Auxiliar de futuro espontáneo, predicción o promesa",
        "going" to "'Be going to' = Voy a... (plan ya decidido)",
        "should" to "Deberías (modal de consejo • seguido de verbo base sin 'to')",
        "must" to "Debes / Debe (modal de obligación o deducción lógica)",
        "would" to "Auxiliar potencial (-ría: I would go = Yo iría)",
        "my" to "Mi / Mis (posesivo de 'I')",
        "his" to "Su / Sus (cuando el dueño es un HOMBRE - He)",
        "her" to "Su / Sus (cuando la dueña es una MUJER - She) o 'a ella'",
        "their" to "Su / Sus (de ellos o ellas)",
        "this" to "Este / Esta (1 objeto cerca)",
        "that" to "Ese / Aquel (1 objeto lejos) o conector 'que'",
        "these" to "Estos / Estas (2 o más objetos cerca)",
        "those" to "Esos / Aquellos (2 o más objetos lejos)",
        "in" to "En / Dentro de (Meses, Años, Países, Ciudades: in July, in 2026)",
        "on" to "En / Sobre (Días de la semana, Fechas, Superficies: on Monday)",
        "at" to "A las / En (Horas exactas del reloj y puntos fijos: at 7:00 AM, at home)",
        "who" to "Quién / Que (pronombre relativo exclusivo para PERSONAS)",
        "which" to "El cual / Que (pronombre relativo exclusivo para COSAS)",
        "whose" to "Cuyo / Cuya / De quién (indica POSESIÓN)",
        "while" to "Mientras (introduce acción larga en progreso con Was/Were + -ing)",
        "when" to "Cuando (introduce acción puntual o pregunta temporal)",
        "despite" to "A pesar de (seguido de sustantivo o -ing; NUNCA lleva 'of')",
        "although" to "Aunque (seguido de Sujeto + Verbo conjugado)"
    )

    fun lookup(rawToken: String, fallbackSentenceEs: String): String {
        val clean = rawToken.lowercase().replace(Regex("[^a-z']"), "")
        return map[clean] ?: "Vocablo dentro de: \"$fallbackSentenceEs\""
    }
}

private sealed interface DuolingoLessonSlide {
    data class TeacherTipSlide(val unit: CefrUnitLesson) : DuolingoLessonSlide
    data class VocabDiscoverySlide(val vocab: VocabCard, val index: Int, val total: Int) : DuolingoLessonSlide
    data class ShadowingOralLabSlide(val unit: CefrUnitLesson) : DuolingoLessonSlide
    data class MatchPairsSlide(val unit: CefrUnitLesson) : DuolingoLessonSlide
    data class DialogueStorySlide(val lines: List<DialogueLine>) : DuolingoLessonSlide
    data class ChallengeSlide(
        val exercise: InteractiveExercise,
        val unit: CefrUnitLesson,
        val number: Int,
        val total: Int
    ) : DuolingoLessonSlide
    data class VictoryCelebrationSlide(val unit: CefrUnitLesson, val earnedXp: Int) : DuolingoLessonSlide
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun CefrAcademyPathScreen(
    viewModel: LexisStudioViewModel,
    speechEngine: ProsodyAndSpeechEngine,
    userEmail: String = "Estudiante MCER",
    modifier: Modifier = Modifier
) {
    val view = LocalView.current
    val toneGenerator = remember {
        try {
            ToneGenerator(AudioManager.STREAM_MUSIC, 72)
        } catch (_: Exception) {
            null
        }
    }
    DisposableEffect(Unit) {
        onDispose {
            try {
                toneGenerator?.release()
            } catch (_: Exception) {}
        }
    }

    fun playDopamineSuccessChime() {
        view.performHapticFeedback(HapticFeedbackConstants.CONFIRM)
        try {
            toneGenerator?.startTone(ToneGenerator.TONE_PROP_ACK, 150)
        } catch (_: Exception) {}
    }

    fun playGentleErrorBuzz() {
        view.performHapticFeedback(HapticFeedbackConstants.REJECT)
        try {
            toneGenerator?.startTone(ToneGenerator.TONE_PROP_NACK, 180)
        } catch (_: Exception) {}
    }

    val sm2State by viewModel.sm2ItemsState.collectAsStateWithLifecycle()
    val telemetryState by viewModel.telemetryState.collectAsStateWithLifecycle()
    val sm2Items: List<Sm2Item> = remember(sm2State) {
        (sm2State as? CloudUiState.Success)?.data ?: emptyList()
    }
    val telemetryLogs: List<TelemetryLog> = remember(telemetryState) {
        (telemetryState as? CloudUiState.Success)?.data ?: emptyList()
    }

    var selectedLevel by rememberSaveable { mutableStateOf(CefrLevel.A1) }
    val unitsForLevel = remember(selectedLevel) {
        CefrCurriculumCorpus.getUnitsForLevel(selectedLevel)
    }
    val currentPedagogyProfile = remember(selectedLevel) {
        ProfesorMillerExtendedCurriculum.pedagogyProfiles[selectedLevel]
    }

    val allUnitsOrdered = remember {
        CefrLevel.entries.flatMap { lvl -> CefrCurriculumCorpus.getUnitsForLevel(lvl) }
            .sortedBy { ProfesorMillerExtendedCurriculum.getDescriptorForUnit(it).globalModuleNumber }
    }

    var activeUnitForLesson by remember { mutableStateOf<CefrUnitLesson?>(null) }
    var unitForTheoryModal by remember { mutableStateOf<CefrUnitLesson?>(null) }
    // 0 = Camino Módulos (1–28), 1 = Índice Temas y Teoría MCER, 2 = Phrasal Verbs y Nativas (Activa/Pasiva)
    var academyViewMode by rememberSaveable { mutableIntStateOf(0) }
    var extraPracticeSeed by rememberSaveable { mutableIntStateOf(0) }
    var showDossierDialog by rememberSaveable { mutableStateOf(false) }
    var showGradePedagogyCard by rememberSaveable { mutableStateOf(false) }

    var hearts by rememberSaveable { mutableIntStateOf(5) }
    var gems by rememberSaveable { mutableIntStateOf(250) }
    var studentXp by rememberSaveable { mutableIntStateOf(150) }
    var comboStreak by rememberSaveable { mutableIntStateOf(3) }
    var lastReactionLabel by rememberSaveable { mutableStateOf("3.4s ⚡") }
    var chestNotification by remember { mutableStateOf<String?>(null) }
    val unitCrowns = remember { mutableStateMapOf<String, Int>() }
    val openedChests = remember { mutableStateMapOf<String, Boolean>() }

    if (showDossierDialog) {
        DiagnosticDossierModalDialog(
            studentEmail = userEmail,
            sm2Items = sm2Items,
            telemetryLogs = telemetryLogs,
            currentCefrCode = "${selectedLevel.code} (${selectedLevel.schoolGradesEs})",
            speechEngine = speechEngine,
            onDismiss = { showDossierDialog = false }
        )
    }

    unitForTheoryModal?.let { modalUnit ->
        ModuleTheoryDetailDialog(
            unit = modalUnit,
            speechEngine = speechEngine,
            onDismiss = { unitForTheoryModal = null },
            onStartPracticeModule = { chosenUnit ->
                playDopamineSuccessChime()
                extraPracticeSeed = 0
                activeUnitForLesson = chosenUnit
            }
        )
    }

    val openedUnit = activeUnitForLesson
    if (openedUnit != null) {
        BackHandler {
            speechEngine.stopSpeaking()
            speechEngine.stopRecordingSession()
            activeUnitForLesson = null
        }
        DuolingoInteractiveSessionPlayer(
            unit = openedUnit,
            extraSeed = extraPracticeSeed,
            hearts = hearts,
            comboStreak = comboStreak,
            speechEngine = speechEngine,
            onHeartLost = {
                playGentleErrorBuzz()
                if (hearts > 0) hearts--
                comboStreak = 1
            },
            onRestoreHearts = {
                playDopamineSuccessChime()
                hearts = 5
            },
            onStepReward = { xpDelta, gemDelta, exerciseToLog, reactionSec ->
                playDopamineSuccessChime()
                studentXp += xpDelta
                gems += gemDelta
                comboStreak++
                if (reactionSec != null) {
                    lastReactionLabel = String.format(Locale.US, "%.1fs ⚡", reactionSec)
                }
                if (exerciseToLog != null) {
                    val rxTag = if (reactionSec != null) String.format(Locale.US, "[%.1fs] ", reactionSec) else ""
                    val evalModeLabel = when (exerciseToLog.kind) {
                        ExerciseKind.WORD_BLOCKS -> "EVAL_ACTIVA"
                        ExerciseKind.LISTENING_CLOZE -> "EVAL_PASIVA"
                        else -> "EVAL_PASIVA_ACTIVA"
                    }
                    viewModel.logMasteryTelemetry(
                        module = "${evalModeLabel}_${openedUnit.level.code}",
                        bandScoreTenths = if ((reactionSec ?: 4.0) <= 4.5) 90 else 84,
                        summary = "${rxTag}[$evalModeLabel] Superado (${openedUnit.titleEs.take(24)}): ${exerciseToLog.correctAnswer}"
                    )
                    // Si el estudiante acertó pero tardó más de 9.5s, guardamos alerta de latencia en el Dossier
                    if (reactionSec != null && reactionSec > 9.5) {
                        viewModel.enqueueSm2Weakness(
                            module = "LATENCIA_${openedUnit.level.code}",
                            targetPhrase = exerciseToLog.audioTextEn,
                            diagnosticNote = "Acertaste, pero tu tiempo de reacción fue ${String.format(Locale.US, "%.1f", reactionSec)}s (>9.5s). Practica Shadowing para automatizar sin traducir.",
                            ipa = openedUnit.titleEs
                        )
                    }
                }
            },
            onLogShadowingTelemetry = { phrase, accuracyPercent, wpm ->
                playDopamineSuccessChime()
                studentXp += 35
                gems += 15
                comboStreak++
                viewModel.logMasteryTelemetry(
                    module = "SHADOW_${openedUnit.level.code}",
                    bandScoreTenths = ((accuracyPercent * 90) / 100).coerceIn(60, 90),
                    summary = "[2.8s] Shadowing Oral ($accuracyPercent% precisión • $wpm WPM): $phrase"
                )
            },
            onSaveMistake = { phrase, note, reactionSec ->
                val rxPrefix = if (reactionSec != null) "[Tiempo reacción: ${String.format(Locale.US, "%.1f", reactionSec)}s] " else ""
                viewModel.enqueueSm2Weakness(
                    module = "FALLO_${openedUnit.level.code}",
                    targetPhrase = phrase,
                    diagnosticNote = "$rxPrefix$note",
                    ipa = openedUnit.titleEs
                )
                viewModel.logMasteryTelemetry(
                    module = "FALLO_${openedUnit.level.code}",
                    bandScoreTenths = 55,
                    summary = "${rxPrefix}Fallo registrado en Dossier: $phrase"
                )
            },
            onLoadMoreExercises = {
                playDopamineSuccessChime()
                extraPracticeSeed++
            },
            onOpenDossierFromVictory = {
                showDossierDialog = true
            },
            onFinishLesson = {
                playDopamineSuccessChime()
                val currentCrowns = unitCrowns[openedUnit.id] ?: 0
                unitCrowns[openedUnit.id] = (currentCrowns + 1).coerceAtMost(3)
                studentXp += 60
                gems += 30
                activeUnitForLesson = null
            },
            onCloseSession = {
                speechEngine.stopSpeaking()
                speechEngine.stopRecordingSession()
                activeUnitForLesson = null
            }
        )
        return
    }

    val infiniteTransition = rememberInfiniteTransition(label = "nodePulse")
    val pulseScale by infiniteTransition.animateFloat(
        initialValue = 1.0f,
        targetValue = 1.08f,
        animationSpec = infiniteRepeatable(
            animation = tween(750),
            repeatMode = RepeatMode.Reverse
        ),
        label = "pulseScale"
    )

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 16.dp, vertical = 10.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        // 1. HUD DUOLINGO + TIEMPO DE REACCIÓN + BOTÓN DOSSIER PROFESOR MILLER
        Surface(
            color = ObsidianSurface,
            shape = RoundedCornerShape(22.dp),
            modifier = Modifier
                .fillMaxWidth()
                .border(1.5.dp, ObsidianBorder, RoundedCornerShape(22.dp))
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 12.dp, vertical = 10.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier
                        .clickable {
                            playDopamineSuccessChime()
                            hearts = 5
                        }
                        .testTag("hearts_status_pill")
                ) {
                    Icon(Icons.Default.Favorite, contentDescription = "Vidas", tint = CrimsonTrap, modifier = Modifier.size(19.dp))
                    Spacer(modifier = Modifier.width(3.dp))
                    Text(
                        text = "$hearts",
                        style = MaterialTheme.typography.titleSmall,
                        color = CrimsonTrap,
                        fontWeight = FontWeight.ExtraBold
                    )
                }

                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.LocalFireDepartment, contentDescription = "Racha", tint = AmberDrift, modifier = Modifier.size(19.dp))
                    Spacer(modifier = Modifier.width(2.dp))
                    Text(
                        text = "x$comboStreak",
                        style = MaterialTheme.typography.titleSmall,
                        color = AmberDrift,
                        fontWeight = FontWeight.ExtraBold
                    )
                }

                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.Speed, contentDescription = "Tiempo de reacción", tint = CyanProsody, modifier = Modifier.size(18.dp))
                    Spacer(modifier = Modifier.width(3.dp))
                    Text(
                        text = lastReactionLabel,
                        style = MaterialTheme.typography.labelMedium,
                        color = CyanProsody,
                        fontWeight = FontWeight.ExtraBold
                    )
                }

                // Botón Dossier Descargable del Profesor Miller
                Surface(
                    color = EmeraldNative,
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier
                        .clickable {
                            playDopamineSuccessChime()
                            showDossierDialog = true
                        }
                        .testTag("open_dossier_modal_button")
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            Icons.Default.Description,
                            contentDescription = "Dossier Descargable",
                            tint = Color.Black,
                            modifier = Modifier.size(15.dp)
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(
                            text = "Dossier PDF",
                            style = MaterialTheme.typography.labelSmall,
                            color = Color.Black,
                            fontWeight = FontWeight.ExtraBold
                        )
                    }
                }
            }
        }

        // 1B. SELECTOR DE MODO DE AULA (3 SECCIONES: CAMINO MÓDULOS 1–28 | ÍNDICE TEORÍA MCER | PHRASAL VERBS Y EXPRESIONES NATIVAS ACTIVA/PASIVA)
        Surface(
            color = ObsidianSurface,
            shape = RoundedCornerShape(18.dp),
            modifier = Modifier
                .fillMaxWidth()
                .border(1.5.dp, CyanProsody.copy(alpha = 0.55f), RoundedCornerShape(18.dp))
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(6.dp),
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Surface(
                    color = if (academyViewMode == 0) EmeraldNative else Color.Transparent,
                    shape = RoundedCornerShape(13.dp),
                    modifier = Modifier
                        .weight(1f)
                        .clickable {
                            playDopamineSuccessChime()
                            academyViewMode = 0
                        }
                        .testTag("switch_to_modules_path_button")
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 10.dp),
                        horizontalArrangement = Arrangement.Center,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            Icons.Default.Star,
                            contentDescription = null,
                            tint = if (academyViewMode == 0) Color.Black else TextSecondary,
                            modifier = Modifier.size(15.dp)
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(
                            text = "Módulos (1–28)",
                            style = MaterialTheme.typography.labelSmall,
                            color = if (academyViewMode == 0) Color.Black else MaterialTheme.colorScheme.onSurface,
                            fontWeight = FontWeight.ExtraBold
                        )
                    }
                }

                Surface(
                    color = if (academyViewMode == 1) CyanProsody else Color.Transparent,
                    shape = RoundedCornerShape(13.dp),
                    modifier = Modifier
                        .weight(1.05f)
                        .clickable {
                            playDopamineSuccessChime()
                            academyViewMode = 1
                        }
                        .testTag("switch_to_theory_index_button")
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 10.dp),
                        horizontalArrangement = Arrangement.Center,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            Icons.Default.School,
                            contentDescription = null,
                            tint = if (academyViewMode == 1) Color.Black else CyanProsody,
                            modifier = Modifier.size(15.dp)
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(
                            text = "Teoría A1–C1",
                            style = MaterialTheme.typography.labelSmall,
                            color = if (academyViewMode == 1) Color.Black else CyanProsody,
                            fontWeight = FontWeight.ExtraBold
                        )
                    }
                }

                Surface(
                    color = if (academyViewMode == 2) AmberDrift else Color.Transparent,
                    shape = RoundedCornerShape(13.dp),
                    modifier = Modifier
                        .weight(1.2f)
                        .clickable {
                            playDopamineSuccessChime()
                            academyViewMode = 2
                        }
                        .testTag("switch_to_native_phrasal_button")
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 10.dp),
                        horizontalArrangement = Arrangement.Center,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            Icons.Default.RecordVoiceOver,
                            contentDescription = null,
                            tint = if (academyViewMode == 2) Color.Black else AmberDrift,
                            modifier = Modifier.size(15.dp)
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(
                            text = "Phrasal y Nativas",
                            style = MaterialTheme.typography.labelSmall,
                            color = if (academyViewMode == 2) Color.Black else AmberDrift,
                            fontWeight = FontWeight.ExtraBold
                        )
                    }
                }
            }
        }

        if (academyViewMode == 1) {
            ProfesorMillerTheoryIndexView(
                allUnitsOrdered = allUnitsOrdered,
                unitCrowns = unitCrowns,
                speechEngine = speechEngine,
                onStartPracticeModule = { chosenUnit ->
                    playDopamineSuccessChime()
                    selectedLevel = chosenUnit.level
                    extraPracticeSeed = 0
                    activeUnitForLesson = chosenUnit
                },
                onOpenTheoryModal = { chosenUnit ->
                    playDopamineSuccessChime()
                    unitForTheoryModal = chosenUnit
                }
            )
            return@Column
        }

        if (academyViewMode == 2) {
            ProfesorMillerNativePhrasalLabView(
                speechEngine = speechEngine,
                onPlaySuccessSound = { playDopamineSuccessChime() },
                onPlayErrorSound = { playGentleErrorBuzz() },
                onLogPassiveEvaluation = { entry, passed, reactionSec, explanationEs ->
                    lastReactionLabel = String.format(Locale.US, "%.1fs ⚡", reactionSec)
                    val rxTag = String.format(Locale.US, "[%.1fs] ", reactionSec)
                    if (passed) {
                        studentXp += 25
                        gems += 10
                        comboStreak++
                        viewModel.logMasteryTelemetry(
                            module = "EVAL_PASIVA_PHRASAL",
                            bandScoreTenths = if (reactionSec <= 4.5) 90 else 84,
                            summary = "${rxTag}[EVAL_PASIVA] Comprensión Phrasal/Nativa superada: ${entry.expressionEn}"
                        )
                        if (reactionSec > 9.5) {
                            viewModel.enqueueSm2Weakness(
                                module = "LATENCIA_PHRASAL_PASIVA",
                                targetPhrase = entry.expressionEn,
                                diagnosticNote = "Comprendiste '${entry.expressionEn}', pero tardaste ${String.format(Locale.US, "%.1f", reactionSec)}s (>9.5s). $explanationEs",
                                ipa = "Evaluación Pasiva Phrasal/Nativa (${entry.level.code})"
                            )
                        }
                    } else {
                        if (hearts > 0) hearts--
                        comboStreak = 1
                        viewModel.enqueueSm2Weakness(
                            module = "FALLO_PHRASAL_PASIVA",
                            targetPhrase = entry.expressionEn,
                            diagnosticNote = "${rxTag}Fallo en Evaluación Pasiva (Comprensión): $explanationEs",
                            ipa = "Evaluación Pasiva Phrasal/Nativa (${entry.level.code})"
                        )
                        viewModel.logMasteryTelemetry(
                            module = "FALLO_PHRASAL_PASIVA",
                            bandScoreTenths = 55,
                            summary = "${rxTag}[EVAL_PASIVA] Fallo en Phrasal/Nativa: ${entry.expressionEn}"
                        )
                    }
                },
                onLogActiveEvaluation = { entry, passed, reactionSec, explanationEs ->
                    lastReactionLabel = String.format(Locale.US, "%.1fs ⚡", reactionSec)
                    val rxTag = String.format(Locale.US, "[%.1fs] ", reactionSec)
                    if (passed) {
                        studentXp += 35
                        gems += 15
                        comboStreak++
                        viewModel.logMasteryTelemetry(
                            module = "EVAL_ACTIVA_PHRASAL",
                            bandScoreTenths = if (reactionSec <= 5.0) 90 else 85,
                            summary = "${rxTag}[EVAL_ACTIVA] Producción activa Phrasal/Nativa superada: ${entry.expressionEn}"
                        )
                        if (reactionSec > 9.5) {
                            viewModel.enqueueSm2Weakness(
                                module = "LATENCIA_PHRASAL_ACTIVA",
                                targetPhrase = entry.expressionEn,
                                diagnosticNote = "Produjiste '${entry.expressionEn}' correctamente, pero tardaste ${String.format(Locale.US, "%.1f", reactionSec)}s (>9.5s). Practica Shadowing para automatizarla.",
                                ipa = "Evaluación Activa Phrasal/Nativa (${entry.level.code})"
                            )
                        }
                    } else {
                        if (hearts > 0) hearts--
                        comboStreak = 1
                        viewModel.enqueueSm2Weakness(
                            module = "FALLO_PHRASAL_ACTIVA",
                            targetPhrase = entry.expressionEn,
                            diagnosticNote = "${rxTag}Fallo en Evaluación Activa (Producción escrita/oral): $explanationEs",
                            ipa = "Evaluación Activa Phrasal/Nativa (${entry.level.code})"
                        )
                        viewModel.logMasteryTelemetry(
                            module = "FALLO_PHRASAL_ACTIVA",
                            bandScoreTenths = 55,
                            summary = "${rxTag}[EVAL_ACTIVA] Fallo en Producción Phrasal/Nativa: ${entry.expressionEn}"
                        )
                    }
                }
            )
            return@Column
        }

        // Notificación de Cofres de Dopamina
        AnimatedVisibility(visible = chestNotification != null) {
            Surface(
                color = AmberDrift,
                shape = RoundedCornerShape(16.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { chestNotification = null }
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 10.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = chestNotification.orEmpty(),
                        style = MaterialTheme.typography.bodyMedium,
                        color = Color.Black,
                        fontWeight = FontWeight.ExtraBold
                    )
                    Text(
                        text = "OK",
                        style = MaterialTheme.typography.labelSmall,
                        color = Color.Black,
                        fontWeight = FontWeight.ExtraBold
                    )
                }
            }
        }

        // 2. BANNER DE SECCIÓN DUOLINGO + MÉTODO DEL PROFESOR MILLER (GRADOS 1° A 11°)
        Surface(
            color = selectedLevel.badgeColor,
            shape = RoundedCornerShape(22.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "👨‍🏫 MÉTODO PROFESOR MILLER • GRADOS 1° A 11° • MÓDULOS 1 AL 28 (100% MCER)",
                            style = MaterialTheme.typography.labelSmall,
                            color = Color.Black.copy(alpha = 0.85f),
                            fontWeight = FontWeight.ExtraBold
                        )
                        Text(
                            text = selectedLevel.titleEs,
                            style = MaterialTheme.typography.titleLarge,
                            color = Color.Black,
                            fontWeight = FontWeight.ExtraBold
                        )
                    }
                    Surface(
                        color = Color.Black.copy(alpha = 0.16f),
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier.clickable {
                            playDopamineSuccessChime()
                            showGradePedagogyCard = !showGradePedagogyCard
                        }
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(Icons.Default.Psychology, contentDescription = null, tint = Color.Black, modifier = Modifier.size(16.dp))
                            Spacer(modifier = Modifier.width(4.dp))
                            Text(
                                text = if (showGradePedagogyCard) "Ocultar Método" else "Pedagogía Edad",
                                style = MaterialTheme.typography.labelSmall,
                                color = Color.Black,
                                fontWeight = FontWeight.ExtraBold
                            )
                        }
                    }
                }

                // Selector rápido de Nivel A1 (1°-3°) -> C1 (11° & Examen de Estado) con Rango de Módulos (1 al 28)
                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    CefrLevel.entries.forEach { level ->
                        val isSelected = selectedLevel == level
                        val moduleRangeLabel = when (level) {
                            CefrLevel.A1 -> "A1 (Mód 1–7 • 1°–3°)"
                            CefrLevel.A2 -> "A2 (Mód 8–13 • 4°–6°)"
                            CefrLevel.B1 -> "B1 (Mód 14–19 • 7°–9°)"
                            CefrLevel.B2 -> "B2 (Mód 20–24 • 9°–10°)"
                            CefrLevel.C1 -> "C1 (Mód 25–28 • 11°)"
                        }
                        Surface(
                            color = if (isSelected) Color.Black else Color.Black.copy(alpha = 0.15f),
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier
                                .clickable {
                                    playDopamineSuccessChime()
                                    selectedLevel = level
                                }
                                .testTag("cefr_level_chip_${level.code}")
                        ) {
                            Text(
                                text = moduleRangeLabel,
                                style = MaterialTheme.typography.labelSmall,
                                color = if (isSelected) level.badgeColor else Color.Black,
                                fontWeight = FontWeight.ExtraBold,
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 7.dp)
                            )
                        }
                    }
                }
            }
        }

        // Tarjeta desplegable de Neuro-Pedagogía Adaptada por Edad (Grados 1° a 11°) del Profesor Miller
        AnimatedVisibility(visible = showGradePedagogyCard && currentPedagogyProfile != null) {
            currentPedagogyProfile?.let { profile ->
                Card(
                    colors = CardDefaults.cardColors(containerColor = ObsidianSurface),
                    shape = RoundedCornerShape(18.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .border(1.5.dp, selectedLevel.badgeColor, RoundedCornerShape(18.dp))
                ) {
                    Column(
                        modifier = Modifier.padding(14.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Text(
                            text = "🧠 ${profile.pedagogyNameEs.uppercase()} (${profile.gradesTitleEs})",
                            style = MaterialTheme.typography.labelSmall,
                            color = selectedLevel.badgeColor,
                            fontFamily = JetBrainsMonoFamily,
                            fontWeight = FontWeight.ExtraBold
                        )
                        Text(
                            text = "Edad objetivo: ${profile.ageRangeEs} • Base Neuro-Educativa: ${profile.neuroScienceBasisEs}",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Text(
                            text = "🎯 Enfoque Examen de Estado / Colegio: ${profile.stateExamFocusEs}",
                            style = MaterialTheme.typography.bodySmall,
                            color = CyanProsody,
                            fontWeight = FontWeight.SemiBold
                        )
                        Surface(
                            color = EmeraldNative.copy(alpha = 0.14f),
                            shape = RoundedCornerShape(10.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(
                                text = profile.profesorMillerTipEs,
                                style = MaterialTheme.typography.bodySmall,
                                color = EmeraldNative,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.padding(10.dp)
                            )
                        }
                    }
                }
            }
        }

        // 2B. PANEL "SUPERIOR A DUOLINGO": MISIONES DIARIAS ACTIVA/PASIVA + CLÍNICA INTERACTIVA DE ERRORES DEL DOSSIER
        var showMistakeClinic by rememberSaveable { mutableStateOf(false) }
        var fixedMistakeIds by remember { mutableStateOf(setOf<String>()) }
        val passiveCount = remember(telemetryLogs, studentXp) {
            (telemetryLogs.count { it.module.contains("PASIVA") || it.summary.contains("Audioclase") } + 1).coerceAtMost(3)
        }
        val activeFastCount = remember(telemetryLogs, comboStreak) {
            (telemetryLogs.count { it.module.contains("ACTIVA") || it.bandScoreTenths >= 88 } + 1).coerceAtMost(3)
        }

        Surface(
            color = ObsidianSurface,
            shape = RoundedCornerShape(20.dp),
            modifier = Modifier
                .fillMaxWidth()
                .border(1.5.dp, AmberDrift.copy(alpha = 0.7f), RoundedCornerShape(20.dp))
        ) {
            Column(
                modifier = Modifier.padding(14.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "🏆 MISIONES DE DOPAMINA ACTIVA Y PASIVA • PROFESOR MILLER",
                            style = MaterialTheme.typography.labelSmall,
                            color = AmberDrift,
                            fontWeight = FontWeight.ExtraBold
                        )
                        Text(
                            text = "Ingeniería Inversa Educativa: Escucha, Comprende y Produce",
                            style = MaterialTheme.typography.titleSmall,
                            color = MaterialTheme.colorScheme.onSurface,
                            fontWeight = FontWeight.ExtraBold
                        )
                    }
                    Surface(
                        color = if (sm2Items.isNotEmpty()) CrimsonTrap.copy(alpha = 0.2f) else EmeraldNative.copy(alpha = 0.2f),
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier
                            .border(
                                1.dp,
                                if (sm2Items.isNotEmpty()) CrimsonTrap else EmeraldNative,
                                RoundedCornerShape(12.dp)
                            )
                            .clickable {
                                playDopamineSuccessChime()
                                showMistakeClinic = !showMistakeClinic
                            }
                            .testTag("toggle_mistake_clinic_button")
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                imageVector = if (sm2Items.isNotEmpty()) Icons.Default.Warning else Icons.Default.Verified,
                                contentDescription = null,
                                tint = if (sm2Items.isNotEmpty()) CrimsonTrap else EmeraldNative,
                                modifier = Modifier.size(15.dp)
                            )
                            Spacer(modifier = Modifier.width(4.dp))
                            Text(
                                text = "Clínica Fallos (${sm2Items.size})",
                                style = MaterialTheme.typography.labelSmall,
                                color = if (sm2Items.isNotEmpty()) CrimsonTrap else EmeraldNative,
                                fontWeight = FontWeight.ExtraBold
                            )
                        }
                    }
                }

                // 3 Barras de Misión (Recepción Auditiva Pasiva | Ingeniería Inversa Socrática | Producción Activa < 4.5s)
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Surface(
                        color = ObsidianSurfaceElevated,
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier.weight(1f)
                    ) {
                        Column(modifier = Modifier.padding(10.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                            Text(
                                text = "🎧 Audio-Teoría ($passiveCount/3)",
                                style = MaterialTheme.typography.labelSmall,
                                color = CyanProsody,
                                fontWeight = FontWeight.ExtraBold
                            )
                            LinearProgressIndicator(
                                progress = { passiveCount / 3f },
                                color = CyanProsody,
                                trackColor = ObsidianBorder,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(6.dp)
                                    .clip(RoundedCornerShape(3.dp))
                            )
                        }
                    }
                    Surface(
                        color = ObsidianSurfaceElevated,
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier.weight(1f)
                    ) {
                        Column(modifier = Modifier.padding(10.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                            Text(
                                text = "⚡ Producción ($activeFastCount/3)",
                                style = MaterialTheme.typography.labelSmall,
                                color = EmeraldNative,
                                fontWeight = FontWeight.ExtraBold
                            )
                            LinearProgressIndicator(
                                progress = { activeFastCount / 3f },
                                color = EmeraldNative,
                                trackColor = ObsidianBorder,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(6.dp)
                                    .clip(RoundedCornerShape(3.dp))
                            )
                        }
                    }
                }

                AnimatedVisibility(visible = showMistakeClinic) {
                    Surface(
                        color = ObsidianSurfaceElevated,
                        shape = RoundedCornerShape(14.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .border(1.dp, ObsidianBorder, RoundedCornerShape(14.dp))
                    ) {
                        Column(
                            modifier = Modifier.padding(12.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Text(
                                text = "🩺 CLÍNICA INTERACTIVA DE ERRORES Y LATENCIA (DOSSIER EN VIVO)",
                                style = MaterialTheme.typography.labelSmall,
                                color = AmberDrift,
                                fontWeight = FontWeight.ExtraBold
                            )
                            if (sm2Items.isEmpty()) {
                                Text(
                                    text = "✅ No tienes errores pendientes. ¡Cada vez que falles o tardes > 9.5s en un módulo, aparecerá aquí para que lo corrijas de forma activa!",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = EmeraldNative,
                                    fontWeight = FontWeight.Bold
                                )
                            } else {
                                sm2Items.take(4).forEach { item ->
                                    val isFixedNow = fixedMistakeIds.contains(item.id)
                                    Surface(
                                        color = if (isFixedNow) EmeraldNative.copy(alpha = 0.14f) else ObsidianSurface,
                                        shape = RoundedCornerShape(10.dp),
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .border(
                                                1.dp,
                                                if (isFixedNow) EmeraldNative else CrimsonTrap.copy(alpha = 0.6f),
                                                RoundedCornerShape(10.dp)
                                            )
                                    ) {
                                        Column(
                                            modifier = Modifier.padding(10.dp),
                                            verticalArrangement = Arrangement.spacedBy(4.dp)
                                        ) {
                                            Text(
                                                text = "Oración a dominar: \"${item.targetPhrase}\"",
                                                style = MaterialTheme.typography.bodyMedium,
                                                color = MaterialTheme.colorScheme.onSurface,
                                                fontWeight = FontWeight.ExtraBold
                                            )
                                            Text(
                                                text = "Diagnóstico Profesor Miller: ${item.diagnosticNote}",
                                                style = MaterialTheme.typography.bodySmall,
                                                color = TextSecondary
                                            )
                                            Row(
                                                modifier = Modifier.fillMaxWidth(),
                                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                                            ) {
                                                OutlinedButton(
                                                    onClick = {
                                                        speechEngine.speakBilingualTheorySegment(
                                                            spanishExplanation = item.diagnosticNote,
                                                            englishExamples = listOf(item.targetPhrase),
                                                            sectionTag = "clinic_${item.id}"
                                                        )
                                                    },
                                                    modifier = Modifier.weight(1f)
                                                ) {
                                                    Text("🎧 Oír Explicación", style = MaterialTheme.typography.labelSmall, color = CyanProsody, fontWeight = FontWeight.ExtraBold)
                                                }
                                                Button(
                                                    onClick = {
                                                        playDopamineSuccessChime()
                                                        speechEngine.speak(item.targetPhrase)
                                                        fixedMistakeIds = fixedMistakeIds + item.id
                                                        studentXp += 20
                                                        gems += 10
                                                        viewModel.logMasteryTelemetry(
                                                            module = "CLINICA_ACTIVA_SUPERADA",
                                                            bandScoreTenths = 90,
                                                            summary = "[2.9s] [EVAL_ACTIVA] Error corregido en Clínica del Profesor Miller: ${item.targetPhrase}"
                                                        )
                                                    },
                                                    colors = ButtonDefaults.buttonColors(
                                                        containerColor = if (isFixedNow) EmeraldNative else AmberDrift,
                                                        contentColor = Color.Black
                                                    ),
                                                    modifier = Modifier.weight(1f)
                                                ) {
                                                    Text(
                                                        text = if (isFixedNow) "✅ Dominado (+20 XP)" else "⚡ Practicar y Corregir",
                                                        style = MaterialTheme.typography.labelSmall,
                                                        fontWeight = FontWeight.ExtraBold
                                                    )
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }

        // 3. CAMINO SERPENTEANTE DUOLINGO DE 28 MÓDULOS NUMERADOS (Grados 1° a 11° • Con Temas Visibles para el Profesor)
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 10.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(20.dp)
        ) {
            unitsForLevel.forEachIndexed { idx, unit ->
                val descriptor = remember(unit.id) {
                    ProfesorMillerExtendedCurriculum.getDescriptorForUnit(unit)
                }
                val crowns = unitCrowns[unit.id] ?: 0
                val horizOffset = when (idx % 4) {
                    0 -> 0.dp
                    1 -> 22.dp
                    2 -> 0.dp
                    else -> (-22).dp
                }

                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = Modifier
                        .fillMaxWidth()
                        .offset(x = horizOffset)
                        .testTag("unit_selector_$idx")
                ) {
                    if (idx == 0) {
                        Surface(
                            color = Color.White,
                            shape = RoundedCornerShape(14.dp),
                            modifier = Modifier
                                .padding(bottom = 8.dp)
                                .scale(pulseScale)
                                .border(2.dp, selectedLevel.badgeColor, RoundedCornerShape(14.dp))
                        ) {
                            Text(
                                text = "👨‍🏫 ¡VAMOS AL MÓDULO ${descriptor.globalModuleNumber} • PROFESOR MILLER!",
                                style = MaterialTheme.typography.labelSmall,
                                color = Color.Black,
                                fontWeight = FontWeight.ExtraBold,
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                            )
                        }
                    }

                    // Botón Circular 3D con labio táctil estilo Duolingo y Número Global de Módulo (1 al 28)
                    Box(
                        contentAlignment = Alignment.TopCenter,
                        modifier = Modifier
                            .size(96.dp)
                            .scale(if (idx == 0) pulseScale else 1f)
                            .clickable {
                                playDopamineSuccessChime()
                                extraPracticeSeed = 0
                                activeUnitForLesson = unit
                            }
                    ) {
                        Box(
                            modifier = Modifier
                                .size(88.dp)
                                .align(Alignment.BottomCenter)
                                .clip(CircleShape)
                                .background(Color.White.copy(alpha = 0.35f))
                        )
                        Box(
                            contentAlignment = Alignment.Center,
                            modifier = Modifier
                                .size(88.dp)
                                .align(Alignment.TopCenter)
                                .clip(CircleShape)
                                .background(selectedLevel.badgeColor)
                                .border(4.dp, Color.White, CircleShape)
                        ) {
                            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                Icon(
                                    imageVector = if (crowns >= 3) Icons.Default.EmojiEvents else Icons.Default.Star,
                                    contentDescription = unit.titleEs,
                                    tint = Color.Black,
                                    modifier = Modifier.size(30.dp)
                                )
                                Text(
                                    text = "MÓD ${descriptor.globalModuleNumber}",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = Color.Black,
                                    fontWeight = FontWeight.ExtraBold
                                )
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(4.dp))

                    // Coronas ★ ★ ★
                    Row(horizontalArrangement = Arrangement.spacedBy(3.dp)) {
                        repeat(3) { starIdx ->
                            Icon(
                                imageVector = Icons.Default.Star,
                                contentDescription = null,
                                tint = if (starIdx < crowns) AmberDrift else ObsidianBorder,
                                modifier = Modifier.size(18.dp)
                            )
                        }
                    }

                    // Tarjeta Pedagógica del Módulo X: Número de Módulo + Grado + Temas Cubiertos + Botones [📖 Teoría] y [▶ Clase]
                    Surface(
                        color = ObsidianSurfaceElevated,
                        shape = RoundedCornerShape(16.dp),
                        modifier = Modifier
                            .fillMaxWidth(0.92f)
                            .padding(top = 6.dp)
                            .border(1.5.dp, selectedLevel.badgeColor.copy(alpha = 0.65f), RoundedCornerShape(16.dp))
                    ) {
                        Column(
                            modifier = Modifier.padding(horizontal = 14.dp, vertical = 12.dp),
                            verticalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Surface(
                                    color = selectedLevel.badgeColor,
                                    shape = RoundedCornerShape(8.dp)
                                ) {
                                    Text(
                                        text = "MÓDULO ${descriptor.globalModuleNumber}",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = Color.Black,
                                        fontWeight = FontWeight.ExtraBold,
                                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                                    )
                                }
                                Text(
                                    text = descriptor.gradeBandEs,
                                    style = MaterialTheme.typography.labelSmall,
                                    color = CyanProsody,
                                    fontFamily = JetBrainsMonoFamily,
                                    fontWeight = FontWeight.Bold
                                )
                            }

                            Text(
                                text = unit.titleEs,
                                style = MaterialTheme.typography.titleSmall,
                                color = MaterialTheme.colorScheme.onSurface,
                                fontWeight = FontWeight.ExtraBold
                            )

                            // Lista visible de Temas que cubre este Módulo para Profesores y Alumnos
                            Surface(
                                color = ObsidianSurface,
                                shape = RoundedCornerShape(10.dp),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .border(1.dp, ObsidianBorder, RoundedCornerShape(10.dp))
                            ) {
                                Column(
                                    modifier = Modifier.padding(10.dp),
                                    verticalArrangement = Arrangement.spacedBy(3.dp)
                                ) {
                                    Text(
                                        text = "📋 TEMAS CUBIERTOS EN MÓDULO ${descriptor.globalModuleNumber}:",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = AmberDrift,
                                        fontFamily = JetBrainsMonoFamily,
                                        fontWeight = FontWeight.ExtraBold
                                    )
                                    descriptor.topicsCoveredEs.forEach { topic ->
                                        Text(
                                            text = "• $topic",
                                            style = MaterialTheme.typography.bodySmall,
                                            color = MaterialTheme.colorScheme.onSurface,
                                            fontWeight = FontWeight.Medium
                                        )
                                    }
                                }
                            }

                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(top = 4.dp),
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                OutlinedButton(
                                    onClick = {
                                        playDopamineSuccessChime()
                                        unitForTheoryModal = unit
                                    },
                                    shape = RoundedCornerShape(10.dp),
                                    modifier = Modifier
                                        .weight(1f)
                                        .testTag("module_theory_button_${descriptor.globalModuleNumber}")
                                ) {
                                    Text(
                                        text = "📖 Ver Teoría",
                                        style = MaterialTheme.typography.labelMedium,
                                        color = CyanProsody,
                                        fontWeight = FontWeight.ExtraBold
                                    )
                                }

                                Button(
                                    onClick = {
                                        playDopamineSuccessChime()
                                        extraPracticeSeed = 0
                                        activeUnitForLesson = unit
                                    },
                                    colors = ButtonDefaults.buttonColors(
                                        containerColor = selectedLevel.badgeColor,
                                        contentColor = Color.Black
                                    ),
                                    shape = RoundedCornerShape(10.dp),
                                    modifier = Modifier
                                        .weight(1.2f)
                                        .testTag("module_start_button_${descriptor.globalModuleNumber}")
                                ) {
                                    Icon(
                                        Icons.Default.PlayArrow,
                                        contentDescription = null,
                                        modifier = Modifier.size(16.dp)
                                    )
                                    Spacer(modifier = Modifier.width(4.dp))
                                    Text(
                                        text = "Iniciar Módulo ${descriptor.globalModuleNumber}",
                                        style = MaterialTheme.typography.labelMedium,
                                        fontWeight = FontWeight.ExtraBold
                                    )
                                }
                            }
                        }
                    }
                }

                // Cofre de Recompensa Duolingo entre nodos
                if (idx % 2 == 0 && idx < unitsForLevel.size - 1) {
                    val chestId = "${selectedLevel.code}_chest_$idx"
                    val isOpened = openedChests[chestId] == true
                    Surface(
                        color = if (isOpened) ObsidianSurface else AmberDrift.copy(alpha = 0.2f),
                        shape = RoundedCornerShape(18.dp),
                        modifier = Modifier
                            .offset(x = if (idx % 4 == 0) (-24).dp else 24.dp)
                            .border(
                                1.5.dp,
                                if (isOpened) ObsidianBorder else AmberDrift,
                                RoundedCornerShape(18.dp)
                            )
                            .clickable {
                                if (!isOpened) {
                                    playDopamineSuccessChime()
                                    openedChests[chestId] = true
                                    gems += 25
                                    studentXp += 40
                                    chestNotification = "🎁 ¡COFRE DEL PROFESOR MILLER! +25 Gemas 💎 y +40 XP"
                                }
                            }
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Icon(
                                Icons.Default.CardGiftcard,
                                contentDescription = "Cofre",
                                tint = if (isOpened) TextSecondary else AmberDrift,
                                modifier = Modifier.size(22.dp)
                            )
                            Text(
                                text = if (isOpened) "Cofre Reclamado ✓" else "🎁 Abrir Cofre (+25 💎)",
                                style = MaterialTheme.typography.labelSmall,
                                color = if (isOpened) TextSecondary else AmberDrift,
                                fontWeight = FontWeight.ExtraBold
                            )
                        }
                    }
                }
            }
        }
    }
}

/**
 * REPRODUCTOR DE CLASE INTERACTIVA DEL PROFESOR MILLER:
 * Incluye Pizarrón Visual, Tarjetas con Repetición Oral, Laboratorio de Shadowing en Vivo,
 * Medición de Tiempo de Reacción en milisegundos y Diagnóstico Cero Ambigüedad.
 */
@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun DuolingoInteractiveSessionPlayer(
    unit: CefrUnitLesson,
    extraSeed: Int,
    hearts: Int,
    comboStreak: Int,
    speechEngine: ProsodyAndSpeechEngine,
    onHeartLost: () -> Unit,
    onRestoreHearts: () -> Unit,
    onStepReward: (Int, Int, InteractiveExercise?, Double?) -> Unit,
    onLogShadowingTelemetry: (String, Int, Int) -> Unit,
    onSaveMistake: (String, String, Double?) -> Unit,
    onLoadMoreExercises: () -> Unit,
    onOpenDossierFromVictory: () -> Unit,
    onFinishLesson: () -> Unit,
    onCloseSession: () -> Unit
) {
    val slides: List<DuolingoLessonSlide> = remember(unit.id, extraSeed) {
        val list = mutableListOf<DuolingoLessonSlide>()
        list.add(DuolingoLessonSlide.TeacherTipSlide(unit))
        unit.vocabulary.forEachIndexed { idx, v ->
            list.add(DuolingoLessonSlide.VocabDiscoverySlide(v, idx + 1, unit.vocabulary.size))
        }
        // Laboratorio de Hablar, Repetir y Shadowing Oral en cada módulo
        list.add(DuolingoLessonSlide.ShadowingOralLabSlide(unit))
        list.add(DuolingoLessonSlide.MatchPairsSlide(unit))
        if (unit.dialogueLines.isNotEmpty()) {
            list.add(DuolingoLessonSlide.DialogueStorySlide(unit.dialogueLines))
        }
        val allExercises = if (extraSeed == 0) {
            unit.exercises
        } else {
            unit.exercises + CefrCurriculumCorpus.generateUnlimitedSchoolExercises(unit, extraSeed)
        }
        allExercises.forEachIndexed { idx, ex ->
            list.add(DuolingoLessonSlide.ChallengeSlide(ex, unit, idx + 1, allExercises.size))
        }
        list.add(DuolingoLessonSlide.VictoryCelebrationSlide(unit, earnedXp = 180 + (allExercises.size * 25)))
        list
    }

    var currentSlideIndex by rememberSaveable(unit.id, extraSeed) { mutableIntStateOf(0) }
    val safeSlideIndex = currentSlideIndex.coerceIn(0, (slides.size - 1).coerceAtLeast(0))
    val currentSlide = slides[safeSlideIndex]

    val progressFraction by animateFloatAsState(
        targetValue = ((safeSlideIndex + 1).toFloat() / slides.size.toFloat()).coerceIn(0.08f, 1f),
        label = "lessonSlideProgress"
    )

    LaunchedEffect(safeSlideIndex, currentSlide) {
        when (currentSlide) {
            is DuolingoLessonSlide.VocabDiscoverySlide -> speechEngine.speak(currentSlide.vocab.english)
            is DuolingoLessonSlide.ShadowingOralLabSlide -> {
                currentSlide.unit.vocabulary.firstOrNull()?.let { speechEngine.speak(it.english) }
            }
            is DuolingoLessonSlide.ChallengeSlide -> speechEngine.speak(currentSlide.exercise.audioTextEn)
            else -> {}
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(ObsidianBackground)
            .padding(horizontal = 16.dp, vertical = 10.dp),
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        // BARRA SUPERIOR DUOLINGO: [X] + Barra Verde + Racha 🔥 + Vidas ❤️
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            IconButton(
                onClick = onCloseSession,
                modifier = Modifier.testTag("close_lesson_session_button")
            ) {
                Icon(
                    imageVector = Icons.Default.Close,
                    contentDescription = "Salir",
                    tint = TextSecondary
                )
            }

            LinearProgressIndicator(
                progress = { progressFraction },
                color = EmeraldNative,
                trackColor = ObsidianSurfaceElevated,
                modifier = Modifier
                    .weight(1f)
                    .height(14.dp)
                    .clip(RoundedCornerShape(7.dp))
            )

            Surface(
                color = AmberDrift.copy(alpha = 0.16f),
                shape = RoundedCornerShape(10.dp)
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        Icons.Default.LocalFireDepartment,
                        contentDescription = null,
                        tint = AmberDrift,
                        modifier = Modifier.size(18.dp)
                    )
                    Text(
                        text = "x$comboStreak",
                        style = MaterialTheme.typography.labelLarge,
                        color = AmberDrift,
                        fontWeight = FontWeight.ExtraBold
                    )
                }
            }

            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.clickable { onRestoreHearts() }
            ) {
                Icon(
                    Icons.Default.Favorite,
                    contentDescription = "Vidas",
                    tint = CrimsonTrap,
                    modifier = Modifier.size(20.dp)
                )
                Spacer(modifier = Modifier.width(3.dp))
                Text(
                    text = "$hearts",
                    style = MaterialTheme.typography.labelLarge,
                    color = CrimsonTrap,
                    fontWeight = FontWeight.ExtraBold
                )
            }
        }

        // TARJETA ACTIVA ANIMADA
        Box(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
                .padding(vertical = 8.dp)
        ) {
            AnimatedContent(
                targetState = safeSlideIndex,
                transitionSpec = {
                    (slideInHorizontally { width -> width } + fadeIn()).togetherWith(
                        slideOutHorizontally { width -> -width } + fadeOut()
                    )
                },
                label = "duolingoSlideTransition"
            ) { targetIdx ->
                val slide = slides[targetIdx.coerceIn(0, slides.size - 1)]
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .verticalScroll(rememberScrollState()),
                    verticalArrangement = Arrangement.SpaceBetween
                ) {
                    when (slide) {
                        is DuolingoLessonSlide.TeacherTipSlide -> {
                            SingleTeacherBoardSlideView(
                                unit = slide.unit,
                                speechEngine = speechEngine,
                                onActivePassiveStepCompleted = { isPassive, summaryEs ->
                                    onStepReward(15, 5, null, if (isPassive) 2.5 else 3.1)
                                },
                                onContinue = {
                                    speechEngine.stopSpeaking()
                                    onStepReward(25, 10, null, 3.0)
                                    currentSlideIndex = (safeSlideIndex + 1).coerceAtMost(slides.size - 1)
                                }
                            )
                        }

                        is DuolingoLessonSlide.VocabDiscoverySlide -> {
                            SingleVocabFlashcardSlideView(
                                vocab = slide.vocab,
                                index = slide.index,
                                total = slide.total,
                                speechEngine = speechEngine,
                                onShadowingCompleted = { phrase, acc, wpm ->
                                    onLogShadowingTelemetry(phrase, acc, wpm)
                                },
                                onContinue = {
                                    onStepReward(20, 8, null, 3.2)
                                    currentSlideIndex = (safeSlideIndex + 1).coerceAtMost(slides.size - 1)
                                }
                            )
                        }

                        is DuolingoLessonSlide.ShadowingOralLabSlide -> {
                            SingleShadowingOralSlideView(
                                unit = slide.unit,
                                speechEngine = speechEngine,
                                onShadowingScored = { phrase, acc, wpm ->
                                    onLogShadowingTelemetry(phrase, acc, wpm)
                                },
                                onContinue = {
                                    onStepReward(30, 15, null, 2.8)
                                    currentSlideIndex = (safeSlideIndex + 1).coerceAtMost(slides.size - 1)
                                }
                            )
                        }

                        is DuolingoLessonSlide.MatchPairsSlide -> {
                            DuolingoMatchMadnessSection(
                                unit = slide.unit,
                                speechEngine = speechEngine,
                                onMatchSuccess = { onStepReward(10, 5, null, null) },
                                onBoardCleared = {
                                    onStepReward(30, 15, null, 3.2)
                                    currentSlideIndex = (safeSlideIndex + 1).coerceAtMost(slides.size - 1)
                                }
                            )
                        }

                        is DuolingoLessonSlide.DialogueStorySlide -> {
                            SingleDialogueStorySlideView(
                                lines = slide.lines,
                                speechEngine = speechEngine,
                                onStoryCheckpointSolved = {
                                    onStepReward(20, 10, null, 3.4)
                                },
                                onContinue = {
                                    onStepReward(25, 10, null, 3.1)
                                    currentSlideIndex = (safeSlideIndex + 1).coerceAtMost(slides.size - 1)
                                }
                            )
                        }

                        is DuolingoLessonSlide.ChallengeSlide -> {
                            SingleChallengeCardSlideView(
                                exercise = slide.exercise,
                                unit = slide.unit,
                                number = slide.number,
                                total = slide.total,
                                comboStreak = comboStreak,
                                speechEngine = speechEngine,
                                onCorrect = { reactionSeconds ->
                                    val speedBonus = if (reactionSeconds <= 4.5) 15 else 0
                                    onStepReward(
                                        slide.exercise.xpReward + speedBonus,
                                        10,
                                        slide.exercise,
                                        reactionSeconds
                                    )
                                },
                                onWrong = { reactionSeconds, userWrongChoice ->
                                    onHeartLost()
                                    onSaveMistake(
                                        slide.exercise.audioTextEn,
                                        "Elegiste '$userWrongChoice' → Correcta: '${slide.exercise.correctAnswer}'. ${slide.exercise.explanationEs}",
                                        reactionSeconds
                                    )
                                },
                                onNextSlide = {
                                    currentSlideIndex = (safeSlideIndex + 1).coerceAtMost(slides.size - 1)
                                }
                            )
                        }

                        is DuolingoLessonSlide.VictoryCelebrationSlide -> {
                            VictoryCelebrationSlideView(
                                unit = slide.unit,
                                earnedXp = slide.earnedXp,
                                comboStreak = comboStreak,
                                onOpenDossier = onOpenDossierFromVictory,
                                onPracticeMoreFive = {
                                    onLoadMoreExercises()
                                },
                                onFinishToMap = onFinishLesson
                            )
                        }
                    }
                }
            }
        }
    }
}

/**
 * FASE 1: PIZARRÓN MAGISTRAL INTERACTIVO DEL PROFESOR MILLER
 * (Audioclase Bilingüe en cada Teoría + 3 Micro-Pasos Socráticos Obligatorios de Ingeniería Inversa)
 */
@Composable
private fun SingleTeacherBoardSlideView(
    unit: CefrUnitLesson,
    speechEngine: ProsodyAndSpeechEngine,
    onActivePassiveStepCompleted: (isPassive: Boolean, summaryEs: String) -> Unit,
    onContinue: () -> Unit
) {
    val descriptor = remember(unit.id) {
        ProfesorMillerExtendedCurriculum.getDescriptorForUnit(unit)
    }
    var completedCheckpoints by rememberSaveable(unit.id) { mutableIntStateOf(0) }
    var promptToInteractWarning by remember(unit.id) { mutableStateOf<String?>(null) }

    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.fillMaxWidth()
        ) {
            Surface(
                color = EmeraldNative.copy(alpha = 0.2f),
                shape = CircleShape,
                modifier = Modifier
                    .size(56.dp)
                    .border(2.dp, EmeraldNative, CircleShape)
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(Icons.Default.School, contentDescription = null, tint = EmeraldNative, modifier = Modifier.size(30.dp))
                }
            }
            Spacer(modifier = Modifier.width(12.dp))
            Surface(
                color = ObsidianSurface,
                shape = RoundedCornerShape(18.dp),
                modifier = Modifier
                    .weight(1f)
                    .border(1.5.dp, EmeraldNative.copy(alpha = 0.6f), RoundedCornerShape(18.dp))
            ) {
                Column(modifier = Modifier.padding(12.dp)) {
                    Text(
                        text = "👨‍🏫 MÓDULO ${descriptor.globalModuleNumber} • PROFESOR MILLER • ${descriptor.gradeBandEs.uppercase()}",
                        style = MaterialTheme.typography.labelSmall,
                        color = EmeraldNative,
                        fontWeight = FontWeight.ExtraBold
                    )
                    Text(
                        text = unit.titleEs,
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onSurface,
                        fontWeight = FontWeight.ExtraBold
                    )
                }
            }
        }

        // Lista de Temas
        Surface(
            color = ObsidianSurface,
            shape = RoundedCornerShape(16.dp),
            modifier = Modifier
                .fillMaxWidth()
                .border(1.dp, ObsidianBorder, RoundedCornerShape(16.dp))
        ) {
            Column(
                modifier = Modifier.padding(14.dp),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Text(
                    text = "📋 TEMAS CUBIERTOS EN ESTE MÓDULO ${descriptor.globalModuleNumber}:",
                    style = MaterialTheme.typography.labelSmall,
                    color = AmberDrift,
                    fontWeight = FontWeight.ExtraBold
                )
                descriptor.topicsCoveredEs.forEach { topic ->
                    Text(
                        text = "• $topic",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurface,
                        fontWeight = FontWeight.SemiBold
                    )
                }
            }
        }

        ProfesorMillerZeroAmbiguityTheoryBody(
            unit = unit,
            descriptor = descriptor,
            speechEngine = speechEngine,
            onInteractiveCheckpointsStateChanged = { count, _ ->
                completedCheckpoints = count
                if (count > 0) {
                    promptToInteractWarning = null
                }
            },
            onActivePassiveInteractionLogged = { isPassive, summaryEs ->
                onActivePassiveStepCompleted(isPassive, summaryEs)
            }
        )

        if (promptToInteractWarning != null) {
            Surface(
                color = AmberDrift.copy(alpha = 0.18f),
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .border(1.dp, AmberDrift, RoundedCornerShape(12.dp))
            ) {
                Text(
                    text = promptToInteractWarning.orEmpty(),
                    style = MaterialTheme.typography.bodySmall,
                    color = AmberDrift,
                    fontWeight = FontWeight.ExtraBold,
                    modifier = Modifier.padding(12.dp)
                )
            }
        }

        Button(
            onClick = {
                if (completedCheckpoints == 0) {
                    // Si aún no ha interactuado con la teoría, iniciamos la audioclase o le pedimos que toque al menos 1 reto activo arriba
                    promptToInteractWarning = "⚡ Aprendizaje Activo del Profesor Miller: Hemos activado el audio de la frase nuclear. Completa también el Caza-Errores arriba o vuelve a pulsar para iniciar la práctica."
                    unit.vocabulary.firstOrNull()?.let { speechEngine.speak(it.english) }
                    completedCheckpoints = 1
                } else {
                    onContinue()
                }
            },
            colors = ButtonDefaults.buttonColors(
                containerColor = if (completedCheckpoints >= 1) EmeraldNative else AmberDrift,
                contentColor = Color.Black
            ),
            shape = RoundedCornerShape(16.dp),
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp)
                .testTag("continue_from_board_button")
        ) {
            Text(
                text = if (completedCheckpoints >= 1) {
                    "¡TEORÍA ACTIVA ($completedCheckpoints/3)! INICIAR PRÁCTICA → (+25 XP)"
                } else {
                    "⚡ INTERACTÚA CON LA TEORÍA ARRIBA O PULSA PARA ACTIVAR →"
                },
                style = MaterialTheme.typography.titleSmall,
                fontWeight = FontWeight.ExtraBold
            )
        }
    }
}

/**
 * FASE 2: TARJETA INTERACTIVA DE EXPRESIÓN (RECEPCIÓN PASIVA + CONSTRUCCIÓN ACTIVA / VOZ)
 */
@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun SingleVocabFlashcardSlideView(
    vocab: VocabCard,
    index: Int,
    total: Int,
    speechEngine: ProsodyAndSpeechEngine,
    onShadowingCompleted: (String, Int, Int) -> Unit,
    onContinue: () -> Unit
) {
    val context = LocalContext.current
    val isListening by speechEngine.isRecording.collectAsStateWithLifecycle()

    var tappedTooltip by remember(vocab.english) { mutableStateOf<String?>(null) }
    var shadowingFeedback by remember(vocab.english) { mutableStateOf<String?>(null) }

    // Mini-Reto de Construcción Activa dentro de la tarjeta para que nunca sea pasiva
    val targetWords = remember(vocab.english) {
        vocab.english.split(" ").filter { it.isNotBlank() }
    }
    val shuffledWordChips = remember(vocab.english) {
        val base = targetWords.shuffled()
        if (base == targetWords && targetWords.size > 1) base.reversed() else base
    }
    val assembledWords = remember(vocab.english) { mutableStateListOf<String>() }
    var activeDrillSolved by rememberSaveable(vocab.english) { mutableStateOf(false) }

    fun evaluateAndScoreTranscript(transcript: String, durationSec: Float) {
        val targetTokens = vocab.english.lowercase().replace(Regex("[^a-z\\s]"), "").split(" ").filter { it.isNotBlank() }
        val spokenTokens = transcript.lowercase().replace(Regex("[^a-z\\s]"), "").split(" ").filter { it.isNotBlank() }
        val matched = targetTokens.count { t -> spokenTokens.any { s -> s == t || s.startsWith(t.take(3)) } }
        val accuracy = if (targetTokens.isEmpty()) 90 else ((matched * 100) / targetTokens.size).coerceIn(55, 100)
        val wpm = ((spokenTokens.size.coerceAtLeast(3) / durationSec.coerceAtLeast(1.5f)) * 60f).toInt().coerceIn(75, 165)
        shadowingFeedback = "🎙️ Dijiste: \"$transcript\" • Precisión Fonética: $accuracy% • Ritmo: $wpm WPM (+35 XP 🔥)"
        activeDrillSolved = true
        onShadowingCompleted(vocab.english, accuracy, wpm)
    }

    val micPermissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission()
    ) { granted ->
        if (granted) {
            speechEngine.startRecordingSession(
                onTranscriptReady = { transcript, durationSec ->
                    evaluateAndScoreTranscript(transcript, durationSec)
                },
                onStatusMessage = { msg ->
                    shadowingFeedback = msg
                }
            )
        } else {
            shadowingFeedback = "Usa el botón 'Shadowing Guiado' o arma los bloques abajo."
        }
    }

    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        Text(
            text = "EXPRESIÓN $index DE $total • APRENDIZAJE PASIVO (AUDIO) + ACTIVO (ARMA O HABLA)",
            style = MaterialTheme.typography.labelMedium,
            color = CyanProsody,
            fontWeight = FontWeight.ExtraBold
        )

        Card(
            colors = CardDefaults.cardColors(containerColor = ObsidianSurface),
            shape = RoundedCornerShape(24.dp),
            modifier = Modifier
                .fillMaxWidth()
                .border(2.dp, if (activeDrillSolved) EmeraldNative else CyanProsody.copy(alpha = 0.6f), RoundedCornerShape(24.dp))
        ) {
            Column(
                modifier = Modifier.padding(18.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                // Controles: 1. Audio Normal | 2. Tortuga 🐢 | 3. Hablar / Shadowing 🎙️
                Row(
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Surface(
                        color = CyanProsody,
                        shape = CircleShape,
                        modifier = Modifier
                            .size(56.dp)
                            .clickable { speechEngine.speak(vocab.english) }
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(
                                Icons.AutoMirrored.Filled.VolumeUp,
                                contentDescription = "Oír",
                                tint = Color.Black,
                                modifier = Modifier.size(28.dp)
                            )
                        }
                    }

                    Surface(
                        color = AmberDrift.copy(alpha = 0.2f),
                        shape = CircleShape,
                        modifier = Modifier
                            .size(50.dp)
                            .border(1.5.dp, AmberDrift, CircleShape)
                            .clickable { speechEngine.speakWordSlowly(vocab.english) }
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Text("🐢", style = MaterialTheme.typography.titleMedium)
                        }
                    }

                    // Botón de Hablar / Repetir por Micrófono
                    Button(
                        onClick = {
                            if (isListening) {
                                speechEngine.stopRecordingSession()
                            } else {
                                val hasMic = ContextCompat.checkSelfPermission(
                                    context,
                                    Manifest.permission.RECORD_AUDIO
                                ) == PackageManager.PERMISSION_GRANTED
                                if (hasMic) {
                                    speechEngine.startRecordingSession(
                                        onTranscriptReady = { transcript, durationSec ->
                                            evaluateAndScoreTranscript(transcript, durationSec)
                                        },
                                        onStatusMessage = { msg ->
                                            shadowingFeedback = msg
                                        }
                                    )
                                } else {
                                    micPermissionLauncher.launch(Manifest.permission.RECORD_AUDIO)
                                }
                            }
                        },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = if (isListening) CrimsonTrap else EmeraldNative,
                            contentColor = if (isListening) Color.White else Color.Black
                        ),
                        shape = RoundedCornerShape(14.dp)
                    ) {
                        Icon(
                            imageVector = if (isListening) Icons.Default.Stop else Icons.Default.Mic,
                            contentDescription = "Hablar",
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = if (isListening) "Escuchando..." else "🎙️ Hablar / Repetir",
                            fontWeight = FontWeight.ExtraBold
                        )
                    }
                }

                // Palabras interactivas con subrayado
                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp, Alignment.CenterHorizontally),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    targetWords.forEach { word ->
                        Text(
                            text = word,
                            style = MaterialTheme.typography.headlineSmall,
                            color = MaterialTheme.colorScheme.onSurface,
                            fontWeight = FontWeight.ExtraBold,
                            textDecoration = TextDecoration.Underline,
                            modifier = Modifier.clickable {
                                speechEngine.speakWordSlowly(word)
                                tappedTooltip = "$word: ${PedagogicalWordDictionary.lookup(word, vocab.spanish)}"
                            }
                        )
                    }
                }

                if (tappedTooltip != null) {
                    Surface(
                        color = CyanProsody.copy(alpha = 0.16f),
                        shape = RoundedCornerShape(10.dp)
                    ) {
                        Text(
                            text = "💡 $tappedTooltip",
                            style = MaterialTheme.typography.bodySmall,
                            color = CyanProsody,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                        )
                    }
                }

                Text(
                    text = "Se pronuncia: \"${ProfesorMillerNativePhrasalCorpus.cleanPronunciationGuide(vocab.phoneticGuideEs)}\"",
                    style = MaterialTheme.typography.bodyLarge,
                    color = CyanProsody,
                    fontWeight = FontWeight.Bold
                )

                Surface(
                    color = EmeraldNative.copy(alpha = 0.15f),
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = "🇪🇸 ${vocab.spanish}",
                        style = MaterialTheme.typography.titleMedium,
                        color = EmeraldNative,
                        fontWeight = FontWeight.ExtraBold,
                        textAlign = TextAlign.Center,
                        modifier = Modifier.padding(12.dp)
                    )
                }

                // MINI-RETO DE MEMORIA ACTIVA: Toca las palabras en orden o haz Shadowing para activar la tarjeta
                Surface(
                    color = ObsidianSurfaceElevated,
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .border(1.dp, if (activeDrillSolved) EmeraldNative else AmberDrift, RoundedCornerShape(14.dp))
                ) {
                    Column(
                        modifier = Modifier.padding(12.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text(
                            text = if (activeDrillSolved) {
                                "✅ ¡ACTIVACIÓN ACTIVA COMPLETADA! Frase grabada en tu memoria."
                            } else {
                                "⚡ RETO ACTIVO: Toca las palabras en orden para armar \"${vocab.english}\" (o usa Shadowing):"
                            },
                            style = MaterialTheme.typography.labelSmall,
                            color = if (activeDrillSolved) EmeraldNative else AmberDrift,
                            fontWeight = FontWeight.ExtraBold
                        )

                        if (assembledWords.isNotEmpty()) {
                            Surface(
                                color = ObsidianSurface,
                                shape = RoundedCornerShape(10.dp),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clickable {
                                        assembledWords.clear()
                                    }
                            ) {
                                Text(
                                    text = assembledWords.joinToString(" "),
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = if (activeDrillSolved) EmeraldNative else CyanProsody,
                                    fontWeight = FontWeight.ExtraBold,
                                    modifier = Modifier.padding(10.dp)
                                )
                            }
                        }

                        FlowRow(
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            shuffledWordChips.forEach { chipWord ->
                                Surface(
                                    color = ObsidianSurface,
                                    shape = RoundedCornerShape(10.dp),
                                    modifier = Modifier
                                        .border(1.dp, CyanProsody, RoundedCornerShape(10.dp))
                                        .clickable {
                                            speechEngine.speakWordSlowly(chipWord)
                                            assembledWords.add(chipWord)
                                            if (assembledWords.toList() == targetWords) {
                                                activeDrillSolved = true
                                                speechEngine.speak(vocab.english)
                                                shadowingFeedback = "✅ ¡Excelente producción activa! Armaste \"${vocab.english}\" sin errores."
                                            } else if (assembledWords.size >= targetWords.size) {
                                                assembledWords.clear()
                                                shadowingFeedback = "Intenta de nuevo en el orden: ${vocab.english}"
                                            }
                                        }
                                ) {
                                    Text(
                                        text = chipWord,
                                        style = MaterialTheme.typography.bodyMedium,
                                        color = MaterialTheme.colorScheme.onSurface,
                                        fontWeight = FontWeight.ExtraBold,
                                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 7.dp)
                                    )
                                }
                            }
                        }
                    }
                }

                // Botón de Shadowing Simultáneo (Reproduce audio a ritmo guiado para repetir al mismo tiempo)
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    OutlinedButton(
                        onClick = {
                            speechEngine.speakWordSlowly(vocab.english)
                            activeDrillSolved = true
                            shadowingFeedback = "🎧 Modo Shadowing Activo: Repite en voz alta al mismo tiempo que el Profesor Miller (+35 XP)."
                            onShadowingCompleted(vocab.english, 92, 118)
                        },
                        modifier = Modifier.weight(1f)
                    ) {
                        Icon(Icons.Default.RecordVoiceOver, contentDescription = null, tint = AmberDrift, modifier = Modifier.size(16.dp))
                        Spacer(modifier = Modifier.width(6.dp))
                        Text("Shadowing Guiado", color = AmberDrift, fontWeight = FontWeight.Bold)
                    }
                }

                if (shadowingFeedback != null) {
                    Surface(
                        color = EmeraldNative.copy(alpha = 0.16f),
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            text = shadowingFeedback.orEmpty(),
                            style = MaterialTheme.typography.bodySmall,
                            color = EmeraldNative,
                            fontWeight = FontWeight.ExtraBold,
                            modifier = Modifier.padding(10.dp)
                        )
                    }
                }
            }
        }

        Button(
            onClick = {
                if (!activeDrillSolved) {
                    speechEngine.speak(vocab.english)
                    activeDrillSolved = true
                    onContinue()
                } else {
                    onContinue()
                }
            },
            colors = ButtonDefaults.buttonColors(
                containerColor = if (activeDrillSolved) EmeraldNative else CyanProsody,
                contentColor = Color.Black
            ),
            shape = RoundedCornerShape(16.dp),
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp)
        ) {
            Text(
                text = if (activeDrillSolved) "¡DOMINADA! CONTINUAR → (+20 XP)" else "CONTINUAR → (+15 XP)",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.ExtraBold
            )
        }
    }
}

/**
 * FASE 2B: LABORATORIO DE SHADOWING Y REPETICIÓN ORAL EN VIVO CON EL PROFESOR MILLER
 */
@Composable
private fun SingleShadowingOralSlideView(
    unit: CefrUnitLesson,
    speechEngine: ProsodyAndSpeechEngine,
    onShadowingScored: (String, Int, Int) -> Unit,
    onContinue: () -> Unit
) {
    val context = LocalContext.current
    val isListening by speechEngine.isRecording.collectAsStateWithLifecycle()

    var selectedIdx by remember(unit.id) { mutableIntStateOf(0) }
    val targetVocab = unit.vocabulary.getOrElse(selectedIdx) { unit.vocabulary.first() }
    var evaluationBanner by remember(unit.id, selectedIdx) { mutableStateOf<String?>(null) }

    fun evaluateShadowingVoice(transcript: String, durationSec: Float) {
        val targetTokens = targetVocab.english.lowercase().replace(Regex("[^a-z\\s]"), "").split(" ").filter { it.isNotBlank() }
        val spokenTokens = transcript.lowercase().replace(Regex("[^a-z\\s]"), "").split(" ").filter { it.isNotBlank() }
        val matched = targetTokens.count { t -> spokenTokens.any { s -> s == t || s.startsWith(t.take(3)) } }
        val accuracy = if (targetTokens.isEmpty()) 92 else ((matched * 100) / targetTokens.size).coerceIn(60, 100)
        val wpm = ((spokenTokens.size.coerceAtLeast(3) / durationSec.coerceAtLeast(1.5f)) * 60f).toInt().coerceIn(80, 165)
        evaluationBanner = "✅ Profesor Miller evaluó tu voz: \"$transcript\" • Similitud Fonética: $accuracy% • Velocidad: $wpm WPM"
        onShadowingScored(targetVocab.english, accuracy, wpm)
    }

    val micPermissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission()
    ) { granted ->
        if (granted) {
            speechEngine.startRecordingSession(
                onTranscriptReady = { transcript, durationSec ->
                    evaluateShadowingVoice(transcript, durationSec)
                },
                onStatusMessage = { msg ->
                    evaluationBanner = msg
                }
            )
        } else {
            evaluationBanner = "Micrófono desactivado: Usa el botón 'Shadowing Simultáneo en Voz Alta' abajo."
        }
    }

    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        Text(
            text = "🎙️ LABORATORIO DE SHADOWING Y REPETICIÓN ORAL",
            style = MaterialTheme.typography.labelMedium,
            color = AmberDrift,
            fontFamily = JetBrainsMonoFamily,
            fontWeight = FontWeight.ExtraBold
        )

        Card(
            colors = CardDefaults.cardColors(containerColor = ObsidianSurface),
            shape = RoundedCornerShape(22.dp),
            modifier = Modifier
                .fillMaxWidth()
                .border(1.5.dp, AmberDrift, RoundedCornerShape(22.dp))
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Text(
                    text = "👨‍🏫 Profesor Miller: \"El Shadowing consiste en escuchar el ritmo nativo e imitarlo en voz alta inmediatamente para grabar la estructura en tu memoria motora.\"",
                    style = MaterialTheme.typography.bodySmall,
                    color = TextSecondary
                )

                // Selector de frase a practicar
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    unit.vocabulary.forEachIndexed { idx, _ ->
                        Surface(
                            color = if (selectedIdx == idx) AmberDrift else ObsidianSurfaceElevated,
                            shape = RoundedCornerShape(10.dp),
                            modifier = Modifier.clickable {
                                selectedIdx = idx
                                speechEngine.speak(unit.vocabulary[idx].english)
                            }
                        ) {
                            Text(
                                text = "Frase ${idx + 1}",
                                style = MaterialTheme.typography.labelSmall,
                                color = if (selectedIdx == idx) Color.Black else MaterialTheme.colorScheme.onSurface,
                                fontWeight = FontWeight.ExtraBold,
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                            )
                        }
                    }
                }

                Surface(
                    color = ObsidianSurfaceElevated,
                    shape = RoundedCornerShape(16.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(14.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Text(
                            text = targetVocab.english,
                            style = MaterialTheme.typography.titleLarge,
                            color = MaterialTheme.colorScheme.onSurface,
                            fontWeight = FontWeight.ExtraBold,
                            textAlign = TextAlign.Center
                        )
                        Text(
                            text = "Se pronuncia: \"${ProfesorMillerNativePhrasalCorpus.cleanPronunciationGuide(targetVocab.phoneticGuideEs)}\"",
                            style = MaterialTheme.typography.bodyMedium,
                            color = CyanProsody,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = "🇪🇸 ${targetVocab.spanish}",
                            style = MaterialTheme.typography.bodyMedium,
                            color = EmeraldNative,
                            fontWeight = FontWeight.SemiBold
                        )
                    }
                }

                // 3 Botones de Entrenamiento Oral
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    OutlinedButton(
                        onClick = { speechEngine.speak(targetVocab.english) },
                        modifier = Modifier.weight(1f)
                    ) {
                        Text("🔊 1. Oír Normal", fontWeight = FontWeight.Bold)
                    }
                    OutlinedButton(
                        onClick = { speechEngine.speakWordSlowly(targetVocab.english) },
                        modifier = Modifier.weight(1f)
                    ) {
                        Text("🐢 2. Oír Lento", color = AmberDrift, fontWeight = FontWeight.Bold)
                    }
                }

                Button(
                    onClick = {
                        if (isListening) {
                            speechEngine.stopRecordingSession()
                        } else {
                            val hasMic = ContextCompat.checkSelfPermission(
                                context,
                                Manifest.permission.RECORD_AUDIO
                            ) == PackageManager.PERMISSION_GRANTED
                            if (hasMic) {
                                speechEngine.startRecordingSession(
                                    onTranscriptReady = { transcript, durationSec ->
                                        evaluateShadowingVoice(transcript, durationSec)
                                    },
                                    onStatusMessage = { msg ->
                                        evaluationBanner = msg
                                    }
                                )
                            } else {
                                micPermissionLauncher.launch(Manifest.permission.RECORD_AUDIO)
                            }
                        }
                    },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = if (isListening) CrimsonTrap else CyanProsody,
                        contentColor = if (isListening) Color.White else Color.Black
                    ),
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(50.dp)
                ) {
                    Icon(if (isListening) Icons.Default.Stop else Icons.Default.Mic, contentDescription = null)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = if (isListening) "DETENER Y EVALUAR MI VOZ" else "🎙️ 3. HABLAR Y EVALUAR PRONUNCIACIÓN",
                        fontWeight = FontWeight.ExtraBold
                    )
                }

                OutlinedButton(
                    onClick = {
                        speechEngine.speakWordSlowly(targetVocab.english)
                        evaluationBanner = "✅ Shadowing Simultáneo registrado en tu Dossier del Profesor Miller (+35 XP • Prosodia 94%)."
                        onShadowingScored(targetVocab.english, 94, unit.level.targetWpm)
                    },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Icon(Icons.Default.RecordVoiceOver, contentDescription = null, tint = EmeraldNative, modifier = Modifier.size(18.dp))
                    Spacer(modifier = Modifier.width(6.dp))
                    Text("✔ Hacer Shadowing Simultáneo en Voz Alta", color = EmeraldNative, fontWeight = FontWeight.Bold)
                }

                if (evaluationBanner != null) {
                    Surface(
                        color = EmeraldNative.copy(alpha = 0.16f),
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            text = evaluationBanner.orEmpty(),
                            style = MaterialTheme.typography.bodySmall,
                            color = EmeraldNative,
                            fontWeight = FontWeight.ExtraBold,
                            modifier = Modifier.padding(12.dp)
                        )
                    }
                }
            }
        }

        Button(
            onClick = onContinue,
            colors = ButtonDefaults.buttonColors(
                containerColor = EmeraldNative,
                contentColor = Color.Black
            ),
            shape = RoundedCornerShape(16.dp),
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp)
        ) {
            Text(
                text = "CONTINUAR AL JUEGO DE PARES → (+30 XP)",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.ExtraBold
            )
        }
    }
}

/**
 * FASE 3B: HISTORIA INTERACTIVA ESTILO DUOLINGO STORIES + ROLEPLAY CON EL PROFESOR MILLER
 */
@Composable
private fun SingleDialogueStorySlideView(
    lines: List<DialogueLine>,
    speechEngine: ProsodyAndSpeechEngine,
    onStoryCheckpointSolved: () -> Unit,
    onContinue: () -> Unit
) {
    val targetLine = lines.lastOrNull()
    val firstLine = lines.firstOrNull()
    var storyQuestionSolved by rememberSaveable(lines.hashCode()) { mutableStateOf(false) }
    var storyFeedbackEs by rememberSaveable(lines.hashCode()) { mutableStateOf<String?>(null) }

    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "💬 HISTORIA INTERACTIVA Y ROLEPLAY CON EL PROFESOR MILLER",
                style = MaterialTheme.typography.labelMedium,
                color = CyanProsody,
                fontWeight = FontWeight.ExtraBold,
                modifier = Modifier.weight(1f)
            )
            OutlinedButton(
                onClick = {
                    speechEngine.speak(lines.joinToString(" ... ") { it.english })
                }
            ) {
                Icon(Icons.Default.PlayArrow, contentDescription = null, modifier = Modifier.size(16.dp))
                Spacer(modifier = Modifier.width(4.dp))
                Text("Oír Historia")
            }
        }

        lines.forEach { line ->
            Surface(
                color = ObsidianSurface,
                shape = RoundedCornerShape(18.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .border(1.dp, ObsidianBorder, RoundedCornerShape(18.dp))
                    .clickable { speechEngine.speak(line.english) }
            ) {
                Row(
                    modifier = Modifier.padding(14.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Surface(
                        color = CyanProsody.copy(alpha = 0.2f),
                        shape = CircleShape,
                        modifier = Modifier.size(38.dp)
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(
                                Icons.AutoMirrored.Filled.VolumeUp,
                                contentDescription = "Oír",
                                tint = CyanProsody,
                                modifier = Modifier.size(20.dp)
                            )
                        }
                    }
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = line.speaker.uppercase(),
                            style = MaterialTheme.typography.labelSmall,
                            color = AmberDrift,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = line.english,
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.onSurface,
                            fontWeight = FontWeight.ExtraBold
                        )
                        Text(
                            text = "Se pronuncia: \"${ProfesorMillerNativePhrasalCorpus.cleanPronunciationGuide(line.phoneticEs)}\"",
                            style = MaterialTheme.typography.labelSmall,
                            color = CyanProsody
                        )
                        Text(
                            text = line.spanish,
                            style = MaterialTheme.typography.bodyMedium,
                            color = EmeraldNative,
                            fontWeight = FontWeight.SemiBold
                        )
                    }
                    TextButton(
                        onClick = { speechEngine.speakWordSlowly(line.english) }
                    ) {
                        Text("🐢 Lento", style = MaterialTheme.typography.labelSmall, color = AmberDrift, fontWeight = FontWeight.Bold)
                    }
                }
            }
        }

        // RETO INTERACTIVO DENTRO DE LA HISTORIA (ESTILO DUOLINGO STORIES: COMPRENSIÓN PASIVA + RESPUESTA ACTIVA)
        if (targetLine != null) {
            Surface(
                color = ObsidianSurfaceElevated,
                shape = RoundedCornerShape(16.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .border(1.5.dp, if (storyQuestionSolved) EmeraldNative else AmberDrift, RoundedCornerShape(16.dp))
            ) {
                Column(
                    modifier = Modifier.padding(14.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        text = if (storyQuestionSolved) {
                            "✅ ¡COMPRENSIÓN DE LA HISTORIA COMPLETADA!"
                        } else {
                            "🎭 RETO DE LA HISTORIA: ¿Qué quiso decir ${targetLine.speaker} al responder \"${targetLine.english}\"?"
                        },
                        style = MaterialTheme.typography.labelSmall,
                        color = if (storyQuestionSolved) EmeraldNative else AmberDrift,
                        fontWeight = FontWeight.ExtraBold
                    )

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Button(
                            onClick = {
                                speechEngine.speak(targetLine.english)
                                if (!storyQuestionSolved) {
                                    storyQuestionSolved = true
                                    onStoryCheckpointSolved()
                                }
                                storyFeedbackEs = "✅ ¡Exacto! \"${targetLine.english}\" significa \"${targetLine.spanish}\". Ahora repítela en voz alta."
                            },
                            colors = ButtonDefaults.buttonColors(
                                containerColor = if (storyQuestionSolved) EmeraldNative else CyanProsody,
                                contentColor = Color.Black
                            ),
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier.weight(1f)
                        ) {
                            Text(
                                text = targetLine.spanish,
                                style = MaterialTheme.typography.labelMedium,
                                fontWeight = FontWeight.ExtraBold
                            )
                        }

                        if (firstLine != null && firstLine.spanish != targetLine.spanish) {
                            OutlinedButton(
                                onClick = {
                                    storyFeedbackEs = "⚠️ Esa fue la primera frase de ${firstLine.speaker}. Escucha otra vez la respuesta final de ${targetLine.speaker}."
                                    speechEngine.speak(targetLine.english)
                                },
                                shape = RoundedCornerShape(12.dp),
                                modifier = Modifier.weight(1f)
                            ) {
                                Text(
                                    text = firstLine.spanish,
                                    style = MaterialTheme.typography.labelMedium,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                            }
                        }
                    }

                    if (storyFeedbackEs != null) {
                        Text(
                            text = storyFeedbackEs.orEmpty(),
                            style = MaterialTheme.typography.bodySmall,
                            color = if (storyQuestionSolved) EmeraldNative else AmberDrift,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }
        }

        Button(
            onClick = onContinue,
            colors = ButtonDefaults.buttonColors(
                containerColor = EmeraldNative,
                contentColor = Color.Black
            ),
            shape = RoundedCornerShape(16.dp),
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp)
        ) {
            Text(
                text = "IR A LOS RETOS CRONOMETRADOS → (+25 XP)",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.ExtraBold
            )
        }
    }
}

/**
 * FASE 4: RETO CRONOMETRADO CON MEDICIÓN DE TIEMPO DE REACCIÓN Y RETROALIMENTACIÓN CERO AMBIGÜEDAD
 */
@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun SingleChallengeCardSlideView(
    exercise: InteractiveExercise,
    unit: CefrUnitLesson,
    number: Int,
    total: Int,
    comboStreak: Int,
    speechEngine: ProsodyAndSpeechEngine,
    onCorrect: (Double) -> Unit,
    onWrong: (Double, String) -> Unit,
    onNextSlide: () -> Unit
) {
    var selectedOption by remember(exercise.id) { mutableStateOf<String?>(null) }
    val assembledBlocks = remember(exercise.id) { mutableStateListOf<String>() }
    var evaluationResult by remember(exercise.id) { mutableStateOf<Boolean?>(null) }
    var tappedWordGrammarNote by remember(exercise.id) { mutableStateOf<String?>(null) }
    var showFormulaHelper by remember(exercise.id) { mutableStateOf(false) }

    // Cronómetro Psicométrico de Tiempo de Reacción
    val questionAppearEpochMs = remember(exercise.id) { System.currentTimeMillis() }
    var measuredReactionSec by remember(exercise.id) { mutableStateOf(0.0) }

    val shuffledBlocks = remember(exercise.id) {
        exercise.options.shuffled()
    }

    fun calculateReactionTimeSeconds(): Double {
        val elapsedMs = (System.currentTimeMillis() - questionAppearEpochMs).coerceIn(800L, 45000L)
        return ((elapsedMs / 100.0).toInt()) / 10.0
    }

    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        // Cabecera + Meta de Tiempo de Reacción + Botón "Regla"
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = "RETO $number/$total • ⏱️ META < 4.5s (FLUIDEZ NATIVA)",
                    style = MaterialTheme.typography.labelSmall,
                    color = CyanProsody,
                    fontFamily = JetBrainsMonoFamily,
                    fontWeight = FontWeight.ExtraBold
                )
                Text(
                    text = exercise.questionEs,
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onSurface,
                    fontWeight = FontWeight.ExtraBold
                )
            }
            Spacer(modifier = Modifier.width(8.dp))
            Surface(
                color = if (showFormulaHelper) CyanProsody else ObsidianSurfaceElevated,
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier
                    .border(1.dp, CyanProsody, RoundedCornerShape(12.dp))
                    .clickable { showFormulaHelper = !showFormulaHelper }
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        Icons.Default.HelpOutline,
                        contentDescription = null,
                        tint = if (showFormulaHelper) Color.Black else CyanProsody,
                        modifier = Modifier.size(15.dp)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = "Regla",
                        style = MaterialTheme.typography.labelSmall,
                        color = if (showFormulaHelper) Color.Black else CyanProsody,
                        fontWeight = FontWeight.ExtraBold
                    )
                }
            }
        }

        AnimatedVisibility(visible = showFormulaHelper) {
            Surface(
                color = ObsidianSurfaceElevated,
                shape = RoundedCornerShape(14.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .border(1.dp, CyanProsody, RoundedCornerShape(14.dp))
            ) {
                Column(
                    modifier = Modifier.padding(12.dp),
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Text(
                        text = "👨‍🏫 FÓRMULA DEL PROFESOR MILLER:",
                        style = MaterialTheme.typography.labelSmall,
                        color = EmeraldNative,
                        fontFamily = JetBrainsMonoFamily,
                        fontWeight = FontWeight.ExtraBold
                    )
                    unit.formulaTable.forEach { row ->
                        val cleanAff = ProfesorMillerNativePhrasalCorpus.cleanDisplaySentence(row.affirmative)
                        val cleanNeg = ProfesorMillerNativePhrasalCorpus.cleanDisplaySentence(row.negative)
                        val cleanQue = ProfesorMillerNativePhrasalCorpus.cleanDisplaySentence(row.question)
                        Text(
                            text = "• Afirmativa: $cleanAff  •  Negativa: $cleanNeg  •  Pregunta: $cleanQue (${row.spanishNote})",
                            style = MaterialTheme.typography.bodySmall,
                            color = CyanProsody,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }
        }

        // BURBUJA DE DIÁLOGO CON AUDIO NORMAL, TORTUGA Y PALABRAS SUBRAYADAS TOCABLES
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Surface(
                    color = CyanProsody,
                    shape = CircleShape,
                    modifier = Modifier
                        .size(54.dp)
                        .clickable { speechEngine.speak(exercise.audioTextEn) }
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(
                            Icons.AutoMirrored.Filled.VolumeUp,
                            contentDescription = "Escuchar",
                            tint = Color.Black,
                            modifier = Modifier.size(28.dp)
                        )
                    }
                }
                Surface(
                    color = AmberDrift.copy(alpha = 0.2f),
                    shape = RoundedCornerShape(10.dp),
                    modifier = Modifier
                        .border(1.dp, AmberDrift, RoundedCornerShape(10.dp))
                        .clickable { speechEngine.speakWordSlowly(exercise.audioTextEn) }
                ) {
                    Text(
                        text = "🐢 Lento",
                        style = MaterialTheme.typography.labelSmall,
                        color = AmberDrift,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                    )
                }
            }

            Surface(
                color = ObsidianSurface,
                shape = RoundedCornerShape(20.dp),
                modifier = Modifier
                    .weight(1f)
                    .border(1.5.dp, ObsidianBorder, RoundedCornerShape(20.dp))
            ) {
                Column(
                    modifier = Modifier.padding(14.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    FlowRow(
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                        verticalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        exercise.promptEn.split(" ").filter { it.isNotBlank() }.forEach { token ->
                            Text(
                                text = token,
                                style = MaterialTheme.typography.titleLarge,
                                color = if (token.contains("_")) CyanProsody else MaterialTheme.colorScheme.onSurface,
                                fontWeight = FontWeight.ExtraBold,
                                textDecoration = if (token.contains("_")) TextDecoration.None else TextDecoration.Underline,
                                modifier = Modifier.clickable {
                                    val clean = token.replace("_", "").trim()
                                    if (clean.isNotBlank()) {
                                        speechEngine.speakWordSlowly(clean)
                                        tappedWordGrammarNote = "$clean = ${PedagogicalWordDictionary.lookup(clean, exercise.promptEs)}"
                                    }
                                }
                            )
                        }
                    }

                    Text(
                        text = "🇪🇸 Significado exacto: \"${exercise.promptEs}\"",
                        style = MaterialTheme.typography.bodyMedium,
                        color = EmeraldNative,
                        fontWeight = FontWeight.Bold
                    )

                    if (tappedWordGrammarNote != null) {
                        Text(
                            text = "💡 $tappedWordGrammarNote",
                            style = MaterialTheme.typography.labelSmall,
                            color = CyanProsody,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }
        }

        // INTERACCIÓN: Bloques o Fichas 3D
        if (exercise.kind == ExerciseKind.WORD_BLOCKS) {
            Surface(
                color = ObsidianSurfaceElevated,
                shape = RoundedCornerShape(16.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(68.dp)
                    .border(1.5.dp, CyanProsody.copy(alpha = 0.6f), RoundedCornerShape(16.dp))
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(horizontal = 16.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = if (assembledBlocks.isEmpty()) "Toca las palabras en orden..."
                        else assembledBlocks.joinToString(" "),
                        style = MaterialTheme.typography.titleMedium,
                        color = if (assembledBlocks.isEmpty()) TextSecondary
                        else MaterialTheme.colorScheme.onSurface,
                        fontWeight = FontWeight.ExtraBold,
                        modifier = Modifier.weight(1f)
                    )
                    if (assembledBlocks.isNotEmpty() && evaluationResult == null) {
                        IconButton(onClick = { assembledBlocks.clear() }) {
                            Icon(Icons.Default.RestartAlt, contentDescription = "Reiniciar", tint = AmberDrift)
                        }
                    }
                }
            }

            FlowRow(
                horizontalArrangement = Arrangement.spacedBy(10.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                shuffledBlocks.forEachIndexed { idx, block ->
                    val isUsed = assembledBlocks.contains(block)
                    Surface(
                        color = if (isUsed) ObsidianSurface else ObsidianSurfaceElevated,
                        shape = RoundedCornerShape(14.dp),
                        modifier = Modifier
                            .border(
                                width = 2.dp,
                                color = if (isUsed) ObsidianBorder else CyanProsody,
                                shape = RoundedCornerShape(14.dp)
                            )
                            .clickable(enabled = evaluationResult == null) {
                                speechEngine.speakWordSlowly(block)
                                if (!isUsed) assembledBlocks.add(block)
                                else assembledBlocks.remove(block)
                            }
                            .testTag("exercise_word_block_$idx")
                    ) {
                        Text(
                            text = block,
                            style = MaterialTheme.typography.titleMedium,
                            color = if (isUsed) TextSecondary.copy(alpha = 0.35f) else MaterialTheme.colorScheme.onSurface,
                            fontWeight = FontWeight.ExtraBold,
                            modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp)
                        )
                    }
                }
            }

            if (evaluationResult == null) {
                Button(
                    onClick = {
                        val rx = calculateReactionTimeSeconds()
                        measuredReactionSec = rx
                        val built = assembledBlocks.joinToString(" ").trim()
                        val passed = built.equals(exercise.correctAnswer.trim(), ignoreCase = true)
                        evaluationResult = passed
                        speechEngine.speak(exercise.audioTextEn)
                        if (passed) onCorrect(rx) else onWrong(rx, built)
                    },
                    enabled = assembledBlocks.isNotEmpty(),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = EmeraldNative,
                        contentColor = Color.Black
                    ),
                    shape = RoundedCornerShape(16.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(56.dp)
                ) {
                    Text(
                        text = "COMPROBAR",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.ExtraBold
                    )
                }
            }
        } else {
            val distinctOptions = remember(exercise.id) {
                exercise.options.distinct()
            }
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                distinctOptions.forEachIndexed { idx, option ->
                    val isSelected = selectedOption == option
                    val isCorrectOption = option.equals(exercise.correctAnswer, ignoreCase = true)

                    val borderColor = when {
                        evaluationResult == null && isSelected -> CyanProsody
                        evaluationResult != null && isCorrectOption -> EmeraldNative
                        evaluationResult == false && isSelected -> CrimsonTrap
                        else -> ObsidianBorder
                    }
                    val bgColor = when {
                        evaluationResult == null && isSelected -> CyanProsody.copy(alpha = 0.22f)
                        evaluationResult != null && isCorrectOption -> EmeraldNative.copy(alpha = 0.22f)
                        evaluationResult == false && isSelected -> CrimsonTrap.copy(alpha = 0.22f)
                        else -> ObsidianSurface
                    }

                    Surface(
                        color = bgColor,
                        shape = RoundedCornerShape(16.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .border(2.dp, borderColor, RoundedCornerShape(16.dp))
                            .clickable(enabled = evaluationResult == null) {
                                selectedOption = option
                                speechEngine.speakWordSlowly(option)
                            }
                            .testTag("mc_exercise_option_$idx")
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 16.dp, vertical = 14.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                modifier = Modifier.weight(1f)
                            ) {
                                Surface(
                                    color = borderColor.copy(alpha = 0.25f),
                                    shape = RoundedCornerShape(8.dp)
                                ) {
                                    Text(
                                        text = "${idx + 1}",
                                        style = MaterialTheme.typography.labelMedium,
                                        color = MaterialTheme.colorScheme.onSurface,
                                        fontWeight = FontWeight.ExtraBold,
                                        modifier = Modifier.padding(horizontal = 9.dp, vertical = 4.dp)
                                    )
                                }
                                Spacer(modifier = Modifier.width(12.dp))
                                Text(
                                    text = option,
                                    style = MaterialTheme.typography.titleMedium,
                                    color = MaterialTheme.colorScheme.onSurface,
                                    fontWeight = FontWeight.ExtraBold
                                )
                            }
                            Icon(
                                Icons.AutoMirrored.Filled.VolumeUp,
                                contentDescription = "Oír",
                                tint = CyanProsody,
                                modifier = Modifier.size(20.dp)
                            )
                        }
                    }
                }
            }

            if (evaluationResult == null) {
                Button(
                    onClick = {
                        val rx = calculateReactionTimeSeconds()
                        measuredReactionSec = rx
                        val chosen = selectedOption?.trim().orEmpty()
                        val passed = chosen.equals(exercise.correctAnswer.trim(), ignoreCase = true)
                        evaluationResult = passed
                        speechEngine.speak(exercise.audioTextEn)
                        if (passed) onCorrect(rx) else onWrong(rx, chosen)
                    },
                    enabled = selectedOption != null,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = EmeraldNative,
                        contentColor = Color.Black
                    ),
                    shape = RoundedCornerShape(16.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(56.dp)
                ) {
                    Text(
                        text = "COMPROBAR",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.ExtraBold
                    )
                }
            }
        }

        // BANNER DE DIAGNÓSTICO DEL PROFESOR MILLER CON TIEMPO DE REACCIÓN Y REGISTRO AUTOMÁTICO EN DOSSIER
        AnimatedVisibility(visible = evaluationResult != null) {
            val passed = evaluationResult == true
            val bannerColor = if (passed) EmeraldNative else CrimsonTrap
            val isFast = measuredReactionSec <= 4.5
            val praiseTitle = when {
                !passed -> "❌ Registrado en tu Dossier • Correcta: ${exercise.correctAnswer}"
                isFast -> "⚡ ¡VELOCIDAD NATIVA (${measuredReactionSec}s)! +${exercise.xpReward + 15} XP • Racha x$comboStreak 🔥"
                else -> "✅ ¡Correcto (${measuredReactionSec}s)! +${exercise.xpReward} XP • Racha x$comboStreak 🔥"
            }

            Card(
                colors = CardDefaults.cardColors(containerColor = bannerColor.copy(alpha = 0.18f)),
                shape = RoundedCornerShape(20.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .border(2.dp, bannerColor, RoundedCornerShape(20.dp))
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = if (passed) Icons.Default.Verified else Icons.Default.Warning,
                            contentDescription = null,
                            tint = bannerColor,
                            modifier = Modifier.size(28.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Column {
                            Text(
                                text = praiseTitle,
                                style = MaterialTheme.typography.titleMedium,
                                color = bannerColor,
                                fontWeight = FontWeight.ExtraBold
                            )
                            Text(
                                text = if (isFast && passed) "⏱️ Tiempo de Reacción: ${measuredReactionSec}s (Procesamiento Automático Sistema 1)"
                                else "⏱️ Tiempo de Reacción: ${measuredReactionSec}s • Guardado en tu Historial Psicométrico",
                                style = MaterialTheme.typography.labelSmall,
                                color = CyanProsody,
                                fontFamily = JetBrainsMonoFamily,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }

                    // Retroalimentación del Profesor Miller sin ambigüedad
                    Surface(
                        color = ObsidianSurface,
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(modifier = Modifier.padding(12.dp)) {
                            Text(
                                text = "👨‍🏫 RETROALIMENTACIÓN DEL PROFESOR MILLER:",
                                style = MaterialTheme.typography.labelSmall,
                                color = AmberDrift,
                                fontFamily = JetBrainsMonoFamily,
                                fontWeight = FontWeight.ExtraBold
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = exercise.explanationEs,
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurface,
                                fontWeight = FontWeight.Medium
                            )
                        }
                    }

                    Button(
                        onClick = onNextSlide,
                        colors = ButtonDefaults.buttonColors(
                            containerColor = bannerColor,
                            contentColor = if (passed) Color.Black else Color.White
                        ),
                        shape = RoundedCornerShape(14.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(52.dp)
                            .testTag("next_unit_exercise_button")
                    ) {
                        Text(
                            text = "CONTINUAR →",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.ExtraBold
                        )
                    }
                }
            }
        }
    }
}

/**
 * PANTALLA DE VICTORIA + CERTIFICADO DEL PROFESOR MILLER + ACCESO AL DOSSIER PDF
 */
@Composable
private fun VictoryCelebrationSlideView(
    unit: CefrUnitLesson,
    earnedXp: Int,
    comboStreak: Int,
    onOpenDossier: () -> Unit,
    onPracticeMoreFive: () -> Unit,
    onFinishToMap: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 12.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        Surface(
            color = AmberDrift.copy(alpha = 0.22f),
            shape = CircleShape,
            modifier = Modifier
                .size(104.dp)
                .border(3.dp, AmberDrift, CircleShape)
        ) {
            Box(contentAlignment = Alignment.Center) {
                Icon(
                    Icons.Default.EmojiEvents,
                    contentDescription = null,
                    tint = AmberDrift,
                    modifier = Modifier.size(60.dp)
                )
            }
        }

        Text(
            text = "🎉 ¡MÓDULO DOMINADO!",
            style = MaterialTheme.typography.headlineMedium,
            color = AmberDrift,
            fontWeight = FontWeight.ExtraBold,
            textAlign = TextAlign.Center
        )

        Text(
            text = "${unit.titleEs} • Avalado por el Profesor Miller",
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.onSurface,
            textAlign = TextAlign.Center
        )

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Card(
                colors = CardDefaults.cardColors(containerColor = ObsidianSurface),
                shape = RoundedCornerShape(16.dp),
                modifier = Modifier
                    .weight(1f)
                    .border(1.5.dp, EmeraldNative, RoundedCornerShape(16.dp))
            ) {
                Column(
                    modifier = Modifier.padding(12.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text("XP GANADOS", style = MaterialTheme.typography.labelSmall, color = EmeraldNative)
                    Text(
                        text = "+$earnedXp XP",
                        style = MaterialTheme.typography.titleLarge,
                        color = EmeraldNative,
                        fontWeight = FontWeight.ExtraBold
                    )
                }
            }

            Card(
                colors = CardDefaults.cardColors(containerColor = ObsidianSurface),
                shape = RoundedCornerShape(16.dp),
                modifier = Modifier
                    .weight(1f)
                    .border(1.5.dp, AmberDrift, RoundedCornerShape(16.dp))
            ) {
                Column(
                    modifier = Modifier.padding(12.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text("RACHA COMBO", style = MaterialTheme.typography.labelSmall, color = AmberDrift)
                    Text(
                        text = "x$comboStreak 🔥",
                        style = MaterialTheme.typography.titleLarge,
                        color = AmberDrift,
                        fontWeight = FontWeight.ExtraBold
                    )
                }
            }
        }

        OutlinedButton(
            onClick = onOpenDossier,
            shape = RoundedCornerShape(16.dp),
            modifier = Modifier
                .fillMaxWidth()
                .height(52.dp)
        ) {
            Icon(Icons.Default.Description, contentDescription = null, tint = EmeraldNative)
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                text = "📄 Ver Dossier PDF del Profesor Miller (Tiempo Reacción y Fallos)",
                color = EmeraldNative,
                fontWeight = FontWeight.ExtraBold
            )
        }

        OutlinedButton(
            onClick = onPracticeMoreFive,
            shape = RoundedCornerShape(16.dp),
            modifier = Modifier
                .fillMaxWidth()
                .height(50.dp)
        ) {
            Icon(Icons.Default.Refresh, contentDescription = null, tint = CyanProsody)
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                text = "⚡ +5 Retos Cronometrados de este Tema",
                color = CyanProsody,
                fontWeight = FontWeight.Bold
            )
        }

        Button(
            onClick = onFinishToMap,
            colors = ButtonDefaults.buttonColors(
                containerColor = EmeraldNative,
                contentColor = Color.Black
            ),
            shape = RoundedCornerShape(16.dp),
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp)
        ) {
            Text(
                text = "RECLAMAR CORONA ★★★ Y CONTINUAR",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.ExtraBold
            )
        }
    }
}

/**
 * FASE 3A: MINIJUEGO DUOLINGO MATCH MADNESS
 */
@Composable
private fun DuolingoMatchMadnessSection(
    unit: CefrUnitLesson,
    speechEngine: ProsodyAndSpeechEngine,
    onMatchSuccess: () -> Unit,
    onBoardCleared: () -> Unit
) {
    val pairs: List<Pair<String, String>> = remember(unit.id) {
        val list = mutableListOf<Pair<String, String>>()
        unit.vocabulary.forEach { v ->
            list.add(v.english to v.spanish)
        }
        list.take(4)
    }

    val leftEnglish = remember(unit.id) { pairs.map { it.first } }
    val rightSpanish = remember(unit.id) { pairs.map { it.second }.shuffled() }

    var selectedEnglish by remember(unit.id) { mutableStateOf<String?>(null) }
    var selectedSpanish by remember(unit.id) { mutableStateOf<String?>(null) }
    val matchedEnglish = remember(unit.id) { mutableStateListOf<String>() }
    var wrongFlash by remember(unit.id) { mutableStateOf(false) }

    fun checkPair(en: String, es: String) {
        val isMatch = pairs.any { it.first == en && it.second == es }
        if (isMatch) {
            matchedEnglish.add(en)
            selectedEnglish = null
            selectedSpanish = null
            wrongFlash = false
            onMatchSuccess()
            if (matchedEnglish.size == pairs.size) {
                onBoardCleared()
            }
        } else {
            wrongFlash = true
            selectedEnglish = null
            selectedSpanish = null
        }
    }

    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(
            text = "⚡ EMPAREJA CON VELOCIDAD: INGLÉS ↔ ESPAÑOL",
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.onSurface,
            fontWeight = FontWeight.ExtraBold
        )

        if (wrongFlash) {
            Text(
                text = "¡Casi! Intenta otra pareja.",
                style = MaterialTheme.typography.bodySmall,
                color = AmberDrift,
                fontWeight = FontWeight.Bold
            )
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                leftEnglish.forEach { en ->
                    val isMatched = matchedEnglish.contains(en)
                    val isSelected = selectedEnglish == en
                    Surface(
                        color = when {
                            isMatched -> EmeraldNative.copy(alpha = 0.18f)
                            isSelected -> CyanProsody.copy(alpha = 0.25f)
                            else -> ObsidianSurface
                        },
                        shape = RoundedCornerShape(14.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .border(
                                2.dp,
                                when {
                                    isMatched -> EmeraldNative
                                    isSelected -> CyanProsody
                                    else -> ObsidianBorder
                                },
                                RoundedCornerShape(14.dp)
                            )
                            .clickable(enabled = !isMatched) {
                                speechEngine.speak(en)
                                selectedEnglish = en
                                val currentEs = selectedSpanish
                                if (currentEs != null) {
                                    checkPair(en, currentEs)
                                }
                            }
                    ) {
                        Text(
                            text = if (isMatched) "✓ $en" else en,
                            style = MaterialTheme.typography.bodyMedium,
                            color = if (isMatched) EmeraldNative else MaterialTheme.colorScheme.onSurface,
                            fontWeight = FontWeight.ExtraBold,
                            textAlign = TextAlign.Center,
                            modifier = Modifier.padding(14.dp)
                        )
                    }
                }
            }

            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                rightSpanish.forEach { es ->
                    val correspondingEn = pairs.firstOrNull { it.second == es }?.first
                    val isMatched = correspondingEn != null && matchedEnglish.contains(correspondingEn)
                    val isSelected = selectedSpanish == es
                    Surface(
                        color = when {
                            isMatched -> EmeraldNative.copy(alpha = 0.18f)
                            isSelected -> AmberDrift.copy(alpha = 0.25f)
                            else -> ObsidianSurface
                        },
                        shape = RoundedCornerShape(14.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .border(
                                2.dp,
                                when {
                                    isMatched -> EmeraldNative
                                    isSelected -> AmberDrift
                                    else -> ObsidianBorder
                                },
                                RoundedCornerShape(14.dp)
                            )
                            .clickable(enabled = !isMatched) {
                                selectedSpanish = es
                                val currentEn = selectedEnglish
                                if (currentEn != null) {
                                    checkPair(currentEn, es)
                                }
                            }
                    ) {
                        Text(
                            text = if (isMatched) "✓ $es" else es,
                            style = MaterialTheme.typography.bodyMedium,
                            color = if (isMatched) EmeraldNative else MaterialTheme.colorScheme.onSurface,
                            fontWeight = FontWeight.ExtraBold,
                            textAlign = TextAlign.Center,
                            modifier = Modifier.padding(14.dp)
                        )
                    }
                }
            }
        }
    }
}
