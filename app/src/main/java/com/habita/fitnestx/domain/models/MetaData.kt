package com.habita.fitnestx.domain.models

data class MetaData(
    val totalPages : Int,
    val totalExercises :Int,
    val currentPage : Int,
    val previousPage : String?,
    val nextPage : String?,
)
