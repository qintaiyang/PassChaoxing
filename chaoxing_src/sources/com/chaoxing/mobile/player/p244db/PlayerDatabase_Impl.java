package com.chaoxing.mobile.player.p244db;

import al.C0160d;
import al.InterfaceC0157a;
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
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public final class PlayerDatabase_Impl extends PlayerDatabase {

    /* renamed from: e */
    public volatile InterfaceC0157a f75912e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.player.db.PlayerDatabase_Impl$a */
    public class C20655a extends RoomOpenHelper.Delegate {
        public C20655a(int version) {
            super(version);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.room.RoomOpenHelper.Delegate
        public void createAllTables(@NonNull final SupportSQLiteDatabase db2) throws SQLException {
            boolean z11 = db2 instanceof SQLiteDatabase;
            if (z11) {
                NBSSQLiteInstrumentation.execSQL((SQLiteDatabase) db2, "CREATE TABLE IF NOT EXISTS `records_coursePlay` (`video_id` TEXT NOT NULL, `chapter_id` TEXT NOT NULL, `courseId` TEXT, `classId` TEXT, `puid` TEXT NOT NULL, `video_name` TEXT, `duration` INTEGER NOT NULL, `playing_time` INTEGER NOT NULL, `max_played_time` INTEGER NOT NULL, `insert_time` INTEGER NOT NULL, PRIMARY KEY(`video_id`, `chapter_id`, `puid`))");
            } else {
                db2.execSQL("CREATE TABLE IF NOT EXISTS `records_coursePlay` (`video_id` TEXT NOT NULL, `chapter_id` TEXT NOT NULL, `courseId` TEXT, `classId` TEXT, `puid` TEXT NOT NULL, `video_name` TEXT, `duration` INTEGER NOT NULL, `playing_time` INTEGER NOT NULL, `max_played_time` INTEGER NOT NULL, `insert_time` INTEGER NOT NULL, PRIMARY KEY(`video_id`, `chapter_id`, `puid`))");
            }
            if (z11) {
                NBSSQLiteInstrumentation.execSQL((SQLiteDatabase) db2, RoomMasterTable.CREATE_QUERY);
            } else {
                db2.execSQL(RoomMasterTable.CREATE_QUERY);
            }
            if (z11) {
                NBSSQLiteInstrumentation.execSQL((SQLiteDatabase) db2, "INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '19e1bd0923cae84ec7c10b0cd90b1880')");
            } else {
                db2.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '19e1bd0923cae84ec7c10b0cd90b1880')");
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.room.RoomOpenHelper.Delegate
        public void dropAllTables(@NonNull final SupportSQLiteDatabase db2) throws SQLException {
            if (db2 instanceof SQLiteDatabase) {
                NBSSQLiteInstrumentation.execSQL((SQLiteDatabase) db2, "DROP TABLE IF EXISTS `records_coursePlay`");
            } else {
                db2.execSQL("DROP TABLE IF EXISTS `records_coursePlay`");
            }
            List list = ((RoomDatabase) PlayerDatabase_Impl.this).mCallbacks;
            if (list != null) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    ((RoomDatabase.Callback) it.next()).onDestructiveMigration(db2);
                }
            }
        }

        @Override // androidx.room.RoomOpenHelper.Delegate
        public void onCreate(@NonNull final SupportSQLiteDatabase db2) {
            List list = ((RoomDatabase) PlayerDatabase_Impl.this).mCallbacks;
            if (list != null) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    ((RoomDatabase.Callback) it.next()).onCreate(db2);
                }
            }
        }

        @Override // androidx.room.RoomOpenHelper.Delegate
        public void onOpen(@NonNull final SupportSQLiteDatabase db2) {
            ((RoomDatabase) PlayerDatabase_Impl.this).mDatabase = db2;
            PlayerDatabase_Impl.this.internalInitInvalidationTracker(db2);
            List list = ((RoomDatabase) PlayerDatabase_Impl.this).mCallbacks;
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
            HashMap map = new HashMap(10);
            map.put(C33688c.d.f128909b, new TableInfo.Column(C33688c.d.f128909b, "TEXT", true, 1, null, 1));
            map.put("chapter_id", new TableInfo.Column("chapter_id", "TEXT", true, 2, null, 1));
            map.put("courseId", new TableInfo.Column("courseId", "TEXT", false, 0, null, 1));
            map.put("classId", new TableInfo.Column("classId", "TEXT", false, 0, null, 1));
            map.put("puid", new TableInfo.Column("puid", "TEXT", true, 3, null, 1));
            map.put(C33688c.d.f128910c, new TableInfo.Column(C33688c.d.f128910c, "TEXT", false, 0, null, 1));
            map.put("duration", new TableInfo.Column("duration", "INTEGER", true, 0, null, 1));
            map.put("playing_time", new TableInfo.Column("playing_time", "INTEGER", true, 0, null, 1));
            map.put("max_played_time", new TableInfo.Column("max_played_time", "INTEGER", true, 0, null, 1));
            map.put("insert_time", new TableInfo.Column("insert_time", "INTEGER", true, 0, null, 1));
            TableInfo tableInfo = new TableInfo("records_coursePlay", map, new HashSet(0), new HashSet(0));
            TableInfo tableInfo2 = TableInfo.read(db2, "records_coursePlay");
            if (tableInfo.equals(tableInfo2)) {
                return new RoomOpenHelper.ValidationResult(true, null);
            }
            return new RoomOpenHelper.ValidationResult(false, "records_coursePlay(com.chaoxing.mobile.player.course.db.CoursePlayRecord).\n Expected:\n" + tableInfo + "\n Found:\n" + tableInfo2);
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
                NBSSQLiteInstrumentation.execSQL((SQLiteDatabase) writableDatabase, "DELETE FROM `records_coursePlay`");
            } else {
                writableDatabase.execSQL("DELETE FROM `records_coursePlay`");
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
        return new InvalidationTracker(this, new HashMap(0), new HashMap(0), "records_coursePlay");
    }

    @Override // androidx.room.RoomDatabase
    @NonNull
    public SupportSQLiteOpenHelper createOpenHelper(@NonNull final DatabaseConfiguration config) {
        return config.sqliteOpenHelperFactory.create(SupportSQLiteOpenHelper.Configuration.builder(config.context).name(config.name).callback(new RoomOpenHelper(config, new C20655a(3), "19e1bd0923cae84ec7c10b0cd90b1880", "979fbcb95c604698e589e37b6a87a8eb")).build());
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
        map.put(InterfaceC0157a.class, C0160d.m907f());
        return map;
    }

    @Override // com.chaoxing.mobile.player.p244db.PlayerDatabase
    /* renamed from: h */
    public InterfaceC0157a mo81714h() {
        InterfaceC0157a interfaceC0157a;
        if (this.f75912e != null) {
            return this.f75912e;
        }
        synchronized (this) {
            try {
                if (this.f75912e == null) {
                    this.f75912e = new C0160d(this);
                }
                interfaceC0157a = this.f75912e;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return interfaceC0157a;
    }
}
