package com.tamogr.fprecursos.data


data class Recurso(

    // Identificador único del recurso.
    val id: String,

    // Nombre o título del recurso educativo.
    val titulo: String,

    // Tipo de recurso: PDF, vídeo, tutorial o ejercicio.
    val tipo: String,

    // Breve explicación del contenido del recurso.
    val descripcion: String,

    // Enlace que permitirá abrir el recurso.
    val enlace: String,

    // Identificador del módulo al que pertenece el recurso.
    val moduloId: String
)
