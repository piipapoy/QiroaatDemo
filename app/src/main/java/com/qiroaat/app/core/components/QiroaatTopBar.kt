package com.qiroaat.app.core.components

import androidx.compose.animation.core.animateDpAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.qiroaat.app.core.theme.QiroaatColors

@Composable
fun QiroaatTopBar(
    title: String,
    onBackClick: (() -> Unit)? = null,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .background(QiroaatColors.paper)
            .drawBehind {
                val borderHeight = 4.dp.toPx()
                val shadowHeight = 3.dp.toPx()

                drawRect(
                    color = QiroaatColors.ink,
                    topLeft = Offset(0f, size.height - borderHeight - shadowHeight),
                    size = Size(size.width, borderHeight)
                )

                drawRect(
                    color = QiroaatColors.ink.copy(alpha = 0.18f),
                    topLeft = Offset(0f, size.height - shadowHeight),
                    size = Size(size.width, shadowHeight)
                )
            }
            .padding(horizontal = 20.dp, vertical = 14.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        if (onBackClick != null) {
            NeoBackButton(onClick = onBackClick)
            Spacer(modifier = Modifier.width(14.dp))
        } else {
            Spacer(modifier = Modifier.width(54.dp))
        }

        Text(
            text = title,
            style = MaterialTheme.typography.headlineSmall.copy(
                fontWeight = FontWeight.Black
            ),
            color = QiroaatColors.ink,
            modifier = Modifier.weight(1f),
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.width(54.dp))
    }
}

@Composable
private fun NeoBackButton(
    onClick: () -> Unit
) {
    val shape = RoundedCornerShape(16.dp)
    val interactionSource = remember { MutableInteractionSource() }
    val isPressed by interactionSource.collectIsPressedAsState()

    val pressOffset by animateDpAsState(
        targetValue = if (isPressed) 3.dp else 0.dp,
        label = "topBarBackPress"
    )

    Box(
        modifier = Modifier.size(54.dp)
    ) {
        Box(
            modifier = Modifier
                .size(48.dp)
                .offset(x = 5.dp, y = 5.dp)
                .background(QiroaatColors.ink, shape)
        )

        Box(
            modifier = Modifier
                .size(48.dp)
                .offset(x = pressOffset, y = pressOffset)
                .background(QiroaatColors.surface, shape)
                .border(width = 3.dp, color = QiroaatColors.ink, shape = shape)
                .clickable(
                    interactionSource = interactionSource,
                    indication = null,
                    onClick = onClick
                ),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = "←",
                color = Color.Black,
                style = MaterialTheme.typography.titleLarge.copy(
                    fontWeight = FontWeight.Black
                )
            )
        }
    }
}
