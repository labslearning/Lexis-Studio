package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Logout
import androidx.compose.material.icons.automirrored.filled.Send
import androidx.compose.material.icons.automirrored.filled.VolumeUp
import androidx.compose.material.icons.filled.Analytics
import androidx.compose.material.icons.filled.Build
import androidx.compose.material.icons.filled.CloudSync
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.EditNote
import androidx.compose.material.icons.filled.GraphicEq
import androidx.compose.material.icons.filled.Headphones
import androidx.compose.material.icons.filled.MusicNote
import androidx.compose.material.icons.filled.RecordVoiceOver
import androidx.compose.material.icons.filled.School
import androidx.compose.material.icons.filled.Stop
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.credentials.CredentialManager
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.R
import com.example.audio.ProsodyAndSpeechEngine
import com.example.data.LexisCloudRepository
import com.example.data.Sm2Item
import com.example.data.TelemetryLog
import com.example.domain.LocalNlpAndProceduralEngine
import com.example.firebase.GoogleSignInButton
import com.example.firebase.attemptAutoSignIn
import com.example.firebase.authStateFlow
import com.example.firebase.signOut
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
import com.example.viewmodel.AiCoachUiState
import com.example.viewmodel.CloudUiState
import com.example.viewmodel.LexisStudioViewModel
import com.google.firebase.Firebase
import com.google.firebase.auth.auth
import com.google.firebase.firestore.firestore
import kotlinx.coroutines.launch
import java.util.Locale

enum class StudioDestination(
    val titleRes: Int,
    val icon: ImageVector,
    val tag: String
) {
    ACADEMY(R.string.nav_academy, Icons.Default.School, "nav_academy"),
    SPEAKING(R.string.nav_speaking, Icons.Default.RecordVoiceOver, "nav_speaking"),
    LISTENING(R.string.nav_listening, Icons.Default.Headphones, "nav_listening"),
    GRAMMAR(R.string.nav_grammar, Icons.Default.Build, "nav_grammar"),
    WRITING(R.string.nav_writing, Icons.Default.EditNote, "nav_writing"),
    VAULT(R.string.nav_vault, Icons.Default.Analytics, "nav_vault")
}

@Composable
fun LexisRootApp() {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val snackbarHostState = remember { SnackbarHostState() }
    val credentialManager = remember(context) { CredentialManager.create(context) }

    val currentUser by Firebase.auth.authStateFlow()
        .collectAsStateWithLifecycle(initialValue = Firebase.auth.currentUser)
    var isAutoSignInAttempted by remember { mutableStateOf(false) }

    LaunchedEffect(Unit) {
        attemptAutoSignIn(
            context = context,
            credentialManager = credentialManager,
            onAuthSuccess = { isAutoSignInAttempted = true },
            onUnauthenticated = { isAutoSignInAttempted = true },
            scope = scope
        )
    }

    if (!isAutoSignInAttempted && currentUser == null) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(ObsidianBackground),
            contentAlignment = Alignment.Center
        ) {
            CircularProgressIndicator(color = CyanProsody)
        }
        return
    }

    val user = currentUser
    if (user == null) {
        AuthGateScreen(
            onAuthSuccess = {},
            onAuthError = { msg ->
                scope.launch {
                    snackbarHostState.showSnackbar(msg)
                }
            },
            snackbarHostState = snackbarHostState
        )
    } else {
        val db = remember {
            Firebase.firestore(context.getString(R.string.firestore_database_id))
        }
        val repository = remember(db) {
            LexisCloudRepository(db, Firebase.auth)
        }
        val viewModel = remember(user.uid) {
            LexisStudioViewModel(repository = repository, currentUserId = user.uid)
        }
        LexisAuthenticatedStudio(
            viewModel = viewModel,
            userEmail = user.email ?: "Estudiante MCER",
            onSignOut = {
                signOut(
                    credentialManager = credentialManager,
                    scope = scope
                )
            }
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LexisAuthenticatedStudio(
    viewModel: LexisStudioViewModel,
    userEmail: String,
    onSignOut: () -> Unit
) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val snackbarHostState = remember { SnackbarHostState() }

    val speechEngine = remember(context) {
        ProsodyAndSpeechEngine(context = context, scope = scope)
    }
    DisposableEffect(speechEngine) {
        onDispose { speechEngine.release() }
    }

    val isFocusMusicActive by speechEngine.isFocusDronePlaying.collectAsStateWithLifecycle()
    val statusBanner by viewModel.statusBanner.collectAsStateWithLifecycle()

    LaunchedEffect(statusBanner) {
        statusBanner?.let { msg ->
            snackbarHostState.showSnackbar(msg)
            viewModel.dismissBanner()
        }
    }

    var currentTab by rememberSaveable { mutableIntStateOf(0) }
    var grammarSubTab by rememberSaveable { mutableIntStateOf(0) }
    val destinations = StudioDestination.entries

    if (currentTab != 0) {
        BackHandler {
            currentTab = 0
        }
    }

    BoxWithConstraints(
        modifier = Modifier
            .fillMaxSize()
            .background(ObsidianBackground)
    ) {
        val isWideScreen = maxWidth >= 680.dp

        Scaffold(
            contentWindowInsets = WindowInsets.safeDrawing,
            snackbarHost = { SnackbarHost(snackbarHostState) },
            topBar = {
                TopAppBar(
                    colors = TopAppBarDefaults.topAppBarColors(
                        containerColor = ObsidianSurface
                    ),
                    title = {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Default.GraphicEq,
                                contentDescription = null,
                                tint = CyanProsody
                            )
                            Column {
                                Text(
                                    text = "LEXIS STUDIO • PROFESOR MILLER (1° A 11°)",
                                    style = MaterialTheme.typography.titleMedium,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                                Text(
                                    text = "MCER A1→C1 • Shadowing, Tiempo Reacción y Examen Estado",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = CyanProsody,
                                    fontFamily = JetBrainsMonoFamily
                                )
                            }
                        }
                    },
                    actions = {
                        OutlinedButton(
                            onClick = { speechEngine.toggleCognitiveFocusMusic() },
                            modifier = Modifier
                                .padding(end = 6.dp)
                                .testTag("toggle_focus_synth_button")
                        ) {
                            Icon(
                                imageVector = Icons.Default.MusicNote,
                                contentDescription = stringResource(R.string.cd_focus_synth),
                                tint = if (isFocusMusicActive) EmeraldNative else TextSecondary,
                                modifier = Modifier.size(16.dp)
                            )
                            Spacer(modifier = Modifier.width(4.dp))
                            Text(
                                text = if (isFocusMusicActive) "Música ON" else "Música Lo-Fi",
                                style = MaterialTheme.typography.labelSmall,
                                color = if (isFocusMusicActive) EmeraldNative else TextSecondary
                            )
                        }

                        IconButton(
                            onClick = onSignOut,
                            modifier = Modifier.testTag("sign_out_button")
                        ) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.Logout,
                                contentDescription = stringResource(R.string.cd_sign_out),
                                tint = TextSecondary
                            )
                        }
                    }
                )
            },
            bottomBar = {
                if (!isWideScreen) {
                    NavigationBar(
                        containerColor = ObsidianSurface
                    ) {
                        destinations.forEachIndexed { index, dest ->
                            NavigationBarItem(
                                selected = currentTab == index,
                                onClick = { currentTab = index },
                                modifier = Modifier.testTag(dest.tag),
                                icon = {
                                    Icon(
                                        imageVector = dest.icon,
                                        contentDescription = stringResource(dest.titleRes)
                                    )
                                },
                                label = {
                                    Text(
                                        text = stringResource(dest.titleRes),
                                        style = MaterialTheme.typography.labelSmall
                                    )
                                },
                                colors = NavigationBarItemDefaults.colors(
                                    selectedIconColor = CyanProsody,
                                    selectedTextColor = CyanProsody,
                                    indicatorColor = CyanProsody.copy(alpha = 0.15f),
                                    unselectedIconColor = TextSecondary,
                                    unselectedTextColor = TextSecondary
                                )
                            )
                        }
                    }
                }
            }
        ) { innerPadding ->
            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
            ) {
                if (isWideScreen) {
                    NavigationRail(
                        containerColor = ObsidianSurface,
                        modifier = Modifier.fillMaxHeight()
                    ) {
                        destinations.forEachIndexed { index, dest ->
                            NavigationRailItem(
                                selected = currentTab == index,
                                onClick = { currentTab = index },
                                modifier = Modifier.testTag("${dest.tag}_rail"),
                                icon = {
                                    Icon(
                                        imageVector = dest.icon,
                                        contentDescription = stringResource(dest.titleRes)
                                    )
                                },
                                label = { Text(stringResource(dest.titleRes)) }
                            )
                        }
                    }
                }

                Box(modifier = Modifier.weight(1f)) {
                    when (destinations[currentTab]) {
                        StudioDestination.ACADEMY -> CefrAcademyPathScreen(
                            viewModel = viewModel,
                            speechEngine = speechEngine,
                            userEmail = userEmail
                        )
                        StudioDestination.SPEAKING -> SpeakingLabScreen(
                            viewModel = viewModel,
                            speechEngine = speechEngine
                        )
                        StudioDestination.LISTENING -> ListeningDecoderScreen(
                            viewModel = viewModel,
                            speechEngine = speechEngine
                        )
                        StudioDestination.GRAMMAR -> {
                            Column(modifier = Modifier.fillMaxSize()) {
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(horizontal = 16.dp, vertical = 8.dp),
                                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    FilterChip(
                                        selected = grammarSubTab == 0,
                                        onClick = { grammarSubTab = 0 },
                                        label = { Text("Constructor de Oraciones") }
                                    )
                                    FilterChip(
                                        selected = grammarSubTab == 1,
                                        onClick = { grammarSubTab = 1 },
                                        label = { Text("Mejorador de Vocabulario") }
                                    )
                                }
                                if (grammarSubTab == 0) {
                                    GrammarForgeScreen(
                                        viewModel = viewModel,
                                        speechEngine = speechEngine
                                    )
                                } else {
                                    LexicalUpgraderScreen(
                                        viewModel = viewModel,
                                        speechEngine = speechEngine
                                    )
                                }
                            }
                        }
                        StudioDestination.WRITING -> WritingStudioScreen(
                            viewModel = viewModel,
                            speechEngine = speechEngine
                        )
                        StudioDestination.VAULT -> Sm2VaultAndTelemetryScreen(
                            viewModel = viewModel,
                            speechEngine = speechEngine,
                            userEmail = userEmail
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun AuthGateScreen(
    onAuthSuccess: () -> Unit,
    onAuthError: (String) -> Unit,
    snackbarHostState: SnackbarHostState
) {
    Scaffold(
        contentWindowInsets = WindowInsets.safeDrawing,
        snackbarHost = { SnackbarHost(snackbarHostState) },
        containerColor = ObsidianBackground
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .verticalScroll(rememberScrollState())
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Card(
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(containerColor = ObsidianSurface),
                modifier = Modifier
                    .fillMaxWidth()
                    .border(1.dp, ObsidianBorder, RoundedCornerShape(24.dp))
            ) {
                Column {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(190.dp)
                    ) {
                        Image(
                            painter = painterResource(id = R.drawable.img_studio_hero_1795888753548),
                            contentDescription = stringResource(R.string.cd_hero_banner),
                            contentScale = ContentScale.Crop,
                            modifier = Modifier.fillMaxSize()
                        )
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .background(
                                    Brush.verticalGradient(
                                        listOf(Color.Transparent, ObsidianSurface)
                                    )
                                )
                        )
                    }

                    Column(
                        modifier = Modifier.padding(24.dp),
                        verticalArrangement = Arrangement.spacedBy(14.dp)
                    ) {
                        Text(
                            text = "MÉTODO PEDAGÓGICO DEL PROFESOR MILLER • GRADOS 1° A 11° (MCER A1 → C1)",
                            style = MaterialTheme.typography.labelMedium,
                            color = CyanProsody,
                            fontFamily = JetBrainsMonoFamily
                        )
                        Text(
                            text = "Lexis Studio: Ingeniería Educativa con el Profesor Miller",
                            style = MaterialTheme.typography.headlineLarge,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Text(
                            text = "Alineado con la malla curricular de colegios (Grado 1° a 11°), Exámenes de Estado (Saber 11 / ICFES), Cambridge, IELTS y TOEFL con medición de tiempo de reacción, shadowing oral y dossier PDF para colegios.",
                            style = MaterialTheme.typography.bodyMedium,
                            color = TextSecondary
                        )

                        Column(
                            verticalArrangement = Arrangement.spacedBy(8.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(14.dp))
                                .background(ObsidianSurfaceElevated)
                                .padding(14.dp)
                        ) {
                            Text(
                                text = "NEURO-PEDAGOGÍA ADAPTADA POR EDAD (1° A 11°):",
                                style = MaterialTheme.typography.labelSmall,
                                color = EmeraldNative,
                                fontFamily = JetBrainsMonoFamily
                            )
                            Text("• Grados 1° a 6° (A1–A2): Pedagogía Sensorial y Narrativa, pronunciación guiada y shadowing.", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurface)
                            Text("• Grados 7° a 10° (B1–B2): Tiempos perfectos, condicionales, voz pasiva, reported speech y modales.", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurface)
                            Text("• Grado 11° y Superior (C1): Simulacro Examen de Estado, inversiones y Dossier PDF de analítica.", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurface)
                        }

                        Spacer(modifier = Modifier.height(4.dp))

                        GoogleSignInButton(
                            onAuthSuccess = onAuthSuccess,
                            onAuthError = onAuthError
                        )
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun Sm2VaultAndTelemetryScreen(
    viewModel: LexisStudioViewModel,
    speechEngine: ProsodyAndSpeechEngine,
    userEmail: String,
    modifier: Modifier = Modifier
) {
    val sm2State by viewModel.sm2ItemsState.collectAsStateWithLifecycle()
    val telemetryState by viewModel.telemetryState.collectAsStateWithLifecycle()
    val aiCoachState by viewModel.aiCoachState.collectAsStateWithLifecycle()
    val isSpeaking by speechEngine.isSpeaking.collectAsStateWithLifecycle()

    val sm2Items: List<Sm2Item> = remember(sm2State) {
        (sm2State as? CloudUiState.Success)?.data ?: emptyList()
    }
    val telemetryLogs: List<TelemetryLog> = remember(telemetryState) {
        (telemetryState as? CloudUiState.Success)?.data ?: emptyList()
    }

    var coachQuestion by rememberSaveable {
        mutableStateOf("Explícame paso a paso la diferencia entre 'I am', 'I have' y 'I would like' con ejemplos fáciles.")
    }
    var jsonPayload by rememberSaveable { mutableStateOf("") }
    var showJsonVault by rememberSaveable { mutableStateOf(false) }

    val dueNowCount = remember(sm2Items, viewModel.todayEpochDay) {
        sm2Items.count { it.nextReviewEpochDay <= viewModel.todayEpochDay }
    }

    val averageBand = remember(telemetryLogs) {
        if (telemetryLogs.isEmpty()) 7.5
        else telemetryLogs.map { it.bandScoreTenths / 10.0 }.average()
    }

    val isAiStreaming = aiCoachState is AiCoachUiState.Loading || aiCoachState is AiCoachUiState.Streaming
    val liveCoachText = when (val s = aiCoachState) {
        is AiCoachUiState.Streaming -> s.text
        is AiCoachUiState.Success -> s.text
        is AiCoachUiState.Error -> s.message
        else -> ""
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 16.dp, vertical = 12.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        // Header Card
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
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "6. Tu Progreso MCER, Repaso y Tutor IA",
                            style = MaterialTheme.typography.headlineMedium,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Text(
                            text = "Cuenta sincronizada: $userEmail",
                            style = MaterialTheme.typography.labelSmall,
                            color = CyanProsody,
                            fontFamily = JetBrainsMonoFamily
                        )
                    }
                    OutlinedButton(
                        onClick = { showJsonVault = !showJsonVault },
                        modifier = Modifier.testTag("toggle_json_sync_button")
                    ) {
                        Icon(Icons.Default.CloudSync, contentDescription = null, modifier = Modifier.size(16.dp))
                        Spacer(modifier = Modifier.width(6.dp))
                        Text("Respaldo")
                    }
                }

                // Band Progression Metrics
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Column(
                        modifier = Modifier
                            .weight(1f)
                            .clip(RoundedCornerShape(12.dp))
                            .background(ObsidianSurfaceElevated)
                            .padding(12.dp)
                    ) {
                        Text("PUNTAJE PROMEDIO", style = MaterialTheme.typography.labelSmall, color = TextSecondary)
                        Text(
                            text = String.format(Locale.US, "%.1f / 9.0", averageBand),
                            style = MaterialTheme.typography.titleLarge,
                            color = EmeraldNative
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        LinearProgressIndicator(
                            progress = { (averageBand / 9.0).toFloat().coerceIn(0.1f, 1f) },
                            color = EmeraldNative,
                            trackColor = ObsidianSurface,
                            modifier = Modifier.fillMaxWidth()
                        )
                    }

                    Column(
                        modifier = Modifier
                            .weight(1f)
                            .clip(RoundedCornerShape(12.dp))
                            .background(ObsidianSurfaceElevated)
                            .padding(12.dp)
                    ) {
                        Text("FRASES POR REPASAR", style = MaterialTheme.typography.labelSmall, color = TextSecondary)
                        Text(
                            text = "$dueNowCount hoy (${sm2Items.size} total)",
                            style = MaterialTheme.typography.titleLarge,
                            color = AmberDrift
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        LinearProgressIndicator(
                            progress = {
                                if (sm2Items.isEmpty()) 0f
                                else (dueNowCount.toFloat() / sm2Items.size.toFloat()).coerceIn(0f, 1f)
                            },
                            color = AmberDrift,
                            trackColor = ObsidianSurface,
                            modifier = Modifier.fillMaxWidth()
                        )
                    }
                }
            }
        }

        // Dossier Pedagógico Descargable (PDF + Diagnóstico de Áreas de Fallo)
        DiagnosticDossierDashboardSection(
            studentEmail = userEmail,
            sm2Items = sm2Items,
            telemetryLogs = telemetryLogs,
            currentCefrCode = "A1 → C1",
            speechEngine = speechEngine
        )

        // Cross-device JSON Export / Import Vault
        if (showJsonVault) {
            Card(
                colors = CardDefaults.cardColors(containerColor = ObsidianSurfaceElevated),
                shape = RoundedCornerShape(16.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .border(1.dp, CyanProsody.copy(alpha = 0.5f), RoundedCornerShape(16.dp))
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Text(
                        text = "EXPORTAR / IMPORTAR PROGRESO (JSON)",
                        style = MaterialTheme.typography.labelMedium,
                        color = CyanProsody,
                        fontFamily = JetBrainsMonoFamily
                    )
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        Button(
                            onClick = {
                                jsonPayload = LocalNlpAndProceduralEngine.exportVaultToJson(sm2Items)
                            },
                            colors = ButtonDefaults.buttonColors(
                                containerColor = CyanProsody,
                                contentColor = Color.Black
                            ),
                            modifier = Modifier.testTag("export_json_button")
                        ) {
                            Text("Generar Respaldo JSON", fontWeight = FontWeight.Bold)
                        }
                        OutlinedButton(
                            onClick = {
                                viewModel.importVaultJson(jsonPayload)
                            },
                            enabled = jsonPayload.isNotBlank(),
                            modifier = Modifier.testTag("import_json_button")
                        ) {
                            Text("Restaurar JSON")
                        }
                    }
                    OutlinedTextField(
                        value = jsonPayload,
                        onValueChange = { jsonPayload = it },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(120.dp)
                            .testTag("json_sync_input"),
                        label = { Text("Código JSON de tu Baúl SM-2") }
                    )
                }
            }
        }

        // Tutor Conversacional Gemini en Vivo (Para cualquier nivel A1 -> C1)
        Card(
            colors = CardDefaults.cardColors(containerColor = ObsidianSurface),
            shape = RoundedCornerShape(16.dp),
            modifier = Modifier
                .fillMaxWidth()
                .border(1.dp, IndigoAcademic.copy(alpha = 0.5f), RoundedCornerShape(16.dp))
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                StepBadgeHeader(
                    stepNumber = "IA",
                    title = "Profesor Personal de Inglés (Niveles A1 a C1)",
                    subtitle = "Pídele clases desde cero, diálogos fáciles o preparación avanzada y escucha su voz.",
                    accentColor = IndigoAcademic
                )

                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    OutlinedButton(
                        onClick = {
                            coachQuestion = "Soy principiante (Nivel A1). Enséñame 5 frases indispensables para presentarme y pedir en un restaurante con su pronunciación."
                            viewModel.streamLiveSocraticCoaching(coachQuestion, "Beginner A1 Lesson")
                        }
                    ) {
                        Text("Clase A1 Desde Cero")
                    }
                    OutlinedButton(
                        onClick = {
                            coachQuestion = "Nivel B1/B2: Dame 5 preguntas típicas de entrevista de trabajo en inglés y cómo responderlas con seguridad."
                            viewModel.streamLiveSocraticCoaching(coachQuestion, "Job Interview B1/B2")
                        }
                    ) {
                        Text("Entrevista B1/B2")
                    }
                    OutlinedButton(
                        onClick = {
                            coachQuestion = "Nivel C1: Dame 3 estructuras avanzadas para sonar como un ejecutivo nativo en reuniones internacionales."
                            viewModel.streamLiveSocraticCoaching(coachQuestion, "Executive C1 Mastery")
                        }
                    ) {
                        Text("Inglés Ejecutivo C1")
                    }
                }

                OutlinedTextField(
                    value = coachQuestion,
                    onValueChange = { coachQuestion = it },
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("socratic_coach_input"),
                    label = { Text("Escribe tu duda en español o inglés") }
                )

                Button(
                    onClick = {
                        viewModel.streamLiveSocraticCoaching(coachQuestion, "CEFR A1-C1 Personal Tutor")
                    },
                    enabled = !isAiStreaming && coachQuestion.isNotBlank(),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = IndigoAcademic,
                        contentColor = Color.White
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("ask_socratic_coach_button")
                ) {
                    if (isAiStreaming) {
                        CircularProgressIndicator(
                            modifier = Modifier.size(18.dp),
                            color = Color.White,
                            strokeWidth = 2.dp
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("Tu Profesor IA está respondiendo...")
                    } else {
                        Icon(Icons.AutoMirrored.Filled.Send, contentDescription = null)
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("Preguntar al Profesor IA", fontWeight = FontWeight.Bold)
                    }
                }

                if (liveCoachText.isNotBlank()) {
                    Surface(
                        color = ObsidianSurfaceElevated,
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(
                            modifier = Modifier.padding(12.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = "RESPUESTA DEL PROFESOR:",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = CyanProsody,
                                    fontFamily = JetBrainsMonoFamily
                                )
                                OutlinedButton(
                                    onClick = {
                                        if (isSpeaking) speechEngine.stopSpeaking()
                                        else speechEngine.speak(liveCoachText)
                                    }
                                ) {
                                    Icon(
                                        if (isSpeaking) Icons.Default.Stop else Icons.AutoMirrored.Filled.VolumeUp,
                                        contentDescription = null,
                                        modifier = Modifier.size(16.dp)
                                    )
                                    Spacer(modifier = Modifier.width(4.dp))
                                    Text(if (isSpeaking) "Detener" else "Escuchar")
                                }
                            }
                            Text(
                                text = liveCoachText,
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        }
                    }
                }
            }
        }

        // Cola de Repaso Espaciado SM-2
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "MIS FRASES GUARDADAS PARA REPASAR (${sm2Items.size})",
                style = MaterialTheme.typography.labelMedium,
                color = AmberDrift,
                fontFamily = JetBrainsMonoFamily
            )
            if (sm2Items.isEmpty()) {
                OutlinedButton(
                    onClick = { viewModel.seedStarterWeaknessQueueIfNeeded() },
                    modifier = Modifier.testTag("seed_sm2_starter_button")
                ) {
                    Text("+3 Tarjetas de Ejemplo")
                }
            }
        }

        if (sm2Items.isEmpty()) {
            Card(
                colors = CardDefaults.cardColors(containerColor = ObsidianSurface),
                shape = RoundedCornerShape(14.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = "Aquí aparecerán las palabras y frases que guardes desde los niveles A1, A2, B1, B2 o C1 para repasarlas con audio cuando quieras.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = TextSecondary,
                    modifier = Modifier.padding(16.dp)
                )
            }
        } else {
            sm2Items.forEach { item ->
                Card(
                    colors = CardDefaults.cardColors(containerColor = ObsidianSurface),
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .border(1.dp, ObsidianBorder, RoundedCornerShape(14.dp))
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
                            Text(
                                text = "${item.module} • Repaso cada ${item.intervalDays}d",
                                style = MaterialTheme.typography.labelSmall,
                                color = CyanProsody,
                                fontFamily = JetBrainsMonoFamily
                            )
                            Row {
                                IconButton(
                                    onClick = { speechEngine.speak(item.targetPhrase) }
                                ) {
                                    Icon(
                                        imageVector = Icons.AutoMirrored.Filled.VolumeUp,
                                        contentDescription = "Escuchar frase",
                                        tint = CyanProsody
                                    )
                                }
                                IconButton(
                                    onClick = { viewModel.deleteSm2Item(item.id) }
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.Delete,
                                        contentDescription = "Eliminar tarjeta",
                                        tint = TextSecondary
                                    )
                                }
                            }
                        }

                        Text(
                            text = item.targetPhrase,
                            style = MaterialTheme.typography.titleMedium,
                            color = EmeraldNative,
                            fontWeight = FontWeight.Bold
                        )
                        if (item.ipa.isNotBlank()) {
                            Text(
                                text = item.ipa,
                                style = MaterialTheme.typography.bodySmall,
                                color = CyanProsody,
                                fontFamily = JetBrainsMonoFamily
                            )
                        }
                        Text(
                            text = "Nota: ${item.diagnosticNote}",
                            style = MaterialTheme.typography.bodySmall,
                            color = TextSecondary
                        )

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            OutlinedButton(
                                onClick = { viewModel.recordSm2Review(item, qualityRating = 2) },
                                modifier = Modifier.weight(1f)
                            ) {
                                Text("Repasar Mañana", color = CrimsonTrap)
                            }
                            OutlinedButton(
                                onClick = { viewModel.recordSm2Review(item, qualityRating = 4) },
                                modifier = Modifier.weight(1f)
                            ) {
                                Text("Bien", color = CyanProsody)
                            }
                            Button(
                                onClick = { viewModel.recordSm2Review(item, qualityRating = 5) },
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = EmeraldNative,
                                    contentColor = Color.Black
                                ),
                                modifier = Modifier.weight(1f)
                            ) {
                                Text("Aprendida", fontWeight = FontWeight.Bold)
                            }
                        }
                    }
                }
            }
        }
    }
}
