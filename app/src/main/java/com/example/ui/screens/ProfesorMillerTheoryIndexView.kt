package com.example.ui.screens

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
import androidx.compose.foundation.verticalScroll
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
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.audio.ProsodyAndSpeechEngine
import com.example.data.*
import com.example.ui.theme.AmberDrift
import com.example.ui.theme.CrimsonTrap
import com.example.ui.theme.CyanProsody
import com.example.ui.theme.EmeraldNative
import com.example.ui.theme.ObsidianBackground
import com.example.ui.theme.ObsidianBorder
import com.example.ui.theme.ObsidianSurface
import com.example.ui.theme.ObsidianSurfaceElevated
import com.example.ui.theme.TextSecondary

/**
 * Índice Maestro de Temas MCER (Módulos 1 al 28 • Grados 1° a 11° • ~100% Espectro Gramatical Inglés)
 * con Audioclase Narrada en cada Teoría e Ingeniería Inversa Interactiva • Método del Profesor Miller.
 */
@Composable
fun ProfesorMillerTheoryIndexView(
    allUnitsOrdered: List<CefrUnitLesson>,
    unitCrowns: Map<String, Int>,
    speechEngine: ProsodyAndSpeechEngine,
    onStartPracticeModule: (CefrUnitLesson) -> Unit,
    onOpenTheoryModal: (CefrUnitLesson) -> Unit
) {
    var searchQuery by remember { mutableStateOf("") }
    var selectedLevelFilter by remember { mutableStateOf<CefrLevel?>(null) }
    var expandedModuleId by remember { mutableStateOf<String?>(allUnitsOrdered.firstOrNull()?.id) }

    val filteredUnits = remember(allUnitsOrdered, searchQuery, selectedLevelFilter) {
        allUnitsOrdered.filter { unit ->
            val desc = ProfesorMillerExtendedCurriculum.getDescriptorForUnit(unit)
            val matchesLevel = selectedLevelFilter == null || unit.level == selectedLevelFilter
            val q = searchQuery.trim().lowercase()
            val matchesQuery = q.isEmpty() ||
                "modulo ${desc.globalModuleNumber}".contains(q) ||
                "módulo ${desc.globalModuleNumber}".contains(q) ||
                desc.globalModuleNumber.toString() == q ||
                unit.titleEs.lowercase().contains(q) ||
                unit.titleEn.lowercase().contains(q) ||
                unit.teacherBoardTitleEs.lowercase().contains(q) ||
                desc.gradeBandEs.lowercase().contains(q) ||
                desc.topicsCoveredEs.any { it.lowercase().contains(q) } ||
                desc.semioticExamTriggersEs.lowercase().contains(q)
            matchesLevel && matchesQuery
        }
    }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .testTag("profesor_miller_theory_index_list"),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        // 1. Banner Guía de Aula para Profesores y Alumnos con Audioclase
        Surface(
            shape = RoundedCornerShape(22.dp),
            color = ObsidianSurface,
            border = BorderStroke(1.5.dp, CyanProsody),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Surface(
                        shape = RoundedCornerShape(8.dp),
                        color = CyanProsody.copy(alpha = 0.16f)
                    ) {
                        Text(
                            text = "AUDIOCLASES + TEORÍA INTERACTIVA MCER • PROFESORES Y ALUMNOS",
                            fontSize = 10.sp,
                            fontWeight = FontWeight.ExtraBold,
                            color = CyanProsody,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                        )
                    }
                    Text(
                        text = "28 Módulos • 1° a 11°",
                        fontSize = 11.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = AmberDrift
                    )
                }

                Text(
                    text = "Lee o Escucha Cada Teoría • Ingeniería Inversa Educativa (A1 a C1)",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.ExtraBold,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Text(
                    text = "Cada módulo (MÓDULO 1 al MÓDULO 28) cuenta con Audioclase Narrada por el Profesor Miller para que el estudiante pueda leer o escuchar cada explicación, además de micro-retos interactivos que combinan aprendizaje pasivo y activo.",
                    style = MaterialTheme.typography.bodySmall,
                    color = TextSecondary
                )
            }
        }

        // 2. Buscador de Módulos, Grados o Temas Gramaticales + Filtro MCER
        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            OutlinedTextField(
                value = searchQuery,
                onValueChange = { searchQuery = it },
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("theory_index_search_input"),
                placeholder = {
                    Text(
                        "Buscar por N° («Módulo 14»), Grado («Grado 8°») o tema («Passive», «To Be», «Phrasal»)...",
                        fontSize = 12.sp
                    )
                },
                leadingIcon = {
                    Icon(Icons.Default.Search, contentDescription = "Buscar tema", tint = CyanProsody)
                },
                trailingIcon = {
                    if (searchQuery.isNotEmpty()) {
                        IconButton(onClick = { searchQuery = "" }) {
                            Icon(Icons.Default.Clear, contentDescription = "Limpiar búsqueda")
                        }
                    }
                },
                singleLine = true,
                shape = RoundedCornerShape(16.dp)
            )

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                FilterChip(
                    selected = selectedLevelFilter == null,
                    onClick = { selectedLevelFilter = null },
                    label = {
                        Text(
                            "Todos (Módulos 1–28)",
                            fontWeight = FontWeight.ExtraBold,
                            fontSize = 12.sp
                        )
                    }
                )
                CefrLevel.entries.forEach { stage ->
                    val gradeLabel = when (stage) {
                        CefrLevel.A1 -> "A1 (1°–3° • Mód 1–7)"
                        CefrLevel.A2 -> "A2 (4°–6° • Mód 8–13)"
                        CefrLevel.B1 -> "B1 (7°–9° • Mód 14–19)"
                        CefrLevel.B2 -> "B2 (9°–10° • Mód 20–24)"
                        CefrLevel.C1 -> "C1 (11° ICFES • Mód 25–28)"
                    }
                    FilterChip(
                        selected = selectedLevelFilter == stage,
                        onClick = {
                            selectedLevelFilter = if (selectedLevelFilter == stage) null else stage
                        },
                        label = {
                            Text(
                                gradeLabel,
                                fontWeight = FontWeight.Bold,
                                fontSize = 12.sp
                            )
                        }
                    )
                }
            }
        }

        // 3. Lista Completa de Módulos 1 al 28 con Audio-Teoría e Interacción
        filteredUnits.forEach { unit ->
            val desc = ProfesorMillerExtendedCurriculum.getDescriptorForUnit(unit)
            val crowns = unitCrowns[unit.id] ?: 0
            val isExpanded = expandedModuleId == unit.id
            val stageColor = unit.level.badgeColor

            Surface(
                shape = RoundedCornerShape(20.dp),
                color = ObsidianSurface,
                border = BorderStroke(
                    width = if (isExpanded) 2.dp else 1.dp,
                    color = if (isExpanded) stageColor else ObsidianBorder
                ),
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("theory_index_card_${desc.globalModuleNumber}")
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable {
                                expandedModuleId = if (isExpanded) null else unit.id
                            },
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.weight(1f)
                        ) {
                            Surface(
                                shape = RoundedCornerShape(10.dp),
                                color = stageColor
                            ) {
                                Text(
                                    text = "MÓDULO ${desc.globalModuleNumber}",
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.ExtraBold,
                                    color = Color.Black,
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
                                )
                            }
                            Surface(
                                shape = RoundedCornerShape(8.dp),
                                color = stageColor.copy(alpha = 0.16f)
                            ) {
                                Text(
                                    text = "${unit.level.code} • ${desc.gradeBandEs}",
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = stageColor,
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                                )
                            }
                            if (crowns > 0) {
                                Surface(
                                    shape = RoundedCornerShape(8.dp),
                                    color = EmeraldNative.copy(alpha = 0.2f)
                                ) {
                                    Text(
                                        text = "★ $crowns/3",
                                        fontSize = 10.sp,
                                        fontWeight = FontWeight.ExtraBold,
                                        color = EmeraldNative,
                                        modifier = Modifier.padding(horizontal = 6.dp, vertical = 3.dp)
                                    )
                                }
                            }
                        }

                        // Botón rápido para escuchar el resumen de la teoría del módulo sin abrir todo
                        Surface(
                            color = CyanProsody.copy(alpha = 0.18f),
                            shape = RoundedCornerShape(10.dp),
                            border = BorderStroke(1.dp, CyanProsody),
                            modifier = Modifier
                                .padding(end = 4.dp)
                                .clickable {
                                    speechEngine.speakBilingualTheorySegment(
                                        spanishExplanation = "Módulo ${desc.globalModuleNumber}. ${unit.titleEs}. ${desc.semanticCoreMeaningEs}. ${unit.teacherBoardExplanationEs}",
                                        englishExamples = unit.vocabulary.take(3).map { it.english },
                                        slow = false,
                                        sectionTag = "quick_audio_${unit.id}"
                                    )
                                }
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 5.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Icon(
                                    Icons.AutoMirrored.Filled.VolumeUp,
                                    contentDescription = "Escuchar teoría",
                                    tint = CyanProsody,
                                    modifier = Modifier.size(15.dp)
                                )
                                Spacer(modifier = Modifier.width(4.dp))
                                Text(
                                    text = "Oír Teoría",
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.ExtraBold,
                                    color = CyanProsody
                                )
                            }
                        }

                        IconButton(
                            onClick = { expandedModuleId = if (isExpanded) null else unit.id }
                        ) {
                            Icon(
                                imageVector = if (isExpanded) Icons.Default.ExpandLess else Icons.Default.ExpandMore,
                                contentDescription = "Expandir teoría del Módulo ${desc.globalModuleNumber}",
                                tint = TextSecondary
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(6.dp))

                    Text(
                        text = unit.titleEs,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.ExtraBold,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Text(
                        text = "Meta: ${unit.goalEs}",
                        style = MaterialTheme.typography.bodySmall,
                        fontWeight = FontWeight.SemiBold,
                        color = stageColor
                    )

                    Spacer(modifier = Modifier.height(10.dp))

                    // Lista explícita de Temas Cubiertos en este Módulo
                    Surface(
                        shape = RoundedCornerShape(14.dp),
                        color = ObsidianSurfaceElevated,
                        border = BorderStroke(1.dp, ObsidianBorder),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(
                            modifier = Modifier.padding(12.dp),
                            verticalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Text(
                                text = "TEMAS CUBIERTOS EN EL MÓDULO ${desc.globalModuleNumber}:",
                                fontSize = 11.sp,
                                fontWeight = FontWeight.ExtraBold,
                                color = CyanProsody
                            )
                            desc.topicsCoveredEs.forEach { topic ->
                                Row(
                                    verticalAlignment = Alignment.Top,
                                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                                ) {
                                    Text(
                                        text = "•",
                                        fontSize = 12.sp,
                                        fontWeight = FontWeight.ExtraBold,
                                        color = stageColor
                                    )
                                    Text(
                                        text = topic,
                                        fontSize = 12.sp,
                                        fontWeight = FontWeight.Medium,
                                        color = MaterialTheme.colorScheme.onSurface,
                                        lineHeight = 17.sp
                                    )
                                }
                            }
                        }
                    }

                    AnimatedVisibility(visible = isExpanded) {
                        Column(
                            modifier = Modifier.padding(top = 12.dp),
                            verticalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            ProfesorMillerZeroAmbiguityTheoryBody(
                                unit = unit,
                                descriptor = desc,
                                speechEngine = speechEngine
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        OutlinedButton(
                            onClick = { onOpenTheoryModal(unit) },
                            shape = RoundedCornerShape(12.dp),
                            border = BorderStroke(1.5.dp, stageColor),
                            modifier = Modifier
                                .weight(1f)
                                .testTag("open_full_theory_modal_${desc.globalModuleNumber}")
                        ) {
                            Icon(
                                Icons.Default.MenuBook,
                                contentDescription = null,
                                tint = stageColor,
                                modifier = Modifier.size(16.dp)
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = "Ficha + Audio",
                                fontSize = 12.sp,
                                fontWeight = FontWeight.ExtraBold,
                                color = stageColor
                            )
                        }

                        Button(
                            onClick = { onStartPracticeModule(unit) },
                            shape = RoundedCornerShape(12.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = stageColor,
                                contentColor = Color.Black
                            ),
                            modifier = Modifier
                                .weight(1.25f)
                                .testTag("launch_module_from_index_${desc.globalModuleNumber}")
                        ) {
                            Icon(
                                Icons.Default.PlayArrow,
                                contentDescription = null,
                                modifier = Modifier.size(17.dp)
                            )
                            Spacer(modifier = Modifier.width(4.dp))
                            Text(
                                text = "Ir al Módulo ${desc.globalModuleNumber}",
                                fontSize = 12.sp,
                                fontWeight = FontWeight.ExtraBold,
                                color = Color.Black
                            )
                        }
                    }
                }
            }
        }
    }
}

/**
 * Botón reutilizable para escuchar la explicación en audio de cualquier bloque de teoría.
 */
@Composable
private fun TheorySectionAudioButton(
    tag: String,
    activeTag: String?,
    isSpeaking: Boolean,
    labelIdle: String = "🔊 Escuchar explicación",
    accentColor: Color = CyanProsody,
    onClick: () -> Unit
) {
    val isThisPlaying = isSpeaking && activeTag == tag
    Surface(
        color = if (isThisPlaying) accentColor else accentColor.copy(alpha = 0.16f),
        shape = RoundedCornerShape(10.dp),
        border = BorderStroke(1.dp, accentColor),
        modifier = Modifier.clickable { onClick() }
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Icon(
                imageVector = if (isThisPlaying) Icons.Default.Stop else Icons.AutoMirrored.Filled.VolumeUp,
                contentDescription = labelIdle,
                tint = if (isThisPlaying) Color.Black else accentColor,
                modifier = Modifier.size(14.dp)
            )
            Text(
                text = if (isThisPlaying) "Detener audio" else labelIdle,
                fontSize = 11.sp,
                fontWeight = FontWeight.ExtraBold,
                color = if (isThisPlaying) Color.Black else accentColor
            )
        }
    }
}

/**
 * Cuerpo Completo de Teoría Sin Ambigüedad del Profesor Miller en 9 Capas (Con Audio en cada sección
 * + Laboratorio Socrático Interactivo de Ingeniería Inversa para garantizar aprendizaje Activo y Pasivo).
 */
@Composable
fun ProfesorMillerZeroAmbiguityTheoryBody(
    unit: CefrUnitLesson,
    descriptor: ModuleSyllabusDescriptor,
    speechEngine: ProsodyAndSpeechEngine,
    onInteractiveCheckpointsStateChanged: (completedCount: Int, totalRequired: Int) -> Unit = { _, _ -> },
    onActivePassiveInteractionLogged: (isPassive: Boolean, summaryEs: String) -> Unit = { _, _ -> }
) {
    val stageColor = unit.level.badgeColor
    val isSpeaking by speechEngine.isSpeaking.collectAsStateWithLifecycle()
    val currentNarratingTag by speechEngine.currentNarratingTag.collectAsStateWithLifecycle()

    val pedagogyProfile = remember(unit.level) {
        ProfesorMillerExtendedCurriculum.pedagogyProfiles[unit.level]
    }
    val deepExpansion = remember(unit.id) {
        ProfesorMillerNativePhrasalCorpus.getDeepTheoryForUnit(unit)
    }

    // Estado de los 3 Micro-Retos Interactivos de Ingeniería Inversa Socrática dentro de la Teoría
    var step1PassiveAudioDone by rememberSaveable(unit.id) { mutableStateOf(false) }
    var step2ErrorHunterDone by rememberSaveable(unit.id) { mutableStateOf(false) }
    var step3QuickRuleDone by rememberSaveable(unit.id) { mutableStateOf(false) }

    val completedStepsCount = (if (step1PassiveAudioDone) 1 else 0) +
        (if (step2ErrorHunterDone) 1 else 0) +
        (if (step3QuickRuleDone) 1 else 0)

    LaunchedEffect(completedStepsCount) {
        onInteractiveCheckpointsStateChanged(completedStepsCount, 3)
    }

    // 0. CONSOLA DE AUDIOCLASE BILINGÜE DEL PROFESOR MILLER (LEER O ESCUCHAR TODA LA EXPLICACIÓN)
    val fullLessonTag = "full_audioclass_${unit.id}"
    val slowLessonTag = "slow_audioclass_${unit.id}"
    val isFullPlaying = isSpeaking && (currentNarratingTag == fullLessonTag || currentNarratingTag == slowLessonTag)

    Surface(
        shape = RoundedCornerShape(16.dp),
        color = ObsidianSurfaceElevated,
        border = BorderStroke(1.5.dp, if (isFullPlaying) EmeraldNative else CyanProsody),
        modifier = Modifier
            .fillMaxWidth()
            .testTag("theory_audioclass_console_${descriptor.globalModuleNumber}")
    ) {
        Column(
            modifier = Modifier.padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    modifier = Modifier.weight(1f)
                ) {
                    Surface(
                        color = if (isFullPlaying) EmeraldNative else CyanProsody.copy(alpha = 0.2f),
                        shape = CircleShape,
                        modifier = Modifier.size(36.dp)
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(
                                imageVector = if (isFullPlaying) Icons.Default.GraphicEq else Icons.Default.Headphones,
                                contentDescription = "Audioclase",
                                tint = if (isFullPlaying) Color.Black else CyanProsody,
                                modifier = Modifier.size(20.dp)
                            )
                        }
                    }
                    Column {
                        Text(
                            text = "🎧 AUDIOCLASE DEL PROFESOR MILLER (LEE O ESCUCHA)",
                            fontSize = 11.sp,
                            fontWeight = FontWeight.ExtraBold,
                            color = if (isFullPlaying) EmeraldNative else CyanProsody
                        )
                        Text(
                            text = if (isFullPlaying) {
                                "Narrando la explicación en español y pronunciando ejemplos en inglés..."
                            } else {
                                "Pulsa para escuchar toda la explicación de la teoría o toca 🔊 en cualquier sección"
                            },
                            fontSize = 11.sp,
                            color = TextSecondary
                        )
                    }
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Button(
                    onClick = {
                        val fullNarrationEs = buildString {
                            append("Bienvenido al Módulo ${descriptor.globalModuleNumber}: ${unit.titleEs}. ")
                            append("Primero, qué significa y cuándo se usa: ${descriptor.semanticCoreMeaningEs}. ")
                            append("Segundo, explicación paso a paso del Profesor Miller: ${unit.teacherBoardExplanationEs}. ")
                            append("Tercero, diferencia clave entre español e inglés: ${descriptor.spanishVsEnglishContrastEs}. ")
                            append("Ahora escucha las frases modelo en inglés de fácil a complejo.")
                        }
                        val englishModels = deepExpansion.progressiveLadder.map { it.englishClean }
                        speechEngine.speakBilingualTheorySegment(
                            spanishExplanation = fullNarrationEs,
                            englishExamples = englishModels,
                            slow = false,
                            sectionTag = fullLessonTag
                        )
                        if (!step1PassiveAudioDone) {
                            step1PassiveAudioDone = true
                            onActivePassiveInteractionLogged(
                                true,
                                "Audioclase escuchada en Módulo ${descriptor.globalModuleNumber}"
                            )
                        }
                    },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = if (isSpeaking && currentNarratingTag == fullLessonTag) CrimsonTrap else EmeraldNative,
                        contentColor = if (isSpeaking && currentNarratingTag == fullLessonTag) Color.White else Color.Black
                    ),
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier
                        .weight(1.2f)
                        .testTag("play_full_theory_audioclass_button")
                ) {
                    Icon(
                        imageVector = if (isSpeaking && currentNarratingTag == fullLessonTag) Icons.Default.Stop else Icons.AutoMirrored.Filled.VolumeUp,
                        contentDescription = null,
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = if (isSpeaking && currentNarratingTag == fullLessonTag) "Detener Clase" else "🎧 Escuchar Teoría",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.ExtraBold
                    )
                }

                OutlinedButton(
                    onClick = {
                        val slowNarrationEs = buildString {
                            append("Explicación paso a paso del Módulo ${descriptor.globalModuleNumber}. ")
                            append("${descriptor.semanticCoreMeaningEs}. ")
                            append("${unit.teacherBoardExplanationEs}. ")
                            append("Escucha los ejemplos despacio.")
                        }
                        val englishModels = unit.vocabulary.take(3).map { it.english }
                        speechEngine.speakBilingualTheorySegment(
                            spanishExplanation = slowNarrationEs,
                            englishExamples = englishModels,
                            slow = true,
                            sectionTag = slowLessonTag
                        )
                        if (!step1PassiveAudioDone) {
                            step1PassiveAudioDone = true
                            onActivePassiveInteractionLogged(
                                true,
                                "Audioclase lenta escuchada en Módulo ${descriptor.globalModuleNumber}"
                            )
                        }
                    },
                    border = BorderStroke(1.5.dp, AmberDrift),
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier
                        .weight(1f)
                        .testTag("play_slow_theory_audioclass_button")
                ) {
                    Text(
                        text = if (isSpeaking && currentNarratingTag == slowLessonTag) "⏹ Detener" else "🐢 Audio Lento",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = AmberDrift
                    )
                }
            }
        }
    }

    // 1. Núcleo Semántico Exacto (Cero Ambigüedad) con Audio
    val tagLayer1 = "layer1_${unit.id}"
    Surface(
        shape = RoundedCornerShape(14.dp),
        color = CyanProsody.copy(alpha = 0.12f),
        border = BorderStroke(
            width = if (isSpeaking && currentNarratingTag == tagLayer1) 2.dp else 1.dp,
            color = if (isSpeaking && currentNarratingTag == tagLayer1) CyanProsody else CyanProsody.copy(alpha = 0.5f)
        ),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "1. NÚCLEO SEMÁNTICO (¿QUÉ SIGNIFICA?)",
                    fontSize = 11.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = CyanProsody,
                    modifier = Modifier.weight(1f)
                )
                TheorySectionAudioButton(
                    tag = tagLayer1,
                    activeTag = currentNarratingTag,
                    isSpeaking = isSpeaking,
                    labelIdle = "🔊 Escuchar",
                    accentColor = CyanProsody,
                    onClick = {
                        speechEngine.speakTheoryExplanationEs(
                            spanishText = "Núcleo semántico del Módulo ${descriptor.globalModuleNumber}. ${descriptor.semanticCoreMeaningEs}. Meta comunicativa: ${unit.goalEs}",
                            sectionTag = tagLayer1
                        )
                    }
                )
            }
            Text(
                text = descriptor.semanticCoreMeaningEs,
                fontSize = 13.sp,
                fontWeight = FontWeight.SemiBold,
                color = MaterialTheme.colorScheme.onSurface,
                lineHeight = 18.sp
            )
            Text(
                text = "Meta Comunicativa: ${unit.goalEs}",
                fontSize = 12.sp,
                fontWeight = FontWeight.Bold,
                color = CyanProsody,
                lineHeight = 17.sp
            )
        }
    }

    // 2. Señal Semiótica de Examen (Palabras Ancla) con Audio
    val tagLayer2 = "layer2_${unit.id}"
    Surface(
        shape = RoundedCornerShape(14.dp),
        color = AmberDrift.copy(alpha = 0.14f),
        border = BorderStroke(
            width = if (isSpeaking && currentNarratingTag == tagLayer2) 2.dp else 1.dp,
            color = if (isSpeaking && currentNarratingTag == tagLayer2) AmberDrift else AmberDrift.copy(alpha = 0.6f)
        ),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "2. PISTAS Y PALABRAS CLAVE EN EXÁMENES",
                    fontSize = 11.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = AmberDrift,
                    modifier = Modifier.weight(1f)
                )
                TheorySectionAudioButton(
                    tag = tagLayer2,
                    activeTag = currentNarratingTag,
                    isSpeaking = isSpeaking,
                    labelIdle = "🔊 Escuchar",
                    accentColor = AmberDrift,
                    onClick = {
                        speechEngine.speakTheoryExplanationEs(
                            spanishText = "Pistas y palabras clave en exámenes: ${descriptor.semioticExamTriggersEs}",
                            sectionTag = tagLayer2
                        )
                    }
                )
            }
            Text(
                text = descriptor.semioticExamTriggersEs.replace("|", " • "),
                fontSize = 13.sp,
                fontWeight = FontWeight.SemiBold,
                color = MaterialTheme.colorScheme.onSurface,
                lineHeight = 18.sp
            )
        }
    }

    // 3. Explicación Magistral Paso a Paso del Profesor Miller con Audio
    val tagLayer3 = "layer3_${unit.id}"
    Surface(
        shape = RoundedCornerShape(14.dp),
        color = ObsidianSurfaceElevated,
        border = BorderStroke(
            width = if (isSpeaking && currentNarratingTag == tagLayer3) 2.dp else 1.dp,
            color = if (isSpeaking && currentNarratingTag == tagLayer3) stageColor else ObsidianBorder
        ),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "3. EXPLICACIÓN PASO A PASO DEL PROFESOR MILLER",
                    fontSize = 11.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = stageColor,
                    modifier = Modifier.weight(1f)
                )
                TheorySectionAudioButton(
                    tag = tagLayer3,
                    activeTag = currentNarratingTag,
                    isSpeaking = isSpeaking,
                    labelIdle = "🔊 Escuchar",
                    accentColor = stageColor,
                    onClick = {
                        speechEngine.speakTheoryExplanationEs(
                            spanishText = "Explicación paso a paso del Profesor Miller: ${unit.teacherBoardExplanationEs}",
                            sectionTag = tagLayer3
                        )
                    }
                )
            }
            if (pedagogyProfile != null) {
                Text(
                    text = "Método para ${pedagogyProfile.gradesTitleEs}: ${pedagogyProfile.pedagogyNameEs}",
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold,
                    color = CyanProsody
                )
            }
            Text(
                text = unit.teacherBoardExplanationEs,
                fontSize = 13.sp,
                color = MaterialTheme.colorScheme.onSurface,
                lineHeight = 19.sp
            )
        }
    }

    // 4. Matriz de Fórmulas Limpias con Audio Bilingüe
    val tagLayer4 = "layer4_${unit.id}"
    Surface(
        shape = RoundedCornerShape(14.dp),
        color = EmeraldNative.copy(alpha = 0.10f),
        border = BorderStroke(
            width = if (isSpeaking && currentNarratingTag == tagLayer4) 2.dp else 1.5.dp,
            color = if (isSpeaking && currentNarratingTag == tagLayer4) EmeraldNative else EmeraldNative.copy(alpha = 0.5f)
        ),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "4. ESTRUCTURAS Y FÓRMULAS (TOCA PARA OÍR)",
                    fontSize = 11.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = EmeraldNative,
                    modifier = Modifier.weight(1f)
                )
                TheorySectionAudioButton(
                    tag = tagLayer4,
                    activeTag = currentNarratingTag,
                    isSpeaking = isSpeaking,
                    labelIdle = "🔊 Oír Fórmulas",
                    accentColor = EmeraldNative,
                    onClick = {
                        val notesEs = unit.formulaTable.joinToString(". ") { it.spanishNote }
                        val examplesEn = unit.formulaTable.flatMap { row ->
                            listOf(
                                ProfesorMillerNativePhrasalCorpus.cleanDisplaySentence(row.affirmative),
                                ProfesorMillerNativePhrasalCorpus.cleanDisplaySentence(row.negative),
                                ProfesorMillerNativePhrasalCorpus.cleanDisplaySentence(row.question)
                            )
                        }
                        speechEngine.speakBilingualTheorySegment(
                            spanishExplanation = "Fórmulas clave del módulo: $notesEs. Escucha su pronunciación en inglés:",
                            englishExamples = examplesEn,
                            sectionTag = tagLayer4
                        )
                    }
                )
            }
            unit.formulaTable.forEach { row ->
                val cleanAff = ProfesorMillerNativePhrasalCorpus.cleanDisplaySentence(row.affirmative)
                val cleanNeg = ProfesorMillerNativePhrasalCorpus.cleanDisplaySentence(row.negative)
                val cleanQ = ProfesorMillerNativePhrasalCorpus.cleanDisplaySentence(row.question)

                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = ObsidianSurface,
                    border = BorderStroke(1.dp, ObsidianBorder),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(10.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Surface(
                                color = EmeraldNative.copy(alpha = 0.16f),
                                shape = RoundedCornerShape(8.dp),
                                modifier = Modifier
                                    .weight(1f)
                                    .clickable { speechEngine.speak(cleanAff) }
                            ) {
                                Column(modifier = Modifier.padding(8.dp)) {
                                    Text(
                                        text = "Afirmativa (🔊)",
                                        fontSize = 10.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = EmeraldNative.copy(alpha = 0.85f)
                                    )
                                    Text(
                                        text = cleanAff,
                                        fontSize = 13.sp,
                                        fontWeight = FontWeight.ExtraBold,
                                        color = EmeraldNative
                                    )
                                }
                            }
                            Surface(
                                color = CrimsonTrap.copy(alpha = 0.16f),
                                shape = RoundedCornerShape(8.dp),
                                modifier = Modifier
                                    .weight(1f)
                                    .clickable { speechEngine.speak(cleanNeg) }
                            ) {
                                Column(modifier = Modifier.padding(8.dp)) {
                                    Text(
                                        text = "Contraste / Negativa (🔊)",
                                        fontSize = 10.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = CrimsonTrap.copy(alpha = 0.9f)
                                    )
                                    Text(
                                        text = cleanNeg,
                                        fontSize = 13.sp,
                                        fontWeight = FontWeight.ExtraBold,
                                        color = CrimsonTrap
                                    )
                                }
                            }
                        }
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column(
                                modifier = Modifier
                                    .weight(1f)
                                    .clickable { speechEngine.speak(cleanQ) }
                            ) {
                                Text(
                                    text = "Pregunta / Caso Clave (🔊):",
                                    fontSize = 10.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = CyanProsody
                                )
                                Text(
                                    text = cleanQ,
                                    fontSize = 13.sp,
                                    fontWeight = FontWeight.ExtraBold,
                                    color = CyanProsody
                                )
                            }
                            TextButton(
                                onClick = { speechEngine.speakWordSlowly(cleanAff) },
                                contentPadding = PaddingValues(horizontal = 8.dp, vertical = 2.dp),
                                modifier = Modifier.height(30.dp)
                            ) {
                                Text("🐢 Oír Lento", fontSize = 11.sp, fontWeight = FontWeight.ExtraBold, color = AmberDrift)
                            }
                        }
                        Text(
                            text = "Nota clara: ${row.spanishNote}",
                            fontSize = 12.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = AmberDrift
                        )
                    }
                }
            }
        }
    }

    // 5. Escalera Progresiva de Oraciones (De Fácil a Complejo) con Audio Bilingüe
    val tagLayer5 = "layer5_${unit.id}"
    Surface(
        shape = RoundedCornerShape(14.dp),
        color = ObsidianSurfaceElevated,
        border = BorderStroke(
            width = if (isSpeaking && currentNarratingTag == tagLayer5) 2.dp else 1.dp,
            color = if (isSpeaking && currentNarratingTag == tagLayer5) CyanProsody else CyanProsody.copy(alpha = 0.45f)
        ),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "5. PROGRESIÓN DE FÁCIL A COMPLEJO",
                    fontSize = 11.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = CyanProsody,
                    modifier = Modifier.weight(1f)
                )
                TheorySectionAudioButton(
                    tag = tagLayer5,
                    activeTag = currentNarratingTag,
                    isSpeaking = isSpeaking,
                    labelIdle = "🔊 Oír Escalera",
                    accentColor = CyanProsody,
                    onClick = {
                        val esIntro = deepExpansion.progressiveLadder.joinToString(". ") {
                            "${it.tierLabelEs}: significa ${it.spanishClean}"
                        }
                        speechEngine.speakBilingualTheorySegment(
                            spanishExplanation = "Escalera progresiva de fácil a complejo. $esIntro. Escucha las frases en inglés:",
                            englishExamples = deepExpansion.progressiveLadder.map { it.englishClean },
                            sectionTag = tagLayer5
                        )
                    }
                )
            }
            deepExpansion.progressiveLadder.forEach { step ->
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(10.dp))
                        .background(ObsidianSurface)
                        .border(1.dp, ObsidianBorder, RoundedCornerShape(10.dp))
                        .clickable { speechEngine.speak(step.englishClean) }
                        .padding(10.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(2.dp)) {
                        Text(
                            text = step.tierLabelEs,
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            color = AmberDrift
                        )
                        Text(
                            text = step.englishClean,
                            fontSize = 14.sp,
                            fontWeight = FontWeight.ExtraBold,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Text(
                            text = "Traducción: ${step.spanishClean} • Se pronuncia: \"${step.pronunciationCleanEs}\"",
                            fontSize = 12.sp,
                            color = EmeraldNative,
                            fontWeight = FontWeight.SemiBold
                        )
                    }
                    IconButton(
                        onClick = { speechEngine.speak(step.englishClean) },
                        modifier = Modifier.size(34.dp)
                    ) {
                        Icon(
                            Icons.AutoMirrored.Filled.VolumeUp,
                            contentDescription = "Escuchar oración",
                            tint = CyanProsody
                        )
                    }
                }
            }
        }
    }

    // 6. Contraste Español vs. Inglés y Errores Más Comunes con Audio
    val tagLayer6 = "layer6_${unit.id}"
    Surface(
        shape = RoundedCornerShape(14.dp),
        color = CrimsonTrap.copy(alpha = 0.12f),
        border = BorderStroke(
            width = if (isSpeaking && currentNarratingTag == tagLayer6) 2.dp else 1.dp,
            color = if (isSpeaking && currentNarratingTag == tagLayer6) CrimsonTrap else CrimsonTrap.copy(alpha = 0.5f)
        ),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "6. ERRORES MÁS COMUNES (ESPAÑOL VS. INGLÉS)",
                    fontSize = 11.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = CrimsonTrap,
                    modifier = Modifier.weight(1f)
                )
                TheorySectionAudioButton(
                    tag = tagLayer6,
                    activeTag = currentNarratingTag,
                    isSpeaking = isSpeaking,
                    labelIdle = "🔊 Escuchar",
                    accentColor = CrimsonTrap,
                    onClick = {
                        val mistakesEs = deepExpansion.commonMistakes.joinToString(". ") {
                            "No digas ${it.wrongSentenceEn}; lo correcto es ${it.correctSentenceEn}, porque ${it.whyExplanationEs}"
                        }
                        speechEngine.speakTheoryExplanationEs(
                            spanishText = "Contraste español versus inglés: ${descriptor.spanishVsEnglishContrastEs}. $mistakesEs",
                            sectionTag = tagLayer6
                        )
                    }
                )
            }
            Text(
                text = "Diferencia Español vs. Inglés: ${descriptor.spanishVsEnglishContrastEs}",
                fontSize = 13.sp,
                fontWeight = FontWeight.SemiBold,
                color = MaterialTheme.colorScheme.onSurface,
                lineHeight = 18.sp
            )
            deepExpansion.commonMistakes.forEach { mistake ->
                Surface(
                    shape = RoundedCornerShape(10.dp),
                    color = ObsidianSurface,
                    border = BorderStroke(1.dp, ObsidianBorder),
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { speechEngine.speak(mistake.correctSentenceEn) }
                ) {
                    Column(modifier = Modifier.padding(10.dp), verticalArrangement = Arrangement.spacedBy(3.dp)) {
                        Text(
                            text = "Incorrecto: ${mistake.wrongSentenceEn}",
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold,
                            color = CrimsonTrap
                        )
                        Text(
                            text = "Correcto (🔊): ${mistake.correctSentenceEn}",
                            fontSize = 13.sp,
                            fontWeight = FontWeight.ExtraBold,
                            color = EmeraldNative
                        )
                        Text(
                            text = "Por qué: ${mistake.whyExplanationEs}",
                            fontSize = 12.sp,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }
                }
            }
        }
    }

    // 7. Preguntas Frecuentes en Exámenes de Estado con Audio
    val tagLayer7 = "layer7_${unit.id}"
    Surface(
        shape = RoundedCornerShape(14.dp),
        color = AmberDrift.copy(alpha = 0.12f),
        border = BorderStroke(
            width = if (isSpeaking && currentNarratingTag == tagLayer7) 2.dp else 1.dp,
            color = if (isSpeaking && currentNarratingTag == tagLayer7) AmberDrift else AmberDrift.copy(alpha = 0.55f)
        ),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "7. PREGUNTAS DE EXAMEN (ESTRATEGIA EN 3 SEGUNDOS)",
                    fontSize = 11.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = AmberDrift,
                    modifier = Modifier.weight(1f)
                )
                TheorySectionAudioButton(
                    tag = tagLayer7,
                    activeTag = currentNarratingTag,
                    isSpeaking = isSpeaking,
                    labelIdle = "🔊 Escuchar",
                    accentColor = AmberDrift,
                    onClick = {
                        val examEs = deepExpansion.typicalExamQuestions.joinToString(". ") {
                            "En ${it.examSourceTagEs}: la respuesta correcta es ${it.correctOptionEn}. Estrategia del Profesor Miller: ${it.fastResolutionRuleEs}"
                        }
                        speechEngine.speakTheoryExplanationEs(
                            spanishText = examEs,
                            sectionTag = tagLayer7
                        )
                    }
                )
            }
            deepExpansion.typicalExamQuestions.forEach { eq ->
                Surface(
                    shape = RoundedCornerShape(10.dp),
                    color = ObsidianSurface,
                    border = BorderStroke(1.dp, ObsidianBorder),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(10.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        Text(
                            text = eq.examSourceTagEs,
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            color = CyanProsody
                        )
                        Text(
                            text = "Pregunta: \"${eq.questionPromptEn}\"",
                            fontSize = 13.sp,
                            fontWeight = FontWeight.ExtraBold,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                            if (eq.trapOptionEn.isNotBlank()) {
                                Text(
                                    text = "Trampa común: ${eq.trapOptionEn}",
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = CrimsonTrap
                                )
                            }
                            Text(
                                text = "Respuesta correcta: ${eq.correctOptionEn}",
                                fontSize = 12.sp,
                                fontWeight = FontWeight.ExtraBold,
                                color = EmeraldNative
                            )
                        }
                        Text(
                            text = "Estrategia del Profesor Miller: ${eq.fastResolutionRuleEs}",
                            fontSize = 12.sp,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }
                }
            }
        }
    }

    // 8. Vocabulario y Oraciones Modelo con Pronunciación Limpia
    Surface(
        shape = RoundedCornerShape(14.dp),
        color = ObsidianSurfaceElevated,
        border = BorderStroke(1.dp, ObsidianBorder),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
            Text(
                text = "8. FRASES CLAVE DEL MÓDULO CON PRONUNCIACIÓN LIMPIA (TOCA PARA OÍR)",
                fontSize = 11.sp,
                fontWeight = FontWeight.ExtraBold,
                color = EmeraldNative
            )
            unit.vocabulary.forEach { vocab ->
                val cleanPron = ProfesorMillerNativePhrasalCorpus.cleanPronunciationGuide(vocab.phoneticGuideEs)
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(10.dp))
                        .background(ObsidianSurface)
                        .border(1.dp, ObsidianBorder, RoundedCornerShape(10.dp))
                        .clickable { speechEngine.speak(vocab.english) }
                        .padding(10.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(2.dp)) {
                        Text(
                            text = vocab.english,
                            fontSize = 14.sp,
                            fontWeight = FontWeight.ExtraBold,
                            color = stageColor
                        )
                        Text(
                            text = "Significa: ${vocab.spanish}",
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold,
                            color = EmeraldNative
                        )
                        Text(
                            text = "Se pronuncia: \"$cleanPron\"",
                            fontSize = 12.sp,
                            color = CyanProsody,
                            fontWeight = FontWeight.Medium
                        )
                        Text(
                            text = "En contexto: \"${vocab.exampleEn}\" (${vocab.exampleEs})",
                            fontSize = 11.sp,
                            color = TextSecondary
                        )
                    }
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        IconButton(
                            onClick = { speechEngine.speak(vocab.english) },
                            modifier = Modifier.size(32.dp)
                        ) {
                            Icon(
                                Icons.AutoMirrored.Filled.VolumeUp,
                                contentDescription = "Escuchar frase corta",
                                tint = CyanProsody
                            )
                        }
                        TextButton(
                            onClick = { speechEngine.speakWordSlowly(vocab.english) },
                            contentPadding = PaddingValues(horizontal = 4.dp, vertical = 0.dp),
                            modifier = Modifier.height(24.dp)
                        ) {
                            Text("🐢 Lento", fontSize = 10.sp, color = AmberDrift, fontWeight = FontWeight.Bold)
                        }
                    }
                }
            }
        }
    }

    // 9. LABORATORIO SOCRÁTICO DE INGENIERÍA INVERSA EDUCATIVA (INTERACCIÓN ACTIVA Y PASIVA EN CADA TEORÍA)
    val primaryVocab = unit.vocabulary.firstOrNull()
    val primaryMistake = deepExpansion.commonMistakes.firstOrNull()
    val primaryExamQ = deepExpansion.typicalExamQuestions.firstOrNull()

    var mistakeFeedbackEs by rememberSaveable(unit.id) { mutableStateOf<String?>(null) }
    var examFeedbackEs by rememberSaveable(unit.id) { mutableStateOf<String?>(null) }

    Surface(
        shape = RoundedCornerShape(18.dp),
        color = ObsidianSurface,
        border = BorderStroke(
            width = 2.dp,
            color = if (completedStepsCount == 3) EmeraldNative else AmberDrift
        ),
        modifier = Modifier
            .fillMaxWidth()
            .testTag("socratic_interactive_theory_lab_${descriptor.globalModuleNumber}")
    ) {
        Column(
            modifier = Modifier.padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "9. INGENIERÍA INVERSA ACTIVA Y PASIVA (DEMUESTRA QUE LO DOMINASTE)",
                        fontSize = 11.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = if (completedStepsCount == 3) EmeraldNative else AmberDrift
                    )
                    Text(
                        text = "Completa estos 3 micro-pasos interactivos para activar tu memoria auditiva y gramatical:",
                        fontSize = 12.sp,
                        color = TextSecondary
                    )
                }
                Surface(
                    shape = RoundedCornerShape(10.dp),
                    color = if (completedStepsCount == 3) EmeraldNative else AmberDrift.copy(alpha = 0.2f)
                ) {
                    Text(
                        text = "$completedStepsCount / 3 Activos",
                        fontSize = 11.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = if (completedStepsCount == 3) Color.Black else AmberDrift,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
                    )
                }
            }

            // PASO 1: Recepción Pasiva Consciente (Escuchar la estructura nuclear y su pronunciación)
            if (primaryVocab != null) {
                val cleanPron = ProfesorMillerNativePhrasalCorpus.cleanPronunciationGuide(primaryVocab.phoneticGuideEs)
                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = if (step1PassiveAudioDone) EmeraldNative.copy(alpha = 0.14f) else ObsidianSurfaceElevated,
                    border = BorderStroke(1.dp, if (step1PassiveAudioDone) EmeraldNative else CyanProsody),
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable {
                            speechEngine.speak(primaryVocab.english)
                            if (!step1PassiveAudioDone) {
                                step1PassiveAudioDone = true
                                onActivePassiveInteractionLogged(
                                    true,
                                    "Recepción auditiva activada: ${primaryVocab.english}"
                                )
                            }
                        }
                        .testTag("socratic_step_1_passive_audio")
                ) {
                    Row(
                        modifier = Modifier.padding(12.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = if (step1PassiveAudioDone) "✅ PASO 1 COMPLETADO (RECEPCIÓN AUDITIVA PASIVA)" else "🎧 PASO 1: TOCA AQUÍ PARA ESCUCHAR LA FRASE NUCLEAR EN INGLÉS",
                                fontSize = 11.sp,
                                fontWeight = FontWeight.ExtraBold,
                                color = if (step1PassiveAudioDone) EmeraldNative else CyanProsody
                            )
                            Text(
                                text = "\"${primaryVocab.english}\"  →  ${primaryVocab.spanish}",
                                fontSize = 14.sp,
                                fontWeight = FontWeight.ExtraBold,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Text(
                                text = "Se pronuncia: \"$cleanPron\"",
                                fontSize = 11.sp,
                                color = CyanProsody,
                                fontWeight = FontWeight.SemiBold
                            )
                        }
                        Icon(
                            imageVector = if (step1PassiveAudioDone) Icons.Default.CheckCircle else Icons.AutoMirrored.Filled.VolumeUp,
                            contentDescription = "Escuchar paso 1",
                            tint = if (step1PassiveAudioDone) EmeraldNative else CyanProsody,
                            modifier = Modifier.size(26.dp)
                        )
                    }
                }
            }

            // PASO 2: Ingeniería Inversa Activa (Caza-Errores: Distinguir la estructura correcta de la trampa L1)
            if (primaryMistake != null) {
                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = if (step2ErrorHunterDone) EmeraldNative.copy(alpha = 0.14f) else ObsidianSurfaceElevated,
                    border = BorderStroke(1.dp, if (step2ErrorHunterDone) EmeraldNative else AmberDrift),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(12.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text(
                            text = if (step2ErrorHunterDone) "✅ PASO 2 COMPLETADO (CAZA-ERRORES POR INGENIERÍA INVERSA)" else "🧠 PASO 2: TOCA LA ORACIÓN QUE ESTÁ BIEN ESCRITA EN INGLÉS",
                            fontSize = 11.sp,
                            fontWeight = FontWeight.ExtraBold,
                            color = if (step2ErrorHunterDone) EmeraldNative else AmberDrift
                        )

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            OutlinedButton(
                                onClick = {
                                    speechEngine.speak(primaryMistake.correctSentenceEn)
                                    val wasNew = !step2ErrorHunterDone
                                    step2ErrorHunterDone = true
                                    mistakeFeedbackEs = "¡Exacto! \"${primaryMistake.correctSentenceEn}\" es la forma correcta. ${primaryMistake.whyExplanationEs}"
                                    if (wasNew) {
                                        onActivePassiveInteractionLogged(
                                            false,
                                            "Caza-Errores superado en Módulo ${descriptor.globalModuleNumber}: ${primaryMistake.correctSentenceEn}"
                                        )
                                    }
                                },
                                border = BorderStroke(1.5.dp, if (step2ErrorHunterDone) EmeraldNative else CyanProsody),
                                shape = RoundedCornerShape(10.dp),
                                modifier = Modifier
                                    .weight(1f)
                                    .testTag("socratic_step_2_correct_option")
                            ) {
                                Text(
                                    text = primaryMistake.correctSentenceEn,
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.ExtraBold,
                                    color = if (step2ErrorHunterDone) EmeraldNative else MaterialTheme.colorScheme.onSurface
                                )
                            }

                            OutlinedButton(
                                onClick = {
                                    mistakeFeedbackEs = "⚠️ Cuidado: \"${primaryMistake.wrongSentenceEn}\" es un error común al traducir literal del español. ${primaryMistake.whyExplanationEs} Toca la otra opción."
                                    speechEngine.speakTheoryExplanationEs(
                                        spanishText = mistakeFeedbackEs.orEmpty(),
                                        sectionTag = "mistake_hint_${unit.id}"
                                    )
                                },
                                border = BorderStroke(1.dp, CrimsonTrap.copy(alpha = 0.7f)),
                                shape = RoundedCornerShape(10.dp),
                                modifier = Modifier
                                    .weight(1f)
                                    .testTag("socratic_step_2_wrong_option")
                            ) {
                                Text(
                                    text = primaryMistake.wrongSentenceEn,
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                            }
                        }

                        if (mistakeFeedbackEs != null) {
                            Text(
                                text = mistakeFeedbackEs.orEmpty(),
                                fontSize = 12.sp,
                                fontWeight = FontWeight.SemiBold,
                                color = if (step2ErrorHunterDone) EmeraldNative else AmberDrift
                            )
                        }
                    }
                }
            }

            // PASO 3: Aplicación Activa de Regla de Examen en 3 Segundos
            if (primaryExamQ != null) {
                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = if (step3QuickRuleDone) EmeraldNative.copy(alpha = 0.14f) else ObsidianSurfaceElevated,
                    border = BorderStroke(1.dp, if (step3QuickRuleDone) EmeraldNative else CyanProsody),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(12.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text(
                            text = if (step3QuickRuleDone) "✅ PASO 3 COMPLETADO (PRODUCCIÓN ACTIVA DE EXAMEN)" else "⚡ PASO 3: COMPLETA LA PREGUNTA DE EXAMEN APLICANDO LA REGLA",
                            fontSize = 11.sp,
                            fontWeight = FontWeight.ExtraBold,
                            color = if (step3QuickRuleDone) EmeraldNative else CyanProsody
                        )
                        Text(
                            text = primaryExamQ.questionPromptEn,
                            fontSize = 13.sp,
                            fontWeight = FontWeight.ExtraBold,
                            color = MaterialTheme.colorScheme.onSurface
                        )

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            if (primaryExamQ.trapOptionEn.isNotBlank()) {
                                OutlinedButton(
                                    onClick = {
                                        examFeedbackEs = "⚠️ Trampa de examen detectada (\"${primaryExamQ.trapOptionEn}\"). Recuerda la estrategia en 3 segundos: ${primaryExamQ.fastResolutionRuleEs}"
                                        speechEngine.speakTheoryExplanationEs(
                                            spanishText = examFeedbackEs.orEmpty(),
                                            sectionTag = "exam_hint_${unit.id}"
                                        )
                                    },
                                    border = BorderStroke(1.dp, CrimsonTrap.copy(alpha = 0.7f)),
                                    shape = RoundedCornerShape(10.dp),
                                    modifier = Modifier
                                        .weight(1f)
                                        .testTag("socratic_step_3_trap_option")
                                ) {
                                    Text(
                                        text = primaryExamQ.trapOptionEn,
                                        fontSize = 12.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = MaterialTheme.colorScheme.onSurface
                                    )
                                }
                            }

                            Button(
                                onClick = {
                                    speechEngine.speak(primaryExamQ.correctOptionEn)
                                    val wasNew = !step3QuickRuleDone
                                    step3QuickRuleDone = true
                                    examFeedbackEs = "✅ ¡Dominado en 3 segundos! Respuesta correcta: \"${primaryExamQ.correctOptionEn}\". ${primaryExamQ.fastResolutionRuleEs}"
                                    if (wasNew) {
                                        onActivePassiveInteractionLogged(
                                            false,
                                            "Reto Socrático de Examen superado en Módulo ${descriptor.globalModuleNumber}: ${primaryExamQ.correctOptionEn}"
                                        )
                                    }
                                },
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = if (step3QuickRuleDone) EmeraldNative else CyanProsody,
                                    contentColor = Color.Black
                                ),
                                shape = RoundedCornerShape(10.dp),
                                modifier = Modifier
                                    .weight(1f)
                                    .testTag("socratic_step_3_correct_option")
                            ) {
                                Text(
                                    text = primaryExamQ.correctOptionEn,
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.ExtraBold
                                )
                            }
                        }

                        if (examFeedbackEs != null) {
                            Text(
                                text = examFeedbackEs.orEmpty(),
                                fontSize = 12.sp,
                                fontWeight = FontWeight.SemiBold,
                                color = if (step3QuickRuleDone) EmeraldNative else AmberDrift
                            )
                        }
                    }
                }
            }
        }
    }
}

/**
 * Modal de Ficha Teórica Completa para un Módulo específico (MÓDULO 1 al 28),
 * accesible desde cualquier nodo del Camino o desde el Índice de Temas MCER.
 */
@Composable
fun ModuleTheoryDetailDialog(
    unit: CefrUnitLesson,
    speechEngine: ProsodyAndSpeechEngine,
    onDismiss: () -> Unit,
    onStartPracticeModule: (CefrUnitLesson) -> Unit
) {
    val desc = remember(unit.id) { ProfesorMillerExtendedCurriculum.getDescriptorForUnit(unit) }
    val stageColor = unit.level.badgeColor

    Dialog(
        onDismissRequest = {
            speechEngine.stopSpeaking()
            onDismiss()
        },
        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
        Surface(
            modifier = Modifier
                .fillMaxSize()
                .padding(12.dp),
            shape = RoundedCornerShape(24.dp),
            color = ObsidianBackground,
            border = BorderStroke(1.5.dp, stageColor)
        ) {
            Column(modifier = Modifier.fillMaxSize()) {
                Surface(
                    color = ObsidianSurface,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp, vertical = 14.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Row(
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Surface(
                                    shape = RoundedCornerShape(8.dp),
                                    color = stageColor
                                ) {
                                    Text(
                                        text = "MÓDULO ${desc.globalModuleNumber}",
                                        fontSize = 11.sp,
                                        fontWeight = FontWeight.ExtraBold,
                                        color = Color.Black,
                                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                                    )
                                }
                                Text(
                                    text = "${unit.level.code} • ${desc.gradeBandEs}",
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.ExtraBold,
                                    color = CyanProsody
                                )
                            }
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = unit.titleEs,
                                fontSize = 16.sp,
                                fontWeight = FontWeight.ExtraBold,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        }
                        IconButton(
                            onClick = {
                                speechEngine.stopSpeaking()
                                onDismiss()
                            }
                        ) {
                            Icon(
                                Icons.Default.Close,
                                contentDescription = "Cerrar Ficha Teórica",
                                tint = MaterialTheme.colorScheme.onSurface
                            )
                        }
                    }
                }

                Column(
                    modifier = Modifier
                        .weight(1f)
                        .verticalScroll(rememberScrollState())
                        .padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Surface(
                        shape = RoundedCornerShape(14.dp),
                        color = ObsidianSurfaceElevated,
                        border = BorderStroke(1.dp, ObsidianBorder),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(
                            modifier = Modifier.padding(12.dp),
                            verticalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Text(
                                text = "TEMAS CUBIERTOS EN EL MÓDULO ${desc.globalModuleNumber}:",
                                fontSize = 11.sp,
                                fontWeight = FontWeight.ExtraBold,
                                color = CyanProsody
                            )
                            desc.topicsCoveredEs.forEach { topic ->
                                Text(
                                    text = "• $topic",
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.SemiBold,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                            }
                        }
                    }

                    ProfesorMillerZeroAmbiguityTheoryBody(
                        unit = unit,
                        descriptor = desc,
                        speechEngine = speechEngine
                    )
                }

                Surface(
                    color = ObsidianSurface,
                    border = BorderStroke(1.dp, ObsidianBorder),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(12.dp),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        OutlinedButton(
                            onClick = {
                                speechEngine.stopSpeaking()
                                onDismiss()
                            },
                            shape = RoundedCornerShape(14.dp),
                            modifier = Modifier.weight(1f)
                        ) {
                            Text("Cerrar", fontWeight = FontWeight.Bold)
                        }
                        Button(
                            onClick = {
                                speechEngine.stopSpeaking()
                                onDismiss()
                                onStartPracticeModule(unit)
                            },
                            shape = RoundedCornerShape(14.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = stageColor,
                                contentColor = Color.Black
                            ),
                            modifier = Modifier.weight(1.6f)
                        ) {
                            Icon(Icons.Default.PlayArrow, contentDescription = null)
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = "Practicar Módulo ${desc.globalModuleNumber}",
                                fontWeight = FontWeight.ExtraBold,
                                color = Color.Black
                            )
                        }
                    }
                }
            }
        }
    }
}
