package com.chaoxing.mobile.clouddisk.persistence.p218db;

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
import com.chaoxing.mobile.clouddisk.persistence.p218db.dao.C10378b;
import com.chaoxing.mobile.clouddisk.persistence.p218db.dao.InterfaceC10377a;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSSQLiteInstrumentation;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public final class CloudDownDatabase_Impl extends CloudDownDatabase {

    /* renamed from: c */
    public volatile InterfaceC10377a f35033c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.clouddisk.persistence.db.CloudDownDatabase_Impl$a */
    public class C10366a extends RoomOpenHelper.Delegate {
        public C10366a(int version) {
            super(version);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.room.RoomOpenHelper.Delegate
        public void createAllTables(@NonNull final SupportSQLiteDatabase db2) throws SQLException {
            boolean z11 = db2 instanceof SQLiteDatabase;
            if (z11) {
                NBSSQLiteInstrumentation.execSQL((SQLiteDatabase) db2, "CREATE TABLE IF NOT EXISTS `cloud_down` (`id` TEXT NOT NULL, `type` INTEGER NOT NULL, `resId` TEXT, `objectId` TEXT, `localPath` TEXT, `name` TEXT, `downState` INTEGER NOT NULL, `totalSize` INTEGER NOT NULL, `downSize` INTEGER NOT NULL, `puid` TEXT, `lastInsertTime` INTEGER NOT NULL, `remoteUrl` TEXT, `content` TEXT, PRIMARY KEY(`id`))");
            } else {
                db2.execSQL("CREATE TABLE IF NOT EXISTS `cloud_down` (`id` TEXT NOT NULL, `type` INTEGER NOT NULL, `resId` TEXT, `objectId` TEXT, `localPath` TEXT, `name` TEXT, `downState` INTEGER NOT NULL, `totalSize` INTEGER NOT NULL, `downSize` INTEGER NOT NULL, `puid` TEXT, `lastInsertTime` INTEGER NOT NULL, `remoteUrl` TEXT, `content` TEXT, PRIMARY KEY(`id`))");
            }
            if (z11) {
                NBSSQLiteInstrumentation.execSQL((SQLiteDatabase) db2, RoomMasterTable.CREATE_QUERY);
            } else {
                db2.execSQL(RoomMasterTable.CREATE_QUERY);
            }
            if (z11) {
                NBSSQLiteInstrumentation.execSQL((SQLiteDatabase) db2, "INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '34e3631a284056cd4d126c7be9527f5e')");
            } else {
                db2.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '34e3631a284056cd4d126c7be9527f5e')");
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.room.RoomOpenHelper.Delegate
        public void dropAllTables(@NonNull final SupportSQLiteDatabase db2) throws SQLException {
            if (db2 instanceof SQLiteDatabase) {
                NBSSQLiteInstrumentation.execSQL((SQLiteDatabase) db2, "DROP TABLE IF EXISTS `cloud_down`");
            } else {
                db2.execSQL("DROP TABLE IF EXISTS `cloud_down`");
            }
            List list = ((RoomDatabase) CloudDownDatabase_Impl.this).mCallbacks;
            if (list != null) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    ((RoomDatabase.Callback) it.next()).onDestructiveMigration(db2);
                }
            }
        }

        @Override // androidx.room.RoomOpenHelper.Delegate
        public void onCreate(@NonNull final SupportSQLiteDatabase db2) {
            List list = ((RoomDatabase) CloudDownDatabase_Impl.this).mCallbacks;
            if (list != null) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    ((RoomDatabase.Callback) it.next()).onCreate(db2);
                }
            }
        }

        @Override // androidx.room.RoomOpenHelper.Delegate
        public void onOpen(@NonNull final SupportSQLiteDatabase db2) {
            ((RoomDatabase) CloudDownDatabase_Impl.this).mDatabase = db2;
            CloudDownDatabase_Impl.this.internalInitInvalidationTracker(db2);
            List list = ((RoomDatabase) CloudDownDatabase_Impl.this).mCallbacks;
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
            map.put("id", new TableInfo.Column("id", "TEXT", true, 1, null, 1));
            map.put("type", new TableInfo.Column("type", "INTEGER", true, 0, null, 1));
            map.put("resId", new TableInfo.Column("resId", "TEXT", false, 0, null, 1));
            map.put("objectId", new TableInfo.Column("objectId", "TEXT", false, 0, null, 1));
            map.put("localPath", new TableInfo.Column("localPath", "TEXT", false, 0, null, 1));
            map.put("name", new TableInfo.Column("name", "TEXT", false, 0, null, 1));
            map.put("downState", new TableInfo.Column("downState", "INTEGER", true, 0, null, 1));
            map.put("totalSize", new TableInfo.Column("totalSize", "INTEGER", true, 0, null, 1));
            map.put("downSize", new TableInfo.Column("downSize", "INTEGER", true, 0, null, 1));
            map.put("puid", new TableInfo.Column("puid", "TEXT", false, 0, null, 1));
            map.put("lastInsertTime", new TableInfo.Column("lastInsertTime", "INTEGER", true, 0, null, 1));
            map.put("remoteUrl", new TableInfo.Column("remoteUrl", "TEXT", false, 0, null, 1));
            map.put("content", new TableInfo.Column("content", "TEXT", false, 0, null, 1));
            TableInfo tableInfo = new TableInfo("cloud_down", map, new HashSet(0), new HashSet(0));
            TableInfo tableInfo2 = TableInfo.read(db2, "cloud_down");
            if (tableInfo.equals(tableInfo2)) {
                return new RoomOpenHelper.ValidationResult(true, null);
            }
            return new RoomOpenHelper.ValidationResult(false, "cloud_down(com.chaoxing.mobile.clouddisk.bean.DownCloudData).\n Expected:\n" + tableInfo + "\n Found:\n" + tableInfo2);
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
                NBSSQLiteInstrumentation.execSQL((SQLiteDatabase) writableDatabase, "DELETE FROM `cloud_down`");
            } else {
                writableDatabase.execSQL("DELETE FROM `cloud_down`");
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
        return new InvalidationTracker(this, new HashMap(0), new HashMap(0), "cloud_down");
    }

    @Override // androidx.room.RoomDatabase
    @NonNull
    public SupportSQLiteOpenHelper createOpenHelper(@NonNull final DatabaseConfiguration config) {
        return config.sqliteOpenHelperFactory.create(SupportSQLiteOpenHelper.Configuration.builder(config.context).name(config.name).callback(new RoomOpenHelper(config, new C10366a(1), "34e3631a284056cd4d126c7be9527f5e", "3a52621a1b24a1ee7c4346e442f4e4f1")).build());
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
        map.put(InterfaceC10377a.class, C10378b.m39576o());
        return map;
    }

    @Override // com.chaoxing.mobile.clouddisk.persistence.p218db.CloudDownDatabase
    /* renamed from: h */
    public InterfaceC10377a mo39548h() {
        InterfaceC10377a interfaceC10377a;
        if (this.f35033c != null) {
            return this.f35033c;
        }
        synchronized (this) {
            try {
                if (this.f35033c == null) {
                    this.f35033c = new C10378b(this);
                }
                interfaceC10377a = this.f35033c;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return interfaceC10377a;
    }
}
