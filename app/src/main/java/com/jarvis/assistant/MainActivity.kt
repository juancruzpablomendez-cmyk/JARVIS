
package com.jarvis.assistant

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            JarvisScreen()
        }
    }
}

@Composable
fun JarvisScreen() {

    val background = Color(0xFF07111F)
    val cyan = Color(0xFF36C5F0)

    var message by remember {
        mutableStateOf("")
    }

    var response by remember {
        mutableStateOf(
            "Buenos días, señor. J.A.R.V.I.S. está en línea y preparado para asistirle."
        )
    }

    MaterialTheme {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(background)
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {

            Text(
                text = "J.A.R.V.I.S.",
                color = cyan,
                fontSize = 32.sp,
                fontWeight = FontWeight.Bold
            )

            Text(
                text = "ASISTENTE PERSONAL INTELIGENTE",
                color = Color.LightGray,
                fontSize = 11.sp
            )

            Spacer(modifier = Modifier.height(35.dp))

            Box(
                modifier = Modifier
                    .size(145.dp)
                    .background(cyan.copy(alpha = 0.12f), CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "◉",
                    color = cyan,
                    fontSize = 85.sp
                )
            }

            Spacer(modifier = Modifier.height(35.dp))

            Text(
                text = response,
                color = Color.White,
                fontSize = 16.sp
            )

            Spacer(modifier = Modifier.height(25.dp))

            OutlinedTextField(
                value = message,
                onValueChange = { message = it },
                modifier = Modifier.fillMaxWidth(),
                label = {
                    Text("Escriba su mensaje")
                },
                shape = RoundedCornerShape(14.dp)
            )

            Spacer(modifier = Modifier.height(12.dp))

            Button(
                onClick = {
                    response = if (message.isBlank()) {
                        "Señor, escriba una instrucción."
                    } else {
                        "Mensaje recibido: $message"
                    }
                    message = ""
                },
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(
                    containerColor = cyan
                )
            ) {
                Text(
                    text = "ENVIAR",
                    color = background,
                    fontWeight = FontWeight.Bold
                )
            }

            Spacer(modifier = Modifier.height(30.dp))

            Text(
                text = "SISTEMA J.A.R.V.I.S. | VERSIÓN 0.1",
                color = Color.Gray,
                fontSize = 10.sp
            )
        }
    }
}
