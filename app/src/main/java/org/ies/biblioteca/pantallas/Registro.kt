package org.ies.biblioteca.pantallas

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.tooling.preview.Devices
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import org.ies.biblioteca.R
import org.ies.biblioteca.ui.theme.Negro
import org.ies.biblioteca.ui.theme.Rojo

class Registro : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PreviewRegistro()
        }
    }
}

@Composable
fun RegistroSesion(modifier: Modifier = Modifier) {

    Column(
        modifier = modifier
            .padding()
            .fillMaxSize()
            .background(color = Rojo)
            .padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center

    ) {
        Image(
            painter = painterResource(R.drawable.logo),
            contentDescription = "Logo",
            modifier = Modifier
                .size(150.dp)
                .clip(RoundedCornerShape(70.dp))
        )
        Column(
            modifier = Modifier,
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            var nombre by remember { mutableStateOf("") }
            TextField(
                modifier = Modifier
                    .padding(0.dp, 20.dp, 0.dp, 20.dp)
                    .border(2.dp, color = Color.Cyan)
                    .fillMaxWidth(),
                value = nombre,
                onValueChange = { newText -> nombre = newText },
                label = { Text("Nombre") },
            )
            var password by remember { mutableStateOf("") }
            var passwordVisible by remember { mutableStateOf(false) }
            TextField(
                modifier = Modifier
                    .border(2.dp, color = Color.Cyan)
                    .fillMaxWidth(),
                value = password,
                onValueChange = { newPassword -> password = newPassword },
                label = { Text("Contraseña") },
                visualTransformation = if (passwordVisible) VisualTransformation.None else PasswordVisualTransformation(),
                trailingIcon = {
                    val image =
                        if (passwordVisible) Icons.Default.Visibility else Icons.Default.VisibilityOff
                    IconButton(onClick = { passwordVisible = !passwordVisible }) {
                        Icon(imageVector = image, contentDescription = null)
                    }
                }
            )
            var password2 by remember { mutableStateOf("") }
            var passwordVisible2 by remember { mutableStateOf(false) }
            TextField(
                modifier = Modifier
                    .padding(0.dp, 20.dp, 0.dp, 20.dp)
                    .border(2.dp, color = Color.Cyan)
                    .fillMaxWidth(),
                value = password2,
                onValueChange = { newPassword2 -> password2 = newPassword2 },
                label = { Text("Repite Contraseña") },
                visualTransformation = if (passwordVisible2) VisualTransformation.None else PasswordVisualTransformation(),
                trailingIcon = {
                    val image =
                        if (passwordVisible2) Icons.Default.Visibility else Icons.Default.VisibilityOff
                    IconButton(onClick = { passwordVisible2 = !passwordVisible2 }) {
                        Icon(imageVector = image, contentDescription = null)
                    }
                }
            )
            Row(
                modifier = Modifier,
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center,
            ) {
                Button(
                    modifier = Modifier.padding(20.dp), onClick = {
                        modifier.rotate(45f)

                    },
                    colors = ButtonColors(
                        containerColor = Negro,
                        contentColor = Rojo,
                        disabledContentColor = Color.Gray,
                        disabledContainerColor = Color.Black
                    ),
                    shape = RoundedCornerShape(40)
                ) {
                    Text("Registrate")
                }
                Button(
                    modifier = Modifier.padding(20.dp), onClick = {

                    },
                    colors = ButtonColors(
                        containerColor = Negro,
                        contentColor = Rojo,
                        disabledContentColor = Color.Gray,
                        disabledContainerColor = Color.Black
                    ),
                    shape = RoundedCornerShape(40)
                ) {
                    Text("Inicio")
                }
            }
        }
    }

}


@Preview(
    showBackground = true,
    showSystemUi = true,
    device = Devices.PIXEL_8
)
@Composable
fun PreviewRegistro() {
    RegistroSesion()
}