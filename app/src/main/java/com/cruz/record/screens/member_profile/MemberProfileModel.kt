package com.cruz.record.screens.member_profile

import com.cruz.record.R

class MemberProfileModel {

    fun getMemberName(memberId: String): String {
        return when (memberId) {
            "rec1" -> "Dad"
            "rec2" -> "Mom"
            "rec3" -> "Grandpa John"
            "rec4" -> "Grandma Maria"
            else -> "Grandpa John"
        }
    }

    fun getMemberRelation(memberId: String): String {
        return when (memberId) {
            "rec1" -> "Father"
            "rec2" -> "Mother"
            "rec3" -> "Grandfather"
            "rec4" -> "Grandmother"
            else -> "Grandfather"
        }
    }

    fun getMemberGeneration(memberId: String): String {
        return when (memberId) {
            "rec1", "rec2" -> "2nd Generation"
            "rec3", "rec4" -> "1st Generation"
            else -> "1st Generation"
        }
    }

    fun getRecordsCount(memberId: String): Int {
        return when (memberId) {
            "rec2" -> 2
            "rec1", "rec3", "rec4" -> 1
            else -> 4
        }
    }

    fun getJoinedMonth(memberId: String): String {
        return "January"
    }

    fun getMemberSinceDate(memberId: String): String {
        return "January 2026"
    }

    fun getAboutText(memberId: String): String {
        return when (memberId) {
            "rec1" -> "The pillar of strength and integrity. Always providing guidance, hard-working lessons, and historical memories to keep our core safe."
            "rec2" -> "Loving, caring, and full of natural warmth. She fills our house with stories from growing up on the farm and life advice that guides us daily."
            "rec3" -> "A veteran, a storyteller, and the family patriarch. John served his country and came home to build a life full of love, hard work, and faith."
            "rec4" -> "The sweet heart of our family kitchen. Known for baking dynamic meals, sharing centuries-old hand-down recipes, and quiet patience."
            else -> "A cherished member of our family tree structure."
        }
    }

    fun getRecordsList(memberId: String): List<MemberProfileContract.RecordItem> {
        return when (memberId) {
            "rec1" -> listOf(
                MemberProfileContract.RecordItem("rec1", "Life Lesson", "A man's word is his bond", "Always be kind to strangers, for you never know what battles they are", "2 days ago", R.drawable.icon_lightbulb)
            )
            "rec2" -> listOf(
                MemberProfileContract.RecordItem("rec2", "Memory", "The first time I held your father as a baby", "Sunflowers remind me of summer mornings growing up on the farm.", "5 days ago", R.drawable.icon_heart, "#81B994"),
                MemberProfileContract.RecordItem("rec5", "Life Lesson", "Patience is not the ability to wait", "Patience is not the ability to wait, but how you act while you are waiting.", "3 weeks ago", R.drawable.icon_lightbulb)
            )
            "rec3" -> listOf(
                MemberProfileContract.RecordItem("rec3", "Audio", "War Stories from the 1960s", "War stories from the 1960s — his time serving overseas.", "1 week ago", R.drawable.ic_audio, "#556B7D")
            )
            "rec4" -> listOf(
                MemberProfileContract.RecordItem("rec4", "Trait", "Baking bread in the old wood-fired oven", "Baking bread in the old wood-fired oven.", "2 weeks ago", R.drawable.icon_book_open, "#9CB2A2")
            )
            else -> emptyList()
        }
    }
}