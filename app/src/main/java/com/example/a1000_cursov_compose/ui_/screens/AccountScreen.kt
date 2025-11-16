package com.example.a1000_cursov_compose.ui_.screens

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color

@Composable
fun AccountScreen() {

    Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center){
        Text(text = "ACCOUNT SCREEN", color = Color.White)
    }
}