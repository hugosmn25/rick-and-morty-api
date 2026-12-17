package org.mathieu.cleanrmapi.di

import org.koin.android.ext.koin.androidContext
import org.koin.dsl.module
import org.mathieu.cleanrmapi.ui.core.managers.VibrationManager

/**
 * Koin module of the managers wrapping native capabilities of the device.
 *
 * Each manager is a `single`: one instance shared by the whole application.
 */
val managerModule = module {

    single { VibrationManager(androidContext()) }

}
