package com.cruz.record.screens.family_tree

interface FamilyTreeContract {
    interface View {
        fun navigateToDashboard()
        fun navigateToFamilyTree()
        fun navigateToAddRecord()
        fun navigateToMemoryVault()
        fun navigateToProfile()
        fun navigateToMemberProfile(memberId: String)
        fun showMessage(message: String)
    }

    interface Presenter {
        fun onHomeClicked()
        fun onFamilyClicked()
        fun onAddClicked()
        fun onVaultClicked()
        fun onProfileClicked()
        fun onMemberClicked(memberId: String)
    }

    interface Model {
    }
}