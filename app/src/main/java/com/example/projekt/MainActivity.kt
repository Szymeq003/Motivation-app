package com.example.projekt

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.example.projekt.ui.screens.MotivationScreen

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            MotivationScreen(
                onShowToast = {
                    Toast.makeText(
                        this,
                        getString(R.string.toast_message),
                        Toast.LENGTH_SHORT
                    ).show()
                }
            )
        }
    }
}
