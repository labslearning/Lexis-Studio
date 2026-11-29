package com.example.ui.screens

import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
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
import androidx.compose.material.icons.automirrored.filled.VolumeUp
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Download
import androidx.compose.material.icons.filled.Share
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
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.example.audio.ProsodyAndSpeechEngine
import com.example.data.Sm2Item
import com.example.data.TelemetryLog
import com.example.domain.AreaHealthStatus
import com.example.domain.DiagnosticDossierExporter
import com.example.domain.SkillAreaDiagnosis
import com.example.domain.StudentDiagnosticDossier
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

@Composable
fun DiagnosticDossierModalDialog(
    studentEmail: String,
    sm2Items: List<Sm2Item>,
    telemetryLogs: List<TelemetryLog>,
    currentCefrCode: String,
    speechEngine: ProsodyAndSpeechEngine,
    onDismiss: () -> Unit
) {
    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
        Surface(
            color = ObsidianBackground,
            shape = RoundedCornerShape(24.dp),
            modifier = Modifier
                .fillMaxWidth(0.95f)
                .border(1.5.dp, CyanProsody, RoundedCornerShape(24.dp))
        ) {
            Column(
                modifier = Modifier
                    .verticalScroll(rememberScrollState())
                    .padding(18.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "👨‍🏫 DOSSIER DEL PROFESOR MILLER • GRADOS 1° A 11°",
                            style = MaterialTheme.typography.labelSmall,
                            color = CyanProsody,
                            fontFamily = JetBrainsMonoFamily,
                            fontWeight = FontWeight.ExtraBold
                        )
                        Text(
                            text = "Diagnóstico, Tiempo de Reacción y Examen de Estado",
                            style = MaterialTheme.typography.titleLarge,
                            color = MaterialTheme.colorScheme.onSurface,
                            fontWeight = FontWeight.ExtraBold
                        )
                    }
                    IconButton(onClick = onDismiss) {
                        Icon(Icons.Default.Close, contentDescription = "Cerrar Dossier", tint = TextSecondary)
                    }
                }

                DiagnosticDossierDashboardSection(
                    studentEmail = studentEmail,
                    sm2Items = sm2Items,
                    telemetryLogs = telemetryLogs,
                    currentCefrCode = currentCefrCode,
                    speechEngine = speechEngine
                )
            }
        }
    }
}

@Composable
fun DiagnosticDossierDashboardSection(
    studentEmail: String,
    sm2Items: List<Sm2Item>,
    telemetryLogs: List<TelemetryLog>,
    currentCefrCode: String,
    speechEngine: ProsodyAndSpeechEngine,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    var downloadSuccessBanner by remember { mutableStateOf<String?>(null) }

    val dossier: StudentDiagnosticDossier = remember(studentEmail, sm2Items, telemetryLogs, currentCefrCode) {
        DiagnosticDossierExporter.buildDiagnosticDossier(
            studentEmail = studentEmail,
            sm2Items = sm2Items,
            telemetryLogs = telemetryLogs,
            currentCefrCode = currentCefrCode
        )
    }

    val pdfSaverLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.CreateDocument("application/pdf")
    ) { uri ->
        if (uri != null) {
            val ok = DiagnosticDossierExporter.savePdfToUri(context, uri, dossier)
            if (ok) {
                downloadSuccessBanner = "✅ Dossier PDF del Profesor Miller guardado en tu dispositivo."
                Toast.makeText(context, "Dossier PDF descargado con éxito", Toast.LENGTH_LONG).show()
            } else {
                downloadSuccessBanner = "No se pudo guardar el archivo PDF."
            }
        }
    }

    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        // 1. Tarjeta Institucional Profesor Miller + Botones Descargar PDF y Compartir con el Colegio
        Card(
            colors = CardDefaults.cardColors(containerColor = ObsidianSurface),
            shape = RoundedCornerShape(20.dp),
            modifier = Modifier
                .fillMaxWidth()
                .border(1.5.dp, EmeraldNative, RoundedCornerShape(20.dp))
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "MÉTODO PROFESOR MILLER • ${dossier.generatedDateEs}",
                            style = MaterialTheme.typography.labelSmall,
                            color = EmeraldNative,
                            fontFamily = JetBrainsMonoFamily,
                            fontWeight = FontWeight.ExtraBold
                        )
                        Text(
                            text = "Analítica Personal y Reporte para Colegios (1° a 11°)",
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.onSurface,
                            fontWeight = FontWeight.ExtraBold
                        )
                    }
                    Surface(
                        color = EmeraldNative.copy(alpha = 0.18f),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Text(
                            text = "${dossier.overallAccuracyPercent}% Dominio",
                            style = MaterialTheme.typography.labelMedium,
                            color = EmeraldNative,
                            fontWeight = FontWeight.ExtraBold,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                        )
                    }
                }

                // 4 Biomarcadores Cognitivos y Psicométricos
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    PsychometricMetricBox(
                        label = "TIEMPO REACCIÓN",
                        value = "${dossier.avgReactionTimeSeconds}s ⚡",
                        sublabel = if (dossier.avgReactionTimeSeconds <= 4.5) "Fluidez Nativa" else "En Automatización",
                        accentColor = CyanProsody,
                        modifier = Modifier.weight(1f)
                    )
                    PsychometricMetricBox(
                        label = "SHADOWING ORAL",
                        value = "${dossier.shadowingOralScorePercent}% 🎙️",
                        sublabel = "Prosodia y Ritmo",
                        accentColor = AmberDrift,
                        modifier = Modifier.weight(1f)
                    )
                    PsychometricMetricBox(
                        label = "EXAMEN ESTADO",
                        value = "${dossier.projectedStateExamScore100}/100",
                        sublabel = "Saber 11 / IELTS",
                        accentColor = EmeraldNative,
                        modifier = Modifier.weight(1f)
                    )
                }

                Surface(
                    color = ObsidianSurfaceElevated,
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(10.dp)) {
                        Text(
                            text = "🧠 PERFIL NEURO-COGNITIVO DE VELOCIDAD:",
                            style = MaterialTheme.typography.labelSmall,
                            color = CyanProsody,
                            fontFamily = JetBrainsMonoFamily,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = dossier.reactionCognitiveProfileEs,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurface,
                            fontWeight = FontWeight.SemiBold
                        )
                    }
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Button(
                        onClick = {
                            pdfSaverLauncher.launch("Dossier_Profesor_Miller_LexisStudio.pdf")
                        },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = EmeraldNative,
                            contentColor = Color.Black
                        ),
                        shape = RoundedCornerShape(14.dp),
                        modifier = Modifier
                            .weight(1.3f)
                            .height(50.dp)
                            .testTag("download_pdf_dossier_button")
                    ) {
                        Icon(Icons.Default.Download, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = "Descargar Dossier PDF",
                            fontWeight = FontWeight.ExtraBold
                        )
                    }

                    OutlinedButton(
                        onClick = {
                            DiagnosticDossierExporter.shareDossierText(context, dossier)
                        },
                        shape = RoundedCornerShape(14.dp),
                        modifier = Modifier
                            .weight(1f)
                            .height(50.dp)
                            .testTag("share_dossier_button")
                    ) {
                        Icon(Icons.Default.Share, contentDescription = null, tint = CyanProsody, modifier = Modifier.size(18.dp))
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = "Enviar al Colegio",
                            color = CyanProsody,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }

                if (downloadSuccessBanner != null) {
                    Surface(
                        color = EmeraldNative.copy(alpha = 0.16f),
                        shape = RoundedCornerShape(10.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            text = downloadSuccessBanner.orEmpty(),
                            style = MaterialTheme.typography.bodySmall,
                            color = EmeraldNative,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(10.dp)
                        )
                    }
                }
            }
        }

        // 2. Semáforo de Áreas Curriculares (Grados 1° a 11° • MCER A1 a C1)
        Text(
            text = "SEMÁFORO DE ÁREAS Y LATENCIA DE RESPUESTA (GRADOS 1° A 11°):",
            style = MaterialTheme.typography.labelSmall,
            color = AmberDrift,
            fontFamily = JetBrainsMonoFamily,
            fontWeight = FontWeight.ExtraBold
        )

        dossier.priorityWeakAreas.forEach { area ->
            SkillAreaDiagnosticCard(
                area = area,
                onSpeakSample = { sample ->
                    val englishPart = sample.substringBefore("→").substringBefore("/").substringBefore("(").trim()
                    speechEngine.speak(englishPart)
                }
            )
        }

        // 3. Historial Cronológico de Desempeño, Tiempo de Reacción y Retroalimentación
        Card(
            colors = CardDefaults.cardColors(containerColor = ObsidianSurface),
            shape = RoundedCornerShape(18.dp),
            modifier = Modifier
                .fillMaxWidth()
                .border(1.dp, IndigoAcademic.copy(alpha = 0.6f), RoundedCornerShape(18.dp))
        ) {
            Column(
                modifier = Modifier.padding(14.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text(
                    text = "⏱️ HISTORIAL DE DESEMPEÑO Y TIEMPO DE REACCIÓN POR EJERCICIO:",
                    style = MaterialTheme.typography.labelSmall,
                    color = CyanProsody,
                    fontFamily = JetBrainsMonoFamily,
                    fontWeight = FontWeight.ExtraBold
                )
                dossier.recentPerformanceHistory.forEach { item ->
                    Surface(
                        color = ObsidianSurfaceElevated,
                        shape = RoundedCornerShape(10.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(modifier = Modifier.padding(10.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Text(
                                    text = "${item.moduleCode} • Reacción: ${item.reactionTimeLabel}",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = AmberDrift,
                                    fontFamily = JetBrainsMonoFamily,
                                    fontWeight = FontWeight.Bold
                                )
                                Text(
                                    text = "Precisión: ${item.scorePercent}%",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = EmeraldNative,
                                    fontWeight = FontWeight.ExtraBold
                                )
                            }
                            Spacer(modifier = Modifier.height(2.dp))
                            Text(
                                text = item.summaryEs,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        }
                    }
                }
            }
        }

        // 4. Reporte Oficial para el Colegio + Plan de Acción del Profesor Miller
        Card(
            colors = CardDefaults.cardColors(containerColor = ObsidianSurfaceElevated),
            shape = RoundedCornerShape(18.dp),
            modifier = Modifier
                .fillMaxWidth()
                .border(1.dp, CyanProsody.copy(alpha = 0.5f), RoundedCornerShape(18.dp))
        ) {
            Column(
                modifier = Modifier.padding(14.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text(
                    text = "🏫 CERTIFICADO DE DATOS PARA EL COLEGIO (MÉTODO PROFESOR MILLER):",
                    style = MaterialTheme.typography.labelSmall,
                    color = EmeraldNative,
                    fontFamily = JetBrainsMonoFamily,
                    fontWeight = FontWeight.ExtraBold
                )
                Text(
                    text = dossier.schoolInstitutionalReportEs,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "🚀 PLAN DE ACCIÓN PERSONALIZADO:",
                    style = MaterialTheme.typography.labelSmall,
                    color = CyanProsody,
                    fontFamily = JetBrainsMonoFamily,
                    fontWeight = FontWeight.ExtraBold
                )
                dossier.actionPlanStepsEs.forEach { step ->
                    Text(
                        text = "• $step",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }
            }
        }
    }
}

@Composable
private fun PsychometricMetricBox(
    label: String,
    value: String,
    sublabel: String,
    accentColor: Color,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .clip(RoundedCornerShape(12.dp))
            .background(ObsidianSurfaceElevated)
            .border(1.dp, accentColor.copy(alpha = 0.5f), RoundedCornerShape(12.dp))
            .padding(10.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall,
            color = TextSecondary,
            fontFamily = JetBrainsMonoFamily
        )
        Text(
            text = value,
            style = MaterialTheme.typography.titleMedium,
            color = accentColor,
            fontWeight = FontWeight.ExtraBold
        )
        Text(
            text = sublabel,
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.onSurface
        )
    }
}

@Composable
private fun SkillAreaDiagnosticCard(
    area: SkillAreaDiagnosis,
    onSpeakSample: (String) -> Unit
) {
    val accentColor = when (area.status) {
        AreaHealthStatus.CRITICAL -> CrimsonTrap
        AreaHealthStatus.REINFORCE -> AmberDrift
        AreaHealthStatus.MASTERED -> EmeraldNative
    }

    Card(
        colors = CardDefaults.cardColors(containerColor = ObsidianSurface),
        shape = RoundedCornerShape(16.dp),
        modifier = Modifier
            .fillMaxWidth()
            .border(1.5.dp, accentColor.copy(alpha = 0.7f), RoundedCornerShape(16.dp))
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
                    modifier = Modifier.weight(1f)
                ) {
                    Box(
                        contentAlignment = Alignment.Center,
                        modifier = Modifier
                            .size(30.dp)
                            .clip(CircleShape)
                            .background(accentColor.copy(alpha = 0.2f))
                    ) {
                        Icon(
                            imageVector = if (area.status == AreaHealthStatus.MASTERED) Icons.Default.CheckCircle else Icons.Default.Warning,
                            contentDescription = null,
                            tint = accentColor,
                            modifier = Modifier.size(18.dp)
                        )
                    }
                    Spacer(modifier = Modifier.width(8.dp))
                    Column {
                        Text(
                            text = area.areaNameEs,
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurface,
                            fontWeight = FontWeight.ExtraBold
                        )
                        Text(
                            text = "${area.schoolGradesEs} • Reacción: ${area.avgReactionSeconds}s",
                            style = MaterialTheme.typography.labelSmall,
                            color = accentColor,
                            fontFamily = JetBrainsMonoFamily,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }

                Text(
                    text = "${area.masteryPercent}%",
                    style = MaterialTheme.typography.titleMedium,
                    color = accentColor,
                    fontWeight = FontWeight.ExtraBold
                )
            }

            LinearProgressIndicator(
                progress = { (area.masteryPercent / 100f).coerceIn(0.1f, 1f) },
                color = accentColor,
                trackColor = ObsidianSurfaceElevated,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(7.dp)
                    .clip(RoundedCornerShape(4.dp))
            )

            Text(
                text = "🔍 Diagnóstico: ${area.detectedWeaknessEs}",
                style = MaterialTheme.typography.bodySmall,
                color = TextSecondary
            )

            Surface(
                color = EmeraldNative.copy(alpha = 0.13f),
                shape = RoundedCornerShape(10.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = "👨‍🏫 ${area.goldenRuleFixEs}",
                    style = MaterialTheme.typography.bodySmall,
                    color = EmeraldNative,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(10.dp)
                )
            }

            val sample = area.specificMissedExamples.firstOrNull()
            if (!sample.isNullOrBlank()) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(10.dp))
                        .background(ObsidianSurfaceElevated)
                        .clickable { onSpeakSample(sample) }
                        .padding(horizontal = 10.dp, vertical = 8.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "✅ Modelo: $sample",
                        style = MaterialTheme.typography.labelSmall,
                        color = CyanProsody,
                        modifier = Modifier.weight(1f)
                    )
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.VolumeUp,
                        contentDescription = "Escuchar ejemplo",
                        tint = CyanProsody,
                        modifier = Modifier.size(18.dp)
                    )
                }
            }
        }
    }
}
