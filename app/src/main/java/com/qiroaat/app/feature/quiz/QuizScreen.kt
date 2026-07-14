package com.qiroaat.app.feature.quiz

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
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
fun QuizScreen(
    letterId: Int,
    onComplete: () -> Unit,
    onBack: () -> Unit
) {
    val letter = DummyLetters.getLetter(letterId)
    var selectedAnswer by remember(letterId) { mutableStateOf<Int?>(null) }
    var isCorrect by remember(letterId) { mutableStateOf<Boolean?>(null) }
    val scrollState = rememberScrollState()

    val options = remember(letterId) {
        val comparison = DummyLetters.getComparisonLetter(letterId)
        val fillers = DummyLetters.letters
            .filter { it.id != letter.id && it.id != comparison?.id }
            .take(2)

        (listOfNotNull(letter, comparison) + fillers)
            .distinctBy { it.id }
            .take(3)
            .shuffled()
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(QiroaatColors.paper)
            .windowInsetsPadding(WindowInsets.navigationBars)
    ) {
        QiroaatTopBar(title = "Uji Ingatan", onBackClick = onBack)

        Column(
            modifier = Modifier
                .weight(1f)
                .verticalScroll(scrollState)
                .padding(horizontal = 24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(28.dp))

            Text(
                text = "Manakah huruf ${letter.latinName}?",
                style = MaterialTheme.typography.headlineMedium.copy(
                    fontWeight = FontWeight.Bold
                ),
                color = QiroaatColors.ink,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(10.dp))

            Text(
                text = "Pilih bentuk huruf yang sesuai.",
                style = MaterialTheme.typography.bodyLarge,
                color = QiroaatColors.primaryDark,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(28.dp))

            Column(
                verticalArrangement = Arrangement.spacedBy(16.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                options.forEach { option ->
                    val isSelected = selectedAnswer == option.id
                    val bgColor = when {
                        isCorrect == true && isSelected -> Color(0xFFEAF8EF)
                        isCorrect == false && isSelected -> QiroaatColors.errorSoft
                        else -> QiroaatColors.surface
                    }
                    val borderColor = when {
                        isCorrect == true && isSelected -> QiroaatColors.successGreen
                        isCorrect == false && isSelected -> QiroaatColors.errorRed
                        else -> QiroaatColors.outline.copy(alpha = 0.22f)
                    }

                    QiroaatCard(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(18.dp))
                            .clickable(enabled = selectedAnswer == null) {
                                selectedAnswer = option.id
                                isCorrect = option.id == letterId
                            },
                        backgroundColor = bgColor,
                        borderColor = borderColor
                    ) {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 22.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = option.arabic,
                                fontSize = 62.sp,
                                lineHeight = 70.sp,
                                fontWeight = FontWeight.Bold,
                                color = QiroaatColors.ink
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(26.dp))

            Box(
                modifier = Modifier.height(76.dp).fillMaxWidth(),
                contentAlignment = Alignment.Center
            ) {
                when (isCorrect) {
                    true -> Text(
                        text = "Jawaban tepat",
                        style = MaterialTheme.typography.titleLarge.copy(
                            fontWeight = FontWeight.Bold
                        ),
                        color = QiroaatColors.secondaryDark,
                        textAlign = TextAlign.Center
                    )
                    false -> Text(
                        text = "Kurang tepat. Coba lagi.",
                        style = MaterialTheme.typography.titleLarge.copy(
                            fontWeight = FontWeight.Bold
                        ),
                        color = QiroaatColors.errorRed,
                        textAlign = TextAlign.Center
                    )
                    null -> Text(
                        text = "Tap salah satu kartu huruf.",
                        style = MaterialTheme.typography.bodyLarge,
                        color = QiroaatColors.outline,
                        textAlign = TextAlign.Center
                    )
                }
            }
        }

        if (selectedAnswer != null && isCorrect == true) {
            QiroaatButton(
                text = "Akhiri Sesi",
                onClick = onComplete,
                backgroundColor = QiroaatColors.successGreen,
                modifier = Modifier.padding(horizontal = 24.dp, vertical = 24.dp)
            )
        } else if (selectedAnswer != null && isCorrect == false) {
            QiroaatButton(
                text = "Ulangi",
                onClick = {
                    selectedAnswer = null
                    isCorrect = null
                },
                modifier = Modifier.padding(horizontal = 24.dp, vertical = 24.dp)
            )
        } else {
            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}
