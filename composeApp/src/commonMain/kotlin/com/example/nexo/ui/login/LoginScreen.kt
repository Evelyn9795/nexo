package com.example.nexo.ui.login

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults.buttonColors
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import nexo.composeapp.generated.resources.Res
import nexo.composeapp.generated.resources.logo_zorro
import org.jetbrains.compose.resources.painterResource

@Preview
@Composable
fun LoginScreenPreview() {
    LoginScreen(onNaviegateToRegistre = {})
}
@Composable
fun LoginScreen(onNaviegateToRegistre:() -> Unit) {
    MaterialTheme {
        //Fondo
        Surface(
            modifier = Modifier.fillMaxSize(),
            color = Color(0xFF0F111A)
        ) {
            Column(
                modifier = Modifier.fillMaxSize().padding(32.dp),horizontalAlignment = Alignment.Start
            ) {
                Spacer(modifier = Modifier.height(20.dp))

                Box(
                    modifier = Modifier.fillMaxWidth(),contentAlignment = Alignment.Center
                ) {
                    Image(
                        painter = painterResource(Res.drawable.logo_zorro),
                        contentDescription = null,
                        modifier = Modifier
                            .size(280.dp)
                            .align(Alignment.Center),
                    )
                }
                Spacer(modifier = Modifier.height(20.dp))

                //Titulo

                Text(
                    text = "Hola! Entra a\ntu mundo\nfinanciero.",
                    color = Color.White,
                    fontSize = 32.sp,
                    fontWeight = FontWeight.Bold,
                    lineHeight = 40.sp,
                )

                Spacer(modifier = Modifier.height(40.dp))
                //Inputs de Texto
                LoginInput(placeholder = "Correo Electronico")
                Spacer(modifier = Modifier.height(16.dp))
                LoginInput(placeholder = "Contraseña")

                Spacer(modifier = Modifier.height(48.dp))

                //Boton degradado naranja.rosa

                NexOButton(text = "Iniciar Sesion",
                    onClick = {})

                TextButton(onClick = onNaviegateToRegistre) {
                    Text("No tienes cuenta? Registrate aqui",
                        color = Color.White,
                        textAlign = TextAlign.Center


                        )
                }
            }
        }

    }
}

@Composable
fun NexOButton(text: String, onClick: () -> Unit) {
    val gradient = Brush.horizontalGradient(
        colors = listOf(Color(0xFFF9AA03F),Color(0xFFF75E6C))
    )
    Button(
        onClick = {},
        modifier = Modifier.fillMaxWidth().height(55.dp)
            .background(
                brush = Brush.horizontalGradient(colors = listOf(Color(0xFFF9A03FA),
                    Color(0xFFF75E6C))

                ),
                shape = RoundedCornerShape(25.dp),
            ),
        colors = buttonColors(containerColor = Color.Transparent)
    ) {
        Text(text, color = Color.White, fontWeight = FontWeight.Bold)
    }
}



@Composable
fun LoginInput(placeholder: String) { var text by remember { mutableStateOf(" ") }
    TextField(
        value = text,
        onValueChange = { text = it },
        label = { Text(placeholder, color = Color.LightGray) },
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = TextFieldDefaults.colors(focusedContainerColor = Color(0xFF1C1F2E),
            unfocusedContainerColor = Color(0xFF1C1F2E),
            focusedIndicatorColor = Color.Transparent,
            unfocusedIndicatorColor = Color.Transparent,
            focusedTextColor = Color.White,
            unfocusedTextColor = Color.White,

            )
    )
}











