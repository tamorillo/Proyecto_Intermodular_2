package com.tamogr.fprecursos.data

// Representamos una familia profesional.
data class Familia(

    // Identificador de la familia.
    val id: String,

    // Nombre de la familia profesional.
    val nombre: String,

    // Descripción breve de la familia.
    val descripcion: String,

    // Icono que utilizaremos para identificarla.
    val icono: String
)