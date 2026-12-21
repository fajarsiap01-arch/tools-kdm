package com.kdm.tools.ui.screen

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.kdm.tools.service.ShizukuService
import com.kdm.tools.ui.theme.*

@Composable
fun ShizukuScreen() {
    var log by remember {
        mutableStateOf("Siap untuk aktivasi via Shizuku.\nKlik 'Aktifkan via Shizuku' untuk memulai.")
    }
    var granted by remember { mutableStateOf(ShizukuService.hasPermission()) }
    var alive by remember { mutableStateOf(ShizukuService.isBinderAlive()) }

    Column(Modifier.fillMaxSize().background(KdmBlack).padding(16.dp)) {
        Text("Akses Shizuku", color = Color.White, fontSize = 24.sp, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(16.dp))

        Button(
            onClick = {
                alive = ShizukuService.isBinderAlive()
                granted = ShizukuService.hasPermission()
                log = when {
                    !alive -> "$log\n> ERR: Shizuku tidak berjalan."
                    !granted -> {
                        ShizukuService.requestPermission(1001)
                        "$log\n> Menunggu izin..."
                    }
                    else -> "$log\n> Izin OK. Siap."
                }
            },
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(containerColor = KdmRed)
        ) { Text("Aktifkan via Shizuku (+1 Level)") }

        Spacer(Modifier.height(12.dp))
        Card(colors = CardDefaults.cardColors(containerColor = KdmSurface), shape = RoundedCornerShape(12.dp)) {
            Text(log, color = KdmRed, fontSize = 12.sp, modifier = Modifier.padding(12.dp))
        }

        Spacer(Modifier.height(16.dp))
        Text("Status: alive=$alive  granted=$granted", color = KdmTextMuted, fontSize = 12.sp)
    }
}