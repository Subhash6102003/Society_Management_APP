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
import com.societyapp.data.models.Announcement;
import com.societyapp.data.models.AnnouncementCategory;
import com.societyapp.data.models.AnnouncementPriority;
import com.societyapp.data.models.UserRole;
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
public final class AnnouncementDao_Impl implements AnnouncementDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<Announcement> __insertionAdapterOfAnnouncement;

  private final Converters __converters = new Converters();

  private final EntityDeletionOrUpdateAdapter<Announcement> __deletionAdapterOfAnnouncement;

  private final EntityDeletionOrUpdateAdapter<Announcement> __updateAdapterOfAnnouncement;

  private final SharedSQLiteStatement __preparedStmtOfUpdateAnnouncementStatus;

  private final SharedSQLiteStatement __preparedStmtOfClearAllAnnouncements;

  public AnnouncementDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfAnnouncement = new EntityInsertionAdapter<Announcement>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `announcements` (`announcementId`,`title`,`message`,`priority`,`category`,`createdBy`,`targetAudience`,`imageUrl`,`isActive`,`expiryDate`,`createdAt`,`readBy`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final Announcement entity) {
        statement.bindString(1, entity.getAnnouncementId());
        statement.bindString(2, entity.getTitle());
        statement.bindString(3, entity.getMessage());
        statement.bindString(4, __AnnouncementPriority_enumToString(entity.getPriority()));
        statement.bindString(5, __AnnouncementCategory_enumToString(entity.getCategory()));
        statement.bindString(6, entity.getCreatedBy());
        final String _tmp = __converters.fromUserRoleList(entity.getTargetAudience());
        statement.bindString(7, _tmp);
        statement.bindString(8, entity.getImageUrl());
        final int _tmp_1 = entity.isActive() ? 1 : 0;
        statement.bindLong(9, _tmp_1);
        if (entity.getExpiryDate() == null) {
          statement.bindNull(10);
        } else {
          statement.bindLong(10, entity.getExpiryDate());
        }
        statement.bindLong(11, entity.getCreatedAt());
        final String _tmp_2 = __converters.fromStringList(entity.getReadBy());
        statement.bindString(12, _tmp_2);
      }
    };
    this.__deletionAdapterOfAnnouncement = new EntityDeletionOrUpdateAdapter<Announcement>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "DELETE FROM `announcements` WHERE `announcementId` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final Announcement entity) {
        statement.bindString(1, entity.getAnnouncementId());
      }
    };
    this.__updateAdapterOfAnnouncement = new EntityDeletionOrUpdateAdapter<Announcement>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "UPDATE OR ABORT `announcements` SET `announcementId` = ?,`title` = ?,`message` = ?,`priority` = ?,`category` = ?,`createdBy` = ?,`targetAudience` = ?,`imageUrl` = ?,`isActive` = ?,`expiryDate` = ?,`createdAt` = ?,`readBy` = ? WHERE `announcementId` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final Announcement entity) {
        statement.bindString(1, entity.getAnnouncementId());
        statement.bindString(2, entity.getTitle());
        statement.bindString(3, entity.getMessage());
        statement.bindString(4, __AnnouncementPriority_enumToString(entity.getPriority()));
        statement.bindString(5, __AnnouncementCategory_enumToString(entity.getCategory()));
        statement.bindString(6, entity.getCreatedBy());
        final String _tmp = __converters.fromUserRoleList(entity.getTargetAudience());
        statement.bindString(7, _tmp);
        statement.bindString(8, entity.getImageUrl());
        final int _tmp_1 = entity.isActive() ? 1 : 0;
        statement.bindLong(9, _tmp_1);
        if (entity.getExpiryDate() == null) {
          statement.bindNull(10);
        } else {
          statement.bindLong(10, entity.getExpiryDate());
        }
        statement.bindLong(11, entity.getCreatedAt());
        final String _tmp_2 = __converters.fromStringList(entity.getReadBy());
        statement.bindString(12, _tmp_2);
        statement.bindString(13, entity.getAnnouncementId());
      }
    };
    this.__preparedStmtOfUpdateAnnouncementStatus = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "UPDATE announcements SET isActive = ? WHERE announcementId = ?";
        return _query;
      }
    };
    this.__preparedStmtOfClearAllAnnouncements = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "DELETE FROM announcements";
        return _query;
      }
    };
  }

  @Override
  public Object insertAnnouncement(final Announcement announcement,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __insertionAdapterOfAnnouncement.insert(announcement);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object deleteAnnouncement(final Announcement announcement,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __deletionAdapterOfAnnouncement.handle(announcement);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object updateAnnouncement(final Announcement announcement,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __updateAdapterOfAnnouncement.handle(announcement);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object updateAnnouncementStatus(final String announcementId, final boolean isActive,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfUpdateAnnouncementStatus.acquire();
        int _argIndex = 1;
        final int _tmp = isActive ? 1 : 0;
        _stmt.bindLong(_argIndex, _tmp);
        _argIndex = 2;
        _stmt.bindString(_argIndex, announcementId);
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
          __preparedStmtOfUpdateAnnouncementStatus.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Object clearAllAnnouncements(final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfClearAllAnnouncements.acquire();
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
          __preparedStmtOfClearAllAnnouncements.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Flow<List<Announcement>> getAllActiveAnnouncements() {
    final String _sql = "SELECT * FROM announcements WHERE isActive = 1 ORDER BY createdAt DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"announcements"}, new Callable<List<Announcement>>() {
      @Override
      @NonNull
      public List<Announcement> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfAnnouncementId = CursorUtil.getColumnIndexOrThrow(_cursor, "announcementId");
          final int _cursorIndexOfTitle = CursorUtil.getColumnIndexOrThrow(_cursor, "title");
          final int _cursorIndexOfMessage = CursorUtil.getColumnIndexOrThrow(_cursor, "message");
          final int _cursorIndexOfPriority = CursorUtil.getColumnIndexOrThrow(_cursor, "priority");
          final int _cursorIndexOfCategory = CursorUtil.getColumnIndexOrThrow(_cursor, "category");
          final int _cursorIndexOfCreatedBy = CursorUtil.getColumnIndexOrThrow(_cursor, "createdBy");
          final int _cursorIndexOfTargetAudience = CursorUtil.getColumnIndexOrThrow(_cursor, "targetAudience");
          final int _cursorIndexOfImageUrl = CursorUtil.getColumnIndexOrThrow(_cursor, "imageUrl");
          final int _cursorIndexOfIsActive = CursorUtil.getColumnIndexOrThrow(_cursor, "isActive");
          final int _cursorIndexOfExpiryDate = CursorUtil.getColumnIndexOrThrow(_cursor, "expiryDate");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
          final int _cursorIndexOfReadBy = CursorUtil.getColumnIndexOrThrow(_cursor, "readBy");
          final List<Announcement> _result = new ArrayList<Announcement>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final Announcement _item;
            final String _tmpAnnouncementId;
            _tmpAnnouncementId = _cursor.getString(_cursorIndexOfAnnouncementId);
            final String _tmpTitle;
            _tmpTitle = _cursor.getString(_cursorIndexOfTitle);
            final String _tmpMessage;
            _tmpMessage = _cursor.getString(_cursorIndexOfMessage);
            final AnnouncementPriority _tmpPriority;
            _tmpPriority = __AnnouncementPriority_stringToEnum(_cursor.getString(_cursorIndexOfPriority));
            final AnnouncementCategory _tmpCategory;
            _tmpCategory = __AnnouncementCategory_stringToEnum(_cursor.getString(_cursorIndexOfCategory));
            final String _tmpCreatedBy;
            _tmpCreatedBy = _cursor.getString(_cursorIndexOfCreatedBy);
            final List<UserRole> _tmpTargetAudience;
            final String _tmp;
            _tmp = _cursor.getString(_cursorIndexOfTargetAudience);
            _tmpTargetAudience = __converters.toUserRoleList(_tmp);
            final String _tmpImageUrl;
            _tmpImageUrl = _cursor.getString(_cursorIndexOfImageUrl);
            final boolean _tmpIsActive;
            final int _tmp_1;
            _tmp_1 = _cursor.getInt(_cursorIndexOfIsActive);
            _tmpIsActive = _tmp_1 != 0;
            final Long _tmpExpiryDate;
            if (_cursor.isNull(_cursorIndexOfExpiryDate)) {
              _tmpExpiryDate = null;
            } else {
              _tmpExpiryDate = _cursor.getLong(_cursorIndexOfExpiryDate);
            }
            final long _tmpCreatedAt;
            _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
            final List<String> _tmpReadBy;
            final String _tmp_2;
            _tmp_2 = _cursor.getString(_cursorIndexOfReadBy);
            _tmpReadBy = __converters.toStringList(_tmp_2);
            _item = new Announcement(_tmpAnnouncementId,_tmpTitle,_tmpMessage,_tmpPriority,_tmpCategory,_tmpCreatedBy,_tmpTargetAudience,_tmpImageUrl,_tmpIsActive,_tmpExpiryDate,_tmpCreatedAt,_tmpReadBy);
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
  public Flow<List<Announcement>> getAnnouncementsByCategory(final AnnouncementCategory category) {
    final String _sql = "SELECT * FROM announcements WHERE category = ? AND isActive = 1 ORDER BY createdAt DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindString(_argIndex, __AnnouncementCategory_enumToString(category));
    return CoroutinesRoom.createFlow(__db, false, new String[] {"announcements"}, new Callable<List<Announcement>>() {
      @Override
      @NonNull
      public List<Announcement> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfAnnouncementId = CursorUtil.getColumnIndexOrThrow(_cursor, "announcementId");
          final int _cursorIndexOfTitle = CursorUtil.getColumnIndexOrThrow(_cursor, "title");
          final int _cursorIndexOfMessage = CursorUtil.getColumnIndexOrThrow(_cursor, "message");
          final int _cursorIndexOfPriority = CursorUtil.getColumnIndexOrThrow(_cursor, "priority");
          final int _cursorIndexOfCategory = CursorUtil.getColumnIndexOrThrow(_cursor, "category");
          final int _cursorIndexOfCreatedBy = CursorUtil.getColumnIndexOrThrow(_cursor, "createdBy");
          final int _cursorIndexOfTargetAudience = CursorUtil.getColumnIndexOrThrow(_cursor, "targetAudience");
          final int _cursorIndexOfImageUrl = CursorUtil.getColumnIndexOrThrow(_cursor, "imageUrl");
          final int _cursorIndexOfIsActive = CursorUtil.getColumnIndexOrThrow(_cursor, "isActive");
          final int _cursorIndexOfExpiryDate = CursorUtil.getColumnIndexOrThrow(_cursor, "expiryDate");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
          final int _cursorIndexOfReadBy = CursorUtil.getColumnIndexOrThrow(_cursor, "readBy");
          final List<Announcement> _result = new ArrayList<Announcement>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final Announcement _item;
            final String _tmpAnnouncementId;
            _tmpAnnouncementId = _cursor.getString(_cursorIndexOfAnnouncementId);
            final String _tmpTitle;
            _tmpTitle = _cursor.getString(_cursorIndexOfTitle);
            final String _tmpMessage;
            _tmpMessage = _cursor.getString(_cursorIndexOfMessage);
            final AnnouncementPriority _tmpPriority;
            _tmpPriority = __AnnouncementPriority_stringToEnum(_cursor.getString(_cursorIndexOfPriority));
            final AnnouncementCategory _tmpCategory;
            _tmpCategory = __AnnouncementCategory_stringToEnum(_cursor.getString(_cursorIndexOfCategory));
            final String _tmpCreatedBy;
            _tmpCreatedBy = _cursor.getString(_cursorIndexOfCreatedBy);
            final List<UserRole> _tmpTargetAudience;
            final String _tmp;
            _tmp = _cursor.getString(_cursorIndexOfTargetAudience);
            _tmpTargetAudience = __converters.toUserRoleList(_tmp);
            final String _tmpImageUrl;
            _tmpImageUrl = _cursor.getString(_cursorIndexOfImageUrl);
            final boolean _tmpIsActive;
            final int _tmp_1;
            _tmp_1 = _cursor.getInt(_cursorIndexOfIsActive);
            _tmpIsActive = _tmp_1 != 0;
            final Long _tmpExpiryDate;
            if (_cursor.isNull(_cursorIndexOfExpiryDate)) {
              _tmpExpiryDate = null;
            } else {
              _tmpExpiryDate = _cursor.getLong(_cursorIndexOfExpiryDate);
            }
            final long _tmpCreatedAt;
            _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
            final List<String> _tmpReadBy;
            final String _tmp_2;
            _tmp_2 = _cursor.getString(_cursorIndexOfReadBy);
            _tmpReadBy = __converters.toStringList(_tmp_2);
            _item = new Announcement(_tmpAnnouncementId,_tmpTitle,_tmpMessage,_tmpPriority,_tmpCategory,_tmpCreatedBy,_tmpTargetAudience,_tmpImageUrl,_tmpIsActive,_tmpExpiryDate,_tmpCreatedAt,_tmpReadBy);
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
  public Flow<List<Announcement>> getAnnouncementsByPriority(final AnnouncementPriority priority) {
    final String _sql = "SELECT * FROM announcements WHERE priority = ? AND isActive = 1 ORDER BY createdAt DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindString(_argIndex, __AnnouncementPriority_enumToString(priority));
    return CoroutinesRoom.createFlow(__db, false, new String[] {"announcements"}, new Callable<List<Announcement>>() {
      @Override
      @NonNull
      public List<Announcement> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfAnnouncementId = CursorUtil.getColumnIndexOrThrow(_cursor, "announcementId");
          final int _cursorIndexOfTitle = CursorUtil.getColumnIndexOrThrow(_cursor, "title");
          final int _cursorIndexOfMessage = CursorUtil.getColumnIndexOrThrow(_cursor, "message");
          final int _cursorIndexOfPriority = CursorUtil.getColumnIndexOrThrow(_cursor, "priority");
          final int _cursorIndexOfCategory = CursorUtil.getColumnIndexOrThrow(_cursor, "category");
          final int _cursorIndexOfCreatedBy = CursorUtil.getColumnIndexOrThrow(_cursor, "createdBy");
          final int _cursorIndexOfTargetAudience = CursorUtil.getColumnIndexOrThrow(_cursor, "targetAudience");
          final int _cursorIndexOfImageUrl = CursorUtil.getColumnIndexOrThrow(_cursor, "imageUrl");
          final int _cursorIndexOfIsActive = CursorUtil.getColumnIndexOrThrow(_cursor, "isActive");
          final int _cursorIndexOfExpiryDate = CursorUtil.getColumnIndexOrThrow(_cursor, "expiryDate");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
          final int _cursorIndexOfReadBy = CursorUtil.getColumnIndexOrThrow(_cursor, "readBy");
          final List<Announcement> _result = new ArrayList<Announcement>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final Announcement _item;
            final String _tmpAnnouncementId;
            _tmpAnnouncementId = _cursor.getString(_cursorIndexOfAnnouncementId);
            final String _tmpTitle;
            _tmpTitle = _cursor.getString(_cursorIndexOfTitle);
            final String _tmpMessage;
            _tmpMessage = _cursor.getString(_cursorIndexOfMessage);
            final AnnouncementPriority _tmpPriority;
            _tmpPriority = __AnnouncementPriority_stringToEnum(_cursor.getString(_cursorIndexOfPriority));
            final AnnouncementCategory _tmpCategory;
            _tmpCategory = __AnnouncementCategory_stringToEnum(_cursor.getString(_cursorIndexOfCategory));
            final String _tmpCreatedBy;
            _tmpCreatedBy = _cursor.getString(_cursorIndexOfCreatedBy);
            final List<UserRole> _tmpTargetAudience;
            final String _tmp;
            _tmp = _cursor.getString(_cursorIndexOfTargetAudience);
            _tmpTargetAudience = __converters.toUserRoleList(_tmp);
            final String _tmpImageUrl;
            _tmpImageUrl = _cursor.getString(_cursorIndexOfImageUrl);
            final boolean _tmpIsActive;
            final int _tmp_1;
            _tmp_1 = _cursor.getInt(_cursorIndexOfIsActive);
            _tmpIsActive = _tmp_1 != 0;
            final Long _tmpExpiryDate;
            if (_cursor.isNull(_cursorIndexOfExpiryDate)) {
              _tmpExpiryDate = null;
            } else {
              _tmpExpiryDate = _cursor.getLong(_cursorIndexOfExpiryDate);
            }
            final long _tmpCreatedAt;
            _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
            final List<String> _tmpReadBy;
            final String _tmp_2;
            _tmp_2 = _cursor.getString(_cursorIndexOfReadBy);
            _tmpReadBy = __converters.toStringList(_tmp_2);
            _item = new Announcement(_tmpAnnouncementId,_tmpTitle,_tmpMessage,_tmpPriority,_tmpCategory,_tmpCreatedBy,_tmpTargetAudience,_tmpImageUrl,_tmpIsActive,_tmpExpiryDate,_tmpCreatedAt,_tmpReadBy);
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
  public Object getAnnouncementById(final String announcementId,
      final Continuation<? super Announcement> $completion) {
    final String _sql = "SELECT * FROM announcements WHERE announcementId = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindString(_argIndex, announcementId);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<Announcement>() {
      @Override
      @Nullable
      public Announcement call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfAnnouncementId = CursorUtil.getColumnIndexOrThrow(_cursor, "announcementId");
          final int _cursorIndexOfTitle = CursorUtil.getColumnIndexOrThrow(_cursor, "title");
          final int _cursorIndexOfMessage = CursorUtil.getColumnIndexOrThrow(_cursor, "message");
          final int _cursorIndexOfPriority = CursorUtil.getColumnIndexOrThrow(_cursor, "priority");
          final int _cursorIndexOfCategory = CursorUtil.getColumnIndexOrThrow(_cursor, "category");
          final int _cursorIndexOfCreatedBy = CursorUtil.getColumnIndexOrThrow(_cursor, "createdBy");
          final int _cursorIndexOfTargetAudience = CursorUtil.getColumnIndexOrThrow(_cursor, "targetAudience");
          final int _cursorIndexOfImageUrl = CursorUtil.getColumnIndexOrThrow(_cursor, "imageUrl");
          final int _cursorIndexOfIsActive = CursorUtil.getColumnIndexOrThrow(_cursor, "isActive");
          final int _cursorIndexOfExpiryDate = CursorUtil.getColumnIndexOrThrow(_cursor, "expiryDate");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
          final int _cursorIndexOfReadBy = CursorUtil.getColumnIndexOrThrow(_cursor, "readBy");
          final Announcement _result;
          if (_cursor.moveToFirst()) {
            final String _tmpAnnouncementId;
            _tmpAnnouncementId = _cursor.getString(_cursorIndexOfAnnouncementId);
            final String _tmpTitle;
            _tmpTitle = _cursor.getString(_cursorIndexOfTitle);
            final String _tmpMessage;
            _tmpMessage = _cursor.getString(_cursorIndexOfMessage);
            final AnnouncementPriority _tmpPriority;
            _tmpPriority = __AnnouncementPriority_stringToEnum(_cursor.getString(_cursorIndexOfPriority));
            final AnnouncementCategory _tmpCategory;
            _tmpCategory = __AnnouncementCategory_stringToEnum(_cursor.getString(_cursorIndexOfCategory));
            final String _tmpCreatedBy;
            _tmpCreatedBy = _cursor.getString(_cursorIndexOfCreatedBy);
            final List<UserRole> _tmpTargetAudience;
            final String _tmp;
            _tmp = _cursor.getString(_cursorIndexOfTargetAudience);
            _tmpTargetAudience = __converters.toUserRoleList(_tmp);
            final String _tmpImageUrl;
            _tmpImageUrl = _cursor.getString(_cursorIndexOfImageUrl);
            final boolean _tmpIsActive;
            final int _tmp_1;
            _tmp_1 = _cursor.getInt(_cursorIndexOfIsActive);
            _tmpIsActive = _tmp_1 != 0;
            final Long _tmpExpiryDate;
            if (_cursor.isNull(_cursorIndexOfExpiryDate)) {
              _tmpExpiryDate = null;
            } else {
              _tmpExpiryDate = _cursor.getLong(_cursorIndexOfExpiryDate);
            }
            final long _tmpCreatedAt;
            _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
            final List<String> _tmpReadBy;
            final String _tmp_2;
            _tmp_2 = _cursor.getString(_cursorIndexOfReadBy);
            _tmpReadBy = __converters.toStringList(_tmp_2);
            _result = new Announcement(_tmpAnnouncementId,_tmpTitle,_tmpMessage,_tmpPriority,_tmpCategory,_tmpCreatedBy,_tmpTargetAudience,_tmpImageUrl,_tmpIsActive,_tmpExpiryDate,_tmpCreatedAt,_tmpReadBy);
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
  public Flow<List<Announcement>> getAnnouncementsByCreator(final String createdBy) {
    final String _sql = "SELECT * FROM announcements WHERE createdBy = ? ORDER BY createdAt DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindString(_argIndex, createdBy);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"announcements"}, new Callable<List<Announcement>>() {
      @Override
      @NonNull
      public List<Announcement> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfAnnouncementId = CursorUtil.getColumnIndexOrThrow(_cursor, "announcementId");
          final int _cursorIndexOfTitle = CursorUtil.getColumnIndexOrThrow(_cursor, "title");
          final int _cursorIndexOfMessage = CursorUtil.getColumnIndexOrThrow(_cursor, "message");
          final int _cursorIndexOfPriority = CursorUtil.getColumnIndexOrThrow(_cursor, "priority");
          final int _cursorIndexOfCategory = CursorUtil.getColumnIndexOrThrow(_cursor, "category");
          final int _cursorIndexOfCreatedBy = CursorUtil.getColumnIndexOrThrow(_cursor, "createdBy");
          final int _cursorIndexOfTargetAudience = CursorUtil.getColumnIndexOrThrow(_cursor, "targetAudience");
          final int _cursorIndexOfImageUrl = CursorUtil.getColumnIndexOrThrow(_cursor, "imageUrl");
          final int _cursorIndexOfIsActive = CursorUtil.getColumnIndexOrThrow(_cursor, "isActive");
          final int _cursorIndexOfExpiryDate = CursorUtil.getColumnIndexOrThrow(_cursor, "expiryDate");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
          final int _cursorIndexOfReadBy = CursorUtil.getColumnIndexOrThrow(_cursor, "readBy");
          final List<Announcement> _result = new ArrayList<Announcement>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final Announcement _item;
            final String _tmpAnnouncementId;
            _tmpAnnouncementId = _cursor.getString(_cursorIndexOfAnnouncementId);
            final String _tmpTitle;
            _tmpTitle = _cursor.getString(_cursorIndexOfTitle);
            final String _tmpMessage;
            _tmpMessage = _cursor.getString(_cursorIndexOfMessage);
            final AnnouncementPriority _tmpPriority;
            _tmpPriority = __AnnouncementPriority_stringToEnum(_cursor.getString(_cursorIndexOfPriority));
            final AnnouncementCategory _tmpCategory;
            _tmpCategory = __AnnouncementCategory_stringToEnum(_cursor.getString(_cursorIndexOfCategory));
            final String _tmpCreatedBy;
            _tmpCreatedBy = _cursor.getString(_cursorIndexOfCreatedBy);
            final List<UserRole> _tmpTargetAudience;
            final String _tmp;
            _tmp = _cursor.getString(_cursorIndexOfTargetAudience);
            _tmpTargetAudience = __converters.toUserRoleList(_tmp);
            final String _tmpImageUrl;
            _tmpImageUrl = _cursor.getString(_cursorIndexOfImageUrl);
            final boolean _tmpIsActive;
            final int _tmp_1;
            _tmp_1 = _cursor.getInt(_cursorIndexOfIsActive);
            _tmpIsActive = _tmp_1 != 0;
            final Long _tmpExpiryDate;
            if (_cursor.isNull(_cursorIndexOfExpiryDate)) {
              _tmpExpiryDate = null;
            } else {
              _tmpExpiryDate = _cursor.getLong(_cursorIndexOfExpiryDate);
            }
            final long _tmpCreatedAt;
            _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
            final List<String> _tmpReadBy;
            final String _tmp_2;
            _tmp_2 = _cursor.getString(_cursorIndexOfReadBy);
            _tmpReadBy = __converters.toStringList(_tmp_2);
            _item = new Announcement(_tmpAnnouncementId,_tmpTitle,_tmpMessage,_tmpPriority,_tmpCategory,_tmpCreatedBy,_tmpTargetAudience,_tmpImageUrl,_tmpIsActive,_tmpExpiryDate,_tmpCreatedAt,_tmpReadBy);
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
  public Flow<List<Announcement>> getActiveAnnouncementsNotExpired(final long currentTime) {
    final String _sql = "SELECT * FROM announcements WHERE expiryDate > ? OR expiryDate IS NULL AND isActive = 1 ORDER BY priority DESC, createdAt DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, currentTime);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"announcements"}, new Callable<List<Announcement>>() {
      @Override
      @NonNull
      public List<Announcement> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfAnnouncementId = CursorUtil.getColumnIndexOrThrow(_cursor, "announcementId");
          final int _cursorIndexOfTitle = CursorUtil.getColumnIndexOrThrow(_cursor, "title");
          final int _cursorIndexOfMessage = CursorUtil.getColumnIndexOrThrow(_cursor, "message");
          final int _cursorIndexOfPriority = CursorUtil.getColumnIndexOrThrow(_cursor, "priority");
          final int _cursorIndexOfCategory = CursorUtil.getColumnIndexOrThrow(_cursor, "category");
          final int _cursorIndexOfCreatedBy = CursorUtil.getColumnIndexOrThrow(_cursor, "createdBy");
          final int _cursorIndexOfTargetAudience = CursorUtil.getColumnIndexOrThrow(_cursor, "targetAudience");
          final int _cursorIndexOfImageUrl = CursorUtil.getColumnIndexOrThrow(_cursor, "imageUrl");
          final int _cursorIndexOfIsActive = CursorUtil.getColumnIndexOrThrow(_cursor, "isActive");
          final int _cursorIndexOfExpiryDate = CursorUtil.getColumnIndexOrThrow(_cursor, "expiryDate");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
          final int _cursorIndexOfReadBy = CursorUtil.getColumnIndexOrThrow(_cursor, "readBy");
          final List<Announcement> _result = new ArrayList<Announcement>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final Announcement _item;
            final String _tmpAnnouncementId;
            _tmpAnnouncementId = _cursor.getString(_cursorIndexOfAnnouncementId);
            final String _tmpTitle;
            _tmpTitle = _cursor.getString(_cursorIndexOfTitle);
            final String _tmpMessage;
            _tmpMessage = _cursor.getString(_cursorIndexOfMessage);
            final AnnouncementPriority _tmpPriority;
            _tmpPriority = __AnnouncementPriority_stringToEnum(_cursor.getString(_cursorIndexOfPriority));
            final AnnouncementCategory _tmpCategory;
            _tmpCategory = __AnnouncementCategory_stringToEnum(_cursor.getString(_cursorIndexOfCategory));
            final String _tmpCreatedBy;
            _tmpCreatedBy = _cursor.getString(_cursorIndexOfCreatedBy);
            final List<UserRole> _tmpTargetAudience;
            final String _tmp;
            _tmp = _cursor.getString(_cursorIndexOfTargetAudience);
            _tmpTargetAudience = __converters.toUserRoleList(_tmp);
            final String _tmpImageUrl;
            _tmpImageUrl = _cursor.getString(_cursorIndexOfImageUrl);
            final boolean _tmpIsActive;
            final int _tmp_1;
            _tmp_1 = _cursor.getInt(_cursorIndexOfIsActive);
            _tmpIsActive = _tmp_1 != 0;
            final Long _tmpExpiryDate;
            if (_cursor.isNull(_cursorIndexOfExpiryDate)) {
              _tmpExpiryDate = null;
            } else {
              _tmpExpiryDate = _cursor.getLong(_cursorIndexOfExpiryDate);
            }
            final long _tmpCreatedAt;
            _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
            final List<String> _tmpReadBy;
            final String _tmp_2;
            _tmp_2 = _cursor.getString(_cursorIndexOfReadBy);
            _tmpReadBy = __converters.toStringList(_tmp_2);
            _item = new Announcement(_tmpAnnouncementId,_tmpTitle,_tmpMessage,_tmpPriority,_tmpCategory,_tmpCreatedBy,_tmpTargetAudience,_tmpImageUrl,_tmpIsActive,_tmpExpiryDate,_tmpCreatedAt,_tmpReadBy);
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

  private String __AnnouncementPriority_enumToString(@NonNull final AnnouncementPriority _value) {
    switch (_value) {
      case LOW: return "LOW";
      case NORMAL: return "NORMAL";
      case HIGH: return "HIGH";
      case URGENT: return "URGENT";
      default: throw new IllegalArgumentException("Can't convert enum to string, unknown enum value: " + _value);
    }
  }

  private String __AnnouncementCategory_enumToString(@NonNull final AnnouncementCategory _value) {
    switch (_value) {
      case GENERAL: return "GENERAL";
      case MAINTENANCE: return "MAINTENANCE";
      case SECURITY: return "SECURITY";
      case PAYMENT: return "PAYMENT";
      case AMENITY: return "AMENITY";
      case EVENT: return "EVENT";
      case EMERGENCY: return "EMERGENCY";
      case POLICY: return "POLICY";
      default: throw new IllegalArgumentException("Can't convert enum to string, unknown enum value: " + _value);
    }
  }

  private AnnouncementPriority __AnnouncementPriority_stringToEnum(@NonNull final String _value) {
    switch (_value) {
      case "LOW": return AnnouncementPriority.LOW;
      case "NORMAL": return AnnouncementPriority.NORMAL;
      case "HIGH": return AnnouncementPriority.HIGH;
      case "URGENT": return AnnouncementPriority.URGENT;
      default: throw new IllegalArgumentException("Can't convert value to enum, unknown value: " + _value);
    }
  }

  private AnnouncementCategory __AnnouncementCategory_stringToEnum(@NonNull final String _value) {
    switch (_value) {
      case "GENERAL": return AnnouncementCategory.GENERAL;
      case "MAINTENANCE": return AnnouncementCategory.MAINTENANCE;
      case "SECURITY": return AnnouncementCategory.SECURITY;
      case "PAYMENT": return AnnouncementCategory.PAYMENT;
      case "AMENITY": return AnnouncementCategory.AMENITY;
      case "EVENT": return AnnouncementCategory.EVENT;
      case "EMERGENCY": return AnnouncementCategory.EMERGENCY;
      case "POLICY": return AnnouncementCategory.POLICY;
      default: throw new IllegalArgumentException("Can't convert value to enum, unknown value: " + _value);
    }
  }
}
