package com.example.a1000_cursov_compose.ui_.screens.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.a1000_cursov_compose.R

@Composable
fun DrawHead(onSortedClick: () -> Unit) {

    Column() {
        Row(
            Modifier
                .fillMaxWidth()
                .height(56.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            TextField(
                value = "",
                onValueChange = {},
                placeholder = { Text(text = "Search courses...") },
                shape = RoundedCornerShape(28.dp),
                colors = TextFieldDefaults.colors(
                    focusedContainerColor = colorResource(R.color.darkGray),
                    unfocusedContainerColor = colorResource(R.color.darkGray),
                    focusedPlaceholderColor = colorResource(R.color.liteGray),
                    unfocusedPlaceholderColor = colorResource(R.color.liteGray),
                    focusedIndicatorColor = Color.Transparent,
                    unfocusedIndicatorColor = Color.Transparent
                ), modifier = Modifier.fillMaxWidth(0.8f),

                leadingIcon = {
                    Icon(
                        painterResource(R.drawable.search),
                        contentDescription = ""
                    )
                })


            Box(
                modifier = Modifier
                    .size(56.dp)
                    .background(color = colorResource(R.color.darkGray), shape = CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Icon(painterResource(R.drawable.funnel), contentDescription = "")
            }

        }

        Image(
            painterResource(R.drawable.sort),
            contentDescription = "",
            alignment = Alignment.TopEnd,
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 18.dp)
                .size(width = 156.dp, height = 24.dp)
                .clickable(onClick = onSortedClick)
        )
    }
}