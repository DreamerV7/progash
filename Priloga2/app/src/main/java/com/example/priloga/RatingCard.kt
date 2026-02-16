package com.example.priloga

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun RatingCard(
    initialRating: Int,
    onLike: () -> Unit
) {

    var rating by rememberSaveable { mutableIntStateOf(initialRating) }
    var liked by rememberSaveable { mutableStateOf(false) }

    Card {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Text(
                text = "Рейтинг: $rating/10",
                style = MaterialTheme.typography.titleMedium
            )

            Spacer(Modifier.height(12.dp))

            Row {
                Button(onClick = { rating = (rating + 1).coerceAtMost(10) }) { Text("+") }
                Spacer(Modifier.width(8.dp))
                Button(onClick = { rating = (rating - 1).coerceAtLeast(0) }) { Text("-") }
            }

            Spacer(Modifier.height(12.dp))

            FilledTonalButton(
                onClick = {
                    liked = !liked
                    onLike()
                }
            ) {
                Text(if (liked) "♥ В избранном" else "♡ В избранное")
            }
        }
    }
}
