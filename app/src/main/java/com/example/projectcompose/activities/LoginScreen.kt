package com.example.projectcompose.activities

import android.widget.Toast
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import androidx.constraintlayout.compose.ConstraintLayout
import androidx.constraintlayout.compose.Dimension
import com.example.projectcompose.Prefs
import com.example.projectcompose.database.AppDatabase
import com.example.projectcompose.database.User
import kotlinx.coroutines.launch
import android.content.res.Configuration
import androidx.compose.foundation.background
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.tooling.preview.Preview
import com.example.projectcompose.ui.theme.ProjectComposeTheme

@Composable
fun LoginScreen(
    onOpenSettings: () -> Unit,
    onLoginSuccess: () -> Unit
) {
    val ctx = LocalContext.current
    val scope = rememberCoroutineScope()

    var username by rememberSaveable { mutableStateOf("") }
    var password by rememberSaveable { mutableStateOf("") }
    var showPassword by rememberSaveable { mutableStateOf(false) }

    // prefill username from SharedPreferences
    LaunchedEffect(Unit) {
        Prefs.getUsername(ctx)?.let { username = it }
    }

    ConstraintLayout(
        modifier = Modifier
            .fillMaxSize()
            .padding(0.dp)
            .background(MaterialTheme.colorScheme.background)
    ) {
        val (usernameRef, passwordRef, loginRef, settingsRef) = createRefs()

        OutlinedTextField(
            value = username,
            onValueChange = { username = it },
            label = { Text("Username") },
            singleLine = true,
            shape = RoundedCornerShape(16.dp),
            modifier = Modifier.constrainAs(usernameRef) {
                top.linkTo(parent.top, margin = 32.dp)
                start.linkTo(parent.start)
                end.linkTo(parent.end)
            }
        )

        OutlinedTextField(
            value = password,
            onValueChange = { password = it },
            label = { Text("Password") },
            singleLine = true,
            shape = RoundedCornerShape(16.dp),
            visualTransformation = if (showPassword) VisualTransformation.None else PasswordVisualTransformation(),
            trailingIcon = {
                IconButton(onClick = { showPassword = !showPassword }) {
                    Icon(
                        imageVector = if (showPassword) Icons.Filled.VisibilityOff else Icons.Filled.Visibility,
                        contentDescription = if (showPassword) "Hide password" else "Show password"
                    )
                }
            },
            modifier = Modifier.constrainAs(passwordRef) {
                top.linkTo(usernameRef.bottom, margin = 12.dp)
                start.linkTo(parent.start)
                end.linkTo(parent.end)
            }
        )

        Button(
            onClick = {
                val u = username.trim()
                val p = password
                if (u.isEmpty() || p.isEmpty()) {
                    Toast.makeText(ctx, "Set user and Password", Toast.LENGTH_SHORT).show()
                    return@Button
                }
                Prefs.saveUsername(ctx, u)
                scope.launch {
                    AppDatabase.get(ctx).userDao()
                        .upsert(User(username = u, lastLogin = System.currentTimeMillis()))
                }
                Toast.makeText(ctx, "Authenticated as $u", Toast.LENGTH_SHORT).show()
                onLoginSuccess()
            },
            modifier = Modifier.constrainAs(loginRef) {
                top.linkTo(passwordRef.bottom, margin = 20.dp)
                start.linkTo(parent.start)
                end.linkTo(parent.end)
                width = Dimension.value(280.dp)
            }
        ) { Text("Login") }

        Button(
            onClick = onOpenSettings,
            modifier = Modifier.constrainAs(settingsRef) {
                top.linkTo(loginRef.bottom, margin = 12.dp)
                start.linkTo(parent.start)
                end.linkTo(parent.end)
                width = Dimension.value(280.dp)
            }
        ) { Text("Settings") }
    }
}


@Preview(
    name = "Login – Light",
    uiMode = Configuration.UI_MODE_NIGHT_NO,
    showBackground = true,
)
@Composable
private fun LoginPreviewLight() {
    ProjectComposeTheme(darkTheme = false, dynamicColor = false) {
        LoginScreen(onOpenSettings = {}, onLoginSuccess = {})
    }
}

@Preview(
    name = "Login – Dark",
    uiMode = Configuration.UI_MODE_NIGHT_YES,
    showBackground = true,
)
@Composable
private fun LoginPreviewDark() {
    ProjectComposeTheme(darkTheme = true, dynamicColor = false) {
        LoginScreen(onOpenSettings = {}, onLoginSuccess = {})
    }
}
