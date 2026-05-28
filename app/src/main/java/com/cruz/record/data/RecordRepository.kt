package com.cruz.record.data

import com.cruz.record.R
import com.cruz.record.screens.profile.MyRecordsContract

object RecordRepository {
    private val myRecordsList = mutableListOf<MyRecordsContract.RecordItem>()

    fun getMyRecords(): List<MyRecordsContract.RecordItem> {
        return myRecordsList
    }

    fun addRecord(type: String, title: String, description: String) {

        val id = "rec_my_${System.currentTimeMillis()}"
        val newItem = MyRecordsContract.RecordItem(
            id = id,
            type = type,
            title = title,
            description = description,
            timeAgo = "Just Now",
            iconResId = R.drawable.icon_lightbulb
        )
        myRecordsList.add(0, newItem)
    }
}