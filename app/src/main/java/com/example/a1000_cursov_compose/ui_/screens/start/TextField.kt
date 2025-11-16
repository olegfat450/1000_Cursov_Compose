package com.example.a1000_cursov_compose.ui_.screens.start

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.unit.dp
import com.example.a1000_cursov_compose.R

@Composable
fun TextField(text: String,value: String,onValueChange: (String) -> Unit) {

                     TextField(
                     value = value,
                     onValueChange = onValueChange,
                     colors = TextFieldDefaults.colors(
                         unfocusedIndicatorColor = Color.Transparent,
                         focusedIndicatorColor = Color.Transparent,
                         disabledIndicatorColor = Color.Transparent,
                         focusedPlaceholderColor = colorResource(R.color.liteGray),
                         unfocusedPlaceholderColor = colorResource(R.color.liteGray)
                     ),
                     shape =  RoundedCornerShape(30.dp),
                     placeholder = { Text(text = text) },
                     modifier = Modifier.fillMaxWidth().padding(top = 8.dp).clip(RoundedCornerShape(30.dp)).background(
                         color = colorResource(R.color.darkGray)

                     )
                 )
}