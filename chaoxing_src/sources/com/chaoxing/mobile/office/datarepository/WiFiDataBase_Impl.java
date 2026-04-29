package com.chaoxing.mobile.office.datarepository;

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
import com.networkbench.agent.impl.harvest.ConfigurationName;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSSQLiteInstrumentation;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p924rk.C39580b;
import p924rk.C39582d;
import p924rk.InterfaceC39579a;
import p924rk.InterfaceC39581c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public final class WiFiDataBase_Impl extends WiFiDataBase {

    /* renamed from: c */
    public volatile InterfaceC39581c f73567c;

    /* renamed from: d */
    public volatile InterfaceC39579a f73568d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.office.datarepository.WiFiDataBase_Impl$a */
    public class C19999a extends RoomOpenHelper.Delegate {
        public C19999a(int version) {
            super(version);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.room.RoomOpenHelper.Delegate
        public void createAllTables(@NonNull final SupportSQLiteDatabase db2) throws SQLException {
            boolean z11 = db2 instanceof SQLiteDatabase;
            if (z11) {
                NBSSQLiteInstrumentation.execSQL((SQLiteDatabase) db2, "CREATE TABLE IF NOT EXISTS `punch_remind` (`remindId` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `puid` TEXT, `looperType` INTEGER NOT NULL, `remindTime` INTEGER NOT NULL, `happenTime` INTEGER NOT NULL, `operation` INTEGER NOT NULL, `remindType` INTEGER NOT NULL, `title` TEXT, `content` TEXT, `read` INTEGER NOT NULL, `priority` INTEGER NOT NULL, `repeat` TEXT, `open` INTEGER NOT NULL)");
            } else {
                db2.execSQL("CREATE TABLE IF NOT EXISTS `punch_remind` (`remindId` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `puid` TEXT, `looperType` INTEGER NOT NULL, `remindTime` INTEGER NOT NULL, `happenTime` INTEGER NOT NULL, `operation` INTEGER NOT NULL, `remindType` INTEGER NOT NULL, `title` TEXT, `content` TEXT, `read` INTEGER NOT NULL, `priority` INTEGER NOT NULL, `repeat` TEXT, `open` INTEGER NOT NULL)");
            }
            if (z11) {
                NBSSQLiteInstrumentation.execSQL((SQLiteDatabase) db2, "CREATE TABLE IF NOT EXISTS `punch_remind_config` (`id` INTEGER NOT NULL, `bindRemindId` INTEGER NOT NULL, `clockId1` INTEGER NOT NULL, `clockId2` INTEGER NOT NULL, `clockId3` INTEGER NOT NULL, `clockId4` INTEGER NOT NULL, `clockId5` INTEGER NOT NULL, `clockId6` INTEGER NOT NULL, `clockId7` INTEGER NOT NULL, PRIMARY KEY(`id`), FOREIGN KEY(`bindRemindId`) REFERENCES `punch_remind`(`remindId`) ON UPDATE NO ACTION ON DELETE CASCADE )");
            } else {
                db2.execSQL("CREATE TABLE IF NOT EXISTS `punch_remind_config` (`id` INTEGER NOT NULL, `bindRemindId` INTEGER NOT NULL, `clockId1` INTEGER NOT NULL, `clockId2` INTEGER NOT NULL, `clockId3` INTEGER NOT NULL, `clockId4` INTEGER NOT NULL, `clockId5` INTEGER NOT NULL, `clockId6` INTEGER NOT NULL, `clockId7` INTEGER NOT NULL, PRIMARY KEY(`id`), FOREIGN KEY(`bindRemindId`) REFERENCES `punch_remind`(`remindId`) ON UPDATE NO ACTION ON DELETE CASCADE )");
            }
            if (z11) {
                NBSSQLiteInstrumentation.execSQL((SQLiteDatabase) db2, "CREATE UNIQUE INDEX IF NOT EXISTS `index_punch_remind_config_bindRemindId` ON `punch_remind_config` (`bindRemindId`)");
            } else {
                db2.execSQL("CREATE UNIQUE INDEX IF NOT EXISTS `index_punch_remind_config_bindRemindId` ON `punch_remind_config` (`bindRemindId`)");
            }
            if (z11) {
                NBSSQLiteInstrumentation.execSQL((SQLiteDatabase) db2, RoomMasterTable.CREATE_QUERY);
            } else {
                db2.execSQL(RoomMasterTable.CREATE_QUERY);
            }
            if (z11) {
                NBSSQLiteInstrumentation.execSQL((SQLiteDatabase) db2, "INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, 'd714f620745dd562b85613a572d62037')");
            } else {
                db2.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, 'd714f620745dd562b85613a572d62037')");
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.room.RoomOpenHelper.Delegate
        public void dropAllTables(@NonNull final SupportSQLiteDatabase db2) throws SQLException {
            boolean z11 = db2 instanceof SQLiteDatabase;
            if (z11) {
                NBSSQLiteInstrumentation.execSQL((SQLiteDatabase) db2, "DROP TABLE IF EXISTS `punch_remind`");
            } else {
                db2.execSQL("DROP TABLE IF EXISTS `punch_remind`");
            }
            if (z11) {
                NBSSQLiteInstrumentation.execSQL((SQLiteDatabase) db2, "DROP TABLE IF EXISTS `punch_remind_config`");
            } else {
                db2.execSQL("DROP TABLE IF EXISTS `punch_remind_config`");
            }
            List list = ((RoomDatabase) WiFiDataBase_Impl.this).mCallbacks;
            if (list != null) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    ((RoomDatabase.Callback) it.next()).onDestructiveMigration(db2);
                }
            }
        }

        @Override // androidx.room.RoomOpenHelper.Delegate
        public void onCreate(@NonNull final SupportSQLiteDatabase db2) {
            List list = ((RoomDatabase) WiFiDataBase_Impl.this).mCallbacks;
            if (list != null) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    ((RoomDatabase.Callback) it.next()).onCreate(db2);
                }
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.room.RoomOpenHelper.Delegate
        public void onOpen(@NonNull final SupportSQLiteDatabase db2) throws SQLException {
            ((RoomDatabase) WiFiDataBase_Impl.this).mDatabase = db2;
            if (db2 instanceof SQLiteDatabase) {
                NBSSQLiteInstrumentation.execSQL((SQLiteDatabase) db2, "PRAGMA foreign_keys = ON");
            } else {
                db2.execSQL("PRAGMA foreign_keys = ON");
            }
            WiFiDataBase_Impl.this.internalInitInvalidationTracker(db2);
            List list = ((RoomDatabase) WiFiDataBase_Impl.this).mCallbacks;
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
            HashMap map = new HashMap(13);
            map.put("remindId", new TableInfo.Column("remindId", "INTEGER", true, 1, null, 1));
            map.put("puid", new TableInfo.Column("puid", "TEXT", false, 0, null, 1));
            map.put("looperType", new TableInfo.Column("looperType", "INTEGER", true, 0, null, 1));
            map.put("remindTime", new TableInfo.Column("remindTime", "INTEGER", true, 0, null, 1));
            map.put("happenTime", new TableInfo.Column("happenTime", "INTEGER", true, 0, null, 1));
            map.put("operation", new TableInfo.Column("operation", "INTEGER", true, 0, null, 1));
            map.put("remindType", new TableInfo.Column("remindType", "INTEGER", true, 0, null, 1));
            map.put("title", new TableInfo.Column("title", "TEXT", false, 0, null, 1));
            map.put("content", new TableInfo.Column("content", "TEXT", false, 0, null, 1));
            map.put("read", new TableInfo.Column("read", "INTEGER", true, 0, null, 1));
            map.put("priority", new TableInfo.Column("priority", "INTEGER", true, 0, null, 1));
            map.put(ConfigurationName.TCP_PING_REPEAT, new TableInfo.Column(ConfigurationName.TCP_PING_REPEAT, "TEXT", false, 0, null, 1));
            map.put("open", new TableInfo.Column("open", "INTEGER", true, 0, null, 1));
            TableInfo tableInfo = new TableInfo("punch_remind", map, new HashSet(0), new HashSet(0));
            TableInfo tableInfo2 = TableInfo.read(db2, "punch_remind");
            if (!tableInfo.equals(tableInfo2)) {
                return new RoomOpenHelper.ValidationResult(false, "punch_remind(com.chaoxing.mobile.office.bean.RemindInfo).\n Expected:\n" + tableInfo + "\n Found:\n" + tableInfo2);
            }
            HashMap map2 = new HashMap(9);
            map2.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, 1));
            map2.put("bindRemindId", new TableInfo.Column("bindRemindId", "INTEGER", true, 0, null, 1));
            map2.put("clockId1", new TableInfo.Column("clockId1", "INTEGER", true, 0, null, 1));
            map2.put("clockId2", new TableInfo.Column("clockId2", "INTEGER", true, 0, null, 1));
            map2.put("clockId3", new TableInfo.Column("clockId3", "INTEGER", true, 0, null, 1));
            map2.put("clockId4", new TableInfo.Column("clockId4", "INTEGER", true, 0, null, 1));
            map2.put("clockId5", new TableInfo.Column("clockId5", "INTEGER", true, 0, null, 1));
            map2.put("clockId6", new TableInfo.Column("clockId6", "INTEGER", true, 0, null, 1));
            map2.put("clockId7", new TableInfo.Column("clockId7", "INTEGER", true, 0, null, 1));
            HashSet hashSet = new HashSet(1);
            hashSet.add(new TableInfo.ForeignKey("punch_remind", "CASCADE", "NO ACTION", Arrays.asList("bindRemindId"), Arrays.asList("remindId")));
            HashSet hashSet2 = new HashSet(1);
            hashSet2.add(new TableInfo.Index("index_punch_remind_config_bindRemindId", true, Arrays.asList("bindRemindId"), Arrays.asList("ASC")));
            TableInfo tableInfo3 = new TableInfo("punch_remind_config", map2, hashSet, hashSet2);
            TableInfo tableInfo4 = TableInfo.read(db2, "punch_remind_config");
            if (tableInfo3.equals(tableInfo4)) {
                return new RoomOpenHelper.ValidationResult(true, null);
            }
            return new RoomOpenHelper.ValidationResult(false, "punch_remind_config(com.chaoxing.mobile.office.bean.RemindConfig).\n Expected:\n" + tableInfo3 + "\n Found:\n" + tableInfo4);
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
                NBSSQLiteInstrumentation.execSQL((SQLiteDatabase) writableDatabase, "PRAGMA defer_foreign_keys = TRUE");
            } else {
                writableDatabase.execSQL("PRAGMA defer_foreign_keys = TRUE");
            }
            if (writableDatabase instanceof SQLiteDatabase) {
                NBSSQLiteInstrumentation.execSQL((SQLiteDatabase) writableDatabase, "DELETE FROM `punch_remind`");
            } else {
                writableDatabase.execSQL("DELETE FROM `punch_remind`");
            }
            if (writableDatabase instanceof SQLiteDatabase) {
                NBSSQLiteInstrumentation.execSQL((SQLiteDatabase) writableDatabase, "DELETE FROM `punch_remind_config`");
            } else {
                writableDatabase.execSQL("DELETE FROM `punch_remind_config`");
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
        return new InvalidationTracker(this, new HashMap(0), new HashMap(0), "punch_remind", "punch_remind_config");
    }

    @Override // androidx.room.RoomDatabase
    @NonNull
    public SupportSQLiteOpenHelper createOpenHelper(@NonNull final DatabaseConfiguration config) {
        return config.sqliteOpenHelperFactory.create(SupportSQLiteOpenHelper.Configuration.builder(config.context).name(config.name).callback(new RoomOpenHelper(config, new C19999a(1), "d714f620745dd562b85613a572d62037", "e4bec7359dfcdd519880027143689901")).build());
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
        map.put(InterfaceC39581c.class, C39582d.m160564f());
        map.put(InterfaceC39579a.class, C39580b.m160556f());
        return map;
    }

    @Override // com.chaoxing.mobile.office.datarepository.WiFiDataBase
    /* renamed from: i */
    public InterfaceC39579a mo79069i() {
        InterfaceC39579a interfaceC39579a;
        if (this.f73568d != null) {
            return this.f73568d;
        }
        synchronized (this) {
            try {
                if (this.f73568d == null) {
                    this.f73568d = new C39580b(this);
                }
                interfaceC39579a = this.f73568d;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return interfaceC39579a;
    }

    @Override // com.chaoxing.mobile.office.datarepository.WiFiDataBase
    /* renamed from: j */
    public InterfaceC39581c mo79070j() {
        InterfaceC39581c interfaceC39581c;
        if (this.f73567c != null) {
            return this.f73567c;
        }
        synchronized (this) {
            try {
                if (this.f73567c == null) {
                    this.f73567c = new C39582d(this);
                }
                interfaceC39581c = this.f73567c;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return interfaceC39581c;
    }
}
