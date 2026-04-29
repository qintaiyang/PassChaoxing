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
import com.chaoxing.mobile.clouddisk.persistence.p218db.dao.C10380d;
import com.chaoxing.mobile.clouddisk.persistence.p218db.dao.InterfaceC10379c;
import com.chaoxing.mobile.downloadcenter.download.C12045c;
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
public final class CloudListDatabase_Impl extends CloudListDatabase {

    /* renamed from: l */
    public volatile InterfaceC10379c f35046l;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.clouddisk.persistence.db.CloudListDatabase_Impl$a */
    public class C10376a extends RoomOpenHelper.Delegate {
        public C10376a(int version) {
            super(version);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.room.RoomOpenHelper.Delegate
        public void createAllTables(@NonNull final SupportSQLiteDatabase db2) throws SQLException {
            boolean z11 = db2 instanceof SQLiteDatabase;
            if (z11) {
                NBSSQLiteInstrumentation.execSQL((SQLiteDatabase) db2, "CREATE TABLE IF NOT EXISTS `cloud_disk` (`puid` TEXT, `size` TEXT, `uploadDate` TEXT, `crc` TEXT, `isfile` INTEGER NOT NULL, `name` TEXT, `resid` TEXT NOT NULL, `objectId` TEXT, `downUrl` TEXT, `parentPath` TEXT, `isempty` INTEGER NOT NULL, `suffix` TEXT, `thumbnail` TEXT, `local_path` TEXT, `preview` TEXT, `restype` TEXT, `filetype` TEXT, `filepath` TEXT, `cfid` TEXT, `cloudUserId` TEXT, `cloudType` INTEGER NOT NULL, `sort` INTEGER NOT NULL, `topsort` INTEGER NOT NULL, `extinfo` TEXT, `duration` INTEGER NOT NULL, `restypevalue` TEXT, `creator` TEXT, `deleteDate` TEXT, `expireDate` TEXT, `folder_share_owner` TEXT, `folder_share_restype` TEXT, `folder_share_fType` TEXT, `folder_share_weburl` TEXT, `folder_share_name` TEXT, `folder_share_shareid` TEXT, `folder_share_end` TEXT, `folder_share_type` TEXT, `folder_share_begin` INTEGER, `folder_share_folder_share_rw_joinpage` TEXT, `folder_share_folder_share_rw_inviteCode` TEXT, `folder_share_folder_share_rw_shareid` TEXT, `folder_share_folder_share_rw_startTime` INTEGER, `folder_share_folder_share_rw_endTime` INTEGER, `folder_share_folder_share_rw_resid` TEXT, `folder_share_folder_share_rw_encryptedId` TEXT, `unit_folder_create` INTEGER, `unit_folder_delete` INTEGER, `unit_folder_download` INTEGER, `unit_folder_edit` INTEGER, `unit_folder_forward` INTEGER, `unit_folder_move` INTEGER, `unit_folder_open` INTEGER, `unit_folder_rename` INTEGER, `unit_folder_role` INTEGER, `unit_folder_roleStr` TEXT, `unit_folder_save` INTEGER, `unit_folder_upload` INTEGER, PRIMARY KEY(`resid`))");
            } else {
                db2.execSQL("CREATE TABLE IF NOT EXISTS `cloud_disk` (`puid` TEXT, `size` TEXT, `uploadDate` TEXT, `crc` TEXT, `isfile` INTEGER NOT NULL, `name` TEXT, `resid` TEXT NOT NULL, `objectId` TEXT, `downUrl` TEXT, `parentPath` TEXT, `isempty` INTEGER NOT NULL, `suffix` TEXT, `thumbnail` TEXT, `local_path` TEXT, `preview` TEXT, `restype` TEXT, `filetype` TEXT, `filepath` TEXT, `cfid` TEXT, `cloudUserId` TEXT, `cloudType` INTEGER NOT NULL, `sort` INTEGER NOT NULL, `topsort` INTEGER NOT NULL, `extinfo` TEXT, `duration` INTEGER NOT NULL, `restypevalue` TEXT, `creator` TEXT, `deleteDate` TEXT, `expireDate` TEXT, `folder_share_owner` TEXT, `folder_share_restype` TEXT, `folder_share_fType` TEXT, `folder_share_weburl` TEXT, `folder_share_name` TEXT, `folder_share_shareid` TEXT, `folder_share_end` TEXT, `folder_share_type` TEXT, `folder_share_begin` INTEGER, `folder_share_folder_share_rw_joinpage` TEXT, `folder_share_folder_share_rw_inviteCode` TEXT, `folder_share_folder_share_rw_shareid` TEXT, `folder_share_folder_share_rw_startTime` INTEGER, `folder_share_folder_share_rw_endTime` INTEGER, `folder_share_folder_share_rw_resid` TEXT, `folder_share_folder_share_rw_encryptedId` TEXT, `unit_folder_create` INTEGER, `unit_folder_delete` INTEGER, `unit_folder_download` INTEGER, `unit_folder_edit` INTEGER, `unit_folder_forward` INTEGER, `unit_folder_move` INTEGER, `unit_folder_open` INTEGER, `unit_folder_rename` INTEGER, `unit_folder_role` INTEGER, `unit_folder_roleStr` TEXT, `unit_folder_save` INTEGER, `unit_folder_upload` INTEGER, PRIMARY KEY(`resid`))");
            }
            if (z11) {
                NBSSQLiteInstrumentation.execSQL((SQLiteDatabase) db2, RoomMasterTable.CREATE_QUERY);
            } else {
                db2.execSQL(RoomMasterTable.CREATE_QUERY);
            }
            if (z11) {
                NBSSQLiteInstrumentation.execSQL((SQLiteDatabase) db2, "INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, 'a71a64ad5623cd1866982ae4dfc866f8')");
            } else {
                db2.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, 'a71a64ad5623cd1866982ae4dfc866f8')");
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.room.RoomOpenHelper.Delegate
        public void dropAllTables(@NonNull final SupportSQLiteDatabase db2) throws SQLException {
            if (db2 instanceof SQLiteDatabase) {
                NBSSQLiteInstrumentation.execSQL((SQLiteDatabase) db2, "DROP TABLE IF EXISTS `cloud_disk`");
            } else {
                db2.execSQL("DROP TABLE IF EXISTS `cloud_disk`");
            }
            List list = ((RoomDatabase) CloudListDatabase_Impl.this).mCallbacks;
            if (list != null) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    ((RoomDatabase.Callback) it.next()).onDestructiveMigration(db2);
                }
            }
        }

        @Override // androidx.room.RoomOpenHelper.Delegate
        public void onCreate(@NonNull final SupportSQLiteDatabase db2) {
            List list = ((RoomDatabase) CloudListDatabase_Impl.this).mCallbacks;
            if (list != null) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    ((RoomDatabase.Callback) it.next()).onCreate(db2);
                }
            }
        }

        @Override // androidx.room.RoomOpenHelper.Delegate
        public void onOpen(@NonNull final SupportSQLiteDatabase db2) {
            ((RoomDatabase) CloudListDatabase_Impl.this).mDatabase = db2;
            CloudListDatabase_Impl.this.internalInitInvalidationTracker(db2);
            List list = ((RoomDatabase) CloudListDatabase_Impl.this).mCallbacks;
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
            HashMap map = new HashMap(57);
            map.put("puid", new TableInfo.Column("puid", "TEXT", false, 0, null, 1));
            map.put("size", new TableInfo.Column("size", "TEXT", false, 0, null, 1));
            map.put("uploadDate", new TableInfo.Column("uploadDate", "TEXT", false, 0, null, 1));
            map.put("crc", new TableInfo.Column("crc", "TEXT", false, 0, null, 1));
            map.put("isfile", new TableInfo.Column("isfile", "INTEGER", true, 0, null, 1));
            map.put("name", new TableInfo.Column("name", "TEXT", false, 0, null, 1));
            map.put("resid", new TableInfo.Column("resid", "TEXT", true, 1, null, 1));
            map.put("objectId", new TableInfo.Column("objectId", "TEXT", false, 0, null, 1));
            map.put("downUrl", new TableInfo.Column("downUrl", "TEXT", false, 0, null, 1));
            map.put("parentPath", new TableInfo.Column("parentPath", "TEXT", false, 0, null, 1));
            map.put("isempty", new TableInfo.Column("isempty", "INTEGER", true, 0, null, 1));
            map.put("suffix", new TableInfo.Column("suffix", "TEXT", false, 0, null, 1));
            map.put(C12045c.f41447j, new TableInfo.Column(C12045c.f41447j, "TEXT", false, 0, null, 1));
            map.put("local_path", new TableInfo.Column("local_path", "TEXT", false, 0, null, 1));
            map.put("preview", new TableInfo.Column("preview", "TEXT", false, 0, null, 1));
            map.put("restype", new TableInfo.Column("restype", "TEXT", false, 0, null, 1));
            map.put("filetype", new TableInfo.Column("filetype", "TEXT", false, 0, null, 1));
            map.put(C12045c.f41444g, new TableInfo.Column(C12045c.f41444g, "TEXT", false, 0, null, 1));
            map.put("cfid", new TableInfo.Column("cfid", "TEXT", false, 0, null, 1));
            map.put("cloudUserId", new TableInfo.Column("cloudUserId", "TEXT", false, 0, null, 1));
            map.put("cloudType", new TableInfo.Column("cloudType", "INTEGER", true, 0, null, 1));
            map.put("sort", new TableInfo.Column("sort", "INTEGER", true, 0, null, 1));
            map.put("topsort", new TableInfo.Column("topsort", "INTEGER", true, 0, null, 1));
            map.put("extinfo", new TableInfo.Column("extinfo", "TEXT", false, 0, null, 1));
            map.put("duration", new TableInfo.Column("duration", "INTEGER", true, 0, null, 1));
            map.put("restypevalue", new TableInfo.Column("restypevalue", "TEXT", false, 0, null, 1));
            map.put("creator", new TableInfo.Column("creator", "TEXT", false, 0, null, 1));
            map.put("deleteDate", new TableInfo.Column("deleteDate", "TEXT", false, 0, null, 1));
            map.put("expireDate", new TableInfo.Column("expireDate", "TEXT", false, 0, null, 1));
            map.put("folder_share_owner", new TableInfo.Column("folder_share_owner", "TEXT", false, 0, null, 1));
            map.put("folder_share_restype", new TableInfo.Column("folder_share_restype", "TEXT", false, 0, null, 1));
            map.put("folder_share_fType", new TableInfo.Column("folder_share_fType", "TEXT", false, 0, null, 1));
            map.put("folder_share_weburl", new TableInfo.Column("folder_share_weburl", "TEXT", false, 0, null, 1));
            map.put("folder_share_name", new TableInfo.Column("folder_share_name", "TEXT", false, 0, null, 1));
            map.put("folder_share_shareid", new TableInfo.Column("folder_share_shareid", "TEXT", false, 0, null, 1));
            map.put("folder_share_end", new TableInfo.Column("folder_share_end", "TEXT", false, 0, null, 1));
            map.put("folder_share_type", new TableInfo.Column("folder_share_type", "TEXT", false, 0, null, 1));
            map.put("folder_share_begin", new TableInfo.Column("folder_share_begin", "INTEGER", false, 0, null, 1));
            map.put("folder_share_folder_share_rw_joinpage", new TableInfo.Column("folder_share_folder_share_rw_joinpage", "TEXT", false, 0, null, 1));
            map.put("folder_share_folder_share_rw_inviteCode", new TableInfo.Column("folder_share_folder_share_rw_inviteCode", "TEXT", false, 0, null, 1));
            map.put("folder_share_folder_share_rw_shareid", new TableInfo.Column("folder_share_folder_share_rw_shareid", "TEXT", false, 0, null, 1));
            map.put("folder_share_folder_share_rw_startTime", new TableInfo.Column("folder_share_folder_share_rw_startTime", "INTEGER", false, 0, null, 1));
            map.put("folder_share_folder_share_rw_endTime", new TableInfo.Column("folder_share_folder_share_rw_endTime", "INTEGER", false, 0, null, 1));
            map.put("folder_share_folder_share_rw_resid", new TableInfo.Column("folder_share_folder_share_rw_resid", "TEXT", false, 0, null, 1));
            map.put("folder_share_folder_share_rw_encryptedId", new TableInfo.Column("folder_share_folder_share_rw_encryptedId", "TEXT", false, 0, null, 1));
            map.put("unit_folder_create", new TableInfo.Column("unit_folder_create", "INTEGER", false, 0, null, 1));
            map.put("unit_folder_delete", new TableInfo.Column("unit_folder_delete", "INTEGER", false, 0, null, 1));
            map.put("unit_folder_download", new TableInfo.Column("unit_folder_download", "INTEGER", false, 0, null, 1));
            map.put("unit_folder_edit", new TableInfo.Column("unit_folder_edit", "INTEGER", false, 0, null, 1));
            map.put("unit_folder_forward", new TableInfo.Column("unit_folder_forward", "INTEGER", false, 0, null, 1));
            map.put("unit_folder_move", new TableInfo.Column("unit_folder_move", "INTEGER", false, 0, null, 1));
            map.put("unit_folder_open", new TableInfo.Column("unit_folder_open", "INTEGER", false, 0, null, 1));
            map.put("unit_folder_rename", new TableInfo.Column("unit_folder_rename", "INTEGER", false, 0, null, 1));
            map.put("unit_folder_role", new TableInfo.Column("unit_folder_role", "INTEGER", false, 0, null, 1));
            map.put("unit_folder_roleStr", new TableInfo.Column("unit_folder_roleStr", "TEXT", false, 0, null, 1));
            map.put("unit_folder_save", new TableInfo.Column("unit_folder_save", "INTEGER", false, 0, null, 1));
            map.put("unit_folder_upload", new TableInfo.Column("unit_folder_upload", "INTEGER", false, 0, null, 1));
            TableInfo tableInfo = new TableInfo("cloud_disk", map, new HashSet(0), new HashSet(0));
            TableInfo tableInfo2 = TableInfo.read(db2, "cloud_disk");
            if (tableInfo.equals(tableInfo2)) {
                return new RoomOpenHelper.ValidationResult(true, null);
            }
            return new RoomOpenHelper.ValidationResult(false, "cloud_disk(com.chaoxing.mobile.clouddisk.bean.CloudDiskFile1).\n Expected:\n" + tableInfo + "\n Found:\n" + tableInfo2);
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
                NBSSQLiteInstrumentation.execSQL((SQLiteDatabase) writableDatabase, "DELETE FROM `cloud_disk`");
            } else {
                writableDatabase.execSQL("DELETE FROM `cloud_disk`");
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
        return new InvalidationTracker(this, new HashMap(0), new HashMap(0), "cloud_disk");
    }

    @Override // androidx.room.RoomDatabase
    @NonNull
    public SupportSQLiteOpenHelper createOpenHelper(@NonNull final DatabaseConfiguration config) {
        return config.sqliteOpenHelperFactory.create(SupportSQLiteOpenHelper.Configuration.builder(config.context).name(config.name).callback(new RoomOpenHelper(config, new C10376a(10), "a71a64ad5623cd1866982ae4dfc866f8", "a45163fcc03292c234b373fb84279194")).build());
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
        map.put(InterfaceC10379c.class, C10380d.m39583e());
        return map;
    }

    @Override // com.chaoxing.mobile.clouddisk.persistence.p218db.CloudListDatabase
    /* renamed from: h */
    public InterfaceC10379c mo39556h() {
        InterfaceC10379c interfaceC10379c;
        if (this.f35046l != null) {
            return this.f35046l;
        }
        synchronized (this) {
            try {
                if (this.f35046l == null) {
                    this.f35046l = new C10380d(this);
                }
                interfaceC10379c = this.f35046l;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return interfaceC10379c;
    }
}
