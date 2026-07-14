package com.qiroaat.app.feature.assessment

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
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
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.qiroaat.app.core.audio.QiroaatAudio
import com.qiroaat.app.core.audio.rememberQiroaatSpeechPlayer
import com.qiroaat.app.core.components.QiroaatButton
import com.qiroaat.app.core.components.QiroaatCard
import com.qiroaat.app.core.components.QiroaatTopBar
import com.qiroaat.app.core.theme.QiroaatColors
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

private data class AssessmentGroup(
    val options: List<String>,
    val target: String,
    val focus: String
)

private val assessmentGroups = listOf(
    AssessmentGroup(
        options = listOf("بَ", "تَ", "ثَ"),
        target = "بَ",
        focus = "Membedakan posisi dan jumlah titik"
    ),
    AssessmentGroup(
        options = listOf("جَ", "حَ", "خَ"),
        target = "جَ",
        focus = "Membedakan huruf dengan titik dan tanpa titik"
    )
)

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun AssessmentChoiceScreen(
    groupIndex: Int = 1,
    onNext: () -> Unit,
    onBack: () -> Unit
) {
    val safeIndex = groupIndex.coerceIn(1, assessmentGroups.size)
    val group = assessmentGroups[safeIndex - 1]
    val totalGroups = assessmentGroups.size

    var hasPlayedSound by remember(safeIndex) { mutableStateOf(false) }
    var isPlayingSound by remember(safeIndex) { mutableStateOf(false) }
    var selectedLetter by remember(safeIndex) { mutableStateOf<String?>(null) }
    val isCorrect = selectedLetter == group.target
    val scrollState = rememberScrollState()
    val playSpeech = rememberQiroaatSpeechPlayer()
    val scope = rememberCoroutineScope()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(QiroaatColors.paper)
            .windowInsetsPadding(WindowInsets.navigationBars)
    ) {
        QiroaatTopBar(
            title = "Cek Awal - Pilih Huruf",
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

            GroupProgressBadge(
                text = "Kelompok $safeIndex dari $totalGroups"
            )

            Spacer(modifier = Modifier.height(22.dp))

            Text(
                text = "Dengar & pilih",
                style = MaterialTheme.typography.headlineMedium.copy(
                    fontWeight = FontWeight.ExtraBold
                ),
                color = QiroaatColors.ink,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(10.dp))

            Text(
                text = "Dengarkan suara, lalu pilih huruf yang sama. Tidak ada label latin agar hasilnya lebih alami.",
                style = MaterialTheme.typography.bodyLarge,
                color = QiroaatColors.primaryDark,
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(horizontal = 8.dp)
            )

            Spacer(modifier = Modifier.height(24.dp))

            QiroaatCard(
                backgroundColor = Color(0xFFEAF8F7),
                contentPadding = PaddingValues(20.dp)
            ) {
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Text(
                        text = "Fokus cek awal",
                        style = MaterialTheme.typography.titleMedium.copy(
                            fontWeight = FontWeight.Bold
                        ),
                        color = QiroaatColors.ink
                    )

                    Text(
                        text = group.focus,
                        style = MaterialTheme.typography.bodyMedium.copy(
                            lineHeight = 20.sp
                        ),
                        color = QiroaatColors.secondaryDark,
                        textAlign = TextAlign.Center
                    )
                }
            }

            Spacer(modifier = Modifier.height(22.dp))

            QiroaatButton(
                text = when {
                    isPlayingSound -> "Sedang Memutar..."
                    hasPlayedSound -> "Putar Ulang Suara"
                    else -> "Putar Suara"
                },
                onClick = {
                    scope.launch {
                        isPlayingSound = true
                        QiroaatAudio.letterSpeechText(group.target)?.let(playSpeech)
                        hasPlayedSound = true
                        delay(900)
                        isPlayingSound = false
                    }
                },
                backgroundColor = if (hasPlayedSound) QiroaatColors.successGreen else QiroaatColors.secondaryBlue,
                enabled = !isPlayingSound
            )

            Spacer(modifier = Modifier.height(24.dp))

            QiroaatCard(
                backgroundColor = QiroaatColors.surface,
                contentPadding = PaddingValues(20.dp)
            ) {
                Column(
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    Text(
                        text = "Pilih salah satu huruf",
                        style = MaterialTheme.typography.titleMedium.copy(
                            fontWeight = FontWeight.Bold
                        ),
                        color = QiroaatColors.ink
                    )

                    FlowRow(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        group.options.forEach { letter ->
                            LetterOption(
                                letter = letter,
                                isSelected = selectedLetter == letter,
                                isCorrect = isCorrect && selectedLetter == letter,
                                onClick = {
                                    if (hasPlayedSound) selectedLetter = letter
                                }
                            )
                        }
                    }

                    Text(
                        text = when {
                            !hasPlayedSound -> "Putar suara terlebih dahulu."
                            selectedLetter == null -> "Perhatikan titik dan bentuk huruf sebelum memilih."
                            isCorrect -> "Pilihan cukup baik. Lanjut ke latihan suara."
                            else -> "Belum tepat. Coba perhatikan posisi titiknya."
                        },
                        style = MaterialTheme.typography.bodyMedium.copy(
                            lineHeight = 20.sp
                        ),
                        color = when {
                            selectedLetter == null -> QiroaatColors.outline
                            isCorrect -> QiroaatColors.secondaryDark
                            else -> QiroaatColors.errorRed
                        },
                        textAlign = TextAlign.Center,
                        modifier = Modifier.fillMaxWidth()
                    )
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
            QiroaatButton(
                text = "Lanjut ke Suara",
                onClick = onNext,
                enabled = isCorrect
            )
        }
    }
}

@Composable
private fun GroupProgressBadge(text: String) {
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
private fun LetterOption(
    letter: String,
    isSelected: Boolean,
    isCorrect: Boolean,
    onClick: () -> Unit
) {
    val shape = RoundedCornerShape(22.dp)
    val backgroundColor = when {
        isCorrect -> QiroaatColors.successGreen.copy(alpha = 0.75f)
        isSelected -> QiroaatColors.primaryYellow.copy(alpha = 0.55f)
        else -> QiroaatColors.surfaceAlt
    }

    Box(
        modifier = Modifier
            .size(width = 92.dp, height = 92.dp)
            .background(backgroundColor, shape)
            .border(
                width = if (isSelected) 2.dp else 1.dp,
                color = if (isSelected) QiroaatColors.ink else QiroaatColors.outline.copy(alpha = 0.25f),
                shape = shape
            )
            .clickable(
                interactionSource = remember { MutableInteractionSource() },
                indication = null,
                onClick = onClick
            ),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = letter,
            fontSize = 48.sp,
            lineHeight = 56.sp,
            fontWeight = FontWeight.Bold,
            color = QiroaatColors.ink,
            textAlign = TextAlign.Center
        )
    }
}
