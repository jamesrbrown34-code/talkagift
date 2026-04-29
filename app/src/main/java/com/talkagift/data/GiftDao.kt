package com.talkagift.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface GiftDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertPerson(person: PersonEntity): Long

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertGift(gift: GiftEntity): Long

    @Query("SELECT * FROM people ORDER BY name ASC")
    fun observePeople(): Flow<List<PersonEntity>>

    @Query("SELECT * FROM gifts WHERE personId = :personId ORDER BY createdAt DESC")
    fun observeGiftsForPerson(personId: Long): Flow<List<GiftEntity>>

    @Query("SELECT * FROM people WHERE lower(name) = lower(:name) LIMIT 1")
    suspend fun findPersonByName(name: String): PersonEntity?

    @Query("SELECT * FROM gifts WHERE id = :giftId LIMIT 1")
    suspend fun getGiftById(giftId: Long): GiftEntity?
}
