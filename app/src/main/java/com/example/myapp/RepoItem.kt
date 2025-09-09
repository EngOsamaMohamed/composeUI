package com.example.myapp

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight.Companion.Bold
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp



@Composable
fun RepoItem(painter: Painter, repoName: String, repoDesc: String, starsCount: String, language: String) {
    Card (
        modifier = Modifier
            .fillMaxWidth()
            .height(150.dp)
            .background(Color.White),
        shape = RoundedCornerShape(12.dp)
    ){
        Row (modifier = Modifier.fillMaxSize().padding(8.dp)){
            Image(
                painter = painter,
                contentDescription = null,
                modifier = Modifier
                    .size(68.dp)
                    .padding(top =8.dp)
                    .clip(CircleShape)
            )
            Column(
                modifier = Modifier
                    .fillMaxSize(1f)
                    .padding(4.dp),
                horizontalAlignment = Alignment.Start,
            ) {
                Row (
                    modifier = Modifier
                        .weight(1f),
                    verticalAlignment = Alignment.CenterVertically
                ){
                    Text(repoName ,
                        fontSize = 20.sp,
                        fontWeight = Bold)
                    Spacer(modifier = Modifier.weight(1f))
                    Text(starsCount,
                        fontSize = 20.sp)
                    Image(painter = painterResource(id = R.drawable.star),
                        contentDescription = null,
                        modifier = Modifier
                            .size(32.dp)
                            .padding(start = 8.dp))
                }
                Text(language,
                    fontSize = 16.sp,
                    color = Color(0xFF5A5A5B),
                )
                Spacer(modifier = Modifier.height(16.dp))
                Text(repoDesc,
                    fontSize = 18.sp,
                    modifier = Modifier
                        .weight(1f),
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
            }

        }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewRepoItem() {
        RepoItem(painter= painterResource(R.drawable.circle), repoName="Repo Name", repoDesc="This is a sample repository description.", starsCount="123", language="Kotlin")
    }