package com.example.model

import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true)
data class Education(
    val college: String = "",
    val degree: String = "",
    val year: String = "",
    val gpa: String = ""
)

@JsonClass(generateAdapter = true)
data class Experience(
    val company: String = "",
    val position: String = "",
    val location: String = "",
    val startDate: String = "",
    val endDate: String = "",
    val description: String = ""
)

@JsonClass(generateAdapter = true)
data class Project(
    val projectName: String = "",
    val description: String = "",
    val github: String = "",
    val liveDemo: String = ""
)
