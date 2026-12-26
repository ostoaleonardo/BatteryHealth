package com.monospace.battery.widgets

import android.appwidget.AppWidgetManager
import android.content.ComponentName
import android.content.Context
import androidx.datastore.preferences.core.longPreferencesKey
import androidx.glance.appwidget.GlanceAppWidget
import androidx.glance.appwidget.GlanceAppWidgetManager
import androidx.glance.appwidget.state.updateAppWidgetState
import com.monospace.battery.core.constants.CrashConstants
import com.monospace.battery.core.utils.CrashReporter
import com.monospace.battery.widgets.charging.BatteryLevelWidget
import com.monospace.battery.widgets.charging.BatteryLevelWidgetReceiver
import com.monospace.battery.widgets.cycles.ChargeCyclesWidget
import com.monospace.battery.widgets.cycles.ChargeCyclesWidgetReceiver
import com.monospace.battery.widgets.pager.BatteryPagerWidget
import com.monospace.battery.widgets.pager.BatteryPagerWidgetReceiver
import java.util.concurrent.CancellationException

object WidgetsUpdater {

    private const val TAG = "WidgetsUpdater"

    val REFRESH_KEY = longPreferencesKey("refresh")

    suspend fun updateLive(context: Context) {
        refresh(context, BatteryLevelWidgetReceiver::class.java, BatteryLevelWidget())
        refresh(context, BatteryPagerWidgetReceiver::class.java, BatteryPagerWidget())
    }

    suspend fun updateAll(context: Context) {
        updateLive(context)
        refresh(context, ChargeCyclesWidgetReceiver::class.java, ChargeCyclesWidget())
    }

    suspend fun refresh(context: Context, receiver: Class<*>, widget: GlanceAppWidget) {
        val name = widget::class.java.simpleName

        runCatching {
            val manager = GlanceAppWidgetManager(context)
            val appWidgetIds = AppWidgetManager.getInstance(context)
                .getAppWidgetIds(ComponentName(context, receiver))

            CrashReporter.key(CrashConstants.KEY_WIDGET_COUNT.format(name), appWidgetIds.size)

            appWidgetIds.forEach { appWidgetId ->
                runCatching {
                    val id = manager.getGlanceIdBy(appWidgetId)
                    updateAppWidgetState(context, id) { it[REFRESH_KEY] = System.nanoTime() }
                    widget.update(context, id)
                }.onFailure {
                    if (it is CancellationException) throw it

                    CrashReporter.record(
                        TAG,
                        CrashConstants.ERROR_WIDGET_REFRESH,
                        it,
                        CrashConstants.KEY_WIDGET to name,
                        CrashConstants.KEY_APP_WIDGET_ID to appWidgetId
                    )
                }
            }
        }.onFailure {
            if (it is CancellationException) throw it
            CrashReporter.record(TAG, "${CrashConstants.ERROR_WIDGET_LOOKUP}: $name", it)
        }
    }
}
