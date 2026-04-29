package com.chaoxing.mobile.course.persistence.p224db;

import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import androidx.annotation.NonNull;
import androidx.room.DatabaseConfiguration;
import androidx.room.InvalidationTracker;
import androidx.room.RoomDatabase;
import androidx.room.RoomMasterTable;
import androidx.room.RoomOpenHelper;
import androidx.room.migration.AutoMigrationSpec;
import androidx.room.migration.Migration;
import androidx.room.util.DBUtil;
import androidx.room.util.TableInfo;
import androidx.sqlite.p020db.SupportSQLiteDatabase;
import androidx.sqlite.p020db.SupportSQLiteOpenHelper;
import com.chaoxing.mobile.course.persistence.p224db.dao.C11570b;
import com.chaoxing.mobile.course.persistence.p224db.dao.InterfaceC11569a;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSSQLiteInstrumentation;
import com.rongkecloud.chat.p437db.table.ChatTableChatsProperty;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import ml.C37780q;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public final class ClazzCacheDatabase_Impl extends ClazzCacheDatabase {

    /* renamed from: c */
    public volatile InterfaceC11569a f39593c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.course.persistence.db.ClazzCacheDatabase_Impl$a */
    public class C11566a extends RoomOpenHelper.Delegate {
        public C11566a(int version) {
            super(version);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.room.RoomOpenHelper.Delegate
        public void createAllTables(@NonNull final SupportSQLiteDatabase db2) throws SQLException {
            boolean z11 = db2 instanceof SQLiteDatabase;
            if (z11) {
                NBSSQLiteInstrumentation.execSQL((SQLiteDatabase) db2, "CREATE TABLE IF NOT EXISTS `ClazzCache` (`courseId` TEXT NOT NULL, `classId` TEXT NOT NULL, `isMirror` INTEGER NOT NULL, `fid` TEXT, `chatid` TEXT, `bbsid` TEXT, `courseName` TEXT, `clazzName` TEXT, `teacherfactor` TEXT, `imgUrl` TEXT, `role` INTEGER NOT NULL, `personid` TEXT, `puid` TEXT NOT NULL, `updateTime` INTEGER NOT NULL, PRIMARY KEY(`puid`, `classId`, `courseId`))");
            } else {
                db2.execSQL("CREATE TABLE IF NOT EXISTS `ClazzCache` (`courseId` TEXT NOT NULL, `classId` TEXT NOT NULL, `isMirror` INTEGER NOT NULL, `fid` TEXT, `chatid` TEXT, `bbsid` TEXT, `courseName` TEXT, `clazzName` TEXT, `teacherfactor` TEXT, `imgUrl` TEXT, `role` INTEGER NOT NULL, `personid` TEXT, `puid` TEXT NOT NULL, `updateTime` INTEGER NOT NULL, PRIMARY KEY(`puid`, `classId`, `courseId`))");
            }
            if (z11) {
                NBSSQLiteInstrumentation.execSQL((SQLiteDatabase) db2, RoomMasterTable.CREATE_QUERY);
            } else {
                db2.execSQL(RoomMasterTable.CREATE_QUERY);
            }
            if (z11) {
                NBSSQLiteInstrumentation.execSQL((SQLiteDatabase) db2, "INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '1426c79493d0ca105760a741f4eafda9')");
            } else {
                db2.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '1426c79493d0ca105760a741f4eafda9')");
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.room.RoomOpenHelper.Delegate
        public void dropAllTables(@NonNull final SupportSQLiteDatabase db2) throws SQLException {
            if (db2 instanceof SQLiteDatabase) {
                NBSSQLiteInstrumentation.execSQL((SQLiteDatabase) db2, "DROP TABLE IF EXISTS `ClazzCache`");
            } else {
                db2.execSQL("DROP TABLE IF EXISTS `ClazzCache`");
            }
            List list = ((RoomDatabase) ClazzCacheDatabase_Impl.this).mCallbacks;
            if (list != null) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    ((RoomDatabase.Callback) it.next()).onDestructiveMigration(db2);
                }
            }
        }

        @Override // androidx.room.RoomOpenHelper.Delegate
        public void onCreate(@NonNull final SupportSQLiteDatabase db2) {
            List list = ((RoomDatabase) ClazzCacheDatabase_Impl.this).mCallbacks;
            if (list != null) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    ((RoomDatabase.Callback) it.next()).onCreate(db2);
                }
            }
        }

        @Override // androidx.room.RoomOpenHelper.Delegate
        public void onOpen(@NonNull final SupportSQLiteDatabase db2) {
            ((RoomDatabase) ClazzCacheDatabase_Impl.this).mDatabase = db2;
            ClazzCacheDatabase_Impl.this.internalInitInvalidationTracker(db2);
            List list = ((RoomDatabase) ClazzCacheDatabase_Impl.this).mCallbacks;
            if (list != null) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    ((RoomDatabase.Callback) it.next()).onOpen(db2);
                }
            }
        }

        @Override // androidx.room.RoomOpenHelper.Delegate
        @NonNull
        public RoomOpenHelper.ValidationResult onValidateSchema(@NonNull final SupportSQLiteDatabase db2) {
            HashMap map = new HashMap(14);
            map.put("courseId", new TableInfo.Column("courseId", "TEXT", true, 3, null, 1));
            map.put("classId", new TableInfo.Column("classId", "TEXT", true, 2, null, 1));
            map.put("isMirror", new TableInfo.Column("isMirror", "INTEGER", true, 0, null, 1));
            map.put("fid", new TableInfo.Column("fid", "TEXT", false, 0, null, 1));
            map.put(ChatTableChatsProperty.CHAT_ID, new TableInfo.Column(ChatTableChatsProperty.CHAT_ID, "TEXT", false, 0, null, 1));
            map.put("bbsid", new TableInfo.Column("bbsid", "TEXT", false, 0, null, 1));
            map.put("courseName", new TableInfo.Column("courseName", "TEXT", false, 0, null, 1));
            map.put("clazzName", new TableInfo.Column("clazzName", "TEXT", false, 0, null, 1));
            map.put("teacherfactor", new TableInfo.Column("teacherfactor", "TEXT", false, 0, null, 1));
            map.put("imgUrl", new TableInfo.Column("imgUrl", "TEXT", false, 0, null, 1));
            map.put("role", new TableInfo.Column("role", "INTEGER", true, 0, null, 1));
            map.put(C37780q.f139454l, new TableInfo.Column(C37780q.f139454l, "TEXT", false, 0, null, 1));
            map.put("puid", new TableInfo.Column("puid", "TEXT", true, 1, null, 1));
            map.put("updateTime", new TableInfo.Column("updateTime", "INTEGER", true, 0, null, 1));
            TableInfo tableInfo = new TableInfo("ClazzCache", map, new HashSet(0), new HashSet(0));
            TableInfo tableInfo2 = TableInfo.read(db2, "ClazzCache");
            if (tableInfo.equals(tableInfo2)) {
                return new RoomOpenHelper.ValidationResult(true, null);
            }
            return new RoomOpenHelper.ValidationResult(false, "ClazzCache(com.chaoxing.mobile.course.persistence.db.ClazzCache).\n Expected:\n" + tableInfo + "\n Found:\n" + tableInfo2);
        }

        @Override // androidx.room.RoomOpenHelper.Delegate
        public void onPreMigrate(@NonNull final SupportSQLiteDatabase db2) {
            DBUtil.dropFtsSyncTriggers(db2);
        }

        @Override // androidx.room.RoomOpenHelper.Delegate
        public void onPostMigrate(@NonNull final SupportSQLiteDatabase db2) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.room.RoomDatabase
    public void clearAllTables() throws SQLException {
        super.assertNotMainThread();
        SupportSQLiteDatabase writableDatabase = super.getOpenHelper().getWritableDatabase();
        try {
            super.beginTransaction();
            if (writableDatabase instanceof SQLiteDatabase) {
                NBSSQLiteInstrumentation.execSQL((SQLiteDatabase) writableDatabase, "DELETE FROM `ClazzCache`");
            } else {
                writableDatabase.execSQL("DELETE FROM `ClazzCache`");
            }
            super.setTransactionSuccessful();
            super.endTransaction();
            writableDatabase.query("PRAGMA wal_checkpoint(FULL)").close();
            if (writableDatabase.inTransaction()) {
                return;
            }
            if (writableDatabase instanceof SQLiteDatabase) {
                NBSSQLiteInstrumentation.execSQL((SQLiteDatabase) writableDatabase, "VACUUM");
            } else {
                writableDatabase.execSQL("VACUUM");
            }
        } catch (Throwable th2) {
            super.endTransaction();
            writableDatabase.query("PRAGMA wal_checkpoint(FULL)").close();
            if (!writableDatabase.inTransaction()) {
                if (writableDatabase instanceof SQLiteDatabase) {
                    NBSSQLiteInstrumentation.execSQL((SQLiteDatabase) writableDatabase, "VACUUM");
                } else {
                    writableDatabase.execSQL("VACUUM");
                }
            }
            throw th2;
        }
    }

    @Override // androidx.room.RoomDatabase
    @NonNull
    public InvalidationTracker createInvalidationTracker() {
        return new InvalidationTracker(this, new HashMap(0), new HashMap(0), "ClazzCache");
    }

    @Override // androidx.room.RoomDatabase
    @NonNull
    public SupportSQLiteOpenHelper createOpenHelper(@NonNull final DatabaseConfiguration config) {
        return config.sqliteOpenHelperFactory.create(SupportSQLiteOpenHelper.Configuration.builder(config.context).name(config.name).callback(new RoomOpenHelper(config, new C11566a(1), "1426c79493d0ca105760a741f4eafda9", "8eb0f5f260508d55b710f7820e44bae5")).build());
    }

    @Override // androidx.room.RoomDatabase
    @NonNull
    public List<Migration> getAutoMigrations(@NonNull final Map<Class<? extends AutoMigrationSpec>, AutoMigrationSpec> autoMigrationSpecs) {
        return new ArrayList();
    }

    @Override // androidx.room.RoomDatabase
    @NonNull
    public Set<Class<? extends AutoMigrationSpec>> getRequiredAutoMigrationSpecs() {
        return new HashSet();
    }

    @Override // androidx.room.RoomDatabase
    @NonNull
    public Map<Class<?>, List<Class<?>>> getRequiredTypeConverters() {
        HashMap map = new HashMap();
        map.put(InterfaceC11569a.class, C11570b.m44424j());
        return map;
    }

    @Override // com.chaoxing.mobile.course.persistence.p224db.ClazzCacheDatabase
    /* renamed from: h */
    public InterfaceC11569a mo44399h() {
        InterfaceC11569a interfaceC11569a;
        if (this.f39593c != null) {
            return this.f39593c;
        }
        synchronized (this) {
            try {
                if (this.f39593c == null) {
                    this.f39593c = new C11570b(this);
                }
                interfaceC11569a = this.f39593c;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return interfaceC11569a;
    }
}
