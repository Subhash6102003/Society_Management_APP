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
import com.societyapp.data.models.VisitorLog;
import com.societyapp.data.models.VisitorPurpose;
import com.societyapp.data.models.VisitorStatus;
import java.lang.Class;
import java.lang.Exception;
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
public final class VisitorDao_Impl implements VisitorDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<VisitorLog> __insertionAdapterOfVisitorLog;

  private final EntityDeletionOrUpdateAdapter<VisitorLog> __deletionAdapterOfVisitorLog;

  private final EntityDeletionOrUpdateAdapter<VisitorLog> __updateAdapterOfVisitorLog;

  private final SharedSQLiteStatement __preparedStmtOfUpdateVisitorStatus;

  private final SharedSQLiteStatement __preparedStmtOfMarkVisitorExit;

  private final SharedSQLiteStatement __preparedStmtOfClearAllVisitorLogs;

  public VisitorDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfVisitorLog = new EntityInsertionAdapter<VisitorLog>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `visitor_logs` (`visitorId`,`visitorName`,`phoneNumber`,`photoUrl`,`flatNo`,`tower`,`purpose`,`entryTime`,`exitTime`,`approvedBy`,`approvedAt`,`status`,`guardId`,`vehicleNumber`,`idProofUrl`,`remarks`,`isFrequentVisitor`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final VisitorLog entity) {
        statement.bindString(1, entity.getVisitorId());
        statement.bindString(2, entity.getVisitorName());
        statement.bindString(3, entity.getPhoneNumber());
        statement.bindString(4, entity.getPhotoUrl());
        statement.bindString(5, entity.getFlatNo());
        statement.bindString(6, entity.getTower());
        statement.bindString(7, __VisitorPurpose_enumToString(entity.getPurpose()));
        statement.bindLong(8, entity.getEntryTime());
        if (entity.getExitTime() == null) {
          statement.bindNull(9);
        } else {
          statement.bindLong(9, entity.getExitTime());
        }
        statement.bindString(10, entity.getApprovedBy());
        if (entity.getApprovedAt() == null) {
          statement.bindNull(11);
        } else {
          statement.bindLong(11, entity.getApprovedAt());
        }
        statement.bindString(12, __VisitorStatus_enumToString(entity.getStatus()));
        statement.bindString(13, entity.getGuardId());
        statement.bindString(14, entity.getVehicleNumber());
        statement.bindString(15, entity.getIdProofUrl());
        statement.bindString(16, entity.getRemarks());
        final int _tmp = entity.isFrequentVisitor() ? 1 : 0;
        statement.bindLong(17, _tmp);
      }
    };
    this.__deletionAdapterOfVisitorLog = new EntityDeletionOrUpdateAdapter<VisitorLog>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "DELETE FROM `visitor_logs` WHERE `visitorId` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final VisitorLog entity) {
        statement.bindString(1, entity.getVisitorId());
      }
    };
    this.__updateAdapterOfVisitorLog = new EntityDeletionOrUpdateAdapter<VisitorLog>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "UPDATE OR ABORT `visitor_logs` SET `visitorId` = ?,`visitorName` = ?,`phoneNumber` = ?,`photoUrl` = ?,`flatNo` = ?,`tower` = ?,`purpose` = ?,`entryTime` = ?,`exitTime` = ?,`approvedBy` = ?,`approvedAt` = ?,`status` = ?,`guardId` = ?,`vehicleNumber` = ?,`idProofUrl` = ?,`remarks` = ?,`isFrequentVisitor` = ? WHERE `visitorId` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final VisitorLog entity) {
        statement.bindString(1, entity.getVisitorId());
        statement.bindString(2, entity.getVisitorName());
        statement.bindString(3, entity.getPhoneNumber());
        statement.bindString(4, entity.getPhotoUrl());
        statement.bindString(5, entity.getFlatNo());
        statement.bindString(6, entity.getTower());
        statement.bindString(7, __VisitorPurpose_enumToString(entity.getPurpose()));
        statement.bindLong(8, entity.getEntryTime());
        if (entity.getExitTime() == null) {
          statement.bindNull(9);
        } else {
          statement.bindLong(9, entity.getExitTime());
        }
        statement.bindString(10, entity.getApprovedBy());
        if (entity.getApprovedAt() == null) {
          statement.bindNull(11);
        } else {
          statement.bindLong(11, entity.getApprovedAt());
        }
        statement.bindString(12, __VisitorStatus_enumToString(entity.getStatus()));
        statement.bindString(13, entity.getGuardId());
        statement.bindString(14, entity.getVehicleNumber());
        statement.bindString(15, entity.getIdProofUrl());
        statement.bindString(16, entity.getRemarks());
        final int _tmp = entity.isFrequentVisitor() ? 1 : 0;
        statement.bindLong(17, _tmp);
        statement.bindString(18, entity.getVisitorId());
      }
    };
    this.__preparedStmtOfUpdateVisitorStatus = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "UPDATE visitor_logs SET status = ?, approvedBy = ?, approvedAt = ? WHERE visitorId = ?";
        return _query;
      }
    };
    this.__preparedStmtOfMarkVisitorExit = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "UPDATE visitor_logs SET exitTime = ? WHERE visitorId = ?";
        return _query;
      }
    };
    this.__preparedStmtOfClearAllVisitorLogs = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "DELETE FROM visitor_logs";
        return _query;
      }
    };
  }

  @Override
  public Object insertVisitorLog(final VisitorLog visitorLog,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __insertionAdapterOfVisitorLog.insert(visitorLog);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object deleteVisitorLog(final VisitorLog visitorLog,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __deletionAdapterOfVisitorLog.handle(visitorLog);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object updateVisitorLog(final VisitorLog visitorLog,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __updateAdapterOfVisitorLog.handle(visitorLog);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object updateVisitorStatus(final String visitorId, final VisitorStatus status,
      final String approvedBy, final long approvedAt,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfUpdateVisitorStatus.acquire();
        int _argIndex = 1;
        _stmt.bindString(_argIndex, __VisitorStatus_enumToString(status));
        _argIndex = 2;
        _stmt.bindString(_argIndex, approvedBy);
        _argIndex = 3;
        _stmt.bindLong(_argIndex, approvedAt);
        _argIndex = 4;
        _stmt.bindString(_argIndex, visitorId);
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
          __preparedStmtOfUpdateVisitorStatus.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Object markVisitorExit(final String visitorId, final long exitTime,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfMarkVisitorExit.acquire();
        int _argIndex = 1;
        _stmt.bindLong(_argIndex, exitTime);
        _argIndex = 2;
        _stmt.bindString(_argIndex, visitorId);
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
          __preparedStmtOfMarkVisitorExit.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Object clearAllVisitorLogs(final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfClearAllVisitorLogs.acquire();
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
          __preparedStmtOfClearAllVisitorLogs.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Flow<List<VisitorLog>> getAllVisitorLogs() {
    final String _sql = "SELECT * FROM visitor_logs ORDER BY entryTime DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"visitor_logs"}, new Callable<List<VisitorLog>>() {
      @Override
      @NonNull
      public List<VisitorLog> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfVisitorId = CursorUtil.getColumnIndexOrThrow(_cursor, "visitorId");
          final int _cursorIndexOfVisitorName = CursorUtil.getColumnIndexOrThrow(_cursor, "visitorName");
          final int _cursorIndexOfPhoneNumber = CursorUtil.getColumnIndexOrThrow(_cursor, "phoneNumber");
          final int _cursorIndexOfPhotoUrl = CursorUtil.getColumnIndexOrThrow(_cursor, "photoUrl");
          final int _cursorIndexOfFlatNo = CursorUtil.getColumnIndexOrThrow(_cursor, "flatNo");
          final int _cursorIndexOfTower = CursorUtil.getColumnIndexOrThrow(_cursor, "tower");
          final int _cursorIndexOfPurpose = CursorUtil.getColumnIndexOrThrow(_cursor, "purpose");
          final int _cursorIndexOfEntryTime = CursorUtil.getColumnIndexOrThrow(_cursor, "entryTime");
          final int _cursorIndexOfExitTime = CursorUtil.getColumnIndexOrThrow(_cursor, "exitTime");
          final int _cursorIndexOfApprovedBy = CursorUtil.getColumnIndexOrThrow(_cursor, "approvedBy");
          final int _cursorIndexOfApprovedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "approvedAt");
          final int _cursorIndexOfStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "status");
          final int _cursorIndexOfGuardId = CursorUtil.getColumnIndexOrThrow(_cursor, "guardId");
          final int _cursorIndexOfVehicleNumber = CursorUtil.getColumnIndexOrThrow(_cursor, "vehicleNumber");
          final int _cursorIndexOfIdProofUrl = CursorUtil.getColumnIndexOrThrow(_cursor, "idProofUrl");
          final int _cursorIndexOfRemarks = CursorUtil.getColumnIndexOrThrow(_cursor, "remarks");
          final int _cursorIndexOfIsFrequentVisitor = CursorUtil.getColumnIndexOrThrow(_cursor, "isFrequentVisitor");
          final List<VisitorLog> _result = new ArrayList<VisitorLog>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final VisitorLog _item;
            final String _tmpVisitorId;
            _tmpVisitorId = _cursor.getString(_cursorIndexOfVisitorId);
            final String _tmpVisitorName;
            _tmpVisitorName = _cursor.getString(_cursorIndexOfVisitorName);
            final String _tmpPhoneNumber;
            _tmpPhoneNumber = _cursor.getString(_cursorIndexOfPhoneNumber);
            final String _tmpPhotoUrl;
            _tmpPhotoUrl = _cursor.getString(_cursorIndexOfPhotoUrl);
            final String _tmpFlatNo;
            _tmpFlatNo = _cursor.getString(_cursorIndexOfFlatNo);
            final String _tmpTower;
            _tmpTower = _cursor.getString(_cursorIndexOfTower);
            final VisitorPurpose _tmpPurpose;
            _tmpPurpose = __VisitorPurpose_stringToEnum(_cursor.getString(_cursorIndexOfPurpose));
            final long _tmpEntryTime;
            _tmpEntryTime = _cursor.getLong(_cursorIndexOfEntryTime);
            final Long _tmpExitTime;
            if (_cursor.isNull(_cursorIndexOfExitTime)) {
              _tmpExitTime = null;
            } else {
              _tmpExitTime = _cursor.getLong(_cursorIndexOfExitTime);
            }
            final String _tmpApprovedBy;
            _tmpApprovedBy = _cursor.getString(_cursorIndexOfApprovedBy);
            final Long _tmpApprovedAt;
            if (_cursor.isNull(_cursorIndexOfApprovedAt)) {
              _tmpApprovedAt = null;
            } else {
              _tmpApprovedAt = _cursor.getLong(_cursorIndexOfApprovedAt);
            }
            final VisitorStatus _tmpStatus;
            _tmpStatus = __VisitorStatus_stringToEnum(_cursor.getString(_cursorIndexOfStatus));
            final String _tmpGuardId;
            _tmpGuardId = _cursor.getString(_cursorIndexOfGuardId);
            final String _tmpVehicleNumber;
            _tmpVehicleNumber = _cursor.getString(_cursorIndexOfVehicleNumber);
            final String _tmpIdProofUrl;
            _tmpIdProofUrl = _cursor.getString(_cursorIndexOfIdProofUrl);
            final String _tmpRemarks;
            _tmpRemarks = _cursor.getString(_cursorIndexOfRemarks);
            final boolean _tmpIsFrequentVisitor;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfIsFrequentVisitor);
            _tmpIsFrequentVisitor = _tmp != 0;
            _item = new VisitorLog(_tmpVisitorId,_tmpVisitorName,_tmpPhoneNumber,_tmpPhotoUrl,_tmpFlatNo,_tmpTower,_tmpPurpose,_tmpEntryTime,_tmpExitTime,_tmpApprovedBy,_tmpApprovedAt,_tmpStatus,_tmpGuardId,_tmpVehicleNumber,_tmpIdProofUrl,_tmpRemarks,_tmpIsFrequentVisitor);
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
  public Flow<List<VisitorLog>> getVisitorLogsByFlat(final String flatNo, final String tower) {
    final String _sql = "SELECT * FROM visitor_logs WHERE flatNo = ? AND tower = ? ORDER BY entryTime DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 2);
    int _argIndex = 1;
    _statement.bindString(_argIndex, flatNo);
    _argIndex = 2;
    _statement.bindString(_argIndex, tower);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"visitor_logs"}, new Callable<List<VisitorLog>>() {
      @Override
      @NonNull
      public List<VisitorLog> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfVisitorId = CursorUtil.getColumnIndexOrThrow(_cursor, "visitorId");
          final int _cursorIndexOfVisitorName = CursorUtil.getColumnIndexOrThrow(_cursor, "visitorName");
          final int _cursorIndexOfPhoneNumber = CursorUtil.getColumnIndexOrThrow(_cursor, "phoneNumber");
          final int _cursorIndexOfPhotoUrl = CursorUtil.getColumnIndexOrThrow(_cursor, "photoUrl");
          final int _cursorIndexOfFlatNo = CursorUtil.getColumnIndexOrThrow(_cursor, "flatNo");
          final int _cursorIndexOfTower = CursorUtil.getColumnIndexOrThrow(_cursor, "tower");
          final int _cursorIndexOfPurpose = CursorUtil.getColumnIndexOrThrow(_cursor, "purpose");
          final int _cursorIndexOfEntryTime = CursorUtil.getColumnIndexOrThrow(_cursor, "entryTime");
          final int _cursorIndexOfExitTime = CursorUtil.getColumnIndexOrThrow(_cursor, "exitTime");
          final int _cursorIndexOfApprovedBy = CursorUtil.getColumnIndexOrThrow(_cursor, "approvedBy");
          final int _cursorIndexOfApprovedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "approvedAt");
          final int _cursorIndexOfStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "status");
          final int _cursorIndexOfGuardId = CursorUtil.getColumnIndexOrThrow(_cursor, "guardId");
          final int _cursorIndexOfVehicleNumber = CursorUtil.getColumnIndexOrThrow(_cursor, "vehicleNumber");
          final int _cursorIndexOfIdProofUrl = CursorUtil.getColumnIndexOrThrow(_cursor, "idProofUrl");
          final int _cursorIndexOfRemarks = CursorUtil.getColumnIndexOrThrow(_cursor, "remarks");
          final int _cursorIndexOfIsFrequentVisitor = CursorUtil.getColumnIndexOrThrow(_cursor, "isFrequentVisitor");
          final List<VisitorLog> _result = new ArrayList<VisitorLog>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final VisitorLog _item;
            final String _tmpVisitorId;
            _tmpVisitorId = _cursor.getString(_cursorIndexOfVisitorId);
            final String _tmpVisitorName;
            _tmpVisitorName = _cursor.getString(_cursorIndexOfVisitorName);
            final String _tmpPhoneNumber;
            _tmpPhoneNumber = _cursor.getString(_cursorIndexOfPhoneNumber);
            final String _tmpPhotoUrl;
            _tmpPhotoUrl = _cursor.getString(_cursorIndexOfPhotoUrl);
            final String _tmpFlatNo;
            _tmpFlatNo = _cursor.getString(_cursorIndexOfFlatNo);
            final String _tmpTower;
            _tmpTower = _cursor.getString(_cursorIndexOfTower);
            final VisitorPurpose _tmpPurpose;
            _tmpPurpose = __VisitorPurpose_stringToEnum(_cursor.getString(_cursorIndexOfPurpose));
            final long _tmpEntryTime;
            _tmpEntryTime = _cursor.getLong(_cursorIndexOfEntryTime);
            final Long _tmpExitTime;
            if (_cursor.isNull(_cursorIndexOfExitTime)) {
              _tmpExitTime = null;
            } else {
              _tmpExitTime = _cursor.getLong(_cursorIndexOfExitTime);
            }
            final String _tmpApprovedBy;
            _tmpApprovedBy = _cursor.getString(_cursorIndexOfApprovedBy);
            final Long _tmpApprovedAt;
            if (_cursor.isNull(_cursorIndexOfApprovedAt)) {
              _tmpApprovedAt = null;
            } else {
              _tmpApprovedAt = _cursor.getLong(_cursorIndexOfApprovedAt);
            }
            final VisitorStatus _tmpStatus;
            _tmpStatus = __VisitorStatus_stringToEnum(_cursor.getString(_cursorIndexOfStatus));
            final String _tmpGuardId;
            _tmpGuardId = _cursor.getString(_cursorIndexOfGuardId);
            final String _tmpVehicleNumber;
            _tmpVehicleNumber = _cursor.getString(_cursorIndexOfVehicleNumber);
            final String _tmpIdProofUrl;
            _tmpIdProofUrl = _cursor.getString(_cursorIndexOfIdProofUrl);
            final String _tmpRemarks;
            _tmpRemarks = _cursor.getString(_cursorIndexOfRemarks);
            final boolean _tmpIsFrequentVisitor;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfIsFrequentVisitor);
            _tmpIsFrequentVisitor = _tmp != 0;
            _item = new VisitorLog(_tmpVisitorId,_tmpVisitorName,_tmpPhoneNumber,_tmpPhotoUrl,_tmpFlatNo,_tmpTower,_tmpPurpose,_tmpEntryTime,_tmpExitTime,_tmpApprovedBy,_tmpApprovedAt,_tmpStatus,_tmpGuardId,_tmpVehicleNumber,_tmpIdProofUrl,_tmpRemarks,_tmpIsFrequentVisitor);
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
  public Flow<List<VisitorLog>> getVisitorLogsByStatus(final VisitorStatus status) {
    final String _sql = "SELECT * FROM visitor_logs WHERE status = ? ORDER BY entryTime DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindString(_argIndex, __VisitorStatus_enumToString(status));
    return CoroutinesRoom.createFlow(__db, false, new String[] {"visitor_logs"}, new Callable<List<VisitorLog>>() {
      @Override
      @NonNull
      public List<VisitorLog> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfVisitorId = CursorUtil.getColumnIndexOrThrow(_cursor, "visitorId");
          final int _cursorIndexOfVisitorName = CursorUtil.getColumnIndexOrThrow(_cursor, "visitorName");
          final int _cursorIndexOfPhoneNumber = CursorUtil.getColumnIndexOrThrow(_cursor, "phoneNumber");
          final int _cursorIndexOfPhotoUrl = CursorUtil.getColumnIndexOrThrow(_cursor, "photoUrl");
          final int _cursorIndexOfFlatNo = CursorUtil.getColumnIndexOrThrow(_cursor, "flatNo");
          final int _cursorIndexOfTower = CursorUtil.getColumnIndexOrThrow(_cursor, "tower");
          final int _cursorIndexOfPurpose = CursorUtil.getColumnIndexOrThrow(_cursor, "purpose");
          final int _cursorIndexOfEntryTime = CursorUtil.getColumnIndexOrThrow(_cursor, "entryTime");
          final int _cursorIndexOfExitTime = CursorUtil.getColumnIndexOrThrow(_cursor, "exitTime");
          final int _cursorIndexOfApprovedBy = CursorUtil.getColumnIndexOrThrow(_cursor, "approvedBy");
          final int _cursorIndexOfApprovedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "approvedAt");
          final int _cursorIndexOfStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "status");
          final int _cursorIndexOfGuardId = CursorUtil.getColumnIndexOrThrow(_cursor, "guardId");
          final int _cursorIndexOfVehicleNumber = CursorUtil.getColumnIndexOrThrow(_cursor, "vehicleNumber");
          final int _cursorIndexOfIdProofUrl = CursorUtil.getColumnIndexOrThrow(_cursor, "idProofUrl");
          final int _cursorIndexOfRemarks = CursorUtil.getColumnIndexOrThrow(_cursor, "remarks");
          final int _cursorIndexOfIsFrequentVisitor = CursorUtil.getColumnIndexOrThrow(_cursor, "isFrequentVisitor");
          final List<VisitorLog> _result = new ArrayList<VisitorLog>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final VisitorLog _item;
            final String _tmpVisitorId;
            _tmpVisitorId = _cursor.getString(_cursorIndexOfVisitorId);
            final String _tmpVisitorName;
            _tmpVisitorName = _cursor.getString(_cursorIndexOfVisitorName);
            final String _tmpPhoneNumber;
            _tmpPhoneNumber = _cursor.getString(_cursorIndexOfPhoneNumber);
            final String _tmpPhotoUrl;
            _tmpPhotoUrl = _cursor.getString(_cursorIndexOfPhotoUrl);
            final String _tmpFlatNo;
            _tmpFlatNo = _cursor.getString(_cursorIndexOfFlatNo);
            final String _tmpTower;
            _tmpTower = _cursor.getString(_cursorIndexOfTower);
            final VisitorPurpose _tmpPurpose;
            _tmpPurpose = __VisitorPurpose_stringToEnum(_cursor.getString(_cursorIndexOfPurpose));
            final long _tmpEntryTime;
            _tmpEntryTime = _cursor.getLong(_cursorIndexOfEntryTime);
            final Long _tmpExitTime;
            if (_cursor.isNull(_cursorIndexOfExitTime)) {
              _tmpExitTime = null;
            } else {
              _tmpExitTime = _cursor.getLong(_cursorIndexOfExitTime);
            }
            final String _tmpApprovedBy;
            _tmpApprovedBy = _cursor.getString(_cursorIndexOfApprovedBy);
            final Long _tmpApprovedAt;
            if (_cursor.isNull(_cursorIndexOfApprovedAt)) {
              _tmpApprovedAt = null;
            } else {
              _tmpApprovedAt = _cursor.getLong(_cursorIndexOfApprovedAt);
            }
            final VisitorStatus _tmpStatus;
            _tmpStatus = __VisitorStatus_stringToEnum(_cursor.getString(_cursorIndexOfStatus));
            final String _tmpGuardId;
            _tmpGuardId = _cursor.getString(_cursorIndexOfGuardId);
            final String _tmpVehicleNumber;
            _tmpVehicleNumber = _cursor.getString(_cursorIndexOfVehicleNumber);
            final String _tmpIdProofUrl;
            _tmpIdProofUrl = _cursor.getString(_cursorIndexOfIdProofUrl);
            final String _tmpRemarks;
            _tmpRemarks = _cursor.getString(_cursorIndexOfRemarks);
            final boolean _tmpIsFrequentVisitor;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfIsFrequentVisitor);
            _tmpIsFrequentVisitor = _tmp != 0;
            _item = new VisitorLog(_tmpVisitorId,_tmpVisitorName,_tmpPhoneNumber,_tmpPhotoUrl,_tmpFlatNo,_tmpTower,_tmpPurpose,_tmpEntryTime,_tmpExitTime,_tmpApprovedBy,_tmpApprovedAt,_tmpStatus,_tmpGuardId,_tmpVehicleNumber,_tmpIdProofUrl,_tmpRemarks,_tmpIsFrequentVisitor);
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
  public Flow<List<VisitorLog>> getVisitorLogsByGuard(final String guardId) {
    final String _sql = "SELECT * FROM visitor_logs WHERE guardId = ? ORDER BY entryTime DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindString(_argIndex, guardId);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"visitor_logs"}, new Callable<List<VisitorLog>>() {
      @Override
      @NonNull
      public List<VisitorLog> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfVisitorId = CursorUtil.getColumnIndexOrThrow(_cursor, "visitorId");
          final int _cursorIndexOfVisitorName = CursorUtil.getColumnIndexOrThrow(_cursor, "visitorName");
          final int _cursorIndexOfPhoneNumber = CursorUtil.getColumnIndexOrThrow(_cursor, "phoneNumber");
          final int _cursorIndexOfPhotoUrl = CursorUtil.getColumnIndexOrThrow(_cursor, "photoUrl");
          final int _cursorIndexOfFlatNo = CursorUtil.getColumnIndexOrThrow(_cursor, "flatNo");
          final int _cursorIndexOfTower = CursorUtil.getColumnIndexOrThrow(_cursor, "tower");
          final int _cursorIndexOfPurpose = CursorUtil.getColumnIndexOrThrow(_cursor, "purpose");
          final int _cursorIndexOfEntryTime = CursorUtil.getColumnIndexOrThrow(_cursor, "entryTime");
          final int _cursorIndexOfExitTime = CursorUtil.getColumnIndexOrThrow(_cursor, "exitTime");
          final int _cursorIndexOfApprovedBy = CursorUtil.getColumnIndexOrThrow(_cursor, "approvedBy");
          final int _cursorIndexOfApprovedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "approvedAt");
          final int _cursorIndexOfStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "status");
          final int _cursorIndexOfGuardId = CursorUtil.getColumnIndexOrThrow(_cursor, "guardId");
          final int _cursorIndexOfVehicleNumber = CursorUtil.getColumnIndexOrThrow(_cursor, "vehicleNumber");
          final int _cursorIndexOfIdProofUrl = CursorUtil.getColumnIndexOrThrow(_cursor, "idProofUrl");
          final int _cursorIndexOfRemarks = CursorUtil.getColumnIndexOrThrow(_cursor, "remarks");
          final int _cursorIndexOfIsFrequentVisitor = CursorUtil.getColumnIndexOrThrow(_cursor, "isFrequentVisitor");
          final List<VisitorLog> _result = new ArrayList<VisitorLog>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final VisitorLog _item;
            final String _tmpVisitorId;
            _tmpVisitorId = _cursor.getString(_cursorIndexOfVisitorId);
            final String _tmpVisitorName;
            _tmpVisitorName = _cursor.getString(_cursorIndexOfVisitorName);
            final String _tmpPhoneNumber;
            _tmpPhoneNumber = _cursor.getString(_cursorIndexOfPhoneNumber);
            final String _tmpPhotoUrl;
            _tmpPhotoUrl = _cursor.getString(_cursorIndexOfPhotoUrl);
            final String _tmpFlatNo;
            _tmpFlatNo = _cursor.getString(_cursorIndexOfFlatNo);
            final String _tmpTower;
            _tmpTower = _cursor.getString(_cursorIndexOfTower);
            final VisitorPurpose _tmpPurpose;
            _tmpPurpose = __VisitorPurpose_stringToEnum(_cursor.getString(_cursorIndexOfPurpose));
            final long _tmpEntryTime;
            _tmpEntryTime = _cursor.getLong(_cursorIndexOfEntryTime);
            final Long _tmpExitTime;
            if (_cursor.isNull(_cursorIndexOfExitTime)) {
              _tmpExitTime = null;
            } else {
              _tmpExitTime = _cursor.getLong(_cursorIndexOfExitTime);
            }
            final String _tmpApprovedBy;
            _tmpApprovedBy = _cursor.getString(_cursorIndexOfApprovedBy);
            final Long _tmpApprovedAt;
            if (_cursor.isNull(_cursorIndexOfApprovedAt)) {
              _tmpApprovedAt = null;
            } else {
              _tmpApprovedAt = _cursor.getLong(_cursorIndexOfApprovedAt);
            }
            final VisitorStatus _tmpStatus;
            _tmpStatus = __VisitorStatus_stringToEnum(_cursor.getString(_cursorIndexOfStatus));
            final String _tmpGuardId;
            _tmpGuardId = _cursor.getString(_cursorIndexOfGuardId);
            final String _tmpVehicleNumber;
            _tmpVehicleNumber = _cursor.getString(_cursorIndexOfVehicleNumber);
            final String _tmpIdProofUrl;
            _tmpIdProofUrl = _cursor.getString(_cursorIndexOfIdProofUrl);
            final String _tmpRemarks;
            _tmpRemarks = _cursor.getString(_cursorIndexOfRemarks);
            final boolean _tmpIsFrequentVisitor;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfIsFrequentVisitor);
            _tmpIsFrequentVisitor = _tmp != 0;
            _item = new VisitorLog(_tmpVisitorId,_tmpVisitorName,_tmpPhoneNumber,_tmpPhotoUrl,_tmpFlatNo,_tmpTower,_tmpPurpose,_tmpEntryTime,_tmpExitTime,_tmpApprovedBy,_tmpApprovedAt,_tmpStatus,_tmpGuardId,_tmpVehicleNumber,_tmpIdProofUrl,_tmpRemarks,_tmpIsFrequentVisitor);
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
  public Object getVisitorLogById(final String visitorId,
      final Continuation<? super VisitorLog> $completion) {
    final String _sql = "SELECT * FROM visitor_logs WHERE visitorId = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindString(_argIndex, visitorId);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<VisitorLog>() {
      @Override
      @Nullable
      public VisitorLog call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfVisitorId = CursorUtil.getColumnIndexOrThrow(_cursor, "visitorId");
          final int _cursorIndexOfVisitorName = CursorUtil.getColumnIndexOrThrow(_cursor, "visitorName");
          final int _cursorIndexOfPhoneNumber = CursorUtil.getColumnIndexOrThrow(_cursor, "phoneNumber");
          final int _cursorIndexOfPhotoUrl = CursorUtil.getColumnIndexOrThrow(_cursor, "photoUrl");
          final int _cursorIndexOfFlatNo = CursorUtil.getColumnIndexOrThrow(_cursor, "flatNo");
          final int _cursorIndexOfTower = CursorUtil.getColumnIndexOrThrow(_cursor, "tower");
          final int _cursorIndexOfPurpose = CursorUtil.getColumnIndexOrThrow(_cursor, "purpose");
          final int _cursorIndexOfEntryTime = CursorUtil.getColumnIndexOrThrow(_cursor, "entryTime");
          final int _cursorIndexOfExitTime = CursorUtil.getColumnIndexOrThrow(_cursor, "exitTime");
          final int _cursorIndexOfApprovedBy = CursorUtil.getColumnIndexOrThrow(_cursor, "approvedBy");
          final int _cursorIndexOfApprovedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "approvedAt");
          final int _cursorIndexOfStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "status");
          final int _cursorIndexOfGuardId = CursorUtil.getColumnIndexOrThrow(_cursor, "guardId");
          final int _cursorIndexOfVehicleNumber = CursorUtil.getColumnIndexOrThrow(_cursor, "vehicleNumber");
          final int _cursorIndexOfIdProofUrl = CursorUtil.getColumnIndexOrThrow(_cursor, "idProofUrl");
          final int _cursorIndexOfRemarks = CursorUtil.getColumnIndexOrThrow(_cursor, "remarks");
          final int _cursorIndexOfIsFrequentVisitor = CursorUtil.getColumnIndexOrThrow(_cursor, "isFrequentVisitor");
          final VisitorLog _result;
          if (_cursor.moveToFirst()) {
            final String _tmpVisitorId;
            _tmpVisitorId = _cursor.getString(_cursorIndexOfVisitorId);
            final String _tmpVisitorName;
            _tmpVisitorName = _cursor.getString(_cursorIndexOfVisitorName);
            final String _tmpPhoneNumber;
            _tmpPhoneNumber = _cursor.getString(_cursorIndexOfPhoneNumber);
            final String _tmpPhotoUrl;
            _tmpPhotoUrl = _cursor.getString(_cursorIndexOfPhotoUrl);
            final String _tmpFlatNo;
            _tmpFlatNo = _cursor.getString(_cursorIndexOfFlatNo);
            final String _tmpTower;
            _tmpTower = _cursor.getString(_cursorIndexOfTower);
            final VisitorPurpose _tmpPurpose;
            _tmpPurpose = __VisitorPurpose_stringToEnum(_cursor.getString(_cursorIndexOfPurpose));
            final long _tmpEntryTime;
            _tmpEntryTime = _cursor.getLong(_cursorIndexOfEntryTime);
            final Long _tmpExitTime;
            if (_cursor.isNull(_cursorIndexOfExitTime)) {
              _tmpExitTime = null;
            } else {
              _tmpExitTime = _cursor.getLong(_cursorIndexOfExitTime);
            }
            final String _tmpApprovedBy;
            _tmpApprovedBy = _cursor.getString(_cursorIndexOfApprovedBy);
            final Long _tmpApprovedAt;
            if (_cursor.isNull(_cursorIndexOfApprovedAt)) {
              _tmpApprovedAt = null;
            } else {
              _tmpApprovedAt = _cursor.getLong(_cursorIndexOfApprovedAt);
            }
            final VisitorStatus _tmpStatus;
            _tmpStatus = __VisitorStatus_stringToEnum(_cursor.getString(_cursorIndexOfStatus));
            final String _tmpGuardId;
            _tmpGuardId = _cursor.getString(_cursorIndexOfGuardId);
            final String _tmpVehicleNumber;
            _tmpVehicleNumber = _cursor.getString(_cursorIndexOfVehicleNumber);
            final String _tmpIdProofUrl;
            _tmpIdProofUrl = _cursor.getString(_cursorIndexOfIdProofUrl);
            final String _tmpRemarks;
            _tmpRemarks = _cursor.getString(_cursorIndexOfRemarks);
            final boolean _tmpIsFrequentVisitor;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfIsFrequentVisitor);
            _tmpIsFrequentVisitor = _tmp != 0;
            _result = new VisitorLog(_tmpVisitorId,_tmpVisitorName,_tmpPhoneNumber,_tmpPhotoUrl,_tmpFlatNo,_tmpTower,_tmpPurpose,_tmpEntryTime,_tmpExitTime,_tmpApprovedBy,_tmpApprovedAt,_tmpStatus,_tmpGuardId,_tmpVehicleNumber,_tmpIdProofUrl,_tmpRemarks,_tmpIsFrequentVisitor);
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
  public Flow<List<VisitorLog>> getVisitorLogsByPhone(final String phoneNumber) {
    final String _sql = "SELECT * FROM visitor_logs WHERE phoneNumber = ? ORDER BY entryTime DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindString(_argIndex, phoneNumber);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"visitor_logs"}, new Callable<List<VisitorLog>>() {
      @Override
      @NonNull
      public List<VisitorLog> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfVisitorId = CursorUtil.getColumnIndexOrThrow(_cursor, "visitorId");
          final int _cursorIndexOfVisitorName = CursorUtil.getColumnIndexOrThrow(_cursor, "visitorName");
          final int _cursorIndexOfPhoneNumber = CursorUtil.getColumnIndexOrThrow(_cursor, "phoneNumber");
          final int _cursorIndexOfPhotoUrl = CursorUtil.getColumnIndexOrThrow(_cursor, "photoUrl");
          final int _cursorIndexOfFlatNo = CursorUtil.getColumnIndexOrThrow(_cursor, "flatNo");
          final int _cursorIndexOfTower = CursorUtil.getColumnIndexOrThrow(_cursor, "tower");
          final int _cursorIndexOfPurpose = CursorUtil.getColumnIndexOrThrow(_cursor, "purpose");
          final int _cursorIndexOfEntryTime = CursorUtil.getColumnIndexOrThrow(_cursor, "entryTime");
          final int _cursorIndexOfExitTime = CursorUtil.getColumnIndexOrThrow(_cursor, "exitTime");
          final int _cursorIndexOfApprovedBy = CursorUtil.getColumnIndexOrThrow(_cursor, "approvedBy");
          final int _cursorIndexOfApprovedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "approvedAt");
          final int _cursorIndexOfStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "status");
          final int _cursorIndexOfGuardId = CursorUtil.getColumnIndexOrThrow(_cursor, "guardId");
          final int _cursorIndexOfVehicleNumber = CursorUtil.getColumnIndexOrThrow(_cursor, "vehicleNumber");
          final int _cursorIndexOfIdProofUrl = CursorUtil.getColumnIndexOrThrow(_cursor, "idProofUrl");
          final int _cursorIndexOfRemarks = CursorUtil.getColumnIndexOrThrow(_cursor, "remarks");
          final int _cursorIndexOfIsFrequentVisitor = CursorUtil.getColumnIndexOrThrow(_cursor, "isFrequentVisitor");
          final List<VisitorLog> _result = new ArrayList<VisitorLog>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final VisitorLog _item;
            final String _tmpVisitorId;
            _tmpVisitorId = _cursor.getString(_cursorIndexOfVisitorId);
            final String _tmpVisitorName;
            _tmpVisitorName = _cursor.getString(_cursorIndexOfVisitorName);
            final String _tmpPhoneNumber;
            _tmpPhoneNumber = _cursor.getString(_cursorIndexOfPhoneNumber);
            final String _tmpPhotoUrl;
            _tmpPhotoUrl = _cursor.getString(_cursorIndexOfPhotoUrl);
            final String _tmpFlatNo;
            _tmpFlatNo = _cursor.getString(_cursorIndexOfFlatNo);
            final String _tmpTower;
            _tmpTower = _cursor.getString(_cursorIndexOfTower);
            final VisitorPurpose _tmpPurpose;
            _tmpPurpose = __VisitorPurpose_stringToEnum(_cursor.getString(_cursorIndexOfPurpose));
            final long _tmpEntryTime;
            _tmpEntryTime = _cursor.getLong(_cursorIndexOfEntryTime);
            final Long _tmpExitTime;
            if (_cursor.isNull(_cursorIndexOfExitTime)) {
              _tmpExitTime = null;
            } else {
              _tmpExitTime = _cursor.getLong(_cursorIndexOfExitTime);
            }
            final String _tmpApprovedBy;
            _tmpApprovedBy = _cursor.getString(_cursorIndexOfApprovedBy);
            final Long _tmpApprovedAt;
            if (_cursor.isNull(_cursorIndexOfApprovedAt)) {
              _tmpApprovedAt = null;
            } else {
              _tmpApprovedAt = _cursor.getLong(_cursorIndexOfApprovedAt);
            }
            final VisitorStatus _tmpStatus;
            _tmpStatus = __VisitorStatus_stringToEnum(_cursor.getString(_cursorIndexOfStatus));
            final String _tmpGuardId;
            _tmpGuardId = _cursor.getString(_cursorIndexOfGuardId);
            final String _tmpVehicleNumber;
            _tmpVehicleNumber = _cursor.getString(_cursorIndexOfVehicleNumber);
            final String _tmpIdProofUrl;
            _tmpIdProofUrl = _cursor.getString(_cursorIndexOfIdProofUrl);
            final String _tmpRemarks;
            _tmpRemarks = _cursor.getString(_cursorIndexOfRemarks);
            final boolean _tmpIsFrequentVisitor;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfIsFrequentVisitor);
            _tmpIsFrequentVisitor = _tmp != 0;
            _item = new VisitorLog(_tmpVisitorId,_tmpVisitorName,_tmpPhoneNumber,_tmpPhotoUrl,_tmpFlatNo,_tmpTower,_tmpPurpose,_tmpEntryTime,_tmpExitTime,_tmpApprovedBy,_tmpApprovedAt,_tmpStatus,_tmpGuardId,_tmpVehicleNumber,_tmpIdProofUrl,_tmpRemarks,_tmpIsFrequentVisitor);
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
  public Flow<List<VisitorLog>> getVisitorLogsByDateRange(final long startTime,
      final long endTime) {
    final String _sql = "SELECT * FROM visitor_logs WHERE entryTime BETWEEN ? AND ? ORDER BY entryTime DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 2);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, startTime);
    _argIndex = 2;
    _statement.bindLong(_argIndex, endTime);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"visitor_logs"}, new Callable<List<VisitorLog>>() {
      @Override
      @NonNull
      public List<VisitorLog> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfVisitorId = CursorUtil.getColumnIndexOrThrow(_cursor, "visitorId");
          final int _cursorIndexOfVisitorName = CursorUtil.getColumnIndexOrThrow(_cursor, "visitorName");
          final int _cursorIndexOfPhoneNumber = CursorUtil.getColumnIndexOrThrow(_cursor, "phoneNumber");
          final int _cursorIndexOfPhotoUrl = CursorUtil.getColumnIndexOrThrow(_cursor, "photoUrl");
          final int _cursorIndexOfFlatNo = CursorUtil.getColumnIndexOrThrow(_cursor, "flatNo");
          final int _cursorIndexOfTower = CursorUtil.getColumnIndexOrThrow(_cursor, "tower");
          final int _cursorIndexOfPurpose = CursorUtil.getColumnIndexOrThrow(_cursor, "purpose");
          final int _cursorIndexOfEntryTime = CursorUtil.getColumnIndexOrThrow(_cursor, "entryTime");
          final int _cursorIndexOfExitTime = CursorUtil.getColumnIndexOrThrow(_cursor, "exitTime");
          final int _cursorIndexOfApprovedBy = CursorUtil.getColumnIndexOrThrow(_cursor, "approvedBy");
          final int _cursorIndexOfApprovedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "approvedAt");
          final int _cursorIndexOfStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "status");
          final int _cursorIndexOfGuardId = CursorUtil.getColumnIndexOrThrow(_cursor, "guardId");
          final int _cursorIndexOfVehicleNumber = CursorUtil.getColumnIndexOrThrow(_cursor, "vehicleNumber");
          final int _cursorIndexOfIdProofUrl = CursorUtil.getColumnIndexOrThrow(_cursor, "idProofUrl");
          final int _cursorIndexOfRemarks = CursorUtil.getColumnIndexOrThrow(_cursor, "remarks");
          final int _cursorIndexOfIsFrequentVisitor = CursorUtil.getColumnIndexOrThrow(_cursor, "isFrequentVisitor");
          final List<VisitorLog> _result = new ArrayList<VisitorLog>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final VisitorLog _item;
            final String _tmpVisitorId;
            _tmpVisitorId = _cursor.getString(_cursorIndexOfVisitorId);
            final String _tmpVisitorName;
            _tmpVisitorName = _cursor.getString(_cursorIndexOfVisitorName);
            final String _tmpPhoneNumber;
            _tmpPhoneNumber = _cursor.getString(_cursorIndexOfPhoneNumber);
            final String _tmpPhotoUrl;
            _tmpPhotoUrl = _cursor.getString(_cursorIndexOfPhotoUrl);
            final String _tmpFlatNo;
            _tmpFlatNo = _cursor.getString(_cursorIndexOfFlatNo);
            final String _tmpTower;
            _tmpTower = _cursor.getString(_cursorIndexOfTower);
            final VisitorPurpose _tmpPurpose;
            _tmpPurpose = __VisitorPurpose_stringToEnum(_cursor.getString(_cursorIndexOfPurpose));
            final long _tmpEntryTime;
            _tmpEntryTime = _cursor.getLong(_cursorIndexOfEntryTime);
            final Long _tmpExitTime;
            if (_cursor.isNull(_cursorIndexOfExitTime)) {
              _tmpExitTime = null;
            } else {
              _tmpExitTime = _cursor.getLong(_cursorIndexOfExitTime);
            }
            final String _tmpApprovedBy;
            _tmpApprovedBy = _cursor.getString(_cursorIndexOfApprovedBy);
            final Long _tmpApprovedAt;
            if (_cursor.isNull(_cursorIndexOfApprovedAt)) {
              _tmpApprovedAt = null;
            } else {
              _tmpApprovedAt = _cursor.getLong(_cursorIndexOfApprovedAt);
            }
            final VisitorStatus _tmpStatus;
            _tmpStatus = __VisitorStatus_stringToEnum(_cursor.getString(_cursorIndexOfStatus));
            final String _tmpGuardId;
            _tmpGuardId = _cursor.getString(_cursorIndexOfGuardId);
            final String _tmpVehicleNumber;
            _tmpVehicleNumber = _cursor.getString(_cursorIndexOfVehicleNumber);
            final String _tmpIdProofUrl;
            _tmpIdProofUrl = _cursor.getString(_cursorIndexOfIdProofUrl);
            final String _tmpRemarks;
            _tmpRemarks = _cursor.getString(_cursorIndexOfRemarks);
            final boolean _tmpIsFrequentVisitor;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfIsFrequentVisitor);
            _tmpIsFrequentVisitor = _tmp != 0;
            _item = new VisitorLog(_tmpVisitorId,_tmpVisitorName,_tmpPhoneNumber,_tmpPhotoUrl,_tmpFlatNo,_tmpTower,_tmpPurpose,_tmpEntryTime,_tmpExitTime,_tmpApprovedBy,_tmpApprovedAt,_tmpStatus,_tmpGuardId,_tmpVehicleNumber,_tmpIdProofUrl,_tmpRemarks,_tmpIsFrequentVisitor);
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

  private String __VisitorPurpose_enumToString(@NonNull final VisitorPurpose _value) {
    switch (_value) {
      case GUEST: return "GUEST";
      case DELIVERY: return "DELIVERY";
      case WORKER: return "WORKER";
      case MAINTENANCE: return "MAINTENANCE";
      case VENDOR: return "VENDOR";
      case OTHER: return "OTHER";
      default: throw new IllegalArgumentException("Can't convert enum to string, unknown enum value: " + _value);
    }
  }

  private String __VisitorStatus_enumToString(@NonNull final VisitorStatus _value) {
    switch (_value) {
      case PENDING: return "PENDING";
      case APPROVED: return "APPROVED";
      case DENIED: return "DENIED";
      case EXITED: return "EXITED";
      case EXPIRED: return "EXPIRED";
      default: throw new IllegalArgumentException("Can't convert enum to string, unknown enum value: " + _value);
    }
  }

  private VisitorPurpose __VisitorPurpose_stringToEnum(@NonNull final String _value) {
    switch (_value) {
      case "GUEST": return VisitorPurpose.GUEST;
      case "DELIVERY": return VisitorPurpose.DELIVERY;
      case "WORKER": return VisitorPurpose.WORKER;
      case "MAINTENANCE": return VisitorPurpose.MAINTENANCE;
      case "VENDOR": return VisitorPurpose.VENDOR;
      case "OTHER": return VisitorPurpose.OTHER;
      default: throw new IllegalArgumentException("Can't convert value to enum, unknown value: " + _value);
    }
  }

  private VisitorStatus __VisitorStatus_stringToEnum(@NonNull final String _value) {
    switch (_value) {
      case "PENDING": return VisitorStatus.PENDING;
      case "APPROVED": return VisitorStatus.APPROVED;
      case "DENIED": return VisitorStatus.DENIED;
      case "EXITED": return VisitorStatus.EXITED;
      case "EXPIRED": return VisitorStatus.EXPIRED;
      default: throw new IllegalArgumentException("Can't convert value to enum, unknown value: " + _value);
    }
  }
}
