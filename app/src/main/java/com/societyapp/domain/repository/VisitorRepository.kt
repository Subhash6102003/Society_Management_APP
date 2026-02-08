package com.societyapp.domain.repository

import com.societyapp.domain.entity.VisitorEntity
import com.societyapp.domain.entity.VisitorStatus
import kotlinx.coroutines.flow.Flow

/**
 * Domain repository interface for visitor management
 */
interface VisitorRepository {
    
    /**
     * Create a new visitor entry
     */
    suspend fun createVisitorEntry(visitor: VisitorEntity): Result<String>
    
    /**
     * Get all visitor entries
     */
    fun getAllVisitorEntries(): Flow<List<VisitorEntity>>
    
    /**
     * Get visitor entries by status
     */
    fun getVisitorEntriesByStatus(status: VisitorStatus): Flow<List<VisitorEntity>>
    
    /**
     * Get visitor entries for a specific date range
     */
    fun getVisitorEntriesByDateRange(startDate: Long, endDate: Long): Flow<List<VisitorEntity>>
    
    /**
     * Get visitor entry by ID
     */
    suspend fun getVisitorEntryById(id: String): Result<VisitorEntity?>
    
    /**
     * Update visitor status
     */
    suspend fun updateVisitorStatus(
        visitorId: String,
        status: VisitorStatus,
        approvedBy: String? = null,
        notes: String? = null
    ): Result<Unit>
    
    /**
     * Update visitor exit time
     */
    suspend fun updateVisitorExitTime(visitorId: String, exitTime: Long): Result<Unit>
    
    /**
     * Delete visitor entry
     */
    suspend fun deleteVisitorEntry(visitorId: String): Result<Unit>
    
    /**
     * Get active visitors (checked in but not checked out)
     */
    fun getActiveVisitors(): Flow<List<VisitorEntity>>
    
    /**
     * Search visitors by name or phone
     */
    fun searchVisitors(query: String): Flow<List<VisitorEntity>>
}