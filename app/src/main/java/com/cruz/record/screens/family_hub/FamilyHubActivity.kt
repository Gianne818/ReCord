package com.cruz.record.screens.family_hub

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import com.cruz.record.R
import com.cruz.record.screens.add_record.AddRecordActivity
import com.cruz.record.screens.dashboard.DashboardActivity
import com.cruz.record.screens.family_tree.FamilyTreeActivity
import com.cruz.record.screens.memory_vault.MemoryVaultActivity
import com.cruz.record.screens.profile.ProfileActivity

class FamilyHubActivity : AppCompatActivity(), FamilyHubContract.View {

    private lateinit var presenter: FamilyHubContract.Presenter
    private var username: String? = null

    private lateinit var textViewCreateTab: TextView
    private lateinit var textViewJoinTab: TextView
    private lateinit var layoutCreateFamily: LinearLayout
    private lateinit var layoutJoinFamily: LinearLayout
    private lateinit var editTextFamilyName: EditText
    private lateinit var editTextFamilyCode: EditText
    private lateinit var buttonCreateFamily: Button
    private lateinit var buttonJoinFamily: Button
    private lateinit var buttonScanQr: Button
    private lateinit var textViewBackToDashboard: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_family_hub)

        username = intent?.getStringExtra("username")
        presenter = FamilyHubPresenter(this, FamilyHubModel())

        initViews()
        initNavigation()
        setupListeners()
    }

    private fun initViews() {
        textViewCreateTab = findViewById(R.id.textViewCreateTab)
        textViewJoinTab = findViewById(R.id.textViewJoinTab)
        layoutCreateFamily = findViewById(R.id.layoutCreateFamily)
        layoutJoinFamily = findViewById(R.id.layoutJoinFamily)
        editTextFamilyName = findViewById(R.id.editTextFamilyName)
        editTextFamilyCode = findViewById(R.id.editTextFamilyCode)
        buttonCreateFamily = findViewById(R.id.buttonCreateFamily)
        buttonJoinFamily = findViewById(R.id.buttonJoinFamily)
        buttonScanQr = findViewById(R.id.buttonScanQr)
        textViewBackToDashboard = findViewById(R.id.textViewBackToDashboard)
    }

    private fun initNavigation() {
        findViewById<View>(R.id.layoutHomeNav).setOnClickListener { presenter.onHomeClicked() }
        findViewById<View>(R.id.layoutFamilyNav).setOnClickListener { presenter.onFamilyClicked() }
        findViewById<View>(R.id.layoutAddNav).setOnClickListener { presenter.onAddClicked() }
        findViewById<View>(R.id.layoutVaultNav).setOnClickListener { presenter.onVaultClicked() }
        findViewById<View>(R.id.layoutProfileNav).setOnClickListener { presenter.onProfileClicked() }
    }

    private fun setupListeners() {
        textViewBackToDashboard.setOnClickListener { presenter.onHomeClicked() }
        
        textViewCreateTab.setOnClickListener { presenter.onCreateTabClicked() }
        textViewJoinTab.setOnClickListener { presenter.onJoinTabClicked() }

        buttonCreateFamily.setOnClickListener {
            presenter.onCreateFamilyClicked(editTextFamilyName.text.toString())
        }

        buttonJoinFamily.setOnClickListener {
            presenter.onJoinFamilyClicked(editTextFamilyCode.text.toString())
        }

        buttonScanQr.setOnClickListener {
            presenter.onScanQrClicked()
        }
    }

    override fun updateTabUI(isCreateTab: Boolean) {
        if (isCreateTab) {
            textViewCreateTab.setBackgroundResource(R.drawable.bg_tab_selected)
            textViewCreateTab.setTextColor(ContextCompat.getColor(this, R.color.white))
            textViewJoinTab.setBackground(null)
            textViewJoinTab.setTextColor(ContextCompat.getColor(this, R.color.slate_gray))
            layoutCreateFamily.visibility = View.VISIBLE
            layoutJoinFamily.visibility = View.GONE
        } else {
            textViewJoinTab.setBackgroundResource(R.drawable.bg_tab_selected)
            textViewJoinTab.setTextColor(ContextCompat.getColor(this, R.color.white))
            textViewCreateTab.setBackground(null)
            textViewCreateTab.setTextColor(ContextCompat.getColor(this, R.color.slate_gray))
            layoutCreateFamily.visibility = View.GONE
            layoutJoinFamily.visibility = View.VISIBLE
        }
    }

    override fun navigateToDashboard() {
        val intent = Intent(this, DashboardActivity::class.java)
        intent.putExtra("username", username)
        intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP
        startActivity(intent)
        finish()
    }

    override fun navigateToProfile() {
        val intent = Intent(this, ProfileActivity::class.java)
        intent.putExtra("username", username)
        startActivity(intent)
    }

    override fun navigateToAddRecord() {
        val intent = Intent(this, AddRecordActivity::class.java)
        intent.putExtra("username", username)
        startActivity(intent)
    }

    override fun navigateToFamilyTree() {
        val intent = Intent(this, FamilyTreeActivity::class.java)
        intent.putExtra("username", username)
        startActivity(intent)
    }

    override fun navigateToMemoryVault() {
        val intent = Intent(this, MemoryVaultActivity::class.java)
        intent.putExtra("username", username)
        startActivity(intent)
    }

    override fun showMessage(message: String) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
    }
}
