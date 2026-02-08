package com.societyapp.data.database.dao;

import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.room.CoroutinesRoom;
import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.societyapp.data.models.PaymentStatus;
import com.societyapp.data.models.ServiceRequest;
import com.societyapp.data.models.ServiceStatus;
import com.societyapp.data.models.ServiceType;
import com.societyapp.data.models.WorkerSkill;
import java.lang.Class;
import java.lang.Exception;
import java.lang.Float;
import java.lang.IllegalArgumentException;
import java.lang.Long;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;
import javax.annotation.processing.Generated;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;

@Generated("androidx.room.RoomProcessor")
@SuppressWarnings({"unchecked", "deprecation"})
public final class ServiceRequestDao_Impl implements ServiceRequestDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<ServiceRequest> __insertionAdapterOfServiceRequest;

  private final EntityDeletionOrUpdateAdapter<ServiceRequest> __deletionAdapterOfServiceRequest;

  private final EntityDeletionOrUpdateAdapter<ServiceRequest> __updateAdapterOfServiceRequest;

  private final SharedSQLiteStatement __preparedStmtOfUpdateServiceStatus;

  private final SharedSQLiteStatement __preparedStmtOfCompleteServiceRequest;

  private final SharedSQLiteStatement __preparedStmtOfClearAllServiceRequests;

  public ServiceRequestDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfServiceRequest = new EntityInsertionAdapter<ServiceRequest>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `service_requests` (`requestId`,`workerId`,`residentId`,`flatNo`,`tower`,`serviceType`,`requestType`,`scheduledDate`,`scheduledTime`,`duration`,`amount`,`status`,`description`,`specialInstructions`,`paymentStatus`,`rating`,`feedback`,`completedAt`,`createdAt`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final ServiceRequest entity) {
        statement.bindString(1, entity.getRequestId());
        statement.bindString(2, entity.getWorkerId());
        statement.bindString(3, entity.getResidentId());
        statement.bindString(4, entity.getFlatNo());
        statement.bindString(5, entity.getTower());
        statement.bindString(6, __WorkerSkill_enumToString(entity.getServiceType()));
        statement.bindString(7, __ServiceType_enumToString(entity.getRequestType()));
        statement.bindLong(8, entity.getScheduledDate());
        statement.bindString(9, entity.getScheduledTime());
        statement.bindLong(10, entity.getDuration());
        statement.bindDouble(11, entity.getAmount());
        statement.bindString(12, __ServiceStatus_enumToString(entity.getStatus()));
        statement.bindString(13, entity.getDescription());
        statement.bindString(14, entity.getSpecialInstructions());
        statement.bindString(15, __PaymentStatus_enumToString(entity.getPaymentStatus()));
        if (entity.getRating() == null) {
          statement.bindNull(16);
        } else {
          statement.bindDouble(16, entity.getRating());
        }
        statement.bindString(17, entity.getFeedback());
        if (entity.getCompletedAt() == null) {
          statement.bindNull(18);
        } else {
          statement.bindLong(18, entity.getCompletedAt());
        }
        statement.bindLong(19, entity.getCreatedAt());
      }
    };
    this.__deletionAdapterOfServiceRequest = new EntityDeletionOrUpdateAdapter<ServiceRequest>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "DELETE FROM `service_requests` WHERE `requestId` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final ServiceRequest entity) {
        statement.bindString(1, entity.getRequestId());
      }
    };
    this.__updateAdapterOfServiceRequest = new EntityDeletionOrUpdateAdapter<ServiceRequest>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "UPDATE OR ABORT `service_requests` SET `requestId` = ?,`workerId` = ?,`residentId` = ?,`flatNo` = ?,`tower` = ?,`serviceType` = ?,`requestType` = ?,`scheduledDate` = ?,`scheduledTime` = ?,`duration` = ?,`amount` = ?,`status` = ?,`description` = ?,`specialInstructions` = ?,`paymentStatus` = ?,`rating` = ?,`feedback` = ?,`completedAt` = ?,`createdAt` = ? WHERE `requestId` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final ServiceRequest entity) {
        statement.bindString(1, entity.getRequestId());
        statement.bindString(2, entity.getWorkerId());
        statement.bindString(3, entity.getResidentId());
        statement.bindString(4, entity.getFlatNo());
        statement.bindString(5, entity.getTower());
        statement.bindString(6, __WorkerSkill_enumToString(entity.getServiceType()));
        statement.bindString(7, __ServiceType_enumToString(entity.getRequestType()));
        statement.bindLong(8, entity.getScheduledDate());
        statement.bindString(9, entity.getScheduledTime());
        statement.bindLong(10, entity.getDuration());
        statement.bindDouble(11, entity.getAmount());
        statement.bindString(12, __ServiceStatus_enumToString(entity.getStatus()));
        statement.bindString(13, entity.getDescription());
        statement.bindString(14, entity.getSpecialInstructions());
        statement.bindString(15, __PaymentStatus_enumToString(entity.getPaymentStatus()));
        if (entity.getRating() == null) {
          statement.bindNull(16);
        } else {
          statement.bindDouble(16, entity.getRating());
        }
        statement.bindString(17, entity.getFeedback());
        if (entity.getCompletedAt() == null) {
          statement.bindNull(18);
        } else {
          statement.bindLong(18, entity.getCompletedAt());
        }
        statement.bindLong(19, entity.getCreatedAt());
        statement.bindString(20, entity.getRequestId());
      }
    };
    this.__preparedStmtOfUpdateServiceStatus = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "UPDATE service_requests SET status = ? WHERE requestId = ?";
        return _query;
      }
    };
    this.__preparedStmtOfCompleteServiceRequest = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "UPDATE service_requests SET rating = ?, feedback = ?, completedAt = ? WHERE requestId = ?";
        return _query;
      }
    };
    this.__preparedStmtOfClearAllServiceRequests = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "DELETE FROM service_requests";
        return _query;
      }
    };
  }

  @Override
  public Object insertServiceRequest(final ServiceRequest serviceRequest,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __insertionAdapterOfServiceRequest.insert(serviceRequest);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object deleteServiceRequest(final ServiceRequest serviceRequest,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __deletionAdapterOfServiceRequest.handle(serviceRequest);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object updateServiceRequest(final ServiceRequest serviceRequest,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __updateAdapterOfServiceRequest.handle(serviceRequest);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object updateServiceStatus(final String requestId, final ServiceStatus status,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfUpdateServiceStatus.acquire();
        int _argIndex = 1;
        _stmt.bindString(_argIndex, __ServiceStatus_enumToString(status));
        _argIndex = 2;
        _stmt.bindString(_argIndex, requestId);
        try {
          __db.beginTransaction();
          try {
            _stmt.executeUpdateDelete();
            __db.setTransactionSuccessful();
            return Unit.INSTANCE;
          } finally {
            __db.endTransaction();
          }
        } finally {
          __preparedStmtOfUpdateServiceStatus.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Object completeServiceRequest(final String requestId, final float rating,
      final String feedback, final long completedAt, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfCompleteServiceRequest.acquire();
        int _argIndex = 1;
        _stmt.bindDouble(_argIndex, rating);
        _argIndex = 2;
        _stmt.bindString(_argIndex, feedback);
        _argIndex = 3;
        _stmt.bindLong(_argIndex, completedAt);
        _argIndex = 4;
        _stmt.bindString(_argIndex, requestId);
        try {
          __db.beginTransaction();
          try {
            _stmt.executeUpdateDelete();
            __db.setTransactionSuccessful();
            return Unit.INSTANCE;
          } finally {
            __db.endTransaction();
          }
        } finally {
          __preparedStmtOfCompleteServiceRequest.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Object clearAllServiceRequests(final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfClearAllServiceRequests.acquire();
        try {
          __db.beginTransaction();
          try {
            _stmt.executeUpdateDelete();
            __db.setTransactionSuccessful();
            return Unit.INSTANCE;
          } finally {
            __db.endTransaction();
          }
        } finally {
          __preparedStmtOfClearAllServiceRequests.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Flow<List<ServiceRequest>> getServiceRequestsByResident(final String residentId) {
    final String _sql = "SELECT * FROM service_requests WHERE residentId = ? ORDER BY createdAt DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindString(_argIndex, residentId);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"service_requests"}, new Callable<List<ServiceRequest>>() {
      @Override
      @NonNull
      public List<ServiceRequest> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfRequestId = CursorUtil.getColumnIndexOrThrow(_cursor, "requestId");
          final int _cursorIndexOfWorkerId = CursorUtil.getColumnIndexOrThrow(_cursor, "workerId");
          final int _cursorIndexOfResidentId = CursorUtil.getColumnIndexOrThrow(_cursor, "residentId");
          final int _cursorIndexOfFlatNo = CursorUtil.getColumnIndexOrThrow(_cursor, "flatNo");
          final int _cursorIndexOfTower = CursorUtil.getColumnIndexOrThrow(_cursor, "tower");
          final int _cursorIndexOfServiceType = CursorUtil.getColumnIndexOrThrow(_cursor, "serviceType");
          final int _cursorIndexOfRequestType = CursorUtil.getColumnIndexOrThrow(_cursor, "requestType");
          final int _cursorIndexOfScheduledDate = CursorUtil.getColumnIndexOrThrow(_cursor, "scheduledDate");
          final int _cursorIndexOfScheduledTime = CursorUtil.getColumnIndexOrThrow(_cursor, "scheduledTime");
          final int _cursorIndexOfDuration = CursorUtil.getColumnIndexOrThrow(_cursor, "duration");
          final int _cursorIndexOfAmount = CursorUtil.getColumnIndexOrThrow(_cursor, "amount");
          final int _cursorIndexOfStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "status");
          final int _cursorIndexOfDescription = CursorUtil.getColumnIndexOrThrow(_cursor, "description");
          final int _cursorIndexOfSpecialInstructions = CursorUtil.getColumnIndexOrThrow(_cursor, "specialInstructions");
          final int _cursorIndexOfPaymentStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "paymentStatus");
          final int _cursorIndexOfRating = CursorUtil.getColumnIndexOrThrow(_cursor, "rating");
          final int _cursorIndexOfFeedback = CursorUtil.getColumnIndexOrThrow(_cursor, "feedback");
          final int _cursorIndexOfCompletedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "completedAt");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
          final List<ServiceRequest> _result = new ArrayList<ServiceRequest>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final ServiceRequest _item;
            final String _tmpRequestId;
            _tmpRequestId = _cursor.getString(_cursorIndexOfRequestId);
            final String _tmpWorkerId;
            _tmpWorkerId = _cursor.getString(_cursorIndexOfWorkerId);
            final String _tmpResidentId;
            _tmpResidentId = _cursor.getString(_cursorIndexOfResidentId);
            final String _tmpFlatNo;
            _tmpFlatNo = _cursor.getString(_cursorIndexOfFlatNo);
            final String _tmpTower;
            _tmpTower = _cursor.getString(_cursorIndexOfTower);
            final WorkerSkill _tmpServiceType;
            _tmpServiceType = __WorkerSkill_stringToEnum(_cursor.getString(_cursorIndexOfServiceType));
            final ServiceType _tmpRequestType;
            _tmpRequestType = __ServiceType_stringToEnum(_cursor.getString(_cursorIndexOfRequestType));
            final long _tmpScheduledDate;
            _tmpScheduledDate = _cursor.getLong(_cursorIndexOfScheduledDate);
            final String _tmpScheduledTime;
            _tmpScheduledTime = _cursor.getString(_cursorIndexOfScheduledTime);
            final int _tmpDuration;
            _tmpDuration = _cursor.getInt(_cursorIndexOfDuration);
            final double _tmpAmount;
            _tmpAmount = _cursor.getDouble(_cursorIndexOfAmount);
            final ServiceStatus _tmpStatus;
            _tmpStatus = __ServiceStatus_stringToEnum(_cursor.getString(_cursorIndexOfStatus));
            final String _tmpDescription;
            _tmpDescription = _cursor.getString(_cursorIndexOfDescription);
            final String _tmpSpecialInstructions;
            _tmpSpecialInstructions = _cursor.getString(_cursorIndexOfSpecialInstructions);
            final PaymentStatus _tmpPaymentStatus;
            _tmpPaymentStatus = __PaymentStatus_stringToEnum(_cursor.getString(_cursorIndexOfPaymentStatus));
            final Float _tmpRating;
            if (_cursor.isNull(_cursorIndexOfRating)) {
              _tmpRating = null;
            } else {
              _tmpRating = _cursor.getFloat(_cursorIndexOfRating);
            }
            final String _tmpFeedback;
            _tmpFeedback = _cursor.getString(_cursorIndexOfFeedback);
            final Long _tmpCompletedAt;
            if (_cursor.isNull(_cursorIndexOfCompletedAt)) {
              _tmpCompletedAt = null;
            } else {
              _tmpCompletedAt = _cursor.getLong(_cursorIndexOfCompletedAt);
            }
            final long _tmpCreatedAt;
            _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
            _item = new ServiceRequest(_tmpRequestId,_tmpWorkerId,_tmpResidentId,_tmpFlatNo,_tmpTower,_tmpServiceType,_tmpRequestType,_tmpScheduledDate,_tmpScheduledTime,_tmpDuration,_tmpAmount,_tmpStatus,_tmpDescription,_tmpSpecialInstructions,_tmpPaymentStatus,_tmpRating,_tmpFeedback,_tmpCompletedAt,_tmpCreatedAt);
            _result.add(_item);
          }
          return _result;
        } finally {
          _cursor.close();
        }
      }

      @Override
      protected void finalize() {
        _statement.release();
      }
    });
  }

  @Override
  public Flow<List<ServiceRequest>> getServiceRequestsByWorker(final String workerId) {
    final String _sql = "SELECT * FROM service_requests WHERE workerId = ? ORDER BY createdAt DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindString(_argIndex, workerId);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"service_requests"}, new Callable<List<ServiceRequest>>() {
      @Override
      @NonNull
      public List<ServiceRequest> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfRequestId = CursorUtil.getColumnIndexOrThrow(_cursor, "requestId");
          final int _cursorIndexOfWorkerId = CursorUtil.getColumnIndexOrThrow(_cursor, "workerId");
          final int _cursorIndexOfResidentId = CursorUtil.getColumnIndexOrThrow(_cursor, "residentId");
          final int _cursorIndexOfFlatNo = CursorUtil.getColumnIndexOrThrow(_cursor, "flatNo");
          final int _cursorIndexOfTower = CursorUtil.getColumnIndexOrThrow(_cursor, "tower");
          final int _cursorIndexOfServiceType = CursorUtil.getColumnIndexOrThrow(_cursor, "serviceType");
          final int _cursorIndexOfRequestType = CursorUtil.getColumnIndexOrThrow(_cursor, "requestType");
          final int _cursorIndexOfScheduledDate = CursorUtil.getColumnIndexOrThrow(_cursor, "scheduledDate");
          final int _cursorIndexOfScheduledTime = CursorUtil.getColumnIndexOrThrow(_cursor, "scheduledTime");
          final int _cursorIndexOfDuration = CursorUtil.getColumnIndexOrThrow(_cursor, "duration");
          final int _cursorIndexOfAmount = CursorUtil.getColumnIndexOrThrow(_cursor, "amount");
          final int _cursorIndexOfStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "status");
          final int _cursorIndexOfDescription = CursorUtil.getColumnIndexOrThrow(_cursor, "description");
          final int _cursorIndexOfSpecialInstructions = CursorUtil.getColumnIndexOrThrow(_cursor, "specialInstructions");
          final int _cursorIndexOfPaymentStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "paymentStatus");
          final int _cursorIndexOfRating = CursorUtil.getColumnIndexOrThrow(_cursor, "rating");
          final int _cursorIndexOfFeedback = CursorUtil.getColumnIndexOrThrow(_cursor, "feedback");
          final int _cursorIndexOfCompletedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "completedAt");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
          final List<ServiceRequest> _result = new ArrayList<ServiceRequest>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final ServiceRequest _item;
            final String _tmpRequestId;
            _tmpRequestId = _cursor.getString(_cursorIndexOfRequestId);
            final String _tmpWorkerId;
            _tmpWorkerId = _cursor.getString(_cursorIndexOfWorkerId);
            final String _tmpResidentId;
            _tmpResidentId = _cursor.getString(_cursorIndexOfResidentId);
            final String _tmpFlatNo;
            _tmpFlatNo = _cursor.getString(_cursorIndexOfFlatNo);
            final String _tmpTower;
            _tmpTower = _cursor.getString(_cursorIndexOfTower);
            final WorkerSkill _tmpServiceType;
            _tmpServiceType = __WorkerSkill_stringToEnum(_cursor.getString(_cursorIndexOfServiceType));
            final ServiceType _tmpRequestType;
            _tmpRequestType = __ServiceType_stringToEnum(_cursor.getString(_cursorIndexOfRequestType));
            final long _tmpScheduledDate;
            _tmpScheduledDate = _cursor.getLong(_cursorIndexOfScheduledDate);
            final String _tmpScheduledTime;
            _tmpScheduledTime = _cursor.getString(_cursorIndexOfScheduledTime);
            final int _tmpDuration;
            _tmpDuration = _cursor.getInt(_cursorIndexOfDuration);
            final double _tmpAmount;
            _tmpAmount = _cursor.getDouble(_cursorIndexOfAmount);
            final ServiceStatus _tmpStatus;
            _tmpStatus = __ServiceStatus_stringToEnum(_cursor.getString(_cursorIndexOfStatus));
            final String _tmpDescription;
            _tmpDescription = _cursor.getString(_cursorIndexOfDescription);
            final String _tmpSpecialInstructions;
            _tmpSpecialInstructions = _cursor.getString(_cursorIndexOfSpecialInstructions);
            final PaymentStatus _tmpPaymentStatus;
            _tmpPaymentStatus = __PaymentStatus_stringToEnum(_cursor.getString(_cursorIndexOfPaymentStatus));
            final Float _tmpRating;
            if (_cursor.isNull(_cursorIndexOfRating)) {
              _tmpRating = null;
            } else {
              _tmpRating = _cursor.getFloat(_cursorIndexOfRating);
            }
            final String _tmpFeedback;
            _tmpFeedback = _cursor.getString(_cursorIndexOfFeedback);
            final Long _tmpCompletedAt;
            if (_cursor.isNull(_cursorIndexOfCompletedAt)) {
              _tmpCompletedAt = null;
            } else {
              _tmpCompletedAt = _cursor.getLong(_cursorIndexOfCompletedAt);
            }
            final long _tmpCreatedAt;
            _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
            _item = new ServiceRequest(_tmpRequestId,_tmpWorkerId,_tmpResidentId,_tmpFlatNo,_tmpTower,_tmpServiceType,_tmpRequestType,_tmpScheduledDate,_tmpScheduledTime,_tmpDuration,_tmpAmount,_tmpStatus,_tmpDescription,_tmpSpecialInstructions,_tmpPaymentStatus,_tmpRating,_tmpFeedback,_tmpCompletedAt,_tmpCreatedAt);
            _result.add(_item);
          }
          return _result;
        } finally {
          _cursor.close();
        }
      }

      @Override
      protected void finalize() {
        _statement.release();
      }
    });
  }

  @Override
  public Flow<List<ServiceRequest>> getServiceRequestsByStatus(final ServiceStatus status) {
    final String _sql = "SELECT * FROM service_requests WHERE status = ? ORDER BY scheduledDate ASC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindString(_argIndex, __ServiceStatus_enumToString(status));
    return CoroutinesRoom.createFlow(__db, false, new String[] {"service_requests"}, new Callable<List<ServiceRequest>>() {
      @Override
      @NonNull
      public List<ServiceRequest> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfRequestId = CursorUtil.getColumnIndexOrThrow(_cursor, "requestId");
          final int _cursorIndexOfWorkerId = CursorUtil.getColumnIndexOrThrow(_cursor, "workerId");
          final int _cursorIndexOfResidentId = CursorUtil.getColumnIndexOrThrow(_cursor, "residentId");
          final int _cursorIndexOfFlatNo = CursorUtil.getColumnIndexOrThrow(_cursor, "flatNo");
          final int _cursorIndexOfTower = CursorUtil.getColumnIndexOrThrow(_cursor, "tower");
          final int _cursorIndexOfServiceType = CursorUtil.getColumnIndexOrThrow(_cursor, "serviceType");
          final int _cursorIndexOfRequestType = CursorUtil.getColumnIndexOrThrow(_cursor, "requestType");
          final int _cursorIndexOfScheduledDate = CursorUtil.getColumnIndexOrThrow(_cursor, "scheduledDate");
          final int _cursorIndexOfScheduledTime = CursorUtil.getColumnIndexOrThrow(_cursor, "scheduledTime");
          final int _cursorIndexOfDuration = CursorUtil.getColumnIndexOrThrow(_cursor, "duration");
          final int _cursorIndexOfAmount = CursorUtil.getColumnIndexOrThrow(_cursor, "amount");
          final int _cursorIndexOfStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "status");
          final int _cursorIndexOfDescription = CursorUtil.getColumnIndexOrThrow(_cursor, "description");
          final int _cursorIndexOfSpecialInstructions = CursorUtil.getColumnIndexOrThrow(_cursor, "specialInstructions");
          final int _cursorIndexOfPaymentStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "paymentStatus");
          final int _cursorIndexOfRating = CursorUtil.getColumnIndexOrThrow(_cursor, "rating");
          final int _cursorIndexOfFeedback = CursorUtil.getColumnIndexOrThrow(_cursor, "feedback");
          final int _cursorIndexOfCompletedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "completedAt");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
          final List<ServiceRequest> _result = new ArrayList<ServiceRequest>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final ServiceRequest _item;
            final String _tmpRequestId;
            _tmpRequestId = _cursor.getString(_cursorIndexOfRequestId);
            final String _tmpWorkerId;
            _tmpWorkerId = _cursor.getString(_cursorIndexOfWorkerId);
            final String _tmpResidentId;
            _tmpResidentId = _cursor.getString(_cursorIndexOfResidentId);
            final String _tmpFlatNo;
            _tmpFlatNo = _cursor.getString(_cursorIndexOfFlatNo);
            final String _tmpTower;
            _tmpTower = _cursor.getString(_cursorIndexOfTower);
            final WorkerSkill _tmpServiceType;
            _tmpServiceType = __WorkerSkill_stringToEnum(_cursor.getString(_cursorIndexOfServiceType));
            final ServiceType _tmpRequestType;
            _tmpRequestType = __ServiceType_stringToEnum(_cursor.getString(_cursorIndexOfRequestType));
            final long _tmpScheduledDate;
            _tmpScheduledDate = _cursor.getLong(_cursorIndexOfScheduledDate);
            final String _tmpScheduledTime;
            _tmpScheduledTime = _cursor.getString(_cursorIndexOfScheduledTime);
            final int _tmpDuration;
            _tmpDuration = _cursor.getInt(_cursorIndexOfDuration);
            final double _tmpAmount;
            _tmpAmount = _cursor.getDouble(_cursorIndexOfAmount);
            final ServiceStatus _tmpStatus;
            _tmpStatus = __ServiceStatus_stringToEnum(_cursor.getString(_cursorIndexOfStatus));
            final String _tmpDescription;
            _tmpDescription = _cursor.getString(_cursorIndexOfDescription);
            final String _tmpSpecialInstructions;
            _tmpSpecialInstructions = _cursor.getString(_cursorIndexOfSpecialInstructions);
            final PaymentStatus _tmpPaymentStatus;
            _tmpPaymentStatus = __PaymentStatus_stringToEnum(_cursor.getString(_cursorIndexOfPaymentStatus));
            final Float _tmpRating;
            if (_cursor.isNull(_cursorIndexOfRating)) {
              _tmpRating = null;
            } else {
              _tmpRating = _cursor.getFloat(_cursorIndexOfRating);
            }
            final String _tmpFeedback;
            _tmpFeedback = _cursor.getString(_cursorIndexOfFeedback);
            final Long _tmpCompletedAt;
            if (_cursor.isNull(_cursorIndexOfCompletedAt)) {
              _tmpCompletedAt = null;
            } else {
              _tmpCompletedAt = _cursor.getLong(_cursorIndexOfCompletedAt);
            }
            final long _tmpCreatedAt;
            _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
            _item = new ServiceRequest(_tmpRequestId,_tmpWorkerId,_tmpResidentId,_tmpFlatNo,_tmpTower,_tmpServiceType,_tmpRequestType,_tmpScheduledDate,_tmpScheduledTime,_tmpDuration,_tmpAmount,_tmpStatus,_tmpDescription,_tmpSpecialInstructions,_tmpPaymentStatus,_tmpRating,_tmpFeedback,_tmpCompletedAt,_tmpCreatedAt);
            _result.add(_item);
          }
          return _result;
        } finally {
          _cursor.close();
        }
      }

      @Override
      protected void finalize() {
        _statement.release();
      }
    });
  }

  @Override
  public Flow<List<ServiceRequest>> getServiceRequestsByType(final ServiceType type) {
    final String _sql = "SELECT * FROM service_requests WHERE requestType = ? ORDER BY createdAt DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindString(_argIndex, __ServiceType_enumToString(type));
    return CoroutinesRoom.createFlow(__db, false, new String[] {"service_requests"}, new Callable<List<ServiceRequest>>() {
      @Override
      @NonNull
      public List<ServiceRequest> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfRequestId = CursorUtil.getColumnIndexOrThrow(_cursor, "requestId");
          final int _cursorIndexOfWorkerId = CursorUtil.getColumnIndexOrThrow(_cursor, "workerId");
          final int _cursorIndexOfResidentId = CursorUtil.getColumnIndexOrThrow(_cursor, "residentId");
          final int _cursorIndexOfFlatNo = CursorUtil.getColumnIndexOrThrow(_cursor, "flatNo");
          final int _cursorIndexOfTower = CursorUtil.getColumnIndexOrThrow(_cursor, "tower");
          final int _cursorIndexOfServiceType = CursorUtil.getColumnIndexOrThrow(_cursor, "serviceType");
          final int _cursorIndexOfRequestType = CursorUtil.getColumnIndexOrThrow(_cursor, "requestType");
          final int _cursorIndexOfScheduledDate = CursorUtil.getColumnIndexOrThrow(_cursor, "scheduledDate");
          final int _cursorIndexOfScheduledTime = CursorUtil.getColumnIndexOrThrow(_cursor, "scheduledTime");
          final int _cursorIndexOfDuration = CursorUtil.getColumnIndexOrThrow(_cursor, "duration");
          final int _cursorIndexOfAmount = CursorUtil.getColumnIndexOrThrow(_cursor, "amount");
          final int _cursorIndexOfStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "status");
          final int _cursorIndexOfDescription = CursorUtil.getColumnIndexOrThrow(_cursor, "description");
          final int _cursorIndexOfSpecialInstructions = CursorUtil.getColumnIndexOrThrow(_cursor, "specialInstructions");
          final int _cursorIndexOfPaymentStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "paymentStatus");
          final int _cursorIndexOfRating = CursorUtil.getColumnIndexOrThrow(_cursor, "rating");
          final int _cursorIndexOfFeedback = CursorUtil.getColumnIndexOrThrow(_cursor, "feedback");
          final int _cursorIndexOfCompletedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "completedAt");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
          final List<ServiceRequest> _result = new ArrayList<ServiceRequest>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final ServiceRequest _item;
            final String _tmpRequestId;
            _tmpRequestId = _cursor.getString(_cursorIndexOfRequestId);
            final String _tmpWorkerId;
            _tmpWorkerId = _cursor.getString(_cursorIndexOfWorkerId);
            final String _tmpResidentId;
            _tmpResidentId = _cursor.getString(_cursorIndexOfResidentId);
            final String _tmpFlatNo;
            _tmpFlatNo = _cursor.getString(_cursorIndexOfFlatNo);
            final String _tmpTower;
            _tmpTower = _cursor.getString(_cursorIndexOfTower);
            final WorkerSkill _tmpServiceType;
            _tmpServiceType = __WorkerSkill_stringToEnum(_cursor.getString(_cursorIndexOfServiceType));
            final ServiceType _tmpRequestType;
            _tmpRequestType = __ServiceType_stringToEnum(_cursor.getString(_cursorIndexOfRequestType));
            final long _tmpScheduledDate;
            _tmpScheduledDate = _cursor.getLong(_cursorIndexOfScheduledDate);
            final String _tmpScheduledTime;
            _tmpScheduledTime = _cursor.getString(_cursorIndexOfScheduledTime);
            final int _tmpDuration;
            _tmpDuration = _cursor.getInt(_cursorIndexOfDuration);
            final double _tmpAmount;
            _tmpAmount = _cursor.getDouble(_cursorIndexOfAmount);
            final ServiceStatus _tmpStatus;
            _tmpStatus = __ServiceStatus_stringToEnum(_cursor.getString(_cursorIndexOfStatus));
            final String _tmpDescription;
            _tmpDescription = _cursor.getString(_cursorIndexOfDescription);
            final String _tmpSpecialInstructions;
            _tmpSpecialInstructions = _cursor.getString(_cursorIndexOfSpecialInstructions);
            final PaymentStatus _tmpPaymentStatus;
            _tmpPaymentStatus = __PaymentStatus_stringToEnum(_cursor.getString(_cursorIndexOfPaymentStatus));
            final Float _tmpRating;
            if (_cursor.isNull(_cursorIndexOfRating)) {
              _tmpRating = null;
            } else {
              _tmpRating = _cursor.getFloat(_cursorIndexOfRating);
            }
            final String _tmpFeedback;
            _tmpFeedback = _cursor.getString(_cursorIndexOfFeedback);
            final Long _tmpCompletedAt;
            if (_cursor.isNull(_cursorIndexOfCompletedAt)) {
              _tmpCompletedAt = null;
            } else {
              _tmpCompletedAt = _cursor.getLong(_cursorIndexOfCompletedAt);
            }
            final long _tmpCreatedAt;
            _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
            _item = new ServiceRequest(_tmpRequestId,_tmpWorkerId,_tmpResidentId,_tmpFlatNo,_tmpTower,_tmpServiceType,_tmpRequestType,_tmpScheduledDate,_tmpScheduledTime,_tmpDuration,_tmpAmount,_tmpStatus,_tmpDescription,_tmpSpecialInstructions,_tmpPaymentStatus,_tmpRating,_tmpFeedback,_tmpCompletedAt,_tmpCreatedAt);
            _result.add(_item);
          }
          return _result;
        } finally {
          _cursor.close();
        }
      }

      @Override
      protected void finalize() {
        _statement.release();
      }
    });
  }

  @Override
  public Object getServiceRequestById(final String requestId,
      final Continuation<? super ServiceRequest> $completion) {
    final String _sql = "SELECT * FROM service_requests WHERE requestId = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindString(_argIndex, requestId);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<ServiceRequest>() {
      @Override
      @Nullable
      public ServiceRequest call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfRequestId = CursorUtil.getColumnIndexOrThrow(_cursor, "requestId");
          final int _cursorIndexOfWorkerId = CursorUtil.getColumnIndexOrThrow(_cursor, "workerId");
          final int _cursorIndexOfResidentId = CursorUtil.getColumnIndexOrThrow(_cursor, "residentId");
          final int _cursorIndexOfFlatNo = CursorUtil.getColumnIndexOrThrow(_cursor, "flatNo");
          final int _cursorIndexOfTower = CursorUtil.getColumnIndexOrThrow(_cursor, "tower");
          final int _cursorIndexOfServiceType = CursorUtil.getColumnIndexOrThrow(_cursor, "serviceType");
          final int _cursorIndexOfRequestType = CursorUtil.getColumnIndexOrThrow(_cursor, "requestType");
          final int _cursorIndexOfScheduledDate = CursorUtil.getColumnIndexOrThrow(_cursor, "scheduledDate");
          final int _cursorIndexOfScheduledTime = CursorUtil.getColumnIndexOrThrow(_cursor, "scheduledTime");
          final int _cursorIndexOfDuration = CursorUtil.getColumnIndexOrThrow(_cursor, "duration");
          final int _cursorIndexOfAmount = CursorUtil.getColumnIndexOrThrow(_cursor, "amount");
          final int _cursorIndexOfStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "status");
          final int _cursorIndexOfDescription = CursorUtil.getColumnIndexOrThrow(_cursor, "description");
          final int _cursorIndexOfSpecialInstructions = CursorUtil.getColumnIndexOrThrow(_cursor, "specialInstructions");
          final int _cursorIndexOfPaymentStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "paymentStatus");
          final int _cursorIndexOfRating = CursorUtil.getColumnIndexOrThrow(_cursor, "rating");
          final int _cursorIndexOfFeedback = CursorUtil.getColumnIndexOrThrow(_cursor, "feedback");
          final int _cursorIndexOfCompletedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "completedAt");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
          final ServiceRequest _result;
          if (_cursor.moveToFirst()) {
            final String _tmpRequestId;
            _tmpRequestId = _cursor.getString(_cursorIndexOfRequestId);
            final String _tmpWorkerId;
            _tmpWorkerId = _cursor.getString(_cursorIndexOfWorkerId);
            final String _tmpResidentId;
            _tmpResidentId = _cursor.getString(_cursorIndexOfResidentId);
            final String _tmpFlatNo;
            _tmpFlatNo = _cursor.getString(_cursorIndexOfFlatNo);
            final String _tmpTower;
            _tmpTower = _cursor.getString(_cursorIndexOfTower);
            final WorkerSkill _tmpServiceType;
            _tmpServiceType = __WorkerSkill_stringToEnum(_cursor.getString(_cursorIndexOfServiceType));
            final ServiceType _tmpRequestType;
            _tmpRequestType = __ServiceType_stringToEnum(_cursor.getString(_cursorIndexOfRequestType));
            final long _tmpScheduledDate;
            _tmpScheduledDate = _cursor.getLong(_cursorIndexOfScheduledDate);
            final String _tmpScheduledTime;
            _tmpScheduledTime = _cursor.getString(_cursorIndexOfScheduledTime);
            final int _tmpDuration;
            _tmpDuration = _cursor.getInt(_cursorIndexOfDuration);
            final double _tmpAmount;
            _tmpAmount = _cursor.getDouble(_cursorIndexOfAmount);
            final ServiceStatus _tmpStatus;
            _tmpStatus = __ServiceStatus_stringToEnum(_cursor.getString(_cursorIndexOfStatus));
            final String _tmpDescription;
            _tmpDescription = _cursor.getString(_cursorIndexOfDescription);
            final String _tmpSpecialInstructions;
            _tmpSpecialInstructions = _cursor.getString(_cursorIndexOfSpecialInstructions);
            final PaymentStatus _tmpPaymentStatus;
            _tmpPaymentStatus = __PaymentStatus_stringToEnum(_cursor.getString(_cursorIndexOfPaymentStatus));
            final Float _tmpRating;
            if (_cursor.isNull(_cursorIndexOfRating)) {
              _tmpRating = null;
            } else {
              _tmpRating = _cursor.getFloat(_cursorIndexOfRating);
            }
            final String _tmpFeedback;
            _tmpFeedback = _cursor.getString(_cursorIndexOfFeedback);
            final Long _tmpCompletedAt;
            if (_cursor.isNull(_cursorIndexOfCompletedAt)) {
              _tmpCompletedAt = null;
            } else {
              _tmpCompletedAt = _cursor.getLong(_cursorIndexOfCompletedAt);
            }
            final long _tmpCreatedAt;
            _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
            _result = new ServiceRequest(_tmpRequestId,_tmpWorkerId,_tmpResidentId,_tmpFlatNo,_tmpTower,_tmpServiceType,_tmpRequestType,_tmpScheduledDate,_tmpScheduledTime,_tmpDuration,_tmpAmount,_tmpStatus,_tmpDescription,_tmpSpecialInstructions,_tmpPaymentStatus,_tmpRating,_tmpFeedback,_tmpCompletedAt,_tmpCreatedAt);
          } else {
            _result = null;
          }
          return _result;
        } finally {
          _cursor.close();
          _statement.release();
        }
      }
    }, $completion);
  }

  @Override
  public Flow<List<ServiceRequest>> getServiceRequestsByFlat(final String flatNo,
      final String tower) {
    final String _sql = "SELECT * FROM service_requests WHERE flatNo = ? AND tower = ? ORDER BY createdAt DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 2);
    int _argIndex = 1;
    _statement.bindString(_argIndex, flatNo);
    _argIndex = 2;
    _statement.bindString(_argIndex, tower);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"service_requests"}, new Callable<List<ServiceRequest>>() {
      @Override
      @NonNull
      public List<ServiceRequest> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfRequestId = CursorUtil.getColumnIndexOrThrow(_cursor, "requestId");
          final int _cursorIndexOfWorkerId = CursorUtil.getColumnIndexOrThrow(_cursor, "workerId");
          final int _cursorIndexOfResidentId = CursorUtil.getColumnIndexOrThrow(_cursor, "residentId");
          final int _cursorIndexOfFlatNo = CursorUtil.getColumnIndexOrThrow(_cursor, "flatNo");
          final int _cursorIndexOfTower = CursorUtil.getColumnIndexOrThrow(_cursor, "tower");
          final int _cursorIndexOfServiceType = CursorUtil.getColumnIndexOrThrow(_cursor, "serviceType");
          final int _cursorIndexOfRequestType = CursorUtil.getColumnIndexOrThrow(_cursor, "requestType");
          final int _cursorIndexOfScheduledDate = CursorUtil.getColumnIndexOrThrow(_cursor, "scheduledDate");
          final int _cursorIndexOfScheduledTime = CursorUtil.getColumnIndexOrThrow(_cursor, "scheduledTime");
          final int _cursorIndexOfDuration = CursorUtil.getColumnIndexOrThrow(_cursor, "duration");
          final int _cursorIndexOfAmount = CursorUtil.getColumnIndexOrThrow(_cursor, "amount");
          final int _cursorIndexOfStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "status");
          final int _cursorIndexOfDescription = CursorUtil.getColumnIndexOrThrow(_cursor, "description");
          final int _cursorIndexOfSpecialInstructions = CursorUtil.getColumnIndexOrThrow(_cursor, "specialInstructions");
          final int _cursorIndexOfPaymentStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "paymentStatus");
          final int _cursorIndexOfRating = CursorUtil.getColumnIndexOrThrow(_cursor, "rating");
          final int _cursorIndexOfFeedback = CursorUtil.getColumnIndexOrThrow(_cursor, "feedback");
          final int _cursorIndexOfCompletedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "completedAt");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
          final List<ServiceRequest> _result = new ArrayList<ServiceRequest>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final ServiceRequest _item;
            final String _tmpRequestId;
            _tmpRequestId = _cursor.getString(_cursorIndexOfRequestId);
            final String _tmpWorkerId;
            _tmpWorkerId = _cursor.getString(_cursorIndexOfWorkerId);
            final String _tmpResidentId;
            _tmpResidentId = _cursor.getString(_cursorIndexOfResidentId);
            final String _tmpFlatNo;
            _tmpFlatNo = _cursor.getString(_cursorIndexOfFlatNo);
            final String _tmpTower;
            _tmpTower = _cursor.getString(_cursorIndexOfTower);
            final WorkerSkill _tmpServiceType;
            _tmpServiceType = __WorkerSkill_stringToEnum(_cursor.getString(_cursorIndexOfServiceType));
            final ServiceType _tmpRequestType;
            _tmpRequestType = __ServiceType_stringToEnum(_cursor.getString(_cursorIndexOfRequestType));
            final long _tmpScheduledDate;
            _tmpScheduledDate = _cursor.getLong(_cursorIndexOfScheduledDate);
            final String _tmpScheduledTime;
            _tmpScheduledTime = _cursor.getString(_cursorIndexOfScheduledTime);
            final int _tmpDuration;
            _tmpDuration = _cursor.getInt(_cursorIndexOfDuration);
            final double _tmpAmount;
            _tmpAmount = _cursor.getDouble(_cursorIndexOfAmount);
            final ServiceStatus _tmpStatus;
            _tmpStatus = __ServiceStatus_stringToEnum(_cursor.getString(_cursorIndexOfStatus));
            final String _tmpDescription;
            _tmpDescription = _cursor.getString(_cursorIndexOfDescription);
            final String _tmpSpecialInstructions;
            _tmpSpecialInstructions = _cursor.getString(_cursorIndexOfSpecialInstructions);
            final PaymentStatus _tmpPaymentStatus;
            _tmpPaymentStatus = __PaymentStatus_stringToEnum(_cursor.getString(_cursorIndexOfPaymentStatus));
            final Float _tmpRating;
            if (_cursor.isNull(_cursorIndexOfRating)) {
              _tmpRating = null;
            } else {
              _tmpRating = _cursor.getFloat(_cursorIndexOfRating);
            }
            final String _tmpFeedback;
            _tmpFeedback = _cursor.getString(_cursorIndexOfFeedback);
            final Long _tmpCompletedAt;
            if (_cursor.isNull(_cursorIndexOfCompletedAt)) {
              _tmpCompletedAt = null;
            } else {
              _tmpCompletedAt = _cursor.getLong(_cursorIndexOfCompletedAt);
            }
            final long _tmpCreatedAt;
            _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
            _item = new ServiceRequest(_tmpRequestId,_tmpWorkerId,_tmpResidentId,_tmpFlatNo,_tmpTower,_tmpServiceType,_tmpRequestType,_tmpScheduledDate,_tmpScheduledTime,_tmpDuration,_tmpAmount,_tmpStatus,_tmpDescription,_tmpSpecialInstructions,_tmpPaymentStatus,_tmpRating,_tmpFeedback,_tmpCompletedAt,_tmpCreatedAt);
            _result.add(_item);
          }
          return _result;
        } finally {
          _cursor.close();
        }
      }

      @Override
      protected void finalize() {
        _statement.release();
      }
    });
  }

  @NonNull
  public static List<Class<?>> getRequiredConverters() {
    return Collections.emptyList();
  }

  private String __WorkerSkill_enumToString(@NonNull final WorkerSkill _value) {
    switch (_value) {
      case CLEANING: return "CLEANING";
      case COOKING: return "COOKING";
      case DRIVING: return "DRIVING";
      case BABYSITTING: return "BABYSITTING";
      case ELDER_CARE: return "ELDER_CARE";
      case PLUMBING: return "PLUMBING";
      case ELECTRICAL: return "ELECTRICAL";
      case CARPENTRY: return "CARPENTRY";
      case PAINTING: return "PAINTING";
      case GARDENING: return "GARDENING";
      case SECURITY: return "SECURITY";
      case LIFT_TECHNICIAN: return "LIFT_TECHNICIAN";
      case OTHER: return "OTHER";
      default: throw new IllegalArgumentException("Can't convert enum to string, unknown enum value: " + _value);
    }
  }

  private String __ServiceType_enumToString(@NonNull final ServiceType _value) {
    switch (_value) {
      case ONE_TIME: return "ONE_TIME";
      case REGULAR_DAILY: return "REGULAR_DAILY";
      case REGULAR_WEEKLY: return "REGULAR_WEEKLY";
      case REGULAR_MONTHLY: return "REGULAR_MONTHLY";
      case EMERGENCY: return "EMERGENCY";
      default: throw new IllegalArgumentException("Can't convert enum to string, unknown enum value: " + _value);
    }
  }

  private String __ServiceStatus_enumToString(@NonNull final ServiceStatus _value) {
    switch (_value) {
      case PENDING: return "PENDING";
      case ACCEPTED: return "ACCEPTED";
      case IN_PROGRESS: return "IN_PROGRESS";
      case COMPLETED: return "COMPLETED";
      case CANCELLED: return "CANCELLED";
      case REJECTED: return "REJECTED";
      default: throw new IllegalArgumentException("Can't convert enum to string, unknown enum value: " + _value);
    }
  }

  private String __PaymentStatus_enumToString(@NonNull final PaymentStatus _value) {
    switch (_value) {
      case PENDING: return "PENDING";
      case PAID: return "PAID";
      case OVERDUE: return "OVERDUE";
      case CANCELLED: return "CANCELLED";
      case REFUNDED: return "REFUNDED";
      default: throw new IllegalArgumentException("Can't convert enum to string, unknown enum value: " + _value);
    }
  }

  private WorkerSkill __WorkerSkill_stringToEnum(@NonNull final String _value) {
    switch (_value) {
      case "CLEANING": return WorkerSkill.CLEANING;
      case "COOKING": return WorkerSkill.COOKING;
      case "DRIVING": return WorkerSkill.DRIVING;
      case "BABYSITTING": return WorkerSkill.BABYSITTING;
      case "ELDER_CARE": return WorkerSkill.ELDER_CARE;
      case "PLUMBING": return WorkerSkill.PLUMBING;
      case "ELECTRICAL": return WorkerSkill.ELECTRICAL;
      case "CARPENTRY": return WorkerSkill.CARPENTRY;
      case "PAINTING": return WorkerSkill.PAINTING;
      case "GARDENING": return WorkerSkill.GARDENING;
      case "SECURITY": return WorkerSkill.SECURITY;
      case "LIFT_TECHNICIAN": return WorkerSkill.LIFT_TECHNICIAN;
      case "OTHER": return WorkerSkill.OTHER;
      default: throw new IllegalArgumentException("Can't convert value to enum, unknown value: " + _value);
    }
  }

  private ServiceType __ServiceType_stringToEnum(@NonNull final String _value) {
    switch (_value) {
      case "ONE_TIME": return ServiceType.ONE_TIME;
      case "REGULAR_DAILY": return ServiceType.REGULAR_DAILY;
      case "REGULAR_WEEKLY": return ServiceType.REGULAR_WEEKLY;
      case "REGULAR_MONTHLY": return ServiceType.REGULAR_MONTHLY;
      case "EMERGENCY": return ServiceType.EMERGENCY;
      default: throw new IllegalArgumentException("Can't convert value to enum, unknown value: " + _value);
    }
  }

  private ServiceStatus __ServiceStatus_stringToEnum(@NonNull final String _value) {
    switch (_value) {
      case "PENDING": return ServiceStatus.PENDING;
      case "ACCEPTED": return ServiceStatus.ACCEPTED;
      case "IN_PROGRESS": return ServiceStatus.IN_PROGRESS;
      case "COMPLETED": return ServiceStatus.COMPLETED;
      case "CANCELLED": return ServiceStatus.CANCELLED;
      case "REJECTED": return ServiceStatus.REJECTED;
      default: throw new IllegalArgumentException("Can't convert value to enum, unknown value: " + _value);
    }
  }

  private PaymentStatus __PaymentStatus_stringToEnum(@NonNull final String _value) {
    switch (_value) {
      case "PENDING": return PaymentStatus.PENDING;
      case "PAID": return PaymentStatus.PAID;
      case "OVERDUE": return PaymentStatus.OVERDUE;
      case "CANCELLED": return PaymentStatus.CANCELLED;
      case "REFUNDED": return PaymentStatus.REFUNDED;
      default: throw new IllegalArgumentException("Can't convert value to enum, unknown value: " + _value);
    }
  }
}
