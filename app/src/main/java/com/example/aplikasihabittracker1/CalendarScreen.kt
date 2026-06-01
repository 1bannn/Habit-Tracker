package com.example.aplikasihabittracker1

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowLeft
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import java.util.Calendar

val monthNames = listOf(
    "January", "February", "March", "April",
    "May", "June", "July", "August",
    "September", "October", "November", "December"
)

val dayLabels = listOf("Sun", "Mon", "Tue", "Wed", "Thu", "Fri", "Sat")

@Composable
fun CalendarScreen(navController: NavController) {
    val today = Calendar.getInstance()
    var currentMonth by remember { mutableStateOf(today.get(Calendar.MONTH)) }
    var currentYear  by remember { mutableStateOf(today.get(Calendar.YEAR)) }
    var selectedDay  by remember { mutableStateOf(today.get(Calendar.DAY_OF_MONTH)) }

    val backgroundBrush = when (ThemeState.selectedTheme) {
        "Pita"    -> Brush.linearGradient(listOf(Color(0xFFFFF0F0), Color(0xFFFFF0F0)))
        "Bintang" -> Brush.linearGradient(listOf(Color(0xFF9AA0AD), Color(0xFF9AA0AD)))
        else      -> Brush.linearGradient(listOf(Color.White, Color.White))
    }

    val titleColor = when (ThemeState.selectedTheme) {
        "Bintang" -> Color.White
        else      -> Color.Black
    }

    val calendarCardColor = when (ThemeState.selectedTheme) {
        "Pita"    -> Color.White.copy(alpha = 0.80f)
        "Bintang" -> Color.White.copy(alpha = 0.20f)
        else      -> Color.White
    }

    val accentColor = when (ThemeState.selectedTheme) {
        "Pita"    -> Color(0xFFE8A0A0)
        "Bintang" -> Color(0xFF2952A3)
        else      -> OrangePrimary
    }

    Scaffold(
        containerColor = Color.Transparent,
        bottomBar = { BottomNavBar(navController) }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(brush = backgroundBrush)
        ) {
            PatternOverlay(theme = ThemeState.selectedTheme)

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
                    .padding(horizontal = 24.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Spacer(Modifier.height(24.dp))

                Text(
                    text = "CALENDAR",
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Black,
                    color = titleColor
                )

                Spacer(Modifier.height(24.dp))

                // Calendar card
                Card(
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(containerColor = calendarCardColor),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        // Month navigation
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            IconButton(onClick = {
                                if (currentMonth == 0) {
                                    currentMonth = 11
                                    currentYear--
                                } else currentMonth--
                            }) {
                                Icon(
                                    Icons.AutoMirrored.Filled.KeyboardArrowLeft,
                                    contentDescription = "Previous",
                                    tint = titleColor
                                )
                            }

                            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                Text(
                                    text = monthNames[currentMonth],
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 16.sp,
                                    color = titleColor
                                )
                                Text(
                                    text = currentYear.toString(),
                                    fontSize = 14.sp,
                                    color = titleColor.copy(alpha = 0.7f)
                                )
                            }

                            IconButton(onClick = {
                                if (currentMonth == 11) {
                                    currentMonth = 0
                                    currentYear++
                                } else currentMonth++
                            }) {
                                Icon(
                                    Icons.AutoMirrored.Filled.KeyboardArrowRight,
                                    contentDescription = "Next",
                                    tint = titleColor
                                )
                            }
                        }

                        Spacer(Modifier.height(8.dp))

                        // Day labels
                        Row(modifier = Modifier.fillMaxWidth()) {
                            dayLabels.forEach { day ->
                                Text(
                                    text = day,
                                    modifier = Modifier.weight(1f),
                                    textAlign = TextAlign.Center,
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.SemiBold,
                                    color = titleColor.copy(alpha = 0.6f)
                                )
                            }
                        }

                        Spacer(Modifier.height(8.dp))

                        // Calendar days grid
                        val daysInMonth = getDaysInMonth(currentMonth, currentYear)
                        val firstDayOfWeek = getFirstDayOfWeek(currentMonth, currentYear)
                        val totalCells = firstDayOfWeek + daysInMonth
                        val rows = Math.ceil(totalCells / 7.0).toInt()

                        for (row in 0 until rows) {
                            Row(modifier = Modifier.fillMaxWidth()) {
                                for (col in 0..6) {
                                    val cellIndex = row * 7 + col
                                    val day = cellIndex - firstDayOfWeek + 1

                                    val isToday = day == today.get(Calendar.DAY_OF_MONTH) &&
                                            currentMonth == today.get(Calendar.MONTH) &&
                                            currentYear == today.get(Calendar.YEAR)

                                    val isSelected = day == selectedDay

                                    Box(
                                        contentAlignment = Alignment.Center,
                                        modifier = Modifier
                                            .weight(1f)
                                            .aspectRatio(1f)
                                            .padding(2.dp)
                                            .clip(CircleShape)
                                            .background(
                                                when {
                                                    isSelected && day in 1..daysInMonth -> accentColor
                                                    isToday && !isSelected -> accentColor.copy(alpha = 0.2f)
                                                    else -> Color.Transparent
                                                }
                                            )
                                            .then(
                                                if (day in 1..daysInMonth)
                                                    Modifier.clickable { selectedDay = day }
                                                else Modifier
                                            )
                                    ) {
                                        if (day in 1..daysInMonth) {
                                            Text(
                                                text = day.toString(),
                                                fontSize = 13.sp,
                                                color = when {
                                                    isSelected -> Color.White
                                                    isToday    -> accentColor
                                                    else       -> titleColor
                                                },
                                                fontWeight = if (isSelected || isToday)
                                                    FontWeight.Bold else FontWeight.Normal,
                                                textAlign = TextAlign.Center
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

fun getDaysInMonth(month: Int, year: Int): Int {
    val cal = Calendar.getInstance()
    cal.set(year, month, 1)
    return cal.getActualMaximum(Calendar.DAY_OF_MONTH)
}

fun getFirstDayOfWeek(month: Int, year: Int): Int {
    val cal = Calendar.getInstance()
    cal.set(year, month, 1)
    return cal.get(Calendar.DAY_OF_WEEK) - 1
}