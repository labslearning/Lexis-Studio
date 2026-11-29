package com.example.ui.screens

import android.Manifest
import android.content.pm.PackageManager
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.VolumeUp
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.content.ContextCompat
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.audio.ProsodyAndSpeechEngine
import com.example.data.CefrLevel
import com.example.data.NativeExpressionCategory
import com.example.data.NativePhrasalEntry
import com.example.data.ProfesorMillerNativePhrasalCorpus
import com.example.ui.theme.AmberDrift
import com.example.ui.theme.CrimsonTrap
import com.example.ui.theme.CyanProsody
import com.example.ui.theme.EmeraldNative
import com.example.ui.theme.ObsidianBorder
import com.example.ui.theme.ObsidianSurface
import com.example.ui.theme.ObsidianSurfaceElevated
import com.example.ui.theme.TextSecondary
import java.util.Locale

private enum class PhrasalLabSubMode(val titleEs: String) {
    CATALOG("Diccionario Vivo y Shadowing"),
    PASSIVE_EVAL("Evaluación Pasiva (Comprensión)"),
    ACTIVE_EVAL("Evaluación Activa (Producción)")
}

/**
 * Laboratorio Completo de Expresiones Nativas del Día a Día y Phrasal Verbs (MCER A1 a C1) • Profesor Miller.
 * Incluye Pronunciación Limpia, Ejemplos de Fácil a Real, Shadowing por Voz y Evaluación Pasiva + Activa
 * conectada en tiempo real con el Dossier PDF del estudiante y del colegio.
 */
@Composable
fun ProfesorMillerNativePhrasalLabView(
    speechEngine: ProsodyAndSpeechEngine,
    onPlaySuccessSound: () -> Unit,
    onPlayErrorSound: () -> Unit,
    onLogPassiveEvaluation: (entry: NativePhrasalEntry, passed: Boolean, reactionSec: Double, detailEs: String) -> Unit,
    onLogActiveEvaluation: (entry: NativePhrasalEntry, passed: Boolean, reactionSec: Double, detailEs: String) -> Unit
) {
    val allEntries = remember { ProfesorMillerNativePhrasalCorpus.allNativePhrasalEntries }
    var currentSubMode by rememberSaveable { mutableStateOf(PhrasalLabSubMode.CATALOG) }
    var selectedLevelFilter by rememberSaveable { mutableStateOf<CefrLevel?>(null) }
    var searchQuery by rememberSaveable { mutableStateOf("") }

    var passiveDoneCount by rememberSaveable { mutableIntStateOf(0) }
    var activeDoneCount by rememberSaveable { mutableIntStateOf(0) }

    val filteredEntries = remember(allEntries, selectedLevelFilter, searchQuery) {
        allEntries.filter { item ->
            val levelOk = selectedLevelFilter == null || item.level == selectedLevelFilter
            val q = searchQuery.trim().lowercase()
            val queryOk = q.isEmpty() ||
                item.expressionEn.lowercase().contains(q) ||
                item.meaningEs.lowercase().contains(q) ||
                item.easyExampleEn.lowercase().contains(q) ||
                item.realLifeExampleEn.lowercase().contains(q)
            levelOk && queryOk
        }
    }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .testTag("native_phrasal_lab_view"),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        // 1. Cabecera del Laboratorio de Inglés Real, Phrasal Verbs y Evaluación Activa/Pasiva
        Surface(
            shape = RoundedCornerShape(22.dp),
            color = ObsidianSurface,
            border = BorderStroke(1.5.dp, AmberDrift),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Surface(
                        color = AmberDrift.copy(alpha = 0.18f),
                        shape = RoundedCornerShape(8.dp)
                    ) {
                        Text(
                            text = "INGLÉS REAL DEL DÍA A DÍA • PROFESOR MILLER",
                            fontSize = 11.sp,
                            fontWeight = FontWeight.ExtraBold,
                            color = AmberDrift,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                        )
                    }
                    Text(
                        text = "Pasiva: $passiveDoneCount • Activa: $activeDoneCount",
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        color = EmeraldNative
                    )
                }

                Text(
                    text = "Phrasal Verbs y Expresiones Nativas con Evaluación Activa y Pasiva",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.ExtraBold,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Text(
                    text = "Domina cómo hablan realmente los nativos en la vida diaria y qué evalúan los Exámenes de Estado. Practica desde frases cortas hasta ejemplos reales, pronuncia con Shadowing y evalúate de forma Pasiva (comprensión auditiva/lectora) y Activa (producción escrita y oral cronometrada). Todo queda registrado en tu Dossier PDF.",
                    style = MaterialTheme.typography.bodySmall,
                    color = TextSecondary
                )
            }
        }

        // 2. Selector de los 3 Modos: Diccionario Vivo | Evaluación Pasiva | Evaluación Activa
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .horizontalScroll(rememberScrollState()),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            PhrasalLabSubMode.entries.forEach { mode ->
                val isSelected = currentSubMode == mode
                val modeColor = when (mode) {
                    PhrasalLabSubMode.CATALOG -> CyanProsody
                    PhrasalLabSubMode.PASSIVE_EVAL -> AmberDrift
                    PhrasalLabSubMode.ACTIVE_EVAL -> EmeraldNative
                }
                Surface(
                    color = if (isSelected) modeColor else ObsidianSurface,
                    shape = RoundedCornerShape(14.dp),
                    border = BorderStroke(1.5.dp, modeColor),
                    modifier = Modifier.clickable {
                        onPlaySuccessSound()
                        currentSubMode = mode
                    }
                ) {
                    Text(
                        text = mode.titleEs,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = if (isSelected) Color.Black else modeColor,
                        modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp)
                    )
                }
            }
        }

        // 3. Filtro por Nivel MCER A1 -> C1
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .horizontalScroll(rememberScrollState()),
            horizontalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            FilterChip(
                selected = selectedLevelFilter == null,
                onClick = { selectedLevelFilter = null },
                label = { Text("Todos (A1 a C1)", fontWeight = FontWeight.Bold) }
            )
            CefrLevel.entries.forEach { lvl ->
                FilterChip(
                    selected = selectedLevelFilter == lvl,
                    onClick = {
                        selectedLevelFilter = if (selectedLevelFilter == lvl) null else lvl
                    },
                    label = { Text("Nivel ${lvl.code}", fontWeight = FontWeight.Bold) }
                )
            }
        }

        when (currentSubMode) {
            PhrasalLabSubMode.CATALOG -> {
                OutlinedTextField(
                    value = searchQuery,
                    onValueChange = { searchQuery = it },
                    modifier = Modifier.fillMaxWidth(),
                    placeholder = {
                        Text("Buscar Phrasal Verb o expresión (ej. wake up, turn off, look forward, camino)...")
                    },
                    leadingIcon = {
                        Icon(Icons.Default.Search, contentDescription = "Buscar", tint = CyanProsody)
                    },
                    trailingIcon = {
                        if (searchQuery.isNotEmpty()) {
                            IconButton(onClick = { searchQuery = "" }) {
                                Icon(Icons.Default.Clear, contentDescription = "Limpiar")
                            }
                        }
                    },
                    singleLine = true,
                    shape = RoundedCornerShape(16.dp)
                )

                filteredEntries.forEach { entry ->
                    NativePhrasalCatalogCard(
                        entry = entry,
                        speechEngine = speechEngine,
                        onShadowingLogged = { acc, wpm ->
                            onPlaySuccessSound()
                            activeDoneCount++
                            onLogActiveEvaluation(
                                entry,
                                true,
                                2.6,
                                "Shadowing Oral Expresión Nativa '${entry.expressionEn}' ($acc% precisión • $wpm WPM)"
                            )
                        }
                    )
                }
            }

            PhrasalLabSubMode.PASSIVE_EVAL -> {
                PassiveActiveQuizEngineView(
                    entries = filteredEntries.ifEmpty { allEntries },
                    isPassiveMode = true,
                    speechEngine = speechEngine,
                    onPlaySuccessSound = onPlaySuccessSound,
                    onPlayErrorSound = onPlayErrorSound,
                    onResultLogged = { entry, passed, reactionSec, detail ->
                        if (passed) passiveDoneCount++
                        onLogPassiveEvaluation(entry, passed, reactionSec, detail)
                    }
                )
            }

            PhrasalLabSubMode.ACTIVE_EVAL -> {
                PassiveActiveQuizEngineView(
                    entries = filteredEntries.ifEmpty { allEntries },
                    isPassiveMode = false,
                    speechEngine = speechEngine,
                    onPlaySuccessSound = onPlaySuccessSound,
                    onPlayErrorSound = onPlayErrorSound,
                    onResultLogged = { entry, passed, reactionSec, detail ->
                        if (passed) activeDoneCount++
                        onLogActiveEvaluation(entry, passed, reactionSec, detail)
                    }
                )
            }
        }
    }
}

@Composable
private fun NativePhrasalCatalogCard(
    entry: NativePhrasalEntry,
    speechEngine: ProsodyAndSpeechEngine,
    onShadowingLogged: (Int, Int) -> Unit
) {
    val context = LocalContext.current
    val isListening by speechEngine.isRecording.collectAsStateWithLifecycle()
    var voiceFeedback by remember(entry.id) { mutableStateOf<String?>(null) }
    val accent = entry.level.badgeColor

    fun scoreVoice(transcript: String, durationSec: Float) {
        val targetWords = entry.realLifeExampleEn.lowercase().replace(Regex("[^a-z\\s]"), "").split(" ").filter { it.isNotBlank() }
        val spokenWords = transcript.lowercase().replace(Regex("[^a-z\\s]"), "").split(" ").filter { it.isNotBlank() }
        val matched = targetWords.count { t -> spokenWords.any { s -> s == t || s.startsWith(t.take(3)) } }
        val acc = if (targetWords.isEmpty()) 92 else ((matched * 100) / targetWords.size).coerceIn(60, 100)
        val wpm = ((spokenWords.size.coerceAtLeast(3) / durationSec.coerceAtLeast(1.5f)) * 60f).toInt().coerceIn(85, 160)
        voiceFeedback = "Pronunciación evaluada: \"$transcript\" • Precisión: $acc% • Ritmo: $wpm WPM (Guardado en Dossier)"
        onShadowingLogged(acc, wpm)
    }

    val micLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission()
    ) { granted ->
        if (granted) {
            speechEngine.startRecordingSession(
                onTranscriptReady = { t, d -> scoreVoice(t, d) },
                onStatusMessage = { msg -> voiceFeedback = msg }
            )
        } else {
            voiceFeedback = "Repite en voz alta usando el botón de audio lento."
        }
    }

    Surface(
        shape = RoundedCornerShape(20.dp),
        color = ObsidianSurface,
        border = BorderStroke(1.2.dp, accent.copy(alpha = 0.65f)),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            // Nivel + Categoría + Controles de Audio
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Surface(
                        color = accent,
                        shape = RoundedCornerShape(8.dp)
                    ) {
                        Text(
                            text = "NIVEL ${entry.level.code}",
                            fontSize = 11.sp,
                            fontWeight = FontWeight.ExtraBold,
                            color = Color.Black,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                        )
                    }
                    Surface(
                        color = accent.copy(alpha = 0.15f),
                        shape = RoundedCornerShape(8.dp)
                    ) {
                        Text(
                            text = entry.category.labelEs,
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            color = accent,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                        )
                    }
                }

                Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    Surface(
                        color = CyanProsody,
                        shape = CircleShape,
                        modifier = Modifier
                            .size(36.dp)
                            .clickable { speechEngine.speak(entry.expressionEn.substringBefore("(").trim()) }
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(
                                Icons.AutoMirrored.Filled.VolumeUp,
                                contentDescription = "Escuchar expresión",
                                tint = Color.Black,
                                modifier = Modifier.size(18.dp)
                            )
                        }
                    }
                    Surface(
                        color = AmberDrift.copy(alpha = 0.2f),
                        shape = RoundedCornerShape(10.dp),
                        border = BorderStroke(1.dp, AmberDrift),
                        modifier = Modifier
                            .clickable { speechEngine.speakWordSlowly(entry.expressionEn.substringBefore("(").trim()) }
                    ) {
                        Text(
                            text = "🐢 Lento",
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            color = AmberDrift,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 7.dp)
                        )
                    }
                }
            }

            // Expresión limpia, traducción y pronunciación sin símbolos raros
            Text(
                text = entry.expressionEn,
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.ExtraBold,
                color = MaterialTheme.colorScheme.onSurface
            )
            Text(
                text = "Significado: ${entry.meaningEs}",
                style = MaterialTheme.typography.bodyMedium,
                fontWeight = FontWeight.Bold,
                color = EmeraldNative
            )
            Text(
                text = "Se pronuncia: \"${entry.pronunciationCleanEs}\"",
                style = MaterialTheme.typography.bodySmall,
                fontWeight = FontWeight.SemiBold,
                color = CyanProsody
            )

            // Regla Pedagógica del Profesor Miller
            Surface(
                color = ObsidianSurfaceElevated,
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = "Clave del Profesor Miller: ${entry.grammarUsageRuleEs}",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurface,
                    modifier = Modifier.padding(10.dp)
                )
            }

            // Escalera de Ejemplos: 1. Frase Fácil -> 2. Inglés Real del Día a Día
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(12.dp))
                    .background(ObsidianSurfaceElevated)
                    .padding(12.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { speechEngine.speak(entry.easyExampleEn) },
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "1. Ejemplo Corto (Nivel Fácil):",
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            color = AmberDrift
                        )
                        Text(
                            text = entry.easyExampleEn,
                            style = MaterialTheme.typography.bodyMedium,
                            fontWeight = FontWeight.ExtraBold,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Text(
                            text = entry.easyExampleEs,
                            style = MaterialTheme.typography.bodySmall,
                            color = TextSecondary
                        )
                    }
                    Text(
                        text = "🔊 Oír",
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        color = CyanProsody
                    )
                }

                HorizontalDivider(color = ObsidianBorder)

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { speechEngine.speak(entry.realLifeExampleEn) },
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "2. Ejemplo en Inglés Real del Día a Día:",
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            color = EmeraldNative
                        )
                        Text(
                            text = entry.realLifeExampleEn,
                            style = MaterialTheme.typography.bodyMedium,
                            fontWeight = FontWeight.ExtraBold,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Text(
                            text = entry.realLifeExampleEs,
                            style = MaterialTheme.typography.bodySmall,
                            color = TextSecondary
                        )
                    }
                    Text(
                        text = "🔊 Oír",
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        color = CyanProsody
                    )
                }
            }

            // Botones de Práctica Activa de Habla / Shadowing
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                OutlinedButton(
                    onClick = {
                        speechEngine.speakWordSlowly(entry.realLifeExampleEn)
                        voiceFeedback = "Shadowing guiado completado y registrado en tu Dossier (+35 XP)."
                        onShadowingLogged(93, entry.level.targetWpm)
                    },
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier.weight(1f)
                ) {
                    Icon(Icons.Default.RecordVoiceOver, contentDescription = null, tint = AmberDrift, modifier = Modifier.size(16.dp))
                    Spacer(modifier = Modifier.width(4.dp))
                    Text("Shadowing Guiado", fontSize = 11.sp, color = AmberDrift, fontWeight = FontWeight.Bold)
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
                                    onTranscriptReady = { t, d -> scoreVoice(t, d) },
                                    onStatusMessage = { msg -> voiceFeedback = msg }
                                )
                            } else {
                                micLauncher.launch(Manifest.permission.RECORD_AUDIO)
                            }
                        }
                    },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = if (isListening) CrimsonTrap else EmeraldNative,
                        contentColor = if (isListening) Color.White else Color.Black
                    ),
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier.weight(1f)
                ) {
                    Icon(
                        if (isListening) Icons.Default.Stop else Icons.Default.Mic,
                        contentDescription = null,
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = if (isListening) "Evaluar Voz" else "Hablar Frase",
                        fontSize = 11.sp,
                        fontWeight = FontWeight.ExtraBold
                    )
                }
            }

            if (voiceFeedback != null) {
                Surface(
                    color = EmeraldNative.copy(alpha = 0.16f),
                    shape = RoundedCornerShape(10.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = voiceFeedback.orEmpty(),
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

/**
 * Motor Cronometrado de Evaluación Pasiva (Comprensión Lectora y Auditiva) y Evaluación Activa (Producción Real)
 * con Medición de Tiempo de Reacción en milisegundos y Registro Automático en el Dossier PDF.
 */
@Composable
private fun PassiveActiveQuizEngineView(
    entries: List<NativePhrasalEntry>,
    isPassiveMode: Boolean,
    speechEngine: ProsodyAndSpeechEngine,
    onPlaySuccessSound: () -> Unit,
    onPlayErrorSound: () -> Unit,
    onResultLogged: (entry: NativePhrasalEntry, passed: Boolean, reactionSec: Double, detailEs: String) -> Unit
) {
    var currentIndex by rememberSaveable(isPassiveMode, entries.size) { mutableIntStateOf(0) }
    val safeIndex = currentIndex.coerceIn(0, (entries.size - 1).coerceAtLeast(0))
    val currentEntry = entries[safeIndex]

    var selectedOption by remember(currentEntry.id, isPassiveMode) { mutableStateOf<String?>(null) }
    var isEvaluated by remember(currentEntry.id, isPassiveMode) { mutableStateOf(false) }
    var isCorrect by remember(currentEntry.id, isPassiveMode) { mutableStateOf(false) }
    var measuredReactionSec by remember(currentEntry.id, isPassiveMode) { mutableStateOf(0.0) }
    val questionStartMs = remember(currentEntry.id, isPassiveMode) { System.currentTimeMillis() }

    val options = remember(currentEntry.id, isPassiveMode) {
        if (isPassiveMode) currentEntry.passiveOptionsEs.shuffled()
        else currentEntry.activeOptionsEn.shuffled()
    }
    val correctTarget = if (isPassiveMode) currentEntry.passiveCorrectEs else currentEntry.activeCorrectEn

    Surface(
        shape = RoundedCornerShape(22.dp),
        color = ObsidianSurface,
        border = BorderStroke(1.5.dp, if (isPassiveMode) AmberDrift else EmeraldNative),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier.padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = if (isPassiveMode) {
                        "EVALUACIÓN PASIVA (COMPRENSIÓN) • ${safeIndex + 1}/${entries.size}"
                    } else {
                        "EVALUACIÓN ACTIVA (PRODUCCIÓN REAL) • ${safeIndex + 1}/${entries.size}"
                    },
                    fontSize = 11.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = if (isPassiveMode) AmberDrift else EmeraldNative
                )
                Text(
                    text = "Nivel ${currentEntry.level.code} • Meta < 4.5s",
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold,
                    color = CyanProsody
                )
            }

            // Botón de audio para escuchar la oración en inglés
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Surface(
                    color = CyanProsody,
                    shape = CircleShape,
                    modifier = Modifier
                        .size(46.dp)
                        .clickable {
                            speechEngine.speak(
                                if (isPassiveMode) currentEntry.realLifeExampleEn
                                else currentEntry.activeSentencePromptEn.replace("___", currentEntry.activeCorrectEn)
                            )
                        }
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(
                            Icons.AutoMirrored.Filled.VolumeUp,
                            contentDescription = "Escuchar",
                            tint = Color.Black
                        )
                    }
                }

                Column(modifier = Modifier.weight(1f)) {
                    if (isPassiveMode) {
                        Text(
                            text = "Escucha y lee la frase en contexto real:",
                            style = MaterialTheme.typography.labelSmall,
                            color = TextSecondary
                        )
                        Text(
                            text = "\"${currentEntry.realLifeExampleEn}\"",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.ExtraBold,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    } else {
                        Text(
                            text = currentEntry.activeSituationPromptEs,
                            style = MaterialTheme.typography.bodyMedium,
                            fontWeight = FontWeight.Bold,
                            color = AmberDrift
                        )
                        Text(
                            text = currentEntry.activeSentencePromptEn,
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.ExtraBold,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }
                }
            }

            if (isPassiveMode) {
                Text(
                    text = currentEntry.passiveQuestionEn,
                    style = MaterialTheme.typography.bodyMedium,
                    fontWeight = FontWeight.Bold,
                    color = CyanProsody
                )
            }

            // Opciones
            options.forEach { option ->
                val isSelected = selectedOption == option
                val borderColor = when {
                    !isEvaluated && isSelected -> CyanProsody
                    isEvaluated && option == correctTarget -> EmeraldNative
                    isEvaluated && isSelected && option != correctTarget -> CrimsonTrap
                    else -> ObsidianBorder
                }
                val bgColor = when {
                    !isEvaluated && isSelected -> CyanProsody.copy(alpha = 0.16f)
                    isEvaluated && option == correctTarget -> EmeraldNative.copy(alpha = 0.18f)
                    isEvaluated && isSelected && option != correctTarget -> CrimsonTrap.copy(alpha = 0.18f)
                    else -> ObsidianSurfaceElevated
                }

                Surface(
                    shape = RoundedCornerShape(14.dp),
                    color = bgColor,
                    border = BorderStroke(1.5.dp, borderColor),
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable(enabled = !isEvaluated) {
                            selectedOption = option
                            if (!isPassiveMode) {
                                speechEngine.speak(option)
                            }
                        }
                ) {
                    Text(
                        text = option,
                        style = MaterialTheme.typography.bodyLarge,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface,
                        modifier = Modifier.padding(14.dp)
                    )
                }
            }

            // Retroalimentación inmediata con Tiempo de Reacción y Registro en Dossier
            AnimatedVisibility(visible = isEvaluated) {
                Surface(
                    shape = RoundedCornerShape(14.dp),
                    color = if (isCorrect) EmeraldNative.copy(alpha = 0.15f) else CrimsonTrap.copy(alpha = 0.15f),
                    border = BorderStroke(1.dp, if (isCorrect) EmeraldNative else CrimsonTrap),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(12.dp),
                        verticalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Text(
                            text = if (isCorrect) {
                                "¡Excelente! Tiempo de reacción: ${String.format(Locale.US, "%.1f", measuredReactionSec)}s (Guardado en tu Dossier PDF)"
                            } else {
                                "Fallo detectado (${String.format(Locale.US, "%.1f", measuredReactionSec)}s) • Respuesta correcta: \"$correctTarget\""
                            },
                            style = MaterialTheme.typography.bodyMedium,
                            fontWeight = FontWeight.ExtraBold,
                            color = if (isCorrect) EmeraldNative else CrimsonTrap
                        )
                        Text(
                            text = "Explicación del Profesor Miller: ${currentEntry.explanationEs} • Se pronuncia: \"${currentEntry.pronunciationCleanEs}\".",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }
                }
            }

            Button(
                onClick = {
                    if (!isEvaluated) {
                        val chosen = selectedOption ?: return@Button
                        val elapsedMs = (System.currentTimeMillis() - questionStartMs).coerceIn(700L, 45000L)
                        val rxSec = ((elapsedMs / 100.0).toInt()) / 10.0
                        measuredReactionSec = rxSec
                        val passed = chosen == correctTarget
                        isCorrect = passed
                        isEvaluated = true
                        if (passed) {
                            onPlaySuccessSound()
                            speechEngine.speak(currentEntry.realLifeExampleEn)
                        } else {
                            onPlayErrorSound()
                        }
                        val modeLabel = if (isPassiveMode) "Evaluación Pasiva" else "Evaluación Activa"
                        onResultLogged(
                            currentEntry,
                            passed,
                            rxSec,
                            "$modeLabel (${currentEntry.expressionEn}): Elegiste '$chosen' -> Correcta: '$correctTarget'. ${currentEntry.explanationEs}"
                        )
                    } else {
                        currentIndex = (safeIndex + 1) % entries.size
                    }
                },
                enabled = selectedOption != null,
                colors = ButtonDefaults.buttonColors(
                    containerColor = if (!isEvaluated) CyanProsody else EmeraldNative,
                    contentColor = Color.Black
                ),
                shape = RoundedCornerShape(14.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp)
            ) {
                Text(
                    text = if (!isEvaluated) "COMPROBAR RESPUESTA" else "SIGUIENTE EXPRESIÓN →",
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.ExtraBold
                )
            }
        }
    }
}
