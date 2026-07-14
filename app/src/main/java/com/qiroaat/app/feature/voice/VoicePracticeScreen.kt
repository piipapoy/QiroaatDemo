package com.qiroaat.app.feature.voice

import androidx.compose.foundation.background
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
import com.qiroaat.app.data.dummy.DummyLetters
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

@Composable
fun VoicePracticeScreen(
    letterId: Int,
    onNext: () -> Unit,
    onBack: () -> Unit
) {
    val letter = DummyLetters.getLetter(letterId)
    var state by remember(letterId) { mutableStateOf("idle") }
    val scope = rememberCoroutineScope()
    val scrollState = rememberScrollState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(QiroaatColors.paper)
            .windowInsetsPadding(WindowInsets.navigationBars)
    ) {
        QiroaatTopBar(title = "Latihan Suara", onBackClick = onBack)

        Column(
            modifier = Modifier
                .weight(1f)
                .verticalScroll(scrollState)
                .padding(horizontal = 24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(30.dp))

            Text(
                text = "Sebutkan huruf ini",
                style = MaterialTheme.typography.headlineMedium.copy(
                    fontWeight = FontWeight.Bold
                ),
                color = QiroaatColors.ink,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(28.dp))

            QiroaatCard(
                modifier = Modifier.fillMaxWidth(),
                backgroundColor = Color(0xFFFFF3A6),
                contentPadding = PaddingValues(40.dp)
            ) {
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = letter.arabic,
                        fontSize = 124.sp,
                        lineHeight = 136.sp,
                        fontWeight = FontWeight.Bold,
                        color = QiroaatColors.ink,
                        textAlign = TextAlign.Center
                    )
                }
            }

            Spacer(modifier = Modifier.height(28.dp))

            Box(
                modifier = Modifier.height(90.dp).fillMaxWidth(),
                contentAlignment = Alignment.Center
            ) {
                when (state) {
                    "idle" -> {
                        Text(
                            text = "Tekan tombol di bawah, lalu ucapkan huruf dengan pelan.",
                            style = MaterialTheme.typography.bodyLarge.copy(lineHeight = 24.sp),
                            color = QiroaatColors.outline,
                            textAlign = TextAlign.Center
                        )
                    }
                    "listening" -> {
                        Text(
                            text = "Sedang merekam suara...",
                            style = MaterialTheme.typography.titleMedium.copy(
                                fontWeight = FontWeight.Bold
                            ),
                            color = QiroaatColors.primaryDark,
                            textAlign = TextAlign.Center
                        )
                    }
                    else -> {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Text(
                                text = "Bagus sekali",
                                style = MaterialTheme.typography.titleLarge.copy(
                                    fontWeight = FontWeight.Bold
                                ),
                                color = QiroaatColors.secondaryDark
                            )

                            Text(
                                text = "Pelafalan ${letter.latinName} sudah jelas.",
                                style = MaterialTheme.typography.bodyMedium,
                                color = QiroaatColors.ink,
                                textAlign = TextAlign.Center
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(20.dp))
        }

        QiroaatButton(
            text = when (state) {
                "idle" -> "Mulai Merekam"
                "listening" -> "Memproses..."
                else -> "Lanjut"
            },
            backgroundColor = if (state == "success") QiroaatColors.successGreen else QiroaatColors.primaryYellow,
            enabled = state != "listening",
            onClick = {
                if (state == "idle") {
                    state = "listening"
                    scope.launch {
                        delay(1400)
                        state = "success"
                    }
                } else if (state == "success") {
                    onNext()
                }
            },
            modifier = Modifier.padding(horizontal = 24.dp, vertical = 24.dp)
        )
    }
}
