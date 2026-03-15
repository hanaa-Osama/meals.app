package com.example.mealzapp.presentation

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.meals_app.Domain.entity.Category
import com.example.mealzapp.R

class MealsAdapter(
    private var mealsList: List<Category>
) : RecyclerView.Adapter<MealsAdapter.MealsViewHolder>() {

    class MealsViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val mealName: TextView = view.findViewById(R.id.txtMeal)
        val mealImage: ImageView = view.findViewById(R.id.imgMeal)
        val mealDescription: TextView = view.findViewById(R.id.txtDescription)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MealsViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_meal, parent, false)

        return MealsViewHolder(view)
    }

    override fun getItemCount(): Int = mealsList.size

    override fun onBindViewHolder(holder: MealsViewHolder, position: Int) {
        val meal = mealsList[position]
        holder.mealName.text = meal.strCategory
        holder.mealDescription.text = meal.strCategoryDescription
        
        Glide.with(holder.itemView.context)
            .load(meal.strCategoryThumb)
            .placeholder(R.drawable.placeholder)
            .error(R.drawable.placeholder)
            .into(holder.mealImage)
    }

    fun updateData(newMeals: List<Category>) {
        mealsList = newMeals
        notifyDataSetChanged()
    }
}