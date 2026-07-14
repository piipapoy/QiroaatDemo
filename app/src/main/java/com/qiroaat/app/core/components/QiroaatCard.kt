package com.qiroaat.app.core.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.qiroaat.app.core.theme.QiroaatColors

@Composable
fun QiroaatCard(
    modifier: Modifier = Modifier,
    backgroundColor: Color = QiroaatColors.surface,
    borderColor: Color = QiroaatColors.ink,
    shadowColor: Color = QiroaatColors.ink,
    shape: Shape = RoundedCornerShape(24.dp),
    borderWidth: Dp = 3.dp,
    shadowOffset: Dp = 5.dp,
    cornerRadius: Dp = 24.dp,
    contentPadding: PaddingValues = PaddingValues(20.dp),
    content: @Composable BoxScope.() -> Unit
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .drawBehind {
                val shadowPx = shadowOffset.toPx()
                val radiusPx = cornerRadius.toPx()

                drawRoundRect(
                    color = shadowColor,
                    topLeft = Offset(shadowPx, shadowPx),
                    size = Size(
                        width = size.width - shadowPx,
                        height = size.height - shadowPx
                    ),
                    cornerRadius = CornerRadius(radiusPx, radiusPx)
                )
            }
            .padding(end = shadowOffset, bottom = shadowOffset)
    ) {
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = shape,
            colors = CardDefaults.cardColors(containerColor = backgroundColor),
            border = BorderStroke(borderWidth, borderColor),
            elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
        ) {
            Box(
                modifier = Modifier.padding(contentPadding),
                content = content
            )
        }
    }
}
