package com.talkagift.data

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(entities = [PersonEntity::class, GiftEntity::class], version = 1, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {
    abstract fun giftDao(): GiftDao
}
