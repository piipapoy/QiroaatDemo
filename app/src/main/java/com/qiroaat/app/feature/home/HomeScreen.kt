package com.qiroaat.app.feature.home

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.qiroaat.app.R
import com.qiroaat.app.data.dummy.DummyLetters
import com.qiroaat.app.data.dummy.DummyProgress
import com.qiroaat.app.navigation.Screen

@Composable
fun HomeScreen(
    onLetterClick: (Int) -> Unit,
    navController: NavController
) {
    val progress = DummyProgress.getProgress()
    val activeItem = progress.firstOrNull { it.unlocked && !it.completed }
        ?: progress.firstOrNull { it.unlocked }
        ?: progress.first()

    val activeLetter = DummyLetters.getLetter(activeItem.letterId)
    val completedCount = progress.count { it.completed }
    val lastScore = progress.lastOrNull { it.completed }?.score ?: 0

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(Palette.Paper)
            .windowInsetsPadding(WindowInsets.navigationBars),
        contentPadding = PaddingValues(bottom = 48.dp),
        verticalArrangement = Arrangement.spacedBy(28.dp)
    ) {
        // 1. TOP HERO ZONE
        item {
            TopHeroZone(
                childName = "Aisyah",
                arabic = activeLetter.arabic,
                latinName = activeLetter.latinName,
                onClick = { onLetterClick(activeLetter.id) }
            )
        }

        // 2. LEARNING STATUS ZONE (Tahap Belajar + Progress)
        item {
            Box(modifier = Modifier.padding(horizontal = 20.dp)) {
                SoftSectionTray(
                    title = "Tahap Belajar",
                    subtitle = "Pilih jalur sesuai kemampuan.",
                    backgroundColor = Palette.Surface
                ) {
                    Column(verticalArrangement = Arrangement.spacedBy(24.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            ModePill(title = "Iqro 1", status = "Aktif", isActive = true, modifier = Modifier.weight(1f))
                            ModePill(title = "Iqro 2", status = "Terkunci", isActive = false, modifier = Modifier.weight(1f))
                            ModePill(title = "Iqro 3", status = "Terkunci", isActive = false, modifier = Modifier.weight(1f))
                        }
                        
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            StatItem(
                                title = "Huruf Selesai", 
                                value = "$completedCount dari ${progress.size}", 
                                modifier = Modifier.weight(1f)
                            )
                            StatItem(
                                title = "Skor Terakhir", 
                                value = if (lastScore > 0) "$lastScore%" else "-", 
                                modifier = Modifier.weight(1f)
                            )
                        }
                    }
                }
            }
        }

        // 3. QUICK ACTIONS ZONE
        item {
            Box(modifier = Modifier.padding(horizontal = 20.dp)) {
                SoftSectionTray(
                    title = "Akses Cepat",
                    subtitle = "Fitur pendukung rutinitas anak.",
                    backgroundColor = Palette.TealTray,
                    titleColor = Palette.TealStrong,
                    subtitleColor = Palette.TealMain
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        QuickActionCard(
                            title = "Latihan\nBebas",
                            iconRes = R.drawable.ic_quick_endless,
                            iconBgColor = Palette.TealAccent,
                            modifier = Modifier.weight(1f),
                            onClick = { onLetterClick(activeLetter.id) }
                        )
                        QuickActionCard(
                            title = "Doa\nHarian",
                            iconRes = R.drawable.ic_quick_doa,
                            iconBgColor = Palette.YellowPrimary,
                            modifier = Modifier.weight(1f),
                            onClick = { navController.navigate(Screen.Doa.route) }
                        )
                        QuickActionCard(
                            title = "Laporan\nAnak",
                            iconRes = R.drawable.ic_quick_report,
                            iconBgColor = Palette.GreenLight,
                            modifier = Modifier.weight(1f),
                            onClick = { navController.navigate(Screen.Dashboard.route) }
                        )
                    }
                }
            }
        }

        // 4. LEARNING PATH ZONE
        item {
            Box(modifier = Modifier.padding(horizontal = 20.dp)) {
                SoftSectionTray(
                    title = "Peta Perjalanan",
                    subtitle = "Geser ke samping untuk melihat materi.",
                    backgroundColor = Palette.SandTray
                ) {
                    HorizontalLearningPath(
                        progress = progress,
                        onLetterClick = onLetterClick
                    )
                }
            }
        }
    }
}

// ---------------------------------------------------------
// ZONES & CONTAINERS
// ---------------------------------------------------------

@Composable
private fun TopHeroZone(
    childName: String,
    arabic: String,
    latinName: String,
    onClick: () -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(bottomStart = 40.dp, bottomEnd = 40.dp))
            .background(Color(0xFFFFF0BE)) // Warmer yellow-cream
            .padding(top = 40.dp, bottom = 32.dp, start = 24.dp, end = 24.dp)
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(28.dp)) {
            // Header Row
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "Halo, $childName!",
                        style = MaterialTheme.typography.headlineMedium.copy(
                            fontWeight = FontWeight.ExtraBold
                        ),
                        color = Palette.Ink
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = "Siap bermain dan belajar?",
                        style = MaterialTheme.typography.bodyLarge,
                        color = Palette.TextSecondary
                    )
                }

                // Floating Mascot
                Box(
                    contentAlignment = Alignment.Center,
                    modifier = Modifier.size(90.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .size(76.dp)
                            .background(Palette.TealAccent, CircleShape) 
                    )
                    Image(
                        painter = painterResource(id = R.drawable.mascot_wave),
                        contentDescription = "Maskot",
                        modifier = Modifier
                            .size(96.dp)
                            .offset(x = (-4).dp, y = (-8).dp),
                        contentScale = ContentScale.Fit
                    )
                }
            }

            // Central CTA Block (Chunky 3D Button)
            PlayfulChunkyButton(
                onClick = onClick,
                backgroundColor = Palette.YellowPrimary,
                shadowColor = Palette.YellowShadow,
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier.padding(20.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier
                            .size(68.dp)
                            .background(Palette.Surface, RoundedCornerShape(20.dp)),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = arabic,
                            fontSize = 40.sp,
                            fontWeight = FontWeight.Bold,
                            color = Palette.Ink,
                            modifier = Modifier.padding(bottom = 6.dp)
                        )
                    }
                    Spacer(modifier = Modifier.width(16.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "Lanjut Belajar",
                            style = MaterialTheme.typography.titleLarge.copy(
                                fontWeight = FontWeight.Black
                            ),
                            color = Palette.Ink
                        )
                        Text(
                            text = "Fokus Huruf $latinName",
                            style = MaterialTheme.typography.bodyMedium.copy(
                                fontWeight = FontWeight.Bold
                            ),
                            color = Palette.YellowText
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun SoftSectionTray(
    title: String,
    subtitle: String,
    backgroundColor: Color,
    titleColor: Color = Palette.Ink,
    subtitleColor: Color = Palette.TextSecondary,
    content: @Composable () -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(32.dp))
            .background(backgroundColor)
            .padding(24.dp)
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(20.dp)) {
            SectionTitle(title, subtitle, titleColor, subtitleColor)
            content()
        }
    }
}

// ---------------------------------------------------------
// SMALL COMPONENTS
// ---------------------------------------------------------

@Composable
private fun ModePill(title: String, status: String, isActive: Boolean, modifier: Modifier = Modifier) {
    val bgColor = if (isActive) Palette.YellowPrimary else Palette.LockedFill
    val textColor = if (isActive) Palette.Ink else Palette.LockedText
    val statusColor = if (isActive) Palette.YellowText else Palette.LockedText
    val statusBg = if (isActive) Palette.Surface.copy(alpha = 0.5f) else Color.Transparent

    Column(
        modifier = modifier
            .clip(RoundedCornerShape(20.dp))
            .background(bgColor)
            .padding(vertical = 12.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        Text(
            text = title,
            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.ExtraBold),
            color = textColor
        )
        Box(
            modifier = Modifier
                .background(statusBg, RoundedCornerShape(8.dp))
                .padding(horizontal = 8.dp, vertical = 4.dp)
        ) {
            Text(
                text = status,
                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                color = statusColor
            )
        }
    }
}

@Composable
private fun StatItem(title: String, value: String, modifier: Modifier = Modifier) {
    PlayfulChunkyButton(
        onClick = {}, // Non-clickable stat display
        backgroundColor = Palette.Paper,
        shadowColor = Palette.LockedFill,
        modifier = modifier
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Text(
                text = title,
                style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                color = Palette.TextSecondary
            )
            Text(
                text = value,
                style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Black),
                color = Palette.Ink
            )
        }
    }
}

@Composable
private fun QuickActionCard(
    title: String,
    iconRes: Int,
    iconBgColor: Color,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    PlayfulChunkyButton(
        onClick = onClick,
        backgroundColor = Palette.Surface,
        shadowColor = Palette.TealShadow,
        modifier = modifier.height(115.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(12.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .background(iconBgColor, RoundedCornerShape(12.dp)),
                contentAlignment = Alignment.Center
            ) {
                Image(
                    painter = painterResource(id = iconRes),
                    contentDescription = null,
                    modifier = Modifier.size(24.dp),
                    contentScale = ContentScale.Fit
                )
            }
            Spacer(modifier = Modifier.height(10.dp))
            Text(
                text = title,
                style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                color = Palette.Ink,
                textAlign = TextAlign.Center,
                lineHeight = 16.sp
            )
        }
    }
}

@Composable
private fun SectionTitle(title: String, subtitle: String, titleColor: Color, subtitleColor: Color) {
    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
        Text(
            text = title,
            style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Black),
            color = titleColor
        )
        Text(
            text = subtitle,
            style = MaterialTheme.typography.bodyMedium,
            color = subtitleColor
        )
    }
}

@Composable
private fun PlayfulChunkyButton(
    onClick: () -> Unit,
    backgroundColor: Color,
    shadowColor: Color,
    modifier: Modifier = Modifier,
    content: @Composable () -> Unit
) {
    Box(modifier = modifier.clickable(onClick = onClick)) {
        // Shadow Layer (Bottom)
        Box(
            modifier = Modifier
                .matchParentSize()
                .padding(top = 6.dp)
                .background(shadowColor, RoundedCornerShape(20.dp))
        )
        // Top Layer
        Box(
            modifier = Modifier
                .padding(bottom = 6.dp)
                .background(backgroundColor, RoundedCornerShape(20.dp))
        ) {
            content()
        }
    }
}

// ---------------------------------------------------------
// PETA BELAJAR (Horizontal Organic Path)
// ---------------------------------------------------------

@Composable
private fun HorizontalLearningPath(
    progress: List<DummyProgress.LetterProgress>,
    onLetterClick: (Int) -> Unit
) {
    val scrollState = rememberScrollState()
    
    val nodeSpacing = 140.dp
    val containerHeight = 240.dp
    val horizontalPadding = 16.dp
    val nodeWidth = 100.dp
    
    val totalWidth = (horizontalPadding * 2) + (nodeSpacing * (progress.size - 1)) + nodeWidth
    val yOffsets = listOf(20.dp, 100.dp)

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .horizontalScroll(scrollState)
    ) {
        Box(
            modifier = Modifier
                .width(totalWidth)
                .height(containerHeight)
        ) {
            // LAYER BAWAH: Canvas Jalur S-Curve
            Canvas(modifier = Modifier.fillMaxSize()) {
                val offsetCenterY = 40.dp.toPx() 

                for (i in 0 until progress.size - 1) {
                    val currentItem = progress[i]

                    val startX = horizontalPadding.toPx() + (i * nodeSpacing.toPx()) + (nodeWidth.toPx() / 2f)
                    val startY = yOffsets[i % yOffsets.size].toPx() + offsetCenterY

                    val endX = horizontalPadding.toPx() + ((i + 1) * nodeSpacing.toPx()) + (nodeWidth.toPx() / 2f)
                    val endY = yOffsets[(i + 1) % yOffsets.size].toPx() + offsetCenterY

                    val path = Path().apply {
                        moveTo(startX, startY)
                        val controlX = startX + (endX - startX) / 2f
                        cubicTo(controlX, startY, controlX, endY, endX, endY)
                    }

                    val isPathUnlocked = currentItem.completed
                    val trackColor = if (isPathUnlocked) Palette.GreenCompleted else Palette.LockedPathTrack
                    val innerTrackColor = if (isPathUnlocked) Palette.GreenLight else Palette.LockedPathInner

                    drawPath(
                        path = path,
                        color = trackColor,
                        style = Stroke(width = 24.dp.toPx(), cap = StrokeCap.Round)
                    )
                    drawPath(
                        path = path,
                        color = innerTrackColor,
                        style = Stroke(width = 12.dp.toPx(), cap = StrokeCap.Round)
                    )
                }
            }

            // LAYER ATAS: Posisi Node
            progress.forEachIndexed { index, item ->
                val letter = DummyLetters.getLetter(item.letterId)
                val isActive = item.unlocked && !item.completed

                val xOffset = horizontalPadding + (nodeSpacing * index)
                val yOffset = yOffsets[index % yOffsets.size]

                Box(
                    modifier = Modifier
                        .offset(x = xOffset, y = yOffset)
                        .width(nodeWidth)
                ) {
                    PathNode(
                        index = index + 1,
                        arabic = letter.arabic,
                        latinName = letter.latinName,
                        isCompleted = item.completed,
                        isActive = isActive,
                        isLocked = !item.unlocked,
                        onClick = {
                            if (item.unlocked || item.completed) onLetterClick(item.letterId)
                        }
                    )
                }
            }
        }
    }
}

@Composable
private fun PathNode(
    index: Int,
    arabic: String,
    latinName: String,
    isCompleted: Boolean,
    isActive: Boolean,
    isLocked: Boolean,
    onClick: () -> Unit
) {
    val nodeSize = if (isActive) 80.dp else 68.dp
    val shadowOffset = if (isActive) 6.dp else 4.dp

    val mainColor = when {
        isCompleted -> Palette.GreenCompleted
        isActive -> Palette.YellowActive
        else -> Palette.LockedFill
    }
    val shadowColor = when {
        isCompleted -> Palette.GreenShadow
        isActive -> Palette.YellowShadow
        else -> Palette.LockedShadow
    }
    val textColor = if (isCompleted) Palette.Surface else if (isLocked) Palette.LockedText else Palette.Ink

    Column(
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Tombol 3D Node
        Box(
            modifier = Modifier
                .size(nodeSize)
                .clickable(enabled = !isLocked, onClick = onClick),
            contentAlignment = Alignment.Center
        ) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(top = shadowOffset)
                    .background(shadowColor, CircleShape)
            )
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(bottom = shadowOffset)
                    .background(mainColor, CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = arabic,
                    fontSize = if (isActive) 38.sp else 32.sp,
                    fontWeight = FontWeight.Bold,
                    color = textColor,
                    modifier = Modifier.padding(bottom = 4.dp)
                )
            }

            // Indikator Badge
            val badgeBg = when {
                isCompleted -> Palette.GreenCompleted
                isActive -> Palette.Surface
                else -> Palette.LockedFill
            }
            val badgeTextColor = when {
                isCompleted -> Palette.Surface
                isActive -> Palette.YellowShadow
                else -> Palette.LockedText
            }
            val badgeBorder = when {
                isCompleted -> Palette.Surface
                isActive -> Palette.YellowShadow
                else -> Palette.LockedPathTrack
            }
            val badgeIcon = if (isCompleted) "✓" else if (isActive) "★" else index.toString()

            Box(
                modifier = Modifier
                    .align(Alignment.BottomEnd)
                    .padding(bottom = shadowOffset - 2.dp, end = 0.dp)
                    .size(24.dp)
                    .background(badgeBg, CircleShape)
                    .border(2.dp, badgeBorder, CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = badgeIcon,
                    style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Black),
                    color = badgeTextColor
                )
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        // Label Text Minimalis Tanpa Latar Belakang Kotak
        val labelSubtext = if (isActive) "Sedang Belajar" else if (isCompleted) "Selesai" else "Terkunci"
        val labelTextColor = if (isLocked) Palette.LockedText else Palette.Ink
        val subTextColor = when {
            isActive -> Palette.YellowText
            isCompleted -> Palette.GreenShadow
            else -> Palette.LockedText
        }

        Column(
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = latinName,
                style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Black),
                color = labelTextColor
            )
            Text(
                text = labelSubtext,
                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                color = subTextColor
            )
        }
    }
}

// ---------------------------------------------------------
// COLOR PALETTE SYSTEM
// ---------------------------------------------------------
private object Palette {
    val Paper = Color(0xFFFFF7E6)
    val Surface = Color(0xFFFFFDF7)
    val Ink = Color(0xFF24211D)
    val TextSecondary = Color(0xFF6F6654)
    val Outline = Color(0xFFB8AA8F)

    val YellowPrimary = Color(0xFFFFE45E)
    val YellowActive = Color(0xFFFFD84D)
    val YellowShadow = Color(0xFFC8922E)
    val YellowText = Color(0xFF6D5E00)

    val TealMain = Color(0xFF008C88)
    val TealStrong = Color(0xFF00716F)
    val TealTray = Color(0xFFD7F3EF)
    val TealAccent = Color(0xFFBFEAE4)
    val TealShadow = Color(0xFF9ED8D1)

    val GreenCompleted = Color(0xFF5FBC7A)
    val GreenLight = Color(0xFFBDECCB)
    val GreenShadow = Color(0xFF3F9B5F)

    val SandTray = Color(0xFFEFE3CB)
    val LockedFill = Color(0xFFDED3BE)
    val LockedText = Color(0xFF7E7465)
    val LockedShadow = Color(0xFFC4B69E)
    val LockedPathTrack = Color(0xFFCFC2AA)
    val LockedPathInner = Color(0xFFE7DCC8)
}