package com.cruz.record.screens.add_record

import android.content.Intent
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.LayoutInflater
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.cruz.record.R
import com.cruz.record.screens.dashboard.DashboardActivity
import com.cruz.record.screens.memory_vault.MemoryVaultActivity
import com.cruz.record.screens.profile.ProfileActivity

class AddRecordActivity : AppCompatActivity(), AddRecordContract.View {

    private lateinit var presenter: AddRecordContract.Presenter
    private var username: String? = null

    private lateinit var editTextTitle: EditText
    private lateinit var editTextBody: EditText
    private lateinit var editTextTagInput: EditText
    private lateinit var imageViewAddTag: ImageView
    private lateinit var layoutTagsContainer: LinearLayout
    private lateinit var buttonAddRecordAction: Button

    private val tagsList = mutableListOf<String>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_record)

        username = intent?.getStringExtra("username")

        presenter = AddRecordPresenter(this, AddRecordModel())

        initViews()
        setupListeners()
    }

    private fun initViews() {
        editTextTitle = findViewById(R.id.editTextTitle)
        editTextBody = findViewById(R.id.editTextBody)
        editTextTagInput = findViewById(R.id.editTextTagInput)
        imageViewAddTag = findViewById(R.id.imageViewAddTag)
        layoutTagsContainer = findViewById(R.id.layoutTagsContainer)
        buttonAddRecordAction = findViewById(R.id.buttonAddRecordAction)

        findViewById<View>(R.id.layoutHomeNav)?.setOnClickListener { presenter.onHomeClicked() }
        findViewById<View>(R.id.layoutFamilyNav)?.setOnClickListener { presenter.onFamilyClicked() }
        findViewById<View>(R.id.layoutAddNav)?.setOnClickListener { presenter.onAddClicked() }
        findViewById<View>(R.id.layoutVaultNav)?.setOnClickListener { presenter.onVaultClicked() }
        findViewById<View>(R.id.layoutProfileNav)?.setOnClickListener { presenter.onProfileClicked() }
    }

    private fun setupListeners() {
        val textWatcher = object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                validateInputs()
            }
            override fun afterTextChanged(s: Editable?) {}
        }

        editTextTitle.addTextChangedListener(textWatcher)
        editTextBody.addTextChangedListener(textWatcher)

        imageViewAddTag.setOnClickListener {
            val tagText = editTextTagInput.text.toString().trim()
            if (tagText.isNotEmpty()) {
                addTag(tagText)
                editTextTagInput.text.clear()
            }
        }

        buttonAddRecordAction.setOnClickListener {
            val title = editTextTitle.text.toString().trim()
            val body = editTextBody.text.toString().trim()
            presenter.saveRecord(title, body)
        }
    }

    private fun validateInputs() {
        val isTitleNotEmpty = editTextTitle.text.toString().trim().isNotEmpty()
        val isBodyNotEmpty = editTextBody.text.toString().trim().isNotEmpty()

        buttonAddRecordAction.isEnabled = isTitleNotEmpty && isBodyNotEmpty
        buttonAddRecordAction.alpha = if (buttonAddRecordAction.isEnabled) 1.0f else 0.5f
    }

    private fun addTag(tagText: String) {
        if (tagsList.size >= 5) {
            showMessage("Maximum 5 tags allowed")
            return
        }
        if (tagsList.contains(tagText)) {
            showMessage("Tag already added")
            return
        }

        tagsList.add(tagText)

        val tagView = LayoutInflater.from(this).inflate(R.layout.item_tag, layoutTagsContainer, false)
        val textViewTagName = tagView.findViewById<TextView>(R.id.textViewTagName)
        val imageViewRemoveTag = tagView.findViewById<ImageView>(R.id.imageViewRemoveTag)

        textViewTagName.text = tagText
        imageViewRemoveTag.setOnClickListener {
            layoutTagsContainer.removeView(tagView)
            tagsList.remove(tagText)
        }

        layoutTagsContainer.addView(tagView)
    }

    override fun navigateToDashboard() {
        val intent = Intent(this, DashboardActivity::class.java)
        intent.putExtra("username", username)
        intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP
        startActivity(intent)
        finish()
    }

    override fun navigateToFamilyTree() {
        val intent = Intent(this, com.cruz.record.screens.family_tree.FamilyTreeActivity::class.java)
        intent.putExtra("username", username)
        startActivity(intent)
    }

    override fun navigateToProfile() {
        val intent = Intent(this, ProfileActivity::class.java)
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
