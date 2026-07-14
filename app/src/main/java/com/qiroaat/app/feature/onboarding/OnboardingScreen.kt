package com.qiroaat.app.feature.onboarding

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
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
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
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
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.qiroaat.app.core.components.QiroaatButton
import com.qiroaat.app.core.components.QiroaatCard
import com.qiroaat.app.core.model.AgeGroup
import com.qiroaat.app.core.theme.QiroaatColors

@Composable
fun OnboardingScreen(onComplete: () -> Unit) {
    var name by remember { mutableStateOf("") }
    var selectedAge by remember { mutableStateOf<AgeGroup?>(null) }

    val scrollState = rememberScrollState()
    val focusManager = LocalFocusManager.current

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(QiroaatColors.paper)
            .windowInsetsPadding(WindowInsets.navigationBars)
            .imePadding()
    ) {
        Column(
            modifier = Modifier
                .weight(1f)
                .verticalScroll(scrollState)
                .padding(horizontal = 24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(40.dp))

            StepBadge()

            Spacer(modifier = Modifier.height(24.dp))

            Text(
                text = "Profil Anak",
                style = MaterialTheme.typography.headlineMedium.copy(
                    fontWeight = FontWeight.ExtraBold
                ),
                color = QiroaatColors.ink,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(12.dp))

            Text(
                text = "Data ini membantu Qiroaat menyesuaikan ukuran huruf dan ritme belajar agar lebih nyaman.",
                style = MaterialTheme.typography.bodyLarge,
                color = QiroaatColors.primaryDark,
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(horizontal = 8.dp)
            )

            Spacer(modifier = Modifier.height(32.dp))

            QiroaatCard(
                backgroundColor = QiroaatColors.surface,
                contentPadding = PaddingValues(20.dp)
            ) {
                Column(
                    verticalArrangement = Arrangement.spacedBy(24.dp)
                ) {
                    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                        FieldSectionTitle(number = "1", title = "Nama panggilan anak")

                        OutlinedTextField(
                            value = name,
                            onValueChange = { name = it },
                            placeholder = {
                                Text(
                                    text = "Contoh: Aisyah",
                                    style = MaterialTheme.typography.bodyLarge,
                                    color = QiroaatColors.outline.copy(alpha = 0.6f)
                                )
                            },
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(16.dp),
                            textStyle = MaterialTheme.typography.bodyLarge.copy(
                                fontWeight = FontWeight.Normal,
                                color = QiroaatColors.ink
                            ),
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedBorderColor = QiroaatColors.ink,
                                unfocusedBorderColor = QiroaatColors.outline.copy(alpha = 0.3f),
                                focusedContainerColor = QiroaatColors.surfaceAlt,
                                unfocusedContainerColor = QiroaatColors.surfaceAlt,
                                cursorColor = QiroaatColors.ink
                            ),
                            keyboardOptions = KeyboardOptions(
                                capitalization = KeyboardCapitalization.Words,
                                imeAction = ImeAction.Done
                            ),
                            keyboardActions = KeyboardActions(
                                onDone = { focusManager.clearFocus() }
                            ),
                            singleLine = true
                        )
                    }

                    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                        FieldSectionTitle(number = "2", title = "Rentang usia")

                        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                            AgeGroup.entries.forEach { ageGroup ->
                                AgeGroupChip(
                                    ageGroup = ageGroup,
                                    isSelected = selectedAge == ageGroup,
                                    onClick = {
                                        selectedAge = ageGroup
                                        focusManager.clearFocus()
                                    }
                                )
                            }
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            Text(
                text = "Sebagai catatan: data ini hanya digunakan untuk menyesuaikan pembelajaran, bukan bagian dari diagnosis medis.",
                style = MaterialTheme.typography.bodySmall.copy(lineHeight = 18.sp),
                color = QiroaatColors.outline,
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(horizontal = 16.dp)
            )

            Spacer(modifier = Modifier.height(32.dp))
        }

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 24.dp)
                .padding(bottom = 24.dp, top = 8.dp)
        ) {
            QiroaatButton(
                text = "Lanjut ke Cek Awal",
                onClick = onComplete,
                enabled = name.isNotBlank() && selectedAge != null
            )
        }
    }
}

@Composable
private fun StepBadge() {
    Box(
        modifier = Modifier
            .background(QiroaatColors.secondaryBlue.copy(alpha = 0.2f), RoundedCornerShape(24.dp))
            .border(1.5.dp, QiroaatColors.secondaryDark.copy(alpha = 0.25f), RoundedCornerShape(24.dp))
            .padding(horizontal = 16.dp, vertical = 8.dp),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = "Langkah 1 dari 2",
            style = MaterialTheme.typography.labelLarge.copy(
                fontWeight = FontWeight.Bold
            ),
            color = QiroaatColors.ink
        )
    }
}

@Composable
private fun FieldSectionTitle(number: String, title: String) {
    Row(
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(28.dp)
                .background(QiroaatColors.primaryYellow, CircleShape)
                .border(1.5.dp, QiroaatColors.primaryDark.copy(alpha = 0.25f), CircleShape)
                .clip(CircleShape),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = number,
                style = MaterialTheme.typography.labelMedium.copy(
                    fontWeight = FontWeight.ExtraBold
                ),
                color = QiroaatColors.ink
            )
        }

        Text(
            text = title,
            style = MaterialTheme.typography.titleMedium.copy(
                fontWeight = FontWeight.Bold
            ),
            color = QiroaatColors.ink
        )
    }
}

@Composable
private fun AgeGroupChip(
    ageGroup: AgeGroup,
    isSelected: Boolean,
    onClick: () -> Unit
) {
    val interactionSource = remember { MutableInteractionSource() }
    val shape = RoundedCornerShape(16.dp)

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(64.dp)
            .background(
                color = if (isSelected) QiroaatColors.primaryYellow.copy(alpha = 0.34f) else QiroaatColors.surfaceAlt,
                shape = shape
            )
            .border(
                width = if (isSelected) 2.dp else 1.dp,
                color = if (isSelected) QiroaatColors.primaryYellow else QiroaatColors.outline.copy(alpha = 0.2f),
                shape = shape
            )
            .clip(shape)
            .clickable(
                interactionSource = interactionSource,
                indication = null,
                onClick = onClick
            )
            .padding(horizontal = 20.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = ageGroup.label,
            style = MaterialTheme.typography.bodyLarge.copy(
                fontWeight = FontWeight.Normal
            ),
            color = QiroaatColors.ink
        )

        Box(
            modifier = Modifier
                .size(20.dp)
                .background(
                    color = if (isSelected) QiroaatColors.primaryYellow else Color.Transparent,
                    shape = CircleShape
                )
                .border(
                    width = 2.dp,
                    color = if (isSelected) QiroaatColors.primaryYellow else QiroaatColors.outline.copy(alpha = 0.4f),
                    shape = CircleShape
                )
        )
    }
}
