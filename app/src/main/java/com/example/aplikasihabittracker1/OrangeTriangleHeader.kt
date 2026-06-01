package com.example.aplikasihabittracker1

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.unit.dp

@Composable
fun OrangeTriangleHeader() {
    Canvas(
        modifier = Modifier
            .fillMaxWidth()
            .height(220.dp)
    ) {
        val path = Path().apply {
            moveTo(0f, 0f)                          // top-left
            lineTo(size.width, 0f)                  // top-right
            lineTo(size.width, size.height * 0.7f)  // bottom-right
            lineTo(0f, size.height * 0.2f)          // bottom-left (slanted)
            close()
        }
        drawPath(path, color = Color(0xFFF5A623))
    }
}