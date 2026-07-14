package com.qiroaat.app.feature.history

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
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
fun HistoryScreen(
    onBack: () -> Unit,
    navController: NavController
) {
    val reports = DummyReports.getReports()
    val latestReport = DummyReports.getLatestReport()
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
            HistoryHeader(
                totalSessions = reports.size,
                latestLetter = latestReport?.letterLearned ?: "-"
            )
        }

        if (reports.isEmpty()) {
            item {
                EmptyHistoryCard()
            }
        } else {
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    HistoryStatCard(
                        title = "Sesi",
                        value = reports.size.toString(),
                        subtitle = "belajar",
                        backgroundColor = Color(0xFFDDF5F1),
                        accentColor = Color(0xFF00716F),
                        modifier = Modifier.weight(1f)
                    )

                    HistoryStatCard(
                        title = "Tracing",
                        value = "$averageTracing%",
                        subtitle = "rata-rata",
                        backgroundColor = Color(0xFFFFF1C8),
                        accentColor = Color(0xFF6D5E00),
                        modifier = Modifier.weight(1f)
                    )
                }
            }

            latestReport?.let { report ->
                item {
                    LatestSessionCard(report = report)
                }
            }

            item {
                PracticeFocusCard(report = latestReport)
            }

            item {
                Column(
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    SectionTitle(
                        title = "Timeline Sesi",
                        subtitle = "Urutan latihan yang sudah dilakukan."
                    )

                    reports.forEachIndexed { index, report ->
                        SessionTimelineCard(
                            report = report,
                            index = index,
                            isLatest = index == 0
                        )
                    }
                }
            }

            item {
                Spacer(modifier = Modifier.height(16.dp))
            }
        }
    }
}

@Composable
private fun HistoryHeader(
    totalSessions: Int,
    latestLetter: String
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(32.dp))
            .background(Color(0xFFFFF1C8))
            .padding(22.dp)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text(
                    text = "Riwayat Belajar",
                    style = MaterialTheme.typography.headlineMedium.copy(
                        fontWeight = FontWeight.ExtraBold
                    ),
                    color = Color(0xFF24211D)
                )

                Text(
                    text = if (totalSessions > 0) {
                        "Terakhir belajar huruf $latestLetter."
                    } else {
                        "Sesi belajar akan muncul di sini."
                    },
                    style = MaterialTheme.typography.bodyLarge,
                    color = Color(0xFF6F6654)
                )
            }

            Box(
                modifier = Modifier.size(86.dp),
                contentAlignment = Alignment.Center
            ) {
                Box(
                    modifier = Modifier
                        .size(72.dp)
                        .background(Color(0xFFDDF5F1), CircleShape)
                )

                Image(
                    painter = painterResource(id = R.drawable.mascot_idle),
                    contentDescription = "Maskot Qiroaat",
                    modifier = Modifier.size(88.dp),
                    contentScale = ContentScale.Fit
                )
            }
        }
    }
}

@Composable
private fun EmptyHistoryCard() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(32.dp))
            .background(Color(0xFFDDF5F1))
            .padding(28.dp),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Image(
                painter = painterResource(id = R.drawable.mascot_thinking),
                contentDescription = "Belum ada riwayat",
                modifier = Modifier.size(120.dp),
                contentScale = ContentScale.Fit
            )

            Text(
                text = "Belum ada sesi belajar",
                style = MaterialTheme.typography.titleLarge.copy(
                    fontWeight = FontWeight.ExtraBold
                ),
                color = Color(0xFF24211D),
                textAlign = TextAlign.Center
            )

            Text(
                text = "Setelah anak menyelesaikan latihan, ringkasannya akan tersimpan di sini.",
                style = MaterialTheme.typography.bodyMedium,
                color = Color(0xFF6F6654),
                textAlign = TextAlign.Center
            )
        }
    }
}

@Composable
private fun HistoryStatCard(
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
private fun LatestSessionCard(report: SessionReport) {
    PlayfulSurface(
        backgroundColor = Color(0xFFFFE45E),
        shadowColor = Color(0xFFC8922E)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(20.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            LetterBubble(
                text = report.letterLearned.take(1),
                backgroundColor = Color.White,
                textColor = Color(0xFF24211D)
            )

            Spacer(modifier = Modifier.size(16.dp))

            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Text(
                    text = "Sesi Terakhir",
                    style = MaterialTheme.typography.labelLarge.copy(
                        fontWeight = FontWeight.Bold
                    ),
                    color = Color(0xFF6D5E00)
                )

                Text(
                    text = "Huruf ${report.letterLearned}",
                    style = MaterialTheme.typography.titleLarge.copy(
                        fontWeight = FontWeight.Black
                    ),
                    color = Color(0xFF24211D)
                )

                Text(
                    text = "Tracing ${report.tracingScore}% • Suara ${report.voiceScore}",
                    style = MaterialTheme.typography.bodyMedium.copy(
                        fontWeight = FontWeight.Bold
                    ),
                    color = Color(0xFF6F6654)
                )
            }
        }
    }
}

@Composable
private fun PracticeFocusCard(report: SessionReport?) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(28.dp))
            .background(Color(0xFFDDF5F1))
            .padding(22.dp)
    ) {
        Column(
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            SectionTitle(
                title = "Perlu Diulang",
                subtitle = "Fokus kecil untuk sesi berikutnya."
            )

            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .size(52.dp)
                        .clip(RoundedCornerShape(16.dp))
                        .background(Color(0xFFBFEAE4)),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "بَ",
                        fontSize = 28.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF24211D),
                        modifier = Modifier.padding(bottom = 4.dp)
                    )
                }

                Spacer(modifier = Modifier.size(14.dp))

                Text(
                    text = report?.notes
                        ?: "Ulangi huruf yang bentuknya mirip agar anak lebih percaya diri.",
                    style = MaterialTheme.typography.bodyMedium.copy(
                        fontWeight = FontWeight.SemiBold,
                        lineHeight = 22.sp
                    ),
                    color = Color(0xFF00716F),
                    modifier = Modifier.weight(1f)
                )
            }
        }
    }
}

@Composable
private fun SessionTimelineCard(
    report: SessionReport,
    index: Int,
    isLatest: Boolean
) {
    val statusColor = severityColor(report.severity)
    val softBg = if (isLatest) Color(0xFFFFFDF7) else Color(0xFFF3EBD6)

    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.Top
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Box(
                modifier = Modifier
                    .size(34.dp)
                    .background(
                        if (isLatest) Color(0xFFFFE45E) else Color(0xFFDED3BE),
                        CircleShape
                    )
                    .border(
                        2.dp,
                        if (isLatest) Color(0xFFC8922E) else Color(0xFFC4B69E),
                        CircleShape
                    ),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = (index + 1).toString(),
                    style = MaterialTheme.typography.labelMedium.copy(
                        fontWeight = FontWeight.Black
                    ),
                    color = Color(0xFF24211D)
                )
            }

            if (!isLatest) {
                Spacer(modifier = Modifier.height(6.dp))
            }
        }

        Spacer(modifier = Modifier.size(12.dp))

        Box(
            modifier = Modifier
                .weight(1f)
                .clip(RoundedCornerShape(24.dp))
                .background(softBg)
                .border(
                    width = 1.dp,
                    color = Color(0xFFB8AA8F).copy(alpha = 0.28f),
                    shape = RoundedCornerShape(24.dp)
                )
                .padding(18.dp)
        ) {
            Column(
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    LetterBubble(
                        text = report.letterLearned.take(1),
                        backgroundColor = Color(0xFFDDF5F1),
                        textColor = Color(0xFF00716F),
                        size = 44
                    )

                    Spacer(modifier = Modifier.size(12.dp))

                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "Huruf ${report.letterLearned}",
                            style = MaterialTheme.typography.titleMedium.copy(
                                fontWeight = FontWeight.Black
                            ),
                            color = Color(0xFF24211D)
                        )

                        Text(
                            text = if (isLatest) "Sesi terbaru" else "Sesi sebelumnya",
                            style = MaterialTheme.typography.bodySmall.copy(
                                fontWeight = FontWeight.Bold
                            ),
                            color = Color(0xFF6F6654)
                        )
                    }

                    StatusPill(
                        text = severityLabel(report.severity),
                        color = statusColor
                    )
                }

                Row(
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    MiniScorePill(
                        title = "Suara",
                        value = report.voiceScore,
                        modifier = Modifier.weight(1f)
                    )

                    MiniScorePill(
                        title = "Tracing",
                        value = "${report.tracingScore}%",
                        modifier = Modifier.weight(1f)
                    )
                }

                Text(
                    text = report.notes,
                    style = MaterialTheme.typography.bodyMedium,
                    color = Color(0xFF6F6654),
                    lineHeight = 22.sp
                )
            }
        }
    }
}

@Composable
private fun LetterBubble(
    text: String,
    backgroundColor: Color,
    textColor: Color,
    size: Int = 58
) {
    Box(
        modifier = Modifier
            .size(size.dp)
            .clip(RoundedCornerShape(18.dp))
            .background(backgroundColor),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = text,
            style = MaterialTheme.typography.titleLarge.copy(
                fontWeight = FontWeight.Black
            ),
            color = textColor
        )
    }
}

@Composable
private fun MiniScorePill(
    title: String,
    value: String,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .clip(RoundedCornerShape(16.dp))
            .background(Color(0xFFF3EBD6))
            .padding(horizontal = 12.dp, vertical = 10.dp)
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
private fun StatusPill(
    text: String,
    color: Color
) {
    Box(
        modifier = Modifier
            .clip(RoundedCornerShape(999.dp))
            .background(color.copy(alpha = 0.18f))
            .padding(horizontal = 10.dp, vertical = 6.dp)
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
            color = Color(0xFF6F6654)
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

private fun severityColor(severity: SeverityLevel): Color {
    return when (severity) {
        SeverityLevel.MILD -> Color(0xFF5FBC7A)
        SeverityLevel.MODERATE -> Color(0xFFC8922E)
        SeverityLevel.SEVERE -> Color(0xFFD66A5B)
    }
}

private fun severityLabel(severity: SeverityLevel): String {
    return when (severity) {
        SeverityLevel.MILD -> "Nyaman"
        SeverityLevel.MODERATE -> "Butuh Latihan"
        SeverityLevel.SEVERE -> "Perlu Fokus"
    }
}
