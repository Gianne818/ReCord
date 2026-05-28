package com.cruz.record.screens.profile

class MyRecordsPresenter(
    private val view: MyRecordsContract.View,
    private val model: MyRecordsModel
) : MyRecordsContract.Presenter {

    override fun loadRecords() {
        val records = model.getMyRecords()
        view.setRecordsSubtitle(records.size)
        view.populateRecordsList(records)
    }

    override fun onBackClicked() {
        view.navigateBack()
    }

    override fun onRecordClicked(recordId: String) {
        view.navigateToRecordDetails(recordId)
    }

    override fun onAddRecordClicked() {
        view.navigateToAddRecord()
    }
}