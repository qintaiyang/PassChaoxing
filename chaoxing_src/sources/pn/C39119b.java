package pn;

import android.database.Cursor;
import androidx.annotation.NonNull;
import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.room.EntityInsertionAdapter;
import androidx.room.EntityUpsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.p020db.SupportSQLiteStatement;
import com.chaoxing.mobile.study.home.mainpage2.school.p254db.model.SchoolAppCache;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p502d2.C32377b;
import p821on.C38258a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: pn.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public final class C39119b implements InterfaceC39118a {

    /* renamed from: a */
    public final RoomDatabase f142239a;

    /* renamed from: b */
    public final EntityDeletionOrUpdateAdapter<SchoolAppCache> f142240b;

    /* renamed from: c */
    public final SharedSQLiteStatement f142241c;

    /* renamed from: d */
    public final SharedSQLiteStatement f142242d;

    /* renamed from: e */
    public final EntityUpsertionAdapter<SchoolAppCache> f142243e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: pn.b$a */
    public class a extends EntityDeletionOrUpdateAdapter<SchoolAppCache> {
        public a(RoomDatabase database) {
            super(database);
        }

        @Override // androidx.room.EntityDeletionOrUpdateAdapter, androidx.room.SharedSQLiteStatement
        @NonNull
        public String createQuery() {
            return "DELETE FROM `school_app_cache` WHERE `cata_id` = ? AND `app_key` = ?";
        }

        @Override // androidx.room.EntityDeletionOrUpdateAdapter
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull final SupportSQLiteStatement statement, final SchoolAppCache entity) {
            if (entity.getCataId() == null) {
                statement.bindNull(1);
            } else {
                statement.bindString(1, entity.getCataId());
            }
            if (entity.getKey() == null) {
                statement.bindNull(2);
            } else {
                statement.bindString(2, entity.getKey());
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: pn.b$b */
    public class b extends SharedSQLiteStatement {
        public b(RoomDatabase database) {
            super(database);
        }

        @Override // androidx.room.SharedSQLiteStatement
        @NonNull
        public String createQuery() {
            return "delete from school_app_cache where cata_id=? and app_key=?";
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: pn.b$c */
    public class c extends SharedSQLiteStatement {
        public c(RoomDatabase database) {
            super(database);
        }

        @Override // androidx.room.SharedSQLiteStatement
        @NonNull
        public String createQuery() {
            return "delete from school_app_cache";
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: pn.b$d */
    public class d extends EntityInsertionAdapter<SchoolAppCache> {
        public d(RoomDatabase database) {
            super(database);
        }

        @Override // androidx.room.SharedSQLiteStatement
        @NonNull
        public String createQuery() {
            return "INSERT INTO `school_app_cache` (`cata_id`,`app_key`,`pid`,`title`,`resource`,`create_time`,`update_time`) VALUES (?,?,?,?,?,?,?)";
        }

        @Override // androidx.room.EntityInsertionAdapter
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull final SupportSQLiteStatement statement, final SchoolAppCache entity) {
            if (entity.getCataId() == null) {
                statement.bindNull(1);
            } else {
                statement.bindString(1, entity.getCataId());
            }
            if (entity.getKey() == null) {
                statement.bindNull(2);
            } else {
                statement.bindString(2, entity.getKey());
            }
            if (entity.getPid() == null) {
                statement.bindNull(3);
            } else {
                statement.bindString(3, entity.getPid());
            }
            if (entity.getTitle() == null) {
                statement.bindNull(4);
            } else {
                statement.bindString(4, entity.getTitle());
            }
            String strM157980a = C38258a.m157980a(entity.getResource());
            if (strM157980a == null) {
                statement.bindNull(5);
            } else {
                statement.bindString(5, strM157980a);
            }
            statement.bindLong(6, entity.getCreateTime());
            statement.bindLong(7, entity.getUpdateTime());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: pn.b$e */
    public class e extends EntityDeletionOrUpdateAdapter<SchoolAppCache> {
        public e(RoomDatabase database) {
            super(database);
        }

        @Override // androidx.room.EntityDeletionOrUpdateAdapter, androidx.room.SharedSQLiteStatement
        @NonNull
        public String createQuery() {
            return "UPDATE `school_app_cache` SET `cata_id` = ?,`app_key` = ?,`pid` = ?,`title` = ?,`resource` = ?,`create_time` = ?,`update_time` = ? WHERE `cata_id` = ? AND `app_key` = ?";
        }

        @Override // androidx.room.EntityDeletionOrUpdateAdapter
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull final SupportSQLiteStatement statement, final SchoolAppCache entity) {
            if (entity.getCataId() == null) {
                statement.bindNull(1);
            } else {
                statement.bindString(1, entity.getCataId());
            }
            if (entity.getKey() == null) {
                statement.bindNull(2);
            } else {
                statement.bindString(2, entity.getKey());
            }
            if (entity.getPid() == null) {
                statement.bindNull(3);
            } else {
                statement.bindString(3, entity.getPid());
            }
            if (entity.getTitle() == null) {
                statement.bindNull(4);
            } else {
                statement.bindString(4, entity.getTitle());
            }
            String strM157980a = C38258a.m157980a(entity.getResource());
            if (strM157980a == null) {
                statement.bindNull(5);
            } else {
                statement.bindString(5, strM157980a);
            }
            statement.bindLong(6, entity.getCreateTime());
            statement.bindLong(7, entity.getUpdateTime());
            if (entity.getCataId() == null) {
                statement.bindNull(8);
            } else {
                statement.bindString(8, entity.getCataId());
            }
            if (entity.getKey() == null) {
                statement.bindNull(9);
            } else {
                statement.bindString(9, entity.getKey());
            }
        }
    }

    @NonNull
    /* renamed from: g */
    public static List<Class<?>> m159272g() {
        return Collections.EMPTY_LIST;
    }

    @Override // pn.InterfaceC39118a
    /* renamed from: a */
    public int mo159266a(final SchoolAppCache app) {
        this.f142239a.assertNotSuspendingTransaction();
        this.f142239a.beginTransaction();
        try {
            int iHandle = this.f142240b.handle(app);
            this.f142239a.setTransactionSuccessful();
            return iHandle;
        } finally {
            this.f142239a.endTransaction();
        }
    }

    @Override // pn.InterfaceC39118a
    /* renamed from: b */
    public void mo159267b(final SchoolAppCache app) {
        this.f142239a.assertNotSuspendingTransaction();
        this.f142239a.beginTransaction();
        try {
            this.f142243e.upsert((EntityUpsertionAdapter<SchoolAppCache>) app);
            this.f142239a.setTransactionSuccessful();
        } finally {
            this.f142239a.endTransaction();
        }
    }

    @Override // pn.InterfaceC39118a
    /* renamed from: c */
    public List<SchoolAppCache> mo159268c() {
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("select * from school_app_cache order by create_time desc", 0);
        this.f142239a.assertNotSuspendingTransaction();
        Cursor cursorQuery = DBUtil.query(this.f142239a, roomSQLiteQueryAcquire, false, null);
        try {
            int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "cata_id");
            int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, C32377b.f125354h);
            int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "pid");
            int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "title");
            int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "resource");
            int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "create_time");
            int columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "update_time");
            ArrayList arrayList = new ArrayList(cursorQuery.getCount());
            while (cursorQuery.moveToNext()) {
                SchoolAppCache schoolAppCache = new SchoolAppCache(cursorQuery.isNull(columnIndexOrThrow) ? null : cursorQuery.getString(columnIndexOrThrow), cursorQuery.isNull(columnIndexOrThrow2) ? null : cursorQuery.getString(columnIndexOrThrow2));
                schoolAppCache.setPid(cursorQuery.isNull(columnIndexOrThrow3) ? null : cursorQuery.getString(columnIndexOrThrow3));
                schoolAppCache.setTitle(cursorQuery.isNull(columnIndexOrThrow4) ? null : cursorQuery.getString(columnIndexOrThrow4));
                schoolAppCache.setResource(C38258a.m157981b(cursorQuery.isNull(columnIndexOrThrow5) ? null : cursorQuery.getString(columnIndexOrThrow5)));
                schoolAppCache.setCreateTime(cursorQuery.getLong(columnIndexOrThrow6));
                schoolAppCache.setUpdateTime(cursorQuery.getLong(columnIndexOrThrow7));
                arrayList.add(schoolAppCache);
            }
            return arrayList;
        } finally {
            cursorQuery.close();
            roomSQLiteQueryAcquire.release();
        }
    }

    @Override // pn.InterfaceC39118a
    /* renamed from: d */
    public void mo159269d() {
        this.f142239a.assertNotSuspendingTransaction();
        SupportSQLiteStatement supportSQLiteStatementAcquire = this.f142242d.acquire();
        try {
            this.f142239a.beginTransaction();
            try {
                supportSQLiteStatementAcquire.executeUpdateDelete();
                this.f142239a.setTransactionSuccessful();
            } finally {
                this.f142239a.endTransaction();
            }
        } finally {
            this.f142242d.release(supportSQLiteStatementAcquire);
        }
    }

    @Override // pn.InterfaceC39118a
    /* renamed from: e */
    public List<SchoolAppCache> mo159270e(final int count) {
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("select * from school_app_cache order by create_time desc limit ?", 1);
        roomSQLiteQueryAcquire.bindLong(1, count);
        this.f142239a.assertNotSuspendingTransaction();
        Cursor cursorQuery = DBUtil.query(this.f142239a, roomSQLiteQueryAcquire, false, null);
        try {
            int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "cata_id");
            int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, C32377b.f125354h);
            int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "pid");
            int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "title");
            int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "resource");
            int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "create_time");
            int columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "update_time");
            ArrayList arrayList = new ArrayList(cursorQuery.getCount());
            while (cursorQuery.moveToNext()) {
                SchoolAppCache schoolAppCache = new SchoolAppCache(cursorQuery.isNull(columnIndexOrThrow) ? null : cursorQuery.getString(columnIndexOrThrow), cursorQuery.isNull(columnIndexOrThrow2) ? null : cursorQuery.getString(columnIndexOrThrow2));
                schoolAppCache.setPid(cursorQuery.isNull(columnIndexOrThrow3) ? null : cursorQuery.getString(columnIndexOrThrow3));
                schoolAppCache.setTitle(cursorQuery.isNull(columnIndexOrThrow4) ? null : cursorQuery.getString(columnIndexOrThrow4));
                schoolAppCache.setResource(C38258a.m157981b(cursorQuery.isNull(columnIndexOrThrow5) ? null : cursorQuery.getString(columnIndexOrThrow5)));
                schoolAppCache.setCreateTime(cursorQuery.getLong(columnIndexOrThrow6));
                schoolAppCache.setUpdateTime(cursorQuery.getLong(columnIndexOrThrow7));
                arrayList.add(schoolAppCache);
            }
            return arrayList;
        } finally {
            cursorQuery.close();
            roomSQLiteQueryAcquire.release();
        }
    }

    @Override // pn.InterfaceC39118a
    /* renamed from: f */
    public int mo159271f(final String cataId, final String key) {
        this.f142239a.assertNotSuspendingTransaction();
        SupportSQLiteStatement supportSQLiteStatementAcquire = this.f142241c.acquire();
        if (cataId == null) {
            supportSQLiteStatementAcquire.bindNull(1);
        } else {
            supportSQLiteStatementAcquire.bindString(1, cataId);
        }
        if (key == null) {
            supportSQLiteStatementAcquire.bindNull(2);
        } else {
            supportSQLiteStatementAcquire.bindString(2, key);
        }
        try {
            this.f142239a.beginTransaction();
            try {
                int iExecuteUpdateDelete = supportSQLiteStatementAcquire.executeUpdateDelete();
                this.f142239a.setTransactionSuccessful();
                return iExecuteUpdateDelete;
            } finally {
                this.f142239a.endTransaction();
            }
        } finally {
            this.f142241c.release(supportSQLiteStatementAcquire);
        }
    }

    public C39119b(@NonNull final RoomDatabase __db) {
        this.f142239a = __db;
        this.f142240b = new a(__db);
        this.f142241c = new b(__db);
        this.f142242d = new c(__db);
        this.f142243e = new EntityUpsertionAdapter<>(new d(__db), new e(__db));
    }
}
