package com.societyapp.data.database;

import androidx.annotation.NonNull;
import androidx.room.DatabaseConfiguration;
import androidx.room.InvalidationTracker;
import androidx.room.RoomDatabase;
import androidx.room.RoomOpenHelper;
import androidx.room.migration.AutoMigrationSpec;
import androidx.room.migration.Migration;
import androidx.room.util.DBUtil;
import androidx.room.util.TableInfo;
import androidx.sqlite.db.SupportSQLiteDatabase;
import androidx.sqlite.db.SupportSQLiteOpenHelper;
import com.societyapp.data.database.dao.AnnouncementDao;
import com.societyapp.data.database.dao.AnnouncementDao_Impl;
import com.societyapp.data.database.dao.PaymentDao;
import com.societyapp.data.database.dao.PaymentDao_Impl;
import com.societyapp.data.database.dao.ServiceRequestDao;
import com.societyapp.data.database.dao.ServiceRequestDao_Impl;
import com.societyapp.data.database.dao.UserDao;
import com.societyapp.data.database.dao.UserDao_Impl;
import com.societyapp.data.database.dao.VisitorDao;
import com.societyapp.data.database.dao.VisitorDao_Impl;
import com.societyapp.data.database.dao.WorkerDao;
import com.societyapp.data.database.dao.WorkerDao_Impl;
import java.lang.Class;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.annotation.processing.Generated;

@Generated("androidx.room.RoomProcessor")
@SuppressWarnings({"unchecked", "deprecation"})
public final class SocietyDatabase_Impl extends SocietyDatabase {
  private volatile UserDao _userDao;

  private volatile VisitorDao _visitorDao;

  private volatile PaymentDao _paymentDao;

  private volatile WorkerDao _workerDao;

  private volatile ServiceRequestDao _serviceRequestDao;

  private volatile AnnouncementDao _announcementDao;

  @Override
  @NonNull
  protected SupportSQLiteOpenHelper createOpenHelper(@NonNull final DatabaseConfiguration config) {
    final SupportSQLiteOpenHelper.Callback _openCallback = new RoomOpenHelper(config, new RoomOpenHelper.Delegate(1) {
      @Override
      public void createAllTables(@NonNull final SupportSQLiteDatabase db) {
        db.execSQL("CREATE TABLE IF NOT EXISTS `users` (`userId` TEXT NOT NULL, `role` TEXT NOT NULL, `name` TEXT NOT NULL, `phone` TEXT NOT NULL, `flatNo` TEXT NOT NULL, `tower` TEXT NOT NULL, `isVerified` INTEGER NOT NULL, `profileImageUrl` TEXT NOT NULL, `createdAt` INTEGER NOT NULL, `updatedAt` INTEGER NOT NULL, PRIMARY KEY(`userId`))");
        db.execSQL("CREATE TABLE IF NOT EXISTS `visitor_logs` (`visitorId` TEXT NOT NULL, `visitorName` TEXT NOT NULL, `phoneNumber` TEXT NOT NULL, `photoUrl` TEXT NOT NULL, `flatNo` TEXT NOT NULL, `tower` TEXT NOT NULL, `purpose` TEXT NOT NULL, `entryTime` INTEGER NOT NULL, `exitTime` INTEGER, `approvedBy` TEXT NOT NULL, `approvedAt` INTEGER, `status` TEXT NOT NULL, `guardId` TEXT NOT NULL, `vehicleNumber` TEXT NOT NULL, `idProofUrl` TEXT NOT NULL, `remarks` TEXT NOT NULL, `isFrequentVisitor` INTEGER NOT NULL, PRIMARY KEY(`visitorId`))");
        db.execSQL("CREATE TABLE IF NOT EXISTS `payments` (`paymentId` TEXT NOT NULL, `userId` TEXT NOT NULL, `flatNo` TEXT NOT NULL, `tower` TEXT NOT NULL, `amount` REAL NOT NULL, `paymentType` TEXT NOT NULL, `month` TEXT NOT NULL, `year` INTEGER NOT NULL, `status` TEXT NOT NULL, `dueDate` INTEGER NOT NULL, `paidDate` INTEGER, `paymentMethod` TEXT NOT NULL, `transactionId` TEXT NOT NULL, `receiptUrl` TEXT NOT NULL, `lateFee` REAL NOT NULL, `description` TEXT NOT NULL, `createdAt` INTEGER NOT NULL, PRIMARY KEY(`paymentId`))");
        db.execSQL("CREATE TABLE IF NOT EXISTS `workers` (`workerId` TEXT NOT NULL, `name` TEXT NOT NULL, `phoneNumber` TEXT NOT NULL, `photoUrl` TEXT NOT NULL, `skillType` TEXT NOT NULL, `isVerified` INTEGER NOT NULL, `allowedFlats` TEXT NOT NULL, `allowedTimings` TEXT NOT NULL, `rating` REAL NOT NULL, `totalRatings` INTEGER NOT NULL, `monthlyPrice` REAL NOT NULL, `hourlyRate` REAL NOT NULL, `idProofUrl` TEXT NOT NULL, `isActive` INTEGER NOT NULL, `joinedDate` INTEGER NOT NULL, `lastWorkedDate` INTEGER, `emergencyContact` TEXT NOT NULL, `address` TEXT NOT NULL, `workHistory` TEXT NOT NULL, `approvedBy` TEXT NOT NULL, PRIMARY KEY(`workerId`))");
        db.execSQL("CREATE TABLE IF NOT EXISTS `service_requests` (`requestId` TEXT NOT NULL, `workerId` TEXT NOT NULL, `residentId` TEXT NOT NULL, `flatNo` TEXT NOT NULL, `tower` TEXT NOT NULL, `serviceType` TEXT NOT NULL, `requestType` TEXT NOT NULL, `scheduledDate` INTEGER NOT NULL, `scheduledTime` TEXT NOT NULL, `duration` INTEGER NOT NULL, `amount` REAL NOT NULL, `status` TEXT NOT NULL, `description` TEXT NOT NULL, `specialInstructions` TEXT NOT NULL, `paymentStatus` TEXT NOT NULL, `rating` REAL, `feedback` TEXT NOT NULL, `completedAt` INTEGER, `createdAt` INTEGER NOT NULL, PRIMARY KEY(`requestId`))");
        db.execSQL("CREATE TABLE IF NOT EXISTS `announcements` (`announcementId` TEXT NOT NULL, `title` TEXT NOT NULL, `message` TEXT NOT NULL, `priority` TEXT NOT NULL, `category` TEXT NOT NULL, `createdBy` TEXT NOT NULL, `targetAudience` TEXT NOT NULL, `imageUrl` TEXT NOT NULL, `isActive` INTEGER NOT NULL, `expiryDate` INTEGER, `createdAt` INTEGER NOT NULL, `readBy` TEXT NOT NULL, PRIMARY KEY(`announcementId`))");
        db.execSQL("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
        db.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, 'ba10e573f6db2612f922a2584ad0ab54')");
      }

      @Override
      public void dropAllTables(@NonNull final SupportSQLiteDatabase db) {
        db.execSQL("DROP TABLE IF EXISTS `users`");
        db.execSQL("DROP TABLE IF EXISTS `visitor_logs`");
        db.execSQL("DROP TABLE IF EXISTS `payments`");
        db.execSQL("DROP TABLE IF EXISTS `workers`");
        db.execSQL("DROP TABLE IF EXISTS `service_requests`");
        db.execSQL("DROP TABLE IF EXISTS `announcements`");
        final List<? extends RoomDatabase.Callback> _callbacks = mCallbacks;
        if (_callbacks != null) {
          for (RoomDatabase.Callback _callback : _callbacks) {
            _callback.onDestructiveMigration(db);
          }
        }
      }

      @Override
      public void onCreate(@NonNull final SupportSQLiteDatabase db) {
        final List<? extends RoomDatabase.Callback> _callbacks = mCallbacks;
        if (_callbacks != null) {
          for (RoomDatabase.Callback _callback : _callbacks) {
            _callback.onCreate(db);
          }
        }
      }

      @Override
      public void onOpen(@NonNull final SupportSQLiteDatabase db) {
        mDatabase = db;
        internalInitInvalidationTracker(db);
        final List<? extends RoomDatabase.Callback> _callbacks = mCallbacks;
        if (_callbacks != null) {
          for (RoomDatabase.Callback _callback : _callbacks) {
            _callback.onOpen(db);
          }
        }
      }

      @Override
      public void onPreMigrate(@NonNull final SupportSQLiteDatabase db) {
        DBUtil.dropFtsSyncTriggers(db);
      }

      @Override
      public void onPostMigrate(@NonNull final SupportSQLiteDatabase db) {
      }

      @Override
      @NonNull
      public RoomOpenHelper.ValidationResult onValidateSchema(
          @NonNull final SupportSQLiteDatabase db) {
        final HashMap<String, TableInfo.Column> _columnsUsers = new HashMap<String, TableInfo.Column>(10);
        _columnsUsers.put("userId", new TableInfo.Column("userId", "TEXT", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsUsers.put("role", new TableInfo.Column("role", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsUsers.put("name", new TableInfo.Column("name", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsUsers.put("phone", new TableInfo.Column("phone", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsUsers.put("flatNo", new TableInfo.Column("flatNo", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsUsers.put("tower", new TableInfo.Column("tower", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsUsers.put("isVerified", new TableInfo.Column("isVerified", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsUsers.put("profileImageUrl", new TableInfo.Column("profileImageUrl", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsUsers.put("createdAt", new TableInfo.Column("createdAt", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsUsers.put("updatedAt", new TableInfo.Column("updatedAt", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysUsers = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesUsers = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoUsers = new TableInfo("users", _columnsUsers, _foreignKeysUsers, _indicesUsers);
        final TableInfo _existingUsers = TableInfo.read(db, "users");
        if (!_infoUsers.equals(_existingUsers)) {
          return new RoomOpenHelper.ValidationResult(false, "users(com.societyapp.data.models.User).\n"
                  + " Expected:\n" + _infoUsers + "\n"
                  + " Found:\n" + _existingUsers);
        }
        final HashMap<String, TableInfo.Column> _columnsVisitorLogs = new HashMap<String, TableInfo.Column>(17);
        _columnsVisitorLogs.put("visitorId", new TableInfo.Column("visitorId", "TEXT", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsVisitorLogs.put("visitorName", new TableInfo.Column("visitorName", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsVisitorLogs.put("phoneNumber", new TableInfo.Column("phoneNumber", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsVisitorLogs.put("photoUrl", new TableInfo.Column("photoUrl", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsVisitorLogs.put("flatNo", new TableInfo.Column("flatNo", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsVisitorLogs.put("tower", new TableInfo.Column("tower", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsVisitorLogs.put("purpose", new TableInfo.Column("purpose", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsVisitorLogs.put("entryTime", new TableInfo.Column("entryTime", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsVisitorLogs.put("exitTime", new TableInfo.Column("exitTime", "INTEGER", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsVisitorLogs.put("approvedBy", new TableInfo.Column("approvedBy", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsVisitorLogs.put("approvedAt", new TableInfo.Column("approvedAt", "INTEGER", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsVisitorLogs.put("status", new TableInfo.Column("status", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsVisitorLogs.put("guardId", new TableInfo.Column("guardId", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsVisitorLogs.put("vehicleNumber", new TableInfo.Column("vehicleNumber", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsVisitorLogs.put("idProofUrl", new TableInfo.Column("idProofUrl", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsVisitorLogs.put("remarks", new TableInfo.Column("remarks", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsVisitorLogs.put("isFrequentVisitor", new TableInfo.Column("isFrequentVisitor", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysVisitorLogs = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesVisitorLogs = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoVisitorLogs = new TableInfo("visitor_logs", _columnsVisitorLogs, _foreignKeysVisitorLogs, _indicesVisitorLogs);
        final TableInfo _existingVisitorLogs = TableInfo.read(db, "visitor_logs");
        if (!_infoVisitorLogs.equals(_existingVisitorLogs)) {
          return new RoomOpenHelper.ValidationResult(false, "visitor_logs(com.societyapp.data.models.VisitorLog).\n"
                  + " Expected:\n" + _infoVisitorLogs + "\n"
                  + " Found:\n" + _existingVisitorLogs);
        }
        final HashMap<String, TableInfo.Column> _columnsPayments = new HashMap<String, TableInfo.Column>(17);
        _columnsPayments.put("paymentId", new TableInfo.Column("paymentId", "TEXT", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPayments.put("userId", new TableInfo.Column("userId", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPayments.put("flatNo", new TableInfo.Column("flatNo", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPayments.put("tower", new TableInfo.Column("tower", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPayments.put("amount", new TableInfo.Column("amount", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPayments.put("paymentType", new TableInfo.Column("paymentType", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPayments.put("month", new TableInfo.Column("month", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPayments.put("year", new TableInfo.Column("year", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPayments.put("status", new TableInfo.Column("status", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPayments.put("dueDate", new TableInfo.Column("dueDate", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPayments.put("paidDate", new TableInfo.Column("paidDate", "INTEGER", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPayments.put("paymentMethod", new TableInfo.Column("paymentMethod", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPayments.put("transactionId", new TableInfo.Column("transactionId", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPayments.put("receiptUrl", new TableInfo.Column("receiptUrl", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPayments.put("lateFee", new TableInfo.Column("lateFee", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPayments.put("description", new TableInfo.Column("description", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPayments.put("createdAt", new TableInfo.Column("createdAt", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysPayments = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesPayments = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoPayments = new TableInfo("payments", _columnsPayments, _foreignKeysPayments, _indicesPayments);
        final TableInfo _existingPayments = TableInfo.read(db, "payments");
        if (!_infoPayments.equals(_existingPayments)) {
          return new RoomOpenHelper.ValidationResult(false, "payments(com.societyapp.data.models.Payment).\n"
                  + " Expected:\n" + _infoPayments + "\n"
                  + " Found:\n" + _existingPayments);
        }
        final HashMap<String, TableInfo.Column> _columnsWorkers = new HashMap<String, TableInfo.Column>(20);
        _columnsWorkers.put("workerId", new TableInfo.Column("workerId", "TEXT", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsWorkers.put("name", new TableInfo.Column("name", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsWorkers.put("phoneNumber", new TableInfo.Column("phoneNumber", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsWorkers.put("photoUrl", new TableInfo.Column("photoUrl", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsWorkers.put("skillType", new TableInfo.Column("skillType", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsWorkers.put("isVerified", new TableInfo.Column("isVerified", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsWorkers.put("allowedFlats", new TableInfo.Column("allowedFlats", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsWorkers.put("allowedTimings", new TableInfo.Column("allowedTimings", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsWorkers.put("rating", new TableInfo.Column("rating", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsWorkers.put("totalRatings", new TableInfo.Column("totalRatings", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsWorkers.put("monthlyPrice", new TableInfo.Column("monthlyPrice", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsWorkers.put("hourlyRate", new TableInfo.Column("hourlyRate", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsWorkers.put("idProofUrl", new TableInfo.Column("idProofUrl", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsWorkers.put("isActive", new TableInfo.Column("isActive", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsWorkers.put("joinedDate", new TableInfo.Column("joinedDate", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsWorkers.put("lastWorkedDate", new TableInfo.Column("lastWorkedDate", "INTEGER", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsWorkers.put("emergencyContact", new TableInfo.Column("emergencyContact", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsWorkers.put("address", new TableInfo.Column("address", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsWorkers.put("workHistory", new TableInfo.Column("workHistory", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsWorkers.put("approvedBy", new TableInfo.Column("approvedBy", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysWorkers = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesWorkers = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoWorkers = new TableInfo("workers", _columnsWorkers, _foreignKeysWorkers, _indicesWorkers);
        final TableInfo _existingWorkers = TableInfo.read(db, "workers");
        if (!_infoWorkers.equals(_existingWorkers)) {
          return new RoomOpenHelper.ValidationResult(false, "workers(com.societyapp.data.models.Worker).\n"
                  + " Expected:\n" + _infoWorkers + "\n"
                  + " Found:\n" + _existingWorkers);
        }
        final HashMap<String, TableInfo.Column> _columnsServiceRequests = new HashMap<String, TableInfo.Column>(19);
        _columnsServiceRequests.put("requestId", new TableInfo.Column("requestId", "TEXT", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsServiceRequests.put("workerId", new TableInfo.Column("workerId", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsServiceRequests.put("residentId", new TableInfo.Column("residentId", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsServiceRequests.put("flatNo", new TableInfo.Column("flatNo", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsServiceRequests.put("tower", new TableInfo.Column("tower", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsServiceRequests.put("serviceType", new TableInfo.Column("serviceType", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsServiceRequests.put("requestType", new TableInfo.Column("requestType", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsServiceRequests.put("scheduledDate", new TableInfo.Column("scheduledDate", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsServiceRequests.put("scheduledTime", new TableInfo.Column("scheduledTime", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsServiceRequests.put("duration", new TableInfo.Column("duration", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsServiceRequests.put("amount", new TableInfo.Column("amount", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsServiceRequests.put("status", new TableInfo.Column("status", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsServiceRequests.put("description", new TableInfo.Column("description", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsServiceRequests.put("specialInstructions", new TableInfo.Column("specialInstructions", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsServiceRequests.put("paymentStatus", new TableInfo.Column("paymentStatus", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsServiceRequests.put("rating", new TableInfo.Column("rating", "REAL", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsServiceRequests.put("feedback", new TableInfo.Column("feedback", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsServiceRequests.put("completedAt", new TableInfo.Column("completedAt", "INTEGER", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsServiceRequests.put("createdAt", new TableInfo.Column("createdAt", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysServiceRequests = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesServiceRequests = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoServiceRequests = new TableInfo("service_requests", _columnsServiceRequests, _foreignKeysServiceRequests, _indicesServiceRequests);
        final TableInfo _existingServiceRequests = TableInfo.read(db, "service_requests");
        if (!_infoServiceRequests.equals(_existingServiceRequests)) {
          return new RoomOpenHelper.ValidationResult(false, "service_requests(com.societyapp.data.models.ServiceRequest).\n"
                  + " Expected:\n" + _infoServiceRequests + "\n"
                  + " Found:\n" + _existingServiceRequests);
        }
        final HashMap<String, TableInfo.Column> _columnsAnnouncements = new HashMap<String, TableInfo.Column>(12);
        _columnsAnnouncements.put("announcementId", new TableInfo.Column("announcementId", "TEXT", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsAnnouncements.put("title", new TableInfo.Column("title", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsAnnouncements.put("message", new TableInfo.Column("message", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsAnnouncements.put("priority", new TableInfo.Column("priority", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsAnnouncements.put("category", new TableInfo.Column("category", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsAnnouncements.put("createdBy", new TableInfo.Column("createdBy", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsAnnouncements.put("targetAudience", new TableInfo.Column("targetAudience", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsAnnouncements.put("imageUrl", new TableInfo.Column("imageUrl", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsAnnouncements.put("isActive", new TableInfo.Column("isActive", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsAnnouncements.put("expiryDate", new TableInfo.Column("expiryDate", "INTEGER", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsAnnouncements.put("createdAt", new TableInfo.Column("createdAt", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsAnnouncements.put("readBy", new TableInfo.Column("readBy", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysAnnouncements = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesAnnouncements = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoAnnouncements = new TableInfo("announcements", _columnsAnnouncements, _foreignKeysAnnouncements, _indicesAnnouncements);
        final TableInfo _existingAnnouncements = TableInfo.read(db, "announcements");
        if (!_infoAnnouncements.equals(_existingAnnouncements)) {
          return new RoomOpenHelper.ValidationResult(false, "announcements(com.societyapp.data.models.Announcement).\n"
                  + " Expected:\n" + _infoAnnouncements + "\n"
                  + " Found:\n" + _existingAnnouncements);
        }
        return new RoomOpenHelper.ValidationResult(true, null);
      }
    }, "ba10e573f6db2612f922a2584ad0ab54", "64c66109727bc5eaef2373ab812f6311");
    final SupportSQLiteOpenHelper.Configuration _sqliteConfig = SupportSQLiteOpenHelper.Configuration.builder(config.context).name(config.name).callback(_openCallback).build();
    final SupportSQLiteOpenHelper _helper = config.sqliteOpenHelperFactory.create(_sqliteConfig);
    return _helper;
  }

  @Override
  @NonNull
  protected InvalidationTracker createInvalidationTracker() {
    final HashMap<String, String> _shadowTablesMap = new HashMap<String, String>(0);
    final HashMap<String, Set<String>> _viewTables = new HashMap<String, Set<String>>(0);
    return new InvalidationTracker(this, _shadowTablesMap, _viewTables, "users","visitor_logs","payments","workers","service_requests","announcements");
  }

  @Override
  public void clearAllTables() {
    super.assertNotMainThread();
    final SupportSQLiteDatabase _db = super.getOpenHelper().getWritableDatabase();
    try {
      super.beginTransaction();
      _db.execSQL("DELETE FROM `users`");
      _db.execSQL("DELETE FROM `visitor_logs`");
      _db.execSQL("DELETE FROM `payments`");
      _db.execSQL("DELETE FROM `workers`");
      _db.execSQL("DELETE FROM `service_requests`");
      _db.execSQL("DELETE FROM `announcements`");
      super.setTransactionSuccessful();
    } finally {
      super.endTransaction();
      _db.query("PRAGMA wal_checkpoint(FULL)").close();
      if (!_db.inTransaction()) {
        _db.execSQL("VACUUM");
      }
    }
  }

  @Override
  @NonNull
  protected Map<Class<?>, List<Class<?>>> getRequiredTypeConverters() {
    final HashMap<Class<?>, List<Class<?>>> _typeConvertersMap = new HashMap<Class<?>, List<Class<?>>>();
    _typeConvertersMap.put(UserDao.class, UserDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(VisitorDao.class, VisitorDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(PaymentDao.class, PaymentDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(WorkerDao.class, WorkerDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(ServiceRequestDao.class, ServiceRequestDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(AnnouncementDao.class, AnnouncementDao_Impl.getRequiredConverters());
    return _typeConvertersMap;
  }

  @Override
  @NonNull
  public Set<Class<? extends AutoMigrationSpec>> getRequiredAutoMigrationSpecs() {
    final HashSet<Class<? extends AutoMigrationSpec>> _autoMigrationSpecsSet = new HashSet<Class<? extends AutoMigrationSpec>>();
    return _autoMigrationSpecsSet;
  }

  @Override
  @NonNull
  public List<Migration> getAutoMigrations(
      @NonNull final Map<Class<? extends AutoMigrationSpec>, AutoMigrationSpec> autoMigrationSpecs) {
    final List<Migration> _autoMigrations = new ArrayList<Migration>();
    return _autoMigrations;
  }

  @Override
  public UserDao userDao() {
    if (_userDao != null) {
      return _userDao;
    } else {
      synchronized(this) {
        if(_userDao == null) {
          _userDao = new UserDao_Impl(this);
        }
        return _userDao;
      }
    }
  }

  @Override
  public VisitorDao visitorDao() {
    if (_visitorDao != null) {
      return _visitorDao;
    } else {
      synchronized(this) {
        if(_visitorDao == null) {
          _visitorDao = new VisitorDao_Impl(this);
        }
        return _visitorDao;
      }
    }
  }

  @Override
  public PaymentDao paymentDao() {
    if (_paymentDao != null) {
      return _paymentDao;
    } else {
      synchronized(this) {
        if(_paymentDao == null) {
          _paymentDao = new PaymentDao_Impl(this);
        }
        return _paymentDao;
      }
    }
  }

  @Override
  public WorkerDao workerDao() {
    if (_workerDao != null) {
      return _workerDao;
    } else {
      synchronized(this) {
        if(_workerDao == null) {
          _workerDao = new WorkerDao_Impl(this);
        }
        return _workerDao;
      }
    }
  }

  @Override
  public ServiceRequestDao serviceRequestDao() {
    if (_serviceRequestDao != null) {
      return _serviceRequestDao;
    } else {
      synchronized(this) {
        if(_serviceRequestDao == null) {
          _serviceRequestDao = new ServiceRequestDao_Impl(this);
        }
        return _serviceRequestDao;
      }
    }
  }

  @Override
  public AnnouncementDao announcementDao() {
    if (_announcementDao != null) {
      return _announcementDao;
    } else {
      synchronized(this) {
        if(_announcementDao == null) {
          _announcementDao = new AnnouncementDao_Impl(this);
        }
        return _announcementDao;
      }
    }
  }
}
