package com.habita.fitnestx.presentation.components

import android.content.Context
import android.util.AttributeSet
import android.view.LayoutInflater
import androidx.constraintlayout.widget.ConstraintLayout
import com.habita.fitnestx.R

class ExerciseSchedule @JvmOverloads
constructor(
    context :Context,
    attrs: AttributeSet? = null,
    defAttrStyle : Int = 0
):ConstraintLayout(context,attrs,defAttrStyle) {

    init {
        LayoutInflater.from(context).inflate(R.layout.exercise_schedule_card,this,true)
    }
}