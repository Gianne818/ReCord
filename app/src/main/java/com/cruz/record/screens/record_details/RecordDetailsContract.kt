package com.cruz.record.screens.record_details

interface RecordDetailsContract {
    interface View {
        fun populateRecordDetails(
            type: String,
            title: String,
            authorName: String,
            timeAgo: String,
            description: String
        )
        fun navigateBack()
        fun showMessage(message: String)
    }

    interface Presenter {
        fun onBackClicked()
        fun onAttachmentClicked(attachmentId: String)
    }
}