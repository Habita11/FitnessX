package com.habita.fitnestx.domain.repository

import com.habita.fitnestx.domain.models.Exercise
import com.habita.fitnestx.domain.models.MainResponse
import com.habita.fitnestx.data.remote.retrofit.RetrofitInstance

class AppRepository {
    private val api = RetrofitInstance.api
     suspend fun getExercises(currentOffset:Int, limit:Int) : MainResponse<List<Exercise>> {
      return api.getExercises(currentOffset,limit)
    }
}