package com.qiroaat.app.feature.settings

import androidx.compose.animation.core.animateDpAsState
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.offset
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
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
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
import androidx.navigation.NavController
import com.qiroaat.app.R
import com.qiroaat.app.core.theme.QiroaatColors

@Composable
fun SettingsScreen(
    onBack: () -> Unit,
    navController: NavController
) {
    var smartColor by remember { mutableStateOf(true) }
    var minimDistraction by remember { mutableStateOf(true) }
    var largeLetter by remember { mutableStateOf(true) }
    var slowAudio by remember { mutableStateOf(true) }
    var tracingVibration by remember { mutableStateOf(true) }
    var parentSummary by remember { mutableStateOf(true) }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(QiroaatColors.paper)
            .windowInsetsPadding(WindowInsets.navigationBars),
        contentPadding = PaddingValues(horizontal = 20.dp, vertical = 24.dp),
        verticalArrangement = Arrangement.spacedBy(22.dp)
    ) {
        item {
            SettingsHeader()
        }

        item {
            ChildProfileCard()
        }

        item {
            SettingsSectionTray(
                title = "Kenyamanan Belajar",
                subtitle = "Atur tampilan agar anak lebih mudah fokus.",
                backgroundColor = Color(0xFFFFF1C8)
            ) {
                SettingRow(
                    iconText = "Aa",
                    title = "Warna Nyaman",
                    description = "Gunakan warna lembut agar tidak melelahkan mata.",
                    isOn = smartColor,
                    onToggle = { smartColor = !smartColor }
                )

                SettingRow(
                    iconText = "•",
                    title = "Minim Distraksi",
                    description = "Kurangi elemen yang tidak perlu saat belajar.",
                    isOn = minimDistraction,
                    onToggle = { minimDistraction = !minimDistraction }
                )

                SettingRow(
                    iconText = "اَ",
                    title = "Huruf Besar",
                    description = "Tampilkan huruf Hijaiyah lebih besar dan jelas.",
                    isOn = largeLetter,
                    onToggle = { largeLetter = !largeLetter }
                )

                SettingRow(
                    iconText = "ص",
                    title = "Audio Perlahan",
                    description = "Pelafalan diputar lebih pelan dan jelas.",
                    isOn = slowAudio,
                    onToggle = { slowAudio = !slowAudio }
                )
            }
        }

        item {
            SettingsSectionTray(
                title = "Interaksi",
                subtitle = "Feedback kecil saat anak berlatih.",
                backgroundColor = Color(0xFFDDF5F1)
            ) {
                SettingRow(
                    iconText = "~",
                    title = "Getaran Tracing",
                    description = "Aktifkan getaran saat menelusuri huruf.",
                    isOn = tracingVibration,
                    onToggle = { tracingVibration = !tracingVibration }
                )

                SettingRow(
                    iconText = "ر",
                    title = "Ringkasan Orang Tua",
                    description = "Tampilkan catatan singkat setelah sesi belajar.",
                    isOn = parentSummary,
                    onToggle = { parentSummary = !parentSummary }
                )
            }
        }

        item {
            SettingsSectionTray(
                title = "Orang Tua",
                subtitle = "Pengaturan pendamping belajar anak.",
                backgroundColor = Color(0xFFEFE3CB)
            ) {
                InfoSettingRow(
                    iconText = "L",
                    title = "Laporan Perkembangan",
                    description = "Lihat perkembangan latihan dan catatan anak.",
                    trailingText = "Aktif"
                )

                InfoSettingRow(
                    iconText = "↺",
                    title = "Reset Progres",
                    description = "Mulai ulang data belajar anak dari awal.",
                    trailingText = "Nanti"
                )
            }
        }

        item {
            AboutQiroaatCard()
        }

        item {
            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}

@Composable
private fun SettingsHeader() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(32.dp))
            .background(Color(0xFFDDF5F1))
            .padding(22.dp)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text(
                    text = "Atur Qiroaat",
                    style = MaterialTheme.typography.headlineMedium.copy(
                        fontWeight = FontWeight.ExtraBold
                    ),
                    color = Color(0xFF24211D)
                )

                Text(
                    text = "Sesuaikan cara belajar agar lebih nyaman untuk anak.",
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
                    painter = painterResource(id = R.drawable.mascot_wave),
                    contentDescription = "Maskot Qiroaat",
                    modifier = Modifier
                        .size(88.dp)
                        .offset(y = (-6).dp),
                    contentScale = ContentScale.Fit
                )
            }
        }
    }
}

@Composable
private fun ChildProfileCard() {
    PlayfulSurface(
        backgroundColor = Color(0xFFFFE45E),
        shadowColor = Color(0xFFC8922E)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(20.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(58.dp)
                    .clip(RoundedCornerShape(18.dp))
                    .background(Color.White),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "A",
                    style = MaterialTheme.typography.headlineSmall.copy(
                        fontWeight = FontWeight.Black
                    ),
                    color = Color(0xFF24211D)
                )
            }

            Spacer(modifier = Modifier.width(16.dp))

            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(3.dp)
            ) {
                Text(
                    text = "Profil Anak",
                    style = MaterialTheme.typography.labelLarge.copy(
                        fontWeight = FontWeight.Bold
                    ),
                    color = Color(0xFF6D5E00)
                )

                Text(
                    text = "Aisyah",
                    style = MaterialTheme.typography.titleLarge.copy(
                        fontWeight = FontWeight.Black
                    ),
                    color = Color(0xFF24211D)
                )

                Text(
                    text = "Mode belajar bertahap • Iqro 1",
                    style = MaterialTheme.typography.bodyMedium.copy(
                        fontWeight = FontWeight.Bold
                    ),
                    color = Color(0xFF6F6654)
                )
            }
        }
    }
}

@Composable
private fun SettingsSectionTray(
    title: String,
    subtitle: String,
    backgroundColor: Color,
    content: @Composable ColumnScope.() -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(32.dp))
            .background(backgroundColor)
            .padding(22.dp)
    ) {
        Column(
            verticalArrangement = Arrangement.spacedBy(18.dp)
        ) {
            SectionTitle(title = title, subtitle = subtitle)

            Column(
                verticalArrangement = Arrangement.spacedBy(12.dp),
                content = content
            )
        }
    }
}

@Composable
private fun SettingRow(
    iconText: String,
    title: String,
    description: String,
    isOn: Boolean,
    onToggle: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(22.dp))
            .background(Color.White.copy(alpha = 0.82f))
            .clickable(onClick = onToggle)
            .padding(14.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        SettingIcon(
            text = iconText,
            backgroundColor = if (isOn) Color(0xFFBFEAE4) else Color(0xFFE8DFCD),
            textColor = if (isOn) Color(0xFF00716F) else Color(0xFF7E7465)
        )

        Spacer(modifier = Modifier.width(14.dp))

        Column(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(3.dp)
        ) {
            Text(
                text = title,
                style = MaterialTheme.typography.titleMedium.copy(
                    fontWeight = FontWeight.Black
                ),
                color = Color(0xFF24211D)
            )

            Text(
                text = description,
                style = MaterialTheme.typography.bodySmall,
                color = Color(0xFF6F6654),
                lineHeight = 18.sp
            )
        }

        Spacer(modifier = Modifier.width(12.dp))

        QiroaatSwitch(
            checked = isOn,
            onClick = onToggle
        )
    }
}

@Composable
private fun InfoSettingRow(
    iconText: String,
    title: String,
    description: String,
    trailingText: String
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(22.dp))
            .background(Color.White.copy(alpha = 0.82f))
            .padding(14.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        SettingIcon(
            text = iconText,
            backgroundColor = Color(0xFFFFF1C8),
            textColor = Color(0xFF6D5E00)
        )

        Spacer(modifier = Modifier.width(14.dp))

        Column(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(3.dp)
        ) {
            Text(
                text = title,
                style = MaterialTheme.typography.titleMedium.copy(
                    fontWeight = FontWeight.Black
                ),
                color = Color(0xFF24211D)
            )

            Text(
                text = description,
                style = MaterialTheme.typography.bodySmall,
                color = Color(0xFF6F6654),
                lineHeight = 18.sp
            )
        }

        Spacer(modifier = Modifier.width(10.dp))

        Box(
            modifier = Modifier
                .clip(RoundedCornerShape(999.dp))
                .background(Color(0xFFE8DFCD))
                .padding(horizontal = 10.dp, vertical = 6.dp)
        ) {
            Text(
                text = trailingText,
                style = MaterialTheme.typography.labelSmall.copy(
                    fontWeight = FontWeight.Black
                ),
                color = Color(0xFF7E7465)
            )
        }
    }
}

@Composable
private fun SettingIcon(
    text: String,
    backgroundColor: Color,
    textColor: Color
) {
    Box(
        modifier = Modifier
            .size(46.dp)
            .clip(RoundedCornerShape(16.dp))
            .background(backgroundColor),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = text,
            style = MaterialTheme.typography.titleMedium.copy(
                fontWeight = FontWeight.Black
            ),
            color = textColor,
            textAlign = TextAlign.Center
        )
    }
}

@Composable
private fun QiroaatSwitch(
    checked: Boolean,
    onClick: () -> Unit
) {
    val thumbOffset by animateDpAsState(
        targetValue = if (checked) 24.dp else 0.dp,
        label = "settingsSwitch"
    )

    val trackColor = if (checked) {
        Color(0xFF008C88)
    } else {
        Color(0xFFDED3BE)
    }

    val shadowColor = if (checked) {
        Color(0xFF006D70)
    } else {
        Color(0xFFC4B69E)
    }

    Box(
        modifier = Modifier
            .size(width = 58.dp, height = 34.dp)
            .clickable(onClick = onClick)
    ) {
        Box(
            modifier = Modifier
                .matchParentSize()
                .padding(top = 3.dp)
                .background(shadowColor, RoundedCornerShape(999.dp))
        )

        Box(
            modifier = Modifier
                .matchParentSize()
                .padding(bottom = 3.dp)
                .background(trackColor, RoundedCornerShape(999.dp))
                .padding(4.dp),
            contentAlignment = Alignment.CenterStart
        ) {
            Box(
                modifier = Modifier
                    .offset(x = thumbOffset)
                    .size(24.dp)
                    .background(Color.White, CircleShape)
            )
        }
    }
}

@Composable
private fun AboutQiroaatCard() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(28.dp))
            .background(Color(0xFFEFE3CB))
            .padding(22.dp)
    ) {
        Column(
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            SectionTitle(
                title = "Tentang Qiroaat",
                subtitle = "Aplikasi belajar Hijaiyah untuk anak disleksia."
            )

            Spacer(modifier = Modifier.height(4.dp))

            Text(
                text = "Versi 1.0.0",
                style = MaterialTheme.typography.bodyMedium.copy(
                    fontWeight = FontWeight.Bold
                ),
                color = Color(0xFF7E7465)
            )
        }
    }
}

@Composable
private fun SectionTitle(
    title: String,
    subtitle: String
) {
    Column(
        verticalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        Text(
            text = title,
            style = MaterialTheme.typography.titleLarge.copy(
                fontWeight = FontWeight.Black
            ),
            color = Color(0xFF24211D)
        )

        Text(
            text = subtitle,
            style = MaterialTheme.typography.bodyMedium,
            color = Color(0xFF6F6654),
            lineHeight = 22.sp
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
