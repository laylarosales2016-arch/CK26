package com.sam.myapplication.data

import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Dao
interface TrainingDao {
    @Query("SELECT * FROM training_records WHERE employeeId = :employeeId ORDER BY timestamp DESC")
    fun getTrainingRecordsForEmployee(employeeId: String): Flow<List<TrainingRecord>>

    @Query("SELECT * FROM training_records WHERE employeeId = :employeeId ORDER BY timestamp DESC")
    suspend fun getTrainingRecordsForEmployeeSync(employeeId: String): List<TrainingRecord>

    @Query("SELECT * FROM training_records ORDER BY timestamp DESC")
    fun getAllTrainingRecords(): Flow<List<TrainingRecord>>

    @Query("SELECT * FROM training_records ORDER BY timestamp DESC")
    suspend fun getAllTrainingRecordsSync(): List<TrainingRecord>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertTrainingRecord(record: TrainingRecord)

    @Delete
    suspend fun deleteTrainingRecord(record: TrainingRecord)

    @Query("DELETE FROM training_records WHERE employeeId = :employeeId")
    suspend fun deleteTrainingRecordsForEmployee(employeeId: String)

    @Query("DELETE FROM training_records")
    suspend fun clearAllTrainingRecords()
}
