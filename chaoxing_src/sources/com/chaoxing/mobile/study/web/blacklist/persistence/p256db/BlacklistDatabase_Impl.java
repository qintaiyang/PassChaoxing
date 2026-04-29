package com.chaoxing.mobile.study.web.blacklist.persistence.p256db;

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
import com.chaoxing.mobile.study.web.blacklist.persistence.p256db.dao.C22682b;
import com.chaoxing.mobile.study.web.blacklist.persistence.p256db.dao.C22684d;
import com.chaoxing.mobile.study.web.blacklist.persistence.p256db.dao.InterfaceC22681a;
import com.chaoxing.mobile.study.web.blacklist.persistence.p256db.dao.InterfaceC22683c;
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
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public final class BlacklistDatabase_Impl extends BlacklistDatabase {

    /* renamed from: d */
    public volatile InterfaceC22681a f83798d;

    /* renamed from: e */
    public volatile InterfaceC22683c f83799e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.study.web.blacklist.persistence.db.BlacklistDatabase_Impl$a */
    public class C22680a extends RoomOpenHelper.Delegate {
        public C22680a(int version) {
            super(version);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.room.RoomOpenHelper.Delegate
        public void createAllTables(@NonNull final SupportSQLiteDatabase db2) throws SQLException {
            boolean z11 = db2 instanceof SQLiteDatabase;
            if (z11) {
                NBSSQLiteInstrumentation.execSQL((SQLiteDatabase) db2, "CREATE TABLE IF NOT EXISTS `BlacklistEntity` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `blackData` TEXT)");
            } else {
                db2.execSQL("CREATE TABLE IF NOT EXISTS `BlacklistEntity` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `blackData` TEXT)");
            }
            if (z11) {
                NBSSQLiteInstrumentation.execSQL((SQLiteDatabase) db2, "CREATE TABLE IF NOT EXISTS `WhitelistEntity` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `blackData` TEXT)");
            } else {
                db2.execSQL("CREATE TABLE IF NOT EXISTS `WhitelistEntity` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `blackData` TEXT)");
            }
            if (z11) {
                NBSSQLiteInstrumentation.execSQL((SQLiteDatabase) db2, RoomMasterTable.CREATE_QUERY);
            } else {
                db2.execSQL(RoomMasterTable.CREATE_QUERY);
            }
            if (z11) {
                NBSSQLiteInstrumentation.execSQL((SQLiteDatabase) db2, "INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '5cf8775b9444a7064da449469ca4fa18')");
            } else {
                db2.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '5cf8775b9444a7064da449469ca4fa18')");
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.room.RoomOpenHelper.Delegate
        public void dropAllTables(@NonNull final SupportSQLiteDatabase db2) throws SQLException {
            boolean z11 = db2 instanceof SQLiteDatabase;
            if (z11) {
                NBSSQLiteInstrumentation.execSQL((SQLiteDatabase) db2, "DROP TABLE IF EXISTS `BlacklistEntity`");
            } else {
                db2.execSQL("DROP TABLE IF EXISTS `BlacklistEntity`");
            }
            if (z11) {
                NBSSQLiteInstrumentation.execSQL((SQLiteDatabase) db2, "DROP TABLE IF EXISTS `WhitelistEntity`");
            } else {
                db2.execSQL("DROP TABLE IF EXISTS `WhitelistEntity`");
            }
            List list = ((RoomDatabase) BlacklistDatabase_Impl.this).mCallbacks;
            if (list != null) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    ((RoomDatabase.Callback) it.next()).onDestructiveMigration(db2);
                }
            }
        }

        @Override // androidx.room.RoomOpenHelper.Delegate
        public void onCreate(@NonNull final SupportSQLiteDatabase db2) {
            List list = ((RoomDatabase) BlacklistDatabase_Impl.this).mCallbacks;
            if (list != null) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    ((RoomDatabase.Callback) it.next()).onCreate(db2);
                }
            }
        }

        @Override // androidx.room.RoomOpenHelper.Delegate
        public void onOpen(@NonNull final SupportSQLiteDatabase db2) {
            ((RoomDatabase) BlacklistDatabase_Impl.this).mDatabase = db2;
            BlacklistDatabase_Impl.this.internalInitInvalidationTracker(db2);
            List list = ((RoomDatabase) BlacklistDatabase_Impl.this).mCallbacks;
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
            HashMap map = new HashMap(2);
            map.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, 1));
            map.put("blackData", new TableInfo.Column("blackData", "TEXT", false, 0, null, 1));
            TableInfo tableInfo = new TableInfo("BlacklistEntity", map, new HashSet(0), new HashSet(0));
            TableInfo tableInfo2 = TableInfo.read(db2, "BlacklistEntity");
            if (!tableInfo.equals(tableInfo2)) {
                return new RoomOpenHelper.ValidationResult(false, "BlacklistEntity(com.chaoxing.mobile.study.web.blacklist.model.BlacklistEntity).\n Expected:\n" + tableInfo + "\n Found:\n" + tableInfo2);
            }
            HashMap map2 = new HashMap(2);
            map2.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, 1));
            map2.put("blackData", new TableInfo.Column("blackData", "TEXT", false, 0, null, 1));
            TableInfo tableInfo3 = new TableInfo("WhitelistEntity", map2, new HashSet(0), new HashSet(0));
            TableInfo tableInfo4 = TableInfo.read(db2, "WhitelistEntity");
            if (tableInfo3.equals(tableInfo4)) {
                return new RoomOpenHelper.ValidationResult(true, null);
            }
            return new RoomOpenHelper.ValidationResult(false, "WhitelistEntity(com.chaoxing.mobile.study.web.blacklist.model.WhitelistEntity).\n Expected:\n" + tableInfo3 + "\n Found:\n" + tableInfo4);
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
                NBSSQLiteInstrumentation.execSQL((SQLiteDatabase) writableDatabase, "DELETE FROM `BlacklistEntity`");
            } else {
                writableDatabase.execSQL("DELETE FROM `BlacklistEntity`");
            }
            if (writableDatabase instanceof SQLiteDatabase) {
                NBSSQLiteInstrumentation.execSQL((SQLiteDatabase) writableDatabase, "DELETE FROM `WhitelistEntity`");
            } else {
                writableDatabase.execSQL("DELETE FROM `WhitelistEntity`");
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
        return new InvalidationTracker(this, new HashMap(0), new HashMap(0), "BlacklistEntity", "WhitelistEntity");
    }

    @Override // androidx.room.RoomDatabase
    @NonNull
    public SupportSQLiteOpenHelper createOpenHelper(@NonNull final DatabaseConfiguration config) {
        return config.sqliteOpenHelperFactory.create(SupportSQLiteOpenHelper.Configuration.builder(config.context).name(config.name).callback(new RoomOpenHelper(config, new C22680a(2), "5cf8775b9444a7064da449469ca4fa18", "7eb11d25fab2a6712d872e7a6fabbfff")).build());
    }

    @Override // com.chaoxing.mobile.study.web.blacklist.persistence.p256db.BlacklistDatabase
    /* renamed from: g */
    public InterfaceC22681a mo90897g() {
        InterfaceC22681a interfaceC22681a;
        if (this.f83798d != null) {
            return this.f83798d;
        }
        synchronized (this) {
            try {
                if (this.f83798d == null) {
                    this.f83798d = new C22682b(this);
                }
                interfaceC22681a = this.f83798d;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return interfaceC22681a;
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
        map.put(InterfaceC22681a.class, C22682b.m90909f());
        map.put(InterfaceC22683c.class, C22684d.m90916f());
        return map;
    }

    @Override // com.chaoxing.mobile.study.web.blacklist.persistence.p256db.BlacklistDatabase
    /* renamed from: j */
    public InterfaceC22683c mo90898j() {
        InterfaceC22683c interfaceC22683c;
        if (this.f83799e != null) {
            return this.f83799e;
        }
        synchronized (this) {
            try {
                if (this.f83799e == null) {
                    this.f83799e = new C22684d(this);
                }
                interfaceC22683c = this.f83799e;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return interfaceC22683c;
    }
}
