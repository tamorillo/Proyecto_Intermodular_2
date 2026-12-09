package com.tamogr.fprecursos.data

// Representamos un módulo profesional de un ciclo formativo.
data class Modulo(

    // Identificador único del módulo.
    val id: String,

    // Nombre del módulo profesional.
    val nombre: String,

    // Curso en el que se imparte (1 o 2).
    val curso: Int,

    // Número de horas del módulo.
    val horas: Int,

    // Explicación breve de lo que se aprende en el módulo.
    val descripcion: String,

    // Número de recursos educativos disponibles.
    val numeroRecursos: Int
)

