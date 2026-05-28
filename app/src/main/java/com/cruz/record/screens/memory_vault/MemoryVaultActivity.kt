package com.cruz.record.screens.memory_vault

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.cruz.record.R
import com.cruz.record.screens.add_record.AddRecordActivity
import com.cruz.record.screens.dashboard.DashboardActivity
import com.cruz.record.screens.family_tree.FamilyTreeActivity
import com.cruz.record.screens.profile.ProfileActivity

class MemoryVaultActivity : AppCompatActivity(), MemoryVaultContract.View {

    private lateinit var presenter: MemoryVaultContract.Presenter
    private var username: String? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_memory_vault)

        username = intent?.getStringExtra("username")
        presenter = MemoryVaultPresenter(this, MemoryVaultModel())

        initViews()
        initNavigation()
    }

    private fun initViews() {
        findViewById<TextView>(R.id.textViewFilterAll).setOnClickListener { presenter.onCategoryClicked("All") }
        findViewById<TextView>(R.id.textViewFilterPhotos).setOnClickListener { presenter.onCategoryClicked("Photos") }
        findViewById<TextView>(R.id.textViewFilterVideos).setOnClickListener { presenter.onCategoryClicked("Videos") }
        findViewById<TextView>(R.id.textViewFilterAudio).setOnClickListener { presenter.onCategoryClicked("Audio") }
    }

    private fun initNavigation() {
        findViewById<View>(R.id.layoutHomeNav).setOnClickListener { presenter.onHomeClicked() }
        findViewById<View>(R.id.layoutFamilyNav).setOnClickListener { presenter.onFamilyClicked() }
        findViewById<View>(R.id.layoutAddNav).setOnClickListener { presenter.onAddClicked() }
        findViewById<View>(R.id.layoutVaultNav).setOnClickListener { presenter.onVaultClicked() }
        findViewById<View>(R.id.layoutProfileNav).setOnClickListener { presenter.onProfileClicked() }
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
    }

    override fun navigateToAddRecord() {
        val intent = Intent(this, AddRecordActivity::class.java)
        intent.putExtra("username", username)
        startActivity(intent)
    }

    override fun navigateToProfile() {
        val intent = Intent(this, ProfileActivity::class.java)
        intent.putExtra("username", username)
        startActivity(intent)
    }

    override fun navigateToMemoryVault() {
        // Already here
    }

    override fun showMessage(message: String) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
    }
}
