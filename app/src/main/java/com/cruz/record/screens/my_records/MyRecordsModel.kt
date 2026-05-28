package com.cruz.record.screens.profile

import com.cruz.record.data.RecordRepository

class MyRecordsModel {
    fun getMyRecords(): List<MyRecordsContract.RecordItem> {
        return RecordRepository.getMyRecords()
    }
}