
package com.mousex.pro

import android.os.Bundle
import android.content.Context
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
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
import android.view.MotionEvent
import androidx.compose.ui.input.pointer.pointerInteropFilter
import androidx.compose.ui.ExperimentalComposeUiApi

private val Background = Color(0xFF080D16)
private val Panel = Color(0xFF151F2E)
private val Neon = Color(0xFF20D9FF)
private val White = Color.White

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MouseXApp()
        }
    }
}

@Composable
fun MouseXApp() {
    var currentScreen by remember { mutableStateOf("home") }
    var connected by remember { mutableStateOf(false) }

    MaterialTheme {
        if (currentScreen == "mapping") {
            MouseMappingScreen {
                currentScreen = "home"
            }
        } else {
            DashboardScreen(
                connected = connected,
                onConnect = { connected = !connected },
                onMapping = { currentScreen = "mapping" }
            )
        }
    }
}

@Composable
fun DashboardScreen(
    connected: Boolean,
    onConnect: () -> Unit,
    onMapping: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Background)
            .padding(20.dp)
    ) {
        Text(
            "MOUSEX PRO",
            color = Neon,
            fontSize = 28.sp,
            fontWeight = FontWeight.ExtraBold
        )

        Text(
            "NEXT GENERATION GAMING CONTROL",
            color = Color.LightGray,
            fontSize = 10.sp
        )

        Spacer(modifier = Modifier.height(28.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = Panel)
        ) {
            Column(modifier = Modifier.padding(20.dp)) {
                Text("DEVICE STATUS", color = Neon)

                Spacer(modifier = Modifier.height(12.dp))

                Text(
                    if (connected) "DEVICE CONNECTED"
                    else "NO DEVICE CONNECTED",
                    color = White,
                    fontSize = 19.sp,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(14.dp))

                Button(
                    onClick = onConnect,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Neon,
                        contentColor = Color.Black
                    )
                ) {
                    Text(if (connected) "Disconnect" else "Connect Device")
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

        DashboardCard("Mouse Mapping", "Configure mouse controls", onMapping)
        DashboardCard("Keyboard Mapping", "Customize keyboard keys") {}
        DashboardCard("Sensitivity", "Adjust mouse sensitivity") {}
        DashboardCard("Game Profiles", "Manage gaming layouts") {}

        Spacer(modifier = Modifier.weight(1f))

        Text(
            "MOUSEX PRO • VERSION 1.0",
            color = Color.Gray,
            fontSize = 11.sp,
            modifier = Modifier.align(Alignment.CenterHorizontally)
        )
    }
}
@OptIn(ExperimentalComposeUiApi::class)
@Composable
fun MouseMappingScreen(onBack: () -> Unit) {
    var detectedButton by remember {
        mutableStateOf("Waiting for mouse input...")
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Background)
            .padding(20.dp)
            .pointerInteropFilter { event ->
                if (
                    event.action == MotionEvent.ACTION_DOWN ||
                    event.action == MotionEvent.ACTION_BUTTON_PRESS
                ) {
                    detectedButton = when (event.actionButton) {
                        MotionEvent.BUTTON_PRIMARY -> "LEFT CLICK"
                        MotionEvent.BUTTON_SECONDARY -> "RIGHT CLICK"
                        MotionEvent.BUTTON_TERTIARY -> "MIDDLE CLICK"
                        else -> "MOUSE INPUT DETECTED"
                    }
                }
                true
            }
    ) {
        Text(
            "MOUSE MAPPING",
            color = Neon,
            fontSize = 25.sp,
            fontWeight = FontWeight.ExtraBold
        )

        Spacer(modifier = Modifier.height(25.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(
                containerColor = Panel
            )
        ) {
            Column(modifier = Modifier.padding(20.dp)) {
                Text("MOUSE DETECTION", color = Neon)

                Spacer(modifier = Modifier.height(15.dp))

                Text(
                    detectedButton,
                    color = White,
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }

        Spacer(modifier = Modifier.height(25.dp))

        Button(onClick = onBack) {
            Text("BACK TO HOME")
        }
    }
}
@Composable
fun DashboardCard(
    title: String,
    subtitle: String,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 10.dp)
            .clickable { onClick() },
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(containerColor = Panel)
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
