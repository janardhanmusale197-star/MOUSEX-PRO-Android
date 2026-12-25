package com.mousex.pro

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

private val Background = Color(0xFF080D16)
private val Panel = Color(0xFF151F2E)
private val Neon = Color(0xFF20D9FF)
private val White = Color.White

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MouseXDashboard()
        }
    }
}

@Composable
fun MouseXDashboard() {
    var connected by remember { mutableStateOf(false) }

    MaterialTheme {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Background)
                .padding(20.dp)
        ) {
            Text(
                text = "MOUSEX PRO",
                color = Neon,
                fontSize = 28.sp,
                fontWeight = FontWeight.ExtraBold
            )

            Text(
                text = "NEXT GENERATION GAMING CONTROL",
                color = Color.LightGray,
                fontSize = 10.sp
            )

            Spacer(modifier = Modifier.height(28.dp))

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(
                    containerColor = Panel
                )
            ) {
                Column(modifier = Modifier.padding(20.dp)) {
                    Text(
                        "DEVICE STATUS",
                        color = Neon,
                        fontSize = 13.sp
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    Text(
                        if (connected) "DEVICE CONNECTED"
                        else "NO DEVICE CONNECTED",
                        color = White,
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold
                    )

                    Spacer(modifier = Modifier.height(14.dp))

                    Button(
                        onClick = { connected = !connected },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Neon,
                            contentColor = Color.Black
                        )
                    ) {
                        Text(
                            if (connected) "Disconnect"
                            else "Connect Device"
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(22.dp))

            Text(
                "GAMING CONTROL",
                color = Neon,
                fontSize = 15.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(12.dp))

            DashboardCard("Mouse Mapping", "Configure mouse controls")
            DashboardCard("Keyboard Mapping", "Customize keyboard keys")
            DashboardCard("Sensitivity", "Adjust mouse sensitivity")
            DashboardCard("Game Profiles", "Manage gaming layouts")

            Spacer(modifier = Modifier.weight(1f))

            Text(
                "MOUSEX PRO  •  VERSION 1.0",
                color = Color.Gray,
                fontSize = 11.sp,
                modifier = Modifier.align(Alignment.CenterHorizontally)
            )
        }
    }
}

@Composable
fun DashboardCard(title: String, subtitle: String) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 10.dp),
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(
            containerColor = Panel
        )
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                title,
                color = White,
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                subtitle,
                color = Color.LightGray,
                fontSize = 12.sp
            )
        }
    }
}
