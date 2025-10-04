package com.habita.fitnestx.services.local_notifications

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.util.Log

class NotificationReceiver : BroadcastReceiver() {

    companion object {
        const val NOTIFICATION_ID = "notification_id"
        const val NOTIFICATION_TITLE = "notification_title"
        const val NOTIFICATION_CONTENT = "notification_content"
    }

    override fun onReceive(context: Context, intent: Intent) {
        Log.d("NotificationReceiver", "Received notification broadcast")

        val notificationId = intent.getIntExtra(NOTIFICATION_ID, 1)
        val title = intent.getStringExtra(NOTIFICATION_TITLE) ?: "Daily Reminder"
        val content = intent.getStringExtra(NOTIFICATION_CONTENT) ?: "Don't forget to check the app!"

        val notificationHelper = NotificationHelper(context)
        notificationHelper.sendNotification(notificationId, title, content)

        // Reschedule for next day
        val scheduler = NotificationScheduler(context)
        scheduler.scheduleNextDayNotification(title, content)
    }
}