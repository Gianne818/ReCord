package com.cruz.record.screens.add_record

class AddRecordPresenter(
    private val view: AddRecordContract.View,
    private val model: AddRecordContract.Model
) : AddRecordContract.Presenter {

    override fun onHomeClicked() { view.navigateToDashboard() }
    override fun onFamilyClicked() { view.navigateToFamilyTree() }
    override fun onAddClicked() {}
    override fun onVaultClicked() { view.navigateToMemoryVault() }
    override fun onProfileClicked() { view.navigateToProfile() }

    override fun saveRecord(title: String, body: String) {
        if (title.isNotBlank() && body.isNotBlank()) {
            model.createRecord(title, body)
            view.showMessage("Record Saved Successfully!")
            view.navigateToDashboard()
        } else {
            view.showMessage("Title and Body cannot be empty.")
        }
    }
}