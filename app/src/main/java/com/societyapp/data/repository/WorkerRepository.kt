package com.societyapp.data.repository

import com.societyapp.data.database.dao.WorkerDao
import com.societyapp.data.models.Worker
import com.societyapp.data.models.WorkerSkill
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class WorkerRepository @Inject constructor(
    private val workerDao: WorkerDao
) {
    
    fun getAllActiveWorkers(): Flow<List<Worker>> = workerDao.getAllActiveWorkers()
    
    fun getWorkersBySkill(skill: WorkerSkill): Flow<List<Worker>> = workerDao.getWorkersBySkill(skill)
    
    fun getVerifiedWorkers(): Flow<List<Worker>> = workerDao.getVerifiedWorkers()
    
    fun getPendingWorkers(): Flow<List<Worker>> = workerDao.getPendingWorkers()
    
    suspend fun getWorkerById(workerId: String): Worker? = workerDao.getWorkerById(workerId)
    
    suspend fun getWorkerByPhone(phone: String): Worker? = workerDao.getWorkerByPhone(phone)
    
    suspend fun insertWorker(worker: Worker) = workerDao.insertWorker(worker)
    
    suspend fun updateWorker(worker: Worker) = workerDao.updateWorker(worker)
    
    suspend fun deleteWorker(worker: Worker) = workerDao.deleteWorker(worker)
    
    suspend fun verifyWorker(workerId: String, approvedBy: String) = workerDao.verifyWorker(workerId, approvedBy)
    
    suspend fun updateWorkerRating(workerId: String, rating: Float, totalRatings: Int) = 
        workerDao.updateWorkerRating(workerId, rating, totalRatings)
    
    suspend fun updateWorkerStatus(workerId: String, isActive: Boolean) = 
        workerDao.updateWorkerStatus(workerId, isActive)
    
    suspend fun clearAllWorkers() = workerDao.clearAllWorkers()
}