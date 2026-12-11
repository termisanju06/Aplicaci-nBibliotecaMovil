package org.ies.biblioteca

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import org.ies.biblioteca.pantallas.InicioSesion
import org.ies.biblioteca.pantallas.RegistroSesion
import org.ies.biblioteca.ui.theme.BibliotecaTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            BibliotecaTheme() {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Greeting(
                        name = "Android",
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}
//CAMBIAR ENTRE UNO Y OTRO PARA VER EL PREVIEW DE AMBOS
@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    InicioSesion()
    RegistroSesion()

}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    BibliotecaTheme() {
        Greeting("Biblioteca")
    }
}