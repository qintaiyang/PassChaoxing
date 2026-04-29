package com.chaoxing.videoplayer.p270db;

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
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSSQLiteInstrumentation;
import ht.C33688c;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public final class PlayerDatabase_Impl extends PlayerDatabase {

    /* renamed from: c */
    public volatile InterfaceC24980c f95252c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.videoplayer.db.PlayerDatabase_Impl$a */
    public class C24976a extends RoomOpenHelper.Delegate {
        public C24976a(int version) {
            super(version);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.room.RoomOpenHelper.Delegate
        public void createAllTables(SupportSQLiteDatabase _db) throws SQLException {
            boolean z11 = _db instanceof SQLiteDatabase;
            if (z11) {
                NBSSQLiteInstrumentation.execSQL((SQLiteDatabase) _db, "CREATE TABLE IF NOT EXISTS `record_video` (`video_id` TEXT NOT NULL, `ext_id` TEXT NOT NULL, `puid` TEXT NOT NULL, `video_name` TEXT, `duration` INTEGER NOT NULL, `playing_time` INTEGER NOT NULL, `insert_time` INTEGER NOT NULL, `extract` TEXT, PRIMARY KEY(`video_id`, `ext_id`, `puid`))");
            } else {
                _db.execSQL("CREATE TABLE IF NOT EXISTS `record_video` (`video_id` TEXT NOT NULL, `ext_id` TEXT NOT NULL, `puid` TEXT NOT NULL, `video_name` TEXT, `duration` INTEGER NOT NULL, `playing_time` INTEGER NOT NULL, `insert_time` INTEGER NOT NULL, `extract` TEXT, PRIMARY KEY(`video_id`, `ext_id`, `puid`))");
            }
            if (z11) {
                NBSSQLiteInstrumentation.execSQL((SQLiteDatabase) _db, RoomMasterTable.CREATE_QUERY);
            } else {
                _db.execSQL(RoomMasterTable.CREATE_QUERY);
            }
            if (z11) {
                NBSSQLiteInstrumentation.execSQL((SQLiteDatabase) _db, "INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '3250b349fbd78455c70e97f25d9fa8eb')");
            } else {
                _db.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '3250b349fbd78455c70e97f25d9fa8eb')");
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.room.RoomOpenHelper.Delegate
        public void dropAllTables(SupportSQLiteDatabase _db) throws SQLException {
            if (_db instanceof SQLiteDatabase) {
                NBSSQLiteInstrumentation.execSQL((SQLiteDatabase) _db, "DROP TABLE IF EXISTS `record_video`");
            } else {
                _db.execSQL("DROP TABLE IF EXISTS `record_video`");
            }
            if (((RoomDatabase) PlayerDatabase_Impl.this).mCallbacks != null) {
                int size = ((RoomDatabase) PlayerDatabase_Impl.this).mCallbacks.size();
                for (int i11 = 0; i11 < size; i11++) {
                    ((RoomDatabase.Callback) ((RoomDatabase) PlayerDatabase_Impl.this).mCallbacks.get(i11)).onDestructiveMigration(_db);
                }
            }
        }

        @Override // androidx.room.RoomOpenHelper.Delegate
        public void onCreate(SupportSQLiteDatabase _db) {
            if (((RoomDatabase) PlayerDatabase_Impl.this).mCallbacks != null) {
                int size = ((RoomDatabase) PlayerDatabase_Impl.this).mCallbacks.size();
                for (int i11 = 0; i11 < size; i11++) {
                    ((RoomDatabase.Callback) ((RoomDatabase) PlayerDatabase_Impl.this).mCallbacks.get(i11)).onCreate(_db);
                }
            }
        }

        @Override // androidx.room.RoomOpenHelper.Delegate
        public void onOpen(SupportSQLiteDatabase _db) {
            ((RoomDatabase) PlayerDatabase_Impl.this).mDatabase = _db;
            PlayerDatabase_Impl.this.internalInitInvalidationTracker(_db);
            if (((RoomDatabase) PlayerDatabase_Impl.this).mCallbacks != null) {
                int size = ((RoomDatabase) PlayerDatabase_Impl.this).mCallbacks.size();
                for (int i11 = 0; i11 < size; i11++) {
                    ((RoomDatabase.Callback) ((RoomDatabase) PlayerDatabase_Impl.this).mCallbacks.get(i11)).onOpen(_db);
                }
            }
        }

        @Override // androidx.room.RoomOpenHelper.Delegate
        public RoomOpenHelper.ValidationResult onValidateSchema(SupportSQLiteDatabase _db) {
            HashMap map = new HashMap(8);
            map.put(C33688c.d.f128909b, new TableInfo.Column(C33688c.d.f128909b, "TEXT", true, 1, null, 1));
            map.put("ext_id", new TableInfo.Column("ext_id", "TEXT", true, 2, null, 1));
            map.put("puid", new TableInfo.Column("puid", "TEXT", true, 3, null, 1));
            map.put(C33688c.d.f128910c, new TableInfo.Column(C33688c.d.f128910c, "TEXT", false, 0, null, 1));
            map.put("duration", new TableInfo.Column("duration", "INTEGER", true, 0, null, 1));
            map.put("playing_time", new TableInfo.Column("playing_time", "INTEGER", true, 0, null, 1));
            map.put("insert_time", new TableInfo.Column("insert_time", "INTEGER", true, 0, null, 1));
            map.put("extract", new TableInfo.Column("extract", "TEXT", false, 0, null, 1));
            TableInfo tableInfo = new TableInfo("record_video", map, new HashSet(0), new HashSet(0));
            TableInfo tableInfo2 = TableInfo.read(_db, "record_video");
            if (tableInfo.equals(tableInfo2)) {
                return new RoomOpenHelper.ValidationResult(true, null);
            }
            return new RoomOpenHelper.ValidationResult(false, "record_video(com.chaoxing.videoplayer.db.PlayerRecord).\n Expected:\n" + tableInfo + "\n Found:\n" + tableInfo2);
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
                NBSSQLiteInstrumentation.execSQL((SQLiteDatabase) writableDatabase, "DELETE FROM `record_video`");
            } else {
                writableDatabase.execSQL("DELETE FROM `record_video`");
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
        return new InvalidationTracker(this, new HashMap(0), new HashMap(0), "record_video");
    }

    @Override // androidx.room.RoomDatabase
    public SupportSQLiteOpenHelper createOpenHelper(DatabaseConfiguration configuration) {
        return configuration.sqliteOpenHelperFactory.create(SupportSQLiteOpenHelper.Configuration.builder(configuration.context).name(configuration.name).callback(new RoomOpenHelper(configuration, new C24976a(1), "3250b349fbd78455c70e97f25d9fa8eb", "eba5db69571e09fca7c9a1fdab029825")).build());
    }

    @Override // androidx.room.RoomDatabase
    public Set<Class<? extends AutoMigrationSpec>> getRequiredAutoMigrationSpecs() {
        return new HashSet();
    }

    @Override // androidx.room.RoomDatabase
    public Map<Class<?>, List<Class<?>>> getRequiredTypeConverters() {
        HashMap map = new HashMap();
        map.put(InterfaceC24980c.class, C24981d.m102456d());
        return map;
    }

    @Override // com.chaoxing.videoplayer.p270db.PlayerDatabase
    /* renamed from: i */
    public InterfaceC24980c mo102426i() {
        InterfaceC24980c interfaceC24980c;
        if (this.f95252c != null) {
            return this.f95252c;
        }
        synchronized (this) {
            try {
                if (this.f95252c == null) {
                    this.f95252c = new C24981d(this);
                }
                interfaceC24980c = this.f95252c;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return interfaceC24980c;
    }
}
