package com.societyapp.data.database

import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import android.content.Context
import com.societyapp.data.database.dao.*
import com.societyapp.data.models.*

@Database(
    entities = [
        User::class,
        VisitorLog::class,
        Payment::class,
        Worker::class,
        ServiceRequest::class,
        Announcement::class
    ],
    version = 1,
    exportSchema = false
)
@TypeConverters(Converters::class)
abstract class SocietyDatabase : RoomDatabase() {
    
    abstract fun userDao(): UserDao
    abstract fun visitorDao(): VisitorDao
    abstract fun paymentDao(): PaymentDao
    abstract fun workerDao(): WorkerDao
    abstract fun serviceRequestDao(): ServiceRequestDao
    abstract fun announcementDao(): AnnouncementDao
    
    companion object {
        @Volatile
        private var INSTANCE: SocietyDatabase? = null
        
        fun getDatabase(context: Context): SocietyDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    SocietyDatabase::class.java,
                    "society_database"
                )
                .fallbackToDestructiveMigration()
                .build()
                INSTANCE = instance
                instance
            }
        }
    }
}