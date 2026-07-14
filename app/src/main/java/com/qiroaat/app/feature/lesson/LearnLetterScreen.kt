package com.qiroaat.app.feature.lesson

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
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
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.qiroaat.app.R
import com.qiroaat.app.core.audio.QiroaatAudio
import com.qiroaat.app.core.audio.rememberQiroaatSpeechPlayer
import com.qiroaat.app.core.components.QiroaatButton
import com.qiroaat.app.core.model.DotPosition
import com.qiroaat.app.core.theme.QiroaatColors
import com.qiroaat.app.data.dummy.DummyLetters
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

@Composable
fun LearnLetterScreen(
    letterId: Int,
    onNext: () -> Unit,
    onBack: () -> Unit
) {
    val letter = DummyLetters.getLetter(letterId)
    val scrollState = rememberScrollState()
    val playSpeech = rememberQiroaatSpeechPlayer()
    val scope = rememberCoroutineScope()
    var hasPlayedSound by remember(letterId) { mutableStateOf(false) }
    var isPlayingSound by remember(letterId) { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(QiroaatColors.paper)
            .windowInsetsPadding(WindowInsets.navigationBars)
    ) {
        LearnTopBar(
            title = "Kenali Huruf",
            step = "2/6 Bentuk & Titik",
            onBack = onBack
        )

        Column(
            modifier = Modifier
                .weight(1f)
                .verticalScroll(scrollState)
                .padding(horizontal = 20.dp),
            verticalArrangement = Arrangement.spacedBy(20.dp)
        ) {
            LetterFocusCard(
                arabic = letter.arabic,
                latinName = letter.latinName,
                description = letter.description
            )

            DotGuideCard(
                dotCount = letter.dotCount,
                dotPosition = letter.dotPosition
            )

            SoundPracticePreview(
                latinName = letter.latinName,
                hasPlayedSound = hasPlayedSound,
                isPlayingSound = isPlayingSound,
                onPlaySound = {
                    scope.launch {
                        isPlayingSound = true
                        QiroaatAudio.letterSpeechText(letterId)?.let(playSpeech)
                        hasPlayedSound = true
                        delay(900)
                        isPlayingSound = false
                    }
                }
            )

            Spacer(modifier = Modifier.height(2.dp))
        }

        PlayfulBottomButton(
            text = "Lanjut ke Perbandingan",
            onClick = onNext,
            modifier = Modifier.padding(horizontal = 20.dp, vertical = 20.dp)
        )
    }
}

@Composable
private fun LearnTopBar(
    title: String,
    step: String,
    onBack: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp, vertical = 18.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(46.dp)
                .clip(RoundedCornerShape(16.dp))
                .background(Color(0xFFEFE3CB))
                .clickable(onClick = onBack),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = "←",
                style = MaterialTheme.typography.titleLarge.copy(
                    fontWeight = FontWeight.Black
                ),
                color = Color(0xFF24211D)
            )
        }

        Spacer(modifier = Modifier.width(14.dp))

        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = title,
                style = MaterialTheme.typography.titleLarge.copy(
                    fontWeight = FontWeight.Black
                ),
                color = Color(0xFF24211D)
            )
            Text(
                text = step,
                style = MaterialTheme.typography.bodyMedium.copy(
                    fontWeight = FontWeight.Bold
                ),
                color = Color(0xFF00716F)
            )
        }
    }
}

@Composable
private fun LetterFocusCard(
    arabic: String,
    latinName: String,
    description: String
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(36.dp))
            .background(Color(0xFFFFF1C8))
            .padding(24.dp)
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(18.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Text(
                        text = "Lihat bentuknya",
                        style = MaterialTheme.typography.titleLarge.copy(
                            fontWeight = FontWeight.Black
                        ),
                        color = Color(0xFF24211D)
                    )

                    Text(
                        text = "Huruf $latinName dibaca perlahan dan jelas.",
                        style = MaterialTheme.typography.bodyLarge.copy(
                            lineHeight = 24.sp
                        ),
                        color = Color(0xFF6F6654)
                    )
                }

                Box(
                    modifier = Modifier.size(76.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Box(
                        modifier = Modifier
                            .size(62.dp)
                            .background(Color(0xFFDDF5F1), CircleShape)
                    )

                    Image(
                        painter = painterResource(id = R.drawable.mascot_thinking),
                        contentDescription = "Maskot Qiroaat",
                        modifier = Modifier.size(80.dp),
                        contentScale = ContentScale.Fit
                    )
                }
            }

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(34.dp))
                    .background(Color(0xFFFFE45E))
                    .padding(vertical = 34.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = arabic,
                    fontSize = 140.sp,
                    lineHeight = 150.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF24211D),
                    textAlign = TextAlign.Center,
                    modifier = Modifier.padding(bottom = 8.dp)
                )
            }

            Text(
                text = description,
                style = MaterialTheme.typography.titleMedium.copy(
                    fontWeight = FontWeight.Bold,
                    lineHeight = 24.sp
                ),
                color = Color(0xFF6D5E00),
                textAlign = TextAlign.Center
            )
        }
    }
}

@Composable
private fun DotGuideCard(
    dotCount: Int,
    dotPosition: DotPosition
) {
    val title = if (dotCount == 0) {
        "Tidak ada titik"
    } else {
        "$dotCount titik ${dotPosition.label}"
    }

    val clue = when {
        dotCount == 0 -> "Fokus pada bentuk utama hurufnya."
        dotPosition == DotPosition.BELOW -> "Kunci ingatan: titiknya ada di bawah badan huruf."
        dotPosition == DotPosition.ABOVE -> "Kunci ingatan: titiknya ada di atas badan huruf."
        else -> "Perhatikan titik di atas dan bawah huruf."
    }

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(30.dp))
            .background(Color(0xFFDDF5F1))
            .padding(22.dp)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {
            DotVisual(
                dotCount = dotCount,
                dotPosition = dotPosition
            )

            Spacer(modifier = Modifier.width(16.dp))

            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleLarge.copy(
                        fontWeight = FontWeight.Black
                    ),
                    color = Color(0xFF00716F)
                )

                Text(
                    text = clue,
                    style = MaterialTheme.typography.bodyMedium.copy(
                        fontWeight = FontWeight.Bold,
                        lineHeight = 21.sp
                    ),
                    color = Color(0xFF006D70)
                )
            }
        }
    }
}

@Composable
private fun DotVisual(
    dotCount: Int,
    dotPosition: DotPosition
) {
    Column(
        modifier = Modifier
            .size(width = 72.dp, height = 96.dp)
            .clip(RoundedCornerShape(22.dp))
            .background(Color.White.copy(alpha = 0.88f))
            .padding(10.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        if (dotPosition == DotPosition.ABOVE || dotPosition == DotPosition.ABOVE_AND_BELOW) {
            DotRow(dotCount)
        } else {
            Spacer(modifier = Modifier.height(18.dp))
        }

        Box(
            modifier = Modifier
                .size(width = 48.dp, height = 30.dp)
                .clip(RoundedCornerShape(16.dp))
                .background(Color(0xFFFFE45E))
        )

        if (dotPosition == DotPosition.BELOW || dotPosition == DotPosition.ABOVE_AND_BELOW) {
            DotRow(dotCount)
        } else {
            Spacer(modifier = Modifier.height(18.dp))
        }
    }
}

@Composable
private fun DotRow(count: Int) {
    Row(
        horizontalArrangement = Arrangement.spacedBy(4.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        repeat(count.coerceAtLeast(1)) {
            Box(
                modifier = Modifier
                    .size(8.dp)
                    .background(Color(0xFF24211D), CircleShape)
            )
        }
    }
}

@Composable
private fun SoundPracticePreview(
    latinName: String,
    hasPlayedSound: Boolean,
    isPlayingSound: Boolean,
    onPlaySound: () -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(28.dp))
            .background(Color(0xFFEFE3CB))
            .padding(20.dp)
    ) {
        Column(
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text(
                text = "Contoh suara",
                style = MaterialTheme.typography.titleMedium.copy(
                    fontWeight = FontWeight.Black
                ),
                color = Color(0xFF24211D)
            )

            Text(
                text = "Ucapkan \u201C$latinName\u201D dengan pelan. Nanti kita latihan suara di langkah berikutnya.",
                style = MaterialTheme.typography.bodyMedium.copy(
                    lineHeight = 22.sp
                ),
                color = Color(0xFF7E7465)
            )

            QiroaatButton(
                text = when {
                    isPlayingSound -> "Sedang Memutar..."
                    hasPlayedSound -> "Putar Ulang Suara"
                    else -> "Putar Contoh Suara"
                },
                onClick = onPlaySound,
                backgroundColor = if (hasPlayedSound) Color(0xFF86EFAC) else Color(0xFFDDF5F1),
                borderColor = Color(0xFF24211D),
                enabled = !isPlayingSound
            )
        }
    }
}

@Composable
private fun PlayfulBottomButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(64.dp)
            .clickable(onClick = onClick)
    ) {
        Box(
            modifier = Modifier
                .matchParentSize()
                .padding(top = 7.dp)
                .background(Color(0xFFC8922E), RoundedCornerShape(24.dp))
        )

        Box(
            modifier = Modifier
                .matchParentSize()
                .padding(bottom = 7.dp)
                .background(Color(0xFFFFE45E), RoundedCornerShape(24.dp)),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = text,
                style = MaterialTheme.typography.titleMedium.copy(
                    fontWeight = FontWeight.Black
                ),
                color = Color(0xFF24211D)
            )
        }
    }
}

private val DotPosition.label: String
    get() = when (this) {
        DotPosition.NONE -> ""
        DotPosition.ABOVE -> "di atas"
        DotPosition.BELOW -> "di bawah"
        DotPosition.ABOVE_AND_BELOW -> "di atas dan bawah"
    }
