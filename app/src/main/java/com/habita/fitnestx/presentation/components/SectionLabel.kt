package com.habita.fitnestx.presentation.components

import android.content.Context
import android.util.AttributeSet
import android.view.LayoutInflater
import android.widget.TextView
import androidx.constraintlayout.widget.ConstraintLayout
import com.habita.fitnestx.R
import androidx.core.content.withStyledAttributes


class SectionLabel @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
    defStyleAttr: Int = 0
) : ConstraintLayout(context, attrs, defStyleAttr) {
    private var textView: TextView

    init {
        val view = LayoutInflater.from(context).inflate(R.layout.section_label, this, true)
        textView = view.findViewById(R.id.section_label)
        context.withStyledAttributes(attrs, R.styleable.SectionLabel) {
            textView.text = getString(R.styleable.SectionLabel_label)
        }

    }
}