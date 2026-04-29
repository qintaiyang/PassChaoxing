package com.chaoxing.videoplayer.p270db;

import android.database.Cursor;
import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.p020db.SupportSQLiteStatement;
import ht.C33688c;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.videoplayer.db.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public final class C24981d implements InterfaceC24980c {

    /* renamed from: a */
    public final RoomDatabase f95257a;

    /* renamed from: b */
    public final EntityInsertionAdapter<PlayerRecord> f95258b;

    /* renamed from: c */
    public final EntityDeletionOrUpdateAdapter<PlayerRecord> f95259c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.videoplayer.db.d$a */
    public class a extends EntityInsertionAdapter<PlayerRecord> {
        public a(RoomDatabase database) {
            super(database);
        }

        @Override // androidx.room.SharedSQLiteStatement
        public String createQuery() {
            return "INSERT OR REPLACE INTO `record_video` (`video_id`,`ext_id`,`puid`,`video_name`,`duration`,`playing_time`,`insert_time`,`extract`) VALUES (?,?,?,?,?,?,?,?)";
        }

        @Override // androidx.room.EntityInsertionAdapter
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void bind(SupportSQLiteStatement stmt, PlayerRecord value) {
            if (value.getVideoId() == null) {
                stmt.bindNull(1);
            } else {
                stmt.bindString(1, value.getVideoId());
            }
            if (value.getExtId() == null) {
                stmt.bindNull(2);
            } else {
                stmt.bindString(2, value.getExtId());
            }
            if (value.getPuid() == null) {
                stmt.bindNull(3);
            } else {
                stmt.bindString(3, value.getPuid());
            }
            if (value.getVideoName() == null) {
                stmt.bindNull(4);
            } else {
                stmt.bindString(4, value.getVideoName());
            }
            stmt.bindLong(5, value.getDuration());
            stmt.bindLong(6, value.getPlayingTime());
            stmt.bindLong(7, value.getInsertTime());
            if (value.getExtract() == null) {
                stmt.bindNull(8);
            } else {
                stmt.bindString(8, value.getExtract());
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.videoplayer.db.d$b */
    public class b extends EntityDeletionOrUpdateAdapter<PlayerRecord> {
        public b(RoomDatabase database) {
            super(database);
        }

        @Override // androidx.room.EntityDeletionOrUpdateAdapter, androidx.room.SharedSQLiteStatement
        public String createQuery() {
            return "UPDATE OR REPLACE `record_video` SET `video_id` = ?,`ext_id` = ?,`puid` = ?,`video_name` = ?,`duration` = ?,`playing_time` = ?,`insert_time` = ?,`extract` = ? WHERE `video_id` = ? AND `ext_id` = ? AND `puid` = ?";
        }

        @Override // androidx.room.EntityDeletionOrUpdateAdapter
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void bind(SupportSQLiteStatement stmt, PlayerRecord value) {
            if (value.getVideoId() == null) {
                stmt.bindNull(1);
            } else {
                stmt.bindString(1, value.getVideoId());
            }
            if (value.getExtId() == null) {
                stmt.bindNull(2);
            } else {
                stmt.bindString(2, value.getExtId());
            }
            if (value.getPuid() == null) {
                stmt.bindNull(3);
            } else {
                stmt.bindString(3, value.getPuid());
            }
            if (value.getVideoName() == null) {
                stmt.bindNull(4);
            } else {
                stmt.bindString(4, value.getVideoName());
            }
            stmt.bindLong(5, value.getDuration());
            stmt.bindLong(6, value.getPlayingTime());
            stmt.bindLong(7, value.getInsertTime());
            if (value.getExtract() == null) {
                stmt.bindNull(8);
            } else {
                stmt.bindString(8, value.getExtract());
            }
            if (value.getVideoId() == null) {
                stmt.bindNull(9);
            } else {
                stmt.bindString(9, value.getVideoId());
            }
            if (value.getExtId() == null) {
                stmt.bindNull(10);
            } else {
                stmt.bindString(10, value.getExtId());
            }
            if (value.getPuid() == null) {
                stmt.bindNull(11);
            } else {
                stmt.bindString(11, value.getPuid());
            }
        }
    }

    /* renamed from: d */
    public static List<Class<?>> m102456d() {
        return Collections.EMPTY_LIST;
    }

    @Override // com.chaoxing.videoplayer.p270db.InterfaceC24980c
    /* renamed from: a */
    public void mo102453a(final PlayerRecord record) {
        this.f95257a.assertNotSuspendingTransaction();
        this.f95257a.beginTransaction();
        try {
            this.f95258b.insert((EntityInsertionAdapter<PlayerRecord>) record);
            this.f95257a.setTransactionSuccessful();
        } finally {
            this.f95257a.endTransaction();
        }
    }

    @Override // com.chaoxing.videoplayer.p270db.InterfaceC24980c
    /* renamed from: b */
    public void mo102454b(final PlayerRecord record) {
        this.f95257a.assertNotSuspendingTransaction();
        this.f95257a.beginTransaction();
        try {
            this.f95259c.handle(record);
            this.f95257a.setTransactionSuccessful();
        } finally {
            this.f95257a.endTransaction();
        }
    }

    @Override // com.chaoxing.videoplayer.p270db.InterfaceC24980c
    /* renamed from: c */
    public PlayerRecord mo102455c(String str, String str2) {
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT * FROM record_video WHERE video_id = ? AND puid = ?", 2);
        if (str == null) {
            roomSQLiteQueryAcquire.bindNull(1);
        } else {
            roomSQLiteQueryAcquire.bindString(1, str);
        }
        if (str2 == null) {
            roomSQLiteQueryAcquire.bindNull(2);
        } else {
            roomSQLiteQueryAcquire.bindString(2, str2);
        }
        this.f95257a.assertNotSuspendingTransaction();
        PlayerRecord playerRecord = null;
        String string = null;
        Cursor cursorQuery = DBUtil.query(this.f95257a, roomSQLiteQueryAcquire, false, null);
        try {
            int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, C33688c.d.f128909b);
            int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "ext_id");
            int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "puid");
            int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, C33688c.d.f128910c);
            int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "duration");
            int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "playing_time");
            int columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "insert_time");
            int columnIndexOrThrow8 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "extract");
            if (cursorQuery.moveToFirst()) {
                PlayerRecord playerRecord2 = new PlayerRecord();
                playerRecord2.setVideoId(cursorQuery.isNull(columnIndexOrThrow) ? null : cursorQuery.getString(columnIndexOrThrow));
                playerRecord2.setExtId(cursorQuery.isNull(columnIndexOrThrow2) ? null : cursorQuery.getString(columnIndexOrThrow2));
                playerRecord2.setPuid(cursorQuery.isNull(columnIndexOrThrow3) ? null : cursorQuery.getString(columnIndexOrThrow3));
                playerRecord2.setVideoName(cursorQuery.isNull(columnIndexOrThrow4) ? null : cursorQuery.getString(columnIndexOrThrow4));
                playerRecord2.setDuration(cursorQuery.getLong(columnIndexOrThrow5));
                playerRecord2.setPlayingTime(cursorQuery.getLong(columnIndexOrThrow6));
                playerRecord2.setInsertTime(cursorQuery.getLong(columnIndexOrThrow7));
                if (!cursorQuery.isNull(columnIndexOrThrow8)) {
                    string = cursorQuery.getString(columnIndexOrThrow8);
                }
                playerRecord2.setExtract(string);
                playerRecord = playerRecord2;
            }
            return playerRecord;
        } finally {
            cursorQuery.close();
            roomSQLiteQueryAcquire.release();
        }
    }

    public C24981d(RoomDatabase __db) {
        this.f95257a = __db;
        this.f95258b = new a(__db);
        this.f95259c = new b(__db);
    }
}
