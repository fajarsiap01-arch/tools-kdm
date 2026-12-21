package com.kdm.tools.ui.screen

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.kdm.tools.ui.theme.*

@Composable
fun HomeScreen(onNavigate: (String) -> Unit) {
    Column(
        Modifier
            .fillMaxSize()
            .background(Brush.verticalGradient(listOf(KdmBlack, KdmSurface, KdmBlack)))
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.fillMaxWidth()) {
            Text("KDM TOOLS", color = KdmRed, fontSize = 28.sp, fontWeight = FontWeight.Black)
            Spacer(Modifier.weight(1f))
            AssistChip(onClick = { onNavigate("shizuku") }, label = { Text("Shizuku") })
        }
        Spacer(Modifier.height(20.dp))

        Box(
            Modifier
                .fillMaxWidth()
                .height(200.dp)
                .clip(RoundedCornerShape(20.dp))
                .background(Brush.linearGradient(listOf(KdmRedDeep, KdmBlack, KdmRed)))
        ) {
            Column(
                Modifier.fillMaxSize().padding(20.dp),
                verticalArrangement = Arrangement.Center
            ) {
                Text("FREE FIRE", color = Color.White, fontSize = 26.sp, fontWeight = FontWeight.Bold)
                Text("com.dts.freefireth", color = Color.White.copy(alpha = 0.7f), fontSize = 12.sp)
            }
        }

        Spacer(Modifier.height(20.dp))

        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            QuickCard("Shizuku", "Grant", Modifier.weight(1f)) { onNavigate("shizuku") }
            QuickCard("Game Tools", "Optimize", Modifier.weight(1f)) { onNavigate("game") }
        }
    }
}

@Composable
private fun QuickCard(title: String, sub: String, modifier: Modifier, onClick: () -> Unit) {
    Card(onClick = onClick, modifier = modifier,
        colors = CardDefaults.cardColors(containerColor = KdmSurface2)) {
        Column(Modifier.padding(16.dp)) {
            Text(title, color = KdmRed, fontWeight = FontWeight.Bold)
            Text(sub, color = KdmTextMuted, fontSize = 12.sp)
        }
    }
}