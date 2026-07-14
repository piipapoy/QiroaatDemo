package com.qiroaat.app.core.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.sizeIn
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
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.qiroaat.app.core.theme.QiroaatColors

@Composable
fun QiroaatTracingCanvas(
    letter: String,
    modifier: Modifier = Modifier,
    completed: Boolean = false,
    hint: String? = null
) {
    var savedStrokes by remember(letter) { mutableStateOf<List<List<Offset>>>(emptyList()) }
    var activeStroke by remember(letter) { mutableStateOf<List<Offset>>(emptyList()) }
    val haptics = LocalHapticFeedback.current

    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(330.dp)
            .clip(RoundedCornerShape(24.dp))
            .background(Color(0xFFFCFAF4))
            .border(2.dp, QiroaatColors.outline.copy(alpha = 0.15f), RoundedCornerShape(24.dp)),
        contentAlignment = Alignment.Center
    ) {
        Box(
            modifier = Modifier
                .matchParentSize()
                .pointerInput(letter) {
                    detectTapGestures(
                        onTap = { offset ->
                            savedStrokes = savedStrokes + listOf(listOf(offset))
                            haptics.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                        }
                    )
                }
                .pointerInput(letter) {
                    detectDragGestures(
                        onDragStart = { offset ->
                            activeStroke = listOf(offset)
                            haptics.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                        },
                        onDrag = { change, _ ->
                            change.consume()
                            activeStroke = activeStroke + change.position
                        },
                        onDragEnd = {
                            if (activeStroke.isNotEmpty()) {
                                savedStrokes = savedStrokes + listOf(activeStroke)
                                activeStroke = emptyList()
                                haptics.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                            }
                        },
                        onDragCancel = {
                            activeStroke = emptyList()
                        }
                    )
                }
        )

        Text(
            text = letter,
            fontSize = 176.sp,
            lineHeight = 190.sp,
            fontWeight = FontWeight.Bold,
            color = if (completed) QiroaatColors.successGreen.copy(alpha = 0.58f)
                    else QiroaatColors.outline.copy(alpha = 0.22f),
            textAlign = TextAlign.Center,
            modifier = Modifier.padding(bottom = 8.dp)
        )

        Canvas(modifier = Modifier.fillMaxSize()) {
            savedStrokes.forEach { points ->
                drawTracingStroke(points, QiroaatColors.secondaryDark)
            }
            drawTracingStroke(activeStroke, QiroaatColors.primaryDark)
        }

        if (savedStrokes.isEmpty() && activeStroke.isEmpty()) {
            Text(
                text = hint ?: "Telusuri huruf dengan jari",
                style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Bold),
                color = QiroaatColors.outline,
                textAlign = TextAlign.Center,
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .padding(horizontal = 18.dp, vertical = 14.dp)
            )
        }

        Box(
            modifier = Modifier
                .align(Alignment.TopEnd)
                .padding(12.dp)
                .clip(RoundedCornerShape(999.dp))
                .background(
                    if (savedStrokes.isNotEmpty()) QiroaatColors.primaryYellow
                    else QiroaatColors.surfaceAlt
                )
                .border(
                    width = 2.dp,
                    color = if (savedStrokes.isNotEmpty()) QiroaatColors.ink
                            else QiroaatColors.outline.copy(alpha = 0.45f),
                    shape = RoundedCornerShape(999.dp)
                )
                .clickable(enabled = savedStrokes.isNotEmpty()) {
                    savedStrokes = savedStrokes.dropLast(1)
                    haptics.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                }
                .sizeIn(minWidth = 76.dp, minHeight = 38.dp)
                .padding(horizontal = 14.dp, vertical = 8.dp),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = "Undo",
                style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Black),
                color = if (savedStrokes.isNotEmpty()) QiroaatColors.ink
                        else QiroaatColors.outline.copy(alpha = 0.75f)
            )
        }
    }
}

private fun DrawScope.drawTracingStroke(points: List<Offset>, color: Color) {
    if (points.isEmpty()) return

    if (points.size == 1) {
        drawCircle(color = color, radius = 9.dp.toPx(), center = points.first())
        return
    }

    val path = Path().apply {
        moveTo(points.first().x, points.first().y)
        points.drop(1).forEach { point ->
            lineTo(point.x, point.y)
        }
    }

    drawPath(
        path = path,
        color = color,
        style = Stroke(
            width = 12.dp.toPx(),
            cap = StrokeCap.Round,
            join = StrokeJoin.Round
        )
    )
}
