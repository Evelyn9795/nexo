package com.example.nexo.Registre

import androidx.compose.foundation.layout.Column
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.ui.Alignment
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.TextButton
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.example.nexo.ui.login.LoginInput
import com.example.nexo.ui.login.NexOButton
import nexo.composeapp.generated.resources.Res
import nexo.composeapp.generated.resources.logo_zorro
import org.jetbrains.compose.resources.painterResource
import androidx.compose.material3.Text
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.ui.tooling.preview.Preview

@Preview
@Composable
fun RegistreScreenPreview(){
  RegistreScreen(onNaviegateToLogin = {})
}

@Composable
fun RegistreScreen(onNaviegateToLogin:() -> Unit) {
    Column(
        modifier = Modifier.fillMaxSize()
            .background(Color(0xFF121520))
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,


    ){
        //1.Logo imagen
        Image(
            painter = painterResource(Res.drawable.logo_zorro),
            contentDescription = null,
            modifier = Modifier.size(280.dp),
        )

        Text(
            text = "Registrate y unete\na tu mundo financiero.",
            color = Color.White,
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(20.dp)
        )
        //2.Campos de texto(reutiliza componente LoginInput
        LoginInput(placeholder = "Nombre Completo")
        Spacer(Modifier.height(12.dp))
        LoginInput(placeholder = "Correo Electronico")
        Spacer(Modifier.height(12.dp))
        LoginInput(placeholder = "Contraseña")
        Spacer(Modifier.height(12.dp))
        LoginInput(placeholder = "Confirma tu contraseña")
        Spacer(Modifier.height(30.dp))

        //3.Boton degradado
        NexOButton(
            text = "Crear cuenta", onClick = {
                //LOGICA BACK

            }


        )

        //4.Enlace para volver
        TextButton(onClick = onNaviegateToLogin) {
            Text(
                text = "¿Ya tienes una cuenta? Inicia Sesion",
                color = Color.LightGray,
                fontSize = 14.sp,
            )
        }
    }
}