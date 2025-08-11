package com.example.login

import android.annotation.SuppressLint
import android.content.Intent
import android.content.res.Configuration
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TextFieldDefaults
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
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.constraintlayout.compose.ConstraintLayout
import com.example.login.ui.theme.LogInTheme


class MainActivity : ComponentActivity() {
    @SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        println("Main Activity onCreate()")
        enableEdgeToEdge()
        setContent {
            var isDarkTheme by rememberSaveable { mutableStateOf(false) }
            LogInTheme(darkTheme = isDarkTheme) {
                Scaffold(modifier = Modifier.fillMaxSize()) {
                    LoginPage(
                        isDarkTheme = isDarkTheme,
                        onToggleTheme = { isDarkTheme = !isDarkTheme }
                    )
                }
            }

        }
    }
    override fun onStart() {
        super.onStart()
        println("Main Activity onStart()")
    }

    override fun onResume() {
        super.onResume()
        println("Main Activity onResume()")
    }

    override fun onPause() {
        super.onPause()
        println("Main Activity onPause()")
    }

    override fun onStop() {
        super.onStop()
        println("Main Activity onStop()")
    }

    override fun onDestroy() {
        super.onDestroy()
        println("Main Activity onDestroy()")
    }

    override fun onRestart() {
        super.onRestart()
        println("Main Activity onCreate()")
    }
}

@Composable
fun LoginPage(
    isDarkTheme: Boolean,
    onToggleTheme: () -> Unit
){
    var username by remember { mutableStateOf("")}
    var password by remember { mutableStateOf("")}
    var message by remember { mutableStateOf("")}
    var passwordVisible by remember { mutableStateOf(false) }

    val context = LocalContext.current
    val loginManager = remember { LoginManager() }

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
        val(userField, passwordField, loginButton, forgotButton, statusText, passwordCheck, modeButton) = createRefs()
        Button(
            onClick = onToggleTheme,
            modifier = Modifier.constrainAs(modeButton) {
                top.linkTo(parent.top, margin = 100.dp)
                start.linkTo(parent.start)
            },
            colors = ButtonDefaults.buttonColors(
                containerColor = Color.Transparent,
                contentColor = MaterialTheme.colorScheme.onPrimary
            ),
        ) {
            Icon(
                imageVector = Icons.Default.Star,
                contentDescription = "Dark/Light Mode"
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text(text = "Switch Dark/Light Mode")
        }

        Text(
            text = message,
            color = if (message == "Success!") Color.Green else Color.Red,
            modifier = Modifier.constrainAs(statusText) {
                top.linkTo(modeButton.top, margin = 100.dp)
                start.linkTo(parent.start)
                end.linkTo(parent.end)
            }
        )
        StyledOutlinedTextField(
            value = username,
            onValueChange = {username = it},
            label ="Username or email",
            icon = Icons.Default.Person,

            modifier = Modifier.constrainAs(userField){
                top.linkTo(statusText.top, margin = 30.dp)
                start.linkTo(parent.start)
                end.linkTo(parent.end)
            },
            contentDescription = "User Icon",
        )
        StyledOutlinedTextField(
            value = password,
            onValueChange = {password = it},
            label = "Password",
            modifier = Modifier.constrainAs(passwordField){
                top.linkTo(userField.bottom, margin = 16.dp)
                start.linkTo(parent.start)
                end.linkTo(parent.end)
            },
            icon = Icons.Default.Lock,
            contentDescription = "Password Icon",
            isPassword = true,
            passwordVisible = passwordVisible,
            onPasswordToggle = { passwordVisible = !passwordVisible }
        )
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier
                .padding(top = 8.dp)
                .constrainAs(passwordCheck) {
                    top.linkTo(passwordField.bottom, margin = 8.dp)
                    start.linkTo(passwordField.start)
                }
        ) {
            Checkbox(
                checked = passwordVisible,
                onCheckedChange = { passwordVisible = it },
                colors = CheckboxDefaults.colors(
                    checkedColor =MaterialTheme.colorScheme.onPrimary,
                    uncheckedColor = MaterialTheme.colorScheme.secondary
                )
            )
            Text(
                text = "Show password",
                color = MaterialTheme.colorScheme.secondary
            )
        }
        Box(
            modifier = Modifier
                .width(280.dp)
                .constrainAs(loginButton) {
                    top.linkTo(passwordCheck.bottom, margin = 16.dp)
                    start.linkTo(parent.start)
                    end.linkTo(parent.end)
                }
                .background(
                    brush = Brush.verticalGradient(
                        colors = listOf(MaterialTheme.colorScheme.onPrimary, MaterialTheme.colorScheme.onSecondary)
                    ),
                    shape = RoundedCornerShape(12.dp)
                )
        ) {
            Button(
                onClick = {
                    val isValid = loginManager.validateCredentials(username, password)
                    message = if (isValid) "Success!" else "Invalid"
                    if (isValid) {
                        val intent = Intent(context, SecondActivity::class.java)
                        intent.putExtra("username", username)
                        intent.putExtra("darkMode", isDarkTheme)
                        context.startActivity(intent)
                    }
                },
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color.Transparent,
                    contentColor = MaterialTheme.colorScheme.primary
                ),
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Login")
            }
        }


        TextButton(
            onClick = { Toast.makeText(context, "admin, 1234", Toast.LENGTH_SHORT).show()},
            modifier = Modifier
                .padding(top = 8.dp)
                .constrainAs(forgotButton)
                {
                    top.linkTo(loginButton.bottom)
                    start.linkTo(parent.start)
                    end.linkTo(parent.end)
                },
        ){
            Text(
                text = "Forgot password?",
                color = MaterialTheme.colorScheme.secondary,
                fontSize = 14.sp,
            )
        }

        val (noAccountText, divider, socialMediaText, socialMediaOptions) = createRefs()
        Row(
            modifier = Modifier
                .constrainAs(noAccountText){
                    top.linkTo(forgotButton.bottom, margin = 16.dp)
                    start.linkTo(parent.start)
                    end.linkTo(parent.end)
                },
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Don't have an account?",
                color = MaterialTheme.colorScheme.tertiary
                )
            TextButton(onClick = { }) {
                Text(
                    text = "Sign up",
                    color = MaterialTheme.colorScheme.onPrimary
                )
            }
        }

        Column(
            modifier = Modifier
                .constrainAs(divider) {
                    top.linkTo(noAccountText.bottom, margin = 16.dp)
                    start.linkTo(parent.start)
                    end.linkTo(parent.end)
                },
            horizontalAlignment = Alignment.CenterHorizontally
        ){
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth()
            ) {
                HorizontalDivider(
                    modifier = Modifier.weight(1f),
                    thickness = 1.dp,
                    color =MaterialTheme.colorScheme.secondary
                )
                Text(
                    text = "OR",
                    modifier = Modifier.padding(horizontal = 8.dp),
                    color =MaterialTheme.colorScheme.secondary
                )
                HorizontalDivider(
                    modifier = Modifier.weight(1f),
                    thickness = 1.dp,
                    color =MaterialTheme.colorScheme.secondary
                )
            }
        }
        Text(
            modifier = Modifier
                .padding(top = 8.dp)
                .constrainAs(socialMediaText)
                {
                    top.linkTo(divider.bottom)
                    start.linkTo(parent.start)
                    end.linkTo(parent.end)
                },
            text = "Sign up with Social Networks",
            color =MaterialTheme.colorScheme.secondary

        )
        Row(
            modifier = Modifier
                .padding(top = 8.dp)
                .constrainAs(socialMediaOptions) {
                    top.linkTo(socialMediaText.bottom, margin = 8.dp)
                    start.linkTo(parent.start)
                    end.linkTo(parent.end)
                },
            horizontalArrangement = Arrangement.spacedBy(24.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Image(
                painter = painterResource(id = R.drawable.fb_ic),
                contentDescription = "Facebook",
                modifier = Modifier.width(40.dp)
            )
            Image(
                painter = painterResource(id = R.drawable.google_ic),
                contentDescription = "Google",
                modifier = Modifier.width(40.dp)
            )
            Image(
                painter = painterResource(id = R.drawable.insta_ic),
                contentDescription = "Instagram",
                modifier = Modifier.width(40.dp)
            )
        }
    }
}

@Composable
fun StyledOutlinedTextField(
    value: String,
    onValueChange: (String) -> Unit,
    label: String,
    icon: ImageVector,
    contentDescription: String,
    modifier: Modifier = Modifier,
    isPassword: Boolean = false,
    passwordVisible: Boolean = false,
    onPasswordToggle: (() -> Unit)? = null
) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        shape = RoundedCornerShape(16.dp),
        modifier = modifier,
        colors = TextFieldDefaults.colors(
            focusedIndicatorColor = MaterialTheme.colorScheme.onPrimary,
            unfocusedIndicatorColor = MaterialTheme.colorScheme.onPrimary,
            focusedContainerColor = Color.Transparent,
            unfocusedContainerColor = Color.Transparent,
            focusedLabelColor = MaterialTheme.colorScheme.onPrimary,
            unfocusedLabelColor = MaterialTheme.colorScheme.secondary,
            focusedTextColor = MaterialTheme.colorScheme.tertiary,
            unfocusedTextColor =  MaterialTheme.colorScheme.tertiary,
            cursorColor = MaterialTheme.colorScheme.onPrimary
        ),
        label = { Text(label) },
        leadingIcon = {
            Icon(
                imageVector = icon,
                contentDescription = contentDescription,
                tint = MaterialTheme.colorScheme.secondary
            )
        },
        singleLine = true,
        visualTransformation = if (isPassword && !passwordVisible)
            androidx.compose.ui.text.input.PasswordVisualTransformation()
        else
            androidx.compose.ui.text.input.VisualTransformation.None,
    )
}

@Preview(
    name = "Light Mode",
    showBackground = true,
    uiMode = Configuration.UI_MODE_NIGHT_NO
)
@Composable
fun LoginPagePreviewLight() {
    LogInTheme (darkTheme = false) {
        LoginPage(isDarkTheme = false, onToggleTheme = {})
    }
}

@Preview(
    name = "Dark Mode",
    showBackground = true,
    uiMode = Configuration.UI_MODE_NIGHT_YES
)
@Composable
fun LoginPagePreviewDark() {
    LogInTheme(darkTheme = true) {
        LoginPage(isDarkTheme = true, onToggleTheme = {})
    }
}