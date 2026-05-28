package com.cruz.record.screens.welcome

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import com.cruz.record.R
import com.cruz.record.screens.register.RegisterActivity
import com.cruz.record.screens.login.LoginActivity

class WelcomeActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_welcome)

        val buttonWelcomeLogin = findViewById<Button>(R.id.buttonWelcomeLogin)
        val buttonWelcomeSignUp = findViewById<Button>(R.id.buttonWelcomeSignUp)


        buttonWelcomeLogin.setOnClickListener {
            startActivity(Intent(this, LoginActivity::class.java))
        }

        buttonWelcomeSignUp.setOnClickListener {
            startActivity(Intent(this, RegisterActivity::class.java))
        }
    }
}