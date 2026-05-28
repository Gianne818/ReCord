package com.cruz.record.screens.family_tree

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.cruz.record.R
import com.cruz.record.screens.add_record.AddRecordActivity
import com.cruz.record.screens.dashboard.DashboardActivity
import com.cruz.record.screens.member_profile.MemberProfileActivity
import com.cruz.record.screens.memory_vault.MemoryVaultActivity
import com.cruz.record.screens.profile.ProfileActivity

class FamilyTreeActivity : AppCompatActivity(), FamilyTreeContract.View {

    private lateinit var presenter: FamilyTreeContract.Presenter
    private var username: String? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_family_tree)

        username = intent?.getStringExtra("username")
        presenter = FamilyTreePresenter(this, FamilyTreeModel())

        initNavigation()
        initMemberClicks()
    }

    private fun initNavigation() {
        findViewById<View>(R.id.layoutHomeNav).setOnClickListener { presenter.onHomeClicked() }
        findViewById<View>(R.id.layoutFamilyNav).setOnClickListener { presenter.onFamilyClicked() }
        findViewById<View>(R.id.layoutAddNav).setOnClickListener { presenter.onAddClicked() }
        findViewById<View>(R.id.layoutVaultNav).setOnClickListener { presenter.onVaultClicked() }
        findViewById<View>(R.id.layoutProfileNav).setOnClickListener { presenter.onProfileClicked() }
    }

    private fun initMemberClicks() {
        val memberIds = mapOf(
            R.id.nodeGrandpa to "rec3",      // Maps to Grandpa John
            R.id.nodeGrandma to "rec4",      // Maps to Grandma Maria
            R.id.nodeDad to "rec1",          // Maps to Dad
            R.id.nodeMom to "rec2",          // Maps to Mom
            R.id.nodeYou to "none",
            R.id.cardMember1 to "rec3",      // Grandfather Card
            R.id.cardMember2 to "rec4",      // Grandmother Card
            R.id.cardMember3 to "rec1",      // Dad Card
            R.id.cardMember4 to "rec2",      // Mom Card
            R.id.cardMember5 to "none"       // You Card
        )

        for ((viewId, idValue) in memberIds) {
            findViewById<View>(viewId)?.setOnClickListener {
                if (idValue == "none") {
                    showMessage("No profile setup yet.")
                } else {
                    presenter.onMemberClicked(idValue)
                }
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
        // Already here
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

    override fun navigateToProfile() {
        val intent = Intent(this, ProfileActivity::class.java)
        intent.putExtra("username", username)
        startActivity(intent)
    }

    override fun navigateToMemberProfile(memberId: String) {
        val intent = Intent(this, MemberProfileActivity::class.java)
        intent.putExtra("MEMBER_ID", memberId)
        startActivity(intent)
    }

    override fun showMessage(message: String) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
    }
}