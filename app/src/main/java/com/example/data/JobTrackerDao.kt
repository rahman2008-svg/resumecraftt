package com.example.data

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface JobTrackerDao {
    @Query("SELECT * FROM job_tracker ORDER BY timestamp DESC")
    fun getAllJobs(): Flow<List<JobTrackerEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertJob(job: JobTrackerEntity): Long

    @Delete
    suspend fun deleteJob(job: JobTrackerEntity)
}
