package com.example.dogandgod.ui.theme.componentes

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun Cabeza(
    titulo: String,
    onMenuClick: () -> Unit
){
    TopAppBar( //composable prefrabricado de JetPackCompose
        title= {Text(titulo)},
        navigationIcon = {
            IconButton(onClick = onMenuClick) {
                Icon(Icons.Filled.Menu,
                    contentDescription = "menu") }
        }

    )
}