package com.talkagift.domain

import com.talkagift.data.GiftDao
import com.talkagift.data.GiftEntity
import com.talkagift.data.ParsedGiftDraft
import com.talkagift.data.PersonEntity
import kotlinx.coroutines.flow.Flow

class GiftRepository(private val dao: GiftDao) {
    fun observePeople(): Flow<List<PersonEntity>> = dao.observePeople()

    fun observeGifts(personId: Long): Flow<List<GiftEntity>> = dao.observeGiftsForPerson(personId)

    suspend fun saveParsedGift(draft: ParsedGiftDraft): Long {
        val existingPerson = dao.findPersonByName(draft.personName)
        val personId = existingPerson?.id ?: dao.insertPerson(PersonEntity(name = draft.personName))
        return dao.insertGift(
            GiftEntity(
                personId = personId,
                eventType = draft.eventType,
                title = draft.title,
                budget = draft.budget
            )
        )
    }

    suspend fun getGift(giftId: Long): GiftEntity? = dao.getGiftById(giftId)
}
