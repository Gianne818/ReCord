package com.cruz.record.screens.profile

interface ViewProfileContract {
    interface View {
        fun navigateBack()
        fun showMessage(message: String)
        fun populateData(email: String)
    }

    interface Presenter {
        fun onBackClicked()
        fun onSaveClicked()
        fun loadProfile(email: String?)
    }
}