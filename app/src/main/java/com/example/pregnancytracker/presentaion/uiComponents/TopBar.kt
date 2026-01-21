package com.example.pregnancytracker.presentaion.uiComponents

import android.R
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarColors
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.text.font.FontWeight
import com.example.pregnancytracker.ui.theme.CardText
import com.example.pregnancytracker.ui.theme.TopbarColor

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TopBar() {
    TopAppBar(
        title = {
            Text(
                text = "Track My Pregnancy",
                fontWeight = FontWeight.Bold,
                color = CardText

            )
        },
        colors = TopAppBarDefaults.topAppBarColors(
            TopbarColor
        )
    )
}