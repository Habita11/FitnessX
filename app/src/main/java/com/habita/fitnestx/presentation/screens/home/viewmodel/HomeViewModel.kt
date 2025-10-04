package com.habita.fitnestx.presentation.screens.home.viewmodel

import android.util.Log
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.habita.fitnestx.domain.models.Exercise
import com.habita.fitnestx.domain.repository.AppRepository
import kotlinx.coroutines.launch

class HomeViewModel() : ViewModel() {
    private val appRepository: AppRepository =AppRepository()
    private val _exercises = MutableLiveData<List<Exercise>>()
    val exercises: LiveData<List<Exercise>> = _exercises
    private var currentOffset = 0
    private val limit = 20
    var isLoading = true
    fun getExercisesData() {
            viewModelScope.launch {
                try {
                    val response = appRepository.getExercises(currentOffset, limit)
                    _exercises.value =  response.data
                    Log.e("data", response.data.toString())
                } catch (e: Exception) {
                    Log.e("Response Error", e.message.toString())

                }

            }
        }

    }
