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
// Permite guardar el texto de búsqueda mientras utilizamos la pantalla.
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import com.tamogr.fprecursos.data.Ciclo


@Composable
fun PantallaInicio() {

    // Guardamos el texto que escribe el usuario en el buscador.
    var textoBusqueda by remember { mutableStateOf("") }

    // Obtenemos los ciclos cuyo nombre o identificador coincide con la búsqueda.
    val ciclosFiltrados = ciclosDestacados.filter { ciclo ->

        // Comprobamos si el texto aparece en el nombre del ciclo.
        val coincideNombre = ciclo.nombre.contains(
            textoBusqueda.trim(),
            ignoreCase = true
        )

        // Comprobamos también si aparece en el identificador (dam, smr, daw...).
        val coincideId = ciclo.id.contains(
            textoBusqueda.trim(),
            ignoreCase = true
        )

        // Mostramos el ciclo si coincide el nombre o su identificador.
        coincideNombre || coincideId
    }
    // Guardamos el ciclo que el usuario haya seleccionado.
    var cicloSeleccionado by remember { mutableStateOf<Ciclo?>(null) }

    // Guardamos qué sección de la aplicación está seleccionada.
    var opcionSeleccionada by remember {
        mutableStateOf("Inicio")
    }



    // Scaffold permite mantener la barra inferior fija.
    Scaffold(
        bottomBar = {
            // Enviamos a la barra la opción seleccionada actualmente.
            BarraNavegacionInferior(
                opcionSeleccionada = opcionSeleccionada,

                // Actualizamos la opción cuando el usuario pulsa otra sección.
                alCambiarOpcion = { nuevaOpcion ->
                    opcionSeleccionada = nuevaOpcion
                }
            )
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
            // Comprobamos qué sección ha seleccionado el usuario.
            if (opcionSeleccionada == "Inicio") {

                // Mostramos la cabecera de la aplicación.
                CabeceraApp()

                // Dejamos espacio entre la cabecera y la bienvenida.
                Spacer(modifier = Modifier.height(24.dp))

                // Mostramos la tarjeta de bienvenida.
                TarjetaBienvenida()

                // Dejamos espacio antes del buscador.
                Spacer(modifier = Modifier.height(20.dp))

                // Conectamos el buscador con el texto y su función de actualización.
                BuscadorCiclos(
                    texto = textoBusqueda,
                    alCambiarTexto = { nuevoTexto ->
                        // Actualizamos el texto que escribe el usuario.
                        textoBusqueda = nuevoTexto
                    }
                )

                // Dejamos espacio antes del título de la sección.
                Spacer(modifier = Modifier.height(24.dp))

                // Mostramos el número de ciclos que aparecen tras aplicar el filtro.
                TituloSeccion(numeroCiclos = ciclosFiltrados.size)

                // Dejamos espacio antes de la lista de ciclos.
                Spacer(modifier = Modifier.height(12.dp))

                // Mostramos los ciclos filtrados y recibimos cuál ha seleccionado el usuario.
                ListaCiclosDestacados(
                    ciclos = ciclosFiltrados,
                    alSeleccionarCiclo = { ciclo ->
                        // Guardamos el ciclo que se ha pulsado.
                        cicloSeleccionado = ciclo
                    }
                )
            }
            // Comprobamos si el usuario ha seleccionado Módulos.
            if (opcionSeleccionada == "Módulos") {

                // Mostramos un mensaje provisional hasta desarrollar esta sección.
                Text(text = "Próximamente: consulta de módulos")
            }

                // Comprobamos si el usuario ha seleccionado Recursos.
            if (opcionSeleccionada == "Recursos") {

                // Mostramos un mensaje provisional hasta desarrollar esta sección.
                Text(text = "Próximamente: recursos educativos")
            }
        }

        // Cerramos el contenido del Scaffold.
    }

// Cerramos la función PantallaInicio.
}
