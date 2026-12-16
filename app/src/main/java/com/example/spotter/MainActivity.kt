package com.example.spotter

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.spotter.ui.login.LoginScreen
import com.example.spotter.ui.theme.SpotterTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            SpotterTheme {
                // Ekran 1 od 3: prijava.
                // Kasnije ovdje dolazi navigacija (rang lista teretana, detalji teretane s ocjenom).
                LoginScreen(
                    onLogin = { email, password ->
                        // TODO: prava autentifikacija (Firebase, Supabase, vlastiti API...)
                    },
                    onSignUp = {
                        // TODO: registracija
                    }
                )
            }
        }
    }
}
