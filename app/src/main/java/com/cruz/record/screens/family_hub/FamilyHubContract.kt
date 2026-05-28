package com.cruz.record.screens.family_hub

interface FamilyHubContract {
    interface View {
        fun navigateToDashboard()
        fun navigateToProfile()
        fun navigateToAddRecord()
        fun navigateToFamilyTree()
        fun navigateToMemoryVault()
        fun showMessage(message: String)
        fun updateTabUI(isCreateTab: Boolean)
    }

    interface Presenter {
        fun onHomeClicked()
        fun onFamilyClicked()
        fun onAddClicked()
        fun onVaultClicked()
        fun onProfileClicked()
        fun onCreateTabClicked()
        fun onJoinTabClicked()
        fun onCreateFamilyClicked(name: String)
        fun onJoinFamilyClicked(code: String)
        fun onScanQrClicked()
    }

    interface Model {
    }
}
