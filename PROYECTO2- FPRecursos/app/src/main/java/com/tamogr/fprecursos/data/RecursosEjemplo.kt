package com.tamogr.fprecursos.data

// Guardamos algunos recursos de ejemplo para probar la aplicación.
val recursosEjemplo = listOf(

    // Primer recurso: apuntes de programación.
    Recurso(
        id = "prog_dam_01",
        titulo = "Apuntes de Kotlin",
        tipo = "PDF",
        descripcion = "Introducción a Kotlin y a sus principales conceptos de programación.",
        enlace = "https://developer.android.com/kotlin",
        // Relacionamos el recurso con el módulo Programación de DAM.
        moduloId = "dam_programacion"
    ),

    // Segundo recurso: documentación de bases de datos.
    Recurso(
        id = "bd_dam_01",
        titulo = "Introducción a SQL",
        tipo = "Tutorial",
        descripcion = "Aprende los conceptos básicos de SQL y las consultas a bases de datos.",
        enlace = "https://www.w3schools.com/sql/",
        // Relacionamos el recurso con el módulo Bases de Datos de DAM.
        moduloId = "dam_bases_datos"
    ),

    // Tercer recurso: material de sistemas informáticos.
    Recurso(
        id = "sis_dam_01",
        titulo = "Conceptos básicos de hardware",
        tipo = "Vídeo",
        descripcion = "Material introductorio sobre los componentes de un ordenador.",
        enlace = "https://www.youtube.com/watch?v=L9t-7yXqJcw&list=PLrFIr4pKV7bhxR1Hd8x4OPiHI4oZvcS3T",
        // Relacionamos el recurso con el módulo Sistemas Informáticos de DAM.
        moduloId = "dam_sistemas"
    ),

    // Cuarto recurso: ejercicios de programación.
    Recurso(
        id = "prog_dam_02",
        titulo = "Ejercicios prácticos de Kotlin",
        tipo = "Ejercicio",
        descripcion = "Ejercicios para practicar variables, condiciones y bucles en Kotlin.",
        enlace = "https://kotlinlang.org/docs/kotlin-tour-welcome.html",
        // Este recurso también pertenece al módulo Programación de DAM.
        moduloId = "dam_programacion"
    )
)