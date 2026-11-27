package com.example.dogandgod.ui.theme.componentes

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.AddCircle
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.Construction
import androidx.compose.material.icons.filled.CrueltyFree
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.Home
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.NavigationDrawerItem
import androidx.compose.material3.NavigationDrawerItemDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.dogandgod.ui.theme.model.PantallasMenu

@Composable
fun MenuLateral(
    pantallaActual: PantallasMenu,
    onSeleccionarPantalla: (PantallasMenu) -> Unit,
    modifier: Modifier = Modifier
) {
    ModalDrawerSheet(modifier = modifier) {
        // Encabezado
        Text(
            text = "Menu Aplicacion",
            style = MaterialTheme.typography.titleLarge,
            modifier = Modifier.padding(horizontal = 24.dp, vertical = 20.dp)
        )

        HorizontalDivider(
            modifier = Modifier.padding(bottom = 12.dp)
        )

        // Opciones del menú
        PantallasMenu.entries.forEach { pantallasMenu ->
            val icono = when (pantallasMenu) {
                PantallasMenu.INICIO -> Icons.Filled.Home
                PantallasMenu.PERFIL -> Icons.Filled.AccountCircle
                PantallasMenu.MASCOTAS -> Icons.Filled.CrueltyFree
                PantallasMenu.CITAS -> Icons.Filled.CalendarMonth
                PantallasMenu.CONFIGURACION -> Icons.Filled.Construction
            }

            NavigationDrawerItem(
                label = { Text(pantallasMenu.titulo) },
                selected = pantallaActual == pantallasMenu,
                onClick = { onSeleccionarPantalla(pantallasMenu) },
                icon = {
                    Icon(
                        imageVector = icono,
                        contentDescription = pantallasMenu.titulo
                    )
                },
                modifier = Modifier.padding(NavigationDrawerItemDefaults.ItemPadding)
            )
        }
    } //
}