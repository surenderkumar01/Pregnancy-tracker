package com.example.pregnancytracker.presentaion.uiComponents

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.pregnancytracker.data.roomdatabase.VitalsModel


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AlertDialogVitals(
    onDismiss: () -> Unit,
    onSubmit: (VitalsModel) -> Unit
) {

    var sysBP by remember { mutableStateOf("") }
    var diaBP by remember { mutableStateOf("") }
    var weight by remember { mutableStateOf("") }
    var babyKicks by remember { mutableStateOf("") }

    AlertDialog(
        onDismissRequest = onDismiss,
        containerColor = Color.White,
        shape = RoundedCornerShape(16.dp),
        title = {
            Text(
                text = "Add Vitals",
                style = MaterialTheme.typography.titleMedium
            )
        },
        text = {
            Column {

                // BP Row
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    OutlinedTextField(
                        value = sysBP,
                        onValueChange = { sysBP = it },
                        placeholder = { Text("Sys BP") },
                        modifier = Modifier.weight(1f),
                        singleLine = true
                    )
                    OutlinedTextField(
                        value = diaBP,
                        onValueChange = { diaBP = it },
                        placeholder = { Text("Dia BP") },
                        modifier = Modifier.weight(1f),
                        singleLine = true
                    )
                }

                Spacer(Modifier.height(12.dp))

                OutlinedTextField(
                    value = weight,
                    onValueChange = { weight = it },
                    placeholder = { Text("Weight ( in kg )") },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true
                )

                Spacer(Modifier.height(12.dp))

                OutlinedTextField(
                    value = babyKicks,
                    onValueChange = { babyKicks = it },
                    placeholder = { Text("Baby Kicks") },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true
                )
            }
        },
        confirmButton = {
            Button(
                onClick = {
                    if (
                        sysBP.isNotBlank() &&
                        diaBP.isNotBlank() &&
                        weight.isNotBlank() &&
                        babyKicks.isNotBlank()
                    ) {
                        onSubmit(
                            VitalsModel(

                                Heart_Rate = diaBP,
                                Weight = weight,
                                Baby_Kicks_Count = babyKicks,
                                Blood_Pressureval = "$sysBP/$diaBP",
                            )
                        )
                        onDismiss()
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(48.dp),
                shape = RoundedCornerShape(10.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF8E44AD) // purple like design
                )
            ) {
                Text(text="Submit", color = Color.White)
            }
        },
        dismissButton = {}
    )
}