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
import com.societyapp.data.database.Converters;
import com.societyapp.data.models.Worker;
import com.societyapp.data.models.WorkerSkill;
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
public final class WorkerDao_Impl implements WorkerDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<Worker> __insertionAdapterOfWorker;

  private final Converters __converters = new Converters();

  private final EntityDeletionOrUpdateAdapter<Worker> __deletionAdapterOfWorker;

  private final EntityDeletionOrUpdateAdapter<Worker> __updateAdapterOfWorker;

  private final SharedSQLiteStatement __preparedStmtOfVerifyWorker;

  private final SharedSQLiteStatement __preparedStmtOfUpdateWorkerRating;

  private final SharedSQLiteStatement __preparedStmtOfUpdateWorkerStatus;

  private final SharedSQLiteStatement __preparedStmtOfClearAllWorkers;

  public WorkerDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfWorker = new EntityInsertionAdapter<Worker>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `workers` (`workerId`,`name`,`phoneNumber`,`photoUrl`,`skillType`,`isVerified`,`allowedFlats`,`allowedTimings`,`rating`,`totalRatings`,`monthlyPrice`,`hourlyRate`,`idProofUrl`,`isActive`,`joinedDate`,`lastWorkedDate`,`emergencyContact`,`address`,`workHistory`,`approvedBy`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final Worker entity) {
        statement.bindString(1, entity.getWorkerId());
        statement.bindString(2, entity.getName());
        statement.bindString(3, entity.getPhoneNumber());
        statement.bindString(4, entity.getPhotoUrl());
        statement.bindString(5, __WorkerSkill_enumToString(entity.getSkillType()));
        final int _tmp = entity.isVerified() ? 1 : 0;
        statement.bindLong(6, _tmp);
        final String _tmp_1 = __converters.fromStringList(entity.getAllowedFlats());
        statement.bindString(7, _tmp_1);
        statement.bindString(8, entity.getAllowedTimings());
        statement.bindDouble(9, entity.getRating());
        statement.bindLong(10, entity.getTotalRatings());
        statement.bindDouble(11, entity.getMonthlyPrice());
        statement.bindDouble(12, entity.getHourlyRate());
        statement.bindString(13, entity.getIdProofUrl());
        final int _tmp_2 = entity.isActive() ? 1 : 0;
        statement.bindLong(14, _tmp_2);
        statement.bindLong(15, entity.getJoinedDate());
        if (entity.getLastWorkedDate() == null) {
          statement.bindNull(16);
        } else {
          statement.bindLong(16, entity.getLastWorkedDate());
        }
        statement.bindString(17, entity.getEmergencyContact());
        statement.bindString(18, entity.getAddress());
        final String _tmp_3 = __converters.fromStringList(entity.getWorkHistory());
        statement.bindString(19, _tmp_3);
        statement.bindString(20, entity.getApprovedBy());
      }
    };
    this.__deletionAdapterOfWorker = new EntityDeletionOrUpdateAdapter<Worker>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "DELETE FROM `workers` WHERE `workerId` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final Worker entity) {
        statement.bindString(1, entity.getWorkerId());
      }
    };
    this.__updateAdapterOfWorker = new EntityDeletionOrUpdateAdapter<Worker>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "UPDATE OR ABORT `workers` SET `workerId` = ?,`name` = ?,`phoneNumber` = ?,`photoUrl` = ?,`skillType` = ?,`isVerified` = ?,`allowedFlats` = ?,`allowedTimings` = ?,`rating` = ?,`totalRatings` = ?,`monthlyPrice` = ?,`hourlyRate` = ?,`idProofUrl` = ?,`isActive` = ?,`joinedDate` = ?,`lastWorkedDate` = ?,`emergencyContact` = ?,`address` = ?,`workHistory` = ?,`approvedBy` = ? WHERE `workerId` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final Worker entity) {
        statement.bindString(1, entity.getWorkerId());
        statement.bindString(2, entity.getName());
        statement.bindString(3, entity.getPhoneNumber());
        statement.bindString(4, entity.getPhotoUrl());
        statement.bindString(5, __WorkerSkill_enumToString(entity.getSkillType()));
        final int _tmp = entity.isVerified() ? 1 : 0;
        statement.bindLong(6, _tmp);
        final String _tmp_1 = __converters.fromStringList(entity.getAllowedFlats());
        statement.bindString(7, _tmp_1);
        statement.bindString(8, entity.getAllowedTimings());
        statement.bindDouble(9, entity.getRating());
        statement.bindLong(10, entity.getTotalRatings());
        statement.bindDouble(11, entity.getMonthlyPrice());
        statement.bindDouble(12, entity.getHourlyRate());
        statement.bindString(13, entity.getIdProofUrl());
        final int _tmp_2 = entity.isActive() ? 1 : 0;
        statement.bindLong(14, _tmp_2);
        statement.bindLong(15, entity.getJoinedDate());
        if (entity.getLastWorkedDate() == null) {
          statement.bindNull(16);
        } else {
          statement.bindLong(16, entity.getLastWorkedDate());
        }
        statement.bindString(17, entity.getEmergencyContact());
        statement.bindString(18, entity.getAddress());
        final String _tmp_3 = __converters.fromStringList(entity.getWorkHistory());
        statement.bindString(19, _tmp_3);
        statement.bindString(20, entity.getApprovedBy());
        statement.bindString(21, entity.getWorkerId());
      }
    };
    this.__preparedStmtOfVerifyWorker = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "UPDATE workers SET isVerified = 1, approvedBy = ? WHERE workerId = ?";
        return _query;
      }
    };
    this.__preparedStmtOfUpdateWorkerRating = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "UPDATE workers SET rating = ?, totalRatings = ? WHERE workerId = ?";
        return _query;
      }
    };
    this.__preparedStmtOfUpdateWorkerStatus = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "UPDATE workers SET isActive = ? WHERE workerId = ?";
        return _query;
      }
    };
    this.__preparedStmtOfClearAllWorkers = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "DELETE FROM workers";
        return _query;
      }
    };
  }

  @Override
  public Object insertWorker(final Worker worker, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __insertionAdapterOfWorker.insert(worker);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object deleteWorker(final Worker worker, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __deletionAdapterOfWorker.handle(worker);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object updateWorker(final Worker worker, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __updateAdapterOfWorker.handle(worker);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object verifyWorker(final String workerId, final String approvedBy,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfVerifyWorker.acquire();
        int _argIndex = 1;
        _stmt.bindString(_argIndex, approvedBy);
        _argIndex = 2;
        _stmt.bindString(_argIndex, workerId);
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
          __preparedStmtOfVerifyWorker.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Object updateWorkerRating(final String workerId, final float rating,
      final int totalRatings, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfUpdateWorkerRating.acquire();
        int _argIndex = 1;
        _stmt.bindDouble(_argIndex, rating);
        _argIndex = 2;
        _stmt.bindLong(_argIndex, totalRatings);
        _argIndex = 3;
        _stmt.bindString(_argIndex, workerId);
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
          __preparedStmtOfUpdateWorkerRating.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Object updateWorkerStatus(final String workerId, final boolean isActive,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfUpdateWorkerStatus.acquire();
        int _argIndex = 1;
        final int _tmp = isActive ? 1 : 0;
        _stmt.bindLong(_argIndex, _tmp);
        _argIndex = 2;
        _stmt.bindString(_argIndex, workerId);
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
          __preparedStmtOfUpdateWorkerStatus.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Object clearAllWorkers(final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfClearAllWorkers.acquire();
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
          __preparedStmtOfClearAllWorkers.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Flow<List<Worker>> getAllActiveWorkers() {
    final String _sql = "SELECT * FROM workers WHERE isActive = 1 ORDER BY rating DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"workers"}, new Callable<List<Worker>>() {
      @Override
      @NonNull
      public List<Worker> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfWorkerId = CursorUtil.getColumnIndexOrThrow(_cursor, "workerId");
          final int _cursorIndexOfName = CursorUtil.getColumnIndexOrThrow(_cursor, "name");
          final int _cursorIndexOfPhoneNumber = CursorUtil.getColumnIndexOrThrow(_cursor, "phoneNumber");
          final int _cursorIndexOfPhotoUrl = CursorUtil.getColumnIndexOrThrow(_cursor, "photoUrl");
          final int _cursorIndexOfSkillType = CursorUtil.getColumnIndexOrThrow(_cursor, "skillType");
          final int _cursorIndexOfIsVerified = CursorUtil.getColumnIndexOrThrow(_cursor, "isVerified");
          final int _cursorIndexOfAllowedFlats = CursorUtil.getColumnIndexOrThrow(_cursor, "allowedFlats");
          final int _cursorIndexOfAllowedTimings = CursorUtil.getColumnIndexOrThrow(_cursor, "allowedTimings");
          final int _cursorIndexOfRating = CursorUtil.getColumnIndexOrThrow(_cursor, "rating");
          final int _cursorIndexOfTotalRatings = CursorUtil.getColumnIndexOrThrow(_cursor, "totalRatings");
          final int _cursorIndexOfMonthlyPrice = CursorUtil.getColumnIndexOrThrow(_cursor, "monthlyPrice");
          final int _cursorIndexOfHourlyRate = CursorUtil.getColumnIndexOrThrow(_cursor, "hourlyRate");
          final int _cursorIndexOfIdProofUrl = CursorUtil.getColumnIndexOrThrow(_cursor, "idProofUrl");
          final int _cursorIndexOfIsActive = CursorUtil.getColumnIndexOrThrow(_cursor, "isActive");
          final int _cursorIndexOfJoinedDate = CursorUtil.getColumnIndexOrThrow(_cursor, "joinedDate");
          final int _cursorIndexOfLastWorkedDate = CursorUtil.getColumnIndexOrThrow(_cursor, "lastWorkedDate");
          final int _cursorIndexOfEmergencyContact = CursorUtil.getColumnIndexOrThrow(_cursor, "emergencyContact");
          final int _cursorIndexOfAddress = CursorUtil.getColumnIndexOrThrow(_cursor, "address");
          final int _cursorIndexOfWorkHistory = CursorUtil.getColumnIndexOrThrow(_cursor, "workHistory");
          final int _cursorIndexOfApprovedBy = CursorUtil.getColumnIndexOrThrow(_cursor, "approvedBy");
          final List<Worker> _result = new ArrayList<Worker>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final Worker _item;
            final String _tmpWorkerId;
            _tmpWorkerId = _cursor.getString(_cursorIndexOfWorkerId);
            final String _tmpName;
            _tmpName = _cursor.getString(_cursorIndexOfName);
            final String _tmpPhoneNumber;
            _tmpPhoneNumber = _cursor.getString(_cursorIndexOfPhoneNumber);
            final String _tmpPhotoUrl;
            _tmpPhotoUrl = _cursor.getString(_cursorIndexOfPhotoUrl);
            final WorkerSkill _tmpSkillType;
            _tmpSkillType = __WorkerSkill_stringToEnum(_cursor.getString(_cursorIndexOfSkillType));
            final boolean _tmpIsVerified;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfIsVerified);
            _tmpIsVerified = _tmp != 0;
            final List<String> _tmpAllowedFlats;
            final String _tmp_1;
            _tmp_1 = _cursor.getString(_cursorIndexOfAllowedFlats);
            _tmpAllowedFlats = __converters.toStringList(_tmp_1);
            final String _tmpAllowedTimings;
            _tmpAllowedTimings = _cursor.getString(_cursorIndexOfAllowedTimings);
            final float _tmpRating;
            _tmpRating = _cursor.getFloat(_cursorIndexOfRating);
            final int _tmpTotalRatings;
            _tmpTotalRatings = _cursor.getInt(_cursorIndexOfTotalRatings);
            final double _tmpMonthlyPrice;
            _tmpMonthlyPrice = _cursor.getDouble(_cursorIndexOfMonthlyPrice);
            final double _tmpHourlyRate;
            _tmpHourlyRate = _cursor.getDouble(_cursorIndexOfHourlyRate);
            final String _tmpIdProofUrl;
            _tmpIdProofUrl = _cursor.getString(_cursorIndexOfIdProofUrl);
            final boolean _tmpIsActive;
            final int _tmp_2;
            _tmp_2 = _cursor.getInt(_cursorIndexOfIsActive);
            _tmpIsActive = _tmp_2 != 0;
            final long _tmpJoinedDate;
            _tmpJoinedDate = _cursor.getLong(_cursorIndexOfJoinedDate);
            final Long _tmpLastWorkedDate;
            if (_cursor.isNull(_cursorIndexOfLastWorkedDate)) {
              _tmpLastWorkedDate = null;
            } else {
              _tmpLastWorkedDate = _cursor.getLong(_cursorIndexOfLastWorkedDate);
            }
            final String _tmpEmergencyContact;
            _tmpEmergencyContact = _cursor.getString(_cursorIndexOfEmergencyContact);
            final String _tmpAddress;
            _tmpAddress = _cursor.getString(_cursorIndexOfAddress);
            final List<String> _tmpWorkHistory;
            final String _tmp_3;
            _tmp_3 = _cursor.getString(_cursorIndexOfWorkHistory);
            _tmpWorkHistory = __converters.toStringList(_tmp_3);
            final String _tmpApprovedBy;
            _tmpApprovedBy = _cursor.getString(_cursorIndexOfApprovedBy);
            _item = new Worker(_tmpWorkerId,_tmpName,_tmpPhoneNumber,_tmpPhotoUrl,_tmpSkillType,_tmpIsVerified,_tmpAllowedFlats,_tmpAllowedTimings,_tmpRating,_tmpTotalRatings,_tmpMonthlyPrice,_tmpHourlyRate,_tmpIdProofUrl,_tmpIsActive,_tmpJoinedDate,_tmpLastWorkedDate,_tmpEmergencyContact,_tmpAddress,_tmpWorkHistory,_tmpApprovedBy);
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
  public Flow<List<Worker>> getWorkersBySkill(final WorkerSkill skill) {
    final String _sql = "SELECT * FROM workers WHERE skillType = ? AND isActive = 1 ORDER BY rating DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindString(_argIndex, __WorkerSkill_enumToString(skill));
    return CoroutinesRoom.createFlow(__db, false, new String[] {"workers"}, new Callable<List<Worker>>() {
      @Override
      @NonNull
      public List<Worker> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfWorkerId = CursorUtil.getColumnIndexOrThrow(_cursor, "workerId");
          final int _cursorIndexOfName = CursorUtil.getColumnIndexOrThrow(_cursor, "name");
          final int _cursorIndexOfPhoneNumber = CursorUtil.getColumnIndexOrThrow(_cursor, "phoneNumber");
          final int _cursorIndexOfPhotoUrl = CursorUtil.getColumnIndexOrThrow(_cursor, "photoUrl");
          final int _cursorIndexOfSkillType = CursorUtil.getColumnIndexOrThrow(_cursor, "skillType");
          final int _cursorIndexOfIsVerified = CursorUtil.getColumnIndexOrThrow(_cursor, "isVerified");
          final int _cursorIndexOfAllowedFlats = CursorUtil.getColumnIndexOrThrow(_cursor, "allowedFlats");
          final int _cursorIndexOfAllowedTimings = CursorUtil.getColumnIndexOrThrow(_cursor, "allowedTimings");
          final int _cursorIndexOfRating = CursorUtil.getColumnIndexOrThrow(_cursor, "rating");
          final int _cursorIndexOfTotalRatings = CursorUtil.getColumnIndexOrThrow(_cursor, "totalRatings");
          final int _cursorIndexOfMonthlyPrice = CursorUtil.getColumnIndexOrThrow(_cursor, "monthlyPrice");
          final int _cursorIndexOfHourlyRate = CursorUtil.getColumnIndexOrThrow(_cursor, "hourlyRate");
          final int _cursorIndexOfIdProofUrl = CursorUtil.getColumnIndexOrThrow(_cursor, "idProofUrl");
          final int _cursorIndexOfIsActive = CursorUtil.getColumnIndexOrThrow(_cursor, "isActive");
          final int _cursorIndexOfJoinedDate = CursorUtil.getColumnIndexOrThrow(_cursor, "joinedDate");
          final int _cursorIndexOfLastWorkedDate = CursorUtil.getColumnIndexOrThrow(_cursor, "lastWorkedDate");
          final int _cursorIndexOfEmergencyContact = CursorUtil.getColumnIndexOrThrow(_cursor, "emergencyContact");
          final int _cursorIndexOfAddress = CursorUtil.getColumnIndexOrThrow(_cursor, "address");
          final int _cursorIndexOfWorkHistory = CursorUtil.getColumnIndexOrThrow(_cursor, "workHistory");
          final int _cursorIndexOfApprovedBy = CursorUtil.getColumnIndexOrThrow(_cursor, "approvedBy");
          final List<Worker> _result = new ArrayList<Worker>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final Worker _item;
            final String _tmpWorkerId;
            _tmpWorkerId = _cursor.getString(_cursorIndexOfWorkerId);
            final String _tmpName;
            _tmpName = _cursor.getString(_cursorIndexOfName);
            final String _tmpPhoneNumber;
            _tmpPhoneNumber = _cursor.getString(_cursorIndexOfPhoneNumber);
            final String _tmpPhotoUrl;
            _tmpPhotoUrl = _cursor.getString(_cursorIndexOfPhotoUrl);
            final WorkerSkill _tmpSkillType;
            _tmpSkillType = __WorkerSkill_stringToEnum(_cursor.getString(_cursorIndexOfSkillType));
            final boolean _tmpIsVerified;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfIsVerified);
            _tmpIsVerified = _tmp != 0;
            final List<String> _tmpAllowedFlats;
            final String _tmp_1;
            _tmp_1 = _cursor.getString(_cursorIndexOfAllowedFlats);
            _tmpAllowedFlats = __converters.toStringList(_tmp_1);
            final String _tmpAllowedTimings;
            _tmpAllowedTimings = _cursor.getString(_cursorIndexOfAllowedTimings);
            final float _tmpRating;
            _tmpRating = _cursor.getFloat(_cursorIndexOfRating);
            final int _tmpTotalRatings;
            _tmpTotalRatings = _cursor.getInt(_cursorIndexOfTotalRatings);
            final double _tmpMonthlyPrice;
            _tmpMonthlyPrice = _cursor.getDouble(_cursorIndexOfMonthlyPrice);
            final double _tmpHourlyRate;
            _tmpHourlyRate = _cursor.getDouble(_cursorIndexOfHourlyRate);
            final String _tmpIdProofUrl;
            _tmpIdProofUrl = _cursor.getString(_cursorIndexOfIdProofUrl);
            final boolean _tmpIsActive;
            final int _tmp_2;
            _tmp_2 = _cursor.getInt(_cursorIndexOfIsActive);
            _tmpIsActive = _tmp_2 != 0;
            final long _tmpJoinedDate;
            _tmpJoinedDate = _cursor.getLong(_cursorIndexOfJoinedDate);
            final Long _tmpLastWorkedDate;
            if (_cursor.isNull(_cursorIndexOfLastWorkedDate)) {
              _tmpLastWorkedDate = null;
            } else {
              _tmpLastWorkedDate = _cursor.getLong(_cursorIndexOfLastWorkedDate);
            }
            final String _tmpEmergencyContact;
            _tmpEmergencyContact = _cursor.getString(_cursorIndexOfEmergencyContact);
            final String _tmpAddress;
            _tmpAddress = _cursor.getString(_cursorIndexOfAddress);
            final List<String> _tmpWorkHistory;
            final String _tmp_3;
            _tmp_3 = _cursor.getString(_cursorIndexOfWorkHistory);
            _tmpWorkHistory = __converters.toStringList(_tmp_3);
            final String _tmpApprovedBy;
            _tmpApprovedBy = _cursor.getString(_cursorIndexOfApprovedBy);
            _item = new Worker(_tmpWorkerId,_tmpName,_tmpPhoneNumber,_tmpPhotoUrl,_tmpSkillType,_tmpIsVerified,_tmpAllowedFlats,_tmpAllowedTimings,_tmpRating,_tmpTotalRatings,_tmpMonthlyPrice,_tmpHourlyRate,_tmpIdProofUrl,_tmpIsActive,_tmpJoinedDate,_tmpLastWorkedDate,_tmpEmergencyContact,_tmpAddress,_tmpWorkHistory,_tmpApprovedBy);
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
  public Flow<List<Worker>> getVerifiedWorkers() {
    final String _sql = "SELECT * FROM workers WHERE isVerified = 1 AND isActive = 1 ORDER BY rating DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"workers"}, new Callable<List<Worker>>() {
      @Override
      @NonNull
      public List<Worker> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfWorkerId = CursorUtil.getColumnIndexOrThrow(_cursor, "workerId");
          final int _cursorIndexOfName = CursorUtil.getColumnIndexOrThrow(_cursor, "name");
          final int _cursorIndexOfPhoneNumber = CursorUtil.getColumnIndexOrThrow(_cursor, "phoneNumber");
          final int _cursorIndexOfPhotoUrl = CursorUtil.getColumnIndexOrThrow(_cursor, "photoUrl");
          final int _cursorIndexOfSkillType = CursorUtil.getColumnIndexOrThrow(_cursor, "skillType");
          final int _cursorIndexOfIsVerified = CursorUtil.getColumnIndexOrThrow(_cursor, "isVerified");
          final int _cursorIndexOfAllowedFlats = CursorUtil.getColumnIndexOrThrow(_cursor, "allowedFlats");
          final int _cursorIndexOfAllowedTimings = CursorUtil.getColumnIndexOrThrow(_cursor, "allowedTimings");
          final int _cursorIndexOfRating = CursorUtil.getColumnIndexOrThrow(_cursor, "rating");
          final int _cursorIndexOfTotalRatings = CursorUtil.getColumnIndexOrThrow(_cursor, "totalRatings");
          final int _cursorIndexOfMonthlyPrice = CursorUtil.getColumnIndexOrThrow(_cursor, "monthlyPrice");
          final int _cursorIndexOfHourlyRate = CursorUtil.getColumnIndexOrThrow(_cursor, "hourlyRate");
          final int _cursorIndexOfIdProofUrl = CursorUtil.getColumnIndexOrThrow(_cursor, "idProofUrl");
          final int _cursorIndexOfIsActive = CursorUtil.getColumnIndexOrThrow(_cursor, "isActive");
          final int _cursorIndexOfJoinedDate = CursorUtil.getColumnIndexOrThrow(_cursor, "joinedDate");
          final int _cursorIndexOfLastWorkedDate = CursorUtil.getColumnIndexOrThrow(_cursor, "lastWorkedDate");
          final int _cursorIndexOfEmergencyContact = CursorUtil.getColumnIndexOrThrow(_cursor, "emergencyContact");
          final int _cursorIndexOfAddress = CursorUtil.getColumnIndexOrThrow(_cursor, "address");
          final int _cursorIndexOfWorkHistory = CursorUtil.getColumnIndexOrThrow(_cursor, "workHistory");
          final int _cursorIndexOfApprovedBy = CursorUtil.getColumnIndexOrThrow(_cursor, "approvedBy");
          final List<Worker> _result = new ArrayList<Worker>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final Worker _item;
            final String _tmpWorkerId;
            _tmpWorkerId = _cursor.getString(_cursorIndexOfWorkerId);
            final String _tmpName;
            _tmpName = _cursor.getString(_cursorIndexOfName);
            final String _tmpPhoneNumber;
            _tmpPhoneNumber = _cursor.getString(_cursorIndexOfPhoneNumber);
            final String _tmpPhotoUrl;
            _tmpPhotoUrl = _cursor.getString(_cursorIndexOfPhotoUrl);
            final WorkerSkill _tmpSkillType;
            _tmpSkillType = __WorkerSkill_stringToEnum(_cursor.getString(_cursorIndexOfSkillType));
            final boolean _tmpIsVerified;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfIsVerified);
            _tmpIsVerified = _tmp != 0;
            final List<String> _tmpAllowedFlats;
            final String _tmp_1;
            _tmp_1 = _cursor.getString(_cursorIndexOfAllowedFlats);
            _tmpAllowedFlats = __converters.toStringList(_tmp_1);
            final String _tmpAllowedTimings;
            _tmpAllowedTimings = _cursor.getString(_cursorIndexOfAllowedTimings);
            final float _tmpRating;
            _tmpRating = _cursor.getFloat(_cursorIndexOfRating);
            final int _tmpTotalRatings;
            _tmpTotalRatings = _cursor.getInt(_cursorIndexOfTotalRatings);
            final double _tmpMonthlyPrice;
            _tmpMonthlyPrice = _cursor.getDouble(_cursorIndexOfMonthlyPrice);
            final double _tmpHourlyRate;
            _tmpHourlyRate = _cursor.getDouble(_cursorIndexOfHourlyRate);
            final String _tmpIdProofUrl;
            _tmpIdProofUrl = _cursor.getString(_cursorIndexOfIdProofUrl);
            final boolean _tmpIsActive;
            final int _tmp_2;
            _tmp_2 = _cursor.getInt(_cursorIndexOfIsActive);
            _tmpIsActive = _tmp_2 != 0;
            final long _tmpJoinedDate;
            _tmpJoinedDate = _cursor.getLong(_cursorIndexOfJoinedDate);
            final Long _tmpLastWorkedDate;
            if (_cursor.isNull(_cursorIndexOfLastWorkedDate)) {
              _tmpLastWorkedDate = null;
            } else {
              _tmpLastWorkedDate = _cursor.getLong(_cursorIndexOfLastWorkedDate);
            }
            final String _tmpEmergencyContact;
            _tmpEmergencyContact = _cursor.getString(_cursorIndexOfEmergencyContact);
            final String _tmpAddress;
            _tmpAddress = _cursor.getString(_cursorIndexOfAddress);
            final List<String> _tmpWorkHistory;
            final String _tmp_3;
            _tmp_3 = _cursor.getString(_cursorIndexOfWorkHistory);
            _tmpWorkHistory = __converters.toStringList(_tmp_3);
            final String _tmpApprovedBy;
            _tmpApprovedBy = _cursor.getString(_cursorIndexOfApprovedBy);
            _item = new Worker(_tmpWorkerId,_tmpName,_tmpPhoneNumber,_tmpPhotoUrl,_tmpSkillType,_tmpIsVerified,_tmpAllowedFlats,_tmpAllowedTimings,_tmpRating,_tmpTotalRatings,_tmpMonthlyPrice,_tmpHourlyRate,_tmpIdProofUrl,_tmpIsActive,_tmpJoinedDate,_tmpLastWorkedDate,_tmpEmergencyContact,_tmpAddress,_tmpWorkHistory,_tmpApprovedBy);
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
  public Flow<List<Worker>> getPendingWorkers() {
    final String _sql = "SELECT * FROM workers WHERE isVerified = 0 ORDER BY joinedDate ASC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"workers"}, new Callable<List<Worker>>() {
      @Override
      @NonNull
      public List<Worker> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfWorkerId = CursorUtil.getColumnIndexOrThrow(_cursor, "workerId");
          final int _cursorIndexOfName = CursorUtil.getColumnIndexOrThrow(_cursor, "name");
          final int _cursorIndexOfPhoneNumber = CursorUtil.getColumnIndexOrThrow(_cursor, "phoneNumber");
          final int _cursorIndexOfPhotoUrl = CursorUtil.getColumnIndexOrThrow(_cursor, "photoUrl");
          final int _cursorIndexOfSkillType = CursorUtil.getColumnIndexOrThrow(_cursor, "skillType");
          final int _cursorIndexOfIsVerified = CursorUtil.getColumnIndexOrThrow(_cursor, "isVerified");
          final int _cursorIndexOfAllowedFlats = CursorUtil.getColumnIndexOrThrow(_cursor, "allowedFlats");
          final int _cursorIndexOfAllowedTimings = CursorUtil.getColumnIndexOrThrow(_cursor, "allowedTimings");
          final int _cursorIndexOfRating = CursorUtil.getColumnIndexOrThrow(_cursor, "rating");
          final int _cursorIndexOfTotalRatings = CursorUtil.getColumnIndexOrThrow(_cursor, "totalRatings");
          final int _cursorIndexOfMonthlyPrice = CursorUtil.getColumnIndexOrThrow(_cursor, "monthlyPrice");
          final int _cursorIndexOfHourlyRate = CursorUtil.getColumnIndexOrThrow(_cursor, "hourlyRate");
          final int _cursorIndexOfIdProofUrl = CursorUtil.getColumnIndexOrThrow(_cursor, "idProofUrl");
          final int _cursorIndexOfIsActive = CursorUtil.getColumnIndexOrThrow(_cursor, "isActive");
          final int _cursorIndexOfJoinedDate = CursorUtil.getColumnIndexOrThrow(_cursor, "joinedDate");
          final int _cursorIndexOfLastWorkedDate = CursorUtil.getColumnIndexOrThrow(_cursor, "lastWorkedDate");
          final int _cursorIndexOfEmergencyContact = CursorUtil.getColumnIndexOrThrow(_cursor, "emergencyContact");
          final int _cursorIndexOfAddress = CursorUtil.getColumnIndexOrThrow(_cursor, "address");
          final int _cursorIndexOfWorkHistory = CursorUtil.getColumnIndexOrThrow(_cursor, "workHistory");
          final int _cursorIndexOfApprovedBy = CursorUtil.getColumnIndexOrThrow(_cursor, "approvedBy");
          final List<Worker> _result = new ArrayList<Worker>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final Worker _item;
            final String _tmpWorkerId;
            _tmpWorkerId = _cursor.getString(_cursorIndexOfWorkerId);
            final String _tmpName;
            _tmpName = _cursor.getString(_cursorIndexOfName);
            final String _tmpPhoneNumber;
            _tmpPhoneNumber = _cursor.getString(_cursorIndexOfPhoneNumber);
            final String _tmpPhotoUrl;
            _tmpPhotoUrl = _cursor.getString(_cursorIndexOfPhotoUrl);
            final WorkerSkill _tmpSkillType;
            _tmpSkillType = __WorkerSkill_stringToEnum(_cursor.getString(_cursorIndexOfSkillType));
            final boolean _tmpIsVerified;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfIsVerified);
            _tmpIsVerified = _tmp != 0;
            final List<String> _tmpAllowedFlats;
            final String _tmp_1;
            _tmp_1 = _cursor.getString(_cursorIndexOfAllowedFlats);
            _tmpAllowedFlats = __converters.toStringList(_tmp_1);
            final String _tmpAllowedTimings;
            _tmpAllowedTimings = _cursor.getString(_cursorIndexOfAllowedTimings);
            final float _tmpRating;
            _tmpRating = _cursor.getFloat(_cursorIndexOfRating);
            final int _tmpTotalRatings;
            _tmpTotalRatings = _cursor.getInt(_cursorIndexOfTotalRatings);
            final double _tmpMonthlyPrice;
            _tmpMonthlyPrice = _cursor.getDouble(_cursorIndexOfMonthlyPrice);
            final double _tmpHourlyRate;
            _tmpHourlyRate = _cursor.getDouble(_cursorIndexOfHourlyRate);
            final String _tmpIdProofUrl;
            _tmpIdProofUrl = _cursor.getString(_cursorIndexOfIdProofUrl);
            final boolean _tmpIsActive;
            final int _tmp_2;
            _tmp_2 = _cursor.getInt(_cursorIndexOfIsActive);
            _tmpIsActive = _tmp_2 != 0;
            final long _tmpJoinedDate;
            _tmpJoinedDate = _cursor.getLong(_cursorIndexOfJoinedDate);
            final Long _tmpLastWorkedDate;
            if (_cursor.isNull(_cursorIndexOfLastWorkedDate)) {
              _tmpLastWorkedDate = null;
            } else {
              _tmpLastWorkedDate = _cursor.getLong(_cursorIndexOfLastWorkedDate);
            }
            final String _tmpEmergencyContact;
            _tmpEmergencyContact = _cursor.getString(_cursorIndexOfEmergencyContact);
            final String _tmpAddress;
            _tmpAddress = _cursor.getString(_cursorIndexOfAddress);
            final List<String> _tmpWorkHistory;
            final String _tmp_3;
            _tmp_3 = _cursor.getString(_cursorIndexOfWorkHistory);
            _tmpWorkHistory = __converters.toStringList(_tmp_3);
            final String _tmpApprovedBy;
            _tmpApprovedBy = _cursor.getString(_cursorIndexOfApprovedBy);
            _item = new Worker(_tmpWorkerId,_tmpName,_tmpPhoneNumber,_tmpPhotoUrl,_tmpSkillType,_tmpIsVerified,_tmpAllowedFlats,_tmpAllowedTimings,_tmpRating,_tmpTotalRatings,_tmpMonthlyPrice,_tmpHourlyRate,_tmpIdProofUrl,_tmpIsActive,_tmpJoinedDate,_tmpLastWorkedDate,_tmpEmergencyContact,_tmpAddress,_tmpWorkHistory,_tmpApprovedBy);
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
  public Object getWorkerById(final String workerId,
      final Continuation<? super Worker> $completion) {
    final String _sql = "SELECT * FROM workers WHERE workerId = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindString(_argIndex, workerId);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<Worker>() {
      @Override
      @Nullable
      public Worker call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfWorkerId = CursorUtil.getColumnIndexOrThrow(_cursor, "workerId");
          final int _cursorIndexOfName = CursorUtil.getColumnIndexOrThrow(_cursor, "name");
          final int _cursorIndexOfPhoneNumber = CursorUtil.getColumnIndexOrThrow(_cursor, "phoneNumber");
          final int _cursorIndexOfPhotoUrl = CursorUtil.getColumnIndexOrThrow(_cursor, "photoUrl");
          final int _cursorIndexOfSkillType = CursorUtil.getColumnIndexOrThrow(_cursor, "skillType");
          final int _cursorIndexOfIsVerified = CursorUtil.getColumnIndexOrThrow(_cursor, "isVerified");
          final int _cursorIndexOfAllowedFlats = CursorUtil.getColumnIndexOrThrow(_cursor, "allowedFlats");
          final int _cursorIndexOfAllowedTimings = CursorUtil.getColumnIndexOrThrow(_cursor, "allowedTimings");
          final int _cursorIndexOfRating = CursorUtil.getColumnIndexOrThrow(_cursor, "rating");
          final int _cursorIndexOfTotalRatings = CursorUtil.getColumnIndexOrThrow(_cursor, "totalRatings");
          final int _cursorIndexOfMonthlyPrice = CursorUtil.getColumnIndexOrThrow(_cursor, "monthlyPrice");
          final int _cursorIndexOfHourlyRate = CursorUtil.getColumnIndexOrThrow(_cursor, "hourlyRate");
          final int _cursorIndexOfIdProofUrl = CursorUtil.getColumnIndexOrThrow(_cursor, "idProofUrl");
          final int _cursorIndexOfIsActive = CursorUtil.getColumnIndexOrThrow(_cursor, "isActive");
          final int _cursorIndexOfJoinedDate = CursorUtil.getColumnIndexOrThrow(_cursor, "joinedDate");
          final int _cursorIndexOfLastWorkedDate = CursorUtil.getColumnIndexOrThrow(_cursor, "lastWorkedDate");
          final int _cursorIndexOfEmergencyContact = CursorUtil.getColumnIndexOrThrow(_cursor, "emergencyContact");
          final int _cursorIndexOfAddress = CursorUtil.getColumnIndexOrThrow(_cursor, "address");
          final int _cursorIndexOfWorkHistory = CursorUtil.getColumnIndexOrThrow(_cursor, "workHistory");
          final int _cursorIndexOfApprovedBy = CursorUtil.getColumnIndexOrThrow(_cursor, "approvedBy");
          final Worker _result;
          if (_cursor.moveToFirst()) {
            final String _tmpWorkerId;
            _tmpWorkerId = _cursor.getString(_cursorIndexOfWorkerId);
            final String _tmpName;
            _tmpName = _cursor.getString(_cursorIndexOfName);
            final String _tmpPhoneNumber;
            _tmpPhoneNumber = _cursor.getString(_cursorIndexOfPhoneNumber);
            final String _tmpPhotoUrl;
            _tmpPhotoUrl = _cursor.getString(_cursorIndexOfPhotoUrl);
            final WorkerSkill _tmpSkillType;
            _tmpSkillType = __WorkerSkill_stringToEnum(_cursor.getString(_cursorIndexOfSkillType));
            final boolean _tmpIsVerified;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfIsVerified);
            _tmpIsVerified = _tmp != 0;
            final List<String> _tmpAllowedFlats;
            final String _tmp_1;
            _tmp_1 = _cursor.getString(_cursorIndexOfAllowedFlats);
            _tmpAllowedFlats = __converters.toStringList(_tmp_1);
            final String _tmpAllowedTimings;
            _tmpAllowedTimings = _cursor.getString(_cursorIndexOfAllowedTimings);
            final float _tmpRating;
            _tmpRating = _cursor.getFloat(_cursorIndexOfRating);
            final int _tmpTotalRatings;
            _tmpTotalRatings = _cursor.getInt(_cursorIndexOfTotalRatings);
            final double _tmpMonthlyPrice;
            _tmpMonthlyPrice = _cursor.getDouble(_cursorIndexOfMonthlyPrice);
            final double _tmpHourlyRate;
            _tmpHourlyRate = _cursor.getDouble(_cursorIndexOfHourlyRate);
            final String _tmpIdProofUrl;
            _tmpIdProofUrl = _cursor.getString(_cursorIndexOfIdProofUrl);
            final boolean _tmpIsActive;
            final int _tmp_2;
            _tmp_2 = _cursor.getInt(_cursorIndexOfIsActive);
            _tmpIsActive = _tmp_2 != 0;
            final long _tmpJoinedDate;
            _tmpJoinedDate = _cursor.getLong(_cursorIndexOfJoinedDate);
            final Long _tmpLastWorkedDate;
            if (_cursor.isNull(_cursorIndexOfLastWorkedDate)) {
              _tmpLastWorkedDate = null;
            } else {
              _tmpLastWorkedDate = _cursor.getLong(_cursorIndexOfLastWorkedDate);
            }
            final String _tmpEmergencyContact;
            _tmpEmergencyContact = _cursor.getString(_cursorIndexOfEmergencyContact);
            final String _tmpAddress;
            _tmpAddress = _cursor.getString(_cursorIndexOfAddress);
            final List<String> _tmpWorkHistory;
            final String _tmp_3;
            _tmp_3 = _cursor.getString(_cursorIndexOfWorkHistory);
            _tmpWorkHistory = __converters.toStringList(_tmp_3);
            final String _tmpApprovedBy;
            _tmpApprovedBy = _cursor.getString(_cursorIndexOfApprovedBy);
            _result = new Worker(_tmpWorkerId,_tmpName,_tmpPhoneNumber,_tmpPhotoUrl,_tmpSkillType,_tmpIsVerified,_tmpAllowedFlats,_tmpAllowedTimings,_tmpRating,_tmpTotalRatings,_tmpMonthlyPrice,_tmpHourlyRate,_tmpIdProofUrl,_tmpIsActive,_tmpJoinedDate,_tmpLastWorkedDate,_tmpEmergencyContact,_tmpAddress,_tmpWorkHistory,_tmpApprovedBy);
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
  public Object getWorkerByPhone(final String phone,
      final Continuation<? super Worker> $completion) {
    final String _sql = "SELECT * FROM workers WHERE phoneNumber = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindString(_argIndex, phone);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<Worker>() {
      @Override
      @Nullable
      public Worker call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfWorkerId = CursorUtil.getColumnIndexOrThrow(_cursor, "workerId");
          final int _cursorIndexOfName = CursorUtil.getColumnIndexOrThrow(_cursor, "name");
          final int _cursorIndexOfPhoneNumber = CursorUtil.getColumnIndexOrThrow(_cursor, "phoneNumber");
          final int _cursorIndexOfPhotoUrl = CursorUtil.getColumnIndexOrThrow(_cursor, "photoUrl");
          final int _cursorIndexOfSkillType = CursorUtil.getColumnIndexOrThrow(_cursor, "skillType");
          final int _cursorIndexOfIsVerified = CursorUtil.getColumnIndexOrThrow(_cursor, "isVerified");
          final int _cursorIndexOfAllowedFlats = CursorUtil.getColumnIndexOrThrow(_cursor, "allowedFlats");
          final int _cursorIndexOfAllowedTimings = CursorUtil.getColumnIndexOrThrow(_cursor, "allowedTimings");
          final int _cursorIndexOfRating = CursorUtil.getColumnIndexOrThrow(_cursor, "rating");
          final int _cursorIndexOfTotalRatings = CursorUtil.getColumnIndexOrThrow(_cursor, "totalRatings");
          final int _cursorIndexOfMonthlyPrice = CursorUtil.getColumnIndexOrThrow(_cursor, "monthlyPrice");
          final int _cursorIndexOfHourlyRate = CursorUtil.getColumnIndexOrThrow(_cursor, "hourlyRate");
          final int _cursorIndexOfIdProofUrl = CursorUtil.getColumnIndexOrThrow(_cursor, "idProofUrl");
          final int _cursorIndexOfIsActive = CursorUtil.getColumnIndexOrThrow(_cursor, "isActive");
          final int _cursorIndexOfJoinedDate = CursorUtil.getColumnIndexOrThrow(_cursor, "joinedDate");
          final int _cursorIndexOfLastWorkedDate = CursorUtil.getColumnIndexOrThrow(_cursor, "lastWorkedDate");
          final int _cursorIndexOfEmergencyContact = CursorUtil.getColumnIndexOrThrow(_cursor, "emergencyContact");
          final int _cursorIndexOfAddress = CursorUtil.getColumnIndexOrThrow(_cursor, "address");
          final int _cursorIndexOfWorkHistory = CursorUtil.getColumnIndexOrThrow(_cursor, "workHistory");
          final int _cursorIndexOfApprovedBy = CursorUtil.getColumnIndexOrThrow(_cursor, "approvedBy");
          final Worker _result;
          if (_cursor.moveToFirst()) {
            final String _tmpWorkerId;
            _tmpWorkerId = _cursor.getString(_cursorIndexOfWorkerId);
            final String _tmpName;
            _tmpName = _cursor.getString(_cursorIndexOfName);
            final String _tmpPhoneNumber;
            _tmpPhoneNumber = _cursor.getString(_cursorIndexOfPhoneNumber);
            final String _tmpPhotoUrl;
            _tmpPhotoUrl = _cursor.getString(_cursorIndexOfPhotoUrl);
            final WorkerSkill _tmpSkillType;
            _tmpSkillType = __WorkerSkill_stringToEnum(_cursor.getString(_cursorIndexOfSkillType));
            final boolean _tmpIsVerified;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfIsVerified);
            _tmpIsVerified = _tmp != 0;
            final List<String> _tmpAllowedFlats;
            final String _tmp_1;
            _tmp_1 = _cursor.getString(_cursorIndexOfAllowedFlats);
            _tmpAllowedFlats = __converters.toStringList(_tmp_1);
            final String _tmpAllowedTimings;
            _tmpAllowedTimings = _cursor.getString(_cursorIndexOfAllowedTimings);
            final float _tmpRating;
            _tmpRating = _cursor.getFloat(_cursorIndexOfRating);
            final int _tmpTotalRatings;
            _tmpTotalRatings = _cursor.getInt(_cursorIndexOfTotalRatings);
            final double _tmpMonthlyPrice;
            _tmpMonthlyPrice = _cursor.getDouble(_cursorIndexOfMonthlyPrice);
            final double _tmpHourlyRate;
            _tmpHourlyRate = _cursor.getDouble(_cursorIndexOfHourlyRate);
            final String _tmpIdProofUrl;
            _tmpIdProofUrl = _cursor.getString(_cursorIndexOfIdProofUrl);
            final boolean _tmpIsActive;
            final int _tmp_2;
            _tmp_2 = _cursor.getInt(_cursorIndexOfIsActive);
            _tmpIsActive = _tmp_2 != 0;
            final long _tmpJoinedDate;
            _tmpJoinedDate = _cursor.getLong(_cursorIndexOfJoinedDate);
            final Long _tmpLastWorkedDate;
            if (_cursor.isNull(_cursorIndexOfLastWorkedDate)) {
              _tmpLastWorkedDate = null;
            } else {
              _tmpLastWorkedDate = _cursor.getLong(_cursorIndexOfLastWorkedDate);
            }
            final String _tmpEmergencyContact;
            _tmpEmergencyContact = _cursor.getString(_cursorIndexOfEmergencyContact);
            final String _tmpAddress;
            _tmpAddress = _cursor.getString(_cursorIndexOfAddress);
            final List<String> _tmpWorkHistory;
            final String _tmp_3;
            _tmp_3 = _cursor.getString(_cursorIndexOfWorkHistory);
            _tmpWorkHistory = __converters.toStringList(_tmp_3);
            final String _tmpApprovedBy;
            _tmpApprovedBy = _cursor.getString(_cursorIndexOfApprovedBy);
            _result = new Worker(_tmpWorkerId,_tmpName,_tmpPhoneNumber,_tmpPhotoUrl,_tmpSkillType,_tmpIsVerified,_tmpAllowedFlats,_tmpAllowedTimings,_tmpRating,_tmpTotalRatings,_tmpMonthlyPrice,_tmpHourlyRate,_tmpIdProofUrl,_tmpIsActive,_tmpJoinedDate,_tmpLastWorkedDate,_tmpEmergencyContact,_tmpAddress,_tmpWorkHistory,_tmpApprovedBy);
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
}
