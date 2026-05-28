package com.cruz.record.screens.memory_vault

class MemoryVaultPresenter(
    private val view: MemoryVaultContract.View,
    private val model: MemoryVaultContract.Model
) : MemoryVaultContract.Presenter {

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
        // Already on Vault
    }

    override fun onProfileClicked() {
        view.navigateToProfile()
    }

    override fun onCategoryClicked(category: String) {
        view.showMessage("Opening $category...")
    }
}
