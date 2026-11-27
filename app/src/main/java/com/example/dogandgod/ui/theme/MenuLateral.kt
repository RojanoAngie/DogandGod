package com.example.dogandgod.ui.theme

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.AddCircle
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.CrueltyFree
import androidx.compose.material.icons.filled.Home
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp


@Composable
fun Menu(
    modifier: Modifier
){
    Column(
        modifier = Modifier.padding(36.dp)
    ) {
        Row(
            modifier = Modifier.padding(36.dp)
        ){
            Icon(imageVector = Icons.Filled.Home,
                contentDescription = "Account Circle")

            Text("Inicio")
        }
        Row(modifier = Modifier.padding(36.dp)){
            Icon(imageVector = Icons.Filled.AccountCircle,
                contentDescription = "Home")

            Text("Mi perfil")
        }
        Row(modifier = Modifier.padding(36.dp)){
            Icon(imageVector = Icons.Filled.CrueltyFree,
                contentDescription = "Altas")

            Text("Mis mascotas")
        }
        Row(modifier = Modifier.padding(36.dp)){
            Icon(imageVector = Icons.Filled.CalendarMonth,
                contentDescription = "Altas")

            Text("Citas")
        }
    }
}

@Preview(showSystemUi = true)
@Composable
fun AppPreview() {
    DogandGodTheme {
        Menu(modifier = Modifier)
    }

}
