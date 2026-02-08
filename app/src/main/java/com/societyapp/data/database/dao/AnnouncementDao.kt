package com.societyapp.data.database.dao

import androidx.room.*
import com.societyapp.data.models.Announcement
import com.societyapp.data.models.AnnouncementCategory
import com.societyapp.data.models.AnnouncementPriority
import com.societyapp.data.models.UserRole
import kotlinx.coroutines.flow.Flow

@Dao
interface AnnouncementDao {
    
    @Query("SELECT * FROM announcements WHERE isActive = 1 ORDER BY createdAt DESC")
    fun getAllActiveAnnouncements(): Flow<List<Announcement>>
    
    @Query("SELECT * FROM announcements WHERE category = :category AND isActive = 1 ORDER BY createdAt DESC")
    fun getAnnouncementsByCategory(category: AnnouncementCategory): Flow<List<Announcement>>
    
    @Query("SELECT * FROM announcements WHERE priority = :priority AND isActive = 1 ORDER BY createdAt DESC")
    fun getAnnouncementsByPriority(priority: AnnouncementPriority): Flow<List<Announcement>>
    
    @Query("SELECT * FROM announcements WHERE announcementId = :announcementId")
    suspend fun getAnnouncementById(announcementId: String): Announcement?
    
    @Query("SELECT * FROM announcements WHERE createdBy = :createdBy ORDER BY createdAt DESC")
    fun getAnnouncementsByCreator(createdBy: String): Flow<List<Announcement>>
    
    @Query("SELECT * FROM announcements WHERE expiryDate > :currentTime OR expiryDate IS NULL AND isActive = 1 ORDER BY priority DESC, createdAt DESC")
    fun getActiveAnnouncementsNotExpired(currentTime: Long): Flow<List<Announcement>>
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAnnouncement(announcement: Announcement)
    
    @Update
    suspend fun updateAnnouncement(announcement: Announcement)
    
    @Delete
    suspend fun deleteAnnouncement(announcement: Announcement)
    
    @Query("UPDATE announcements SET isActive = :isActive WHERE announcementId = :announcementId")
    suspend fun updateAnnouncementStatus(announcementId: String, isActive: Boolean)
    
    @Query("DELETE FROM announcements")
    suspend fun clearAllAnnouncements()
}