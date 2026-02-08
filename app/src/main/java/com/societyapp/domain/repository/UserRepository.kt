package com.societyapp.domain.repository

import com.societyapp.domain.entity.UserEntity
import com.societyapp.domain.entity.UserRole
import kotlinx.coroutines.flow.Flow

/**
 * Domain repository interface for user management
 */
interface UserRepository {
    
    /**
     * Create or update user profile
     */
    suspend fun createUser(user: UserEntity): Result<String>
    
    /**
     * Get user by ID
     */
    suspend fun getUserById(userId: String): Result<UserEntity?>
    
    /**
     * Get user by phone number
     */
    suspend fun getUserByPhone(phone: String): Result<UserEntity?>
    
    /**
     * Update user profile
     */
    suspend fun updateUser(user: UserEntity): Result<Unit>
    
    /**
     * Get users by role
     */
    fun getUsersByRole(role: UserRole): Flow<List<UserEntity>>
    
    /**
     * Get users by society
     */
    fun getUsersBySociety(societyId: String): Flow<List<UserEntity>>
    
    /**
     * Search users by name
     */
    fun searchUsersByName(query: String): Flow<List<UserEntity>>
    
    /**
     * Verify user phone number
     */
    suspend fun verifyUserPhone(userId: String): Result<Unit>
    
    /**
     * Update user status (active/inactive)
     */
    suspend fun updateUserStatus(userId: String, isActive: Boolean): Result<Unit>
    
    /**
     * Upload user profile image
     */
    suspend fun uploadProfileImage(userId: String, imageUri: String): Result<String>
    
    /**
     * Get current authenticated user
     */
    suspend fun getCurrentUser(): Result<UserEntity?>
    
    /**
     * Sign out current user
     */
    suspend fun signOut(): Result<Unit>
}