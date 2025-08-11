package com.example.logintest

import android.annotation.SuppressLint
import android.os.Bundle
import android.text.InputType
import android.widget.Button
import android.widget.CheckBox
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat

class MainActivity : AppCompatActivity() {


    @SuppressLint("SetTextI18n")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        val usernameEdit = findViewById<EditText>(R.id.edit_username)
        val passwordEdit = findViewById<EditText>(R.id.edit_password)
        val statusText = findViewById<TextView>(R.id.text_status)
        val showPasswordCheckbox = findViewById<CheckBox>(R.id.checkbox_show_password)
        val loginButton = findViewById<Button>(R.id.button_login)
        val forgotPasswordText = findViewById<TextView>(R.id.text_forgot_password)

        val loginManager = LoginManager()

        showPasswordCheckbox.setOnCheckedChangeListener { _, isChecked ->
            if (isChecked) {
                passwordEdit.inputType = InputType.TYPE_TEXT_VARIATION_VISIBLE_PASSWORD
            } else {
                passwordEdit.inputType = InputType.TYPE_CLASS_TEXT or InputType.TYPE_TEXT_VARIATION_PASSWORD
            }
            passwordEdit.setSelection(passwordEdit.text.length)
        }


        loginButton.setOnClickListener {
            val username = usernameEdit.text.toString()
            val password = passwordEdit.text.toString()

            val isValid = loginManager.validateCredentials(username, password)
            if (isValid) {
                statusText.text = "Success!"
                statusText.setTextColor(ContextCompat.getColor(this, android.R.color.holo_green_dark))

            } else {
                statusText.text = "Invalid"
                statusText.setTextColor(ContextCompat.getColor(this, android.R.color.holo_red_dark))
            }
        }

        forgotPasswordText.setOnClickListener {
            Toast.makeText(this, "admin, 1234", Toast.LENGTH_SHORT).show()
        }

    }
}
