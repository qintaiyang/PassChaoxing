package com.chaoxing.mobile.courseschedule.datarepository;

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
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p920rg.C39565b;
import p920rg.C39567d;
import p920rg.InterfaceC39564a;
import p920rg.InterfaceC39566c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public final class ScheduleDataBase_Impl extends ScheduleDataBase {

    /* renamed from: c */
    public volatile InterfaceC39564a f41316c;

    /* renamed from: d */
    public volatile InterfaceC39566c f41317d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.courseschedule.datarepository.ScheduleDataBase_Impl$a */
    public class C12016a extends RoomOpenHelper.Delegate {
        public C12016a(int version) {
            super(version);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.room.RoomOpenHelper.Delegate
        public void createAllTables(@NonNull final SupportSQLiteDatabase db2) throws SQLException {
            boolean z11 = db2 instanceof SQLiteDatabase;
            if (z11) {
                NBSSQLiteInstrumentation.execSQL((SQLiteDatabase) db2, "CREATE TABLE IF NOT EXISTS `schedule_info` (`puid` TEXT NOT NULL, `curriculum` TEXT, `curriculumCode` TEXT, `lessonCode` TEXT, `currentWeek` TEXT, PRIMARY KEY(`puid`))");
            } else {
                db2.execSQL("CREATE TABLE IF NOT EXISTS `schedule_info` (`puid` TEXT NOT NULL, `curriculum` TEXT, `curriculumCode` TEXT, `lessonCode` TEXT, `currentWeek` TEXT, PRIMARY KEY(`puid`))");
            }
            if (z11) {
                NBSSQLiteInstrumentation.execSQL((SQLiteDatabase) db2, "CREATE TABLE IF NOT EXISTS `week_info` (`puid` TEXT NOT NULL, `week` TEXT NOT NULL, `lesson` TEXT, PRIMARY KEY(`puid`, `week`))");
            } else {
                db2.execSQL("CREATE TABLE IF NOT EXISTS `week_info` (`puid` TEXT NOT NULL, `week` TEXT NOT NULL, `lesson` TEXT, PRIMARY KEY(`puid`, `week`))");
            }
            if (z11) {
                NBSSQLiteInstrumentation.execSQL((SQLiteDatabase) db2, RoomMasterTable.CREATE_QUERY);
            } else {
                db2.execSQL(RoomMasterTable.CREATE_QUERY);
            }
            if (z11) {
                NBSSQLiteInstrumentation.execSQL((SQLiteDatabase) db2, "INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, 'a0d91505641839326ec64b3f0aac32fa')");
            } else {
                db2.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, 'a0d91505641839326ec64b3f0aac32fa')");
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.room.RoomOpenHelper.Delegate
        public void dropAllTables(@NonNull final SupportSQLiteDatabase db2) throws SQLException {
            boolean z11 = db2 instanceof SQLiteDatabase;
            if (z11) {
                NBSSQLiteInstrumentation.execSQL((SQLiteDatabase) db2, "DROP TABLE IF EXISTS `schedule_info`");
            } else {
                db2.execSQL("DROP TABLE IF EXISTS `schedule_info`");
            }
            if (z11) {
                NBSSQLiteInstrumentation.execSQL((SQLiteDatabase) db2, "DROP TABLE IF EXISTS `week_info`");
            } else {
                db2.execSQL("DROP TABLE IF EXISTS `week_info`");
            }
            List list = ((RoomDatabase) ScheduleDataBase_Impl.this).mCallbacks;
            if (list != null) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    ((RoomDatabase.Callback) it.next()).onDestructiveMigration(db2);
                }
            }
        }

        @Override // androidx.room.RoomOpenHelper.Delegate
        public void onCreate(@NonNull final SupportSQLiteDatabase db2) {
            List list = ((RoomDatabase) ScheduleDataBase_Impl.this).mCallbacks;
            if (list != null) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    ((RoomDatabase.Callback) it.next()).onCreate(db2);
                }
            }
        }

        @Override // androidx.room.RoomOpenHelper.Delegate
        public void onOpen(@NonNull final SupportSQLiteDatabase db2) {
            ((RoomDatabase) ScheduleDataBase_Impl.this).mDatabase = db2;
            ScheduleDataBase_Impl.this.internalInitInvalidationTracker(db2);
            List list = ((RoomDatabase) ScheduleDataBase_Impl.this).mCallbacks;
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
            HashMap map = new HashMap(5);
            map.put("puid", new TableInfo.Column("puid", "TEXT", true, 1, null, 1));
            map.put("curriculum", new TableInfo.Column("curriculum", "TEXT", false, 0, null, 1));
            map.put("curriculumCode", new TableInfo.Column("curriculumCode", "TEXT", false, 0, null, 1));
            map.put("lessonCode", new TableInfo.Column("lessonCode", "TEXT", false, 0, null, 1));
            map.put("currentWeek", new TableInfo.Column("currentWeek", "TEXT", false, 0, null, 1));
            TableInfo tableInfo = new TableInfo("schedule_info", map, new HashSet(0), new HashSet(0));
            TableInfo tableInfo2 = TableInfo.read(db2, "schedule_info");
            if (!tableInfo.equals(tableInfo2)) {
                return new RoomOpenHelper.ValidationResult(false, "schedule_info(com.chaoxing.mobile.courseschedule.bean.ScheduleInfo).\n Expected:\n" + tableInfo + "\n Found:\n" + tableInfo2);
            }
            HashMap map2 = new HashMap(3);
            map2.put("puid", new TableInfo.Column("puid", "TEXT", true, 1, null, 1));
            map2.put("week", new TableInfo.Column("week", "TEXT", true, 2, null, 1));
            map2.put("lesson", new TableInfo.Column("lesson", "TEXT", false, 0, null, 1));
            TableInfo tableInfo3 = new TableInfo("week_info", map2, new HashSet(0), new HashSet(0));
            TableInfo tableInfo4 = TableInfo.read(db2, "week_info");
            if (tableInfo3.equals(tableInfo4)) {
                return new RoomOpenHelper.ValidationResult(true, null);
            }
            return new RoomOpenHelper.ValidationResult(false, "week_info(com.chaoxing.mobile.courseschedule.bean.WeekInfo).\n Expected:\n" + tableInfo3 + "\n Found:\n" + tableInfo4);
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
                NBSSQLiteInstrumentation.execSQL((SQLiteDatabase) writableDatabase, "DELETE FROM `schedule_info`");
            } else {
                writableDatabase.execSQL("DELETE FROM `schedule_info`");
            }
            if (writableDatabase instanceof SQLiteDatabase) {
                NBSSQLiteInstrumentation.execSQL((SQLiteDatabase) writableDatabase, "DELETE FROM `week_info`");
            } else {
                writableDatabase.execSQL("DELETE FROM `week_info`");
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
        return new InvalidationTracker(this, new HashMap(0), new HashMap(0), "schedule_info", "week_info");
    }

    @Override // androidx.room.RoomDatabase
    @NonNull
    public SupportSQLiteOpenHelper createOpenHelper(@NonNull final DatabaseConfiguration config) {
        return config.sqliteOpenHelperFactory.create(SupportSQLiteOpenHelper.Configuration.builder(config.context).name(config.name).callback(new RoomOpenHelper(config, new C12016a(1), "a0d91505641839326ec64b3f0aac32fa", "0e9a0f9545b8655d5b366a7eeaf67c34")).build());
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
        map.put(InterfaceC39564a.class, C39565b.m160520e());
        map.put(InterfaceC39566c.class, C39567d.m160529g());
        return map;
    }

    @Override // com.chaoxing.mobile.courseschedule.datarepository.ScheduleDataBase
    /* renamed from: i */
    public InterfaceC39564a mo46312i() {
        InterfaceC39564a interfaceC39564a;
        if (this.f41316c != null) {
            return this.f41316c;
        }
        synchronized (this) {
            try {
                if (this.f41316c == null) {
                    this.f41316c = new C39565b(this);
                }
                interfaceC39564a = this.f41316c;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return interfaceC39564a;
    }

    @Override // com.chaoxing.mobile.courseschedule.datarepository.ScheduleDataBase
    /* renamed from: j */
    public InterfaceC39566c mo46313j() {
        InterfaceC39566c interfaceC39566c;
        if (this.f41317d != null) {
            return this.f41317d;
        }
        synchronized (this) {
            try {
                if (this.f41317d == null) {
                    this.f41317d = new C39567d(this);
                }
                interfaceC39566c = this.f41317d;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return interfaceC39566c;
    }
}
