package com.droidunplugged.composesharedviewmodelsample.screens

import android.annotation.SuppressLint
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.droidunplugged.composesharedviewmodelsample.viewmodel.AuthSharedViewModel

@SuppressLint("UnrememberedGetBackStackEntry")
@Composable
fun RegisterScreen(navController: NavController, viewModel: AuthSharedViewModel) {

    Column(modifier = Modifier.padding(16.dp)) {
        Text("Register Screen")
        Text("Username from Login: ${viewModel.username.value}")
        Spacer(modifier = Modifier.height(8.dp))
        Button(onClick = {
            navController.popBackStack("login", inclusive = false)
        }) {
            Text("Back to Login")
        }
    }
}
