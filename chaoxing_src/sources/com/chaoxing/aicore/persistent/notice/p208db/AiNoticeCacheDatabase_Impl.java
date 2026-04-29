package com.chaoxing.aicore.persistent.notice.p208db;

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
import com.meizu.cloud.pushsdk.constants.PushConstants;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSSQLiteInstrumentation;
import com.umeng.analytics.AnalyticsConfig;
import hk.C33666o;
import hk.C33668q;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import ml.C37777n;
import p1039w5.C41130b;
import p1039w5.InterfaceC41129a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class AiNoticeCacheDatabase_Impl extends AiNoticeCacheDatabase {

    /* renamed from: f */
    public volatile InterfaceC41129a f17122f;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.aicore.persistent.notice.db.AiNoticeCacheDatabase_Impl$a */
    public class C5835a extends RoomOpenHelper.Delegate {
        public C5835a(int version) {
            super(version);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.room.RoomOpenHelper.Delegate
        public void createAllTables(@NonNull final SupportSQLiteDatabase db2) throws SQLException {
            boolean z11 = db2 instanceof SQLiteDatabase;
            if (z11) {
                NBSSQLiteInstrumentation.execSQL((SQLiteDatabase) db2, "CREATE TABLE IF NOT EXISTS `ai_notice_cache` (`puid` TEXT NOT NULL, `sourceType` INTEGER NOT NULL, `noticeId` INTEGER NOT NULL, `attachmentJson` TEXT, `courseName` TEXT, `courseType` TEXT, `title` TEXT, `startTime` INTEGER NOT NULL, `endTime` INTEGER NOT NULL, `courseId` TEXT, `key` TEXT NOT NULL, `readCount` INTEGER NOT NULL, `pushMessage` INTEGER NOT NULL, `readStatus` INTEGER NOT NULL, PRIMARY KEY(`puid`, `key`))");
            } else {
                db2.execSQL("CREATE TABLE IF NOT EXISTS `ai_notice_cache` (`puid` TEXT NOT NULL, `sourceType` INTEGER NOT NULL, `noticeId` INTEGER NOT NULL, `attachmentJson` TEXT, `courseName` TEXT, `courseType` TEXT, `title` TEXT, `startTime` INTEGER NOT NULL, `endTime` INTEGER NOT NULL, `courseId` TEXT, `key` TEXT NOT NULL, `readCount` INTEGER NOT NULL, `pushMessage` INTEGER NOT NULL, `readStatus` INTEGER NOT NULL, PRIMARY KEY(`puid`, `key`))");
            }
            if (z11) {
                NBSSQLiteInstrumentation.execSQL((SQLiteDatabase) db2, RoomMasterTable.CREATE_QUERY);
            } else {
                db2.execSQL(RoomMasterTable.CREATE_QUERY);
            }
            if (z11) {
                NBSSQLiteInstrumentation.execSQL((SQLiteDatabase) db2, "INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, 'da3fe1ccad6fc486a1876decc834f03f')");
            } else {
                db2.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, 'da3fe1ccad6fc486a1876decc834f03f')");
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.room.RoomOpenHelper.Delegate
        public void dropAllTables(@NonNull final SupportSQLiteDatabase db2) throws SQLException {
            if (db2 instanceof SQLiteDatabase) {
                NBSSQLiteInstrumentation.execSQL((SQLiteDatabase) db2, "DROP TABLE IF EXISTS `ai_notice_cache`");
            } else {
                db2.execSQL("DROP TABLE IF EXISTS `ai_notice_cache`");
            }
            List list = ((RoomDatabase) AiNoticeCacheDatabase_Impl.this).mCallbacks;
            if (list != null) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    ((RoomDatabase.Callback) it.next()).onDestructiveMigration(db2);
                }
            }
        }

        @Override // androidx.room.RoomOpenHelper.Delegate
        public void onCreate(@NonNull final SupportSQLiteDatabase db2) {
            List list = ((RoomDatabase) AiNoticeCacheDatabase_Impl.this).mCallbacks;
            if (list != null) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    ((RoomDatabase.Callback) it.next()).onCreate(db2);
                }
            }
        }

        @Override // androidx.room.RoomOpenHelper.Delegate
        public void onOpen(@NonNull final SupportSQLiteDatabase db2) {
            ((RoomDatabase) AiNoticeCacheDatabase_Impl.this).mDatabase = db2;
            AiNoticeCacheDatabase_Impl.this.internalInitInvalidationTracker(db2);
            List list = ((RoomDatabase) AiNoticeCacheDatabase_Impl.this).mCallbacks;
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
            map.put("puid", new TableInfo.Column("puid", "TEXT", true, 1, null, 1));
            map.put("sourceType", new TableInfo.Column("sourceType", "INTEGER", true, 0, null, 1));
            map.put(C33668q.f128738h, new TableInfo.Column(C33668q.f128738h, "INTEGER", true, 0, null, 1));
            map.put("attachmentJson", new TableInfo.Column("attachmentJson", "TEXT", false, 0, null, 1));
            map.put("courseName", new TableInfo.Column("courseName", "TEXT", false, 0, null, 1));
            map.put("courseType", new TableInfo.Column("courseType", "TEXT", false, 0, null, 1));
            map.put("title", new TableInfo.Column("title", "TEXT", false, 0, null, 1));
            map.put(AnalyticsConfig.RTD_START_TIME, new TableInfo.Column(AnalyticsConfig.RTD_START_TIME, "INTEGER", true, 0, null, 1));
            map.put("endTime", new TableInfo.Column("endTime", "INTEGER", true, 0, null, 1));
            map.put("courseId", new TableInfo.Column("courseId", "TEXT", false, 0, null, 1));
            map.put("key", new TableInfo.Column("key", "TEXT", true, 2, null, 1));
            map.put(C37777n.f139418q, new TableInfo.Column(C37777n.f139418q, "INTEGER", true, 0, null, 1));
            map.put(PushConstants.MZ_PUSH_PRIVATE_MESSAGE, new TableInfo.Column(PushConstants.MZ_PUSH_PRIVATE_MESSAGE, "INTEGER", true, 0, null, 1));
            map.put(C33666o.f128714v, new TableInfo.Column(C33666o.f128714v, "INTEGER", true, 0, null, 1));
            TableInfo tableInfo = new TableInfo(AiNoticeCacheDatabase.f17117a, map, new HashSet(0), new HashSet(0));
            TableInfo tableInfo2 = TableInfo.read(db2, AiNoticeCacheDatabase.f17117a);
            if (tableInfo.equals(tableInfo2)) {
                return new RoomOpenHelper.ValidationResult(true, null);
            }
            return new RoomOpenHelper.ValidationResult(false, "ai_notice_cache(com.chaoxing.aicore.persistent.notice.db.model.AiNoticeCache).\n Expected:\n" + tableInfo + "\n Found:\n" + tableInfo2);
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
        return new InvalidationTracker(this, new HashMap(0), new HashMap(0), AiNoticeCacheDatabase.f17117a);
    }

    @Override // androidx.room.RoomDatabase
    @NonNull
    public SupportSQLiteOpenHelper createOpenHelper(@NonNull final DatabaseConfiguration config) {
        return config.sqliteOpenHelperFactory.create(SupportSQLiteOpenHelper.Configuration.builder(config.context).name(config.name).callback(new RoomOpenHelper(config, new C5835a(3), "da3fe1ccad6fc486a1876decc834f03f", "88fefcb1d1ab50a56504f1ebc39e806e")).build());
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
        map.put(InterfaceC41129a.class, C41130b.m166415l());
        return map;
    }

    @Override // com.chaoxing.aicore.persistent.notice.p208db.AiNoticeCacheDatabase
    /* renamed from: i */
    public InterfaceC41129a mo19536i() {
        InterfaceC41129a interfaceC41129a;
        if (this.f17122f != null) {
            return this.f17122f;
        }
        synchronized (this) {
            try {
                if (this.f17122f == null) {
                    this.f17122f = new C41130b(this);
                }
                interfaceC41129a = this.f17122f;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return interfaceC41129a;
    }
}
