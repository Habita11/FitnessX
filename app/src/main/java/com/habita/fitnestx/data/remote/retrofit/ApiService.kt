package com.habita.fitnestx.data.remote.retrofit

import com.habita.fitnestx.domain.models.Exercise
import com.habita.fitnestx.domain.models.MainResponse
import retrofit2.http.GET
import retrofit2.http.Query

interface ApiService {
@GET("/api/v1/exercises/filter")
suspend fun getExercises(
    @Query("offset") offset: Int,
    @Query("limit") limit: Int
): MainResponse<List<Exercise>>

}