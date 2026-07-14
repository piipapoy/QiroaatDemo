package com.qiroaat.app.feature.doa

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
import com.qiroaat.app.core.theme.QiroaatColors

private data class DoaItem(
    val title: String,
    val moment: String,
    val arabic: String,
    val latin: String,
    val translation: String,
    val accentColor: Color,
    val shadowColor: Color
)

private val doaList = listOf(
    DoaItem(
        title = "Sebelum Belajar",
        moment = "Dibaca saat mau mulai belajar",
        arabic = "رَبِّ زِدْنِي عِلْمًا",
        latin = "Rabbi zidnii \u2018ilmaa",
        translation = "Ya Tuhanku, tambahkanlah ilmu kepadaku.",
        accentColor = Color(0xFFFFE45E),
        shadowColor = Color(0xFFC8922E)
    ),
    DoaItem(
        title = "Sesudah Belajar",
        moment = "Dibaca setelah selesai belajar",
        arabic = "اللّٰهُمَّ انْفَعْنِي بِمَا عَلَّمْتَنِي",
        latin = "Allahumma infa\u2018nii bimaa \u2018allamtanii",
        translation = "Ya Allah, berilah manfaat dari ilmu yang Engkau ajarkan kepadaku.",
        accentColor = Color(0xFFDDF5F1),
        shadowColor = Color(0xFF9ED8D1)
    ),
    DoaItem(
        title = "Untuk Orang Tua",
        moment = "Dibaca untuk ayah dan ibu",
        arabic = "رَبِّ ارْحَمْهُمَا كَمَا رَبَّيَانِي صَغِيرًا",
        latin = "Rabbirhamhumaa kamaa rabbayaanii shagiiraa",
        translation = "Ya Tuhanku, sayangilah keduanya seperti mereka menyayangiku waktu kecil.",
        accentColor = Color(0xFFEFE3CB),
        shadowColor = Color(0xFFC4B69E)
    )
)

@Composable
fun DoaScreen(
    onBack: () -> Unit,
    navController: NavController
) {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(QiroaatColors.paper)
            .windowInsetsPadding(WindowInsets.navigationBars),
        contentPadding = PaddingValues(horizontal = 20.dp, vertical = 24.dp),
        verticalArrangement = Arrangement.spacedBy(22.dp)
    ) {
        item {
            DoaHeader(onBack = onBack)
        }

        item {
            CalmReminderCard()
        }

        items(doaList.size) { index ->
            DoaCard(
                doa = doaList[index],
                number = index + 1
            )
        }

        item {
            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}

@Composable
private fun DoaHeader(onBack: () -> Unit) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(34.dp))
            .background(Color(0xFFDDF5F1))
            .padding(22.dp)
    ) {
        Column(
            verticalArrangement = Arrangement.spacedBy(18.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                BackButton(onClick = onBack)

                Spacer(modifier = Modifier.width(14.dp))

                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "Doa Harian",
                        style = MaterialTheme.typography.headlineMedium.copy(
                            fontWeight = FontWeight.Black
                        ),
                        color = Color(0xFF24211D)
                    )

                    Text(
                        text = "Bacaan pendek untuk menemani belajar.",
                        style = MaterialTheme.typography.bodyLarge,
                        color = Color(0xFF00716F),
                        lineHeight = 24.sp
                    )
                }

                Box(
                    modifier = Modifier.size(84.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Box(
                        modifier = Modifier
                            .size(70.dp)
                            .background(Color(0xFFBFEAE4), CircleShape)
                    )

                    Image(
                        painter = painterResource(id = R.drawable.mascot_dua),
                        contentDescription = "Maskot doa",
                        modifier = Modifier.size(88.dp),
                        contentScale = ContentScale.Fit
                    )
                }
            }
        }
    }
}

@Composable
private fun CalmReminderCard() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(28.dp))
            .background(Color(0xFFFFF1C8))
            .padding(20.dp)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(52.dp)
                    .clip(RoundedCornerShape(16.dp))
                    .background(Color(0xFFFFE45E)),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "\u062F",
                    fontSize = 28.sp,
                    fontWeight = FontWeight.Black,
                    color = Color(0xFF24211D)
                )
            }

            Spacer(modifier = Modifier.width(14.dp))

            Text(
                text = "Baca pelan-pelan. Tidak perlu terburu-buru, yang penting anak merasa tenang dan nyaman.",
                style = MaterialTheme.typography.bodyMedium.copy(
                    fontWeight = FontWeight.Bold,
                    lineHeight = 22.sp
                ),
                color = Color(0xFF6D5E00),
                modifier = Modifier.weight(1f)
            )
        }
    }
}

@Composable
private fun DoaCard(
    doa: DoaItem,
    number: Int
) {
    PlayfulSurface(
        backgroundColor = doa.accentColor,
        shadowColor = doa.shadowColor
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .size(42.dp)
                        .clip(CircleShape)
                        .background(Color.White.copy(alpha = 0.78f)),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = number.toString(),
                        style = MaterialTheme.typography.titleMedium.copy(
                            fontWeight = FontWeight.Black
                        ),
                        color = Color(0xFF24211D)
                    )
                }

                Spacer(modifier = Modifier.width(12.dp))

                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = doa.title,
                        style = MaterialTheme.typography.titleLarge.copy(
                            fontWeight = FontWeight.Black
                        ),
                        color = Color(0xFF24211D)
                    )

                    Text(
                        text = doa.moment,
                        style = MaterialTheme.typography.bodyMedium.copy(
                            fontWeight = FontWeight.Bold
                        ),
                        color = Color(0xFF6F6654)
                    )
                }
            }

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(24.dp))
                    .background(Color.White.copy(alpha = 0.86f))
                    .padding(horizontal = 18.dp, vertical = 22.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = doa.arabic,
                    fontSize = 34.sp,
                    lineHeight = 48.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF24211D),
                    textAlign = TextAlign.Center,
                    modifier = Modifier.fillMaxWidth()
                )
            }

            Column(
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text(
                    text = doa.latin,
                    style = MaterialTheme.typography.titleMedium.copy(
                        fontWeight = FontWeight.Black
                    ),
                    color = Color(0xFF00716F),
                    textAlign = TextAlign.Center,
                    modifier = Modifier.fillMaxWidth()
                )

                Text(
                    text = doa.translation,
                    style = MaterialTheme.typography.bodyMedium.copy(
                        lineHeight = 22.sp
                    ),
                    color = Color(0xFF6F6654),
                    textAlign = TextAlign.Center,
                    modifier = Modifier.fillMaxWidth()
                )
            }
        }
    }
}

@Composable
private fun BackButton(onClick: () -> Unit) {
    Box(
        modifier = Modifier
            .size(46.dp)
            .clip(RoundedCornerShape(16.dp))
            .background(Color.White.copy(alpha = 0.82f))
            .clickable(onClick = onClick),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = "\u2190",
            style = MaterialTheme.typography.titleLarge.copy(
                fontWeight = FontWeight.Black
            ),
            color = Color(0xFF24211D)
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
