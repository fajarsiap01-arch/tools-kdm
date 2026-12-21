package com.kdm.tools.ui.screen

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.kdm.tools.ui.theme.*
import com.kdm.tools.util.SystemInfo
import kotlinx.coroutines.delay

@Composable
fun ProfileScreen() {
    val ctx = LocalContext.current
    var info by remember { mutableStateOf<SystemInfo.Snapshot?>(null) }
    var active by remember { mutableStateOf("00:00:00") }

    LaunchedEffect(Unit) { info = SystemInfo.fetch(ctx) }
    LaunchedEffect(Unit) {
        var s = 0
        while (true) {
            delay(1000)
            s++
            active = "%02d:%02d:%02d".format(s / 3600, (s / 60) % 60, s % 60)
        }
    }

    Column(
        Modifier
            .fillMaxSize()
            .background(KdmBlack)
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
    ) {
        Text("Profile", color = Color.White, fontSize = 28.sp, fontWeight = FontWeight.Bold)
        Text("KDM TOOLS", color = KdmRed, fontSize = 12.sp)
        Spacer(Modifier.height(16.dp))

        val snap = info
        Box(
            Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(20.dp))
                .background(Brush.linearGradient(listOf(KdmRedDeep, KdmBlack)))
                .padding(20.dp)
        ) {
            Column {
                Text("Skor Lingkungan", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 18.sp)
                Text("${snap?.health ?: 0} / 100", color = KdmRed, fontSize = 30.sp, fontWeight = FontWeight.Black)
                Text("Index Kesehatan & Stabilitas Sistem", color = KdmTextMuted, fontSize = 12.sp)
            }
        }

        Spacer(Modifier.height(16.dp))
        if (snap != null) InfoGrid(snap) else Text("Memuat...", color = KdmTextMuted)

        Spacer(Modifier.height(16.dp))
        Card(colors = CardDefaults.cardColors(containerColor = KdmSurface)) {
            Column(Modifier.padding(16.dp)) {
                Text("Layanan Pengguna", color = KdmTextMuted)
                Text(active, color = KdmRed, fontSize = 32.sp, fontWeight = FontWeight.Black)
                Text("Waktu Aktif · UID 0", color = KdmTextMuted, fontSize = 12.sp)
                Spacer(Modifier.height(8.dp))
                Text("${snap?.device ?: ""} · ${snap?.android ?: ""} · ${snap?.arch ?: ""}",
                    color = KdmTextMuted, fontSize = 10.sp)
            }
        }
    }
}

@Composable
private fun InfoGrid(s: SystemInfo.Snapshot) {
    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            InfoCard("RAM Usage", "${s.ramPct}%", "Total ${s.ramTotalGb} GB", Modifier.weight(1f))
            InfoCard("Storage", "${s.storagePct}%", "Total ${s.storageTotalGb} GB", Modifier.weight(1f))
        }
        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            InfoCard("CPU Speed", "${s.cpuGhz} GHz", "Max 1.90 GHz", Modifier.weight(1f))
            InfoCard("Network", "${s.latency} ms", "8.8.8.8", Modifier.weight(1f))
        }
    }
}

@Composable
private fun InfoCard(title: String, value: String, sub: String, modifier: Modifier) {
    Card(modifier = modifier, colors = CardDefaults.cardColors(containerColor = KdmSurface2)) {
        Column(Modifier.padding(14.dp)) {
            Text(title, color = KdmTextMuted, fontSize = 11.sp)
            Text(value, color = KdmRed, fontWeight = FontWeight.Bold, fontSize = 18.sp)
            Text(sub, color = KdmTextMuted, fontSize = 10.sp)
        }
    }
}