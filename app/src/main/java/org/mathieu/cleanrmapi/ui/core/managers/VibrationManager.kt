package org.mathieu.cleanrmapi.ui.core.managers

import android.content.Context
import android.os.VibrationEffect
import org.mathieu.cleanrmapi.ui.core.extensions.getVibrator

/**
 * Wraps the device vibrator so that view models can make the phone vibrate without touching
 * any Android API themselves.
 *
 * Provided as a single instance by Koin (see `managerModule`). Requires the
 * `android.permission.VIBRATE` permission declared in the manifest.
 *
 * @param context Application context used to reach the vibrator service.
 */
class VibrationManager(context: Context) {

    private val vibrator = context.getVibrator()

    /**
     * Makes the device vibrate once. Does nothing on devices without a vibrator.
     *
     * @param durationMillis Duration of the vibration in milliseconds.
     */
    fun vibrate(durationMillis: Long = 50) {
        if (!vibrator.hasVibrator()) return
        // Some devices don't have the vibration feature (such as tablets or certain emulators). We check before calling vibrate()
        // so these devices don't run this function because it would be useless

        vibrator.vibrate(
            VibrationEffect.createOneShot(durationMillis, VibrationEffect.DEFAULT_AMPLITUDE)
        )
    }
}
