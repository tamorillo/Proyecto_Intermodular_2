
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
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.tamogr.fprecursos.ui.theme.Blanco
import com.tamogr.fprecursos.ui.theme.TextoSecundario
import com.tamogr.fprecursos.R

// El buscador recibe el texto y una función para comunicar los cambios.
@Composable
fun BuscadorCiclos(
    texto: String,
    alCambiarTexto: (String) -> Unit
) {

    // Creamos el campo de texto que ocupa todo el ancho disponible.
    OutlinedTextField(
        value = texto,

        // Establecemos un color oscuro para el texto que escribe el usuario.
        textStyle = androidx.compose.ui.text.TextStyle(
            color = com.tamogr.fprecursos.ui.theme.TextoPrincipal,
            fontSize = 14.sp
        ),

        // Avisamos cuando el usuario escribe o borra texto.
        onValueChange = { nuevoTexto ->
            alCambiarTexto(nuevoTexto)
        },

        // Texto que aparece cuando el buscador está vacío.
        placeholder = {
            Text(
                text = stringResource(R.string.placeholder_buscador_ciclos),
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
