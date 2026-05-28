package com.cruz.record.screens.all_records

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.ImageView
import android.widget.LinearLayout
import androidx.appcompat.app.AppCompatActivity
import com.cruz.record.R
import com.cruz.record.screens.add_record.AddRecordActivity
import com.cruz.record.screens.dashboard.DashboardActivity
import com.cruz.record.screens.family_tree.FamilyTreeActivity
import com.cruz.record.screens.memory_vault.MemoryVaultActivity
import com.cruz.record.screens.profile.ProfileActivity
import com.cruz.record.screens.record_details.RecordDetailsActivity

class AllRecordsActivity : AppCompatActivity(), AllRecordsContract.View {

    private lateinit var presenter: AllRecordsContract.Presenter
    private var username: String? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_all_records)

        username = intent?.getStringExtra("username")
        presenter = AllRecordsPresenter(this, AllRecordsModel())

        initNavigation()
        initRecordClicks()
    }

    private fun initNavigation() {
        findViewById<LinearLayout>(R.id.layoutHomeNav).setOnClickListener { presenter.onHomeClicked() }
        findViewById<LinearLayout>(R.id.layoutFamilyNav).setOnClickListener { presenter.onFamilyClicked() }
        findViewById<LinearLayout>(R.id.layoutAddNav).setOnClickListener { presenter.onAddClicked() }
        findViewById<LinearLayout>(R.id.layoutVaultNav).setOnClickListener { presenter.onVaultClicked() }
        findViewById<LinearLayout>(R.id.layoutProfileNav).setOnClickListener { presenter.onProfileClicked() }

        findViewById<ImageView>(R.id.imageViewBack).setOnClickListener { presenter.onBackClicked() }
    }

    private fun initRecordClicks() {
        val recordIds = mapOf(
            R.id.cardAllRecord1 to "rec1",
            R.id.cardAllRecord2 to "rec2",
            R.id.cardAllRecord3 to "rec3",
            R.id.cardAllRecord4 to "rec4",
            R.id.cardAllRecord5 to "rec5"
        )

        for ((viewId, recordId) in recordIds) {
            findViewById<View>(viewId)?.setOnClickListener {
                presenter.onRecordClicked(recordId)
            }
        }
    }

    override fun navigateToDashboard() {
        val intent = Intent(this, DashboardActivity::class.java)
        intent.putExtra("username", username)
        intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP
        startActivity(intent)
        finish()
    }

    override fun navigateToFamilyTree() {
        val intent = Intent(this, FamilyTreeActivity::class.java)
        intent.putExtra("username", username)
        startActivity(intent)
        finish()
    }

    override fun navigateToAddRecord() {
        val intent = Intent(this, AddRecordActivity::class.java)
        intent.putExtra("username", username)
        startActivity(intent)
    }

    override fun navigateToMemoryVault() {
        val intent = Intent(this, MemoryVaultActivity::class.java)
        intent.putExtra("username", username)
        startActivity(intent)
        finish()
    }

    override fun navigateToProfile() {
        val intent = Intent(this, ProfileActivity::class.java)
        intent.putExtra("username", username)
        startActivity(intent)
        finish()
    }

    override fun navigateToRecordDetails(recordId: String) {
        val intent = Intent(this, RecordDetailsActivity::class.java)
        intent.putExtra("RECORD_ID", recordId)
        startActivity(intent)
    }

    override fun finishView() {
        finish()
    }
}