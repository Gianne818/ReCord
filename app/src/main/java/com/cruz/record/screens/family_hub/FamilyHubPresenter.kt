package com.cruz.record.screens.family_hub

class FamilyHubPresenter(
    private val view: FamilyHubContract.View,
    private val model: FamilyHubContract.Model
) : FamilyHubContract.Presenter {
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
        view.navigateToProfile()
    }

    override fun onCreateTabClicked() {
        view.updateTabUI(true)
    }

    override fun onJoinTabClicked() {
        view.updateTabUI(false)
    }

    override fun onCreateFamilyClicked(name: String) {
        if (name.isEmpty()) {
            view.showMessage("Please enter a family name")
            return
        }
        view.showMessage("Family '$name' Created Successfully!")
        view.navigateToDashboard()
    }

    override fun onJoinFamilyClicked(code: String) {
        if (code.isEmpty()) {
            view.showMessage("Please enter a family code")
            return
        }
        view.showMessage("Joined Family Successfully!")
        view.navigateToDashboard()
    }

    override fun onScanQrClicked() {
        view.showMessage("QR Scanner Coming Soon!")
    }
}
