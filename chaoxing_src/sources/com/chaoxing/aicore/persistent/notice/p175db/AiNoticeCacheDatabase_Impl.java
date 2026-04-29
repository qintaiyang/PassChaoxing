package com.chaoxing.aicore.persistent.notice.p175db;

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
import androidx.sqlite.p003db.SupportSQLiteDatabase;
import androidx.sqlite.p003db.SupportSQLiteOpenHelper;
import com.alipay.sdk.widget.C3978d;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.chaoxing.aicore.persistent.message.C5281m;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSSQLiteInstrumentation;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p383w5.C7689b;
import p383w5.InterfaceC7688a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class AiNoticeCacheDatabase_Impl extends AiNoticeCacheDatabase {

    /* renamed from: f */
    public volatile InterfaceC7688a f15395f;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.aicore.persistent.notice.db.AiNoticeCacheDatabase_Impl$a */
    public class C5309a extends RoomOpenHelper.Delegate {
        public C5309a(int version) {
            super(version);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.room.RoomOpenHelper.Delegate
        public void createAllTables(@NonNull final SupportSQLiteDatabase db) throws SQLException {
            boolean z9 = db instanceof SQLiteDatabase;
            if (z9) {
                NBSSQLiteInstrumentation.execSQL((SQLiteDatabase) db, "CREATE TABLE IF NOT EXISTS `ai_notice_cache` (`puid` TEXT NOT NULL, `sourceType` INTEGER NOT NULL, `noticeId` INTEGER NOT NULL, `attachmentJson` TEXT, `courseName` TEXT, `courseType` TEXT, `title` TEXT, `startTime` INTEGER NOT NULL, `endTime` INTEGER NOT NULL, `courseId` TEXT, `key` TEXT NOT NULL, `readCount` INTEGER NOT NULL, `pushMessage` INTEGER NOT NULL, `readStatus` INTEGER NOT NULL, PRIMARY KEY(`puid`, `key`))");
            } else {
                db.execSQL("CREATE TABLE IF NOT EXISTS `ai_notice_cache` (`puid` TEXT NOT NULL, `sourceType` INTEGER NOT NULL, `noticeId` INTEGER NOT NULL, `attachmentJson` TEXT, `courseName` TEXT, `courseType` TEXT, `title` TEXT, `startTime` INTEGER NOT NULL, `endTime` INTEGER NOT NULL, `courseId` TEXT, `key` TEXT NOT NULL, `readCount` INTEGER NOT NULL, `pushMessage` INTEGER NOT NULL, `readStatus` INTEGER NOT NULL, PRIMARY KEY(`puid`, `key`))");
            }
            if (z9) {
                NBSSQLiteInstrumentation.execSQL((SQLiteDatabase) db, RoomMasterTable.CREATE_QUERY);
            } else {
                db.execSQL(RoomMasterTable.CREATE_QUERY);
            }
            if (z9) {
                NBSSQLiteInstrumentation.execSQL((SQLiteDatabase) db, "INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, 'da3fe1ccad6fc486a1876decc834f03f')");
            } else {
                db.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, 'da3fe1ccad6fc486a1876decc834f03f')");
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.room.RoomOpenHelper.Delegate
        public void dropAllTables(@NonNull final SupportSQLiteDatabase db) throws SQLException {
            if (db instanceof SQLiteDatabase) {
                NBSSQLiteInstrumentation.execSQL((SQLiteDatabase) db, "DROP TABLE IF EXISTS `ai_notice_cache`");
            } else {
                db.execSQL("DROP TABLE IF EXISTS `ai_notice_cache`");
            }
            List list = ((RoomDatabase) AiNoticeCacheDatabase_Impl.this).mCallbacks;
            if (list != null) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    ((RoomDatabase.Callback) it.next()).onDestructiveMigration(db);
                }
            }
        }

        @Override // androidx.room.RoomOpenHelper.Delegate
        public void onCreate(@NonNull final SupportSQLiteDatabase db) {
            List list = ((RoomDatabase) AiNoticeCacheDatabase_Impl.this).mCallbacks;
            if (list != null) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    ((RoomDatabase.Callback) it.next()).onCreate(db);
                }
            }
        }

        @Override // androidx.room.RoomOpenHelper.Delegate
        public void onOpen(@NonNull final SupportSQLiteDatabase db) {
            ((RoomDatabase) AiNoticeCacheDatabase_Impl.this).mDatabase = db;
            AiNoticeCacheDatabase_Impl.this.internalInitInvalidationTracker(db);
            List list = ((RoomDatabase) AiNoticeCacheDatabase_Impl.this).mCallbacks;
            if (list != null) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    ((RoomDatabase.Callback) it.next()).onOpen(db);
                }
            }
        }

        @Override // androidx.room.RoomOpenHelper.Delegate
        @NonNull
        public RoomOpenHelper.ValidationResult onValidateSchema(@NonNull final SupportSQLiteDatabase db) {
            HashMap map = new HashMap(14);
            map.put(MapBundleKey.MapObjKey.OBJ_PUID, new TableInfo.Column(MapBundleKey.MapObjKey.OBJ_PUID, C5281m.f15347c, true, 1, null, 1));
            map.put("sourceType", new TableInfo.Column("sourceType", "INTEGER", true, 0, null, 1));
            map.put("noticeId", new TableInfo.Column("noticeId", "INTEGER", true, 0, null, 1));
            map.put("attachmentJson", new TableInfo.Column("attachmentJson", C5281m.f15347c, false, 0, null, 1));
            map.put("courseName", new TableInfo.Column("courseName", C5281m.f15347c, false, 0, null, 1));
            map.put("courseType", new TableInfo.Column("courseType", C5281m.f15347c, false, 0, null, 1));
            map.put(C3978d.f8041v, new TableInfo.Column(C3978d.f8041v, C5281m.f15347c, false, 0, null, 1));
            map.put("startTime", new TableInfo.Column("startTime", "INTEGER", true, 0, null, 1));
            map.put("endTime", new TableInfo.Column("endTime", "INTEGER", true, 0, null, 1));
            map.put("courseId", new TableInfo.Column("courseId", C5281m.f15347c, false, 0, null, 1));
            map.put("key", new TableInfo.Column("key", C5281m.f15347c, true, 2, null, 1));
            map.put("readCount", new TableInfo.Column("readCount", "INTEGER", true, 0, null, 1));
            map.put("pushMessage", new TableInfo.Column("pushMessage", "INTEGER", true, 0, null, 1));
            map.put("readStatus", new TableInfo.Column("readStatus", "INTEGER", true, 0, null, 1));
            TableInfo tableInfo = new TableInfo(AiNoticeCacheDatabase.f15390a, map, new HashSet(0), new HashSet(0));
            TableInfo tableInfo2 = TableInfo.read(db, AiNoticeCacheDatabase.f15390a);
            if (tableInfo.equals(tableInfo2)) {
                return new RoomOpenHelper.ValidationResult(true, null);
            }
            return new RoomOpenHelper.ValidationResult(false, "ai_notice_cache(com.chaoxing.aicore.persistent.notice.db.model.AiNoticeCache).\n Expected:\n" + tableInfo + "\n Found:\n" + tableInfo2);
        }

        @Override // androidx.room.RoomOpenHelper.Delegate
        public void onPreMigrate(@NonNull final SupportSQLiteDatabase db) {
            DBUtil.dropFtsSyncTriggers(db);
        }

        @Override // androidx.room.RoomOpenHelper.Delegate
        public void onPostMigrate(@NonNull final SupportSQLiteDatabase db) {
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
                NBSSQLiteInstrumentation.execSQL((SQLiteDatabase) writableDatabase, "DELETE FROM `ai_notice_cache`");
            } else {
                writableDatabase.execSQL("DELETE FROM `ai_notice_cache`");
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
        } catch (Throwable th) {
            super.endTransaction();
            writableDatabase.query("PRAGMA wal_checkpoint(FULL)").close();
            if (!writableDatabase.inTransaction()) {
                if (writableDatabase instanceof SQLiteDatabase) {
                    NBSSQLiteInstrumentation.execSQL((SQLiteDatabase) writableDatabase, "VACUUM");
                } else {
                    writableDatabase.execSQL("VACUUM");
                }
            }
            throw th;
        }
    }

    @Override // androidx.room.RoomDatabase
    @NonNull
    public InvalidationTracker createInvalidationTracker() {
        return new InvalidationTracker(this, new HashMap(0), new HashMap(0), AiNoticeCacheDatabase.f15390a);
    }

    @Override // androidx.room.RoomDatabase
    @NonNull
    public SupportSQLiteOpenHelper createOpenHelper(@NonNull final DatabaseConfiguration config) {
        return config.sqliteOpenHelperFactory.create(SupportSQLiteOpenHelper.Configuration.builder(config.context).name(config.name).callback(new RoomOpenHelper(config, new C5309a(3), "da3fe1ccad6fc486a1876decc834f03f", "88fefcb1d1ab50a56504f1ebc39e806e")).build());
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
        map.put(InterfaceC7688a.class, C7689b.m25184l());
        return map;
    }

    @Override // com.chaoxing.aicore.persistent.notice.p175db.AiNoticeCacheDatabase
    /* renamed from: i */
    public InterfaceC7688a mo16276i() {
        InterfaceC7688a interfaceC7688a;
        if (this.f15395f != null) {
            return this.f15395f;
        }
        synchronized (this) {
            try {
                if (this.f15395f == null) {
                    this.f15395f = new C7689b(this);
                }
                interfaceC7688a = this.f15395f;
            } catch (Throwable th) {
                throw th;
            }
        }
        return interfaceC7688a;
    }
}
