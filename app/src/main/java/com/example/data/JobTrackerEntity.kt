package com.example.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "job_tracker")
data class JobTrackerEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val company: String = "",
    val position: String = "",
    val status: String = "Applied", // "Applied", "Interview", "Offer", "Rejected"
    val date: String = "", // e.g. "July 18, 2026"
    val timestamp: Long = System.currentTimeMillis()
)
