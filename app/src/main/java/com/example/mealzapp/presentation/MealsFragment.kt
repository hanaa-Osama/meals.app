package com.example.mealzapp.presentation

import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.mealzapp.R
import androidx.fragment.app.viewModels

class MealsFragment : Fragment(R.layout.fragment_meals) {


    private val viewModel: MealsViewModel by viewModels()
    private lateinit var adapter: MealsAdapter

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        adapter = MealsAdapter(emptyList())

        val recycler = view.findViewById<RecyclerView>(R.id.recyclerMeals)

        recycler.layoutManager = LinearLayoutManager(requireContext())
        recycler.adapter = adapter

        viewModel.getMeals()

        viewModel.mealsLiveData.observe(viewLifecycleOwner) { response ->
            adapter.updateData(response.categories)
        }
    }
}