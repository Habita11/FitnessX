package com.habita.fitnestx.presentation.components

import android.content.Context
import android.util.AttributeSet
import android.view.LayoutInflater
import android.view.View
import android.widget.TextView
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.core.content.withStyledAttributes
import com.habita.fitnestx.R

class PageHeader @JvmOverloads constructor(

    context: Context, attrs: AttributeSet? = null, defStyleAttr: Int = 0
) :ConstraintLayout(context, attrs, defStyleAttr) {
    private var headerLabel : TextView
    init {
       val view : View = LayoutInflater.from(context).inflate(R.layout.page_header, this, true)
        headerLabel = view.findViewById(R.id.header_label)
        context.withStyledAttributes(attrs, R.styleable.PageHeader) {
            headerLabel.text = getString(R.styleable.PageHeader_pageName)
        }


    }


}