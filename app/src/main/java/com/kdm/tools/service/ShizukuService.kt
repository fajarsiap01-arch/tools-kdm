package com.kdm.tools.service

import android.content.pm.PackageManager
import rikka.shizuku.Shizuku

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
        return try {
            val p = ProcessBuilder("sh", "-c", cmd)
                .redirectErrorStream(true)
                .start()
            val out = p.inputStream.bufferedReader().readText()
            p.waitFor()
            out.trim()
        } catch (t: Throwable) { "ERR: ${t.message}" }
    }

    fun setResolution(w: Int, h: Int) = exec("wm size ${w}x${h}")
    fun resetResolution() = exec("wm size reset")
    fun setDensity(dpi: Int) = exec("wm density $dpi")
    fun resetDensity() = exec("wm density reset")
    fun forceStop(pkg: String) = exec("am force-stop $pkg")
}
