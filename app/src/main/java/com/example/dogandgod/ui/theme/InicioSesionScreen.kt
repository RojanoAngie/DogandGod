package com.example.dogandgod.ui.theme

import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview

@Composable
fun InicioSesionScreen(
    onLoginSuccess: () -> Unit
) {
    Inicio(
        onLoginSuccess = onLoginSuccess
    )
}

@Preview(showSystemUi = true)
@Composable
fun InicioSesionPreview() {
    DogandGodTheme {
        InicioSesionScreen(onLoginSuccess = {})
    }
}
