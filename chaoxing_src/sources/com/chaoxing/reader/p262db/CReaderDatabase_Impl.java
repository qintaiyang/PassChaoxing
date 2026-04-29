package com.chaoxing.reader.p262db;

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
import com.chaoxing.bookshelf.RenameBookActivity;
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
public final class CReaderDatabase_Impl extends CReaderDatabase {

    /* renamed from: f */
    public volatile InterfaceC23529a f87538f;

    /* renamed from: g */
    public volatile InterfaceC23531c f87539g;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.reader.db.CReaderDatabase_Impl$a */
    public class C23526a extends RoomOpenHelper.Delegate {
        public C23526a(int version) {
            super(version);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.room.RoomOpenHelper.Delegate
        public void createAllTables(@NonNull final SupportSQLiteDatabase db2) throws SQLException {
            boolean z11 = db2 instanceof SQLiteDatabase;
            if (z11) {
                NBSSQLiteInstrumentation.execSQL((SQLiteDatabase) db2, "CREATE TABLE IF NOT EXISTS `Preference` (`userId` TEXT NOT NULL, `style` INTEGER NOT NULL, `textLevel` INTEGER NOT NULL, `brightness` INTEGER NOT NULL, `fontId_ZH` TEXT, `fontId_EN` TEXT, `pageStyle` INTEGER NOT NULL, PRIMARY KEY(`userId`))");
            } else {
                db2.execSQL("CREATE TABLE IF NOT EXISTS `Preference` (`userId` TEXT NOT NULL, `style` INTEGER NOT NULL, `textLevel` INTEGER NOT NULL, `brightness` INTEGER NOT NULL, `fontId_ZH` TEXT, `fontId_EN` TEXT, `pageStyle` INTEGER NOT NULL, PRIMARY KEY(`userId`))");
            }
            if (z11) {
                NBSSQLiteInstrumentation.execSQL((SQLiteDatabase) db2, "CREATE TABLE IF NOT EXISTS `ReadingRecord` (`userId` TEXT NOT NULL, `bookId` TEXT NOT NULL, `pageNumber` INTEGER NOT NULL, `pageCount` INTEGER NOT NULL, `mark` TEXT, PRIMARY KEY(`userId`, `bookId`))");
            } else {
                db2.execSQL("CREATE TABLE IF NOT EXISTS `ReadingRecord` (`userId` TEXT NOT NULL, `bookId` TEXT NOT NULL, `pageNumber` INTEGER NOT NULL, `pageCount` INTEGER NOT NULL, `mark` TEXT, PRIMARY KEY(`userId`, `bookId`))");
            }
            if (z11) {
                NBSSQLiteInstrumentation.execSQL((SQLiteDatabase) db2, RoomMasterTable.CREATE_QUERY);
            } else {
                db2.execSQL(RoomMasterTable.CREATE_QUERY);
            }
            if (z11) {
                NBSSQLiteInstrumentation.execSQL((SQLiteDatabase) db2, "INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, 'fd7256c98d68d4b7eccb1e21229efbf4')");
            } else {
                db2.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, 'fd7256c98d68d4b7eccb1e21229efbf4')");
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.room.RoomOpenHelper.Delegate
        public void dropAllTables(@NonNull final SupportSQLiteDatabase db2) throws SQLException {
            boolean z11 = db2 instanceof SQLiteDatabase;
            if (z11) {
                NBSSQLiteInstrumentation.execSQL((SQLiteDatabase) db2, "DROP TABLE IF EXISTS `Preference`");
            } else {
                db2.execSQL("DROP TABLE IF EXISTS `Preference`");
            }
            if (z11) {
                NBSSQLiteInstrumentation.execSQL((SQLiteDatabase) db2, "DROP TABLE IF EXISTS `ReadingRecord`");
            } else {
                db2.execSQL("DROP TABLE IF EXISTS `ReadingRecord`");
            }
            List list = ((RoomDatabase) CReaderDatabase_Impl.this).mCallbacks;
            if (list != null) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    ((RoomDatabase.Callback) it.next()).onDestructiveMigration(db2);
                }
            }
        }

        @Override // androidx.room.RoomOpenHelper.Delegate
        public void onCreate(@NonNull final SupportSQLiteDatabase db2) {
            List list = ((RoomDatabase) CReaderDatabase_Impl.this).mCallbacks;
            if (list != null) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    ((RoomDatabase.Callback) it.next()).onCreate(db2);
                }
            }
        }

        @Override // androidx.room.RoomOpenHelper.Delegate
        public void onOpen(@NonNull final SupportSQLiteDatabase db2) {
            ((RoomDatabase) CReaderDatabase_Impl.this).mDatabase = db2;
            CReaderDatabase_Impl.this.internalInitInvalidationTracker(db2);
            List list = ((RoomDatabase) CReaderDatabase_Impl.this).mCallbacks;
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
            HashMap map = new HashMap(7);
            map.put("userId", new TableInfo.Column("userId", "TEXT", true, 1, null, 1));
            map.put("style", new TableInfo.Column("style", "INTEGER", true, 0, null, 1));
            map.put("textLevel", new TableInfo.Column("textLevel", "INTEGER", true, 0, null, 1));
            map.put("brightness", new TableInfo.Column("brightness", "INTEGER", true, 0, null, 1));
            map.put("fontId_ZH", new TableInfo.Column("fontId_ZH", "TEXT", false, 0, null, 1));
            map.put("fontId_EN", new TableInfo.Column("fontId_EN", "TEXT", false, 0, null, 1));
            map.put("pageStyle", new TableInfo.Column("pageStyle", "INTEGER", true, 0, null, 1));
            TableInfo tableInfo = new TableInfo("Preference", map, new HashSet(0), new HashSet(0));
            TableInfo tableInfo2 = TableInfo.read(db2, "Preference");
            if (!tableInfo.equals(tableInfo2)) {
                return new RoomOpenHelper.ValidationResult(false, "Preference(com.chaoxing.reader.db.Preference).\n Expected:\n" + tableInfo + "\n Found:\n" + tableInfo2);
            }
            HashMap map2 = new HashMap(5);
            map2.put("userId", new TableInfo.Column("userId", "TEXT", true, 1, null, 1));
            map2.put(RenameBookActivity.f20441j, new TableInfo.Column(RenameBookActivity.f20441j, "TEXT", true, 2, null, 1));
            map2.put("pageNumber", new TableInfo.Column("pageNumber", "INTEGER", true, 0, null, 1));
            map2.put("pageCount", new TableInfo.Column("pageCount", "INTEGER", true, 0, null, 1));
            map2.put("mark", new TableInfo.Column("mark", "TEXT", false, 0, null, 1));
            TableInfo tableInfo3 = new TableInfo("ReadingRecord", map2, new HashSet(0), new HashSet(0));
            TableInfo tableInfo4 = TableInfo.read(db2, "ReadingRecord");
            if (tableInfo3.equals(tableInfo4)) {
                return new RoomOpenHelper.ValidationResult(true, null);
            }
            return new RoomOpenHelper.ValidationResult(false, "ReadingRecord(com.chaoxing.reader.db.ReadingRecord).\n Expected:\n" + tableInfo3 + "\n Found:\n" + tableInfo4);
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
                NBSSQLiteInstrumentation.execSQL((SQLiteDatabase) writableDatabase, "DELETE FROM `Preference`");
            } else {
                writableDatabase.execSQL("DELETE FROM `Preference`");
            }
            if (writableDatabase instanceof SQLiteDatabase) {
                NBSSQLiteInstrumentation.execSQL((SQLiteDatabase) writableDatabase, "DELETE FROM `ReadingRecord`");
            } else {
                writableDatabase.execSQL("DELETE FROM `ReadingRecord`");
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
        return new InvalidationTracker(this, new HashMap(0), new HashMap(0), "Preference", "ReadingRecord");
    }

    @Override // androidx.room.RoomDatabase
    @NonNull
    public SupportSQLiteOpenHelper createOpenHelper(@NonNull final DatabaseConfiguration config) {
        return config.sqliteOpenHelperFactory.create(SupportSQLiteOpenHelper.Configuration.builder(config.context).name(config.name).callback(new RoomOpenHelper(config, new C23526a(4), "fd7256c98d68d4b7eccb1e21229efbf4", "83c26e4d7bfc0f818039cf4b86f50065")).build());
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
        map.put(InterfaceC23529a.class, C23530b.m94864g());
        map.put(InterfaceC23531c.class, C23532d.m94873f());
        return map;
    }

    @Override // com.chaoxing.reader.p262db.CReaderDatabase
    /* renamed from: i */
    public InterfaceC23529a mo94847i() {
        InterfaceC23529a interfaceC23529a;
        if (this.f87538f != null) {
            return this.f87538f;
        }
        synchronized (this) {
            try {
                if (this.f87538f == null) {
                    this.f87538f = new C23530b(this);
                }
                interfaceC23529a = this.f87538f;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return interfaceC23529a;
    }

    @Override // com.chaoxing.reader.p262db.CReaderDatabase
    /* renamed from: j */
    public InterfaceC23531c mo94848j() {
        InterfaceC23531c interfaceC23531c;
        if (this.f87539g != null) {
            return this.f87539g;
        }
        synchronized (this) {
            try {
                if (this.f87539g == null) {
                    this.f87539g = new C23532d(this);
                }
                interfaceC23531c = this.f87539g;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return interfaceC23531c;
    }
}
