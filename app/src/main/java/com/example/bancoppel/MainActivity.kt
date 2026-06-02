package com.example.bancoppel

import android.content.Intent
import android.os.Bundle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.biometric.BiometricPrompt
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.core.content.ContextCompat
import androidx.fragment.app.FragmentActivity
import com.example.bancoppel.ui.theme.BancoppelTheme

class MainActivity : FragmentActivity() {

    private var authMessage by mutableStateOf("")
    private var isAuthSuccess by mutableStateOf(false)
    private var isForcedCancel = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val executor = ContextCompat.getMainExecutor(this)

        // Definimos el prompt primero para poder referenciarlo
        lateinit var biometricPrompt: BiometricPrompt

        biometricPrompt = BiometricPrompt(this, executor,
            object : BiometricPrompt.AuthenticationCallback() {

                override fun onAuthenticationError(errorCode: Int, errString: CharSequence) {
                    super.onAuthenticationError(errorCode, errString)

                    // Si nosotros cerramos el escáner a la fuerza, ignoramos este callback para no sobreescribir el mensaje
                    if (isForcedCancel) {
                        isForcedCancel = false
                        return
                    }

                    when (errorCode) {
                        // Caso 2: Error cuando se cancela
                        BiometricPrompt.ERROR_NEGATIVE_BUTTON,
                        BiometricPrompt.ERROR_USER_CANCELED -> {
                            authMessage = "ERROR: Intente de nuevo"
                        }
                        // Caso 3: Ayuda (Timeout o errores de hardware que actúan como ayuda)
                        else -> {
                            authMessage = "AYUDA: Vuelve a escanear de nuevo"
                        }
                    }
                    isAuthSuccess = false
                }

                override fun onAuthenticationSucceeded(result: BiometricPrompt.AuthenticationResult) {
                    super.onAuthenticationSucceeded(result)
                    isAuthSuccess = true
                    authMessage = "¡Escaneo de huella dactilar exitoso! \n Iniciando sesión…"
                }

                override fun onAuthenticationFailed() {
                    super.onAuthenticationFailed()
                    // Caso 1: Failed (No coincide). Forzamos el cierre del escáner.
                    authMessage = "Escaneo fallido, huella dactilar no registrada"
                    isAuthSuccess = false
                    isForcedCancel = true
                    biometricPrompt.cancelAuthentication()
                }
            })

        val promptInfo = BiometricPrompt.PromptInfo.Builder()
            .setTitle("Inicio de sesión biométrico")
            .setSubtitle("Usa tu huella dactilar para ingresar a BanCoppel")
            .setNegativeButtonText("Cancelar")
            .build()

        setContent {
            BancoppelTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    LoginScreen(
                        onLoginClick = { 
                            authMessage = "" // Limpiamos mensajes anteriores
                            biometricPrompt.authenticate(promptInfo) 
                        },
                        authMessage = authMessage,
                        isAuthSuccess = isAuthSuccess,
                        onTransitionComplete = {
                            val intent = Intent(this@MainActivity, ResultadoActivity::class.java)
                            startActivity(intent)
                        }
                    )
                }
            }
        }
    }
}
