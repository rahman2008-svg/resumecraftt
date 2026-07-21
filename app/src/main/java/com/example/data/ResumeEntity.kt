package com.example.data

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.example.model.Education
import com.example.model.Experience
import com.example.model.Project

@Entity(tableName = "resumes")
data class ResumeEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val fullName: String = "",
    val profession: String = "",
    val phone: String = "",
    val email: String = "",
    val address: String = "",
    val dob: String = "",
    val nationality: String = "",
    val photoUri: String? = null,
    val professionalSummary: String = "",
    val education: List<Education> = emptyList(),
    val experience: List<Experience> = emptyList(),
    val skills: List<String> = emptyList(),
    val projects: List<Project> = emptyList(),
    val certificates: List<String> = emptyList(),
    val languages: List<String> = emptyList(),
    val interests: List<String> = emptyList(),
    val reference: String = "",
    val templateId: String = "ATS_CLASSIC",
    val createdTimestamp: Long = System.currentTimeMillis(),
    val lastModifiedTimestamp: Long = System.currentTimeMillis(),
    val atsScore: Int = 0
)
