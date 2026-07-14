package com.qiroaat.app.feature.assessment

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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.qiroaat.app.core.components.QiroaatButton
import com.qiroaat.app.core.components.QiroaatCard
import com.qiroaat.app.core.components.QiroaatTopBar
import com.qiroaat.app.core.theme.QiroaatColors
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

private data class SpeakingTarget(
    val arabic: String,
    val focus: String
)

private val speakingTargets = listOf(
    SpeakingTarget("بَ", "Kelompok huruf bertitik: بَ تَ ثَ"),
    SpeakingTarget("جَ", "Kelompok bentuk mirip: جَ حَ خَ")
)

@Composable
fun AssessmentSpeakingScreen(
    groupIndex: Int = 1,
    onNext: () -> Unit,
    onBack: () -> Unit
) {
    val safeIndex = groupIndex.coerceIn(1, speakingTargets.size)
    val target = speakingTargets[safeIndex - 1]
    val totalGroups = speakingTargets.size

    var state by remember(safeIndex) { mutableStateOf("idle") }
    val scope = rememberCoroutineScope()
    val scrollState = rememberScrollState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(QiroaatColors.paper)
            .windowInsetsPadding(WindowInsets.navigationBars)
    ) {
        QiroaatTopBar(
            title = "Cek Awal - Suara",
            onBackClick = onBack
        )

        Column(
            modifier = Modifier
                .weight(1f)
                .verticalScroll(scrollState)
                .padding(horizontal = 24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(34.dp))

            SpeakingProgressBadge(
                text = "Kelompok $safeIndex dari $totalGroups"
            )

            Spacer(modifier = Modifier.height(22.dp))

            Text(
                text = "Ucapkan huruf yang muncul",
                style = MaterialTheme.typography.headlineMedium.copy(
                    fontWeight = FontWeight.ExtraBold
                ),
                color = QiroaatColors.ink,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(10.dp))

            Text(
                text = "Tidak ada label latin. Qiroaat melihat apakah anak mengenali bunyi dari huruf Arabnya.",
                style = MaterialTheme.typography.bodyLarge,
                color = QiroaatColors.primaryDark,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(28.dp))

            QiroaatCard(
                backgroundColor = Color(0xFFEAF8F7),
                contentPadding = PaddingValues(26.dp)
            ) {
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Text(
                        text = target.arabic,
                        fontSize = 118.sp,
                        lineHeight = 130.sp,
                        fontWeight = FontWeight.Bold,
                        color = if (state == "success") QiroaatColors.secondaryDark else QiroaatColors.ink,
                        textAlign = TextAlign.Center
                    )

                    Text(
                        text = target.focus,
                        style = MaterialTheme.typography.bodyMedium,
                        color = QiroaatColors.primaryDark,
                        textAlign = TextAlign.Center
                    )
                }
            }

            Spacer(modifier = Modifier.height(22.dp))

            QiroaatCard(
                backgroundColor = QiroaatColors.surface,
                contentPadding = PaddingValues(20.dp)
            ) {
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    when (state) {
                        "idle" -> {
                            StatusDot(label = "Siap mendengar", active = false)
                            Text(
                                text = "Tekan tombol di bawah, lalu ucapkan huruf dengan pelan.",
                                style = MaterialTheme.typography.bodyMedium.copy(lineHeight = 20.sp),
                                color = QiroaatColors.outline,
                                textAlign = TextAlign.Center
                            )
                        }
                        "listening" -> {
                            StatusDot(label = "Sedang mendengar", active = true)
                            Text(
                                text = "Qiroaat sedang memproses suara Ananda.",
                                style = MaterialTheme.typography.bodyMedium.copy(lineHeight = 20.sp),
                                color = QiroaatColors.secondaryDark,
                                textAlign = TextAlign.Center
                            )
                        }
                        else -> {
                            StatusDot(label = "Pelafalan cukup baik", active = true)
                            Text(
                                text = "Bagus. Sekarang lanjut menelusuri bentuk huruf.",
                                style = MaterialTheme.typography.bodyMedium.copy(lineHeight = 20.sp),
                                color = QiroaatColors.outline,
                                textAlign = TextAlign.Center
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(32.dp))
        }

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 24.dp)
                .padding(bottom = 24.dp, top = 8.dp)
        ) {
            if (state == "success") {
                QiroaatButton(
                    text = "Lanjut ke Tracing",
                    onClick = onNext,
                    backgroundColor = QiroaatColors.successGreen
                )
            } else {
                QiroaatButton(
                    text = if (state == "idle") "Mulai Rekam Suara" else "Mendengarkan...",
                    onClick = {
                        state = "listening"
                        scope.launch {
                            delay(1200)
                            state = "success"
                        }
                    },
                    enabled = state != "listening"
                )
            }
        }
    }
}

@Composable
private fun SpeakingProgressBadge(text: String) {
    Box(
        modifier = Modifier
            .background(Color(0xFFEAF8F7), RoundedCornerShape(24.dp))
            .border(1.5.dp, QiroaatColors.secondaryDark.copy(alpha = 0.35f), RoundedCornerShape(24.dp))
            .padding(horizontal = 16.dp, vertical = 8.dp),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = text,
            style = MaterialTheme.typography.labelLarge.copy(
                fontWeight = FontWeight.Bold
            ),
            color = QiroaatColors.ink
        )
    }
}

@Composable
private fun StatusDot(
    label: String,
    active: Boolean
) {
    Row(
        horizontalArrangement = Arrangement.spacedBy(10.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(14.dp)
                .background(
                    color = if (active) QiroaatColors.successGreen else QiroaatColors.surfaceAlt,
                    shape = CircleShape
                )
                .border(1.5.dp, QiroaatColors.ink.copy(alpha = 0.25f), CircleShape)
        )

        Text(
            text = label,
            style = MaterialTheme.typography.titleSmall.copy(
                fontWeight = FontWeight.Bold
            ),
            color = QiroaatColors.ink
        )
    }
}
