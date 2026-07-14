package com.qiroaat.app.core.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.qiroaat.app.core.theme.QiroaatColors

@Composable
fun ProgressDots(
    total: Int,
    currentIndex: Int,
    modifier: Modifier = Modifier,
    dotSize: Dp = 12.dp
) {
    Row(
        modifier = modifier,
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        repeat(total) { index ->
            Box(
                modifier = Modifier
                    .size(dotSize)
                    .clip(CircleShape)
                    .background(
                        if (index == currentIndex) QiroaatColors.primaryDark
                        else QiroaatColors.outline.copy(alpha = 0.3f)
                    )
            )
        }
    }
}
