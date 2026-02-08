package com.societyapp.data.database.dao

import androidx.room.*
import com.societyapp.data.models.VisitorLog
import com.societyapp.data.models.VisitorStatus
import kotlinx.coroutines.flow.Flow

@Dao
interface VisitorDao {
    
    @Query("SELECT * FROM visitor_logs ORDER BY entryTime DESC")
    fun getAllVisitorLogs(): Flow<List<VisitorLog>>
    
    @Query("SELECT * FROM visitor_logs WHERE flatNo = :flatNo AND tower = :tower ORDER BY entryTime DESC")
    fun getVisitorLogsByFlat(flatNo: String, tower: String): Flow<List<VisitorLog>>
    
    @Query("SELECT * FROM visitor_logs WHERE status = :status ORDER BY entryTime DESC")
    fun getVisitorLogsByStatus(status: VisitorStatus): Flow<List<VisitorLog>>
    
    @Query("SELECT * FROM visitor_logs WHERE guardId = :guardId ORDER BY entryTime DESC")
    fun getVisitorLogsByGuard(guardId: String): Flow<List<VisitorLog>>
    
    @Query("SELECT * FROM visitor_logs WHERE visitorId = :visitorId")
    suspend fun getVisitorLogById(visitorId: String): VisitorLog?
    
    @Query("SELECT * FROM visitor_logs WHERE phoneNumber = :phoneNumber ORDER BY entryTime DESC")
    fun getVisitorLogsByPhone(phoneNumber: String): Flow<List<VisitorLog>>
    
    @Query("SELECT * FROM visitor_logs WHERE entryTime BETWEEN :startTime AND :endTime ORDER BY entryTime DESC")
    fun getVisitorLogsByDateRange(startTime: Long, endTime: Long): Flow<List<VisitorLog>>
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertVisitorLog(visitorLog: VisitorLog)
    
    @Update
    suspend fun updateVisitorLog(visitorLog: VisitorLog)
    
    @Delete
    suspend fun deleteVisitorLog(visitorLog: VisitorLog)
    
    @Query("UPDATE visitor_logs SET status = :status, approvedBy = :approvedBy, approvedAt = :approvedAt WHERE visitorId = :visitorId")
    suspend fun updateVisitorStatus(visitorId: String, status: VisitorStatus, approvedBy: String, approvedAt: Long)
    
    @Query("UPDATE visitor_logs SET exitTime = :exitTime WHERE visitorId = :visitorId")
    suspend fun markVisitorExit(visitorId: String, exitTime: Long)
    
    @Query("DELETE FROM visitor_logs")
    suspend fun clearAllVisitorLogs()
}