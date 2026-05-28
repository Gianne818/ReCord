package com.cruz.record.screens.member_profile

interface MemberProfileContract {
    interface View {
        fun showAboutContent()
        fun showRecordsContent()
        fun navigateToFamilyTree()
        fun navigateToRecordDetails(recordId: String)
        fun populateProfile(
            name: String,
            relation: String,
            generation: String,
            recordsCount: Int,
            joinedMonth: String,
            aboutText: String,
            memberSinceDate: String
        )
        fun populateRecordsList(records: List<RecordItem>)
        fun showMessage(message: String)
    }

    interface Presenter {
        fun start()
        fun onAboutTabClicked()
        fun onRecordsTabClicked()
        fun onBackButtonClicked()
        fun onRecordItemClicked(recordId: String)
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