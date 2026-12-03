package com.example.dogandgod.ui.theme.componentes

import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation

@Composable
fun FormualrioRegistro(
    email: String = "",
    password: String = "",
    mostrarPwd: Boolean,
    icono: Int,
    onEmailChange: (String) -> Unit = {},
    onPwdChange: (String) -> Unit = {},
    onMostrarPwdChange: () -> Unit = {},
    modifier: Modifier = Modifier
) {
    OutlinedTextField(
        value = email,
        onValueChange = onEmailChange,
        label = { Text("Nombre usuario") }
    )
    OutlinedTextField(
        value = password,
        onValueChange = onPwdChange,
        label = { Text("conatraseña") },
        visualTransformation = if (mostrarPwd) VisualTransformation.None else PasswordVisualTransformation(),
        trailingIcon = {
            IconButton(onClick = onMostrarPwdChange) {
                Icon(
                    painter = painterResource(icono),
                    contentDescription = "mostrar"
                )
            }
        }
    )
}
