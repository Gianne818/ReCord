package com.cruz.record.screens.all_records

class AllRecordsPresenter(
    private val view: AllRecordsContract.View,
    private val model: AllRecordsContract.Model
) : AllRecordsContract.Presenter {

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

    override fun onBackClicked() {
        view.finishView()
    }

    override fun onRecordClicked(recordId: String) {
        view.navigateToRecordDetails(recordId)
    }
}