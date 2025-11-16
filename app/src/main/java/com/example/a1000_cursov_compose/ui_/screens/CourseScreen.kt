package com.example.a1000_cursov_compose.ui_.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.a1000_cursov.domain.CourseX
import com.example.a1000_cursov_compose.R
import com.example.a1000_cursov_compose.ui_.MainViewModel


@Composable
fun CourseScreen(
    course: CourseX,
    viewModel: MainViewModel,
    onBackClick: () -> Unit
) {

    var favorite by remember { mutableStateOf(course.hasLike) }
    val scrollState = rememberScrollState()

    Column (modifier = Modifier.fillMaxSize().verticalScroll(scrollState)) {
         Box(modifier = Modifier.fillMaxWidth().height(240.dp)){

             Image(painter = painterResource(R.drawable.cover), contentDescription = "", modifier = Modifier.fillMaxSize(), contentScale = ContentScale.Crop)
             Image(painter = painterResource(R.drawable.button_back), contentDescription = "",
                 modifier = Modifier.align (Alignment.CenterStart).size(48.dp)
                     .clickable(onClick = onBackClick))
             Image(painter = painterResource( if(favorite == true) R.drawable.bookmark_on else R.drawable.button_bookmark), contentDescription = "",
                 modifier = Modifier.align (Alignment.CenterEnd).size(48.dp).clickable(onClick = {
                     favorite = !favorite
                     viewModel.addToFavorite(course)}))
             Row(modifier = Modifier.align (Alignment.BottomStart).padding(4.dp).size(width = 46.dp, height = 22.dp)
                 .background(color = colorResource(R.color.glass), shape = RoundedCornerShape(12.dp))
                 , verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.Center) {
                 Image(painterResource(R.drawable.star_fill), contentDescription = "", modifier = Modifier.size(12.dp))
                 Text(text = " " + course.rate, fontSize = 12.sp,)

             }
         }

         Column (modifier = Modifier.fillMaxSize().padding(16.dp)) {
             Text(text = course.title, fontSize = 28.sp)
             Image(painterResource(R.drawable.author), contentDescription = "",
                 modifier = Modifier.padding(top = 16.dp).size(width = 360.dp, height = 40.dp))

            Image(painter = painterResource(R.drawable.buttons), contentDescription = "", modifier = Modifier.fillMaxWidth().padding(top = 16.dp),
                contentScale = ContentScale.Crop)

             Text(text = "О курсе", fontSize = 24.sp, modifier = Modifier.padding(top = 16.dp))

      Text(text = course.text, modifier = Modifier.padding(top = 8.dp))


         }
     }


}



















