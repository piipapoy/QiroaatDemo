package com.qiroaat.app.feature.lesson

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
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
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.rememberScrollState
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
import com.qiroaat.app.core.components.QiroaatTopBar
import com.qiroaat.app.core.theme.QiroaatColors
import com.qiroaat.app.data.dummy.DummyLetters

@Composable
fun LetterComparisonScreen(
    letterId: Int,
    comparisonId: Int,
    onNext: () -> Unit,
    onBack: () -> Unit
) {
    val letter = DummyLetters.getLetter(letterId)
    val comparison = DummyLetters.getLetter(comparisonId)
    val scrollState = rememberScrollState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(QiroaatColors.paper)
            .windowInsetsPadding(WindowInsets.navigationBars)
    ) {
        QiroaatTopBar(title = "Bandingkan", onBackClick = onBack)

        Column(
            modifier = Modifier
                .weight(1f)
                .verticalScroll(scrollState)
                .padding(horizontal = 24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(30.dp))

            Text(
                text = "Perhatikan Bedanya",
                style = MaterialTheme.typography.headlineMedium.copy(
                    fontWeight = FontWeight.Bold
                ),
                color = QiroaatColors.ink,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(10.dp))

            Text(
                text = "Huruf Hijaiyah bisa terlihat mirip. Fokuskan perhatian pada titik dan bentuknya.",
                style = MaterialTheme.typography.bodyLarge.copy(lineHeight = 24.sp),
                color = QiroaatColors.primaryDark,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(28.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                ComparisonCard(
                    arabic = letter.arabic,
                    label = letter.latinName,
                    description = letter.description,
                    active = true,
                    modifier = Modifier.weight(1f)
                )

                ComparisonCard(
                    arabic = comparison.arabic,
                    label = comparison.latinName,
                    description = comparison.description,
                    active = false,
                    modifier = Modifier.weight(1f)
                )
            }

            Spacer(modifier = Modifier.height(24.dp))

            QiroaatCard(
                modifier = Modifier.fillMaxWidth(),
                backgroundColor = Color(0xFFEAF8F7),
                contentPadding = PaddingValues(18.dp)
            ) {
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        text = "Aturan kecil",
                        style = MaterialTheme.typography.titleSmall.copy(
                            fontWeight = FontWeight.Bold
                        ),
                        color = QiroaatColors.ink
                    )

                    Text(
                        text = "${letter.description}, sedangkan ${comparison.description}.",
                        style = MaterialTheme.typography.bodyLarge.copy(
                            lineHeight = 24.sp
                        ),
                        color = QiroaatColors.secondaryDark,
                        textAlign = TextAlign.Center
                    )
                }
            }

            Spacer(modifier = Modifier.height(28.dp))
        }

        QiroaatButton(
            text = "Lanjut",
            onClick = onNext,
            modifier = Modifier.padding(horizontal = 24.dp, vertical = 24.dp)
        )
    }
}

@Composable
private fun ComparisonCard(
    arabic: String,
    label: String,
    description: String,
    active: Boolean,
    modifier: Modifier = Modifier
) {
    QiroaatCard(
        modifier = modifier,
        backgroundColor = if (active) Color(0xFFFFF3A6) else QiroaatColors.surface,
        borderColor = if (active) QiroaatColors.primaryYellow else QiroaatColors.outline.copy(alpha = 0.25f),
        contentPadding = PaddingValues(18.dp)
    ) {
        Column(
            modifier = Modifier.fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = arabic,
                fontSize = 72.sp,
                lineHeight = 84.sp,
                fontWeight = FontWeight.Bold,
                color = if (active) QiroaatColors.ink else QiroaatColors.outline,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = label,
                style = MaterialTheme.typography.titleMedium.copy(
                    fontWeight = FontWeight.Bold
                ),
                color = if (active) QiroaatColors.ink else QiroaatColors.outline,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(6.dp))

            Text(
                text = description,
                style = MaterialTheme.typography.bodySmall.copy(
                    lineHeight = 17.sp
                ),
                color = if (active) QiroaatColors.primaryDark else QiroaatColors.outline,
                textAlign = TextAlign.Center
            )
        }
    }
}
