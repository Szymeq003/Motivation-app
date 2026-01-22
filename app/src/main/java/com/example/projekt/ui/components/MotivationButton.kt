package com.example.projekt.ui.components

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@Composable
fun MotivationButton(text: String, onClick: () -> Unit) {
    Button(
        onClick = onClick,
        colors = ButtonDefaults.buttonColors(
            containerColor = Color.White,
            contentColor = Color(0xFF4A90E2)
        ),
        modifier = Modifier
            .height(56.dp)
            .fillMaxWidth(0.7f)
    ) {
        Text(text = text, style = MaterialTheme.typography.titleMedium)
    }
}
