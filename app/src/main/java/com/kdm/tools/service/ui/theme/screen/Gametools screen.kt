package com.kdm.tools.ui.screen

import android.content.Intent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.content.ContextCompat
import com.kdm.tools.service.CrosshairOverlay
import com.kdm.tools.service.ShizukuService
import com.kdm.tools.ui.theme.*

@Composable
fun GameToolsScreen() {
    val ctx = LocalContext.current

    var dpiEnabled by remember { mutableStateOf(false) }
    var customDpi by remember { mutableStateOf("411") }
    var angleEnabled by remember { mutableStateOf(false) }
    var crosshairEnabled by remember { mutableStateOf(false) }
    var rogEnabled by remember { mutableStateOf(false) }
    var cacheEnabled by remember { mutableStateOf(false) }
    var goPhone by remember { mutableStateOf(false) }

    Column(
        Modifier
            .fillMaxSize()
            .background(KdmBlack)
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
    ) {
        Text("Game Tools", color = Color.White, fontSize = 28.sp, fontWeight = FontWeight.Bold)
        Text("KDM TOOLS", color = KdmRed, fontSize = 12.sp)
        Spacer(Modifier.height(16.dp))

        ToggleCard("DPI Smart Custom", "Mengubah density via Shizuku", dpiEnabled) { dpiEnabled = it }
        if (dpiEnabled) {
            OutlinedTextField(customDpi, { customDpi = it },
                label = { Text("DPI (Default 411)") },
                modifier = Modifier.fillMaxWidth())
            Button(onClick = { ShizukuService.setDensity(customDpi.toIntOrNull() ?: 411) },
                modifier = Modifier.fillMaxWidth()) { Text("Apply DPI") }
        }

        ToggleCard("ANGLE Rendering", "OpenGL ES via Vulkan", angleEnabled) {
            angleEnabled = it
            ShizukuService.exec("setprop debug.hwui.renderer ${if (it) "skiagl" else "opengl"}")
        }

        ToggleCard("Bersihkan Cache", "System scan cache otomatis", cacheEnabled) {
            cacheEnabled = it
            if (it) ShizukuService.exec("pm trim-caches 999999999999")
        }

        ToggleCard("Kustomisasi Bidik Anda", "Crosshair overlay", crosshairEnabled) {
            crosshairEnabled = it
            val i = Intent(ctx, CrosshairOverlay::class.java)
            if (it) ContextCompat.startForegroundService(ctx, i) else ctx.stopService(i)
        }

        ToggleCard("Pemantauan ROG", "Suhu/GPU/CPU/FPS realtime", rogEnabled) { rogEnabled = it }
        ToggleCard("Optimalkan GoPhone (VIP)", "Freezer scheduler, Max Cached", goPhone) { goPhone = it }

        Spacer(Modifier.height(24.dp))
        Button(
            onClick = {
                ShizukuService.resetDensity()
                ShizukuService.resetResolution()
            },
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(containerColor = KdmRedDeep)
        ) { Text("Reset Semua") }
    }
}

@Composable
private fun ToggleCard(title: String, sub: String, checked: Boolean, onChange: (Boolean) -> Unit) {
    Card(
        Modifier.fillMaxWidth().padding(vertical = 6.dp),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = KdmSurface)
    ) {
        Row(Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
            Column(Modifier.weight(1f)) {
                Text(title, color = Color.White, fontWeight = FontWeight.Bold)
                Text(sub, color = KdmTextMuted, fontSize = 11.sp)
            }
            Switch(
                checked = checked,
                onCheckedChange = onChange,
                colors = SwitchDefaults.colors(
                    checkedThumbColor = KdmRed,
                    checkedTrackColor = KdmRedDeep
                )
            )
        }
    }
}