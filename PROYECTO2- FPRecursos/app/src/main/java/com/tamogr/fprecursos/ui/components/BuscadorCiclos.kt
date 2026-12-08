package com.tamogr.fprecursos.ui.components

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.tamogr.fprecursos.ui.theme.Blanco
import com.tamogr.fprecursos.ui.theme.TextoSecundario

@Composable
fun BuscadorCiclos() {

    // Creamos un campo de texto que ocupa todo el ancho disponible.
    OutlinedTextField(
        value = "",

        // Por ahora no guardamos el texto introducido.
        onValueChange = {},

        // Texto que aparece cuando el buscador está vacío.
        placeholder = {
            Text(
                text = "¿Qué ciclo estás buscando?",
                color = TextoSecundario,
                fontSize = 13.sp
            )
        },

        // Mostramos una lupa a la izquierda del buscador.
        leadingIcon = {
            Icon(
                imageVector = Icons.Default.Search,
                contentDescription = "Buscar ciclos",
                tint = TextoSecundario
            )
        },

        // Ajustamos el tamaño y el aspecto del buscador.
        modifier = Modifier
            .fillMaxWidth()
            .height(56.dp),

        shape = RoundedCornerShape(14.dp),

        // Eliminamos el texto de la etiqueta.
        label = null,

        // Establecemos un fondo blanco.
        colors = androidx.compose.material3.TextFieldDefaults.colors(
            focusedContainerColor = Blanco,
            unfocusedContainerColor = Blanco,
            focusedIndicatorColor = Color.Transparent,
            unfocusedIndicatorColor = Color.Transparent
        ),

        // Ocultamos la línea inferior del campo.
        singleLine = true
    )
}
