package com.habita.fitnestx.domain.models

data class MainResponse<T>(
    val success : Boolean,
    val metaData : MetaData?,
    val data : T
)
