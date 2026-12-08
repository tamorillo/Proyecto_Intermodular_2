package com.tamogr.fprecursos.data

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector

// Representamos la información necesaria para mostrar un ciclo formativo.
data class Ciclo(

    // Identificador único del ciclo.
    val id: String,

    // Nivel al que pertenece el ciclo.
    val nivel: String,

    // Nombre completo del ciclo formativo.
    val nombre: String,

    // Icono que representará visualmente el ciclo.
    val icono: ImageVector,

    // Color de fondo del recuadro del icono.
    val colorIcono: Color
)