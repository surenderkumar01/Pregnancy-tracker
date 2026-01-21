package com.example.pregnancytracker.presentaion.screen


import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon

import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.pregnancytracker.data.roomdatabase.AppDatabase
import com.example.pregnancytracker.data.repositoryImp.VitalsRepository
import com.example.pregnancytracker.presentaion.uiComponents.AlertDialogVitals
import com.example.pregnancytracker.presentaion.uiComponents.TopBar
import com.example.pregnancytracker.presentaion.uiComponents.TrackerCard
import com.example.pregnancytracker.presentaion.viewModel.VitalsViewModel
import com.example.pregnancytracker.presentaion.viewModel.VitalsViewModelFactory
import com.example.pregnancytracker.ui.theme.Button

@Composable
fun HomeScreen() {

    val context = LocalContext.current


    val db = remember {
        AppDatabase.getInstance(context)
    }
    val repository = remember {
        VitalsRepository(db.vitalsDao())
    }


    val viewModel: VitalsViewModel = viewModel(
        factory = VitalsViewModelFactory(repository)
    )

    val vitalsList by viewModel.state.collectAsState(initial = emptyList())
    var isDialog by remember { mutableStateOf(false) }

    Scaffold(
        modifier = Modifier
            .fillMaxSize()
            .statusBarsPadding(),
        topBar = { TopBar() },
        floatingActionButton = {
            FloatingActionButton(
                onClick = { isDialog = true },
                shape = RoundedCornerShape(100.dp),
                containerColor = Button
            ) {
                Icon(
                    imageVector = Icons.Default.Add,
                    contentDescription = null,
                    tint = Color.White
                )
            }
        }
    ) { InnerPaddinng ->

        if (isDialog) {
            AlertDialogVitals(
                onDismiss = { isDialog = false },
                onSubmit = { item ->
                    viewModel.saveVitals(item)
                    isDialog = false
                }
            )
        }

        LazyColumn(contentPadding = InnerPaddinng) {
            items(vitalsList) { item ->
                TrackerCard(
                    item.Heart_Rate,
                    item.Weight,
                    item.Baby_Kicks_Count,
                    item.Blood_Pressureval,
                    item.timestamp
                )
            }
        }
    }
}
