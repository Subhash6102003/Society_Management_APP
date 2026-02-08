package com.societyapp.data.database.dao

import androidx.room.*
import com.societyapp.data.models.Worker
import com.societyapp.data.models.WorkerSkill
import kotlinx.coroutines.flow.Flow

@Dao
interface WorkerDao {
    
    @Query("SELECT * FROM workers WHERE isActive = 1 ORDER BY rating DESC")
    fun getAllActiveWorkers(): Flow<List<Worker>>
    
    @Query("SELECT * FROM workers WHERE skillType = :skill AND isActive = 1 ORDER BY rating DESC")
    fun getWorkersBySkill(skill: WorkerSkill): Flow<List<Worker>>
    
    @Query("SELECT * FROM workers WHERE isVerified = 1 AND isActive = 1 ORDER BY rating DESC")
    fun getVerifiedWorkers(): Flow<List<Worker>>
    
    @Query("SELECT * FROM workers WHERE isVerified = 0 ORDER BY joinedDate ASC")
    fun getPendingWorkers(): Flow<List<Worker>>
    
    @Query("SELECT * FROM workers WHERE workerId = :workerId")
    suspend fun getWorkerById(workerId: String): Worker?
    
    @Query("SELECT * FROM workers WHERE phoneNumber = :phone")
    suspend fun getWorkerByPhone(phone: String): Worker?
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertWorker(worker: Worker)
    
    @Update
    suspend fun updateWorker(worker: Worker)
    
    @Delete
    suspend fun deleteWorker(worker: Worker)
    
    @Query("UPDATE workers SET isVerified = 1, approvedBy = :approvedBy WHERE workerId = :workerId")
    suspend fun verifyWorker(workerId: String, approvedBy: String)
    
    @Query("UPDATE workers SET rating = :rating, totalRatings = :totalRatings WHERE workerId = :workerId")
    suspend fun updateWorkerRating(workerId: String, rating: Float, totalRatings: Int)
    
    @Query("UPDATE workers SET isActive = :isActive WHERE workerId = :workerId")
    suspend fun updateWorkerStatus(workerId: String, isActive: Boolean)
    
    @Query("DELETE FROM workers")
    suspend fun clearAllWorkers()
}