package com.example.maxyou

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

val MaxPurpleDark = Color(0xFF5B3A74)
val MaxPurple = Color(0xFFA56BEB)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme(colorScheme = lightColorScheme(primary = MaxPurple)) {
                Surface(modifier = Modifier.fillMaxSize()) {
                    var text by remember { mutableStateOf("") }
                    Column(
                        modifier = Modifier.fillMaxSize().padding(24.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {
                        Text("Max You", fontSize = 32.sp, fontWeight = FontWeight.Bold, color = MaxPurpleDark)
                        Spacer(Modifier.height(24.dp))
                        OutlinedTextField(
                            value = text,
                            onValueChange = { text = it },
                            label = { Text("Сообщение") },
                            modifier = Modifier.fillMaxWidth()
                        )
                        Spacer(Modifier.height(16.dp))
                        Button(onClick = { text = "" }, modifier = Modifier.fillMaxWidth()) {
                            Text("Отправить")
                        }
                    }
                }
            }
        }
    }
}
