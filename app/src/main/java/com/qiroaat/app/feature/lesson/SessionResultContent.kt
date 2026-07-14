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
import androidx.compose.material3.HorizontalDivider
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
import com.qiroaat.app.data.dummy.DummyLetters

@Composable
fun SessionResultContent(
    letterId: Int,
    onHome: () -> Unit
) {
    val letter = DummyLetters.getLetter(letterId)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(QiroaatColors.paper)
            .windowInsetsPadding(WindowInsets.navigationBars)
            .padding(horizontal = 24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(modifier = Modifier.height(44.dp))

        Text(
            text = "Sesi Selesai",
            style = MaterialTheme.typography.headlineLarge.copy(
                fontWeight = FontWeight.ExtraBold
            ),
            color = QiroaatColors.ink,
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(26.dp))

        QiroaatCard(
            modifier = Modifier.fillMaxWidth(),
            backgroundColor = Color(0xFFFFF3A6),
            borderColor = QiroaatColors.primaryYellow,
            contentPadding = PaddingValues(24.dp)
        ) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = "Materi hari ini",
                    style = MaterialTheme.typography.titleMedium,
                    color = QiroaatColors.primaryDark
                )

                Spacer(modifier = Modifier.height(14.dp))

                Text(
                    text = letter.arabic,
                    fontSize = 82.sp,
                    lineHeight = 90.sp,
                    fontWeight = FontWeight.Bold,
                    color = QiroaatColors.ink
                )

                Text(
                    text = letter.latinName,
                    style = MaterialTheme.typography.headlineMedium.copy(
                        fontWeight = FontWeight.Bold
                    ),
                    color = QiroaatColors.ink
                )
            }
        }

        Spacer(modifier = Modifier.height(22.dp))

        QiroaatCard(
            modifier = Modifier.fillMaxWidth(),
            backgroundColor = QiroaatColors.surface,
            contentPadding = PaddingValues(22.dp)
        ) {
            Column(
                verticalArrangement = Arrangement.spacedBy(15.dp)
            ) {
                ResultRow(label = "Pelafalan suara", value = "Sangat baik")
                HorizontalDivider(color = QiroaatColors.outline.copy(alpha = 0.1f))
                ResultRow(label = "Akurasi tracing", value = "88%")

                Spacer(modifier = Modifier.height(6.dp))

                Text(
                    text = "Catatan belajar",
                    style = MaterialTheme.typography.titleSmall.copy(
                        fontWeight = FontWeight.Bold
                    ),
                    color = QiroaatColors.outline
                )

                Text(
                    text = "Pengenalan titik mulai konsisten. Anak siap melanjutkan ke materi berikutnya.",
                    style = MaterialTheme.typography.bodyMedium.copy(
                        lineHeight = 22.sp
                    ),
                    color = QiroaatColors.ink
                )
            }
        }

        Spacer(modifier = Modifier.weight(1f))

        QiroaatButton(
            text = "Kembali ke Peta Belajar",
            onClick = onHome
        )

        Spacer(modifier = Modifier.height(24.dp))
    }
}

@Composable
private fun ResultRow(label: String, value: String) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.bodyLarge,
            color = QiroaatColors.ink
        )

        Text(
            text = value,
            style = MaterialTheme.typography.titleMedium.copy(
                fontWeight = FontWeight.Bold
            ),
            color = QiroaatColors.primaryDark
        )
    }
}
