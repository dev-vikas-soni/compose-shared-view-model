package com.droidunplugged.composesharedviewmodelsample.viewmodel

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel

class AuthSharedViewModel : ViewModel() {
    var username = mutableStateOf("")
}
