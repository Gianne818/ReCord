package com.cruz.record.screens.record_details

import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.cruz.record.R

class RecordDetailsActivity : AppCompatActivity(), RecordDetailsContract.View {

    private lateinit var presenter: RecordDetailsContract.Presenter

    private lateinit var imageViewBack: ImageView
    private lateinit var textViewRecordType: TextView
    private lateinit var textViewRecordMeta: TextView
    private lateinit var textViewRecordTitle: TextView
    private lateinit var textViewRecordDescription: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_record_details)

        val recordId = intent?.getStringExtra("RECORD_ID") ?: "dummy_id"

        initViews()

        presenter = RecordDetailsPresenter(this, RecordDetailsModel(), recordId)

        imageViewBack.setOnClickListener {
            presenter.onBackClicked()
        }
    }

    private fun initViews() {
        imageViewBack = findViewById(R.id.imageViewBack)
        textViewRecordType = findViewById(R.id.textViewRecordType)
        textViewRecordMeta = findViewById(R.id.textViewRecordMeta)
        textViewRecordTitle = findViewById(R.id.textViewRecordTitle)
        textViewRecordDescription = findViewById(R.id.textViewRecordDescription)
    }

    override fun populateRecordDetails(
        type: String,
        title: String,
        authorName: String,
        timeAgo: String,
        description: String
    ) {
        textViewRecordType.text = type
        textViewRecordMeta.text = "$authorName • $timeAgo"
        textViewRecordTitle.text = title
        textViewRecordDescription.text = description
    }

    override fun navigateBack() {
        finish()
    }

    override fun showMessage(message: String) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
    }
}