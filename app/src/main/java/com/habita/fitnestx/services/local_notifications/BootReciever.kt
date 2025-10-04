package com.habita.fitnestx.services.local_notifications

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.util.Log

class BootReceiver : BroadcastReceiver() {

    override fun onReceive(context: Context, intent: Intent) {
        if (intent.action == Intent.ACTION_BOOT_COMPLETED ||
            intent.action == Intent.ACTION_MY_PACKAGE_REPLACED) {

            Log.d("BootReceiver", "Device booted, rescheduling notifications")

            val scheduler = NotificationScheduler(context)
            if (scheduler.isNotificationEnabled()) {
                val (hour, minute) = scheduler.getNotificationTime()
                val prefs = context.getSharedPreferences("notification_prefs", Context.MODE_PRIVATE)
                val title = prefs.getString("notification_title", "Daily Reminder") ?: "Daily Reminder"
                val content = prefs.getString("notification_content", "Don't forget to check the app!") ?: "Don't forget to check the app!"

                scheduler.scheduleDailyNotification(hour, minute, title, content)
            }
        }
    }
}
