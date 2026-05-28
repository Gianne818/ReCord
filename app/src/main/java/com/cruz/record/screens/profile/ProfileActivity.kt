package com.cruz.record.screens.profile

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.cruz.record.R
import com.cruz.record.screens.add_record.AddRecordActivity
import com.cruz.record.screens.dashboard.DashboardActivity
import com.cruz.record.screens.family_tree.FamilyTreeActivity
import com.cruz.record.screens.login.LoginActivity
import com.cruz.record.screens.memory_vault.MemoryVaultActivity

class ProfileActivity : AppCompatActivity(), ProfileContract.View {

    private lateinit var presenter: ProfileContract.Presenter
    private var username: String? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_profile)

        username = intent?.getStringExtra("username")
        presenter = ProfilePresenter(this, ProfileModel())

        initViews()
        initNavigation()
    }

    private fun initViews() {
        findViewById<View>(R.id.layoutViewProfile).setOnClickListener {
            presenter.onViewProfileClicked()
        }
        findViewById<View>(R.id.layoutMyRecords).setOnClickListener {
            presenter.onMyRecordsClicked()
        }
        findViewById<View>(R.id.layoutNotifications).setOnClickListener {
            presenter.onNotificationsClicked()
        }
        findViewById<View>(R.id.layoutPrivacy).setOnClickListener {
            presenter.onPrivacyClicked()
        }
        findViewById<View>(R.id.layoutAbout).setOnClickListener {
            presenter.onAboutClicked()
        }
        findViewById<Button>(R.id.buttonManageFamily).setOnClickListener {
            presenter.onManageFamilyClicked()
        }
        findViewById<View>(R.id.layoutLogout).setOnClickListener {
            presenter.onLogoutClicked()
        }

        username?.let {
            findViewById<TextView>(R.id.textViewProfileName).text = it
            findViewById<TextView>(R.id.textViewUser).text = "$it@gmail.com"
        }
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

    override fun navigateToMemoryVault() {
        val intent = Intent(this, MemoryVaultActivity::class.java)
        intent.putExtra("username", username)
        startActivity(intent)
    }

    override fun navigateToLogin() {
        val intent = Intent(this, LoginActivity::class.java)
        intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
        startActivity(intent)
        finish()
    }

    override fun navigateToMyRecords() {
        val intent = Intent(this, MyRecordsActivity::class.java)
        startActivity(intent)
    }

    override fun navigateToViewProfile() {
        val intent = Intent(this, ViewProfileActivity::class.java)
        intent.putExtra("username", username)
        startActivity(intent)
    }

    override fun showMessage(message: String) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
    }
}