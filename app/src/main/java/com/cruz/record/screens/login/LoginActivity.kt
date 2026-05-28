package com.cruz.record.screens.login

import android.content.Intent
import android.icu.util.Calendar
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.cruz.record.R
import com.cruz.record.screens.dashboard.DashboardActivity
import com.cruz.record.screens.register.RegisterActivity
import java.text.SimpleDateFormat
import java.util.Locale
import androidx.core.content.edit

class LoginActivity : AppCompatActivity(), LoginContract.View {

    private lateinit var presenter : LoginPresenter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)
        presenter = LoginPresenter(this, LoginModel())

        val buttonLogin = findViewById<Button>(R.id.buttonLogin)
        val buttonCreateAccount = findViewById<Button>(R.id.buttonCreateAccount)

        val buttonGoogle = findViewById<Button>(R.id.buttonGoogle)
        val buttonApple = findViewById<Button>(R.id.buttonApple)

        val editTextUsername = findViewById<EditText>(R.id.editTextUsername)
        val editTextPassword = findViewById<EditText>(R.id.editTextPassword)

        buttonLogin.setOnClickListener {
            presenter.onLoginClicked(editTextUsername.text.toString(), editTextPassword.text.toString())
        }

        buttonCreateAccount.setOnClickListener {
            presenter.onRegisterClicked()
        }

        buttonApple.setOnClickListener { presenter.onGoogleOrAppleClicked() }
        buttonGoogle.setOnClickListener { presenter.onGoogleOrAppleClicked() }
    }

    override fun navigateToDashboard(username: String) {
        val sharedPrefs = getSharedPreferences("AppPrefs", MODE_PRIVATE)
        sharedPrefs.edit { putLong("loginTime", System.currentTimeMillis()) }

        val calendar = Calendar.getInstance().time

        val formatter = SimpleDateFormat("MMMM dd, yyyy", Locale.getDefault())
        val formattedDate = formatter.format(calendar)


        val dashboardIntent = Intent(this, DashboardActivity::class.java)
        dashboardIntent.putExtra("date", formattedDate)
        dashboardIntent.putExtra("username", username)
        startActivity(dashboardIntent)
        finish()
    }

    override fun navigateToRegister() {
        startActivity(Intent(this, RegisterActivity::class.java))
        finish()
    }

    override fun showMessage(message: String) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
    }

}