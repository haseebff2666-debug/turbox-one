package com.turboxone.app.data

import android.content.Context
import android.os.Build
import android.os.SystemClock

data class DeviceTelemetry(
    val deviceName: String,
    val androidVersion: String,
    val sdkVersion: Int,
    val uptimeMinutes: Long
)

fun readDeviceTelemetry(context: Context): DeviceTelemetry {
    return DeviceTelemetry(
        deviceName = "${Build.MANUFACTURER} ${Build.MODEL}",
        androidVersion = Build.VERSION.RELEASE,
        sdkVersion = Build.VERSION.SDK_INT,
        uptimeMinutes = SystemClock.elapsedRealtime() / 60000
    )
}
