package com.habita.fitnestx.presentation.navigation

import androidx.navigation.NavController
import com.habita.fitnestx.R

object NavigationHelper {
     fun NavController.toHome(){
        navigate(R.id.homeFragment)
    }
    fun NavController.toNotification(){
        navigate(R.id.notificationFragment)
    }
    fun NavController.toExercise(){
        navigate(R.id.exerciseFragment)
    }
    fun NavController.toProfile(){
        navigate(R.id.profileFragment)
    }
    fun  NavController.toCamera(){
        navigate(R.id.cameraFragment)
    }
    fun NavController.goBack(){
        navigateUp()
    }
    fun NavController.toHowTodo(){
        navigate(R.id.howToDoFragment)
    }



}
