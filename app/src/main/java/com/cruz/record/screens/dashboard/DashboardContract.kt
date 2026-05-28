package com.cruz.record.screens.dashboard

interface DashboardContract{
    interface View{
        fun navigateToAddRecord()
        fun navigateToFamilyTree()
        fun navigateToMemoryVault()
        fun navigateToProfile()
        fun navigateToFamilyHub()
        fun navigateToAllRecords()
        fun updateTimeStamp()
        fun showMessage(message: String)
    }

    interface Presenter{
        fun onAddRecordClicked()
        fun onFamilyHubClicked()
        fun onFamilyTreeClicked()
        fun onMemoryVaultClicked()
        fun onProfileClicked()
        fun onAllRecordsClicked()
    }
}