package com.kdm.tools.util

import android.app.ActivityManager
import android.content.Context
import android.os.Environment
import android.os.StatFs
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.io.File
import kotlin.math.roundToInt

object SystemInfo {

    data class Snapshot(
        val ramPct: Int,
        val ramTotalGb: String,
        val storagePct: Int,
        val storageTotalGb: String,
        val cpuGhz: String,
        val latency: Int,
        val health: Int,
        val device: String,
        val android: String,
        val arch: String
    )

    suspend fun fetch(ctx: Context): Snapshot = withContext(Dispatchers.IO) {
        val am = ctx.getSystemService(Context.ACTIVITY_SERVICE) as ActivityManager
        val mi = ActivityManager.MemoryInfo()
        am.getMemoryInfo(mi)
        val ramUsed = mi.totalMem - mi.availMem
        val ramPct = ((ramUsed.toDouble() / mi.totalMem) * 100).roundToInt()
        val ramTotalGb = "%.1f".format(mi.totalMem / 1e9)

        val stat = StatFs(Environment.getDataDirectory().path)
        val storageTotal = stat.totalBytes
        val storageFree = stat.availableBytes
        val storagePct = (((storageTotal - storageFree).toDouble() / storageTotal) * 100).roundToInt()
        val storageTotalGb = (storageTotal / 1e9).roundToInt().toString()

        val cpu = readCpuFreq()
        val lat = ping("8.8.8.8")
        val health = (100 - (ramPct * 0.4 + storagePct * 0.2)).roundToInt().coerceIn(0, 100)

        Snapshot(
            ramPct, ramTotalGb, storagePct, storageTotalGb,
            cpu, lat, health,
            "${android.os.Build.MANUFACTURER} ${android.os.Build.MODEL}",
            "Android ${android.os.Build.VERSION.RELEASE}",
            android.os.Build.SUPPORTED_ABIS.firstOrNull() ?: "arm64-v8a"
        )
    }

    private fun readCpuFreq(): String {
        return try {
            val f = File("/sys/devices/system/cpu/cpu0/cpufreq/scaling_cur_freq")
            if (f.exists()) {
                val khz = f.readText().trim().toLongOrNull() ?: 0L
                "%.2f".format(khz / 1e6)
            } else "0.00"
        } catch (t: Throwable) { "0.00" }
    }

    private fun ping(host: String): Int {
        return try {
            val p = Runtime.getRuntime().exec(arrayOf("ping", "-c", "1", "-W", "1", host))
            val out = p.inputStream.bufferedReader().readText()
            val m = Regex("time=([0-9.]+)").find(out)
            m?.groupValues?.get(1)?.toDoubleOrNull()?.roundToInt() ?: 99
        } catch (t: Throwable) { 99 }
    }
}