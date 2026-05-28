package com.cruz.record.screens.profile

interface ProfileContract {
    interface View {
        fun navigateToDashboard()
        fun navigateToFamilyTree()
        fun navigateToAddRecord()
        fun navigateToMemoryVault()
        fun navigateToLogin()
        fun navigateToMyRecords()
        fun navigateToViewProfile()
        fun showMessage(message: String)
    }

    interface Presenter {
        fun onHomeClicked()
        fun onFamilyClicked()
        fun onAddClicked()
        fun onVaultClicked()
        fun onProfileClicked()
        fun onLogoutClicked()
        fun onManageFamilyClicked()
        fun onViewProfileClicked()
        fun onMyRecordsClicked()
        fun onNotificationsClicked()
        fun onPrivacyClicked()
        fun onAboutClicked()
    }

    interface Model {
    }
}