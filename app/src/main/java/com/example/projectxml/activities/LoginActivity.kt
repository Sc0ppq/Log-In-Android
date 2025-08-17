package com.example.projectxml.activities

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import com.google.android.material.textfield.TextInputEditText
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.launch
import android.widget.Toast
import com.example.projectxml.database.AppDatabase
import com.example.projectxml.Prefs
import com.example.projectxml.R
import com.example.projectxml.database.User

class LoginActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        // apply theme before setting content view
        Prefs.applySavedTheme(this)
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val etUser = findViewById<TextInputEditText>(R.id.etUsername)
        val etPass = findViewById<TextInputEditText>(R.id.etPassword)
        val btnLogin = findViewById<Button>(R.id.btnLogin)
        val btnSettings = findViewById<Button>(R.id.btnSettings)

        // Prefill username from SharedPreferences
        Prefs.getUsername(this)?.let { savedUser ->
            etUser.setText(savedUser)
        }

        btnLogin.setOnClickListener {
            val u = etUser.text?.toString()?.trim().orEmpty()
            val p = etPass.text?.toString().orEmpty()

            if (u.isEmpty() || p.isEmpty()) {
                Toast.makeText(this, "Set user and Password", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // save username in SharedPreferences
            Prefs.saveUsername(this, u)

            // save in room database
            lifecycleScope.launch {
                AppDatabase.get(this@LoginActivity).userDao()
                    .upsert(User(username = u, lastLogin = System.currentTimeMillis()))
            }

            // continue
            Toast.makeText(this, "Authentified as $u", Toast.LENGTH_SHORT).show()
            startActivity(Intent(this, ListScreenActivity::class.java))
        }

        btnSettings.setOnClickListener {
            startActivity(Intent(this, SettingsActivity::class.java))
        }
    }
}
