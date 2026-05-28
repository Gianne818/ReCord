package com.cruz.record.screens.dashboard

class DashboardPresenter(private val view: DashboardContract.View, private val model: DashboardModel) : DashboardContract.Presenter {
    override fun onAddRecordClicked() {
        view.navigateToAddRecord()
    }

    override fun onFamilyHubClicked() {
        view.navigateToFamilyHub()
    }

    override fun onFamilyTreeClicked() {
        view.navigateToFamilyTree()
    }

    override fun onMemoryVaultClicked() {
        view.navigateToMemoryVault()
    }

    override fun onProfileClicked() {
        view.navigateToProfile()
    }

    override fun onAllRecordsClicked() {
        view.navigateToAllRecords()
    }
}