package com.example.aplikasihabittracker1

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

val days = listOf("Sun", "Mon", "Tue", "Wed", "Thu", "Fri", "Sat")

@Composable
fun HabitCard(
    emoji: String,
    title: String,
    subtitle: String,
    frequency: String = "Everyday",
    cardColor: Color,
    category: String = "",
    viewModel: AppViewModel? = null
) {
    val filledColor = cardColor.darken(0.25f)

    Card(
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = cardColor),
        modifier = Modifier.fillMaxWidth().padding(vertical = 6.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {

            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth()
            ) {
                Box(
                    contentAlignment = Alignment.Center,
                    modifier = Modifier
                        .size(44.dp)
                        .clip(CircleShape)
                        .background(Color.White.copy(alpha = 0.6f))
                ) {
                    Text(text = emoji, fontSize = 22.sp)
                }
                Spacer(Modifier.width(12.dp))
                Column(modifier = Modifier.weight(1f)) {
                    Text(text = title, fontWeight = FontWeight.Bold,
                        fontSize = 15.sp, color = Color.Black)
                    Text(text = subtitle, fontSize = 11.sp, color = Color.Gray)
                }
                Text(text = frequency, fontSize = 11.sp, color = Color.Gray)
            }

            Spacer(Modifier.height(12.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                days.forEach { day ->
                    Text(text = day, fontSize = 10.sp, color = Color.Gray,
                        modifier = Modifier.weight(1f))
                }
            }

            Spacer(Modifier.height(4.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                (0..6).forEach { index ->
                    val key = "${category}_${title}_${index}"
                    val isChecked = viewModel?.habitChecks?.get(key) ?: false
                    CheckCircle(
                        isChecked = isChecked,
                        filledColor = filledColor,
                        onClick = {
                            viewModel?.toggleCheck(category, title, index)
                        }
                    )
                }
            }
        }
    }
}

@Composable
fun CheckCircle(
    isChecked: Boolean,
    filledColor: Color,
    onClick: () -> Unit
) {
    val bgColor by animateColorAsState(
        targetValue = if (isChecked) filledColor else Color.White.copy(alpha = 0.5f),
        animationSpec = tween(300),
        label = "circleColor"
    )
    val borderColor by animateColorAsState(
        targetValue = if (isChecked) filledColor else Color.Gray.copy(alpha = 0.4f),
        animationSpec = tween(300),
        label = "borderColor"
    )
    Box(
        contentAlignment = Alignment.Center,
        modifier = Modifier
            .size(32.dp)
            .clip(CircleShape)
            .background(bgColor)
            .border(1.5.dp, borderColor, CircleShape)
            .clickable { onClick() }
    ) {
        if (isChecked) {
            Icon(
                Icons.Default.Check,
                contentDescription = null,
                tint = Color.White,
                modifier = Modifier.size(18.dp)
            )
        }
    }
}

fun Color.darken(fraction: Float): Color {
    return Color(
        red   = (red   * (1f - fraction)).coerceIn(0f, 1f),
        green = (green * (1f - fraction)).coerceIn(0f, 1f),
        blue  = (blue  * (1f - fraction)).coerceIn(0f, 1f),
        alpha = alpha
    )
}