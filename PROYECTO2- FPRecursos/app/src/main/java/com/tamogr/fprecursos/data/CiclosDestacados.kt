package com.tamogr.fprecursos.data

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Code
import androidx.compose.material.icons.filled.Computer
import androidx.compose.material.icons.filled.Devices
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.Wifi
import androidx.compose.ui.graphics.Color
import com.tamogr.fprecursos.ui.theme.VerdePetroleo

// Guardamos los cuatro ciclos que aparecerán en la pantalla de Inicio.
val ciclosDestacados = listOf(

    // Ciclo de Grado Superior: Desarrollo de Aplicaciones Multiplataforma.
    Ciclo(
        id = "dam",
        nivel = "GRADO SUPERIOR",
        nombre = "Desarrollo de Aplicaciones Multiplataforma",
        icono = Icons.Default.Computer,
        colorIcono = Color(0xFFDCE9E7)
    ),

    // Ciclo de Grado Medio: Sistemas Microinformáticos y Redes.
    Ciclo(
        id = "smr",
        nivel = "GRADO MEDIO",
        nombre = "Sistemas Microinformáticos y Redes",
        icono = Icons.Default.Devices,
        colorIcono = Color(0xFFEEE3D0)
    ),

    // Representamos el ciclo de Formación Profesional Básica de Informática y Comunicaciones.
    Ciclo(
        id = "fp_basica_telecomunicaciones",
        nivel = "FP Básica",
        nombre = "Informática y Comunicaciones",
        icono = Icons.Default.Computer,
        colorIcono = Color(0xFFDCE9E7)
    ),

    // Ciclo de Grado Superior: Desarrollo de Aplicaciones Web.
    Ciclo(
        id = "daw",
        nivel = "GRADO SUPERIOR",
        nombre = "Desarrollo de Aplicaciones Web",
        icono = Icons.Default.Code,
        colorIcono = Color(0xFFE9E2E8)
    )
)