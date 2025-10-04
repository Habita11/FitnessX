package com.habita.fitnestx.domain.models

import android.os.Parcelable
import androidx.versionedparcelable.ParcelField
import com.google.gson.annotations.SerializedName
import kotlinx.serialization.Serializable


data class Exercise (
    val exerciseId: String,
    val name: String,
    val gifUrl: String,
    val targetMuscles: ArrayList<String>,
    val bodyParts: ArrayList<String>,
    val equipments: ArrayList<String>,
    val secondaryMuscles: ArrayList<String>,
    val instructions: ArrayList<String>,
    )