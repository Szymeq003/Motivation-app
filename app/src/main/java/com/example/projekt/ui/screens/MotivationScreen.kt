package com.example.projekt.ui.screens

import androidx.compose.animation.Crossfade
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringArrayResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.projekt.R
import com.example.projekt.ui.components.MotivationButton
import com.example.projekt.ui.components.QuoteCard

@Composable
fun MotivationScreen(onShowToast: () -> Unit) {

    // stan cytatu
    val quotes = stringArrayResource(id = R.array.quotes)
    var currentQuote by remember { mutableStateOf(quotes.random()) }

    var clickCount by rememberSaveable { mutableStateOf(0) }

    val alphaAnim by animateFloatAsState(
        targetValue = 1f,
        animationSpec = tween(600)
    )

    var sleepHours by rememberSaveable { mutableStateOf("") }
    var steps by rememberSaveable { mutableStateOf("") }

    val motivationScore = remember(sleepHours, steps) {
        val sleep = sleepHours.toFloatOrNull() ?: 0f
        val stepCount = steps.toIntOrNull() ?: 0
        (sleep * 10 + stepCount / 100).toInt()
    }

    // layout
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    listOf(Color(0xFF4A90E2), Color(0xFF50E3C2))
                )
            )
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text(
            text = stringResource(id = R.string.title),
            style = MaterialTheme.typography.headlineLarge.copy(color = Color.White)
        )

        Spacer(modifier = Modifier.height(32.dp))

        // karta z cytatem
        QuoteCard(alpha = alphaAnim) {
            Crossfade(
                targetState = currentQuote,
                animationSpec = tween(600)
            ) { quote ->
                Text(
                    text = quote,
                    style = MaterialTheme.typography.bodyLarge,
                    color = Color.DarkGray
                )
            }
        }

        Spacer(modifier = Modifier.height(40.dp))

        // przycisk zmiany cytatu
        MotivationButton(
            text = stringResource(id = R.string.button_text),
            onClick = {
                currentQuote = quotes.random()
                clickCount++
                onShowToast()
            }
        )

        Spacer(modifier = Modifier.height(16.dp))

        // licznik kliknięć
        Text(
            text = "Kliknięcia: $clickCount",
            style = MaterialTheme.typography.titleMedium,
            color = Color.White
        )

        Spacer(modifier = Modifier.height(48.dp))

        Text(
            text = "Twój dzisiejszy wynik",
            style = MaterialTheme.typography.titleLarge,
            color = Color.White
        )

        Spacer(modifier = Modifier.height(16.dp))

        // kalkulator
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(Color.White.copy(alpha = 0.15f), RoundedCornerShape(16.dp))
                .padding(16.dp)
        ) {

            OutlinedTextField(
                value = sleepHours,
                onValueChange = { newValue ->
                    if (newValue.isEmpty() || newValue.toIntOrNull()?.let { it >= 0 } == true) {
                        sleepHours = newValue
                    }
                },
                label = { Text("Ile godzin spałeś?") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
            )


            Spacer(modifier = Modifier.height(8.dp))

            OutlinedTextField(
                value = steps,
                onValueChange = { newValue ->
                    if (newValue.isEmpty() || newValue.toIntOrNull()?.let { it >= 0 } == true) {
                        steps = newValue
                    }
                },
                label = { Text("Ile kroków zrobiłeś?") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
            )


            Spacer(modifier = Modifier.height(16.dp))

            // wynik kalkulatora
            ElevatedCard(
                modifier = Modifier.fillMaxWidth(),
                elevation = CardDefaults.cardElevation(8.dp)
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text("Poziom motywacji:")
                    Text(
                        "$motivationScore / 200",
                        style = MaterialTheme.typography.headlineMedium,
                        color = Color(0xFF4A90E2)
                    )
                }
            }
        }
    }
}
