package p897qt;

import android.database.Cursor;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.p020db.SupportSQLiteStatement;
import com.chaoxing.videoplayer.cache2.VideoCache;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p1083xe.C41381a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: qt.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public final class C39323c implements InterfaceC39322b {

    /* renamed from: a */
    public final RoomDatabase f142983a;

    /* renamed from: b */
    public final EntityInsertionAdapter<VideoCache> f142984b;

    /* renamed from: c */
    public final SharedSQLiteStatement f142985c;

    /* renamed from: d */
    public final SharedSQLiteStatement f142986d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: qt.c$a */
    public class a extends EntityInsertionAdapter<VideoCache> {
        public a(RoomDatabase database) {
            super(database);
        }

        @Override // androidx.room.SharedSQLiteStatement
        public String createQuery() {
            return "INSERT OR REPLACE INTO `video_cache` (`cacheId`,`url`,`objectId`,`data`,`cacheDir`,`createTime`,`updateTime`) VALUES (?,?,?,?,?,?,?)";
        }

        @Override // androidx.room.EntityInsertionAdapter
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void bind(SupportSQLiteStatement stmt, VideoCache value) {
            if (value.getCacheId() == null) {
                stmt.bindNull(1);
            } else {
                stmt.bindString(1, value.getCacheId());
            }
            if (value.getUrl() == null) {
                stmt.bindNull(2);
            } else {
                stmt.bindString(2, value.getUrl());
            }
            if (value.getObjectId() == null) {
                stmt.bindNull(3);
            } else {
                stmt.bindString(3, value.getObjectId());
            }
            if (value.getData() == null) {
                stmt.bindNull(4);
            } else {
                stmt.bindString(4, value.getData());
            }
            if (value.getCacheDir() == null) {
                stmt.bindNull(5);
            } else {
                stmt.bindString(5, value.getCacheDir());
            }
            stmt.bindLong(6, value.getCreateTime());
            stmt.bindLong(7, value.getUpdateTime());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: qt.c$b */
    public class b extends SharedSQLiteStatement {
        public b(RoomDatabase database) {
            super(database);
        }

        @Override // androidx.room.SharedSQLiteStatement
        public String createQuery() {
            return "delete FROM video_cache where cacheId=?";
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: qt.c$c */
    public class c extends SharedSQLiteStatement {
        public c(RoomDatabase database) {
            super(database);
        }

        @Override // androidx.room.SharedSQLiteStatement
        public String createQuery() {
            return "delete FROM video_cache";
        }
    }

    /* renamed from: h */
    public static List<Class<?>> m160051h() {
        return Collections.EMPTY_LIST;
    }

    @Override // p897qt.InterfaceC39322b
    /* renamed from: a */
    public int mo160044a(final String cacheId) {
        this.f142983a.assertNotSuspendingTransaction();
        SupportSQLiteStatement supportSQLiteStatementAcquire = this.f142985c.acquire();
        if (cacheId == null) {
            supportSQLiteStatementAcquire.bindNull(1);
        } else {
            supportSQLiteStatementAcquire.bindString(1, cacheId);
        }
        this.f142983a.beginTransaction();
        try {
            int iExecuteUpdateDelete = supportSQLiteStatementAcquire.executeUpdateDelete();
            this.f142983a.setTransactionSuccessful();
            return iExecuteUpdateDelete;
        } finally {
            this.f142983a.endTransaction();
            this.f142985c.release(supportSQLiteStatementAcquire);
        }
    }

    @Override // p897qt.InterfaceC39322b
    /* renamed from: b */
    public void mo160045b(final VideoCache videoCache) {
        this.f142983a.assertNotSuspendingTransaction();
        this.f142983a.beginTransaction();
        try {
            this.f142984b.insert((EntityInsertionAdapter<VideoCache>) videoCache);
            this.f142983a.setTransactionSuccessful();
        } finally {
            this.f142983a.endTransaction();
        }
    }

    @Override // p897qt.InterfaceC39322b
    /* renamed from: c */
    public List<VideoCache> mo160046c() {
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT * FROM video_cache ORDER BY updateTime DESC", 0);
        this.f142983a.assertNotSuspendingTransaction();
        Cursor cursorQuery = DBUtil.query(this.f142983a, roomSQLiteQueryAcquire, false, null);
        try {
            int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "cacheId");
            int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "url");
            int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "objectId");
            int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "data");
            int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "cacheDir");
            int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(cursorQuery, C41381a.f150575i);
            int columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "updateTime");
            ArrayList arrayList = new ArrayList(cursorQuery.getCount());
            while (cursorQuery.moveToNext()) {
                VideoCache videoCache = new VideoCache();
                videoCache.setCacheId(cursorQuery.isNull(columnIndexOrThrow) ? null : cursorQuery.getString(columnIndexOrThrow));
                videoCache.setUrl(cursorQuery.isNull(columnIndexOrThrow2) ? null : cursorQuery.getString(columnIndexOrThrow2));
                videoCache.setObjectId(cursorQuery.isNull(columnIndexOrThrow3) ? null : cursorQuery.getString(columnIndexOrThrow3));
                videoCache.setData(cursorQuery.isNull(columnIndexOrThrow4) ? null : cursorQuery.getString(columnIndexOrThrow4));
                videoCache.setCacheDir(cursorQuery.isNull(columnIndexOrThrow5) ? null : cursorQuery.getString(columnIndexOrThrow5));
                videoCache.setCreateTime(cursorQuery.getLong(columnIndexOrThrow6));
                videoCache.setUpdateTime(cursorQuery.getLong(columnIndexOrThrow7));
                arrayList.add(videoCache);
            }
            return arrayList;
        } finally {
            cursorQuery.close();
            roomSQLiteQueryAcquire.release();
        }
    }

    @Override // p897qt.InterfaceC39322b
    /* renamed from: d */
    public VideoCache mo160047d(String str) {
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT * FROM video_cache WHERE objectId= ?", 1);
        if (str == null) {
            roomSQLiteQueryAcquire.bindNull(1);
        } else {
            roomSQLiteQueryAcquire.bindString(1, str);
        }
        this.f142983a.assertNotSuspendingTransaction();
        VideoCache videoCache = null;
        String string = null;
        Cursor cursorQuery = DBUtil.query(this.f142983a, roomSQLiteQueryAcquire, false, null);
        try {
            int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "cacheId");
            int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "url");
            int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "objectId");
            int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "data");
            int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "cacheDir");
            int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(cursorQuery, C41381a.f150575i);
            int columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "updateTime");
            if (cursorQuery.moveToFirst()) {
                VideoCache videoCache2 = new VideoCache();
                videoCache2.setCacheId(cursorQuery.isNull(columnIndexOrThrow) ? null : cursorQuery.getString(columnIndexOrThrow));
                videoCache2.setUrl(cursorQuery.isNull(columnIndexOrThrow2) ? null : cursorQuery.getString(columnIndexOrThrow2));
                videoCache2.setObjectId(cursorQuery.isNull(columnIndexOrThrow3) ? null : cursorQuery.getString(columnIndexOrThrow3));
                videoCache2.setData(cursorQuery.isNull(columnIndexOrThrow4) ? null : cursorQuery.getString(columnIndexOrThrow4));
                if (!cursorQuery.isNull(columnIndexOrThrow5)) {
                    string = cursorQuery.getString(columnIndexOrThrow5);
                }
                videoCache2.setCacheDir(string);
                videoCache2.setCreateTime(cursorQuery.getLong(columnIndexOrThrow6));
                videoCache2.setUpdateTime(cursorQuery.getLong(columnIndexOrThrow7));
                videoCache = videoCache2;
            }
            return videoCache;
        } finally {
            cursorQuery.close();
            roomSQLiteQueryAcquire.release();
        }
    }

    @Override // p897qt.InterfaceC39322b
    /* renamed from: e */
    public void mo160048e() {
        this.f142983a.assertNotSuspendingTransaction();
        SupportSQLiteStatement supportSQLiteStatementAcquire = this.f142986d.acquire();
        this.f142983a.beginTransaction();
        try {
            supportSQLiteStatementAcquire.executeUpdateDelete();
            this.f142983a.setTransactionSuccessful();
        } finally {
            this.f142983a.endTransaction();
            this.f142986d.release(supportSQLiteStatementAcquire);
        }
    }

    @Override // p897qt.InterfaceC39322b
    /* renamed from: f */
    public VideoCache mo160049f(String str) {
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT * FROM video_cache WHERE cacheId = ?", 1);
        if (str == null) {
            roomSQLiteQueryAcquire.bindNull(1);
        } else {
            roomSQLiteQueryAcquire.bindString(1, str);
        }
        this.f142983a.assertNotSuspendingTransaction();
        VideoCache videoCache = null;
        String string = null;
        Cursor cursorQuery = DBUtil.query(this.f142983a, roomSQLiteQueryAcquire, false, null);
        try {
            int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "cacheId");
            int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "url");
            int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "objectId");
            int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "data");
            int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "cacheDir");
            int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(cursorQuery, C41381a.f150575i);
            int columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "updateTime");
            if (cursorQuery.moveToFirst()) {
                VideoCache videoCache2 = new VideoCache();
                videoCache2.setCacheId(cursorQuery.isNull(columnIndexOrThrow) ? null : cursorQuery.getString(columnIndexOrThrow));
                videoCache2.setUrl(cursorQuery.isNull(columnIndexOrThrow2) ? null : cursorQuery.getString(columnIndexOrThrow2));
                videoCache2.setObjectId(cursorQuery.isNull(columnIndexOrThrow3) ? null : cursorQuery.getString(columnIndexOrThrow3));
                videoCache2.setData(cursorQuery.isNull(columnIndexOrThrow4) ? null : cursorQuery.getString(columnIndexOrThrow4));
                if (!cursorQuery.isNull(columnIndexOrThrow5)) {
                    string = cursorQuery.getString(columnIndexOrThrow5);
                }
                videoCache2.setCacheDir(string);
                videoCache2.setCreateTime(cursorQuery.getLong(columnIndexOrThrow6));
                videoCache2.setUpdateTime(cursorQuery.getLong(columnIndexOrThrow7));
                videoCache = videoCache2;
            }
            return videoCache;
        } finally {
            cursorQuery.close();
            roomSQLiteQueryAcquire.release();
        }
    }

    @Override // p897qt.InterfaceC39322b
    /* renamed from: g */
    public VideoCache mo160050g(String str) {
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT * FROM video_cache WHERE url= ?", 1);
        if (str == null) {
            roomSQLiteQueryAcquire.bindNull(1);
        } else {
            roomSQLiteQueryAcquire.bindString(1, str);
        }
        this.f142983a.assertNotSuspendingTransaction();
        VideoCache videoCache = null;
        String string = null;
        Cursor cursorQuery = DBUtil.query(this.f142983a, roomSQLiteQueryAcquire, false, null);
        try {
            int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "cacheId");
            int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "url");
            int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "objectId");
            int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "data");
            int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "cacheDir");
            int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(cursorQuery, C41381a.f150575i);
            int columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "updateTime");
            if (cursorQuery.moveToFirst()) {
                VideoCache videoCache2 = new VideoCache();
                videoCache2.setCacheId(cursorQuery.isNull(columnIndexOrThrow) ? null : cursorQuery.getString(columnIndexOrThrow));
                videoCache2.setUrl(cursorQuery.isNull(columnIndexOrThrow2) ? null : cursorQuery.getString(columnIndexOrThrow2));
                videoCache2.setObjectId(cursorQuery.isNull(columnIndexOrThrow3) ? null : cursorQuery.getString(columnIndexOrThrow3));
                videoCache2.setData(cursorQuery.isNull(columnIndexOrThrow4) ? null : cursorQuery.getString(columnIndexOrThrow4));
                if (!cursorQuery.isNull(columnIndexOrThrow5)) {
                    string = cursorQuery.getString(columnIndexOrThrow5);
                }
                videoCache2.setCacheDir(string);
                videoCache2.setCreateTime(cursorQuery.getLong(columnIndexOrThrow6));
                videoCache2.setUpdateTime(cursorQuery.getLong(columnIndexOrThrow7));
                videoCache = videoCache2;
            }
            return videoCache;
        } finally {
            cursorQuery.close();
            roomSQLiteQueryAcquire.release();
        }
    }

    public C39323c(RoomDatabase __db) {
        this.f142983a = __db;
        this.f142984b = new a(__db);
        this.f142985c = new b(__db);
        this.f142986d = new c(__db);
    }
}
