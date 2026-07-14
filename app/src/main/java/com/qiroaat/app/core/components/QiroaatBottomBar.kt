package com.qiroaat.app.core.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.qiroaat.app.R
import com.qiroaat.app.core.theme.QiroaatColors

data class BottomNavItem(
    val label: String,
    val icon: String,
    val route: String
)

@Composable
fun QiroaatBottomBar(
    items: List<BottomNavItem>,
    currentRoute: String?,
    onItemClick: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .background(QiroaatColors.paper)
            .navigationBarsPadding()
            .padding(horizontal = 18.dp, vertical = 10.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(QiroaatColors.surface, RoundedCornerShape(28.dp))
                .border(
                    width = 2.dp,
                    color = QiroaatColors.ink.copy(alpha = 0.14f),
                    shape = RoundedCornerShape(28.dp)
                )
                .padding(6.dp),
            horizontalArrangement = Arrangement.spacedBy(6.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            items.forEach { item ->
                BottomNavTab(
                    item = item,
                    isSelected = currentRoute == item.route,
                    onClick = { onItemClick(item.route) },
                    modifier = Modifier.weight(1f)
                )
            }
        }
    }
}

@Composable
private fun BottomNavTab(
    item: BottomNavItem,
    isSelected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val shape = RoundedCornerShape(22.dp)
    val interactionSource = remember { MutableInteractionSource() }

    val backgroundColor = if (isSelected) {
        QiroaatColors.primaryYellow
    } else {
        Color.Transparent
    }

    val borderColor = if (isSelected) {
        QiroaatColors.ink.copy(alpha = 0.22f)
    } else {
        Color.Transparent
    }

    val contentColor = if (isSelected) {
        QiroaatColors.ink
    } else {
        QiroaatColors.outline
    }

    Box(
        modifier = modifier
            .background(backgroundColor, shape)
            .border(1.5.dp, borderColor, shape)
            .clickable(
                interactionSource = interactionSource,
                indication = null,
                onClick = onClick
            )
            .padding(horizontal = 8.dp, vertical = 9.dp),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Image(
                painter = painterResource(id = navIconRes(item.icon)),
                contentDescription = item.label,
                modifier = Modifier
                    .size(28.dp)
                    .alpha(if (isSelected) 1f else 0.55f),
                contentScale = ContentScale.Fit
            )

            Text(
                text = item.label,
                style = MaterialTheme.typography.labelMedium.copy(
                    fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium
                ),
                color = contentColor,
                textAlign = TextAlign.Center,
                maxLines = 1
            )
        }
    }
}

private fun navIconRes(icon: String): Int {
    return when (icon) {
        "home" -> R.drawable.ic_nav_home
        "history" -> R.drawable.ic_nav_history
        "settings" -> R.drawable.ic_nav_settings
        else -> R.drawable.ic_nav_home
    }
}
