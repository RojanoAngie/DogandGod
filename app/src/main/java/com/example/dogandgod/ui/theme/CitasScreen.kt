package com.example.dogandgod.ui.theme

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccessTime
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.CalendarToday
import androidx.compose.material.icons.filled.ChevronLeft
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.MedicalServices
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import java.time.LocalDate
import java.time.YearMonth
import java.time.format.DateTimeFormatter
import java.time.format.TextStyle
import java.util.Locale

private val AzulEncabezado = Color(0xFF0CA4D4)
private val AzulFondo = Color(0xFFEFF3FF)

data class CitaAgendada(
    val fecha: LocalDate,
    val hora: String,
    val procedimiento: String,
    val personalAsignado: String
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CitasScreen() {
    var yearMonthActual by remember { mutableStateOf(YearMonth.now()) }
    var fechaSeleccionada by remember { mutableStateOf<LocalDate?>(LocalDate.now()) }
    var listaCitas by remember { mutableStateOf(listOf<CitaAgendada>()) }
    var mostrarModalAgregar by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(AzulFondo)
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Header
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = AzulEncabezado),
            shape = RoundedCornerShape(16.dp)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(
                        text = "AGENDA VETERINARIA",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White.copy(alpha = 0.85f),
                        letterSpacing = 1.sp
                    )
                    Text(
                        text = "Consultar citas",
                        fontSize = 22.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                }

                Button(
                    onClick = { mostrarModalAgregar = true },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color.White,
                        contentColor = AzulEncabezado
                    ),
                    shape = RoundedCornerShape(20.dp)
                ) {
                    Icon(imageVector = Icons.Default.Add, contentDescription = null)
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(text = "Agregar cita", fontWeight = FontWeight.Bold)
                }
            }
        }

        // Calendario Layout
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
                // Navegación de mes/año
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        IconButton(onClick = { yearMonthActual = yearMonthActual.minusMonths(1) }) {
                            Icon(Icons.Default.ChevronLeft, contentDescription = "Mes anterior")
                        }
                        IconButton(onClick = { yearMonthActual = yearMonthActual.plusMonths(1) }) {
                            Icon(Icons.Default.ChevronRight, contentDescription = "Mes siguiente")
                        }
                    }

                    Text(
                        text = yearMonthActual.month.getDisplayName(TextStyle.FULL, Locale.forLanguageTag("es-ES"))
                            .replaceFirstChar { it.uppercase() } + " " + yearMonthActual.year,
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }

                // Días de la semana
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceAround
                ) {
                    val diasSemana = listOf("Dom", "Lun", "Mar", "Mié", "Jue", "Vie", "Sáb")
                    diasSemana.forEach { dia ->
                        Text(
                            text = dia,
                            modifier = Modifier.weight(1f),
                            textAlign = TextAlign.Center,
                            fontWeight = FontWeight.Bold,
                            fontSize = 13.sp,
                            color = Color.Gray
                        )
                    }
                }

                HorizontalDivider()

                // Grilla de días del mes
                val primerDiaDelMes = yearMonthActual.atDay(1)
                val diaDeLaSemanaInicio = primerDiaDelMes.dayOfWeek.value % 7 // Dom=0, Lun=1...
                val diasEnMes = yearMonthActual.lengthOfMonth()

                val totalCeldas = diaDeLaSemanaInicio + diasEnMes
                val filas = (totalCeldas + 6) / 7

                Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    for (f in 0 until filas) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceAround
                        ) {
                            for (c in 0 until 7) {
                                val indice = f * 7 + c
                                val diaNum = indice - diaDeLaSemanaInicio + 1

                                if (diaNum in 1..diasEnMes) {
                                    val fechaDia = yearMonthActual.atDay(diaNum)
                                    val esSeleccionado = fechaDia == fechaSeleccionada
                                    val tieneCitas = listaCitas.any { it.fecha == fechaDia }

                                    Box(
                                        modifier = Modifier
                                            .weight(1f)
                                            .aspectRatio(1f)
                                            .padding(2.dp)
                                            .clip(CircleShape)
                                            .background(
                                                when {
                                                    esSeleccionado -> AzulEncabezado
                                                    else -> Color.Transparent
                                                }
                                            )
                                            .clickable {
                                                fechaSeleccionada = fechaDia
                                            },
                                        contentAlignment = Alignment.Center
                                    ) {
                                        Column(
                                            horizontalAlignment = Alignment.CenterHorizontally,
                                            verticalArrangement = Arrangement.Center
                                        ) {
                                            Text(
                                                text = diaNum.toString(),
                                                color = if (esSeleccionado) Color.White else Color.Black,
                                                fontWeight = if (esSeleccionado) FontWeight.Bold else FontWeight.Normal,
                                                fontSize = 14.sp
                                            )
                                            if (tieneCitas) {
                                                Box(
                                                    modifier = Modifier
                                                        .size(5.dp)
                                                        .clip(CircleShape)
                                                        .background(if (esSeleccionado) Color.White else AzulEncabezado)
                                                )
                                            }
                                        }
                                    }
                                } else {
                                    Spacer(modifier = Modifier.weight(1f))
                                }
                            }
                        }
                    }
                }

                HorizontalDivider()

                // Footer del calendario
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    OutlinedButton(
                        onClick = {
                            yearMonthActual = YearMonth.now()
                            fechaSeleccionada = LocalDate.now()
                        },
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.CalendarToday,
                            contentDescription = null,
                            modifier = Modifier.size(16.dp)
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(text = "Hoy", fontSize = 12.sp)
                    }

                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Box(
                            modifier = Modifier
                                .size(8.dp)
                                .clip(CircleShape)
                                .background(AzulEncabezado)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = "Fecha con citas",
                            fontSize = 12.sp,
                            color = Color.Gray
                        )
                    }
                }
            }
        }

        // Panel de citas del día seleccionado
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
                        text = fechaSeleccionada?.let {
                            val formatter = DateTimeFormatter.ofPattern("dd 'de' MMMM, yyyy", Locale.forLanguageTag("es-ES"))
                            it.format(formatter)
                        } ?: "Selecciona una fecha",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                        color = AzulEncabezado
                    )
                    Icon(
                        imageVector = Icons.Default.CalendarMonth,
                        contentDescription = null,
                        tint = AzulEncabezado
                    )
                }

                HorizontalDivider()

                val citasDelDia = listaCitas.filter { it.fecha == fechaSeleccionada }

                if (citasDelDia.isEmpty()) {
                    Text(
                        text = "Selecciona un día para ver las citas agendadas.",
                        color = Color.Gray,
                        fontSize = 14.sp,
                        modifier = Modifier.padding(vertical = 4.dp)
                    )
                } else {
                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        citasDelDia.forEach { cita ->
                            Card(
                                modifier = Modifier.fillMaxWidth(),
                                colors = CardDefaults.cardColors(containerColor = AzulFondo),
                                shape = RoundedCornerShape(12.dp)
                            ) {
                                Column(modifier = Modifier.padding(12.dp)) {
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.SpaceBetween
                                    ) {
                                        Text(
                                            text = cita.procedimiento,
                                            fontWeight = FontWeight.Bold,
                                            color = MaterialTheme.colorScheme.primary
                                        )
                                        Text(
                                            text = cita.hora,
                                            fontWeight = FontWeight.SemiBold,
                                            color = AzulEncabezado
                                        )
                                    }
                                    Spacer(modifier = Modifier.height(4.dp))
                                    Text(
                                        text = "Atiende: ${cita.personalAsignado}",
                                        fontSize = 13.sp,
                                        color = Color.DarkGray
                                    )
                                }
                            }
                        }
                    }
                }

                // Botón Agendar Cita
                if (fechaSeleccionada != null) {
                    Spacer(modifier = Modifier.height(4.dp))
                    Button(
                        onClick = { mostrarModalAgregar = true },
                        modifier = Modifier.fillMaxWidth(),
                        colors = ButtonDefaults.buttonColors(containerColor = AzulEncabezado),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.Add,
                            contentDescription = null,
                            tint = Color.White
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = "Agendar cita",
                            color = Color.White,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }
        }
    }

    // Modal para agregar cita
    if (mostrarModalAgregar) {
        DialogAgregarCita(
            fechaInicial = fechaSeleccionada ?: LocalDate.now(),
            onDismiss = { mostrarModalAgregar = false },
            onAgendar = { nuevaCita ->
                listaCitas = listaCitas + nuevaCita
                fechaSeleccionada = nuevaCita.fecha
                mostrarModalAgregar = false
            }
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun DialogAgregarCita(
    fechaInicial: LocalDate,
    onDismiss: () -> Unit,
    onAgendar: (CitaAgendada) -> Unit
) {
    val formatterFecha = DateTimeFormatter.ofPattern("yyyy-MM-dd")
    var fechaTexto by remember { mutableStateOf(fechaInicial.format(formatterFecha)) }

    // Horarios
    val horarios = listOf(
        "09:00 - 09:40",
        "09:40 - 10:20",
        "10:20 - 11:00",
        "11:00 - 11:40",
        "11:40 - 12:20",
        "12:20 - 13:00",
        "13:00 - 13:40",
        "13:40 - 14:20",
        "14:20 - 15:00",
        "15:00 - 15:40"
    )
    var horaSeleccionada by remember { mutableStateOf("") }
    var expandedHora by remember { mutableStateOf(false) }

    // Procedimientos
    val procedimientos = listOf(
        "Consulta Médica",
        "Estética",
        "Revisión",
        "Vacunación",
        "Otro"
    )
    var procedimientoSeleccionado by remember { mutableStateOf(procedimientos.first()) }
    var expandedProcedimiento by remember { mutableStateOf(false) }

    // Asignación automática de personal
    fun obtenerPersonal(proc: String): String {
        return when (proc) {
            "Consulta Médica" -> "Medico General"
            "Estética" -> "Encargado Estetica"
            "Revisión" -> "Medico General"
            "Vacunación" -> "Personal medico"
            "Otro" -> "Personal medico"
            else -> "Personal medico"
        }
    }

    var personalAsignado by remember { mutableStateOf(obtenerPersonal(procedimientoSeleccionado)) }

    Dialog(onDismissRequest = onDismiss) {
        Surface(
            shape = RoundedCornerShape(20.dp),
            color = Color.White,
            tonalElevation = 8.dp,
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .verticalScroll(rememberScrollState())
                    .padding(20.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                // Encabezado del Modal
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text(
                            text = "AGENDA VETERINARIA",
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            color = AzulEncabezado
                        )
                        Text(
                            text = "Agregar nueva cita",
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                    IconButton(onClick = onDismiss) {
                        Icon(Icons.Default.Close, contentDescription = "Cerrar")
                    }
                }

                HorizontalDivider()

                // Campo Fech
                OutlinedTextField(
                    value = fechaTexto,
                    onValueChange = { fechaTexto = it },
                    label = { Text("Fecha") },
                    leadingIcon = { Icon(Icons.Default.CalendarToday, contentDescription = null) },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp),
                    singleLine = true
                )

                // Campo Hora
                ExposedDropdownMenuBox(
                    expanded = expandedHora,
                    onExpandedChange = { expandedHora = !expandedHora }
                ) {
                    OutlinedTextField(
                        value = horaSeleccionada,
                        onValueChange = {},
                        readOnly = true,
                        label = { Text("Hora") },
                        placeholder = { Text("Selecciona un horario") },
                        leadingIcon = { Icon(Icons.Default.AccessTime, contentDescription = null) },
                        trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expandedHora) },
                        modifier = Modifier
                            .fillMaxWidth()
                            .menuAnchor(),
                        shape = RoundedCornerShape(12.dp)
                    )
                    ExposedDropdownMenu(
                        expanded = expandedHora,
                        onDismissRequest = { expandedHora = false }
                    ) {
                        horarios.forEach { hora ->
                            DropdownMenuItem(
                                text = { Text(hora) },
                                onClick = {
                                    horaSeleccionada = hora
                                    expandedHora = false
                                }
                            )
                        }
                    }
                }

                Text(
                    text = "Atención de 09:00 a 15:40, con turnos cada 40 minutos.",
                    fontSize = 11.sp,
                    color = Color.Gray
                )

                // Campo Procedimiento
                ExposedDropdownMenuBox(
                    expanded = expandedProcedimiento,
                    onExpandedChange = { expandedProcedimiento = !expandedProcedimiento }
                ) {
                    OutlinedTextField(
                        value = procedimientoSeleccionado,
                        onValueChange = {},
                        readOnly = true,
                        label = { Text("Procedimiento / Servicio") },
                        leadingIcon = { Icon(Icons.Default.MedicalServices, contentDescription = null) },
                        trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expandedProcedimiento) },
                        modifier = Modifier
                            .fillMaxWidth()
                            .menuAnchor(),
                        shape = RoundedCornerShape(12.dp)
                    )
                    ExposedDropdownMenu(
                        expanded = expandedProcedimiento,
                        onDismissRequest = { expandedProcedimiento = false }
                    ) {
                        procedimientos.forEach { proc ->
                            DropdownMenuItem(
                                text = { Text(proc) },
                                onClick = {
                                    procedimientoSeleccionado = proc
                                    personalAsignado = obtenerPersonal(proc)
                                    expandedProcedimiento = false
                                }
                            )
                        }
                    }
                }

                // Campo Personal Asignado 
                OutlinedTextField(
                    value = personalAsignado,
                    onValueChange = {},
                    readOnly = true,
                    label = { Text("Encargado / Personal Asignado") },
                    leadingIcon = { Icon(Icons.Default.Person, contentDescription = null) },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        disabledContainerColor = AzulFondo,
                        focusedContainerColor = AzulFondo,
                        unfocusedContainerColor = AzulFondo
                    )
                )

                Spacer(modifier = Modifier.height(8.dp))

                // Acciones
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.End,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    TextButton(onClick = onDismiss) {
                        Text("Cerrar", color = Color.Gray)
                    }
                    Spacer(modifier = Modifier.width(8.dp))
                    Button(
                        onClick = {
                            val parsedFecha = try {
                                LocalDate.parse(fechaTexto, formatterFecha)
                            } catch (e: Exception) {
                                fechaInicial
                            }
                            onAgendar(
                                CitaAgendada(
                                    fecha = parsedFecha,
                                    hora = if (horaSeleccionada.isEmpty()) "09:00 - 09:40" else horaSeleccionada,
                                    procedimiento = procedimientoSeleccionado,
                                    personalAsignado = personalAsignado
                                )
                            )
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = AzulEncabezado),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Text("Agendar cita", color = Color.White)
                    }
                }
            }
        }
    }
}

@Preview(showSystemUi = true)
@Composable
fun CitasScreenPreview() {
    DogandGodTheme {
        CitasScreen()
    }
}
