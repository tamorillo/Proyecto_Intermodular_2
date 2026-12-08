package com.tamogr.fprecursos

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.tamogr.fprecursos.ui.theme.FPRecursosTheme
import androidx.compose.ui.unit.dp
// Importamos la pantalla principal de nuestra aplicación.
import com.tamogr.fprecursos.ui.screens.PantallaInicio

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            FPRecursosTheme {
                PantallaInicio()
            }
        }
    }
}

@Composable
fun PantallaInicio() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp)
    ) {
        Text(
            text = "Bienvenido a FPRecursos"
        )

        Text(
            text = "Encuentra recursos educativos para tus estudios"
        )
    }
}

@Preview(showBackground = true)
@Composable
fun PantallaInicioPreview() {
    FPRecursosTheme {
        PantallaInicio()
    }
}