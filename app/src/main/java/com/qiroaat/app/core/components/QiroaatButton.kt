package com.qiroaat.app.core.components

import androidx.compose.animation.core.animateDpAsState
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.qiroaat.app.core.theme.QiroaatColors

@Composable
fun QiroaatButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    backgroundColor: Color = QiroaatColors.primaryYellow,
    textColor: Color = QiroaatColors.ink,
    borderColor: Color = QiroaatColors.ink,
    enabled: Boolean = true
) {
    val shape = RoundedCornerShape(22.dp)
    val interactionSource = remember { MutableInteractionSource() }
    val isPressed by interactionSource.collectIsPressedAsState()

    val pressOffset by animateDpAsState(
        targetValue = if (isPressed && enabled) 4.dp else 0.dp,
        label = "buttonPressOffset"
    )

    val shadowOffset by animateDpAsState(
        targetValue = if (isPressed && enabled) 3.dp else 7.dp,
        label = "buttonShadowOffset"
    )

    val containerColor = if (enabled) backgroundColor else QiroaatColors.surfaceAlt
    val contentColor = if (enabled) textColor else QiroaatColors.outline
    val currentBorderColor = if (enabled) borderColor else QiroaatColors.outline.copy(alpha = 0.65f)
    val currentShadowColor = if (enabled) QiroaatColors.ink else QiroaatColors.outline.copy(alpha = 0.22f)

    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(72.dp)
            .padding(end = 7.dp, bottom = 7.dp)
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .offset(x = shadowOffset, y = shadowOffset)
                .background(currentShadowColor, shape)
        )

        Box(
            modifier = Modifier
                .fillMaxSize()
                .offset(x = pressOffset, y = pressOffset)
                .clip(shape)
                .background(containerColor, shape)
                .border(BorderStroke(4.dp, currentBorderColor), shape)
                .clickable(
                    enabled = enabled,
                    interactionSource = interactionSource,
                    indication = null,
                    onClick = onClick
                )
                .padding(horizontal = 22.dp, vertical = 14.dp),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = text,
                color = contentColor,
                textAlign = TextAlign.Center,
                style = MaterialTheme.typography.titleMedium.copy(
                    fontWeight = FontWeight.Black
                )
            )
        }
    }
}
