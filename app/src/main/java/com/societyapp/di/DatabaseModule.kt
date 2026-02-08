package com.societyapp.di

import android.content.Context
import androidx.room.Room
import com.societyapp.data.database.SocietyDatabase
import com.societyapp.data.database.dao.*
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {
    
    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): SocietyDatabase {
        return Room.databaseBuilder(
            context,
            SocietyDatabase::class.java,
            "society_database"
        )
        .fallbackToDestructiveMigration()
        .build()
    }
    
    @Provides
    fun provideUserDao(database: SocietyDatabase): UserDao = database.userDao()
    
    @Provides
    fun provideVisitorDao(database: SocietyDatabase): VisitorDao = database.visitorDao()
    
    @Provides
    fun providePaymentDao(database: SocietyDatabase): PaymentDao = database.paymentDao()
    
    @Provides
    fun provideWorkerDao(database: SocietyDatabase): WorkerDao = database.workerDao()
    
    @Provides
    fun provideServiceRequestDao(database: SocietyDatabase): ServiceRequestDao = database.serviceRequestDao()
    
    @Provides
    fun provideAnnouncementDao(database: SocietyDatabase): AnnouncementDao = database.announcementDao()
}