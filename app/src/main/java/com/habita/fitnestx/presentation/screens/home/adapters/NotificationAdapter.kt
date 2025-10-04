package com.habita.fitnestx.presentation.screens.home.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.habita.fitnestx.R
import com.habita.fitnestx.data.local.LocalNotification

class NotificationAdapter(private val notificationItems :ArrayList<LocalNotification>) : RecyclerView.Adapter<NotificationAdapter.NotificationViewHolder>() {

    class NotificationViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView){
        val notificationImage = itemView.findViewById<ImageView>(R.id.notification_image)
        val notificationContent = itemView.findViewById<TextView>(R.id.notification_content)
        val notificationTime = itemView.findViewById<TextView>(R.id.notification_content)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): NotificationViewHolder {
    val view :View =LayoutInflater.from(parent.context).inflate(R.layout.notification_item,parent,false)
     return  NotificationViewHolder(view)
    }

    override fun getItemCount(): Int {;
        return notificationItems.size
    }


    override fun onBindViewHolder(holder: NotificationViewHolder, position: Int) {
        val currentItem = notificationItems[position]
        holder.notificationImage.setImageResource(currentItem.image)
        holder.notificationContent.text = currentItem.content
        holder.notificationTime.text = currentItem.time

    }
}