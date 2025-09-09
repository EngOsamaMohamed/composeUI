package com.example.myapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.ui.Alignment
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight.Companion.Bold
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.myapp.ui.theme.MyAppTheme
import androidx.compose.material3.ButtonDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.graphics.graphicsLayer

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyAppTheme {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(Color(0xFFE9E9E9)),
                    verticalArrangement = Arrangement.Top,
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Header()
                    Spacer(modifier = Modifier.height(12.dp))
                    Column(
                        verticalArrangement = Arrangement.SpaceBetween ,
                        horizontalAlignment = Alignment.CenterHorizontally,
                        modifier = Modifier
                            .fillMaxHeight()
                    ) {
                        Column (modifier = Modifier
                            . padding(24.dp , 0.dp),
                            verticalArrangement = Arrangement.Center,
                            horizontalAlignment = Alignment.CenterHorizontally){
                            Body()
                            Spacer(modifier = Modifier.height(16.dp))
                            Row(
                                horizontalArrangement = Arrangement.SpaceEvenly,
                                modifier = Modifier
                                    .fillMaxWidth()
                            ) {
                                Data(
                                    name = "1525",
                                    painter = painterResource(R.drawable.star),
                                    color = Color.Yellow
                                )
                                Data(
                                    name = "python",
                                    painter = painterResource(id = R.drawable.circle),
                                    color = Color.Blue
                                )
                                Data(
                                    name = "347",
                                    painter = painterResource(id = R.drawable.merge_git),
                                    color = Color.Black
                                )
                            }
                            Spacer(modifier = Modifier.height(24.dp))
                            Text("Shared Repository for opened-sourced projects from the Google Ai Language team ",
                                fontSize = 24.sp)
                        }
                        Button(
                            onClick = {},
                            shape = RoundedCornerShape(8.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF242E82)),
                            modifier = Modifier
                                .padding(16.dp)
                                .fillMaxWidth()
                        ) {
                            Text(
                                text = "Show issues",
                                fontSize = 24.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color.White,
                                modifier = Modifier.padding(8.dp)
                            )
                        }


                    }
                }
            }
        }
        }
    }

@Composable
fun Header() {
    Row(
        modifier = Modifier
            .background(Color.White)
            .fillMaxWidth()
            .padding(16.dp, 56.dp, 16.dp, 20.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Image(
            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
            contentDescription = null,
            alignment = Alignment.Center,
            modifier = Modifier
                .width(32.dp)
                .height(32.dp)
        )
        Row(
            modifier = Modifier
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.Center
            ) {
                Text(
                "Details",
                fontSize = 32.sp,
                fontWeight = Bold
                    )
            }
    }
}

@Composable
fun Body() {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(12.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Icon(
            painter = painterResource(id = R.drawable.google_icon),
            contentDescription = null,
            tint = Color.Unspecified,
            modifier = Modifier
                .size(200.dp)
        )
        Spacer(modifier = Modifier.height(4.dp))
        Text(
            "language",
            fontSize = 28.sp,
            fontWeight = Bold
        )
    }
}

@Composable
fun Data( name:String , painter: Painter , color: Color){
    Row(
        horizontalArrangement = Arrangement.Center,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            name,
            fontSize = 20.sp
        )
        Icon(
            painter = painter,
            contentDescription = null,
            modifier = Modifier
                .padding(4.dp)
                .size(36.dp)
                .rotate(180f)
                .graphicsLayer { scaleX = -1f },
            tint = color
        )
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    MyAppTheme {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Color(0xFFE9E9E9)),
            verticalArrangement = Arrangement.Top,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Header()
            Spacer(modifier = Modifier.height(12.dp))
            Column(
                verticalArrangement = Arrangement.SpaceBetween ,
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier
                    .fillMaxHeight()
            ) {
                Column (modifier = Modifier
                    . padding(24.dp , 0.dp),
                    verticalArrangement = Arrangement.Center,
                    horizontalAlignment = Alignment.CenterHorizontally){
                    Body()
                    Spacer(modifier = Modifier.height(16.dp))
                    Row(
                        horizontalArrangement = Arrangement.SpaceEvenly,
                        modifier = Modifier
                            .fillMaxWidth()
                    ) {
                        Data(
                            name = "1525",
                            painter = painterResource(R.drawable.star),
                            color = Color.Yellow
                        )
                        Data(
                            name = "python",
                            painter = painterResource(id = R.drawable.circle),
                            color = Color.Blue
                        )
                        Data(
                            name = "347",
                            painter = painterResource(id = R.drawable.merge_git),
                            color = Color.Black
                        )
                    }
                    Spacer(modifier = Modifier.height(24.dp))
                    Text("Shared Repository for opened-sourced projects from the Google Ai Language team ",
                        fontSize = 24.sp)
                }
                Button(
                    onClick = {},
                    shape = RoundedCornerShape(8.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF242E82)), // أصفر
                    modifier = Modifier
                        .padding(16.dp)
                        .fillMaxWidth()
                ) {
                    Text(
                        text = "Show issues",
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White,
                        modifier = Modifier.padding(8.dp)
                    )
            }


        }
    }
}
}