package com.cruz.record.screens.profile

import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.cruz.record.R

class ViewProfileActivity : AppCompatActivity(), ViewProfileContract.View {

    private lateinit var presenter: ViewProfileContract.Presenter

    private lateinit var imageViewBack: ImageView
    private lateinit var buttonSaveChanges: Button
    private lateinit var textViewUserEmail: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_view_profile)

        presenter = ViewProfilePresenter(this, ViewProfileModel())

        imageViewBack = findViewById(R.id.imageViewBack)
        buttonSaveChanges = findViewById(R.id.buttonSaveChanges)
        textViewUserEmail = findViewById(R.id.textViewUserEmail)

        imageViewBack.setOnClickListener { presenter.onBackClicked() }
        buttonSaveChanges.setOnClickListener { presenter.onSaveClicked() }

        val email = intent?.getStringExtra("username")?.let { "$it@gmail.com" }
        presenter.loadProfile(email)
    }

    override fun populateData(email: String) {
        textViewUserEmail.text = email
    }

    override fun navigateBack() {
        finish()
    }

    override fun showMessage(message: String) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
    }
}