package com.cruz.record.screens.register

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.cruz.record.R
import com.cruz.record.screens.login.LoginActivity
import com.cruz.record.screens.login.LoginContract

class RegisterActivity : AppCompatActivity(), RegisterContract.View {

    private lateinit var presenter: RegisterPresenter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        presenter = RegisterPresenter(this, RegisterModel())
        setContentView(R.layout.activity_register)

        val buttonSubmit = findViewById<Button>(R.id.buttonSubmit)
        val textviewProceedLogin = findViewById<TextView>(R.id.textViewProceedLogin)

        val editTextUsername = findViewById<EditText>(R.id.editTextRegisterUsername)
        val editTextPassword = findViewById<EditText>(R.id.editTextRegisterPassword)
        val editTextConfirmPassword = findViewById<EditText>(R.id.editTextConfirmPassword)

        val buttonGoogle = findViewById<Button>(R.id.buttonRegGoogle)
        val buttonApple = findViewById<Button>(R.id.buttonRegApple)



        buttonSubmit.setOnClickListener {
            val username = editTextUsername.text.toString()
            val password = editTextPassword.text.toString()
            val confirmPassword = editTextConfirmPassword.text.toString()

            presenter.onSubmitClicked(username, password, confirmPassword)
        }

        textviewProceedLogin.setOnClickListener {
            presenter.onProceedLoginClicked()
        }

        buttonApple.setOnClickListener { presenter.onGoogleOrAppleClicked() }
        buttonGoogle.setOnClickListener { presenter.onGoogleOrAppleClicked() }
    }

    override fun navigateToLogin() {
        startActivity(Intent(this, LoginActivity::class.java))
        finish()
    }

    override fun showMessage(message: String) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
    }
}