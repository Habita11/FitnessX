package com.habita.fitnestx.presentation.screens.home.fragments

import android.Manifest
import android.app.TimePickerDialog
import android.content.Context
import android.content.pm.PackageManager
import android.os.Build
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import android.widget.Switch
import android.widget.TextView
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.core.content.ContextCompat
import androidx.fragment.app.Fragment
import androidx.navigation.NavController
import androidx.navigation.fragment.findNavController
import com.habita.fitnestx.R
import com.habita.fitnestx.services.local_notifications.NotificationScheduler
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale

class NotificationFragment : Fragment() {
    private lateinit var notificationScheduler: NotificationScheduler
    private lateinit var switchDailyNotifications: Switch
    private lateinit var tvSelectedTime: TextView
    private lateinit var btnSelectTime: Button
    private lateinit var etTitle: EditText
    private lateinit var etContent: EditText
    private lateinit var btnSaveSettings: Button

    private var selectedHour = 17
    private var selectedMinute = 45

    // Permission launcher for Android 13+
    private val requestPermissionLauncher = registerForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { isGranted ->
        if (!isGranted) {
            Toast.makeText(
                context,
                "Notification permission is required for daily notifications",
                Toast.LENGTH_LONG
            ).show()
            switchDailyNotifications.isChecked = false
        }
    }


    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_notification, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val navController : NavController =findNavController()
        val backButton = view.findViewById<ImageView>(R.id.arrow_back_header)
        backButton.setOnClickListener {
           navController.navigate(R.id.homeFragment)


    }
        notificationScheduler = NotificationScheduler(requireContext())
        initializeViews(view)
        loadSettings()
        setupListeners()
        checkNotificationPermission()


    }

//
    private fun loadSettings() {
        switchDailyNotifications.isChecked = notificationScheduler.isNotificationEnabled()
        val (hour, minute) = notificationScheduler.getNotificationTime()
        selectedHour = hour
        selectedMinute = minute
        updateTimeDisplay()

        val prefs = requireContext().getSharedPreferences("notification_prefs",
            Context.MODE_PRIVATE
        )
        etTitle.setText(prefs.getString("notification_title", "Daily Reminder"))
        etContent.setText(prefs.getString("notification_content", "Don't forget to check the app!"))
    }

    private fun setupListeners() {
        switchDailyNotifications.setOnCheckedChangeListener { _, isChecked ->
            if (isChecked) {
                if (hasNotificationPermission()) {
                    saveAndScheduleNotification()
                } else {
                    requestNotificationPermission()
                    switchDailyNotifications.isChecked = false
                }
            } else {
                notificationScheduler.cancelDailyNotification()
                Toast.makeText(context, "Daily notifications disabled", Toast.LENGTH_SHORT).show()
            }
        }

        btnSelectTime.setOnClickListener {
            showTimePicker()
        }

        btnSaveSettings.setOnClickListener {
            if (switchDailyNotifications.isChecked) {
                saveAndScheduleNotification()
            }
        }
    }
    private fun initializeViews(view: View) {
        switchDailyNotifications = view.findViewById(R.id.switchDailyNotifications)
        tvSelectedTime = view.findViewById(R.id.tvSelectedTime)
        btnSelectTime = view.findViewById(R.id.btnSelectTime)
        etTitle = view.findViewById(R.id.etNotificationTitle)
        etContent = view.findViewById(R.id.etNotificationContent)
        btnSaveSettings = view.findViewById(R.id.btnSaveSettings)
    }
    private fun showTimePicker() {
        TimePickerDialog(
            requireContext(),
            { _, hourOfDay, minute ->
                selectedHour = hourOfDay
                selectedMinute = minute
                updateTimeDisplay()
            },
            selectedHour,
            selectedMinute,
            true // 24 hour format
        ).show()
    }

    private fun updateTimeDisplay() {
        val timeFormat = SimpleDateFormat("HH:mm", Locale.getDefault())
        val calendar = Calendar.getInstance().apply {
            set(Calendar.HOUR_OF_DAY, selectedHour)
            set(Calendar.MINUTE, selectedMinute)
        }
        tvSelectedTime.text = "Selected time: ${timeFormat.format(calendar.time)}"
    }

    private fun saveAndScheduleNotification() {
        val title = etTitle.text.toString().trim()
        val content = etContent.text.toString().trim()

        if (title.isEmpty()) {
            Toast.makeText(context, "Please enter a notification title", Toast.LENGTH_SHORT).show()
            return
        }

        if (content.isEmpty()) {
            Toast.makeText(context, "Please enter notification content", Toast.LENGTH_SHORT).show()
            return
        }

        notificationScheduler.scheduleDailyNotification(selectedHour, selectedMinute, title, content)
        Toast.makeText(
            context,
            "Daily notification scheduled for ${
                String.format(
                    "%02d:%02d",
                    selectedHour,
                    selectedMinute
                )
            }",
            Toast.LENGTH_LONG
        ).show()
    }

    private fun hasNotificationPermission(): Boolean {
        return if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            ContextCompat.checkSelfPermission(
                requireContext(),
                Manifest.permission.POST_NOTIFICATIONS
            ) == PackageManager.PERMISSION_GRANTED
        } else {
            true
        }
    }

    private fun requestNotificationPermission() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            requestPermissionLauncher.launch(android.Manifest.permission.POST_NOTIFICATIONS)
        }
    }

    private fun checkNotificationPermission() {
        if (!hasNotificationPermission()) {
            Toast.makeText(
                context,
                "Please grant notification permission to receive daily reminders",
                Toast.LENGTH_LONG
            ).show()
        }
    }
}