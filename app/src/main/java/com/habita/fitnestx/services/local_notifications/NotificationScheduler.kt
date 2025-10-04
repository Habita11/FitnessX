package com.habita.fitnestx.services.local_notifications

import android.app.AlarmManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.content.SharedPreferences
import android.os.Build
import android.provider.Settings
import android.util.Log
import java.util.*

class NotificationScheduler(private val context: Context) {

    companion object {
        private const val PREFS_NAME = "notification_prefs"
        private const val KEY_NOTIFICATION_TIME_HOUR = "notification_hour"
        private const val KEY_NOTIFICATION_TIME_MINUTE = "notification_minute"
        private const val KEY_NOTIFICATION_TITLE = "notification_title"
        private const val KEY_NOTIFICATION_CONTENT = "notification_content"
        private const val KEY_NOTIFICATIONS_ENABLED = "notifications_enabled"
        private const val DEFAULT_HOUR = 9 // 9 AM
        private const val DEFAULT_MINUTE = 0
        private const val REQUEST_CODE = 1001
    }

    private val prefs: SharedPreferences = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
    private val alarmManager = context.getSystemService(Context.ALARM_SERVICE) as AlarmManager

    fun scheduleDailyNotification(
        hour: Int = DEFAULT_HOUR,
        minute: Int = DEFAULT_MINUTE,
        title: String = "Daily Reminder",
        content: String = "Don't forget to check the app!"
    ) {
        // Save preferences
        prefs.edit().apply {
            putInt(KEY_NOTIFICATION_TIME_HOUR, hour)
            putInt(KEY_NOTIFICATION_TIME_MINUTE, minute)
            putString(KEY_NOTIFICATION_TITLE, title)
            putString(KEY_NOTIFICATION_CONTENT, content)
            putBoolean(KEY_NOTIFICATIONS_ENABLED, true)
            apply()
        }

        // Check if we can schedule exact alarms (Android 12+)
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
            if (!alarmManager.canScheduleExactAlarms()) {
                // Redirect user to settings to enable exact alarms
                val intent = Intent(Settings.ACTION_REQUEST_SCHEDULE_EXACT_ALARM)
                intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK
                context.startActivity(intent)
                return
            }
        }

        scheduleAlarm(hour, minute, title, content)
        Log.d("NotificationScheduler", "Daily notification scheduled for $hour:$minute")
    }

    private fun scheduleAlarm(hour: Int, minute: Int, title: String, content: String) {
        val intent = Intent(context, NotificationReceiver::class.java).apply {
            putExtra(NotificationReceiver.NOTIFICATION_ID, REQUEST_CODE)
            putExtra(NotificationReceiver.NOTIFICATION_TITLE, title)
            putExtra(NotificationReceiver.NOTIFICATION_CONTENT, content)
        }

        val pendingIntent = PendingIntent.getBroadcast(
            context,
            REQUEST_CODE,
            intent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )

        val calendar = Calendar.getInstance().apply {
            set(Calendar.HOUR_OF_DAY, hour)
            set(Calendar.MINUTE, minute)
            set(Calendar.SECOND, 0)
            set(Calendar.MILLISECOND, 0)

            // If the time has already passed today, schedule for tomorrow
            if (timeInMillis <= System.currentTimeMillis()) {
                add(Calendar.DAY_OF_MONTH, 1)
            }
        }

        try {
            alarmManager.setRepeating(
                AlarmManager.RTC_WAKEUP,
                calendar.timeInMillis,
                AlarmManager.INTERVAL_DAY,
                pendingIntent
            )
        } catch (e: SecurityException) {
            Log.e("NotificationScheduler", "Failed to schedule alarm: ${e.message}")
        }
    }

    fun scheduleNextDayNotification(title: String, content: String) {
        val hour = prefs.getInt(KEY_NOTIFICATION_TIME_HOUR, DEFAULT_HOUR)
        val minute = prefs.getInt(KEY_NOTIFICATION_TIME_MINUTE, DEFAULT_MINUTE)
        scheduleAlarm(hour, minute, title, content)
    }

    fun cancelDailyNotification() {
        val intent = Intent(context, NotificationReceiver::class.java)
        val pendingIntent = PendingIntent.getBroadcast(
            context,
            REQUEST_CODE,
            intent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )

        alarmManager.cancel(pendingIntent)

        prefs.edit().apply {
            putBoolean(KEY_NOTIFICATIONS_ENABLED, false)
            apply()
        }

        Log.d("NotificationScheduler", "Daily notification cancelled")
    }

    fun isNotificationEnabled(): Boolean {
        return prefs.getBoolean(KEY_NOTIFICATIONS_ENABLED, false)
    }

    fun getNotificationTime(): Pair<Int, Int> {
        val hour = prefs.getInt(KEY_NOTIFICATION_TIME_HOUR, DEFAULT_HOUR)
        val minute = prefs.getInt(KEY_NOTIFICATION_TIME_MINUTE, DEFAULT_MINUTE)
        return Pair(hour, minute)
    }
}