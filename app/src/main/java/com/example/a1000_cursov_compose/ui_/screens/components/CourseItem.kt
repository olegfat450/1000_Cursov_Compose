package com.example.a1000_cursov_compose.ui_.screens.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.a1000_cursov.domain.CourseX
import com.example.a1000_cursov_compose.R

@Composable
fun CourseItem(course: CourseX, onHasLikeClick: (CourseX) -> Unit,onCourseClick: (CourseX) -> Unit) {


    Column(
        modifier = Modifier
            .fillMaxWidth()
            .height(236.dp)
            .padding(top = 8.dp, bottom = 8.dp)
            .background(color = colorResource(R.color.darkGray), shape = RoundedCornerShape(16.dp))
    ) {

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .fillMaxHeight(0.5f)
        ) {


            Image(
                painter = painterResource(R.drawable.cover), contentDescription = "",
                modifier = Modifier
                    .fillMaxSize()
                    .clip(shape = RoundedCornerShape(16.dp)), contentScale = ContentScale.Crop,
                alignment = Alignment.TopCenter
            )

            Image(
                painter =  painterResource( id = if(course.hasLike) R.drawable.bookmark_on else R.drawable.bookmark_off) ,
                contentDescription = "",
                modifier = Modifier
                    .align(Alignment.TopEnd).padding(6.dp)
                    .size(28.dp).clickable( onClick = { onHasLikeClick(course)})

            )
            Row(modifier = Modifier.align (Alignment.BottomStart).padding(4.dp).size(width = 46.dp, height = 22.dp)
                .background(color = colorResource(R.color.glass), shape = RoundedCornerShape(12.dp))
                , verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.Center) {
                Image(painterResource(R.drawable.star_fill), contentDescription = "", modifier = Modifier.size(12.dp))
                Text(text = " " + course.rate, fontSize = 12.sp,)

            }

        }
        Column(
            modifier = Modifier
                .padding(8.dp)
                .fillMaxSize(),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Text(text = course.title, fontWeight = FontWeight.Medium)
            Text(
                text = course.text,
                maxLines = 2,
                fontSize = 12.sp,
                color = Color.LightGray,
                lineHeight = 16.sp
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(text = course.price + "\u20BD", fontWeight = FontWeight.Medium)
                Image(
                    painterResource(R.drawable.button_more),
                    contentDescription = "",
                    modifier = Modifier.size(width = 82.dp, height = 16.dp)
                        .clickable(onClick = {onCourseClick(course)})
                )
            }
        }
    }


}