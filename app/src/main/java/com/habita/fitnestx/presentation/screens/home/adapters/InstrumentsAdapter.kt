package com.habita.fitnestx.presentation.screens.home.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.habita.fitnestx.R
import com.habita.fitnestx.domain.models.InstrumentItem

class InstrumentsAdapter(private var instrumentItems: ArrayList<InstrumentItem>) : RecyclerView.Adapter<InstrumentsAdapter.InstrumentsViewHolder>() {
    class InstrumentsViewHolder(itemView: View) :RecyclerView.ViewHolder(itemView){
     val instrumentImage = itemView.findViewById<ImageView>(R.id.instrument_item_image)
        val instrumentName = itemView.findViewById<TextView>(R.id.instrument_item_name)
        val instrumentbackground =itemView.findViewById<ImageView>(R.id.instrument_item_bg)

    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): InstrumentsViewHolder {
       val view = LayoutInflater.from(parent.context).inflate(R.layout.instrument_item,parent,false)
        return InstrumentsViewHolder(view)
    }

    override fun getItemCount(): Int {
     return  instrumentItems.size
    }

    override fun onBindViewHolder(holder: InstrumentsViewHolder, position: Int) {
        val item=instrumentItems[position]
        holder.instrumentName.text=item.name
        holder.instrumentImage.setImageResource(item.image)
    }
}