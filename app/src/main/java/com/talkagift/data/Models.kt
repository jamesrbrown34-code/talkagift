package com.talkagift.data

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(tableName = "people")
data class PersonEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val name: String,
    val aliases: String = ""
)

@Entity(
    tableName = "gifts",
    foreignKeys = [
        ForeignKey(
            entity = PersonEntity::class,
            parentColumns = ["id"],
            childColumns = ["personId"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [Index("personId")]
)
data class GiftEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val personId: Long,
    val eventType: String,
    val title: String,
    val budget: Int?,
    val createdAt: Long = System.currentTimeMillis(),
    val notes: String? = null
)

data class ParsedGiftDraft(
    val personName: String,
    val eventType: String,
    val title: String,
    val budget: Int?
)
