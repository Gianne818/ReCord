package com.cruz.record.screens.profile

class ProfilePresenter(
    private val view: ProfileContract.View,
    private val model: ProfileContract.Model
) : ProfileContract.Presenter {

    override fun onHomeClicked() {
        view.navigateToDashboard()
    }

    override fun onFamilyClicked() {
        view.navigateToFamilyTree()
    }

    override fun onAddClicked() {
        view.navigateToAddRecord()
    }

    override fun onVaultClicked() {
        view.navigateToMemoryVault()
    }

    override fun onProfileClicked() {
        // Already on Profile
    }

    override fun onLogoutClicked() {
        view.navigateToLogin()
    }

    override fun onManageFamilyClicked() {
        view.showMessage("Manage Family Coming Soon!")
    }

    override fun onViewProfileClicked() {
        view.navigateToViewProfile()
    }

    override fun onMyRecordsClicked() {
        view.navigateToMyRecords()
    }

    override fun onNotificationsClicked() {
        view.showMessage("Notifications Settings Coming Soon!")
    }

    override fun onPrivacyClicked() {
        view.showMessage("Privacy & Security Coming Soon!")
    }

    override fun onAboutClicked() {
        view.showMessage("About ReCord Coming Soon!")
    }
}