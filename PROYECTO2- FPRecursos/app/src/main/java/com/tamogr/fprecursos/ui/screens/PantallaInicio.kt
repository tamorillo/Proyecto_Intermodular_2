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
import com.tamogr.fprecursos.data.Familia
// Importamos la pantalla que muestra las familias profesionales.
import com.tamogr.fprecursos.ui.screens.PantallaFamilias
// Importamos los módulos de ejemplo del ciclo DAM.
import com.tamogr.fprecursos.data.modulosDAM
// Importamos la pantalla que muestra los módulos.
import com.tamogr.fprecursos.ui.screens.PantallaModulos
// Importamos los módulos del ciclo SMR.
import com.tamogr.fprecursos.data.modulosSMR
// Importamos los módulos del ciclo de Informática de Oficina.
import com.tamogr.fprecursos.data.modulosBasicaInformatica
// Importamos la lista de módulos del ciclo DAW.
import com.tamogr.fprecursos.data.modulosDAW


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

    // Guardamos si el usuario está consultando los módulos de un ciclo.
    var mostrandoModulos by remember {
        mutableStateOf(false)
    }

    // Guardamos qué sección de la aplicación está seleccionada.
    var opcionSeleccionada by remember {
        mutableStateOf("Inicio")
    }
    // Guardamos si el usuario está consultando las familias o los ciclos.
    var mostrandoCiclos by remember {
        mutableStateOf(false)
    }

    // Guardamos la familia profesional que ha seleccionado el usuario.
    var familiaSeleccionada by remember {
        mutableStateOf<Familia?>(null)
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

        // Organizamos las diferentes pantallas de la aplicación.
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingInterior)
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
            // Comprobamos si el usuario ha seleccionado la sección Módulos.
            if (opcionSeleccionada == "Módulos") {

                // PRIMER NIVEL: mostramos los módulos del ciclo seleccionado.
                if (mostrandoModulos) {

                    // Comprobamos que hay un ciclo seleccionado.
                    cicloSeleccionado?.let { ciclo ->

                        // Mostramos la pantalla con los módulos del ciclo.
                        PantallaModulos(
                            ciclo = ciclo,

                            // Seleccionamos la lista de módulos según el ciclo elegido.
                            modulos = when (ciclo.id) {

                                // Si el ciclo seleccionado es DAM, mostramos sus módulos.
                                "dam" -> modulosDAM

                                // Si el ciclo seleccionado es SMR, mostramos sus módulos.
                                "smr" -> modulosSMR

                                // Si el ciclo seleccionado es Informática de Oficina, mostramos sus módulos.
                                "fp_basica_informatica" -> modulosBasicaInformatica

                                // Si el ciclo seleccionado es DAW, mostramos sus módulos.
                                "daw" -> modulosDAW

                                // Si no tenemos datos del ciclo, mostramos una lista vacía.
                                else -> emptyList()
                            },

                            // Al pulsar volver, regresamos a la lista de ciclos.
                            alVolver = {
                                mostrandoModulos = false
                            }
                        )
                    }

                } else if (!mostrandoCiclos) {

                    // SEGUNDO NIVEL: mostramos las familias profesionales.
                    PantallaFamilias(
                        // Recibimos la familia que ha seleccionado el usuario.
                        alSeleccionarFamilia = { familia ->
                            familiaSeleccionada = familia

                            // Indicamos que ahora queremos mostrar los ciclos.
                            mostrandoCiclos = true
                        }
                    )

                } else {

                    // TERCER NIVEL: mostramos los ciclos formativos.
                    PantallaCiclos(
                        // Enviamos la lista de ciclos que queremos mostrar.
                        ciclos = ciclosDestacados,

                        // Indicamos qué ciclo está seleccionado.
                        cicloSeleccionado = cicloSeleccionado,

                        // Indicamos qué hacer cuando se pulse la flecha.
                        alVolver = {
                            // Volvemos a mostrar las familias.
                            mostrandoCiclos = false

                            // Limpiamos la familia seleccionada.
                            familiaSeleccionada = null
                        },

                        // Al seleccionar un ciclo, guardamos cuál ha elegido el usuario.
                        alSeleccionarCiclo = { ciclo ->

                            // Guardamos el ciclo que ha seleccionado el usuario.
                            cicloSeleccionado = ciclo

                            // Indicamos que queremos mostrar sus módulos.
                            mostrandoModulos = true
                        }
                    )
                }
            }

            // Comprobamos si el usuario ha seleccionado Recursos.
            if (opcionSeleccionada == "Recursos") {

                // Mostramos un mensaje provisional hasta desarrollar esta sección.
                Text(text = "Próximamente: recursos educativos")
            }
        }
    }
}
