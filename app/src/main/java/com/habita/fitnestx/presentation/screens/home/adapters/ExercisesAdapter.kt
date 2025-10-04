package com.habita.fitnestx.presentation.screens.home.adapters

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.navigation.NavController
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.habita.fitnestx.R
import com.habita.fitnestx.domain.models.Exercise
import com.habita.fitnestx.presentation.navigation.NavigationHelper.toHowTodo


class ExercisesAdapter(private var exercises: List<Exercise>, private val context: Context,private val navController: NavController) :
    RecyclerView.Adapter<ExercisesAdapter.ExercisesViewHolder>() {
    class ExercisesViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
       val exerciseImage: ImageView = itemView.findViewById(R.id.exercise_img)
       val exerciseName: TextView = itemView.findViewById(R.id.exercise_name)
       val targetedMuscle: TextView = itemView.findViewById(R.id.targeted_muscle)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ExercisesViewHolder {
        val view =
            LayoutInflater.from(parent.context).inflate(R.layout.exercise_item, parent, false)
        return ExercisesViewHolder(view)
    }

    override fun getItemCount(): Int {
        return exercises.size
    }

    override fun onBindViewHolder(holder: ExercisesViewHolder, position: Int) {
        val exercise =exercises[position]
       holder.exerciseName.text=exercise.name
        holder.targetedMuscle.text=exercise.targetMuscles[0]
        Glide.with(context)
            .load(exercise.gifUrl)
            .into(holder.exerciseImage)
        holder.itemView.setOnClickListener {
       navController.toHowTodo()
        }
    }
}