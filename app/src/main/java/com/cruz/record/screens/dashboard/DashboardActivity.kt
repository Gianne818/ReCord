package com.cruz.record.screens.dashboard

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import com.cruz.record.R
import com.cruz.record.screens.add_record.AddRecordActivity
import com.cruz.record.screens.family_hub.FamilyHubActivity
import com.cruz.record.screens.family_tree.FamilyTreeActivity
import com.cruz.record.screens.memory_vault.MemoryVaultActivity
import com.cruz.record.screens.profile.ProfileActivity
import com.cruz.record.screens.all_records.AllRecordsActivity

class DashboardActivity : AppCompatActivity(), DashboardContract.View {
    private lateinit var presenter : DashboardPresenter
    private var username: String? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_dashboard)

        presenter = DashboardPresenter(this, DashboardModel())

        val textViewDate = findViewById<TextView>(R.id.textViewDate)
        val textViewDashboardUsername = findViewById<TextView>(R.id.textViewDashboardUsername)

        username = intent?.getStringExtra("username")
        username?.let {
            textViewDashboardUsername.text = it
        }

        intent?.getStringExtra("date")?.let {
            textViewDate.text = "$it  | No events today"
        }

        initNavigation()

        findViewById<Button>(R.id.buttonAddRecordQuickAction).setOnClickListener {
            presenter.onAddRecordClicked()
        }

        findViewById<Button>(R.id.buttonFamilyHubQuickAction).setOnClickListener {
            presenter.onFamilyHubClicked()
        }

        findViewById<View>(R.id.buttonViewAllRecords).setOnClickListener {
            presenter.onAllRecordsClicked()
        }
    }

    private fun initNavigation() {
        findViewById<View>(R.id.layoutHomeNav)?.setOnClickListener { /* Already on Home */ }
        findViewById<View>(R.id.layoutFamilyNav)?.setOnClickListener { presenter.onFamilyTreeClicked() }
        findViewById<View>(R.id.layoutAddNav)?.setOnClickListener { presenter.onAddRecordClicked() }
        findViewById<View>(R.id.layoutVaultNav)?.setOnClickListener { presenter.onMemoryVaultClicked() }
        findViewById<View>(R.id.layoutProfileNav)?.setOnClickListener { presenter.onProfileClicked() }
    }

    override fun onResume() {
        super.onResume()
        updateTimeStamp()
    }

    override fun showMessage(message: String) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
    }

    override fun navigateToAddRecord() {
        val intent = Intent(this, AddRecordActivity::class.java)
        intent.putExtra("username", username)
        startActivity(intent)
    }

    override fun navigateToFamilyHub() {
        val intent = Intent(this, FamilyHubActivity::class.java)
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

    override fun navigateToProfile() {
        val intent = Intent(this, ProfileActivity::class.java)
        intent.putExtra("username", username)
        startActivity(intent)
    }

    override fun navigateToAllRecords() {
        val intent = Intent(this, AllRecordsActivity::class.java)
        intent.putExtra("username", username)
        startActivity(intent)
    }

    override fun updateTimeStamp(){
        val sharedPrefs = getSharedPreferences("AppPrefs", MODE_PRIVATE)
        val loginTime = sharedPrefs.getLong("loginTime", System.currentTimeMillis())

        val currTime = System.currentTimeMillis()
        val diffInMinutes = (currTime - loginTime) / (1000*60)

        val timeText = when {
            diffInMinutes < 1 -> "Just Now"
            diffInMinutes == 1L -> "1 min ago"
            else -> "$diffInMinutes mins ago"
        }

        val textViewTimeStamp1 = findViewById<TextView>(R.id.textViewTimeStamp1)
        val textViewTimeStamp2 = findViewById<TextView>(R.id.textViewTimeStamp2)
        val textViewTimeStamp3 = findViewById<TextView>(R.id.textViewTimeStamp3)

        textViewTimeStamp1.text = timeText
        textViewTimeStamp2.text = timeText
        textViewTimeStamp3.text = timeText
    }
}