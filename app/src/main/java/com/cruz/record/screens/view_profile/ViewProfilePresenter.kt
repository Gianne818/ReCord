package com.cruz.record.screens.profile

class ViewProfilePresenter(
    private val view: ViewProfileContract.View,
    private val model: ViewProfileModel
) : ViewProfileContract.Presenter {

    override fun loadProfile(email: String?) {
        val userEmail = email ?: "you@example.com"
        view.populateData(userEmail)
    }

    override fun onBackClicked() {
        view.navigateBack()
    }

    override fun onSaveClicked() {
        view.showMessage("Profile Changes Saved Successfully!")
        view.navigateBack()
    }
}