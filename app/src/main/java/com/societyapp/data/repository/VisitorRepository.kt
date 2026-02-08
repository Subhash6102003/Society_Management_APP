package com.societyapp.data.repository

import com.societyapp.data.database.dao.VisitorDao
import com.societyapp.data.models.VisitorLog
import com.societyapp.data.models.VisitorStatus
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class VisitorRepository @Inject constructor(
    private val visitorDao: VisitorDao
) {
    
    fun getAllVisitorLogs(): Flow<List<VisitorLog>> = visitorDao.getAllVisitorLogs()
    
    fun getVisitorLogsByFlat(flatNo: String, tower: String): Flow<List<VisitorLog>> = 
        visitorDao.getVisitorLogsByFlat(flatNo, tower)
    
    fun getVisitorLogsByStatus(status: VisitorStatus): Flow<List<VisitorLog>> = 
        visitorDao.getVisitorLogsByStatus(status)
    
    fun getVisitorLogsByGuard(guardId: String): Flow<List<VisitorLog>> = 
        visitorDao.getVisitorLogsByGuard(guardId)
    
    suspend fun getVisitorLogById(visitorId: String): VisitorLog? = 
        visitorDao.getVisitorLogById(visitorId)
    
    fun getVisitorLogsByPhone(phoneNumber: String): Flow<List<VisitorLog>> = 
        visitorDao.getVisitorLogsByPhone(phoneNumber)
    
    fun getVisitorLogsByDateRange(startTime: Long, endTime: Long): Flow<List<VisitorLog>> = 
        visitorDao.getVisitorLogsByDateRange(startTime, endTime)
    
    suspend fun insertVisitorLog(visitorLog: VisitorLog) = visitorDao.insertVisitorLog(visitorLog)
    
    suspend fun updateVisitorLog(visitorLog: VisitorLog) = visitorDao.updateVisitorLog(visitorLog)
    
    suspend fun deleteVisitorLog(visitorLog: VisitorLog) = visitorDao.deleteVisitorLog(visitorLog)
    
    suspend fun updateVisitorStatus(visitorId: String, status: VisitorStatus, approvedBy: String, approvedAt: Long) = 
        visitorDao.updateVisitorStatus(visitorId, status, approvedBy, approvedAt)
    
    suspend fun markVisitorExit(visitorId: String, exitTime: Long) = 
        visitorDao.markVisitorExit(visitorId, exitTime)
    
    suspend fun clearAllVisitorLogs() = visitorDao.clearAllVisitorLogs()
}