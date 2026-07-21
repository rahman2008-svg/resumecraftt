package com.example.data

import kotlinx.coroutines.flow.Flow

class AppRepository(private val database: AppDatabase) {
    val resumes: Flow<List<ResumeEntity>> = database.resumeDao().getAllResumes()
    val coverLetters: Flow<List<CoverLetterEntity>> = database.coverLetterDao().getAllCoverLetters()
    val jobs: Flow<List<JobTrackerEntity>> = database.jobTrackerDao().getAllJobs()

    suspend fun getResumeById(id: Int): ResumeEntity? = database.resumeDao().getResumeById(id)
    suspend fun insertResume(resume: ResumeEntity): Long = database.resumeDao().insertResume(resume)
    suspend fun deleteResume(resume: ResumeEntity) = database.resumeDao().deleteResume(resume)

    suspend fun getCoverLetterById(id: Int): CoverLetterEntity? = database.coverLetterDao().getCoverLetterById(id)
    suspend fun insertCoverLetter(coverLetter: CoverLetterEntity): Long = database.coverLetterDao().insertCoverLetter(coverLetter)
    suspend fun deleteCoverLetter(coverLetter: CoverLetterEntity) = database.coverLetterDao().deleteCoverLetter(coverLetter)

    suspend fun insertJob(job: JobTrackerEntity): Long = database.jobTrackerDao().insertJob(job)
    suspend fun deleteJob(job: JobTrackerEntity) = database.jobTrackerDao().deleteJob(job)
}
