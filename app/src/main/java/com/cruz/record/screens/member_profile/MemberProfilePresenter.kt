package com.cruz.record.screens.member_profile

class MemberProfilePresenter(
    private var view: MemberProfileContract.View?,
    private val model: MemberProfileModel,
    private val memberId: String?
) : MemberProfileContract.Presenter {

    private val activeMemberId = memberId ?: "rec3"

    override fun start() {
        val name = model.getMemberName(activeMemberId)
        val relation = model.getMemberRelation(activeMemberId)
        val generation = model.getMemberGeneration(activeMemberId)
        val count = model.getRecordsCount(activeMemberId)
        val month = model.getJoinedMonth(activeMemberId)
        val about = model.getAboutText(activeMemberId)
        val joinedDate = model.getMemberSinceDate(activeMemberId)

        view?.populateProfile(name, relation, generation, count, month, about, joinedDate)

        val list = model.getRecordsList(activeMemberId)
        view?.populateRecordsList(list)
    }

    override fun onAboutTabClicked() {
        view?.showAboutContent()
    }

    override fun onRecordsTabClicked() {
        view?.showRecordsContent()
    }

    override fun onBackButtonClicked() {
        view?.navigateToFamilyTree()
    }

    override fun onRecordItemClicked(recordId: String) {
        view?.navigateToRecordDetails(recordId)
    }

    fun onDestroy() {
        view = null
    }
}