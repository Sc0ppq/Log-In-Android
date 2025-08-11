package com.example.login

class LoginManager {
    fun validateCredentials(username: String, password: String): Boolean {
        return username == "admin" && password == "1234"
    }
}