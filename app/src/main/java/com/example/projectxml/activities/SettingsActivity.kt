package com.example.projectxml.activities
import android.annotation.SuppressLint
import android.os.Bundle
import android.widget.Switch
import androidx.appcompat.app.AppCompatActivity
import com.example.projectxml.Prefs
import com.example.projectxml.R

class SettingsActivity : AppCompatActivity() {

    @SuppressLint("UseSwitchCompatOrMaterialCode")
    override fun onCreate(savedInstanceState: Bundle?) {
        Prefs.applySavedTheme(this)
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_settings)

        val swDark = findViewById<Switch>(R.id.switchDark)

        swDark.isChecked = Prefs.isDarkMode(this)

        swDark.setOnCheckedChangeListener { _, isChecked ->
            Prefs.saveDarkMode(this, isChecked)
            Prefs.applySavedTheme(this)
            recreate()
        }
    }
}
