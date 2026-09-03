package com.tievao

import android.content.Intent
import android.os.Bundle
import android.provider.Settings
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { VisionAccessibilityHub() }
    }
}

@Composable
private fun VisionAccessibilityHub() {
    val context = LocalContext.current
    Surface(modifier = Modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background) {
        Column(
            modifier = Modifier.padding(24.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Text("Vision Accessibility Hub", style = MaterialTheme.typography.headlineMedium)
            Text("Accessibility tools designed for easier Android navigation.")
            Button(
                modifier = Modifier.fillMaxWidth(),
                onClick = { context.startActivity(Intent(Settings.ACTION_ACCESSIBILITY_SETTINGS)) }
            ) { Text("Set up accessibility service") }
            Text("Available modules", style = MaterialTheme.typography.titleLarge)
            Text("• Spoken navigation and accessibility events")
            Text("• Magnification-friendly interface")
            Text("• High-contrast, large-text UI")
            Text("• Vision assistance foundation for OCR and image understanding")
        }
    }
}
