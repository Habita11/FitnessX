package com.habita.fitnestx.presentation.components

import android.content.Context
import android.util.AttributeSet
import android.util.Log
import android.view.LayoutInflater
import android.widget.ImageView
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.navigation.NavController
import com.habita.fitnestx.R

class BottomNavBar @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
    defStyleAttr: Int = 0
): ConstraintLayout(context, attrs, defStyleAttr) {
    private var bottomNavBar: ConstraintLayout
     var homeIcon :ImageView
     var activityIcon :ImageView
     var cameraIcon :ImageView
     var profileIcon :ImageView

//    private var navController: NavController? = null

    init {
        val view = LayoutInflater.from(context).inflate(R.layout.bottom_navbar, this, true)
         bottomNavBar = view.findViewById(R.id.bottom_navbar)
         homeIcon = bottomNavBar.findViewById(R.id.homeIcon_navbar)
         activityIcon = bottomNavBar.findViewById(R.id.activityIcon_navbar)
         cameraIcon = bottomNavBar.findViewById(R.id.camera_navbar)
         profileIcon = bottomNavBar.findViewById(R.id.profile_navbar)

    }



}