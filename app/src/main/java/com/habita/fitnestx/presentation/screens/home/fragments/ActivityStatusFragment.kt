package com.habita.fitnestx.presentation.screens.home.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.habita.fitnestx.R

/**
 * A simple [Fragment] subclass.
 * Use the [ActivityStatusFragment.newInstance] factory method to
 * create an instance of this fragment.
 */
class ActivityStatusFragment : Fragment() {


    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_activity_status, container, false)
    }

}