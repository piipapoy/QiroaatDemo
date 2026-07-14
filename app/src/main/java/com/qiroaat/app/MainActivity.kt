package com.qiroaat.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import com.qiroaat.app.core.theme.QiroaatColors
import com.qiroaat.app.core.theme.QiroaatTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            QiroaatTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = QiroaatColors.paper
                ) {
                    QiroaatApp()
                }
            }
        }
    }
}
