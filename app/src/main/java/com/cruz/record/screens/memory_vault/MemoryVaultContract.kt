package com.cruz.record.screens.memory_vault

interface MemoryVaultContract {
    interface View {
        fun navigateToDashboard()
        fun navigateToFamilyTree()
        fun navigateToAddRecord()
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
        fun onCategoryClicked(category: String)
    }

    interface Model {
    }
}
