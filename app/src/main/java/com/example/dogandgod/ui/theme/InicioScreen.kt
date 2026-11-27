package com.example.dogandgod.ui.theme

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material.icons.filled.MedicalServices
import androidx.compose.material.icons.filled.Pets
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material.icons.filled.Vaccines
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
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
fun InicioScreen(
    modifier: Modifier = Modifier,
    onIrACitas: () -> Unit = {},
    onIrAMascotas: () -> Unit = {},
    onIrAPerfil: () -> Unit = {}
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(AzulFondo)
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // 1. Accesos Rápidos (arrancan limpio debajo de Cabeza)
        Text(
            text = "ACCESOS RÁPIDOS",
            fontSize = 13.sp,
            fontWeight = FontWeight.Bold,
            color = Color.Gray,
            letterSpacing = 0.8.sp
        )

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            TarjetaAccesoRapido(
                titulo = "Mis Mascotas",
                subtitulo = "Carnet y salud",
                icono = Icons.Default.Pets,
                onClick = onIrAMascotas,
                modifier = Modifier.weight(1f)
            )
            TarjetaAccesoRapido(
                titulo = "Agendar Cita",
                subtitulo = "Ver calendario",
                icono = Icons.Default.CalendarMonth,
                onClick = onIrACitas,
                modifier = Modifier.weight(1f)
            )
            TarjetaAccesoRapido(
                titulo = "Mi Perfil",
                subtitulo = "Datos tutor",
                icono = Icons.Default.AccountCircle,
                onClick = onIrAPerfil,
                modifier = Modifier.weight(1f)
            )
        }

        // 2. Tarjeta de Próxima Cita
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "PRÓXIMA CITA",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = AzulEncabezado
                    )
                    Icon(
                        imageVector = Icons.Default.Schedule,
                        contentDescription = null,
                        tint = AzulEncabezado
                    )
                }

                HorizontalDivider()

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(12.dp))
                        .background(AzulFondo)
                        .padding(12.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Column(
                        modifier = Modifier.weight(1f),
                        verticalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Text(
                            text = "Sin citas próximas",
                            fontWeight = FontWeight.Bold,
                            fontSize = 15.sp,
                            color = Color.Black
                        )
                        Text(
                            text = "Horario de atención: 09:00 a 15:40",
                            fontSize = 12.sp,
                            color = Color.DarkGray
                        )
                    }

                    Spacer(modifier = Modifier.width(8.dp))

                    Button(
                        onClick = onIrACitas,
                        colors = ButtonDefaults.buttonColors(containerColor = AzulEncabezado),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Text("Agendar", color = Color.White, fontSize = 13.sp)
                    }
                }
            }
        }

        // 3. Tarjeta de Resumen de Mascota
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .clickable { onIrAMascotas() },
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "MASCOTA REGISTRADA",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = AzulEncabezado
                    )
                    Icon(
                        imageVector = Icons.Default.ChevronRight,
                        contentDescription = "Ver mascota",
                        tint = Color.Gray
                    )
                }

                HorizontalDivider()

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Image(
                        painter = painterResource(id = R.drawable.ic_launcher_foreground),
                        contentDescription = "Foto Mascota",
                        modifier = Modifier
                            .size(64.dp)
                            .clip(CircleShape)
                            .background(AzulFondo),
                        contentScale = ContentScale.Fit
                    )

                    Spacer(modifier = Modifier.width(12.dp))

                    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        Text(
                            text = "Nombre mascota: ---",
                            fontWeight = FontWeight.Bold,
                            fontSize = 15.sp
                        )
                        Text(
                            text = "Especie / Raza: ---",
                            fontSize = 13.sp,
                            color = Color.Gray
                        )
                        Text(
                            text = "Toca para ver expediente médico",
                            fontSize = 12.sp,
                            color = AzulEncabezado,
                            fontWeight = FontWeight.Medium
                        )
                    }
                }
            }
        }

        // 4. Servicios Disponibles
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Text(
                    text = "NUESTROS SERVICIOS",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = AzulEncabezado
                )

                HorizontalDivider()

                FilaServicio(
                    titulo = "Consulta Médica y Revisión",
                    encargado = "Atendido por Médico General",
                    icono = Icons.Default.MedicalServices
                )
                FilaServicio(
                    titulo = "Vacunación",
                    encargado = "Esquema preventivo - Personal médico",
                    icono = Icons.Default.Vaccines
                )
                FilaServicio(
                    titulo = "Estética Canina y Felina",
                    encargado = "Baño y corte - Encargado de Estética",
                    icono = Icons.Default.Pets
                )
            }
        }
    }
}

@Composable
private fun TarjetaAccesoRapido(
    titulo: String,
    subtitulo: String,
    icono: ImageVector,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.clickable { onClick() },
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(42.dp)
                    .clip(CircleShape)
                    .background(AzulFondo),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = icono,
                    contentDescription = titulo,
                    tint = AzulEncabezado,
                    modifier = Modifier.size(22.dp)
                )
            }
            Text(
                text = titulo,
                fontWeight = FontWeight.Bold,
                fontSize = 12.sp,
                color = Color.Black,
                maxLines = 1
            )
            Text(
                text = subtitulo,
                fontSize = 10.sp,
                color = Color.Gray,
                maxLines = 1
            )
        }
    }
}

@Composable
private fun FilaServicio(
    titulo: String,
    encargado: String,
    icono: ImageVector
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(12.dp))
            .background(AzulFondo)
            .padding(12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            imageVector = icono,
            contentDescription = null,
            tint = AzulEncabezado,
            modifier = Modifier.size(24.dp)
        )
        Spacer(modifier = Modifier.width(12.dp))
        Column {
            Text(
                text = titulo,
                fontWeight = FontWeight.SemiBold,
                fontSize = 14.sp,
                color = Color.Black
            )
            Text(
                text = encargado,
                fontSize = 12.sp,
                color = Color.DarkGray
            )
        }
    }
}

@Preview(showSystemUi = true)
@Composable
fun InicioScreenPreview() {
    DogandGodTheme {
        InicioScreen()
    }
}