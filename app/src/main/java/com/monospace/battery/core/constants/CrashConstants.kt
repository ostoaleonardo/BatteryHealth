package com.monospace.battery.core.constants

object CrashConstants {
    const val KEY_LAST_SCREEN = "last_screen"
    const val KEY_SERVICE_RUNNING = "service_running"
    const val KEY_CHANNEL_IMPORTANCE = "fgs_channel_importance"
    const val KEY_NOTIFICATIONS_ENABLED = "fgs_notifications_enabled"
    const val KEY_BILLING_LAUNCH_CODE = "billing_launch_code"
    const val KEY_BILLING_UPDATE_CODE = "billing_update_code"
    const val KEY_WIDGET = "widget"
    const val KEY_APP_WIDGET_ID = "appWidgetId"
    const val KEY_WIDGET_COUNT = "widgets_%s_count"

    const val LOG_SERVICE_CREATE = "Service onCreate"
    const val LOG_SERVICE_START_COMMAND = "Service onStartCommand"
    const val LOG_SERVICE_DESTROY = "Service onDestroy"
    const val LOG_FOREGROUND_STARTED = "startForeground returned"
    const val LOG_RECEIVER_ACTION = "Receiver action"
    const val LOG_PAGER_NEXT_PAGE = "Pager widget next page"
    const val LOG_BILLING_LAUNCH = "launchBillingFlow"
    const val LOG_BILLING_UPDATE_ERROR = "Purchases update error"

    const val ERROR_SERVICE_INIT = "Failed to initialize service"
    const val ERROR_BATTERY_BROADCAST = "Battery broadcast failed"
    const val ERROR_FOREGROUND_START = "startForeground failed"
    const val ERROR_SERVICE_START = "Could not start alert service"
    const val ERROR_MONITORING_UPDATE = "Could not update monitoring service"
    const val ERROR_WIDGET_REFRESH = "Widget refresh failed"
    const val ERROR_WIDGET_LOOKUP = "Widget lookup failed"
}
