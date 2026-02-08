package com.societyapp.data.repository

import com.societyapp.data.database.dao.UserDao
import com.societyapp.data.models.User
import com.societyapp.data.models.UserRole
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class UserRepository @Inject constructor(
    private val userDao: UserDao
) {
    
    suspend fun getUserById(userId: String): User? = userDao.getUserById(userId)
    
    suspend fun getUserByPhone(phone: String): User? = userDao.getUserByPhone(phone)
    
    fun getUsersByRole(role: UserRole): Flow<List<User>> = userDao.getUsersByRole(role)
    
    fun getVerifiedUsers(): Flow<List<User>> = userDao.getVerifiedUsers()
    
    fun getPendingUsers(): Flow<List<User>> = userDao.getPendingUsers()
    
    suspend fun getUsersInFlat(flatNo: String, tower: String): List<User> = userDao.getUsersInFlat(flatNo, tower)
    
    suspend fun insertUser(user: User) = userDao.insertUser(user)
    
    suspend fun updateUser(user: User) = userDao.updateUser(user)
    
    suspend fun deleteUser(user: User) = userDao.deleteUser(user)
    
    suspend fun verifyUser(userId: String) = userDao.verifyUser(userId)
    
    suspend fun clearAllUsers() = userDao.clearAllUsers()
}