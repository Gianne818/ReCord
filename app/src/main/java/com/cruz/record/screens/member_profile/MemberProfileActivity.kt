package com.cruz.record.screens.member_profile

import android.content.Intent
import android.content.res.ColorStateList
import android.graphics.Color
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.widget.Button
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import com.cruz.record.R
import com.cruz.record.screens.record_details.RecordDetailsActivity

class MemberProfileActivity : AppCompatActivity(), MemberProfileContract.View {

    private lateinit var presenter: MemberProfileContract.Presenter
    private lateinit var layoutAboutContent: LinearLayout
    private lateinit var layoutRecordsContent: LinearLayout
    private lateinit var layoutRecordsListContainer: LinearLayout
    private lateinit var buttonAboutTab: Button
    private lateinit var buttonRecordsTab: Button
    private lateinit var imageViewBack: ImageView

    private lateinit var textViewMemberName: TextView
    private lateinit var textViewTagRelation: TextView
    private lateinit var textViewTagGeneration: TextView
    private lateinit var textViewStatsRecordsCount: TextView
    private lateinit var textViewStatsJoinedMonth: TextView
    private lateinit var textViewAboutTitle: TextView
    private lateinit var textViewAboutCardText: TextView
    private lateinit var textViewDetailRelationValue: TextView
    private lateinit var textViewDetailGenerationValue: TextView
    private lateinit var textViewDetailMemberSinceValue: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_member_profile)

        val memberId = intent?.getStringExtra("MEMBER_ID")

        initViews()

        presenter = MemberProfilePresenter(this, MemberProfileModel(), memberId)

        buttonAboutTab.setOnClickListener { presenter.onAboutTabClicked() }
        buttonRecordsTab.setOnClickListener { presenter.onRecordsTabClicked() }
        imageViewBack.setOnClickListener { presenter.onBackButtonClicked() }

        presenter.start()
        showAboutContent()
    }

    private fun initViews() {
        layoutAboutContent = findViewById(R.id.layoutAboutContent)
        layoutRecordsContent = findViewById(R.id.layoutRecordsContent)
        layoutRecordsListContainer = findViewById(R.id.layoutRecordsListContainer)
        buttonAboutTab = findViewById(R.id.buttonAboutTab)
        buttonRecordsTab = findViewById(R.id.buttonRecordsTab)
        imageViewBack = findViewById(R.id.imageViewBack)

        textViewMemberName = findViewById(R.id.textViewMemberName)
        textViewTagRelation = findViewById(R.id.textViewTagRelation)
        textViewTagGeneration = findViewById(R.id.textViewTagGeneration)
        textViewStatsRecordsCount = findViewById(R.id.textViewStatsRecordsCount)
        textViewStatsJoinedMonth = findViewById(R.id.textViewStatsJoinedMonth)
        textViewAboutTitle = findViewById(R.id.textViewAboutTitle)
        textViewAboutCardText = findViewById(R.id.textViewAboutCardText)
        textViewDetailRelationValue = findViewById(R.id.textViewDetailRelationValue)
        textViewDetailGenerationValue = findViewById(R.id.textViewDetailGenerationValue)
        textViewDetailMemberSinceValue = findViewById(R.id.textViewDetailMemberSinceValue)
    }

    override fun populateProfile(
        name: String,
        relation: String,
        generation: String,
        recordsCount: Int,
        joinedMonth: String,
        aboutText: String,
        memberSinceDate: String
    ) {
        textViewMemberName.text = name
        textViewTagRelation.text = relation
        textViewTagGeneration.text = generation
        textViewStatsRecordsCount.text = recordsCount.toString()
        textViewStatsJoinedMonth.text = joinedMonth
        textViewAboutCardText.text = aboutText
        textViewDetailRelationValue.text = relation
        textViewDetailGenerationValue.text = generation
        textViewDetailMemberSinceValue.text = memberSinceDate

        val word = name.split(" ").firstOrNull() ?: "Member"
        textViewAboutTitle.text = "About $word"
        buttonRecordsTab.text = "Records ($recordsCount)"
    }

    override fun populateRecordsList(records: List<MemberProfileContract.RecordItem>) {
        layoutRecordsListContainer.removeAllViews()
        val inflater = LayoutInflater.from(this)

        for (item in records) {
            val recordView = inflater.inflate(R.layout.item_profile_record_row, layoutRecordsListContainer, false)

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
            textViewDesc.text = item.description

            recordView.setOnClickListener {
                presenter.onRecordItemClicked(item.id)
            }

            layoutRecordsListContainer.addView(recordView)
        }
    }

    override fun showAboutContent() {
        layoutAboutContent.visibility = View.VISIBLE
        layoutRecordsContent.visibility = View.GONE

        val offWhite = ContextCompat.getColor(this, R.color.off_white)
        val slateGray = ContextCompat.getColor(this, R.color.slate_gray)
        val deepBlue = ContextCompat.getColor(this, R.color.deep_blue)

        buttonAboutTab.setTextColor(offWhite)
        buttonAboutTab.background = ContextCompat.getDrawable(this, R.drawable.bg_button_dark)
        buttonAboutTab.backgroundTintList = ColorStateList.valueOf(deepBlue)

        buttonRecordsTab.setTextColor(slateGray)
        buttonRecordsTab.background = ContextCompat.getDrawable(this, android.R.color.transparent)
        buttonRecordsTab.backgroundTintList = null
    }

    override fun showRecordsContent() {
        layoutAboutContent.visibility = View.GONE
        layoutRecordsContent.visibility = View.VISIBLE

        val offWhite = ContextCompat.getColor(this, R.color.off_white)
        val slateGray = ContextCompat.getColor(this, R.color.slate_gray)
        val deepBlue = ContextCompat.getColor(this, R.color.deep_blue)

        buttonAboutTab.setTextColor(slateGray)
        buttonAboutTab.background = ContextCompat.getDrawable(this, android.R.color.transparent)
        buttonAboutTab.backgroundTintList = null

        buttonRecordsTab.setTextColor(offWhite)
        buttonRecordsTab.background = ContextCompat.getDrawable(this, R.drawable.bg_button_dark)
        buttonRecordsTab.backgroundTintList = ColorStateList.valueOf(deepBlue)
    }

    override fun navigateToFamilyTree() {
        finish()
    }

    override fun navigateToRecordDetails(recordId: String) {
        val intent = Intent(this, RecordDetailsActivity::class.java)
        intent.putExtra("RECORD_ID", recordId)
        startActivity(intent)
    }

    override fun showMessage(message: String) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
    }
}