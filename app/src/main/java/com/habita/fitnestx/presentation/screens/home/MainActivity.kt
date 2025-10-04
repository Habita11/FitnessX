package com.habita.fitnestx.presentation.screens.home

import android.os.Build
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.util.Log
import android.view.View
import android.view.Window
import android.view.WindowInsets
import android.view.WindowManager
import androidx.activity.enableEdgeToEdge
import androidx.annotation.RequiresApi
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.core.graphics.toColor
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.navigation.fragment.NavHostFragment
import com.habita.fitnestx.R
import com.habita.fitnestx.presentation.components.BottomNavBar

class MainActivity : AppCompatActivity() {
    @RequiresApi(Build.VERSION_CODES.R)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        WindowInsets. Type. tappableElement()
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val hostFragment =
            supportFragmentManager.findFragmentById(R.id.nav_host_fragment_activity_main) as NavHostFragment
        val navController = hostFragment.navController

        val bottomNavBar = findViewById<BottomNavBar>(R.id.homebottom_navbar)
        val homeIcon = bottomNavBar.homeIcon
        val activityIcon = bottomNavBar.activityIcon
        val cameraIcon = bottomNavBar.cameraIcon
        val profileIcon = bottomNavBar.profileIcon

        bottomNavBar.homeIcon.setOnClickListener {
            navController.navigate(R.id.homeFragment)
            homeIcon.setImageResource(R.drawable.home_navbar_active)
            profileIcon.setImageResource(R.drawable.profile_navbar)
            cameraIcon.setImageResource(R.drawable.camera_navbar)
            activityIcon.setImageResource(R.drawable.activity)
        }
        bottomNavBar.activityIcon.setOnClickListener {
            navController.navigate(R.id.activityStatusFragment)
            activityIcon.setImageResource(R.drawable.activity_active)
            homeIcon.setImageResource(R.drawable.home_navbar)
            profileIcon.setImageResource(R.drawable.profile_navbar)
            cameraIcon.setImageResource(R.drawable.camera_navbar)

        }
        bottomNavBar.cameraIcon.setOnClickListener {
            navController.navigate(R.id.cameraFragment)
            cameraIcon.setImageResource(R.drawable.camera_active)
            activityIcon.setImageResource(R.drawable.activity)
            homeIcon.setImageResource(R.drawable.home_navbar)
            profileIcon.setImageResource(R.drawable.profile_navbar)
        }
        bottomNavBar.profileIcon.setOnClickListener {
            navController.navigate(R.id.profileFragment)
            homeIcon.setImageResource(R.drawable.home_navbar)
            profileIcon.setImageResource(R.drawable.profile_active)
            cameraIcon.setImageResource(R.drawable.camera_navbar)
            activityIcon.setImageResource(R.drawable.activity)
        }
       navController.addOnDestinationChangedListener{
           _, destination, _ ->
           if (destination.id == R.id.homeFragment ) {
               bottomNavBar.visibility = View.VISIBLE
           }else{
               bottomNavBar.visibility = View.GONE
           }

       }

    }

}