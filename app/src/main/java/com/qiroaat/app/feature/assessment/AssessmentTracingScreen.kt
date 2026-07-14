package com.qiroaat.app.feature.assessment

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.qiroaat.app.core.components.QiroaatButton
import com.qiroaat.app.core.components.QiroaatCard
import com.qiroaat.app.core.components.QiroaatTracingCanvas
import com.qiroaat.app.core.components.QiroaatTopBar
import com.qiroaat.app.core.theme.QiroaatColors

private data class TracingTarget(
    val arabic: String,
    val focus: String
)

private val tracingTargets = listOf(
    TracingTarget("بَ", "Perhatikan satu titik di bawah"),
    TracingTarget("جَ", "Perhatikan titik di bawah lengkung")
)

@Composable
fun AssessmentTracingScreen(
    groupIndex: Int = 1,
    onNext: () -> Unit,
    onBack: () -> Unit
) {
    val safeIndex = groupIndex.coerceIn(1, tracingTargets.size)
    val target = tracingTargets[safeIndex - 1]
    val totalGroups = tracingTargets.size
    val isLastGroup = safeIndex == totalGroups
    val scrollState = rememberScrollState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(QiroaatColors.paper)
            .windowInsetsPadding(WindowInsets.navigationBars)
    ) {
        QiroaatTopBar(
            title = "Cek Awal - Tracing",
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

            TracingProgressBadge(
                text = "Kelompok $safeIndex dari $totalGroups"
            )

            Spacer(modifier = Modifier.height(22.dp))

            Text(
                text = "Telusuri bentuk huruf",
                style = MaterialTheme.typography.headlineMedium.copy(
                    fontWeight = FontWeight.ExtraBold
                ),
                color = QiroaatColors.ink,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(10.dp))

            Text(
                text = "Ikuti bayangan huruf tipis dengan jari. Di versi penuh, area ini akan membaca arah gerakan.",
                style = MaterialTheme.typography.bodyLarge,
                color = QiroaatColors.primaryDark,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(28.dp))

            QiroaatCard(
                backgroundColor = QiroaatColors.surface,
                contentPadding = PaddingValues(18.dp)
            ) {
                QiroaatTracingCanvas(
                    letter = target.arabic,
                    hint = target.focus
                )
            }

            Spacer(modifier = Modifier.height(18.dp))

            QiroaatCard(
                backgroundColor = Color(0xFFEAF8F7),
                contentPadding = PaddingValues(16.dp)
            ) {
                Text(
                    text = "Clue tracing dibuat tipis agar anak tetap tahu tugasnya, tetapi tidak diberi label latin.",
                    style = MaterialTheme.typography.bodyMedium.copy(lineHeight = 20.sp),
                    color = QiroaatColors.secondaryDark,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.fillMaxWidth()
                )
            }

            Spacer(modifier = Modifier.height(32.dp))
        }

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 24.dp)
                .padding(bottom = 24.dp, top = 8.dp)
        ) {
            QiroaatButton(
                text = if (isLastGroup) "Lihat Hasil Cek Awal" else "Lanjut ke Kelompok Berikutnya",
                onClick = onNext
            )
        }
    }
}

@Composable
private fun TracingProgressBadge(text: String) {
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
