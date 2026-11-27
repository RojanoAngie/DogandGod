package com.example.dogandgod

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.FabPosition
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.Scaffold
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.dogandgod.ui.theme.CitasScreen
import com.example.dogandgod.ui.theme.ConfiguracionScreen
import com.example.dogandgod.ui.theme.DogandGodTheme
import com.example.dogandgod.ui.theme.InicioScreen
import com.example.dogandgod.ui.theme.InicioSesionScreen
import com.example.dogandgod.ui.theme.MiMascotaScreen
import com.example.dogandgod.ui.theme.PerfilScreen
import com.example.dogandgod.ui.theme.componentes.BotonFlotante
import com.example.dogandgod.ui.theme.componentes.Cabeza
import com.example.dogandgod.ui.theme.componentes.MenuLateral
import com.example.dogandgod.ui.theme.model.PantallasMenu
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            DogandGodTheme {
                MainApp()
            }
        }
    }
}
@Composable
fun MainApp() {

    var pasoActual by remember { mutableStateOf(1) }

    when (pasoActual) {

        1 -> {
            InicioSesionScreen(
                onLoginSuccess = { pasoActual = 2 }
            )
        }

        2 -> {
            val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
            val scope = rememberCoroutineScope()
            var destinoActual by remember { mutableStateOf(PantallasMenu.INICIO) }

            ModalNavigationDrawer(
                drawerState = drawerState,
                drawerContent = {
                    MenuLateral(
                        pantallaActual = destinoActual, // Corregido para marcar la pantalla activa
                        onSeleccionarPantalla = { nuevaSeccion ->
                            destinoActual = nuevaSeccion
                            scope.launch { drawerState.close() }
                        },
                        modifier = Modifier.padding(24.dp)
                    )
                },
                content = {
                    Scaffold(
                        modifier = Modifier.fillMaxSize(),
                        topBar = {
                            Cabeza(
                                titulo = destinoActual.titulo,
                                onMenuClick = {
                                    scope.launch {
                                        if (drawerState.isClosed) drawerState.open()
                                        else drawerState.close()
                                    }
                                }
                            )
                        },
                        containerColor = MaterialTheme.colorScheme.primaryContainer,
                        floatingActionButton = { BotonFlotante() },
                        floatingActionButtonPosition = FabPosition.End
                    ) { innerPadding ->
                        val contenidoModifier = Modifier
                            .fillMaxSize()
                            .padding(paddingValues = innerPadding)

                        Box(modifier = contenidoModifier) {
                            when (destinoActual) {
                                PantallasMenu.INICIO -> InicioScreen(
                                    onIrACitas = { destinoActual = PantallasMenu.CITAS },
                                    onIrAMascotas = { destinoActual = PantallasMenu.MASCOTAS },
                                    onIrAPerfil = { destinoActual = PantallasMenu.PERFIL }
                                )

                                PantallasMenu.PERFIL -> PerfilScreen()
                                PantallasMenu.MASCOTAS -> MiMascotaScreen()
                                PantallasMenu.CITAS -> CitasScreen()
                                PantallasMenu.CONFIGURACION -> ConfiguracionScreen()
                            }
                        }
                    }
                }
            )

        }
    }
}

@Preview(showSystemUi = true)
@Composable
fun AppPreview() {
    DogandGodTheme {
        MainApp()
    }
}
