package com.habita.fitnestx.presentation.screens.home.fragments

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import androidx.fragment.app.activityViewModels
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.RecyclerView
import com.habita.fitnestx.R
import com.habita.fitnestx.domain.models.InstrumentItem
import com.habita.fitnestx.presentation.navigation.NavigationHelper.goBack
import com.habita.fitnestx.presentation.screens.home.adapters.ExercisesAdapter
import com.habita.fitnestx.presentation.screens.home.adapters.InstrumentsAdapter
import com.habita.fitnestx.presentation.screens.home.viewmodel.HomeViewModel


class ExerciseFragment : Fragment() {
 val homeViewModel : HomeViewModel by activityViewModels()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_exercise, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val instrumentItems =ArrayList<InstrumentItem>()
        val instrumentsRecyclerView :RecyclerView =view.findViewById(R.id.instruments_recycler)
        val exercisesRecyclerView =view.findViewById<RecyclerView>(R.id.exercises_recycler)
        homeViewModel.exercises.observe(viewLifecycleOwner){
            exercises->exercisesRecyclerView.adapter=ExercisesAdapter(exercises,requireContext(),findNavController())

        }
        instrumentItems.add(InstrumentItem("Barbels",R.drawable.barbel))
        instrumentItems.add(InstrumentItem("Barbels",R.drawable.barbel))
        instrumentItems.add(InstrumentItem("Barbels",R.drawable.barbel))
        instrumentItems.add(InstrumentItem("Barbels",R.drawable.barbel))
        instrumentItems.add(InstrumentItem("Barbels",R.drawable.barbel))

       instrumentsRecyclerView.adapter=InstrumentsAdapter(instrumentItems)

        val navController = findNavController()
        val backButton =view.findViewById<ImageView>(R.id.arrow_back_header)
        backButton.setOnClickListener {
         navController.goBack()
        }

    }

    
}