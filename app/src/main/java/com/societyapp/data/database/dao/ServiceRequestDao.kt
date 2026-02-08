package com.societyapp.data.database.dao

import androidx.room.*
import com.societyapp.data.models.ServiceRequest
import com.societyapp.data.models.ServiceStatus
import com.societyapp.data.models.ServiceType
import kotlinx.coroutines.flow.Flow

@Dao
interface ServiceRequestDao {
    
    @Query("SELECT * FROM service_requests WHERE residentId = :residentId ORDER BY createdAt DESC")
    fun getServiceRequestsByResident(residentId: String): Flow<List<ServiceRequest>>
    
    @Query("SELECT * FROM service_requests WHERE workerId = :workerId ORDER BY createdAt DESC")
    fun getServiceRequestsByWorker(workerId: String): Flow<List<ServiceRequest>>
    
    @Query("SELECT * FROM service_requests WHERE status = :status ORDER BY scheduledDate ASC")
    fun getServiceRequestsByStatus(status: ServiceStatus): Flow<List<ServiceRequest>>
    
    @Query("SELECT * FROM service_requests WHERE requestType = :type ORDER BY createdAt DESC")
    fun getServiceRequestsByType(type: ServiceType): Flow<List<ServiceRequest>>
    
    @Query("SELECT * FROM service_requests WHERE requestId = :requestId")
    suspend fun getServiceRequestById(requestId: String): ServiceRequest?
    
    @Query("SELECT * FROM service_requests WHERE flatNo = :flatNo AND tower = :tower ORDER BY createdAt DESC")
    fun getServiceRequestsByFlat(flatNo: String, tower: String): Flow<List<ServiceRequest>>
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertServiceRequest(serviceRequest: ServiceRequest)
    
    @Update
    suspend fun updateServiceRequest(serviceRequest: ServiceRequest)
    
    @Delete
    suspend fun deleteServiceRequest(serviceRequest: ServiceRequest)
    
    @Query("UPDATE service_requests SET status = :status WHERE requestId = :requestId")
    suspend fun updateServiceStatus(requestId: String, status: ServiceStatus)
    
    @Query("UPDATE service_requests SET rating = :rating, feedback = :feedback, completedAt = :completedAt WHERE requestId = :requestId")
    suspend fun completeServiceRequest(requestId: String, rating: Float, feedback: String, completedAt: Long)
    
    @Query("DELETE FROM service_requests")
    suspend fun clearAllServiceRequests()
}