package com.example.data

import androidx.room.TypeConverter
import com.example.model.Education
import com.example.model.Experience
import com.example.model.Project
import com.squareup.moshi.Moshi
import com.squareup.moshi.Types

class Converters {
    private val moshi = Moshi.Builder().build()

    private val educationListType = Types.newParameterizedType(List::class.java, Education::class.java)
    private val educationAdapter = moshi.adapter<List<Education>>(educationListType)

    private val experienceListType = Types.newParameterizedType(List::class.java, Experience::class.java)
    private val experienceAdapter = moshi.adapter<List<Experience>>(experienceListType)

    private val projectListType = Types.newParameterizedType(List::class.java, Project::class.java)
    private val projectAdapter = moshi.adapter<List<Project>>(projectListType)

    private val stringListType = Types.newParameterizedType(List::class.java, String::class.java)
    private val stringListAdapter = moshi.adapter<List<String>>(stringListType)

    @TypeConverter
    fun fromEducationList(value: List<Education>?): String? = educationAdapter.toJson(value ?: emptyList())

    @TypeConverter
    fun toEducationList(value: String?): List<Education>? = value?.let { educationAdapter.fromJson(it) } ?: emptyList()

    @TypeConverter
    fun fromExperienceList(value: List<Experience>?): String? = experienceAdapter.toJson(value ?: emptyList())

    @TypeConverter
    fun toExperienceList(value: String?): List<Experience>? = value?.let { experienceAdapter.fromJson(it) } ?: emptyList()

    @TypeConverter
    fun fromProjectList(value: List<Project>?): String? = projectAdapter.toJson(value ?: emptyList())

    @TypeConverter
    fun toProjectList(value: String?): List<Project>? = value?.let { projectAdapter.fromJson(it) } ?: emptyList()

    @TypeConverter
    fun fromStringList(value: List<String>?): String? = stringListAdapter.toJson(value ?: emptyList())

    @TypeConverter
    fun toStringList(value: String?): List<String>? = value?.let { stringListAdapter.fromJson(it) } ?: emptyList()
}
