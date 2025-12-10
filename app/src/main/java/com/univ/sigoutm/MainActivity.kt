package com.univ.sigoutm

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.animation.Crossfade
import androidx.compose.animation.core.tween
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import com.univ.sigoutm.ui.HomeScreen
import com.univ.sigoutm.ui.LoginScreen
import com.univ.sigoutm.ui.SigoViewModel
import com.univ.sigoutm.ui.UiState

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        //pantalla full hd 4k:v
        enableEdgeToEdge(
            statusBarStyle = SystemBarStyle.dark(
                android.graphics.Color.TRANSPARENT
            )
        )
        val viewModel: SigoViewModel by viewModels()

        setContent {
            MaterialTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    val uiState by viewModel.uiState.collectAsState()

                    //manja la animacion entre pantallas
                    Crossfade(
                        targetState = uiState,
                        animationSpec = tween(durationMillis = 500), // Medio segundo de animación suave
                        label = "TransicionPantallas"
                    ) { state ->
                        when (state) {
                            // Si logeamos mostramos el home
                            is UiState.LoggedIn -> {
                                HomeScreen(
                                    usuario = state.usuario,
                                    onLogoutClick = { viewModel.logout() }
                                )
                            }
                            else -> {
                                val isLoading = state is UiState.Loading
                                val errorMsg = (state as? UiState.Error)?.mensaje

                                LoginScreen(
                                    onLoginClick = { user, pass -> viewModel.login(user, pass) },
                                    errorMessage = errorMsg,
                                    isLoading = isLoading
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}