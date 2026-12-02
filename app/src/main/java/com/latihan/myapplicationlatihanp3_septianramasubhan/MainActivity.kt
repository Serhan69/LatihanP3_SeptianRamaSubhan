package com.latihan.myapplicationlatihanp3_septianramasubhan

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import com.latihan.myapplicationlatihanp3_septianramasubhan.ui.theme.MyApplicationLatihanP3_SeptianRamaSubhanTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyApplicationLatihanP3_SeptianRamaSubhanTheme {
                Surface(
                    modifier = Modifier.fillMaxSize()
                ) {
                    CatalogScreen()
                }
            }
        }
    }
}
