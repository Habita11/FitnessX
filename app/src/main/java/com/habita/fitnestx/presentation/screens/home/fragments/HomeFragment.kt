package com.habita.fitnestx.presentation.screens.home.fragments

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import androidx.fragment.app.activityViewModels
import androidx.fragment.app.viewModels
import androidx.navigation.NavController
import androidx.navigation.fragment.findNavController
import com.habita.fitnestx.R
import com.habita.fitnestx.presentation.components.WorkoutCard
import com.habita.fitnestx.presentation.navigation.NavigationHelper.toExercise
import com.habita.fitnestx.presentation.navigation.NavigationHelper.toNotification
import com.habita.fitnestx.presentation.screens.home.viewmodel.HomeViewModel


class HomeFragment : Fragment() {
var isHome : Boolean = true
    val homeViewModel : HomeViewModel by activityViewModels()
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_home, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        homeViewModel.getExercisesData()
        val navController : NavController = findNavController()
        val workOutCard =view.findViewById<WorkoutCard>(R.id.workout_card_1)
        val goToWorkout = workOutCard.findViewById<ImageView>(R.id.workout_goto_icon)
        goToWorkout.setOnClickListener {
            navController.toExercise()
        }
        val notificationButton = view.findViewById<ImageView>(R.id.notification_box)
        notificationButton.setOnClickListener {
            navController.toNotification()
        }
    }

}