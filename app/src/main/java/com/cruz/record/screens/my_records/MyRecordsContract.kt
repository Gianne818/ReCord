package com.cruz.record.screens.profile

interface MyRecordsContract {
    interface View {
        fun populateRecordsList(records: List<RecordItem>)
        fun setRecordsSubtitle(count: Int)
        fun navigateBack()
        fun navigateToRecordDetails(recordId: String)
        fun navigateToAddRecord()
    }

    interface Presenter {
        fun loadRecords()
        fun onBackClicked()
        fun onRecordClicked(recordId: String)
        fun onAddRecordClicked()
    }

    data class RecordItem(
        val id: String,
        val type: String,
        val title: String,
        val description: String,
        val timeAgo: String,
        val iconResId: Int,
        val backgroundTintHex: String? = null
    )
}