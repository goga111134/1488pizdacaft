
package com.blocklauncher.mobile

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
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
            LauncherScreen()
        }
    }
}

@Composable
fun LauncherScreen() {
    var edition by remember { mutableStateOf("Java Edition") }

    val background = Color(0xFF101A18)
    val green = Color(0xFF24D18B)

    MaterialTheme {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(background)
                .padding(22.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(Modifier.height(35.dp))

            Text(
                "BLOCK LAUNCHER",
                color = green,
                fontSize = 27.sp,
                fontWeight = FontWeight.Black
            )

            Text(
                "MINECRAFT MOBILE",
                color = Color.LightGray,
                fontSize = 12.sp
            )

            Spacer(Modifier.height(45.dp))

            Text(
                "Выбери издание",
                color = Color.White,
                fontSize = 23.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(Modifier.height(20.dp))

            listOf("Java Edition", "Bedrock Edition").forEach {
                Button(
                    onClick = { edition = it },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(60.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor =
                            if (edition == it) green
                            else Color(0xFF263B34)
                    ),
                    shape = RoundedCornerShape(15.dp)
                ) {
                    Text(
                        it,
                        color = Color.White,
                        fontSize = 17.sp
                    )
                }
                Spacer(Modifier.height(12.dp))
            }

            Spacer(Modifier.height(25.dp))

            Text(
                "Выбрано: $edition",
                color = green,
                fontSize = 16.sp
            )

            Spacer(Modifier.height(25.dp))

            Button(
                onClick = { },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(65.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF168A5C)
                ),
                shape = RoundedCornerShape(16.dp)
            ) {
                Text(
                    "▶  ИГРАТЬ",
                    fontSize = 21.sp,
                    fontWeight = FontWeight.Bold
                )
            }

            Spacer(Modifier.weight(1f))

            Text(
                "BLOCK LAUNCHER • VERSION 0.2.0",
                color = Color.Gray,
                fontSize = 11.sp
            )
        }
    }
}
