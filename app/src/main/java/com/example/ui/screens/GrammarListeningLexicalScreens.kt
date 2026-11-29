package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.VolumeUp
import androidx.compose.material.icons.filled.AutoFixHigh
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Headphones
import androidx.compose.material.icons.filled.Lightbulb
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.RestartAlt
import androidx.compose.material.icons.filled.Stop
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.audio.ProsodyAndSpeechEngine
import com.example.audio.TtsAccent
import com.example.audio.TtsSpeed
import com.example.data.CuratedCorpus
import com.example.data.GrammarCategory
import com.example.data.GrammarDrill
import com.example.ui.theme.AmberDrift
import com.example.ui.theme.CrimsonTrap
import com.example.ui.theme.CyanProsody
import com.example.ui.theme.EmeraldNative
import com.example.ui.theme.IndigoAcademic
import com.example.ui.theme.JetBrainsMonoFamily
import com.example.ui.theme.ObsidianBorder
import com.example.ui.theme.ObsidianSurface
import com.example.ui.theme.ObsidianSurfaceElevated
import com.example.ui.theme.TextSecondary
import com.example.viewmodel.LexisStudioViewModel

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun GrammarForgeScreen(
    viewModel: LexisStudioViewModel,
    speechEngine: ProsodyAndSpeechEngine,
    modifier: Modifier = Modifier
) {
    val allDrills by viewModel.grammarDrills.collectAsStateWithLifecycle()
    val isSpeaking by speechEngine.isSpeaking.collectAsStateWithLifecycle()

    var selectedCategory by remember { mutableStateOf<GrammarCategory?>(null) }
    var currentIndex by rememberSaveable { mutableIntStateOf(0) }
    var userRewrite by rememberSaveable { mutableStateOf("") }
    var verificationResult by remember { mutableStateOf<Boolean?>(null) }
    var showHint by remember { mutableStateOf(false) }

    val filteredDrills: List<GrammarDrill> = remember(selectedCategory, allDrills) {
        if (selectedCategory == null) allDrills
        else allDrills.filter { it.category == selectedCategory }
    }

    val currentDrill: GrammarDrill = remember(currentIndex, filteredDrills) {
        filteredDrills[currentIndex % filteredDrills.size]
    }

    // Build interactive shuffled phrase blocks from the target C2 sentence
    val phraseBlocks: List<String> = remember(currentDrill.id) {
        val words = currentDrill.targetC2Sentence.split(" ").filter { it.isNotBlank() }
        val chunks = mutableListOf<String>()
        var i = 0
        while (i < words.size) {
            val step = if (i + 3 <= words.size) 2 else words.size - i
            chunks.add(words.subList(i, i + step).joinToString(" "))
            i += step
        }
        chunks.shuffled()
    }
    val selectedBlocks = remember(currentDrill.id) { mutableStateListOf<String>() }

    LaunchedEffect(currentDrill.id) {
        userRewrite = ""
        verificationResult = null
        showHint = false
        selectedBlocks.clear()
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 16.dp, vertical = 12.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        // Header + Procedural Switch
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = "3. Constructor de Gramática C2",
                    style = MaterialTheme.typography.headlineMedium,
                    color = MaterialTheme.colorScheme.onBackground
                )
                Text(
                    text = "Transforma frases básicas B2 en estructuras avanzadas C2 tocando bloques o escribiendo.",
                    style = MaterialTheme.typography.bodySmall,
                    color = TextSecondary
                )
            }
            OutlinedButton(
                onClick = {
                    viewModel.generateTenNewProceduralDrills()
                    currentIndex = 0
                },
                modifier = Modifier.testTag("generate_procedural_drill_button")
            ) {
                Icon(Icons.Default.Refresh, contentDescription = null, modifier = Modifier.size(16.dp))
                Spacer(modifier = Modifier.width(6.dp))
                Text("+10 Retos (${filteredDrills.size})")
            }
        }

        // Category Filter Chips
        FlowRow(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            FilterChip(
                selected = selectedCategory == null,
                onClick = {
                    selectedCategory = null
                    currentIndex = 0
                },
                label = { Text("Todas las Estructuras") }
            )
            GrammarCategory.entries.forEach { category ->
                FilterChip(
                    selected = selectedCategory == category,
                    onClick = {
                        selectedCategory = category
                        currentIndex = 0
                    },
                    label = { Text(category.label) },
                    colors = FilterChipDefaults.filterChipColors(
                        selectedContainerColor = IndigoAcademic.copy(alpha = 0.25f),
                        selectedLabelColor = IndigoAcademic
                    )
                )
            }
        }

        // PASO 1: Frase Base B2 + Regla Explicada
        Card(
            colors = CardDefaults.cardColors(containerColor = ObsidianSurface),
            shape = RoundedCornerShape(16.dp),
            modifier = Modifier
                .fillMaxWidth()
                .border(1.dp, ObsidianBorder, RoundedCornerShape(16.dp))
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                StepBadgeHeader(
                    stepNumber = "1",
                    title = "PASO 1: Lee la frase B2 y la fórmula C2",
                    subtitle = "Observa cómo debemos iniciar la oración para sonar nivel Band 9.0",
                    accentColor = IndigoAcademic
                )

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = currentDrill.category.label,
                        style = MaterialTheme.typography.labelMedium,
                        color = CyanProsody,
                        fontFamily = JetBrainsMonoFamily
                    )
                    Text(
                        text = if (currentDrill.isProcedural) "Generado Procedural #${currentIndex + 1}"
                        else "Banco Oficial #${currentIndex + 1}/${filteredDrills.size}",
                        style = MaterialTheme.typography.labelSmall,
                        color = AmberDrift
                    )
                }

                Surface(
                    color = ObsidianSurfaceElevated,
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(12.dp)) {
                        Text(
                            text = "ORACIÓN ORIGINAL (NIVEL B2):",
                            style = MaterialTheme.typography.labelSmall,
                            color = TextSecondary
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = currentDrill.b2BaseSentence,
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }
                }

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(10.dp))
                        .background(AmberDrift.copy(alpha = 0.12f))
                        .border(1.dp, AmberDrift.copy(alpha = 0.4f), RoundedCornerShape(10.dp))
                        .padding(12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(Icons.Default.Lightbulb, contentDescription = null, tint = AmberDrift)
                    Spacer(modifier = Modifier.width(8.dp))
                    Column {
                        Text(
                            text = "PISTA DE CONSTRUCCIÓN C2 (Inicia con '${currentDrill.requiredTrigger}'):",
                            style = MaterialTheme.typography.labelSmall,
                            color = AmberDrift,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = currentDrill.instruction,
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurface,
                            fontFamily = JetBrainsMonoFamily
                        )
                    }
                }
            }
        }

        // PASO 2: Constructor Interactivo por Bloques
        Card(
            colors = CardDefaults.cardColors(containerColor = ObsidianSurface),
            shape = RoundedCornerShape(16.dp),
            modifier = Modifier
                .fillMaxWidth()
                .border(1.dp, ObsidianBorder, RoundedCornerShape(16.dp))
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                StepBadgeHeader(
                    stepNumber = "2",
                    title = "PASO 2: Arma la oración C2 tocando los bloques",
                    subtitle = "Toca cada bloque en orden (escucharás su pronunciación) o edita el texto directamente.",
                    accentColor = CyanProsody
                )

                Text(
                    text = "BLOQUES DISPONIBLES (Tócalos en orden):",
                    style = MaterialTheme.typography.labelSmall,
                    color = CyanProsody,
                    fontFamily = JetBrainsMonoFamily
                )

                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    phraseBlocks.forEachIndexed { idx, block ->
                        val isUsed = selectedBlocks.contains(block)
                        Surface(
                            color = if (isUsed) ObsidianSurfaceElevated.copy(alpha = 0.4f) else CyanProsody.copy(alpha = 0.15f),
                            shape = RoundedCornerShape(10.dp),
                            modifier = Modifier
                                .border(
                                    1.dp,
                                    if (isUsed) ObsidianBorder else CyanProsody,
                                    RoundedCornerShape(10.dp)
                                )
                                .clickable {
                                    speechEngine.speakWordSlowly(block)
                                    if (!isUsed) {
                                        selectedBlocks.add(block)
                                        userRewrite = selectedBlocks.joinToString(" ")
                                    } else {
                                        selectedBlocks.remove(block)
                                        userRewrite = selectedBlocks.joinToString(" ")
                                    }
                                }
                                .testTag("grammar_block_$idx")
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = block,
                                    style = MaterialTheme.typography.bodyMedium,
                                    fontWeight = FontWeight.SemiBold,
                                    color = if (isUsed) TextSecondary else MaterialTheme.colorScheme.onSurface
                                )
                            }
                        }
                    }
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    OutlinedButton(
                        onClick = {
                            selectedBlocks.clear()
                            userRewrite = ""
                            verificationResult = null
                        },
                        modifier = Modifier.testTag("reset_grammar_blocks_button")
                    ) {
                        Icon(Icons.Default.RestartAlt, contentDescription = null, modifier = Modifier.size(16.dp))
                        Spacer(modifier = Modifier.width(4.dp))
                        Text("Reiniciar Bloques")
                    }

                    OutlinedButton(
                        onClick = {
                            showHint = true
                            userRewrite = currentDrill.targetC2Sentence
                            speechEngine.speak(currentDrill.targetC2Sentence)
                        },
                        modifier = Modifier.testTag("reveal_grammar_solution_button")
                    ) {
                        Icon(Icons.Default.AutoFixHigh, contentDescription = null, modifier = Modifier.size(16.dp))
                        Spacer(modifier = Modifier.width(4.dp))
                        Text("Completar y Escuchar")
                    }
                }

                OutlinedTextField(
                    value = userRewrite,
                    onValueChange = { userRewrite = it },
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("grammar_rewrite_input"),
                    label = { Text("Tu Oración C1/C2 Construida") },
                    placeholder = { Text("Toca los bloques de arriba o escribe aquí...") }
                )

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Button(
                        onClick = {
                            val normalizedUser = userRewrite.trim().lowercase().replace(Regex("[^a-z0-9\\s]"), "")
                            val normalizedTarget = currentDrill.targetC2Sentence.trim().lowercase().replace(Regex("[^a-z0-9\\s]"), "")
                            val triggerPresent = normalizedUser.contains(currentDrill.requiredTrigger.lowercase())
                            val matchesVariant = currentDrill.acceptableVariants.any {
                                it.trim().lowercase().replace(Regex("[^a-z0-9\\s]"), "") == normalizedUser
                            }
                            val isCorrect = normalizedUser == normalizedTarget || matchesVariant ||
                                (triggerPresent && normalizedUser.split(" ").size >= 6)

                            verificationResult = isCorrect
                            speechEngine.speak(currentDrill.targetC2Sentence)
                            if (isCorrect) {
                                viewModel.logMasteryTelemetry(
                                    module = "GRAMMAR",
                                    bandScoreTenths = 90,
                                    summary = "Dominado: ${currentDrill.category.label}"
                                )
                            } else {
                                viewModel.enqueueSm2Weakness(
                                    module = "GRAMMAR",
                                    targetPhrase = currentDrill.targetC2Sentence,
                                    diagnosticNote = currentDrill.socraticDiagnostic,
                                    ipa = currentDrill.ipaChunk
                                )
                            }
                        },
                        enabled = userRewrite.isNotBlank(),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = EmeraldNative,
                            contentColor = Color.Black
                        ),
                        modifier = Modifier
                            .weight(1f)
                            .testTag("verify_grammar_button")
                    ) {
                        Icon(Icons.Default.CheckCircle, contentDescription = null)
                        Spacer(modifier = Modifier.width(6.dp))
                        Text("PASO 3: Verificar y Escuchar", fontWeight = FontWeight.Bold)
                    }

                    OutlinedButton(
                        onClick = {
                            currentIndex = (currentIndex + 1) % filteredDrills.size
                        },
                        modifier = Modifier.testTag("next_grammar_drill_button")
                    ) {
                        Text("Siguiente →")
                    }
                }
            }
        }

        // PASO 3: Resultado y Explicación Socrática con Audio
        if (verificationResult != null || showHint) {
            val passed = verificationResult == true
            val accentColor = if (passed) EmeraldNative else AmberDrift
            Card(
                colors = CardDefaults.cardColors(
                    containerColor = accentColor.copy(alpha = 0.12f)
                ),
                shape = RoundedCornerShape(16.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .border(1.dp, accentColor, RoundedCornerShape(16.dp))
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
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.weight(1f)
                        ) {
                            Icon(
                                imageVector = if (passed) Icons.Default.CheckCircle else Icons.Default.Warning,
                                contentDescription = null,
                                tint = accentColor
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = if (passed) "¡Estructura C2 Exacta! (Band 9.0)"
                                else "Solución C2 Modelo (Guardada en Repaso SM-2)",
                                style = MaterialTheme.typography.titleMedium,
                                color = accentColor
                            )
                        }

                        Button(
                            onClick = {
                                if (isSpeaking) speechEngine.stopSpeaking()
                                else speechEngine.speak(currentDrill.targetC2Sentence)
                            },
                            colors = ButtonDefaults.buttonColors(
                                containerColor = CyanProsody,
                                contentColor = Color.Black
                            )
                        ) {
                            Icon(
                                if (isSpeaking) Icons.Default.Stop else Icons.AutoMirrored.Filled.VolumeUp,
                                contentDescription = "Escuchar C2"
                            )
                            Spacer(modifier = Modifier.width(4.dp))
                            Text(if (isSpeaking) "Detener" else "Escuchar")
                        }
                    }

                    Text(
                        text = currentDrill.targetC2Sentence,
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onSurface,
                        fontWeight = FontWeight.Bold
                    )

                    Text(
                        text = "IPA Prosódico: ${currentDrill.ipaChunk}",
                        style = MaterialTheme.typography.bodySmall,
                        color = CyanProsody,
                        fontFamily = JetBrainsMonoFamily
                    )

                    Text(
                        text = "POR QUÉ FUNCIONA ESTA REGLA: ${currentDrill.socraticDiagnostic}",
                        style = MaterialTheme.typography.bodySmall,
                        color = TextSecondary
                    )
                }
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun ListeningDecoderScreen(
    viewModel: LexisStudioViewModel,
    speechEngine: ProsodyAndSpeechEngine,
    modifier: Modifier = Modifier
) {
    var currentIndex by rememberSaveable { mutableIntStateOf(0) }
    val item = CuratedCorpus.listeningItems[currentIndex % CuratedCorpus.listeningItems.size]

    val selectedAccent by speechEngine.selectedAccent.collectAsStateWithLifecycle()
    val selectedSpeed by speechEngine.selectedSpeed.collectAsStateWithLifecycle()
    val isSpeaking by speechEngine.isSpeaking.collectAsStateWithLifecycle()

    var userDecodedInput by rememberSaveable(item.id) { mutableStateOf("") }
    var checkState by remember(item.id) { mutableStateOf<Boolean?>(null) }

    // Realistic multiple-choice options so the user never has to guess blindly
    val multipleChoiceOptions: List<String> = remember(item.id) {
        val target = item.missingPhrase
        val distractors = listOf(
            target.replace("have", "of"),
            "would of ${target.split(" ").lastOrNull() ?: "been"}",
            "could of ${target.split(" ").firstOrNull() ?: "had"}"
        ).filter { it.lowercase() != target.lowercase() }.distinct().take(3)
        (distractors + target).shuffled()
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 16.dp, vertical = 12.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        // Header
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = "4. Decodificador de Listening Nativo",
                    style = MaterialTheme.typography.headlineMedium,
                    color = MaterialTheme.colorScheme.onBackground
                )
                Text(
                    text = "Entrena tu oído para detectar palabras que los nativos unen al hablar rápido.",
                    style = MaterialTheme.typography.bodySmall,
                    color = TextSecondary
                )
            }
            OutlinedButton(
                onClick = {
                    currentIndex = (currentIndex + 1) % CuratedCorpus.listeningItems.size
                },
                modifier = Modifier.testTag("next_listening_item_button")
            ) {
                Text("Audio ${currentIndex + 1}/${CuratedCorpus.listeningItems.size} →")
            }
        }

        // PASO 1: Escuchar Audio con Acento y Velocidad
        Card(
            colors = CardDefaults.cardColors(containerColor = ObsidianSurface),
            shape = RoundedCornerShape(16.dp),
            modifier = Modifier
                .fillMaxWidth()
                .border(1.dp, ObsidianBorder, RoundedCornerShape(16.dp))
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                StepBadgeHeader(
                    stepNumber = "1",
                    title = "PASO 1: Escucha la grabación académica",
                    subtitle = "Prueba en velocidad Natural y luego en Lento para notar cómo se unen los sonidos.",
                    accentColor = CyanProsody
                )

                FlowRow(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    TtsAccent.entries.forEach { accent ->
                        FilterChip(
                            selected = selectedAccent == accent,
                            onClick = { speechEngine.setAccent(accent) },
                            label = { Text(accent.shortLabel) }
                        )
                    }
                    TtsSpeed.entries.forEach { speed ->
                        FilterChip(
                            selected = selectedSpeed == speed,
                            onClick = { speechEngine.setSpeed(speed) },
                            label = { Text(speed.label) }
                        )
                    }
                }

                Button(
                    onClick = {
                        if (isSpeaking) speechEngine.stopSpeaking()
                        else speechEngine.speak(item.fullSentence)
                    },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = CyanProsody,
                        contentColor = Color.Black
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(52.dp)
                        .testTag("play_listening_stream_button")
                ) {
                    Icon(
                        if (isSpeaking) Icons.Default.Stop else Icons.Default.Headphones,
                        contentDescription = null
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = if (isSpeaking) "Detener Audio" else "Reproducir Oración (${selectedAccent.shortLabel} • ${selectedSpeed.label})",
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }

        // PASO 2: Seleccionar el fragmento oculto
        Card(
            colors = CardDefaults.cardColors(containerColor = ObsidianSurface),
            shape = RoundedCornerShape(16.dp),
            modifier = Modifier
                .fillMaxWidth()
                .border(1.dp, ObsidianBorder, RoundedCornerShape(16.dp))
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                StepBadgeHeader(
                    stepNumber = "2",
                    title = "PASO 2: ¿Qué palabras reales dijo el hablante en el espacio (___)?",
                    subtitle = "Toca una de las opciones de abajo. ¡Cuidado con cómo suena vs. cómo se escribe!",
                    accentColor = IndigoAcademic
                )

                Surface(
                    color = ObsidianSurfaceElevated,
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(14.dp)) {
                        Text(
                            text = item.domain,
                            style = MaterialTheme.typography.labelSmall,
                            color = IndigoAcademic,
                            fontFamily = JetBrainsMonoFamily
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = item.clozeTemplate,
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }
                }

                Text(
                    text = "TOCA LA OPCIÓN GRAMATICALMENTE CORRECTA:",
                    style = MaterialTheme.typography.labelSmall,
                    color = CyanProsody,
                    fontFamily = JetBrainsMonoFamily
                )

                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    multipleChoiceOptions.forEachIndexed { idx, option ->
                        val isSelected = userDecodedInput.equals(option, ignoreCase = true)
                        Surface(
                            color = if (isSelected) CyanProsody.copy(alpha = 0.2f) else ObsidianSurfaceElevated,
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .border(
                                    1.dp,
                                    if (isSelected) CyanProsody else ObsidianBorder,
                                    RoundedCornerShape(12.dp)
                                )
                                .clickable {
                                    userDecodedInput = option
                                    val matched = option.trim().equals(item.missingPhrase, ignoreCase = true)
                                    checkState = matched
                                    speechEngine.speak(item.fullSentence)
                                    if (matched) {
                                        viewModel.logMasteryTelemetry(
                                            module = "LISTENING",
                                            bandScoreTenths = 90,
                                            summary = "Decodificado: ${item.missingPhrase}"
                                        )
                                    } else {
                                        viewModel.enqueueSm2Weakness(
                                            module = "LISTENING",
                                            targetPhrase = item.fullSentence,
                                            diagnosticNote = item.blendingExplanation,
                                            ipa = item.connectedSpeechIpa
                                        )
                                    }
                                }
                                .testTag("listening_option_$idx")
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 14.dp, vertical = 12.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Text(
                                    text = option,
                                    style = MaterialTheme.typography.bodyLarge,
                                    fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                                Icon(
                                    imageVector = Icons.AutoMirrored.Filled.VolumeUp,
                                    contentDescription = "Escuchar opción",
                                    tint = CyanProsody,
                                    modifier = Modifier
                                        .size(20.dp)
                                        .clickable { speechEngine.speakWordSlowly(option) }
                                )
                            }
                        }
                    }
                }
            }
        }

        // PASO 3: Explicación Fonética
        if (checkState != null) {
            val isCorrect = checkState == true
            val accentColor = if (isCorrect) EmeraldNative else CrimsonTrap
            Card(
                colors = CardDefaults.cardColors(
                    containerColor = accentColor.copy(alpha = 0.12f)
                ),
                shape = RoundedCornerShape(16.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .border(1.dp, accentColor, RoundedCornerShape(16.dp))
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        text = if (isCorrect) "¡Oído C2 Perfecto! Identificaste la forma real."
                        else "Cuidado con la trampa auditiva • Forma real: \"${item.missingPhrase}\"",
                        style = MaterialTheme.typography.titleMedium,
                        color = accentColor
                    )
                    Text(
                        text = "Cómo suena cuando hablan rápido (IPA): ${item.connectedSpeechIpa}",
                        style = MaterialTheme.typography.bodyMedium,
                        fontFamily = JetBrainsMonoFamily,
                        color = CyanProsody
                    )
                    Text(
                        text = "ORACIÓN COMPLETA: ${item.fullSentence}",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurface,
                        fontWeight = FontWeight.SemiBold
                    )
                    Text(
                        text = "POR QUÉ SUENA ASÍ: ${item.blendingExplanation}",
                        style = MaterialTheme.typography.bodySmall,
                        color = TextSecondary
                    )
                }
            }
        }
    }
}

@Composable
fun LexicalUpgraderScreen(
    viewModel: LexisStudioViewModel,
    speechEngine: ProsodyAndSpeechEngine,
    modifier: Modifier = Modifier
) {
    var currentIndex by rememberSaveable { mutableIntStateOf(0) }
    val item = CuratedCorpus.lexicalUpgrades[currentIndex % CuratedCorpus.lexicalUpgrades.size]
    var selectedChoice by rememberSaveable(item.id) { mutableStateOf<String?>(null) }
    var isUnlocked by rememberSaveable(item.id) { mutableStateOf(false) }

    val isSpeaking by speechEngine.isSpeaking.collectAsStateWithLifecycle()

    // 3 interactive options: 1 genuine Band 9.0 C2 collocation + 2 weak B2 distractors
    val choices: List<String> = remember(item.id) {
        val correctC2 = item.c2NuancedUpgrade
        val distractor1 = "very ${item.b2WeakTarget}"
        val distractor2 = "a big and important ${item.domain.lowercase()} issue"
        listOf(correctC2, distractor1, distractor2).shuffled()
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 16.dp, vertical = 12.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = "5. Mejorador de Vocabulario B2 → C2",
                    style = MaterialTheme.typography.headlineMedium,
                    color = MaterialTheme.colorScheme.onBackground
                )
                Text(
                    text = "Elimina palabras pobres (B2) y reemplázalas por colocaciones académicas Band 9.0.",
                    style = MaterialTheme.typography.bodySmall,
                    color = TextSecondary
                )
            }
            OutlinedButton(
                onClick = {
                    currentIndex = (currentIndex + 1) % CuratedCorpus.lexicalUpgrades.size
                },
                modifier = Modifier.testTag("next_lexical_item_button")
            ) {
                Text("Palabra ${currentIndex + 1}/${CuratedCorpus.lexicalUpgrades.size} →")
            }
        }

        // PASO 1: Detectar la expresión débil B2
        Card(
            colors = CardDefaults.cardColors(containerColor = ObsidianSurface),
            shape = RoundedCornerShape(16.dp),
            modifier = Modifier
                .fillMaxWidth()
                .border(1.dp, ObsidianBorder, RoundedCornerShape(16.dp))
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                StepBadgeHeader(
                    stepNumber = "1",
                    title = "PASO 1: Observa la expresión B2 débil que baja tu puntaje",
                    subtitle = "En IELTS y TOEFL, usar vocabulario genérico te estanca en Band 6.5.",
                    accentColor = CrimsonTrap
                )

                Text(
                    text = "TEMA ACADÉMICO: ${item.domain.uppercase()}",
                    style = MaterialTheme.typography.labelMedium,
                    color = IndigoAcademic,
                    fontFamily = JetBrainsMonoFamily
                )

                Surface(
                    color = CrimsonTrap.copy(alpha = 0.12f),
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .border(1.dp, CrimsonTrap.copy(alpha = 0.4f), RoundedCornerShape(12.dp))
                ) {
                    Column(modifier = Modifier.padding(14.dp)) {
                        Text(
                            text = "EXPRESIÓN B2 PROHIBIDA: \"${item.b2WeakTarget}\"",
                            style = MaterialTheme.typography.labelMedium,
                            color = CrimsonTrap,
                            fontWeight = FontWeight.Bold
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = item.b2Sentence,
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }
                }
            }
        }

        // PASO 2: Elegir el reemplazo C2
        Card(
            colors = CardDefaults.cardColors(containerColor = ObsidianSurface),
            shape = RoundedCornerShape(16.dp),
            modifier = Modifier
                .fillMaxWidth()
                .border(1.dp, ObsidianBorder, RoundedCornerShape(16.dp))
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                StepBadgeHeader(
                    stepNumber = "2",
                    title = "PASO 2: Toca la colocación académica C2 (Band 9.0)",
                    subtitle = "Elige cuál de estas 3 expresiones reemplaza a \"${item.b2WeakTarget}\" con precisión universitaria.",
                    accentColor = CyanProsody
                )

                choices.forEachIndexed { idx, choice ->
                    val isCorrectChoice = choice == item.c2NuancedUpgrade
                    val isSelected = selectedChoice == choice
                    val borderColor: Color = when {
                        !isSelected -> ObsidianBorder
                        isCorrectChoice -> EmeraldNative
                        else -> AmberDrift
                    }
                    val bgColor: Color = when {
                        !isSelected -> ObsidianSurfaceElevated
                        isCorrectChoice -> EmeraldNative.copy(alpha = 0.16f)
                        else -> AmberDrift.copy(alpha = 0.16f)
                    }
                    Surface(
                        color = bgColor,
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .border(1.dp, borderColor, RoundedCornerShape(12.dp))
                            .clickable {
                                selectedChoice = choice
                                isUnlocked = true
                                if (isCorrectChoice) {
                                    speechEngine.speak(item.c2FullModelSentence)
                                    viewModel.logMasteryTelemetry(
                                        module = "LEXICAL",
                                        bandScoreTenths = 90,
                                        summary = "Upgrade C2: ${item.c2NuancedUpgrade}"
                                    )
                                } else {
                                    speechEngine.speakWordSlowly(item.c2NuancedUpgrade)
                                    viewModel.enqueueSm2Weakness(
                                        module = "LEXICAL",
                                        targetPhrase = item.c2FullModelSentence,
                                        diagnosticNote = item.collocationNote,
                                        ipa = item.ipa
                                    )
                                }
                            }
                            .testTag("lexical_choice_$idx")
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 14.dp, vertical = 12.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(
                                text = choice,
                                style = MaterialTheme.typography.bodyLarge,
                                fontWeight = FontWeight.SemiBold,
                                color = MaterialTheme.colorScheme.onSurface,
                                modifier = Modifier.weight(1f)
                            )
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.VolumeUp,
                                contentDescription = "Pronunciar",
                                tint = CyanProsody,
                                modifier = Modifier
                                    .size(22.dp)
                                    .clickable { speechEngine.speakWordSlowly(choice) }
                            )
                        }
                    }
                }
            }
        }

        // PASO 3: Tarjeta Desbloqueada C1 & C2 con Audio
        if (isUnlocked) {
            Card(
                colors = CardDefaults.cardColors(containerColor = ObsidianSurfaceElevated),
                shape = RoundedCornerShape(16.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .border(1.dp, EmeraldNative.copy(alpha = 0.6f), RoundedCornerShape(16.dp))
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    StepBadgeHeader(
                        stepNumber = "3",
                        title = "PASO 3: Escucha y repite la oración C2 Band 9.0",
                        subtitle = "Compara la diferencia entre C1 (Avanzado) y C2 (Maestría Académica).",
                        accentColor = EmeraldNative
                    )

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Column(
                            modifier = Modifier
                                .weight(1f)
                                .clip(RoundedCornerShape(12.dp))
                                .background(CyanProsody.copy(alpha = 0.1f))
                                .clickable { speechEngine.speakWordSlowly(item.c1AcademicUpgrade) }
                                .padding(12.dp)
                        ) {
                            Text("OPCIÓN C1 (Toca para oír)", style = MaterialTheme.typography.labelSmall, color = CyanProsody)
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = item.c1AcademicUpgrade,
                                style = MaterialTheme.typography.titleMedium,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        }

                        Column(
                            modifier = Modifier
                                .weight(1f)
                                .clip(RoundedCornerShape(12.dp))
                                .background(EmeraldNative.copy(alpha = 0.12f))
                                .clickable { speechEngine.speakWordSlowly(item.c2NuancedUpgrade) }
                                .padding(12.dp)
                        ) {
                            Text("MAESTRÍA C2 (Toca para oír)", style = MaterialTheme.typography.labelSmall, color = EmeraldNative)
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = item.c2NuancedUpgrade,
                                style = MaterialTheme.typography.titleMedium,
                                color = MaterialTheme.colorScheme.onSurface,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }

                    Text(
                        text = "IPA: ${item.ipa}",
                        style = MaterialTheme.typography.bodySmall,
                        color = CyanProsody,
                        fontFamily = JetBrainsMonoFamily
                    )

                    Text(
                        text = "ORACIÓN MODELO BAND 9.0:",
                        style = MaterialTheme.typography.labelSmall,
                        color = TextSecondary
                    )
                    Text(
                        text = item.c2FullModelSentence,
                        style = MaterialTheme.typography.bodyLarge,
                        color = MaterialTheme.colorScheme.onSurface,
                        fontWeight = FontWeight.Medium
                    )

                    Text(
                        text = "NOTA DEL EXAMINADOR: ${item.collocationNote}",
                        style = MaterialTheme.typography.bodySmall,
                        color = AmberDrift
                    )

                    Button(
                        onClick = {
                            if (isSpeaking) speechEngine.stopSpeaking()
                            else speechEngine.speak(item.c2FullModelSentence)
                        },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = CyanProsody,
                            contentColor = Color.Black
                        ),
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("shadow_c2_sentence_button")
                    ) {
                        Icon(
                            if (isSpeaking) Icons.Default.Stop else Icons.AutoMirrored.Filled.VolumeUp,
                            contentDescription = null
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = if (isSpeaking) "Detener Audio" else "Escuchar Oración Completa y Repetir en Voz Alta",
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }
        }
    }
}
