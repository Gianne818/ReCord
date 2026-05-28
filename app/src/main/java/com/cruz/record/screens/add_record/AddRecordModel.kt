package com.cruz.record.screens.add_record

import com.cruz.record.data.RecordRepository

class AddRecordModel : AddRecordContract.Model {
    override fun createRecord(title: String, body: String) {
        // Saves text entries safely to our local cache data list
        RecordRepository.addRecord(
            type = "Life Lesson",
            title = title,
            description = body
        )
    }
}