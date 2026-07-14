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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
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
import com.qiroaat.app.core.theme.QiroaatColors

@Composable
fun AssessmentResultScreen(onStartLearning: () -> Unit) {
    val scrollState = rememberScrollState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(QiroaatColors.paper)
            .windowInsetsPadding(WindowInsets.navigationBars)
    ) {
        Column(
            modifier = Modifier
                .weight(1f)
                .verticalScroll(scrollState)
                .padding(horizontal = 24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(42.dp))

            Text(
                text = "Hasil Cek Awal",
                style = MaterialTheme.typography.headlineMedium.copy(
                    fontWeight = FontWeight.ExtraBold
                ),
                color = QiroaatColors.ink,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(12.dp))

            Text(
                text = "Qiroaat sudah menyiapkan ritme belajar awal yang lebih nyaman untuk Ananda.",
                style = MaterialTheme.typography.bodyLarge,
                color = QiroaatColors.primaryDark,
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(horizontal = 8.dp)
            )

            Spacer(modifier = Modifier.height(28.dp))

            QiroaatCard(
                backgroundColor = Color(0xFFFFF3A6),
                contentPadding = PaddingValues(22.dp)
            ) {
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = "Profil Belajar Awal",
                        style = MaterialTheme.typography.titleMedium.copy(
                            fontWeight = FontWeight.Bold
                        ),
                        color = QiroaatColors.primaryDark
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    Text(
                        text = "Bertahap",
                        style = MaterialTheme.typography.headlineLarge.copy(
                            fontWeight = FontWeight.ExtraBold
                        ),
                        color = QiroaatColors.ink
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    Text(
                        text = "Ananda membutuhkan latihan bertahap pada huruf yang bentuknya mirip.",
                        style = MaterialTheme.typography.bodyMedium.copy(lineHeight = 20.sp),
                        color = QiroaatColors.primaryDark,
                        textAlign = TextAlign.Center
                    )
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            QiroaatCard(
                backgroundColor = QiroaatColors.surface,
                contentPadding = PaddingValues(20.dp)
            ) {
                Column(
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    Text(
                        text = "Ringkasan kelompok huruf mirip",
                        style = MaterialTheme.typography.titleLarge.copy(
                            fontWeight = FontWeight.ExtraBold
                        ),
                        color = QiroaatColors.ink
                    )

                    ResultRow("بَ تَ ثَ", "Kelompok titik", "Perlu latihan membedakan posisi dan jumlah titik")
                    ResultRow("جَ حَ خَ", "Kelompok bentuk", "Perlu latihan membedakan titik dan bentuk lengkung")
                    ResultRow("دَ ذَ", "Latihan berikutnya", "Disarankan setelah anak siap di sesi belajar")
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            QiroaatCard(
                backgroundColor = Color(0xFFEAF8F7),
                contentPadding = PaddingValues(20.dp)
            ) {
                Column(
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Text(
                        text = "Penyesuaian pembelajaran",
                        style = MaterialTheme.typography.titleMedium.copy(
                            fontWeight = FontWeight.Bold
                        ),
                        color = QiroaatColors.ink
                    )

                    AdaptationItem("Huruf ditampilkan lebih besar")
                    AdaptationItem("Pengulangan dibuat bertahap")
                    AdaptationItem("Latihan difokuskan pada huruf yang sering tertukar")
                    AdaptationItem("Warna dan getaran dipakai sebagai pengingat")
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
                text = "Mulai Belajar",
                onClick = onStartLearning
            )
        }
    }
}

@Composable
private fun ResultRow(
    arabic: String,
    latin: String,
    note: String
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(14.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        ArabicGroupPreview(arabic = arabic)

        Column(
            modifier = Modifier.weight(1f)
        ) {
            Text(
                text = latin,
                style = MaterialTheme.typography.titleMedium.copy(
                    fontWeight = FontWeight.Bold
                ),
                color = QiroaatColors.ink
            )

            Text(
                text = note,
                style = MaterialTheme.typography.bodyMedium.copy(lineHeight = 20.sp),
                color = QiroaatColors.outline
            )
        }
    }
}

@Composable
private fun ArabicGroupPreview(arabic: String) {
    val letters = arabic.split(" ").filter { it.isNotBlank() }

    Row(
        modifier = Modifier
            .width(92.dp)
            .height(56.dp)
            .background(QiroaatColors.surfaceAlt, RoundedCornerShape(16.dp))
            .border(1.dp, QiroaatColors.outline.copy(alpha = 0.18f), RoundedCornerShape(16.dp))
            .padding(horizontal = 8.dp),
        horizontalArrangement = Arrangement.Center,
        verticalAlignment = Alignment.CenterVertically
    ) {
        letters.forEachIndexed { index, letter ->
            Text(
                text = letter,
                fontSize = 23.sp,
                lineHeight = 30.sp,
                fontWeight = FontWeight.Bold,
                color = QiroaatColors.ink,
                textAlign = TextAlign.Center,
                maxLines = 1
            )

            if (index != letters.lastIndex) {
                Spacer(modifier = Modifier.width(4.dp))
            }
        }
    }
}

@Composable
private fun AdaptationItem(text: String) {
    Row(
        horizontalArrangement = Arrangement.spacedBy(10.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(10.dp)
                .background(QiroaatColors.successGreen, CircleShape)
                .border(1.dp, QiroaatColors.ink.copy(alpha = 0.2f), CircleShape)
        )

        Text(
            text = text,
            style = MaterialTheme.typography.bodyMedium.copy(lineHeight = 20.sp),
            color = QiroaatColors.secondaryDark
        )
    }
}
