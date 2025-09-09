package com.example.myapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight.Companion.Bold
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.myapp.ui.theme.MyAppTheme
import com.example.myapp.ui.theme.RepoData

val dummyRepos = listOf(
    RepoData(
        image = android.R.drawable.ic_menu_gallery,
        repoName = "Compose Showcase",
        repoDesc = "Sample Jetpack Compose UI components.",
        starsCount = "120",
        language = "Kotlin"
    ),
    RepoData(
        image = android.R.drawable.ic_menu_camera,
        repoName = "CameraX Demo",
        repoDesc = "A demo app showing CameraX API usage.",
        starsCount = "89",
        language = "Kotlin"
    ),
    RepoData(
        image = android.R.drawable.ic_menu_info_details,
        repoName = "WeatherApp",
        repoDesc = "Get weather updates with OpenWeather API.",
        starsCount = "150",
        language = "Java"
    ),
    RepoData(
        image = android.R.drawable.ic_menu_search,
        repoName = "Searchify",
        repoDesc = "Powerful search engine with indexing.",
        starsCount = "230",
        language = "Kotlin"
    ),
    RepoData(
        image = android.R.drawable.ic_menu_gallery,
        repoName = "NotesApp",
        repoDesc = "A clean note-taking application.",
        starsCount = "75",
        language = "Kotlin"
    ),
    RepoData(
        image = android.R.drawable.ic_menu_camera,
        repoName = "PhotoEditor",
        repoDesc = "Lightweight photo editing tools.",
        starsCount = "180",
        language = "Java"
    ),
    RepoData(
        image = android.R.drawable.ic_menu_info_details,
        repoName = "TaskManager",
        repoDesc = "Organize tasks with priorities.",
        starsCount = "60",
        language = "Kotlin"
    ),
    RepoData(
        image = android.R.drawable.ic_menu_search,
        repoName = "MovieDB",
        repoDesc = "Movie info app using TMDB API.",
        starsCount = "310",
        language = "Kotlin"
    ),
    RepoData(
        image = android.R.drawable.ic_menu_gallery,
        repoName = "MusicPlayer",
        repoDesc = "Local music playback with playlists.",
        starsCount = "95",
        language = "Java"
    ),
    RepoData(
        image = android.R.drawable.ic_menu_camera,
        repoName = "InstaClone",
        repoDesc = "Instagram-like social media app.",
        starsCount = "450",
        language = "Kotlin"
    ),
    RepoData(
        image = android.R.drawable.ic_menu_info_details,
        repoName = "ChatApp",
        repoDesc = "Real-time chat using Firebase.",
        starsCount = "510",
        language = "Kotlin"
    ),
    RepoData(
        image = android.R.drawable.ic_menu_search,
        repoName = "Ecommerce",
        repoDesc = "E-commerce shopping app prototype.",
        starsCount = "290",
        language = "Kotlin"
    ),
    RepoData(
        image = android.R.drawable.ic_menu_gallery,
        repoName = "CalculatorX",
        repoDesc = "Advanced calculator with history.",
        starsCount = "130",
        language = "Java"
    ),
    RepoData(
        image = android.R.drawable.ic_menu_camera,
        repoName = "FitnessTracker",
        repoDesc = "Track workouts and progress.",
        starsCount = "200",
        language = "Kotlin"
    ),
    RepoData(
        image = android.R.drawable.ic_menu_info_details,
        repoName = "CryptoTracker",
        repoDesc = "Track cryptocurrency prices.",
        starsCount = "370",
        language = "Kotlin"
    )
)

class MainActivity3 : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyAppTheme {
                Column (modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())){
                    Header3()
                    Roposlist(repos = dummyRepos)
                }
            }
        }
    }
}

@Composable
fun Header3() {
    Row(
        modifier = Modifier
            .background(Color.White)
            .fillMaxWidth()
            .padding(16.dp, 56.dp, 16.dp, 20.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            "Githup Repositories",
            modifier = Modifier
                .fillMaxWidth(),
            fontSize = 28.sp,
            textAlign = TextAlign.Center,
            fontWeight = Bold
        )
    }
}


@Composable
fun Roposlist(repos: List<RepoData>) {
    LazyColumn(
        contentPadding = PaddingValues(8.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)) {
        items(repos.size) { index ->
            val repo = repos[index]
            RepoItem(
                painter = painterResource(id = repo.image),
                repoName = repo.repoName,
                repoDesc = repo.repoDesc,
                starsCount = repo.starsCount,
                language = repo.language
            )
        }
    }
}


@Preview(showBackground = true)
@Composable
fun PreviewScreen3(){
    Column (modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())){
        Header3()
        Roposlist(repos = dummyRepos)
    }
}
