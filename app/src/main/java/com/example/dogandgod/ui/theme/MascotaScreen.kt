package com.example.dogandgod.ui.theme

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.dogandgod.R

private val AzulEncabezado = Color(0xFF0CA4D4)
private val AzulFondo = Color(0xFFEFF3FF)

@Composable
fun MiMascotaScreen(modifier: Modifier = Modifier) {
    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .background(AzulFondo)
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            CredencialMascota(modifier = Modifier.fillMaxWidth())
        }
        item {
            CredencialSeccion(
                modifier = Modifier.fillMaxWidth(),
                titulo = "Consultas Realizadas",
                campos = listOf(
                    "Fecha: --/--/----",
                    "Diagnóstico: ---",
                    "Tratamiento: ---"
                )
            )
        }
        item {
            CredencialSeccion(
                modifier = Modifier.fillMaxWidth(),
                titulo = "Procedimientos",
                campos = listOf(
                    "Procedimiento: ---",
                    "Fecha: --/--/----"
                )
            )
        }
        item {
            CredencialSeccion(
                modifier = Modifier.fillMaxWidth(),
                titulo = "Resultados de Laboratorio",
                campos = listOf(
                    "Análisis: ---",
                    "Resultados: ---",
                    "Fecha: --/--/----"
                )
            )
        }
        item {
            CredencialSeccion(
                modifier = Modifier.fillMaxWidth(),
                titulo = "Radiografías",
                campos = listOf(
                    "Radiografía: ---",
                    "Fecha: --/--/----"
                )
            )
        }
    }
}

@Composable
fun CredencialMascota(modifier: Modifier = Modifier) {
    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.White
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {
            Text(
                text = "INFORMACIÓN GENERAL",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = AzulEncabezado
            )

            HorizontalDivider(
                modifier = Modifier.padding(vertical = 10.dp),
                color = AzulFondo
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Text(text = "Nombre mascota: ---", color = Color.DarkGray, fontSize = 14.sp)
                    Text(text = "Nombre tutor: ---", color = Color.DarkGray, fontSize = 14.sp)
                    Text(text = "Especie: ---", color = Color.DarkGray, fontSize = 14.sp)
                    Text(text = "Raza: ---", color = Color.DarkGray, fontSize = 14.sp)
                    Text(text = "Fecha nacimiento: ---", color = Color.DarkGray, fontSize = 14.sp)
                    Text(text = "Sexo: ---", color = Color.DarkGray, fontSize = 14.sp)
                    Text(text = "Esterilizado: ---", color = Color.DarkGray, fontSize = 14.sp)
                    Text(text = "Teléfono: ---", color = Color.DarkGray, fontSize = 14.sp)
                }

                Spacer(modifier = Modifier.width(12.dp))

                Image(
                    painter = painterResource(id = R.drawable.ic_launcher_foreground),
                    contentDescription = "Foto Mascota",
                    modifier = Modifier
                        .height(110.dp)
                        .width(110.dp)
                        .clip(RoundedCornerShape(16.dp))
                        .background(AzulFondo),
                    contentScale = ContentScale.Fit
                )
            }
        }
    }
}

@Composable
fun CredencialSeccion(
    modifier: Modifier = Modifier,
    titulo: String,
    campos: List<String>
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.White
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text(
                text = titulo.uppercase(),
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = AzulEncabezado
            )

            HorizontalDivider(
                modifier = Modifier.padding(bottom = 4.dp),
                color = AzulFondo
            )

            campos.forEach { campo ->
                Text(
                    text = campo,
                    color = Color.DarkGray,
                    fontSize = 14.sp
                )
            }
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun MascotaPreview() {
    DogandGodTheme {
        MiMascotaScreen()
    }
}