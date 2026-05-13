package com.example.vidyavahini

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.example.vidyavahini.ui.theme.VidyavahiniTheme
import com.google.firebase.FirebaseApp

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Firebase Initialize
        FirebaseApp.initializeApp(this)

        setContent {
            VidyavahiniTheme {
                AppNavigation()
            }
        }
    }
}