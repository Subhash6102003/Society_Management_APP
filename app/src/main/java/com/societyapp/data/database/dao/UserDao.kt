package com.societyapp.data.database.dao

import androidx.room.*
import com.societyapp.data.models.User
import com.societyapp.data.models.UserRole
import kotlinx.coroutines.flow.Flow

@Dao
interface UserDao {
    
    @Query("SELECT * FROM users WHERE userId = :userId")
    suspend fun getUserById(userId: String): User?
    
    @Query("SELECT * FROM users WHERE phone = :phone")
    suspend fun getUserByPhone(phone: String): User?
    
    @Query("SELECT * FROM users WHERE role = :role")
    fun getUsersByRole(role: UserRole): Flow<List<User>>
    
    @Query("SELECT * FROM users WHERE isVerified = 1")
    fun getVerifiedUsers(): Flow<List<User>>
    
    @Query("SELECT * FROM users WHERE isVerified = 0")
    fun getPendingUsers(): Flow<List<User>>
    
    @Query("SELECT * FROM users WHERE flatNo = :flatNo AND tower = :tower")
    suspend fun getUsersInFlat(flatNo: String, tower: String): List<User>
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertUser(user: User)
    
    @Update
    suspend fun updateUser(user: User)
    
    @Delete
    suspend fun deleteUser(user: User)
    
    @Query("UPDATE users SET isVerified = 1 WHERE userId = :userId")
    suspend fun verifyUser(userId: String)
    
    @Query("DELETE FROM users")
    suspend fun clearAllUsers()
}