package com.example.projectcompose.activities

import android.widget.Toast
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.example.projectcompose.ui.theme.ProjectComposeTheme
import android.content.res.Configuration
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.width
import androidx.compose.ui.tooling.preview.Preview
import com.example.projectcompose.list.Movie


@Composable
fun ListScreen(
    movies: List<Movie>,
    onItemClick: (Movie) -> Unit
) {
    LazyColumn(
        modifier = Modifier.fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
        contentPadding = PaddingValues(12.dp)
    ) {
        // key = title
        items(movies, key = { it.title }) { movie ->
            MovieItem(
                movie = movie,
                onClick = { onItemClick(movie) },
                modifier = Modifier.padding(bottom = 12.dp)
            )
        }
    }
}

@Composable
private fun MovieItem(
    movie: Movie,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        onClick = onClick,
        modifier = modifier.width(280.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant
        ),
    ) {
        androidx.compose.foundation.layout.Column(Modifier.padding(16.dp)) {
            Text(
                text = movie.title,
                style = MaterialTheme.typography.titleMedium
            )
            Text(
                text = "${movie.genre} • ${movie.year} • ★ ${movie.rating}",
                style = MaterialTheme.typography.bodyMedium
            )
        }
    }
}

fun demoMovies() = listOf(
    Movie("The Shawshank Redemption", "Drama", 1994, 9.3),
    Movie("The Godfather", "Crime", 1972, 9.2),
    Movie("The Dark Knight", "Action", 2008, 9.0),
    Movie("Pulp Fiction", "Crime", 1994, 8.9),
    Movie("Inception", "Sci-Fi", 2010, 8.8),
    Movie("Fight Club", "Drama", 1999, 8.8),
    Movie("Forrest Gump", "Drama", 1994, 8.8),
    Movie("The Matrix", "Sci-Fi", 1999, 8.7),
    Movie("Interstellar", "Sci-Fi", 2014, 8.6),
    Movie("The Green Mile", "Drama", 1999, 8.6)
)

@Composable
fun ListScreenHost() {
    val ctx = LocalContext.current
    ListScreen(
        movies = demoMovies(),
        onItemClick = { m -> Toast.makeText(ctx, m.title, Toast.LENGTH_SHORT).show() }
    )
}


@Preview(name = "List – Light", uiMode = Configuration.UI_MODE_NIGHT_NO, showBackground = true)
@Composable
private fun ListPreviewLight() {
    ProjectComposeTheme(darkTheme = false, dynamicColor = false) {
        ListScreenHost()
    }
}

@Preview(name = "List – Dark", uiMode = Configuration.UI_MODE_NIGHT_YES, showBackground = true)
@Composable
private fun ListPreviewDark() {
    ProjectComposeTheme(darkTheme = true, dynamicColor = false) {
        ListScreenHost()
    }
}
