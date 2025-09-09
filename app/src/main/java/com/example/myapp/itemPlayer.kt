package com.example.myapp


import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight.Companion.Bold
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp


@Composable
fun ItemPlayer(painter : Int, contentDescription : String, name : String, position : String) {
    Card(
        shape = RoundedCornerShape(12.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
        modifier = Modifier
            .padding(12.dp)
            .fillMaxWidth()
            .height(150.dp)
    ){
        Row {
            Image(
                painter = painterResource(id = painter),
                contentDescription = contentDescription,
                modifier = Modifier
                    .padding(8.dp)
                    .fillMaxHeight()
                    .width(125.dp),
                contentScale= ContentScale.Crop

            )
            Column (
                modifier = Modifier
                    .padding(4.dp)
                    .fillMaxWidth(1f)
                    .fillMaxHeight(),
                verticalArrangement = Arrangement.Center
            ){
                Text(
                    name ,
                    modifier = Modifier
                        .fillMaxWidth(1f)
                        .fillMaxHeight(1f),
                    fontSize = 20.sp,
                    fontWeight = Bold,
                )

                }
        Text(
            text = buildAnnotatedString {
                withStyle(style = SpanStyle(fontWeight = Bold)) {
                    append("Position: ")
                }
                append(position)
            },
            modifier = Modifier.fillMaxWidth(),
            fontSize = 12.sp
        )
            }
        }
    }
