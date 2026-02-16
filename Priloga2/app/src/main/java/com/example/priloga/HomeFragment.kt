package com.example.priloga

import android.os.Bundle
import android.view.View
import android.widget.Button
import androidx.core.os.bundleOf
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class HomeFragment : Fragment(R.layout.fragment_home) {

    private val movies = listOf("Interstellar", "Inception", "Dune")

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val btnSettings = view.findViewById<Button>(R.id.btnSettings)
        val rv = view.findViewById<RecyclerView>(R.id.rvMovies)

        rv.layoutManager = LinearLayoutManager(requireContext())
        rv.adapter = SimpleStringAdapter(movies) { title ->
            val args = bundleOf("movieTitle" to title)
            findNavController().navigate(R.id.action_home_to_movie, args)
        }

        btnSettings.setOnClickListener {
            findNavController().navigate(R.id.action_home_to_settings)
        }
    }
}
