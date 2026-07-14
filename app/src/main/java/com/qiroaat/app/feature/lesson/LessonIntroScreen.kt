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
import com.qiroaat.app.R
import com.qiroaat.app.core.theme.QiroaatColors
import com.qiroaat.app.data.dummy.DummyLetters

@Composable
fun LessonIntroScreen(
    letterId: Int,
    onStartLesson: () -> Unit,
    onBack: () -> Unit
) {
    val letter = DummyLetters.getLetter(letterId)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(QiroaatColors.paper)
            .windowInsetsPadding(WindowInsets.navigationBars)
    ) {
        LessonTopBar(
            title = "Sesi Belajar",
            step = "1/6 Persiapan",
            onBack = onBack
        )

        Column(
            modifier = Modifier
                .weight(1f)
                .padding(horizontal = 20.dp),
            verticalArrangement = Arrangement.spacedBy(20.dp)
        ) {
            LessonHeroCard(
                arabic = letter.arabic,
                latinName = letter.latinName,
                description = letter.description
            )

            LessonPlanCard()

            FocusReminderCard(
                text = when (letter.latinName) {
                    "Ba" -> "Ingat kunci Ba: satu titik di bawah."
                    "Ta" -> "Ingat kunci Ta: dua titik di atas."
                    "Tsa" -> "Ingat kunci Tsa: tiga titik di atas."
                    else -> "Perhatikan bentuk huruf dan posisi titiknya."
                }
            )
        }

        PlayfulBottomButton(
            text = "Mulai Belajar",
            onClick = onStartLesson,
            modifier = Modifier.padding(horizontal = 20.dp, vertical = 20.dp)
        )
    }
}

@Composable
private fun LessonTopBar(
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
private fun LessonHeroCard(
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
            verticalArrangement = Arrangement.spacedBy(22.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Text(
                        text = "Hari ini belajar",
                        style = MaterialTheme.typography.bodyLarge.copy(
                            fontWeight = FontWeight.Bold
                        ),
                        color = Color(0xFF6D5E00)
                    )

                    Text(
                        text = "Huruf $latinName",
                        style = MaterialTheme.typography.headlineMedium.copy(
                            fontWeight = FontWeight.Black
                        ),
                        color = Color(0xFF24211D)
                    )

                    Text(
                        text = description,
                        style = MaterialTheme.typography.bodyLarge.copy(
                            lineHeight = 24.sp
                        ),
                        color = Color(0xFF6F6654)
                    )
                }

                Box(
                    modifier = Modifier.size(86.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Box(
                        modifier = Modifier
                            .size(72.dp)
                            .background(Color(0xFFDDF5F1), CircleShape)
                    )

                    Image(
                        painter = painterResource(id = R.drawable.mascot_wave),
                        contentDescription = "Maskot Qiroaat",
                        modifier = Modifier.size(92.dp),
                        contentScale = ContentScale.Fit
                    )
                }
            }

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(32.dp))
                    .background(Color(0xFFFFE45E))
                    .padding(vertical = 30.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = arabic,
                    fontSize = 124.sp,
                    lineHeight = 132.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF24211D),
                    textAlign = TextAlign.Center,
                    modifier = Modifier.padding(bottom = 8.dp)
                )
            }
        }
    }
}

@Composable
private fun LessonPlanCard() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(30.dp))
            .background(Color(0xFFDDF5F1))
            .padding(22.dp)
    ) {
        Column(
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Text(
                text = "Alur belajar singkat",
                style = MaterialTheme.typography.titleLarge.copy(
                    fontWeight = FontWeight.Black
                ),
                color = Color(0xFF24211D)
            )

            Column(
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                PlanRow("1", "Kenali bentuk huruf")
                PlanRow("2", "Bedakan posisi titik")
                PlanRow("3", "Latih ucap dan tracing")
                PlanRow("4", "Pilih huruf yang benar")
            }
        }
    }
}

@Composable
private fun PlanRow(number: String, text: String) {
    Row(
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(34.dp)
                .background(Color(0xFF008C88), CircleShape),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = number,
                style = MaterialTheme.typography.labelLarge.copy(
                    fontWeight = FontWeight.Black
                ),
                color = Color.White
            )
        }

        Spacer(modifier = Modifier.width(12.dp))

        Text(
            text = text,
            style = MaterialTheme.typography.bodyLarge.copy(
                fontWeight = FontWeight.Bold
            ),
            color = Color(0xFF00716F)
        )
    }
}

@Composable
private fun FocusReminderCard(text: String) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(26.dp))
            .background(Color(0xFFEFE3CB))
            .padding(18.dp)
    ) {
        Text(
            text = text,
            style = MaterialTheme.typography.bodyLarge.copy(
                fontWeight = FontWeight.Bold,
                lineHeight = 24.sp
            ),
            color = Color(0xFF7E7465),
            textAlign = TextAlign.Center,
            modifier = Modifier.fillMaxWidth()
        )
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
