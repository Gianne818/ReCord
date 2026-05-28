package com.cruz.record.screens.family_tree

class FamilyTreePresenter(
    private val view: FamilyTreeContract.View,
    private val model: FamilyTreeContract.Model
) : FamilyTreeContract.Presenter {

    override fun onHomeClicked() {
        view.navigateToDashboard()
    }

    override fun onFamilyClicked() {
        // Already on Family Tree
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

    override fun onMemberClicked(memberId: String) {
        view.navigateToMemberProfile(memberId)
    }
}