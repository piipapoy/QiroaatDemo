package com.qiroaat.app.feature.dashboard

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.qiroaat.app.R
import com.qiroaat.app.core.model.SessionReport
import com.qiroaat.app.core.model.SeverityLevel
import com.qiroaat.app.core.theme.QiroaatColors
import com.qiroaat.app.data.dummy.DummyReports

@Composable
fun ParentDashboardScreen(
    onBack: () -> Unit,
    navController: NavController
) {
    val reports = DummyReports.getReports()
    val latestReport = reports.lastOrNull() ?: DummyReports.getLatestReport()
    val averageTracing = if (reports.isNotEmpty()) {
        reports.map { it.tracingScore }.average().toInt()
    } else {
        0
    }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(QiroaatColors.paper)
            .windowInsetsPadding(WindowInsets.navigationBars),
        contentPadding = PaddingValues(horizontal = 20.dp, vertical = 24.dp),
        verticalArrangement = Arrangement.spacedBy(22.dp)
    ) {
        item {
            ReportHeader(onBack = onBack)
        }

        item {
            SummaryNarrativeCard(report = latestReport)
        }

        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                ReportMetricCard(
                    title = "Sesi",
                    value = reports.size.toString(),
                    subtitle = "tercatat",
                    backgroundColor = Color(0xFFDDF5F1),
                    accentColor = Color(0xFF00716F),
                    modifier = Modifier.weight(1f)
                )

                ReportMetricCard(
                    title = "Tracing",
                    value = "$averageTracing%",
                    subtitle = "rata-rata",
                    backgroundColor = Color(0xFFFFF1C8),
                    accentColor = Color(0xFF6D5E00),
                    modifier = Modifier.weight(1f)
                )
            }
        }

        item {
            FocusLettersCard()
        }

        item {
            ParentRecommendationCard(report = latestReport)
        }

        item {
            SessionBreakdownCard(reports = reports)
        }

        item {
            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}

@Composable
private fun ReportHeader(onBack: () -> Unit) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(34.dp))
            .background(Color(0xFFFFF1C8))
            .padding(22.dp)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {
            BackButton(onClick = onBack)

            Spacer(modifier = Modifier.width(14.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = "Laporan Anak",
                    style = MaterialTheme.typography.headlineMedium.copy(
                        fontWeight = FontWeight.Black
                    ),
                    color = Color(0xFF24211D)
                )

                Text(
                    text = "Ringkasan belajar untuk pendamping.",
                    style = MaterialTheme.typography.bodyLarge,
                    color = Color(0xFF6D5E00),
                    lineHeight = 24.sp
                )
            }

            Box(
                modifier = Modifier.size(84.dp),
                contentAlignment = Alignment.Center
            ) {
                Box(
                    modifier = Modifier
                        .size(70.dp)
                        .background(Color(0xFFDDF5F1), CircleShape)
                )

                Image(
                    painter = painterResource(id = R.drawable.mascot_thinking),
                    contentDescription = "Maskot laporan",
                    modifier = Modifier.size(88.dp),
                    contentScale = ContentScale.Fit
                )
            }
        }
    }
}

@Composable
private fun SummaryNarrativeCard(report: SessionReport?) {
    PlayfulSurface(
        backgroundColor = Color(0xFFDDF5F1),
        shadowColor = Color(0xFF9ED8D1)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(22.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            SectionTitle(
                title = "Ringkasan Terbaru",
                subtitle = "Catatan singkat dari sesi belajar."
            )

            Text(
                text = report?.notes
                    ?: "Belum ada catatan belajar. Selesaikan satu sesi agar laporan muncul di sini.",
                style = MaterialTheme.typography.bodyLarge.copy(
                    fontWeight = FontWeight.SemiBold,
                    lineHeight = 25.sp
                ),
                color = Color(0xFF00716F)
            )

            report?.let {
                Row(
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    MiniBadge(
                        title = "Huruf",
                        value = it.letterLearned,
                        modifier = Modifier.weight(1f)
                    )

                    MiniBadge(
                        title = "Suara",
                        value = it.voiceScore,
                        modifier = Modifier.weight(1f)
                    )

                    MiniBadge(
                        title = "Tracing",
                        value = "${it.tracingScore}%",
                        modifier = Modifier.weight(1f)
                    )
                }
            }
        }
    }
}

@Composable
private fun ReportMetricCard(
    title: String,
    value: String,
    subtitle: String,
    backgroundColor: Color,
    accentColor: Color,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .clip(RoundedCornerShape(24.dp))
            .background(backgroundColor)
            .padding(18.dp)
    ) {
        Column(
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Text(
                text = title,
                style = MaterialTheme.typography.labelLarge.copy(
                    fontWeight = FontWeight.Bold
                ),
                color = accentColor
            )

            Text(
                text = value,
                style = MaterialTheme.typography.headlineSmall.copy(
                    fontWeight = FontWeight.Black
                ),
                color = Color(0xFF24211D)
            )

            Text(
                text = subtitle,
                style = MaterialTheme.typography.bodySmall,
                color = Color(0xFF6F6654)
            )
        }
    }
}

@Composable
private fun FocusLettersCard() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(30.dp))
            .background(Color(0xFFEFE3CB))
            .padding(22.dp)
    ) {
        Column(
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            SectionTitle(
                title = "Huruf yang Perlu Diperhatikan",
                subtitle = "Bantu anak membandingkan huruf yang mirip."
            )

            SimilarLetterRow(
                left = "\u0628\u064E",
                right = "\u062A\u064E",
                label = "Ba dan Ta",
                note = "Fokus pada posisi titik: Ba di bawah, Ta di atas."
            )

            SimilarLetterRow(
                left = "\u062C\u064E",
                right = "\u062E\u064E",
                label = "Ja dan Kha",
                note = "Perhatikan titik bawah dan titik atas."
            )
        }
    }
}

@Composable
private fun SimilarLetterRow(
    left: String,
    right: String,
    label: String,
    note: String
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(22.dp))
            .background(Color.White.copy(alpha = 0.72f))
            .padding(14.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Row(
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            LetterMiniBox(text = left)
            LetterMiniBox(text = right)
        }

        Spacer(modifier = Modifier.width(14.dp))

        Column(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(3.dp)
        ) {
            Text(
                text = label,
                style = MaterialTheme.typography.titleMedium.copy(
                    fontWeight = FontWeight.Black
                ),
                color = Color(0xFF24211D)
            )

            Text(
                text = note,
                style = MaterialTheme.typography.bodySmall.copy(
                    lineHeight = 18.sp
                ),
                color = Color(0xFF6F6654)
            )
        }
    }
}

@Composable
private fun ParentRecommendationCard(report: SessionReport?) {
    val severity = report?.severity ?: SeverityLevel.MODERATE
    val progress = when (severity) {
        SeverityLevel.MILD -> 0.82f
        SeverityLevel.MODERATE -> 0.58f
        SeverityLevel.SEVERE -> 0.36f
    }

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(30.dp))
            .background(Color(0xFFFFF1C8))
            .padding(22.dp)
    ) {
        Column(
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            SectionTitle(
                title = "Rekomendasi Pendamping",
                subtitle = "Latihan kecil yang bisa dilakukan di rumah."
            )

            Text(
                text = "Latih huruf bertitik selama 5 menit. Mulai dari membandingkan Ba dan Ta, lalu minta anak menunjuk posisi titiknya.",
                style = MaterialTheme.typography.bodyLarge.copy(
                    fontWeight = FontWeight.SemiBold,
                    lineHeight = 25.sp
                ),
                color = Color(0xFF6D5E00)
            )

            Column(
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text(
                    text = "Kesiapan lanjut materi",
                    style = MaterialTheme.typography.labelLarge.copy(
                        fontWeight = FontWeight.Black
                    ),
                    color = Color(0xFF24211D)
                )

                LinearProgressIndicator(
                    progress = { progress },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(12.dp)
                        .clip(RoundedCornerShape(999.dp)),
                    color = Color(0xFF5FBC7A),
                    trackColor = Color.White.copy(alpha = 0.72f)
                )
            }
        }
    }
}

@Composable
private fun SessionBreakdownCard(reports: List<SessionReport>) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(30.dp))
            .background(Color(0xFFFFFDF7))
            .border(
                width = 1.dp,
                color = Color(0xFFB8AA8F).copy(alpha = 0.26f),
                shape = RoundedCornerShape(30.dp)
            )
            .padding(22.dp)
    ) {
        Column(
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            SectionTitle(
                title = "Detail Sesi",
                subtitle = "Ringkasan skor latihan yang tercatat."
            )

            reports.forEach { report ->
                ReportSessionRow(report = report)
            }
        }
    }
}

@Composable
private fun ReportSessionRow(report: SessionReport) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(20.dp))
            .background(Color(0xFFEFE3CB).copy(alpha = 0.62f))
            .padding(14.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        LetterMiniBox(text = report.letterLearned.take(1))

        Spacer(modifier = Modifier.width(12.dp))

        Column(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(2.dp)
        ) {
            Text(
                text = "Huruf ${report.letterLearned}",
                style = MaterialTheme.typography.titleMedium.copy(
                    fontWeight = FontWeight.Black
                ),
                color = Color(0xFF24211D)
            )

            Text(
                text = "Suara ${report.voiceScore} \u2022 Tracing ${report.tracingScore}%",
                style = MaterialTheme.typography.bodySmall.copy(
                    fontWeight = FontWeight.Bold
                ),
                color = Color(0xFF6F6654)
            )
        }

        SeverityPill(severity = report.severity)
    }
}

@Composable
private fun LetterMiniBox(text: String) {
    Box(
        modifier = Modifier
            .size(46.dp)
            .clip(RoundedCornerShape(15.dp))
            .background(Color(0xFFDDF5F1)),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = text,
            fontSize = 24.sp,
            fontWeight = FontWeight.Black,
            color = Color(0xFF00716F),
            modifier = Modifier.padding(bottom = 3.dp)
        )
    }
}

@Composable
private fun MiniBadge(
    title: String,
    value: String,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .clip(RoundedCornerShape(18.dp))
            .background(Color.White.copy(alpha = 0.74f))
            .padding(horizontal = 10.dp, vertical = 10.dp)
    ) {
        Column(
            verticalArrangement = Arrangement.spacedBy(2.dp)
        ) {
            Text(
                text = title,
                style = MaterialTheme.typography.labelSmall.copy(
                    fontWeight = FontWeight.Bold
                ),
                color = Color(0xFF6F6654)
            )

            Text(
                text = value,
                style = MaterialTheme.typography.bodyMedium.copy(
                    fontWeight = FontWeight.Black
                ),
                color = Color(0xFF24211D)
            )
        }
    }
}

@Composable
private fun SeverityPill(severity: SeverityLevel) {
    val color = when (severity) {
        SeverityLevel.MILD -> Color(0xFF5FBC7A)
        SeverityLevel.MODERATE -> Color(0xFFC8922E)
        SeverityLevel.SEVERE -> Color(0xFFD66A5B)
    }

    val text = when (severity) {
        SeverityLevel.MILD -> "Nyaman"
        SeverityLevel.MODERATE -> "Latihan"
        SeverityLevel.SEVERE -> "Fokus"
    }

    Box(
        modifier = Modifier
            .clip(RoundedCornerShape(999.dp))
            .background(color.copy(alpha = 0.16f))
            .padding(horizontal = 9.dp, vertical = 6.dp)
    ) {
        Text(
            text = text,
            style = MaterialTheme.typography.labelSmall.copy(
                fontWeight = FontWeight.Black
            ),
            color = color
        )
    }
}

@Composable
private fun BackButton(onClick: () -> Unit) {
    Box(
        modifier = Modifier
            .size(46.dp)
            .clip(RoundedCornerShape(16.dp))
            .background(Color.White.copy(alpha = 0.82f))
            .clickable(onClick = onClick),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = "\u2190",
            style = MaterialTheme.typography.titleLarge.copy(
                fontWeight = FontWeight.Black
            ),
            color = Color(0xFF24211D)
        )
    }
}

@Composable
private fun SectionTitle(
    title: String,
    subtitle: String
) {
    Column(
        verticalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        Text(
            text = title,
            style = MaterialTheme.typography.titleLarge.copy(
                fontWeight = FontWeight.Black
            ),
            color = Color(0xFF24211D)
        )

        Text(
            text = subtitle,
            style = MaterialTheme.typography.bodyMedium,
            color = Color(0xFF6F6654),
            lineHeight = 22.sp
        )
    }
}

@Composable
private fun PlayfulSurface(
    backgroundColor: Color,
    shadowColor: Color,
    content: @Composable () -> Unit
) {
    Box(
        modifier = Modifier.fillMaxWidth()
    ) {
        Box(
            modifier = Modifier
                .matchParentSize()
                .padding(top = 7.dp)
                .background(shadowColor, RoundedCornerShape(28.dp))
        )

        Box(
            modifier = Modifier
                .padding(bottom = 7.dp)
                .clip(RoundedCornerShape(28.dp))
                .background(backgroundColor)
        ) {
            content()
        }
    }
}
