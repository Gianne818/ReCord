package com.cruz.record.screens.record_details

class RecordDetailsPresenter(
    private val view: RecordDetailsContract.View,
    private val model: RecordDetailsModel,
    private val recordId: String?
) : RecordDetailsContract.Presenter {

    init {
        loadRecordData()
    }

    private fun loadRecordData() {
        if (recordId != null) {
            val type = model.getRecordType(recordId)
            val title = model.getRecordTitle(recordId)
            val author = model.getAuthorName(recordId)
            val timeAgo = model.getTimeAgo(recordId)
            val description = model.getDescription(recordId)

            view.populateRecordDetails(type, title, author, timeAgo, description)
        } else {
            view.showMessage("Error loading record details.")
        }
    }

    override fun onBackClicked() {
        view.navigateBack()
    }

    override fun onAttachmentClicked(attachmentId: String) {
        view.showMessage("Playing attachment: $attachmentId")
    }
}