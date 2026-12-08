package com.tamogr.fprecursos.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.tamogr.fprecursos.ui.theme.FondoGeneral
import androidx.compose.material3.Surface // Para establecer el fondo de la pantalla
// Importamos el componente que contiene el logotipo y los textos de la cabecera.
import com.tamogr.fprecursos.ui.components.CabeceraApp
// Importamos el componente de la tarjeta de bienvenida.
import com.tamogr.fprecursos.ui.components.TarjetaBienvenida
// Importamos el componente del buscador de ciclos.
import com.tamogr.fprecursos.ui.components.BuscadorCiclos
// Importamos el título de la sección de ciclos destacados.
import com.tamogr.fprecursos.ui.components.TituloSeccion
// Importamos la lista de ciclos que hemos preparado.
import com.tamogr.fprecursos.data.ciclosDestacados
// Importamos el componente que muestra las tarjetas de los ciclos.
import com.tamogr.fprecursos.ui.components.ListaCiclosDestacados
// Permite que la pantalla se pueda desplazar verticalmente.
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
// Permite crear una estructura de pantalla con zonas fijas.
import androidx.compose.material3.Scaffold
// Importamos nuestra barra de navegación inferior.
import com.tamogr.fprecursos.ui.components.BarraNavegacionInferior

@Composable
fun PantallaInicio() {

    // Scaffold permite mantener la barra inferior fija.
    Scaffold(
        bottomBar = {
            // Mostramos la barra en la parte inferior.
            BarraNavegacionInferior()
        },
        containerColor = FondoGeneral
    ) { paddingInterior ->

        // Aquí colocamos el contenido principal de Inicio.
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingInterior) // Reservamos espacio para la barra inferior.
                .verticalScroll(rememberScrollState())
                .padding(20.dp)
        ) {

            // Mantenemos los componentes que ya teníamos.
            CabeceraApp()

            Spacer(modifier = Modifier.height(24.dp))

            TarjetaBienvenida()

            Spacer(modifier = Modifier.height(20.dp))

            BuscadorCiclos()

            Spacer(modifier = Modifier.height(24.dp))

            TituloSeccion()

            Spacer(modifier = Modifier.height(12.dp))

            ListaCiclosDestacados(ciclos = ciclosDestacados)
        }
    }
}