package com.droidunplugged.composesharedviewmodelsample.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.droidunplugged.composesharedviewmodelsample.viewmodel.AuthSharedViewModel

@Composable
fun LoginScreen(navController: NavController, viewModel: AuthSharedViewModel) {
    Column(modifier = Modifier.padding(16.dp)) {
        Text("Login Screen")
        TextField(
            value = viewModel.username.value,
            onValueChange = { viewModel.username.value = it },
            label = { Text("Username") }
        )
        Spacer(modifier = Modifier.height(8.dp))
        Button(onClick = {
            navController.navigate("register")
        }) {
            Text("Go to Register")
        }
    }
}
