package org.mathieu.cleanrmapi.ui.core.extensions

import android.content.Context
import android.os.Build
import android.os.Vibrator
import android.os.VibratorManager

/**
 * Returns the default [Vibrator] of the device, whatever the Android version.
 *
 * From Android 12 (API 31) the vibrator is reached through the [VibratorManager]; before that,
 * it is read directly from the deprecated `VIBRATOR_SERVICE`.
 */
fun Context.getVibrator(): Vibrator =
    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) { // // For new Android versions, the vibrator is accessed via VibratorManager.
        // Since the app must support old Android versions, we use VIBRATOR_SERVICE too
        val vibratorManager = getSystemService(Context.VIBRATOR_MANAGER_SERVICE) as VibratorManager
        vibratorManager.defaultVibrator
    } else {
        @Suppress("DEPRECATION")
        getSystemService(Context.VIBRATOR_SERVICE) as Vibrator
    }
