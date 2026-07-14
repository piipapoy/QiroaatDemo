package com.qiroaat.app.core.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.qiroaat.app.core.theme.QiroaatColors

@Composable
fun LetterCard(
    letter: String,
    modifier: Modifier = Modifier,
    backgroundColor: Color = QiroaatColors.surface,
    borderColor: Color = QiroaatColors.ink,
    textColor: Color = QiroaatColors.ink,
    size: Int = 120
) {
    val shape = RoundedCornerShape(28.dp)
    val shadowOffset = 8.dp
    val cardHeight = size.dp

    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(cardHeight + shadowOffset)
            .drawBehind {
                val shadowPx = shadowOffset.toPx()
                val radiusPx = 28.dp.toPx()

                drawRoundRect(
                    color = QiroaatColors.ink,
                    topLeft = Offset(shadowPx, shadowPx),
                    size = Size(
                        width = this.size.width - shadowPx,
                        height = this.size.height - shadowPx
                    ),
                    cornerRadius = CornerRadius(radiusPx, radiusPx)
                )
            }
            .padding(end = shadowOffset, bottom = shadowOffset)
    ) {
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .height(cardHeight),
            shape = shape,
            colors = CardDefaults.cardColors(containerColor = backgroundColor),
            border = BorderStroke(4.dp, borderColor),
            elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
        ) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .drawBehind {
                        drawCircle(
                            color = QiroaatColors.primaryYellow.copy(alpha = 0.25f),
                            radius = this.size.minDimension * 0.38f,
                            center = Offset(
                                x = this.size.width * 0.82f,
                                y = this.size.height * 0.20f
                            )
                        )

                        drawCircle(
                            color = QiroaatColors.secondaryBlue.copy(alpha = 0.18f),
                            radius = this.size.minDimension * 0.22f,
                            center = Offset(
                                x = this.size.width * 0.18f,
                                y = this.size.height * 0.82f
                            )
                        )
                    },
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = letter,
                    fontSize = (size * 0.62).sp,
                    fontWeight = FontWeight.Black,
                    color = textColor,
                    lineHeight = (size * 0.70).sp
                )
            }
        }
    }
}
