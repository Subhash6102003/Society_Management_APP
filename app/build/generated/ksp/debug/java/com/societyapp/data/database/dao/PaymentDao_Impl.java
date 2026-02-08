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
import com.societyapp.data.models.Payment;
import com.societyapp.data.models.PaymentStatus;
import com.societyapp.data.models.PaymentType;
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
public final class PaymentDao_Impl implements PaymentDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<Payment> __insertionAdapterOfPayment;

  private final EntityDeletionOrUpdateAdapter<Payment> __deletionAdapterOfPayment;

  private final EntityDeletionOrUpdateAdapter<Payment> __updateAdapterOfPayment;

  private final SharedSQLiteStatement __preparedStmtOfMarkPaymentPaid;

  private final SharedSQLiteStatement __preparedStmtOfClearAllPayments;

  public PaymentDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfPayment = new EntityInsertionAdapter<Payment>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `payments` (`paymentId`,`userId`,`flatNo`,`tower`,`amount`,`paymentType`,`month`,`year`,`status`,`dueDate`,`paidDate`,`paymentMethod`,`transactionId`,`receiptUrl`,`lateFee`,`description`,`createdAt`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final Payment entity) {
        statement.bindString(1, entity.getPaymentId());
        statement.bindString(2, entity.getUserId());
        statement.bindString(3, entity.getFlatNo());
        statement.bindString(4, entity.getTower());
        statement.bindDouble(5, entity.getAmount());
        statement.bindString(6, __PaymentType_enumToString(entity.getPaymentType()));
        statement.bindString(7, entity.getMonth());
        statement.bindLong(8, entity.getYear());
        statement.bindString(9, __PaymentStatus_enumToString(entity.getStatus()));
        statement.bindLong(10, entity.getDueDate());
        if (entity.getPaidDate() == null) {
          statement.bindNull(11);
        } else {
          statement.bindLong(11, entity.getPaidDate());
        }
        statement.bindString(12, entity.getPaymentMethod());
        statement.bindString(13, entity.getTransactionId());
        statement.bindString(14, entity.getReceiptUrl());
        statement.bindDouble(15, entity.getLateFee());
        statement.bindString(16, entity.getDescription());
        statement.bindLong(17, entity.getCreatedAt());
      }
    };
    this.__deletionAdapterOfPayment = new EntityDeletionOrUpdateAdapter<Payment>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "DELETE FROM `payments` WHERE `paymentId` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final Payment entity) {
        statement.bindString(1, entity.getPaymentId());
      }
    };
    this.__updateAdapterOfPayment = new EntityDeletionOrUpdateAdapter<Payment>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "UPDATE OR ABORT `payments` SET `paymentId` = ?,`userId` = ?,`flatNo` = ?,`tower` = ?,`amount` = ?,`paymentType` = ?,`month` = ?,`year` = ?,`status` = ?,`dueDate` = ?,`paidDate` = ?,`paymentMethod` = ?,`transactionId` = ?,`receiptUrl` = ?,`lateFee` = ?,`description` = ?,`createdAt` = ? WHERE `paymentId` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final Payment entity) {
        statement.bindString(1, entity.getPaymentId());
        statement.bindString(2, entity.getUserId());
        statement.bindString(3, entity.getFlatNo());
        statement.bindString(4, entity.getTower());
        statement.bindDouble(5, entity.getAmount());
        statement.bindString(6, __PaymentType_enumToString(entity.getPaymentType()));
        statement.bindString(7, entity.getMonth());
        statement.bindLong(8, entity.getYear());
        statement.bindString(9, __PaymentStatus_enumToString(entity.getStatus()));
        statement.bindLong(10, entity.getDueDate());
        if (entity.getPaidDate() == null) {
          statement.bindNull(11);
        } else {
          statement.bindLong(11, entity.getPaidDate());
        }
        statement.bindString(12, entity.getPaymentMethod());
        statement.bindString(13, entity.getTransactionId());
        statement.bindString(14, entity.getReceiptUrl());
        statement.bindDouble(15, entity.getLateFee());
        statement.bindString(16, entity.getDescription());
        statement.bindLong(17, entity.getCreatedAt());
        statement.bindString(18, entity.getPaymentId());
      }
    };
    this.__preparedStmtOfMarkPaymentPaid = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "UPDATE payments SET status = ?, paidDate = ?, transactionId = ? WHERE paymentId = ?";
        return _query;
      }
    };
    this.__preparedStmtOfClearAllPayments = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "DELETE FROM payments";
        return _query;
      }
    };
  }

  @Override
  public Object insertPayment(final Payment payment, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __insertionAdapterOfPayment.insert(payment);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object deletePayment(final Payment payment, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __deletionAdapterOfPayment.handle(payment);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object updatePayment(final Payment payment, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __updateAdapterOfPayment.handle(payment);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object markPaymentPaid(final String paymentId, final PaymentStatus status,
      final long paidDate, final String transactionId,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfMarkPaymentPaid.acquire();
        int _argIndex = 1;
        _stmt.bindString(_argIndex, __PaymentStatus_enumToString(status));
        _argIndex = 2;
        _stmt.bindLong(_argIndex, paidDate);
        _argIndex = 3;
        _stmt.bindString(_argIndex, transactionId);
        _argIndex = 4;
        _stmt.bindString(_argIndex, paymentId);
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
          __preparedStmtOfMarkPaymentPaid.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Object clearAllPayments(final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfClearAllPayments.acquire();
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
          __preparedStmtOfClearAllPayments.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Flow<List<Payment>> getPaymentsByUser(final String userId) {
    final String _sql = "SELECT * FROM payments WHERE userId = ? ORDER BY createdAt DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindString(_argIndex, userId);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"payments"}, new Callable<List<Payment>>() {
      @Override
      @NonNull
      public List<Payment> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfPaymentId = CursorUtil.getColumnIndexOrThrow(_cursor, "paymentId");
          final int _cursorIndexOfUserId = CursorUtil.getColumnIndexOrThrow(_cursor, "userId");
          final int _cursorIndexOfFlatNo = CursorUtil.getColumnIndexOrThrow(_cursor, "flatNo");
          final int _cursorIndexOfTower = CursorUtil.getColumnIndexOrThrow(_cursor, "tower");
          final int _cursorIndexOfAmount = CursorUtil.getColumnIndexOrThrow(_cursor, "amount");
          final int _cursorIndexOfPaymentType = CursorUtil.getColumnIndexOrThrow(_cursor, "paymentType");
          final int _cursorIndexOfMonth = CursorUtil.getColumnIndexOrThrow(_cursor, "month");
          final int _cursorIndexOfYear = CursorUtil.getColumnIndexOrThrow(_cursor, "year");
          final int _cursorIndexOfStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "status");
          final int _cursorIndexOfDueDate = CursorUtil.getColumnIndexOrThrow(_cursor, "dueDate");
          final int _cursorIndexOfPaidDate = CursorUtil.getColumnIndexOrThrow(_cursor, "paidDate");
          final int _cursorIndexOfPaymentMethod = CursorUtil.getColumnIndexOrThrow(_cursor, "paymentMethod");
          final int _cursorIndexOfTransactionId = CursorUtil.getColumnIndexOrThrow(_cursor, "transactionId");
          final int _cursorIndexOfReceiptUrl = CursorUtil.getColumnIndexOrThrow(_cursor, "receiptUrl");
          final int _cursorIndexOfLateFee = CursorUtil.getColumnIndexOrThrow(_cursor, "lateFee");
          final int _cursorIndexOfDescription = CursorUtil.getColumnIndexOrThrow(_cursor, "description");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
          final List<Payment> _result = new ArrayList<Payment>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final Payment _item;
            final String _tmpPaymentId;
            _tmpPaymentId = _cursor.getString(_cursorIndexOfPaymentId);
            final String _tmpUserId;
            _tmpUserId = _cursor.getString(_cursorIndexOfUserId);
            final String _tmpFlatNo;
            _tmpFlatNo = _cursor.getString(_cursorIndexOfFlatNo);
            final String _tmpTower;
            _tmpTower = _cursor.getString(_cursorIndexOfTower);
            final double _tmpAmount;
            _tmpAmount = _cursor.getDouble(_cursorIndexOfAmount);
            final PaymentType _tmpPaymentType;
            _tmpPaymentType = __PaymentType_stringToEnum(_cursor.getString(_cursorIndexOfPaymentType));
            final String _tmpMonth;
            _tmpMonth = _cursor.getString(_cursorIndexOfMonth);
            final int _tmpYear;
            _tmpYear = _cursor.getInt(_cursorIndexOfYear);
            final PaymentStatus _tmpStatus;
            _tmpStatus = __PaymentStatus_stringToEnum(_cursor.getString(_cursorIndexOfStatus));
            final long _tmpDueDate;
            _tmpDueDate = _cursor.getLong(_cursorIndexOfDueDate);
            final Long _tmpPaidDate;
            if (_cursor.isNull(_cursorIndexOfPaidDate)) {
              _tmpPaidDate = null;
            } else {
              _tmpPaidDate = _cursor.getLong(_cursorIndexOfPaidDate);
            }
            final String _tmpPaymentMethod;
            _tmpPaymentMethod = _cursor.getString(_cursorIndexOfPaymentMethod);
            final String _tmpTransactionId;
            _tmpTransactionId = _cursor.getString(_cursorIndexOfTransactionId);
            final String _tmpReceiptUrl;
            _tmpReceiptUrl = _cursor.getString(_cursorIndexOfReceiptUrl);
            final double _tmpLateFee;
            _tmpLateFee = _cursor.getDouble(_cursorIndexOfLateFee);
            final String _tmpDescription;
            _tmpDescription = _cursor.getString(_cursorIndexOfDescription);
            final long _tmpCreatedAt;
            _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
            _item = new Payment(_tmpPaymentId,_tmpUserId,_tmpFlatNo,_tmpTower,_tmpAmount,_tmpPaymentType,_tmpMonth,_tmpYear,_tmpStatus,_tmpDueDate,_tmpPaidDate,_tmpPaymentMethod,_tmpTransactionId,_tmpReceiptUrl,_tmpLateFee,_tmpDescription,_tmpCreatedAt);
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
  public Flow<List<Payment>> getPaymentsByFlat(final String flatNo, final String tower) {
    final String _sql = "SELECT * FROM payments WHERE flatNo = ? AND tower = ? ORDER BY createdAt DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 2);
    int _argIndex = 1;
    _statement.bindString(_argIndex, flatNo);
    _argIndex = 2;
    _statement.bindString(_argIndex, tower);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"payments"}, new Callable<List<Payment>>() {
      @Override
      @NonNull
      public List<Payment> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfPaymentId = CursorUtil.getColumnIndexOrThrow(_cursor, "paymentId");
          final int _cursorIndexOfUserId = CursorUtil.getColumnIndexOrThrow(_cursor, "userId");
          final int _cursorIndexOfFlatNo = CursorUtil.getColumnIndexOrThrow(_cursor, "flatNo");
          final int _cursorIndexOfTower = CursorUtil.getColumnIndexOrThrow(_cursor, "tower");
          final int _cursorIndexOfAmount = CursorUtil.getColumnIndexOrThrow(_cursor, "amount");
          final int _cursorIndexOfPaymentType = CursorUtil.getColumnIndexOrThrow(_cursor, "paymentType");
          final int _cursorIndexOfMonth = CursorUtil.getColumnIndexOrThrow(_cursor, "month");
          final int _cursorIndexOfYear = CursorUtil.getColumnIndexOrThrow(_cursor, "year");
          final int _cursorIndexOfStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "status");
          final int _cursorIndexOfDueDate = CursorUtil.getColumnIndexOrThrow(_cursor, "dueDate");
          final int _cursorIndexOfPaidDate = CursorUtil.getColumnIndexOrThrow(_cursor, "paidDate");
          final int _cursorIndexOfPaymentMethod = CursorUtil.getColumnIndexOrThrow(_cursor, "paymentMethod");
          final int _cursorIndexOfTransactionId = CursorUtil.getColumnIndexOrThrow(_cursor, "transactionId");
          final int _cursorIndexOfReceiptUrl = CursorUtil.getColumnIndexOrThrow(_cursor, "receiptUrl");
          final int _cursorIndexOfLateFee = CursorUtil.getColumnIndexOrThrow(_cursor, "lateFee");
          final int _cursorIndexOfDescription = CursorUtil.getColumnIndexOrThrow(_cursor, "description");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
          final List<Payment> _result = new ArrayList<Payment>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final Payment _item;
            final String _tmpPaymentId;
            _tmpPaymentId = _cursor.getString(_cursorIndexOfPaymentId);
            final String _tmpUserId;
            _tmpUserId = _cursor.getString(_cursorIndexOfUserId);
            final String _tmpFlatNo;
            _tmpFlatNo = _cursor.getString(_cursorIndexOfFlatNo);
            final String _tmpTower;
            _tmpTower = _cursor.getString(_cursorIndexOfTower);
            final double _tmpAmount;
            _tmpAmount = _cursor.getDouble(_cursorIndexOfAmount);
            final PaymentType _tmpPaymentType;
            _tmpPaymentType = __PaymentType_stringToEnum(_cursor.getString(_cursorIndexOfPaymentType));
            final String _tmpMonth;
            _tmpMonth = _cursor.getString(_cursorIndexOfMonth);
            final int _tmpYear;
            _tmpYear = _cursor.getInt(_cursorIndexOfYear);
            final PaymentStatus _tmpStatus;
            _tmpStatus = __PaymentStatus_stringToEnum(_cursor.getString(_cursorIndexOfStatus));
            final long _tmpDueDate;
            _tmpDueDate = _cursor.getLong(_cursorIndexOfDueDate);
            final Long _tmpPaidDate;
            if (_cursor.isNull(_cursorIndexOfPaidDate)) {
              _tmpPaidDate = null;
            } else {
              _tmpPaidDate = _cursor.getLong(_cursorIndexOfPaidDate);
            }
            final String _tmpPaymentMethod;
            _tmpPaymentMethod = _cursor.getString(_cursorIndexOfPaymentMethod);
            final String _tmpTransactionId;
            _tmpTransactionId = _cursor.getString(_cursorIndexOfTransactionId);
            final String _tmpReceiptUrl;
            _tmpReceiptUrl = _cursor.getString(_cursorIndexOfReceiptUrl);
            final double _tmpLateFee;
            _tmpLateFee = _cursor.getDouble(_cursorIndexOfLateFee);
            final String _tmpDescription;
            _tmpDescription = _cursor.getString(_cursorIndexOfDescription);
            final long _tmpCreatedAt;
            _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
            _item = new Payment(_tmpPaymentId,_tmpUserId,_tmpFlatNo,_tmpTower,_tmpAmount,_tmpPaymentType,_tmpMonth,_tmpYear,_tmpStatus,_tmpDueDate,_tmpPaidDate,_tmpPaymentMethod,_tmpTransactionId,_tmpReceiptUrl,_tmpLateFee,_tmpDescription,_tmpCreatedAt);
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
  public Flow<List<Payment>> getPaymentsByStatus(final PaymentStatus status) {
    final String _sql = "SELECT * FROM payments WHERE status = ? ORDER BY dueDate ASC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindString(_argIndex, __PaymentStatus_enumToString(status));
    return CoroutinesRoom.createFlow(__db, false, new String[] {"payments"}, new Callable<List<Payment>>() {
      @Override
      @NonNull
      public List<Payment> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfPaymentId = CursorUtil.getColumnIndexOrThrow(_cursor, "paymentId");
          final int _cursorIndexOfUserId = CursorUtil.getColumnIndexOrThrow(_cursor, "userId");
          final int _cursorIndexOfFlatNo = CursorUtil.getColumnIndexOrThrow(_cursor, "flatNo");
          final int _cursorIndexOfTower = CursorUtil.getColumnIndexOrThrow(_cursor, "tower");
          final int _cursorIndexOfAmount = CursorUtil.getColumnIndexOrThrow(_cursor, "amount");
          final int _cursorIndexOfPaymentType = CursorUtil.getColumnIndexOrThrow(_cursor, "paymentType");
          final int _cursorIndexOfMonth = CursorUtil.getColumnIndexOrThrow(_cursor, "month");
          final int _cursorIndexOfYear = CursorUtil.getColumnIndexOrThrow(_cursor, "year");
          final int _cursorIndexOfStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "status");
          final int _cursorIndexOfDueDate = CursorUtil.getColumnIndexOrThrow(_cursor, "dueDate");
          final int _cursorIndexOfPaidDate = CursorUtil.getColumnIndexOrThrow(_cursor, "paidDate");
          final int _cursorIndexOfPaymentMethod = CursorUtil.getColumnIndexOrThrow(_cursor, "paymentMethod");
          final int _cursorIndexOfTransactionId = CursorUtil.getColumnIndexOrThrow(_cursor, "transactionId");
          final int _cursorIndexOfReceiptUrl = CursorUtil.getColumnIndexOrThrow(_cursor, "receiptUrl");
          final int _cursorIndexOfLateFee = CursorUtil.getColumnIndexOrThrow(_cursor, "lateFee");
          final int _cursorIndexOfDescription = CursorUtil.getColumnIndexOrThrow(_cursor, "description");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
          final List<Payment> _result = new ArrayList<Payment>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final Payment _item;
            final String _tmpPaymentId;
            _tmpPaymentId = _cursor.getString(_cursorIndexOfPaymentId);
            final String _tmpUserId;
            _tmpUserId = _cursor.getString(_cursorIndexOfUserId);
            final String _tmpFlatNo;
            _tmpFlatNo = _cursor.getString(_cursorIndexOfFlatNo);
            final String _tmpTower;
            _tmpTower = _cursor.getString(_cursorIndexOfTower);
            final double _tmpAmount;
            _tmpAmount = _cursor.getDouble(_cursorIndexOfAmount);
            final PaymentType _tmpPaymentType;
            _tmpPaymentType = __PaymentType_stringToEnum(_cursor.getString(_cursorIndexOfPaymentType));
            final String _tmpMonth;
            _tmpMonth = _cursor.getString(_cursorIndexOfMonth);
            final int _tmpYear;
            _tmpYear = _cursor.getInt(_cursorIndexOfYear);
            final PaymentStatus _tmpStatus;
            _tmpStatus = __PaymentStatus_stringToEnum(_cursor.getString(_cursorIndexOfStatus));
            final long _tmpDueDate;
            _tmpDueDate = _cursor.getLong(_cursorIndexOfDueDate);
            final Long _tmpPaidDate;
            if (_cursor.isNull(_cursorIndexOfPaidDate)) {
              _tmpPaidDate = null;
            } else {
              _tmpPaidDate = _cursor.getLong(_cursorIndexOfPaidDate);
            }
            final String _tmpPaymentMethod;
            _tmpPaymentMethod = _cursor.getString(_cursorIndexOfPaymentMethod);
            final String _tmpTransactionId;
            _tmpTransactionId = _cursor.getString(_cursorIndexOfTransactionId);
            final String _tmpReceiptUrl;
            _tmpReceiptUrl = _cursor.getString(_cursorIndexOfReceiptUrl);
            final double _tmpLateFee;
            _tmpLateFee = _cursor.getDouble(_cursorIndexOfLateFee);
            final String _tmpDescription;
            _tmpDescription = _cursor.getString(_cursorIndexOfDescription);
            final long _tmpCreatedAt;
            _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
            _item = new Payment(_tmpPaymentId,_tmpUserId,_tmpFlatNo,_tmpTower,_tmpAmount,_tmpPaymentType,_tmpMonth,_tmpYear,_tmpStatus,_tmpDueDate,_tmpPaidDate,_tmpPaymentMethod,_tmpTransactionId,_tmpReceiptUrl,_tmpLateFee,_tmpDescription,_tmpCreatedAt);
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
  public Flow<List<Payment>> getPaymentsByType(final PaymentType type) {
    final String _sql = "SELECT * FROM payments WHERE paymentType = ? ORDER BY createdAt DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindString(_argIndex, __PaymentType_enumToString(type));
    return CoroutinesRoom.createFlow(__db, false, new String[] {"payments"}, new Callable<List<Payment>>() {
      @Override
      @NonNull
      public List<Payment> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfPaymentId = CursorUtil.getColumnIndexOrThrow(_cursor, "paymentId");
          final int _cursorIndexOfUserId = CursorUtil.getColumnIndexOrThrow(_cursor, "userId");
          final int _cursorIndexOfFlatNo = CursorUtil.getColumnIndexOrThrow(_cursor, "flatNo");
          final int _cursorIndexOfTower = CursorUtil.getColumnIndexOrThrow(_cursor, "tower");
          final int _cursorIndexOfAmount = CursorUtil.getColumnIndexOrThrow(_cursor, "amount");
          final int _cursorIndexOfPaymentType = CursorUtil.getColumnIndexOrThrow(_cursor, "paymentType");
          final int _cursorIndexOfMonth = CursorUtil.getColumnIndexOrThrow(_cursor, "month");
          final int _cursorIndexOfYear = CursorUtil.getColumnIndexOrThrow(_cursor, "year");
          final int _cursorIndexOfStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "status");
          final int _cursorIndexOfDueDate = CursorUtil.getColumnIndexOrThrow(_cursor, "dueDate");
          final int _cursorIndexOfPaidDate = CursorUtil.getColumnIndexOrThrow(_cursor, "paidDate");
          final int _cursorIndexOfPaymentMethod = CursorUtil.getColumnIndexOrThrow(_cursor, "paymentMethod");
          final int _cursorIndexOfTransactionId = CursorUtil.getColumnIndexOrThrow(_cursor, "transactionId");
          final int _cursorIndexOfReceiptUrl = CursorUtil.getColumnIndexOrThrow(_cursor, "receiptUrl");
          final int _cursorIndexOfLateFee = CursorUtil.getColumnIndexOrThrow(_cursor, "lateFee");
          final int _cursorIndexOfDescription = CursorUtil.getColumnIndexOrThrow(_cursor, "description");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
          final List<Payment> _result = new ArrayList<Payment>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final Payment _item;
            final String _tmpPaymentId;
            _tmpPaymentId = _cursor.getString(_cursorIndexOfPaymentId);
            final String _tmpUserId;
            _tmpUserId = _cursor.getString(_cursorIndexOfUserId);
            final String _tmpFlatNo;
            _tmpFlatNo = _cursor.getString(_cursorIndexOfFlatNo);
            final String _tmpTower;
            _tmpTower = _cursor.getString(_cursorIndexOfTower);
            final double _tmpAmount;
            _tmpAmount = _cursor.getDouble(_cursorIndexOfAmount);
            final PaymentType _tmpPaymentType;
            _tmpPaymentType = __PaymentType_stringToEnum(_cursor.getString(_cursorIndexOfPaymentType));
            final String _tmpMonth;
            _tmpMonth = _cursor.getString(_cursorIndexOfMonth);
            final int _tmpYear;
            _tmpYear = _cursor.getInt(_cursorIndexOfYear);
            final PaymentStatus _tmpStatus;
            _tmpStatus = __PaymentStatus_stringToEnum(_cursor.getString(_cursorIndexOfStatus));
            final long _tmpDueDate;
            _tmpDueDate = _cursor.getLong(_cursorIndexOfDueDate);
            final Long _tmpPaidDate;
            if (_cursor.isNull(_cursorIndexOfPaidDate)) {
              _tmpPaidDate = null;
            } else {
              _tmpPaidDate = _cursor.getLong(_cursorIndexOfPaidDate);
            }
            final String _tmpPaymentMethod;
            _tmpPaymentMethod = _cursor.getString(_cursorIndexOfPaymentMethod);
            final String _tmpTransactionId;
            _tmpTransactionId = _cursor.getString(_cursorIndexOfTransactionId);
            final String _tmpReceiptUrl;
            _tmpReceiptUrl = _cursor.getString(_cursorIndexOfReceiptUrl);
            final double _tmpLateFee;
            _tmpLateFee = _cursor.getDouble(_cursorIndexOfLateFee);
            final String _tmpDescription;
            _tmpDescription = _cursor.getString(_cursorIndexOfDescription);
            final long _tmpCreatedAt;
            _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
            _item = new Payment(_tmpPaymentId,_tmpUserId,_tmpFlatNo,_tmpTower,_tmpAmount,_tmpPaymentType,_tmpMonth,_tmpYear,_tmpStatus,_tmpDueDate,_tmpPaidDate,_tmpPaymentMethod,_tmpTransactionId,_tmpReceiptUrl,_tmpLateFee,_tmpDescription,_tmpCreatedAt);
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
  public Object getPaymentById(final String paymentId,
      final Continuation<? super Payment> $completion) {
    final String _sql = "SELECT * FROM payments WHERE paymentId = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindString(_argIndex, paymentId);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<Payment>() {
      @Override
      @Nullable
      public Payment call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfPaymentId = CursorUtil.getColumnIndexOrThrow(_cursor, "paymentId");
          final int _cursorIndexOfUserId = CursorUtil.getColumnIndexOrThrow(_cursor, "userId");
          final int _cursorIndexOfFlatNo = CursorUtil.getColumnIndexOrThrow(_cursor, "flatNo");
          final int _cursorIndexOfTower = CursorUtil.getColumnIndexOrThrow(_cursor, "tower");
          final int _cursorIndexOfAmount = CursorUtil.getColumnIndexOrThrow(_cursor, "amount");
          final int _cursorIndexOfPaymentType = CursorUtil.getColumnIndexOrThrow(_cursor, "paymentType");
          final int _cursorIndexOfMonth = CursorUtil.getColumnIndexOrThrow(_cursor, "month");
          final int _cursorIndexOfYear = CursorUtil.getColumnIndexOrThrow(_cursor, "year");
          final int _cursorIndexOfStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "status");
          final int _cursorIndexOfDueDate = CursorUtil.getColumnIndexOrThrow(_cursor, "dueDate");
          final int _cursorIndexOfPaidDate = CursorUtil.getColumnIndexOrThrow(_cursor, "paidDate");
          final int _cursorIndexOfPaymentMethod = CursorUtil.getColumnIndexOrThrow(_cursor, "paymentMethod");
          final int _cursorIndexOfTransactionId = CursorUtil.getColumnIndexOrThrow(_cursor, "transactionId");
          final int _cursorIndexOfReceiptUrl = CursorUtil.getColumnIndexOrThrow(_cursor, "receiptUrl");
          final int _cursorIndexOfLateFee = CursorUtil.getColumnIndexOrThrow(_cursor, "lateFee");
          final int _cursorIndexOfDescription = CursorUtil.getColumnIndexOrThrow(_cursor, "description");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
          final Payment _result;
          if (_cursor.moveToFirst()) {
            final String _tmpPaymentId;
            _tmpPaymentId = _cursor.getString(_cursorIndexOfPaymentId);
            final String _tmpUserId;
            _tmpUserId = _cursor.getString(_cursorIndexOfUserId);
            final String _tmpFlatNo;
            _tmpFlatNo = _cursor.getString(_cursorIndexOfFlatNo);
            final String _tmpTower;
            _tmpTower = _cursor.getString(_cursorIndexOfTower);
            final double _tmpAmount;
            _tmpAmount = _cursor.getDouble(_cursorIndexOfAmount);
            final PaymentType _tmpPaymentType;
            _tmpPaymentType = __PaymentType_stringToEnum(_cursor.getString(_cursorIndexOfPaymentType));
            final String _tmpMonth;
            _tmpMonth = _cursor.getString(_cursorIndexOfMonth);
            final int _tmpYear;
            _tmpYear = _cursor.getInt(_cursorIndexOfYear);
            final PaymentStatus _tmpStatus;
            _tmpStatus = __PaymentStatus_stringToEnum(_cursor.getString(_cursorIndexOfStatus));
            final long _tmpDueDate;
            _tmpDueDate = _cursor.getLong(_cursorIndexOfDueDate);
            final Long _tmpPaidDate;
            if (_cursor.isNull(_cursorIndexOfPaidDate)) {
              _tmpPaidDate = null;
            } else {
              _tmpPaidDate = _cursor.getLong(_cursorIndexOfPaidDate);
            }
            final String _tmpPaymentMethod;
            _tmpPaymentMethod = _cursor.getString(_cursorIndexOfPaymentMethod);
            final String _tmpTransactionId;
            _tmpTransactionId = _cursor.getString(_cursorIndexOfTransactionId);
            final String _tmpReceiptUrl;
            _tmpReceiptUrl = _cursor.getString(_cursorIndexOfReceiptUrl);
            final double _tmpLateFee;
            _tmpLateFee = _cursor.getDouble(_cursorIndexOfLateFee);
            final String _tmpDescription;
            _tmpDescription = _cursor.getString(_cursorIndexOfDescription);
            final long _tmpCreatedAt;
            _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
            _result = new Payment(_tmpPaymentId,_tmpUserId,_tmpFlatNo,_tmpTower,_tmpAmount,_tmpPaymentType,_tmpMonth,_tmpYear,_tmpStatus,_tmpDueDate,_tmpPaidDate,_tmpPaymentMethod,_tmpTransactionId,_tmpReceiptUrl,_tmpLateFee,_tmpDescription,_tmpCreatedAt);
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
  public Flow<List<Payment>> getOverduePayments(final long currentTime,
      final PaymentStatus status) {
    final String _sql = "SELECT * FROM payments WHERE dueDate < ? AND status = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 2);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, currentTime);
    _argIndex = 2;
    _statement.bindString(_argIndex, __PaymentStatus_enumToString(status));
    return CoroutinesRoom.createFlow(__db, false, new String[] {"payments"}, new Callable<List<Payment>>() {
      @Override
      @NonNull
      public List<Payment> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfPaymentId = CursorUtil.getColumnIndexOrThrow(_cursor, "paymentId");
          final int _cursorIndexOfUserId = CursorUtil.getColumnIndexOrThrow(_cursor, "userId");
          final int _cursorIndexOfFlatNo = CursorUtil.getColumnIndexOrThrow(_cursor, "flatNo");
          final int _cursorIndexOfTower = CursorUtil.getColumnIndexOrThrow(_cursor, "tower");
          final int _cursorIndexOfAmount = CursorUtil.getColumnIndexOrThrow(_cursor, "amount");
          final int _cursorIndexOfPaymentType = CursorUtil.getColumnIndexOrThrow(_cursor, "paymentType");
          final int _cursorIndexOfMonth = CursorUtil.getColumnIndexOrThrow(_cursor, "month");
          final int _cursorIndexOfYear = CursorUtil.getColumnIndexOrThrow(_cursor, "year");
          final int _cursorIndexOfStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "status");
          final int _cursorIndexOfDueDate = CursorUtil.getColumnIndexOrThrow(_cursor, "dueDate");
          final int _cursorIndexOfPaidDate = CursorUtil.getColumnIndexOrThrow(_cursor, "paidDate");
          final int _cursorIndexOfPaymentMethod = CursorUtil.getColumnIndexOrThrow(_cursor, "paymentMethod");
          final int _cursorIndexOfTransactionId = CursorUtil.getColumnIndexOrThrow(_cursor, "transactionId");
          final int _cursorIndexOfReceiptUrl = CursorUtil.getColumnIndexOrThrow(_cursor, "receiptUrl");
          final int _cursorIndexOfLateFee = CursorUtil.getColumnIndexOrThrow(_cursor, "lateFee");
          final int _cursorIndexOfDescription = CursorUtil.getColumnIndexOrThrow(_cursor, "description");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
          final List<Payment> _result = new ArrayList<Payment>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final Payment _item;
            final String _tmpPaymentId;
            _tmpPaymentId = _cursor.getString(_cursorIndexOfPaymentId);
            final String _tmpUserId;
            _tmpUserId = _cursor.getString(_cursorIndexOfUserId);
            final String _tmpFlatNo;
            _tmpFlatNo = _cursor.getString(_cursorIndexOfFlatNo);
            final String _tmpTower;
            _tmpTower = _cursor.getString(_cursorIndexOfTower);
            final double _tmpAmount;
            _tmpAmount = _cursor.getDouble(_cursorIndexOfAmount);
            final PaymentType _tmpPaymentType;
            _tmpPaymentType = __PaymentType_stringToEnum(_cursor.getString(_cursorIndexOfPaymentType));
            final String _tmpMonth;
            _tmpMonth = _cursor.getString(_cursorIndexOfMonth);
            final int _tmpYear;
            _tmpYear = _cursor.getInt(_cursorIndexOfYear);
            final PaymentStatus _tmpStatus;
            _tmpStatus = __PaymentStatus_stringToEnum(_cursor.getString(_cursorIndexOfStatus));
            final long _tmpDueDate;
            _tmpDueDate = _cursor.getLong(_cursorIndexOfDueDate);
            final Long _tmpPaidDate;
            if (_cursor.isNull(_cursorIndexOfPaidDate)) {
              _tmpPaidDate = null;
            } else {
              _tmpPaidDate = _cursor.getLong(_cursorIndexOfPaidDate);
            }
            final String _tmpPaymentMethod;
            _tmpPaymentMethod = _cursor.getString(_cursorIndexOfPaymentMethod);
            final String _tmpTransactionId;
            _tmpTransactionId = _cursor.getString(_cursorIndexOfTransactionId);
            final String _tmpReceiptUrl;
            _tmpReceiptUrl = _cursor.getString(_cursorIndexOfReceiptUrl);
            final double _tmpLateFee;
            _tmpLateFee = _cursor.getDouble(_cursorIndexOfLateFee);
            final String _tmpDescription;
            _tmpDescription = _cursor.getString(_cursorIndexOfDescription);
            final long _tmpCreatedAt;
            _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
            _item = new Payment(_tmpPaymentId,_tmpUserId,_tmpFlatNo,_tmpTower,_tmpAmount,_tmpPaymentType,_tmpMonth,_tmpYear,_tmpStatus,_tmpDueDate,_tmpPaidDate,_tmpPaymentMethod,_tmpTransactionId,_tmpReceiptUrl,_tmpLateFee,_tmpDescription,_tmpCreatedAt);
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

  private String __PaymentType_enumToString(@NonNull final PaymentType _value) {
    switch (_value) {
      case MAINTENANCE: return "MAINTENANCE";
      case AMENITY: return "AMENITY";
      case PENALTY: return "PENALTY";
      case SPECIAL_ASSESSMENT: return "SPECIAL_ASSESSMENT";
      case WORKER_FEE: return "WORKER_FEE";
      case OTHER: return "OTHER";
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

  private PaymentType __PaymentType_stringToEnum(@NonNull final String _value) {
    switch (_value) {
      case "MAINTENANCE": return PaymentType.MAINTENANCE;
      case "AMENITY": return PaymentType.AMENITY;
      case "PENALTY": return PaymentType.PENALTY;
      case "SPECIAL_ASSESSMENT": return PaymentType.SPECIAL_ASSESSMENT;
      case "WORKER_FEE": return PaymentType.WORKER_FEE;
      case "OTHER": return PaymentType.OTHER;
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
