package com.example.priloga

import android.os.Bundle
import android.view.View
import android.widget.TextView
import androidx.compose.ui.platform.ComposeView
import androidx.compose.ui.platform.ViewCompositionStrategy
import androidx.fragment.app.Fragment

class MovieFragment : Fragment(R.layout.fragment_movie) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val title = requireArguments().getString("movieTitle").orEmpty()

        view.findViewById<TextView>(R.id.tvTitle).text = title

        val composeView = view.findViewById<ComposeView>(R.id.composeRating)
        composeView.setViewCompositionStrategy(
            ViewCompositionStrategy.DisposeOnViewTreeLifecycleDestroyed
        )
        composeView.setContent {
            RatingCard(
                initialRating = 7,
                onLike = {  }
            )
        }
    }
}
