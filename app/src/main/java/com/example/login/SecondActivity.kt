package com.example.login

import android.annotation.SuppressLint
import android.app.Activity
import android.content.res.Configuration
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Build
import androidx.compose.material.icons.filled.Create
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.constraintlayout.compose.ConstraintLayout
import com.example.login.ui.theme.LogInTheme


class SecondActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        println("SecondActivity onCreate()")
        val username = intent.getStringExtra("username")
        val dark = intent.getBooleanExtra("darkMode", false)
        setContent {
            LogInTheme(darkTheme = dark) {
                SecondScreen(username)
            }
        }
    }

    override fun onStart() {
        super.onStart()
        println("Second Activity onStart()")
    }

    override fun onResume() {
        super.onResume()
        println("Second Activity onResume()")
    }

    override fun onPause() {
        super.onPause()
        println("Second Activity onPause()")
    }

    override fun onStop() {
        super.onStop()
        println("Second Activity onStop()")
    }

    override fun onDestroy() {
        super.onDestroy()
        println("Second Activity onDestroy()")
    }

    override fun onRestart() {
        super.onRestart()
        println("Second Activity onCreate()")
    }
}

@SuppressLint("ContextCastToActivity")
@Composable
fun SecondScreen(username: String?) {
    var number by remember { mutableStateOf("") }
    val numberChecker = remember { NumberChecker() }
    var message by remember { mutableStateOf("")}
    var savedText by rememberSaveable { mutableStateOf("") }


    val activity = LocalContext.current as? Activity
    ConstraintLayout(
        modifier = Modifier
            .fillMaxSize()
            .padding(0.dp)
            .background(
                brush = Brush.verticalGradient(
                    colors = listOf(MaterialTheme.colorScheme.primary, MaterialTheme.colorScheme.background)
                )
            )
    ) {
        val (welcomeText, backButton, checkNumber, messageText, savedInstanceText) = createRefs()

        Button(
            onClick = { activity?.finish() },
            modifier = Modifier.constrainAs(backButton) {
                top.linkTo(parent.top, margin = 20.dp)
                start.linkTo(parent.start)
            },
            colors = ButtonDefaults.buttonColors(
                containerColor = Color.Transparent,
                contentColor = MaterialTheme.colorScheme.onPrimary
            ),
        ) {
            Icon(
                imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                contentDescription = "Back",
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text(text = "Back")
        }

        Text(
            text = "Welcome ${username}!",
            color = MaterialTheme.colorScheme.onPrimary,
            fontSize = 25.sp,
            modifier = Modifier.constrainAs(welcomeText) {
                top.linkTo(backButton.bottom, margin = 100.dp)
                start.linkTo(parent.start)
                end.linkTo(parent.end)
            }
        )

        Row(
            modifier = Modifier.constrainAs(checkNumber) {
                top.linkTo(welcomeText.bottom, margin = 16.dp)
                start.linkTo(parent.start)
                end.linkTo(parent.end)
            },
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {
            StyledOutlinedTextField(
                value = number,
                onValueChange = { number = it },
                modifier = Modifier
                    .padding(end = 8.dp)
                    .width(250.dp),
                label = "Enter a number",
                icon = Icons.Default.Create,
                contentDescription = "Number Icon",
            )

            Box(
                modifier = Modifier
                    .width(95.dp)
                    .background(
                        brush = Brush.verticalGradient(
                            colors = listOf(MaterialTheme.colorScheme.onPrimary, MaterialTheme.colorScheme.onSecondary)
                        ),
                        shape = RoundedCornerShape(12.dp)
                    )
            ) {
                Button(
                    onClick = {
                        val num = number.toIntOrNull()
                        message = when {
                            num == null -> "Please enter a valid number"
                            //numberChecker.isEven(num) -> "$num is Even"
                            num %2 ==0 -> "$num is Even"
                            else -> "$num is Odd"
                        }
                    },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color.Transparent,
                        contentColor = MaterialTheme.colorScheme.primary
                    ),
                ) {
                    Text(text = "Check!")
                }
            }
        }
        Text(
            text = message,
            color = MaterialTheme.colorScheme.onPrimary,
            fontSize = 20.sp,
            modifier = Modifier.constrainAs(messageText) {
                top.linkTo(checkNumber.top, margin = 100.dp)
                start.linkTo(parent.start)
                end.linkTo(parent.end)
            }
        )
        StyledOutlinedTextField(
            value = savedText,
            onValueChange = { savedText = it },
            modifier = Modifier.constrainAs(savedInstanceText) {
                top.linkTo(messageText.top, margin = 30.dp)
                start.linkTo(parent.start)
                end.linkTo(parent.end)
            },
            label = "Enter and rotate",
            icon = Icons.Default.Build,
            contentDescription = "Instance Icon",
        )
    }
}

@Preview(
    name = "Light Mode",
    showBackground = true,
    uiMode = Configuration.UI_MODE_NIGHT_NO
)
@Composable
fun SecondPagePreviewLight() {
    LogInTheme (darkTheme = false) {
        SecondScreen("null")
    }
}

@Preview(
    name = "Dark Mode",
    showBackground = true,
    uiMode = Configuration.UI_MODE_NIGHT_YES
)
@Composable
fun SecondPagePreviewDark() {
    LogInTheme(darkTheme = true) {
        SecondScreen("null")
    }
}