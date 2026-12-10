package com.example.movieapp.presentation.home

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import com.example.movieapp.R
import com.example.movieapp.domain.model.GetMovie

@Composable
fun MovieCard(getMovie: GetMovie) {

    Card(
        modifier = Modifier
            .width(150.dp)
            .padding(6.dp),

        shape = RoundedCornerShape(12.dp),

        elevation = CardDefaults.cardElevation(
            defaultElevation = 4.dp
        )
    ) {

        Column(
            modifier = Modifier.padding(8.dp)
        ) {

            AsyncImage(
                model = getMovie.Poster.takeIf { it.isNotBlank() && it != "N/A" },
                contentDescription = getMovie.Title,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(180.dp)
                    .clip(RoundedCornerShape(8.dp)),
                contentScale = ContentScale.Crop
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = getMovie.Title,
                style = MaterialTheme.typography.titleSmall,
                maxLines = 1,
            )

            Text(
                text = getMovie.Year,
                style = MaterialTheme.typography.bodySmall
            )
        }
    }
}
@Composable
fun MovieItem(getMovie: GetMovie) {

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp),

        shape = RoundedCornerShape(12.dp),

        elevation = CardDefaults.cardElevation(
            defaultElevation = 4.dp
        )
    ) {

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),

            verticalAlignment = Alignment.CenterVertically
        ) {

            AsyncImage(
                model = getMovie.Poster.takeIf { it.isNotBlank() && it != "N/A" },
                contentDescription = "movie.title",
                modifier = Modifier
                    .size(90.dp, 120.dp)
                    .clip(RoundedCornerShape(8.dp)),
                contentScale = ContentScale.Crop
            )

            Spacer(modifier = Modifier.width(12.dp))

            Column {

                Text(
                    text = getMovie.Title,
                    style = MaterialTheme.typography.titleMedium
                )

                Text(
                    text = getMovie.Year,
                    style = MaterialTheme.typography.bodyMedium
                )

                Text(
                    text = getMovie.Type,
                    style = MaterialTheme.typography.bodySmall
                )
            }
        }
    }
}

@Preview
@Composable
fun SeeAllScreen() {

    Card(
        modifier = Modifier
            .width(150.dp)
            .padding(6.dp),

        shape = RoundedCornerShape(12.dp),

        elevation = CardDefaults.cardElevation(
            defaultElevation = 4.dp
        )
    ) {

        Column(
            modifier = Modifier.padding(8.dp)
        ) {

            AsyncImage(
                model = R.drawable.movilogo ,
                contentDescription = "getMovie.Title",
                modifier = Modifier
                    .fillMaxWidth()
                    .height(180.dp)
                    .clip(RoundedCornerShape(8.dp)),
                contentScale = ContentScale.Crop
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "getMovie.Title",
                style = MaterialTheme.typography.titleSmall,
                maxLines = 1,
            )

            Text(
                text = "getMovie.Year",
                style = MaterialTheme.typography.bodySmall
            )
        }
    }
}
