package com.example.pregnancytracker.presentaion.uiComponents

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Card
import androidx.compose.material3.CardColors
import androidx.compose.material3.CardDefaults
import androidx.compose.foundation.layout.*
import androidx.compose.material3.CardElevation
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.pregnancytracker.R
import com.example.pregnancytracker.ui.theme.Button
import com.example.pregnancytracker.ui.theme.CardColor
import com.example.pregnancytracker.ui.theme.CardText
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale


//@Preview(showBackground = true, showSystemUi = true)
@Composable
fun TrackerCard(
    heartRate: String ,
    weight: String ,
    Baby_Kicks_Count: String ,
    Blood_Pressureval: String,
    time: Long

) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(10.dp)
            .height(140.dp),
        colors = CardDefaults.cardColors(
            containerColor = CardColor
        ),
        elevation = CardDefaults.cardElevation(6.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
                    .padding(top = 10.dp),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {

                // Left Column
                VitalColumn(
                    icon1 = R.drawable.heart,
                    text1 = heartRate+"bpm",
                    icon2 = R.drawable.meter,
                    text2 = weight+"kg"
                )

                //  Right Column
                VitalColumn(
                    icon1 = R.drawable.bloodpresure,
                    text1 = Blood_Pressureval+"mmhg",
                    icon2 = R.drawable.baby,
                    text2 = Baby_Kicks_Count+"kicks" +"    "
                )
            }
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(40.dp)
                    .background(Button),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(end = 10.dp),
                    textAlign = TextAlign.End, text = formatTime(time), color = Color.White
                )
            }
        }
    }
}

@Composable
private fun VitalColumn(
    icon1: Int,
    text1: String,
    icon2: Int,
    text2: String
) {
    Column(
        verticalArrangement = Arrangement.SpaceBetween,
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .fillMaxHeight()
            .padding(10.dp)
    ) {

        VitalRow(icon1, text1)
        VitalRow(icon2, text2)
    }
}

@Composable
private fun VitalRow(icon: Int, text: String) {
    Row(
        verticalAlignment = Alignment.CenterVertically
    ) {
        Image(
            painter = painterResource(icon),
            contentDescription = null,
            modifier = Modifier.size(28.dp)
        )
        Spacer(modifier = Modifier.width(10.dp))
        Text(
            text = text,
            fontWeight = FontWeight.Bold,
            color = CardText
        )
    }
}

fun formatTime(timestamp: Long): String {
    val sdf = SimpleDateFormat("dd MMM yyyy, hh:mm a", Locale.getDefault())
    return sdf.format(Date(timestamp))
}

