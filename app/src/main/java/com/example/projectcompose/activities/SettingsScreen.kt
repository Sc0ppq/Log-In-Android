package com.example.projectcompose.activities

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.constraintlayout.compose.ConstraintLayout
import androidx.constraintlayout.compose.Dimension
import com.example.projectcompose.Prefs
import android.content.res.Configuration
import androidx.compose.material3.SwitchDefaults
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.tooling.preview.Preview
import com.example.projectcompose.ui.theme.ProjectComposeTheme

@Composable
fun SettingsScreen(
    dark: Boolean,
    onDarkChange: (Boolean) -> Unit
) {
    val ctx = LocalContext.current

    ConstraintLayout(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(24.dp)
    ) {
        val (labelRef, switchRef) = createRefs()

        Text(
            text = "Dark theme",
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.onBackground,
            modifier = Modifier.constrainAs(labelRef) {
                top.linkTo(parent.top)
                start.linkTo(parent.start)
                end.linkTo(switchRef.start, margin = 12.dp)
                width = Dimension.fillToConstraints
            }
        )

        Switch(
            checked = dark,
            onCheckedChange = { isChecked ->
                // save in preferences
                Prefs.saveDarkMode(ctx, isChecked)
                // theme change in parent activity
                onDarkChange(isChecked)
            },
            colors = SwitchDefaults.colors(
                checkedTrackColor  = MaterialTheme.colorScheme.primary,
                checkedThumbColor  = MaterialTheme.colorScheme.onPrimary,
                checkedBorderColor = MaterialTheme.colorScheme.primary,

                uncheckedTrackColor  = MaterialTheme.colorScheme.surfaceVariant,
                uncheckedThumbColor  = MaterialTheme.colorScheme.onSurfaceVariant,
                uncheckedBorderColor = MaterialTheme.colorScheme.outline
            ),
            modifier = Modifier.constrainAs(switchRef) {
                top.linkTo(labelRef.top)
                bottom.linkTo(labelRef.bottom)
                end.linkTo(parent.end)
            }
        )
    }
}


@Preview(
    name = "Settings – Light",
    uiMode = Configuration.UI_MODE_NIGHT_NO,
    showBackground = true
)
@Composable
private fun SettingsPreviewLight() {
    ProjectComposeTheme(darkTheme = false, dynamicColor = false) {
        var dark by remember { mutableStateOf(false) }
        SettingsScreen(dark = dark, onDarkChange = { dark = it })
    }
}

@Preview(
    name = "Settings – Dark",
    uiMode = Configuration.UI_MODE_NIGHT_YES,
    showBackground = true
)
@Composable
private fun SettingsPreviewDark() {
    ProjectComposeTheme(darkTheme = true, dynamicColor = false) {
        var dark by remember { mutableStateOf(true) }
        SettingsScreen(dark = dark, onDarkChange = { dark = it })
    }
}

