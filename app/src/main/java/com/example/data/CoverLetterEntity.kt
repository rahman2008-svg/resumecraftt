package com.example.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "cover_letters")
data class CoverLetterEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val companyName: String = "",
    val hrName: String = "",
    val position: String = "",
    val customContent: String = "",
    val templateName: String = "Modern Blue",
    val timestamp: Long = System.currentTimeMillis()
)
