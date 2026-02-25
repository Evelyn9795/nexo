package com.example.nexo

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeContentPadding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ButtonDefaults.buttonColors
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldColors
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.BlendMode.Companion.Screen
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.key.Key.Companion.R
import androidx.compose.ui.modifier.modifierLocalOf
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.nexo.Registre.RegistreScreen
import com.example.nexo.ui.login.LoginScreen
import nexo.composeapp.generated.resources.Res
import nexo.composeapp.generated.resources.logo_zorro
import org.jetbrains.compose.resources.imageResource
import org.jetbrains.compose.resources.painterResource




@Composable
@Preview
fun App() {
    MaterialTheme {
        //0 es login, 1 es registro, 2 es home
        var currentScreen by remember { mutableStateOf(0)}

        MaterialTheme {
            when (currentScreen) {
                0 -> LoginScreen(onNaviegateToRegistre = {currentScreen = 1})
                1 -> RegistreScreen(onNaviegateToLogin= {currentScreen = 0})
            }
        }

    }
}



