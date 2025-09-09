package com.example.myapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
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
import com.example.myapp.ui.theme.PlayerData

class MainActivity2 : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
            enableEdgeToEdge()
            setContent {
                MyAppTheme {

                }

            }
    }
}


@Composable
fun Playerlist( players :List<PlayerData>) {
    LazyColumn {
        items(players.size){ index ->
            val player = players[index]
            ItemPlayer(
                painter = players[index].image,
                contentDescription = players[index].contentDescription,
                name = players[index].name,
                position = players[index].position
            )
        }

    }
}


@Composable
fun Header2() {
    Row(
        modifier = Modifier
            .background(Color.White)
            .fillMaxWidth()
            .padding(16.dp, 56.dp, 16.dp, 20.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
            Text(
                "Ismailiy Team",
                modifier = Modifier
                    .fillMaxWidth(),
                fontSize = 32.sp,
                textAlign = TextAlign.Center,
                fontWeight = Bold
            )
    }
}

val players : List<PlayerData> = listOf(
    PlayerData(R.drawable.ahmed_adel_abd_elmoneam_goalkaper, "player1", "Ahmed Adel Abd ElMoneam", "goalkeaper"),
    PlayerData(R.drawable.abdalla_mohamed_def, "player2", "Abdalla Mohamed", "Defender"),
    PlayerData(R.drawable.abd_elkarim_mostafa_def, "player3", "Abd Elkarim Mostafa", "Defender"),
    PlayerData(R.drawable.mohamed_ammar_def, "player4", "Mohamed Ammar", "Defender"),
    PlayerData(R.drawable.mohamed_ehab_def, "player5", "Mohamed Ehab", "Defender"),
    PlayerData(R.drawable.mohamed_abdelsamie_mid, "player6", "Mohamed AbdElsamie", "Midfielder"),
    PlayerData(R.drawable.abd_elrahman_katkot_mid, "player7", "Abd ElRahman Katkot", "Midfielder"),
    PlayerData(R.drawable.nader_farag_mid, "player8", "Nader Farag", "Midfielder"),
    PlayerData(R.drawable.mohamed_samir_konta_mid, "player9", "Mohamed Samir Konta", "Midfielder"),
    PlayerData(R.drawable.mohamed_khatary_mid, "player10", "Mohamed Khatary", "Midfielder"),
    PlayerData(R.drawable.anwer_abdelsalam_striker, "player10", "Anwar Abdelsalam", "striker"),
)

