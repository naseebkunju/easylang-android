package com.linguafloat.ai

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.provider.Settings
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { LinguaFloatHome() }
    }
}

@Composable
private fun LinguaFloatHome() {
    val context = LocalContext.current
    var overlayEnabled by remember { mutableStateOf(Settings.canDrawOverlays(context)) }

    MaterialTheme(
        colorScheme = darkColorScheme(
            primary = androidx.compose.ui.graphics.Color(0xFF9B8CFF),
            secondary = androidx.compose.ui.graphics.Color(0xFF65D6C4),
            background = androidx.compose.ui.graphics.Color(0xFF10111A),
            surface = androidx.compose.ui.graphics.Color(0xFF1B1D2A)
        )
    ) {
        Surface(modifier = Modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
                    .padding(22.dp),
                verticalArrangement = Arrangement.spacedBy(18.dp)
            ) {
                Text("LinguaFloat AI", style = MaterialTheme.typography.headlineLarge, fontWeight = FontWeight.Bold)
                Text("Speak. Type. Correct. Translate. Paste.", color = MaterialTheme.colorScheme.secondary)
                Card {
                    Column(Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text("Your communication assistant", style = MaterialTheme.typography.titleLarge)
                        Text("This is the starter version. We will add Manglish, Arabic Full Harakat, translation, voice and AI tools in later development phases.")
                    }
                }
                Text("Phase 1 · Floating assistant", style = MaterialTheme.typography.titleMedium)
                Text(if (overlayEnabled) "Overlay permission: enabled" else "Overlay permission: not enabled")
                Button(
                    onClick = {
                        if (!Settings.canDrawOverlays(context)) {
                            context.startActivity(
                                Intent(Settings.ACTION_MANAGE_OVERLAY_PERMISSION,
                                    Uri.parse("package:${context.packageName}"))
                            )
                        } else {
                            context.startService(Intent(context, FloatingAssistantService::class.java))
                        }
                    },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(if (overlayEnabled) "Start floating assistant" else "Enable floating window")
                }
                OutlinedButton(
                    onClick = {
                        context.startActivity(Intent(Settings.ACTION_INPUT_METHOD_SETTINGS))
                    },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Open keyboard settings")
                }
                Button(
                    onClick = {
                        overlayEnabled = Settings.canDrawOverlays(context)
                        if (overlayEnabled) context.startService(Intent(context, FloatingAssistantService::class.java))
                    },
                    modifier = Modifier.fillMaxWidth()
                ) { Text("Refresh permission status") }

                Text("Planned language support", style = MaterialTheme.typography.titleMedium)
                Text("English · മലയാളം Manglish · Malayalam · Arabic with Full Harakat · हिन्दी · தமிழ்")
                Text("Next milestone: make the floating panel draggable, then build the real multilingual keyboard.")
            }
        }
    }
}
