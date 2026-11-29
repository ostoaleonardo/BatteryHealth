package com.monospace.battery.core.utils

import android.app.ForegroundServiceStartNotAllowedException
import android.os.Build
import android.util.Log
import com.google.firebase.crashlytics.FirebaseCrashlytics
import java.util.concurrent.CancellationException

object CrashReporter {

    fun log(message: String) {
        runCatching { FirebaseCrashlytics.getInstance().log(message) }
    }

    fun key(name: String, value: Any) {
        runCatching {
            val crashlytics = FirebaseCrashlytics.getInstance()
            when (value) {
                is Boolean -> crashlytics.setCustomKey(name, value)
                is Int -> crashlytics.setCustomKey(name, value)
                is Long -> crashlytics.setCustomKey(name, value)
                is Float -> crashlytics.setCustomKey(name, value)
                is Double -> crashlytics.setCustomKey(name, value)
                else -> crashlytics.setCustomKey(name, value.toString())
            }
        }
    }

    fun record(tag: String, message: String, error: Throwable, vararg keys: Pair<String, Any>) {
        Log.e(tag, message, error)
        keys.forEach { (name, value) -> key(name, value) }
        log("$tag: $message (${error.javaClass.simpleName})")
        if (isExpected(error)) return

        runCatching { FirebaseCrashlytics.getInstance().recordException(error) }
    }

    private fun isExpected(error: Throwable): Boolean =
        error is CancellationException ||
                (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S &&
                        error is ForegroundServiceStartNotAllowedException)
}
