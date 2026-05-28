package com.cruz.record.screens.record_details

import com.cruz.record.data.RecordRepository

class RecordDetailsModel {

    fun getRecordType(recordId: String): String {
        if (recordId.startsWith("rec_my_")) {
            return "Life Lesson"
        }
        return when (recordId) {
            "rec1" -> "Life Lesson"
            "rec2" -> "Memory"
            "rec3" -> "Audio"
            "rec4" -> "Trait"
            "rec5" -> "Life Lesson"
            else -> "Audio"
        }
    }

    fun getRecordTitle(recordId: String): String {
        if (recordId.startsWith("rec_my_")) {
            val matchedRecord = RecordRepository.getMyRecords().find { it.id == recordId }
            return matchedRecord?.title ?: "Untitled Record"
        }
        return when (recordId) {
            "rec1" -> "A man's word is his bond"
            "rec2" -> "The first time I held your father as a baby"
            "rec3" -> "War Stories from the 1960s"
            "rec4" -> "Baking bread in the old wood-fired oven"
            "rec5" -> "Patience is not the ability to wait"
            else -> "War Stories from the 1960s"
        }
    }

    fun getAuthorName(recordId: String): String {
        if (recordId.startsWith("rec_my_")) {
            return "You"
        }
        return when (recordId) {
            "rec1" -> "Dad"
            "rec2" -> "Mom"
            "rec3" -> "Grandpa John"
            "rec4" -> "Grandma Maria"
            "rec5" -> "Mom"
            else -> "Grandpa John"
        }
    }

    fun getTimeAgo(recordId: String): String {
        if (recordId.startsWith("rec_my_")) {
            return "Just Now"
        }
        return when (recordId) {
            "rec1" -> "2 days ago"
            "rec2" -> "5 days ago"
            "rec3" -> "1 week ago"
            "rec4" -> "2 weeks ago"
            "rec5" -> "3 weeks ago"
            else -> "1 week ago"
        }
    }

    fun getDescription(recordId: String): String {
        if (recordId.startsWith("rec_my_")) {
            val matchedRecord = RecordRepository.getMyRecords().find { it.id == recordId }
            return matchedRecord?.description ?: "No description provided."
        }
        return when (recordId) {
            "rec1" -> "Always be kind to strangers, for you never know what battles they are fighting. Integrity matters most when no one is looking."
            "rec2" -> "The first time I held your father as a baby — I knew everything had changed. The world felt smaller, yet infinitely more full of purpose."
            "rec3" -> "Recorded during Sunday dinner, March 2026. Grandpa John spoke for nearly an hour about his time stationed overseas. He talked about the friendships, the fear, the letters home, and the relief of returning.\n\n\"The men I served with — I carry them with me every single day.\""
            "rec4" -> "Baking bread in the old wood-fired oven with family recipes passed down through three generations of mothers."
            "rec5" -> "Patience is not the ability to wait, but how you act while you are waiting. Work hard while your dreams take root."
            else -> "Recorded during Sunday dinner, March 2026. Grandpa John spoke for nearly an hour about his time stationed overseas."
        }
    }
}