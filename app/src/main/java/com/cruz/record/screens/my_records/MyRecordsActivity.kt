package com.cruz.record.screens.profile

import android.content.Intent
import android.content.res.ColorStateList
import android.graphics.Color
import android.os.Bundle
import android.view.LayoutInflater
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.cruz.record.R
import com.cruz.record.screens.add_record.AddRecordActivity
import com.cruz.record.screens.record_details.RecordDetailsActivity

class MyRecordsActivity : AppCompatActivity(), MyRecordsContract.View {

    private lateinit var presenter: MyRecordsContract.Presenter
    private lateinit var layoutRecordsContainer: LinearLayout
    private lateinit var textViewRecordsSubtitle: TextView
    private lateinit var imageViewBack: ImageView
    private lateinit var buttonAddNewRecord: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_my_records)

        layoutRecordsContainer = findViewById(R.id.layoutRecordsContainer)
        textViewRecordsSubtitle = findViewById(R.id.textViewRecordsSubtitle)
        imageViewBack = findViewById(R.id.imageViewBack)
        buttonAddNewRecord = findViewById(R.id.buttonAddNewRecord)

        presenter = MyRecordsPresenter(this, MyRecordsModel())

        imageViewBack.setOnClickListener { presenter.onBackClicked() }
        buttonAddNewRecord.setOnClickListener { presenter.onAddRecordClicked() }

        presenter.loadRecords()
    }

    override fun populateRecordsList(records: List<MyRecordsContract.RecordItem>) {
        layoutRecordsContainer.removeAllViews()
        val inflater = LayoutInflater.from(this)

        for (item in records) {
            val recordView = inflater.inflate(R.layout.item_profile_record_row, layoutRecordsContainer, false)

            val imageViewIcon = recordView.findViewById<ImageView>(R.id.imageViewRowIcon)
            val textViewType = recordView.findViewById<TextView>(R.id.textViewRowType)
            val textViewTime = recordView.findViewById<TextView>(R.id.textViewRowTime)
            val textViewDesc = recordView.findViewById<TextView>(R.id.textViewRowDescription)

            imageViewIcon.setImageResource(item.iconResId)
            if (item.backgroundTintHex != null) {
                imageViewIcon.backgroundTintList = ColorStateList.valueOf(Color.parseColor(item.backgroundTintHex))
            }

            textViewType.text = item.type
            textViewTime.text = item.timeAgo
            textViewDesc.text = "${item.title}\n${item.description}"

            recordView.setOnClickListener {
                presenter.onRecordClicked(item.id)
            }

            layoutRecordsContainer.addView(recordView)
        }
    }

    override fun setRecordsSubtitle(count: Int) {
        textViewRecordsSubtitle.text = "$count records you've added"
    }

    override fun navigateBack() {
        finish()
    }

    override fun navigateToRecordDetails(recordId: String) {
        val intent = Intent(this, RecordDetailsActivity::class.java)
        intent.putExtra("RECORD_ID", recordId)
        startActivity(intent)
    }

    override fun navigateToAddRecord() {
        val intent = Intent(this, AddRecordActivity::class.java)
        startActivity(intent)
    }
}