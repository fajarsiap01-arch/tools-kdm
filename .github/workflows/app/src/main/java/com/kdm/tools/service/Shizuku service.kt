package com.kdm.tools.service

import android.content.pm.PackageManager
import rikka.shizuku.Shizuku
import java.io.BufferedReader

object ShizukuService {

    fun isBinderAlive(): Boolean = try {
        Shizuku.pingBinder()
    } catch (t: Throwable) { false }

    fun hasPermission(): Boolean = try {
        Shizuku.checkSelfPermission() == PackageManager.PERMISSION_GRANTED
    } catch (t: Throwable) { false }

    fun requestPermission(code: Int = 1001) {
        if (isBinderAlive()) Shizuku.requestPermission(code)
    }

    fun exec(cmd: String): String {
        if (!isBinderAlive() || !hasPermission()) return "ERR: shizuku tidak aktif"
        return try {
            val p = Shizuku.newProcess(arrayOf("sh", "-c", cmd), null, null)
            val out = StringBuilder()
            p.inputStream.bufferedReader().use { r: BufferedReader ->
                var line: String?
                while (true) {
                    line = r.readLine()
                    if (line == null) break
                    out.append(line).append("\n")
                }
            }
            out.toString().trim()
        } catch (t: Throwable) { "ERR: ${t.message}" }
    }

    fun setResolution(w: Int, h: Int) = exec("wm size ${w}x${h}")
    fun resetResolution() = exec("wm size reset")
    fun setDensity(dpi: Int) = exec("wm density $dpi")
    fun resetDensity() = exec("wm density reset")
    fun forceStop(pkg: String) = exec("am force-stop $pkg")
}