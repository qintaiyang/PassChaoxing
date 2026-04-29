package com.chaoxing.mobile.chat.dao;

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
import bf.C2953f;
import bf.InterfaceC2952e;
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
public final class QRcodeToChatLimiteDatabase_Impl extends QRcodeToChatLimiteDatabase {

    /* renamed from: c */
    public volatile InterfaceC2952e f28184c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.dao.QRcodeToChatLimiteDatabase_Impl$a */
    public class C8616a extends RoomOpenHelper.Delegate {
        public C8616a(int version) {
            super(version);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.room.RoomOpenHelper.Delegate
        public void createAllTables(@NonNull final SupportSQLiteDatabase db2) throws SQLException {
            boolean z11 = db2 instanceof SQLiteDatabase;
            if (z11) {
                NBSSQLiteInstrumentation.execSQL((SQLiteDatabase) db2, "CREATE TABLE IF NOT EXISTS `QRcodeToChatLimiteEntity` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `uid` TEXT, `toUid` TEXT, `sendTime` INTEGER NOT NULL)");
            } else {
                db2.execSQL("CREATE TABLE IF NOT EXISTS `QRcodeToChatLimiteEntity` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `uid` TEXT, `toUid` TEXT, `sendTime` INTEGER NOT NULL)");
            }
            if (z11) {
                NBSSQLiteInstrumentation.execSQL((SQLiteDatabase) db2, RoomMasterTable.CREATE_QUERY);
            } else {
                db2.execSQL(RoomMasterTable.CREATE_QUERY);
            }
            if (z11) {
                NBSSQLiteInstrumentation.execSQL((SQLiteDatabase) db2, "INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '0cd8cd41b9b89d44c048d474f350ae59')");
            } else {
                db2.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '0cd8cd41b9b89d44c048d474f350ae59')");
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.room.RoomOpenHelper.Delegate
        public void dropAllTables(@NonNull final SupportSQLiteDatabase db2) throws SQLException {
            if (db2 instanceof SQLiteDatabase) {
                NBSSQLiteInstrumentation.execSQL((SQLiteDatabase) db2, "DROP TABLE IF EXISTS `QRcodeToChatLimiteEntity`");
            } else {
                db2.execSQL("DROP TABLE IF EXISTS `QRcodeToChatLimiteEntity`");
            }
            List list = ((RoomDatabase) QRcodeToChatLimiteDatabase_Impl.this).mCallbacks;
            if (list != null) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    ((RoomDatabase.Callback) it.next()).onDestructiveMigration(db2);
                }
            }
        }

        @Override // androidx.room.RoomOpenHelper.Delegate
        public void onCreate(@NonNull final SupportSQLiteDatabase db2) {
            List list = ((RoomDatabase) QRcodeToChatLimiteDatabase_Impl.this).mCallbacks;
            if (list != null) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    ((RoomDatabase.Callback) it.next()).onCreate(db2);
                }
            }
        }

        @Override // androidx.room.RoomOpenHelper.Delegate
        public void onOpen(@NonNull final SupportSQLiteDatabase db2) {
            ((RoomDatabase) QRcodeToChatLimiteDatabase_Impl.this).mDatabase = db2;
            QRcodeToChatLimiteDatabase_Impl.this.internalInitInvalidationTracker(db2);
            List list = ((RoomDatabase) QRcodeToChatLimiteDatabase_Impl.this).mCallbacks;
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
            HashMap map = new HashMap(4);
            map.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, 1));
            map.put("uid", new TableInfo.Column("uid", "TEXT", false, 0, null, 1));
            map.put("toUid", new TableInfo.Column("toUid", "TEXT", false, 0, null, 1));
            map.put("sendTime", new TableInfo.Column("sendTime", "INTEGER", true, 0, null, 1));
            TableInfo tableInfo = new TableInfo("QRcodeToChatLimiteEntity", map, new HashSet(0), new HashSet(0));
            TableInfo tableInfo2 = TableInfo.read(db2, "QRcodeToChatLimiteEntity");
            if (tableInfo.equals(tableInfo2)) {
                return new RoomOpenHelper.ValidationResult(true, null);
            }
            return new RoomOpenHelper.ValidationResult(false, "QRcodeToChatLimiteEntity(com.chaoxing.mobile.chat.bean.QRcodeToChatLimiteEntity).\n Expected:\n" + tableInfo + "\n Found:\n" + tableInfo2);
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
                NBSSQLiteInstrumentation.execSQL((SQLiteDatabase) writableDatabase, "DELETE FROM `QRcodeToChatLimiteEntity`");
            } else {
                writableDatabase.execSQL("DELETE FROM `QRcodeToChatLimiteEntity`");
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
        return new InvalidationTracker(this, new HashMap(0), new HashMap(0), "QRcodeToChatLimiteEntity");
    }

    @Override // androidx.room.RoomDatabase
    @NonNull
    public SupportSQLiteOpenHelper createOpenHelper(@NonNull final DatabaseConfiguration config) {
        return config.sqliteOpenHelperFactory.create(SupportSQLiteOpenHelper.Configuration.builder(config.context).name(config.name).callback(new RoomOpenHelper(config, new C8616a(1), "0cd8cd41b9b89d44c048d474f350ae59", "4ecd9fafd2cee3db165d51a29bb947cc")).build());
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
        map.put(InterfaceC2952e.class, C2953f.m4249i());
        return map;
    }

    @Override // com.chaoxing.mobile.chat.dao.QRcodeToChatLimiteDatabase
    /* renamed from: i */
    public InterfaceC2952e mo32521i() {
        InterfaceC2952e interfaceC2952e;
        if (this.f28184c != null) {
            return this.f28184c;
        }
        synchronized (this) {
            try {
                if (this.f28184c == null) {
                    this.f28184c = new C2953f(this);
                }
                interfaceC2952e = this.f28184c;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return interfaceC2952e;
    }
}
