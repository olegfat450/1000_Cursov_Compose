package com.example.a1000_cursov_compose.ui_.screens.start

import android.content.Context
import android.content.Intent
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Divider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.net.toUri
import com.example.a1000_cursov_compose.R


@Composable
fun StartScreen(onClick: () -> Unit) {
    var enableButton by remember { mutableStateOf(false) }
    var mailText by remember { mutableStateOf("") }
    var passwordText by remember { mutableStateOf("") }
    val cyrillic = Regex("[а-яА-Я]")
    val context = LocalContext.current

    enableButton = isValid(passwordText, mailText)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(top = 140.dp, end = 16.dp, start = 16.dp)
    ) {
        Text(text = "Вход", fontSize = 28.sp)

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 60.dp)
        ) {
            Text(text = "Email")
            TextField("example@gmail.com", value = mailText) {
                if (!it.contains(cyrillic)) mailText = it
            }

            Spacer(Modifier.height(16.dp))

            Text(text = "Пароль")
            TextField("Введите пароль", value = passwordText) { passwordText = it }

            Spacer(Modifier.height(16.dp))

            Button(
                onClick = onClick,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 24.dp)
                    .height(50.dp),
                enabled = enableButton,
                shape = RoundedCornerShape(30.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = colorResource(R.color.green),
                    contentColor = Color.White
                )
            ) {
                Text(text = "Вход")

            }
            Column(
                modifier = Modifier
                    .padding(top = 16.dp)
                    .fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Row() {
                    Text(text = "Нету аккаунта?")
                    Text(text = " Регистрация", color = colorResource(R.color.green))
                }
                Text(text = "Забыл пароль", color = colorResource(R.color.green))
            }



            Divider(
                modifier = Modifier.padding(top = 32.dp),
                thickness = 1.dp,
                color = colorResource(R.color.stroke)

            )

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 32.dp),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Image(
                    painter = painterResource(R.drawable.button_vk),
                    contentDescription = "",
                    modifier = Modifier
                        .size(width = 156.dp, height = 40.dp)
                        .clickable(onClick = { openBrowser(context = context, "https://vk.com/") })
                )
                Image(
                    painter = painterResource(R.drawable.button_ok),
                    contentDescription = "",
                    modifier = Modifier
                        .size(width = 156.dp, height = 40.dp)
                        .clickable(onClick = { openBrowser(context, "https://ok.ru/") })
                )

            }

        }
    }

}

fun isValid(passwordText: String, mailText: String): Boolean {

    if (passwordText.length < 6) {
        return false
    }
    val mailPattern = Regex(".+@.+\\..+")
    if (!mailPattern.matches(mailText)) return false

    return true
}

private fun openBrowser(context: Context, url: String) {
    val intent = Intent(Intent.ACTION_VIEW, url.toUri())
    context.startActivity(intent)
}






















