package com.chaoxing.videoplayer.cache2.p269db;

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
import bw.C3029b;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSSQLiteInstrumentation;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p1083xe.C41381a;
import p897qt.C39323c;
import p897qt.InterfaceC39322b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public final class VideoCacheDatabase_Impl extends VideoCacheDatabase {

    /* renamed from: c */
    public volatile InterfaceC39322b f95227c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.videoplayer.cache2.db.VideoCacheDatabase_Impl$a */
    public class C24972a extends RoomOpenHelper.Delegate {
        public C24972a(int version) {
            super(version);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.room.RoomOpenHelper.Delegate
        public void createAllTables(SupportSQLiteDatabase _db) throws SQLException {
            boolean z11 = _db instanceof SQLiteDatabase;
            if (z11) {
                NBSSQLiteInstrumentation.execSQL((SQLiteDatabase) _db, "CREATE TABLE IF NOT EXISTS `video_cache` (`cacheId` TEXT NOT NULL, `url` TEXT, `objectId` TEXT, `data` TEXT, `cacheDir` TEXT, `createTime` INTEGER NOT NULL, `updateTime` INTEGER NOT NULL, PRIMARY KEY(`cacheId`))");
            } else {
                _db.execSQL("CREATE TABLE IF NOT EXISTS `video_cache` (`cacheId` TEXT NOT NULL, `url` TEXT, `objectId` TEXT, `data` TEXT, `cacheDir` TEXT, `createTime` INTEGER NOT NULL, `updateTime` INTEGER NOT NULL, PRIMARY KEY(`cacheId`))");
            }
            if (z11) {
                NBSSQLiteInstrumentation.execSQL((SQLiteDatabase) _db, RoomMasterTable.CREATE_QUERY);
            } else {
                _db.execSQL(RoomMasterTable.CREATE_QUERY);
            }
            if (z11) {
                NBSSQLiteInstrumentation.execSQL((SQLiteDatabase) _db, "INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '7d1ce12c7a73729045d3b9b3aaa776be')");
            } else {
                _db.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '7d1ce12c7a73729045d3b9b3aaa776be')");
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.room.RoomOpenHelper.Delegate
        public void dropAllTables(SupportSQLiteDatabase _db) throws SQLException {
            if (_db instanceof SQLiteDatabase) {
                NBSSQLiteInstrumentation.execSQL((SQLiteDatabase) _db, "DROP TABLE IF EXISTS `video_cache`");
            } else {
                _db.execSQL("DROP TABLE IF EXISTS `video_cache`");
            }
            if (((RoomDatabase) VideoCacheDatabase_Impl.this).mCallbacks != null) {
                int size = ((RoomDatabase) VideoCacheDatabase_Impl.this).mCallbacks.size();
                for (int i11 = 0; i11 < size; i11++) {
                    ((RoomDatabase.Callback) ((RoomDatabase) VideoCacheDatabase_Impl.this).mCallbacks.get(i11)).onDestructiveMigration(_db);
                }
            }
        }

        @Override // androidx.room.RoomOpenHelper.Delegate
        public void onCreate(SupportSQLiteDatabase _db) {
            if (((RoomDatabase) VideoCacheDatabase_Impl.this).mCallbacks != null) {
                int size = ((RoomDatabase) VideoCacheDatabase_Impl.this).mCallbacks.size();
                for (int i11 = 0; i11 < size; i11++) {
                    ((RoomDatabase.Callback) ((RoomDatabase) VideoCacheDatabase_Impl.this).mCallbacks.get(i11)).onCreate(_db);
                }
            }
        }

        @Override // androidx.room.RoomOpenHelper.Delegate
        public void onOpen(SupportSQLiteDatabase _db) {
            ((RoomDatabase) VideoCacheDatabase_Impl.this).mDatabase = _db;
            VideoCacheDatabase_Impl.this.internalInitInvalidationTracker(_db);
            if (((RoomDatabase) VideoCacheDatabase_Impl.this).mCallbacks != null) {
                int size = ((RoomDatabase) VideoCacheDatabase_Impl.this).mCallbacks.size();
                for (int i11 = 0; i11 < size; i11++) {
                    ((RoomDatabase.Callback) ((RoomDatabase) VideoCacheDatabase_Impl.this).mCallbacks.get(i11)).onOpen(_db);
                }
            }
        }

        @Override // androidx.room.RoomOpenHelper.Delegate
        public RoomOpenHelper.ValidationResult onValidateSchema(SupportSQLiteDatabase _db) {
            HashMap map = new HashMap(7);
            map.put("cacheId", new TableInfo.Column("cacheId", "TEXT", true, 1, null, 1));
            map.put("url", new TableInfo.Column("url", "TEXT", false, 0, null, 1));
            map.put("objectId", new TableInfo.Column("objectId", "TEXT", false, 0, null, 1));
            map.put("data", new TableInfo.Column("data", "TEXT", false, 0, null, 1));
            map.put("cacheDir", new TableInfo.Column("cacheDir", "TEXT", false, 0, null, 1));
            map.put(C41381a.f150575i, new TableInfo.Column(C41381a.f150575i, "INTEGER", true, 0, null, 1));
            map.put("updateTime", new TableInfo.Column("updateTime", "INTEGER", true, 0, null, 1));
            TableInfo tableInfo = new TableInfo(C3029b.f3314i, map, new HashSet(0), new HashSet(0));
            TableInfo tableInfo2 = TableInfo.read(_db, C3029b.f3314i);
            if (tableInfo.equals(tableInfo2)) {
                return new RoomOpenHelper.ValidationResult(true, null);
            }
            return new RoomOpenHelper.ValidationResult(false, "video_cache(com.chaoxing.videoplayer.cache2.VideoCache).\n Expected:\n" + tableInfo + "\n Found:\n" + tableInfo2);
        }

        @Override // androidx.room.RoomOpenHelper.Delegate
        public void onPreMigrate(SupportSQLiteDatabase _db) {
            DBUtil.dropFtsSyncTriggers(_db);
        }

        @Override // androidx.room.RoomOpenHelper.Delegate
        public void onPostMigrate(SupportSQLiteDatabase _db) {
        }
    }

    @Override // androidx.room.RoomDatabase
    public List<Migration> getAutoMigrations(@NonNull Map<Class<? extends AutoMigrationSpec>, AutoMigrationSpec> autoMigrationSpecsMap) {
        return Arrays.asList(new Migration[0]);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.room.RoomDatabase
    public void clearAllTables() throws SQLException {
        super.assertNotMainThread();
        SupportSQLiteDatabase writableDatabase = super.getOpenHelper().getWritableDatabase();
        try {
            super.beginTransaction();
            if (writableDatabase instanceof SQLiteDatabase) {
                NBSSQLiteInstrumentation.execSQL((SQLiteDatabase) writableDatabase, "DELETE FROM `video_cache`");
            } else {
                writableDatabase.execSQL("DELETE FROM `video_cache`");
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
    public InvalidationTracker createInvalidationTracker() {
        return new InvalidationTracker(this, new HashMap(0), new HashMap(0), C3029b.f3314i);
    }

    @Override // androidx.room.RoomDatabase
    public SupportSQLiteOpenHelper createOpenHelper(DatabaseConfiguration configuration) {
        return configuration.sqliteOpenHelperFactory.create(SupportSQLiteOpenHelper.Configuration.builder(configuration.context).name(configuration.name).callback(new RoomOpenHelper(configuration, new C24972a(1), "7d1ce12c7a73729045d3b9b3aaa776be", "0d9720bc1ec43d993ae2ce38e539f1d4")).build());
    }

    @Override // androidx.room.RoomDatabase
    public Set<Class<? extends AutoMigrationSpec>> getRequiredAutoMigrationSpecs() {
        return new HashSet();
    }

    @Override // androidx.room.RoomDatabase
    public Map<Class<?>, List<Class<?>>> getRequiredTypeConverters() {
        HashMap map = new HashMap();
        map.put(InterfaceC39322b.class, C39323c.m160051h());
        return map;
    }

    @Override // com.chaoxing.videoplayer.cache2.p269db.VideoCacheDatabase
    /* renamed from: i */
    public InterfaceC39322b mo102370i() {
        InterfaceC39322b interfaceC39322b;
        if (this.f95227c != null) {
            return this.f95227c;
        }
        synchronized (this) {
            try {
                if (this.f95227c == null) {
                    this.f95227c = new C39323c(this);
                }
                interfaceC39322b = this.f95227c;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return interfaceC39322b;
    }
}
