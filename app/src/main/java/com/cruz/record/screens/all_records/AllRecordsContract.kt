package com.cruz.record.screens.all_records

interface AllRecordsContract {
    interface View {
        fun navigateToDashboard()
        fun navigateToFamilyTree()
        fun navigateToAddRecord()
        fun navigateToMemoryVault()
        fun navigateToProfile()
        fun navigateToRecordDetails(recordId: String)
        fun finishView()
    }

    interface Presenter {
        fun onHomeClicked()
        fun onFamilyClicked()
        fun onAddClicked()
        fun onVaultClicked()
        fun onProfileClicked()
        fun onBackClicked()
        fun onRecordClicked(recordId: String)
    }

    interface Model {
    }
}