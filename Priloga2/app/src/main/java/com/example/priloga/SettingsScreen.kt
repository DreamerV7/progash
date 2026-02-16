package com.example.priloga

import android.view.LayoutInflater
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.Button as M3Button
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView

@Composable
fun SettingsScreen() {
    val ctx = LocalContext.current
    var notifications by rememberSaveable { mutableStateOf(true) }

    MaterialTheme {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp)
        ) {
            Text("Settings", style = MaterialTheme.typography.headlineMedium)
            Spacer(Modifier.height(12.dp))


            AndroidView(
                factory = { context ->
                    LayoutInflater.from(context).inflate(R.layout.view_xml_banner, null).apply {
                        findViewById<TextView>(R.id.tvBanner).text = "XML виджет в композе"
                        findViewById<Button>(R.id.btnBanner).setOnClickListener {
                            Toast.makeText(context, "Нажато в хмл блоке", Toast.LENGTH_SHORT).show()
                        }
                    }
                },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(Modifier.height(16.dp))

            Row(verticalAlignment = Alignment.CenterVertically) {
                Switch(
                    checked = notifications,
                    onCheckedChange = { notifications = it }
                )
                Spacer(Modifier.width(8.dp))
                Text("Уведомления")
            }

            Spacer(Modifier.height(16.dp))

            M3Button(onClick = { /* сброс */ }) {
                Text("Сбросить")
            }
        }
    }
}
