package com.cruz.record.screens.add_record

interface AddRecordContract {
    interface View {
        fun navigateToDashboard()
        fun navigateToFamilyTree()
        fun navigateToProfile()
        fun navigateToMemoryVault()
        fun showMessage(message: String)
    }

    interface Presenter {
        fun onHomeClicked()
        fun onFamilyClicked()
        fun onAddClicked()
        fun onVaultClicked()
        fun onProfileClicked()
        fun saveRecord(title: String, body: String)
    }

    interface Model {
        fun createRecord(title: String, body: String)
    }
}