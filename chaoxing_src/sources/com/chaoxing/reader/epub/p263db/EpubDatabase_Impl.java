package com.chaoxing.reader.epub.p263db;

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
import com.chaoxing.reader.epub.mark.LabelVersions;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSSQLiteInstrumentation;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p1083xe.C41381a;
import p789nq.C37990b;
import p789nq.C37992d;
import p789nq.C37995g;
import p789nq.InterfaceC37989a;
import p789nq.InterfaceC37991c;
import p789nq.InterfaceC37994f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public final class EpubDatabase_Impl extends EpubDatabase {

    /* renamed from: d */
    public volatile InterfaceC37991c f88010d;

    /* renamed from: e */
    public volatile InterfaceC37994f f88011e;

    /* renamed from: f */
    public volatile InterfaceC37989a f88012f;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.reader.epub.db.EpubDatabase_Impl$a */
    public class C23631a extends RoomOpenHelper.Delegate {
        public C23631a(int version) {
            super(version);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.room.RoomOpenHelper.Delegate
        public void createAllTables(@NonNull final SupportSQLiteDatabase db2) throws SQLException {
            boolean z11 = db2 instanceof SQLiteDatabase;
            if (z11) {
                NBSSQLiteInstrumentation.execSQL((SQLiteDatabase) db2, "CREATE TABLE IF NOT EXISTS `bookMark` (`uuid` TEXT NOT NULL, `bookId` TEXT, `userId` TEXT, `content` TEXT, `fileId` INTEGER NOT NULL, `contentId` INTEGER NOT NULL, `offset` INTEGER NOT NULL, `createTime` INTEGER NOT NULL, `version` INTEGER NOT NULL, `operation` INTEGER NOT NULL, PRIMARY KEY(`uuid`))");
            } else {
                db2.execSQL("CREATE TABLE IF NOT EXISTS `bookMark` (`uuid` TEXT NOT NULL, `bookId` TEXT, `userId` TEXT, `content` TEXT, `fileId` INTEGER NOT NULL, `contentId` INTEGER NOT NULL, `offset` INTEGER NOT NULL, `createTime` INTEGER NOT NULL, `version` INTEGER NOT NULL, `operation` INTEGER NOT NULL, PRIMARY KEY(`uuid`))");
            }
            if (z11) {
                NBSSQLiteInstrumentation.execSQL((SQLiteDatabase) db2, "CREATE TABLE IF NOT EXISTS `note` (`uuid` TEXT NOT NULL, `bookId` TEXT, `userId` TEXT, `content` TEXT, `fileId` INTEGER NOT NULL, `fileId2` INTEGER NOT NULL, `contentId` INTEGER NOT NULL, `contentId2` INTEGER NOT NULL, `offset` INTEGER NOT NULL, `offset2` INTEGER NOT NULL, `type` INTEGER NOT NULL, `createTime` INTEGER NOT NULL, `modifyTime` INTEGER NOT NULL, `mark` TEXT, `noteId` TEXT, `version` INTEGER NOT NULL, `operation` INTEGER NOT NULL, PRIMARY KEY(`uuid`))");
            } else {
                db2.execSQL("CREATE TABLE IF NOT EXISTS `note` (`uuid` TEXT NOT NULL, `bookId` TEXT, `userId` TEXT, `content` TEXT, `fileId` INTEGER NOT NULL, `fileId2` INTEGER NOT NULL, `contentId` INTEGER NOT NULL, `contentId2` INTEGER NOT NULL, `offset` INTEGER NOT NULL, `offset2` INTEGER NOT NULL, `type` INTEGER NOT NULL, `createTime` INTEGER NOT NULL, `modifyTime` INTEGER NOT NULL, `mark` TEXT, `noteId` TEXT, `version` INTEGER NOT NULL, `operation` INTEGER NOT NULL, PRIMARY KEY(`uuid`))");
            }
            if (z11) {
                NBSSQLiteInstrumentation.execSQL((SQLiteDatabase) db2, "CREATE TABLE IF NOT EXISTS `bookFont` (`id` INTEGER NOT NULL, `name` TEXT, `downloadLink` TEXT, `fileSize` INTEGER NOT NULL, `objectId` TEXT, `suffix` TEXT, `image_2x` TEXT, `image_3x` TEXT, `breakPoint` INTEGER NOT NULL, `fontPath` TEXT, `downLoadState` INTEGER NOT NULL, PRIMARY KEY(`id`))");
            } else {
                db2.execSQL("CREATE TABLE IF NOT EXISTS `bookFont` (`id` INTEGER NOT NULL, `name` TEXT, `downloadLink` TEXT, `fileSize` INTEGER NOT NULL, `objectId` TEXT, `suffix` TEXT, `image_2x` TEXT, `image_3x` TEXT, `breakPoint` INTEGER NOT NULL, `fontPath` TEXT, `downLoadState` INTEGER NOT NULL, PRIMARY KEY(`id`))");
            }
            if (z11) {
                NBSSQLiteInstrumentation.execSQL((SQLiteDatabase) db2, RoomMasterTable.CREATE_QUERY);
            } else {
                db2.execSQL(RoomMasterTable.CREATE_QUERY);
            }
            if (z11) {
                NBSSQLiteInstrumentation.execSQL((SQLiteDatabase) db2, "INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, 'afd66e8c23fecff61f844febb86d975d')");
            } else {
                db2.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, 'afd66e8c23fecff61f844febb86d975d')");
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.room.RoomOpenHelper.Delegate
        public void dropAllTables(@NonNull final SupportSQLiteDatabase db2) throws SQLException {
            boolean z11 = db2 instanceof SQLiteDatabase;
            if (z11) {
                NBSSQLiteInstrumentation.execSQL((SQLiteDatabase) db2, "DROP TABLE IF EXISTS `bookMark`");
            } else {
                db2.execSQL("DROP TABLE IF EXISTS `bookMark`");
            }
            if (z11) {
                NBSSQLiteInstrumentation.execSQL((SQLiteDatabase) db2, "DROP TABLE IF EXISTS `note`");
            } else {
                db2.execSQL("DROP TABLE IF EXISTS `note`");
            }
            if (z11) {
                NBSSQLiteInstrumentation.execSQL((SQLiteDatabase) db2, "DROP TABLE IF EXISTS `bookFont`");
            } else {
                db2.execSQL("DROP TABLE IF EXISTS `bookFont`");
            }
            List list = ((RoomDatabase) EpubDatabase_Impl.this).mCallbacks;
            if (list != null) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    ((RoomDatabase.Callback) it.next()).onDestructiveMigration(db2);
                }
            }
        }

        @Override // androidx.room.RoomOpenHelper.Delegate
        public void onCreate(@NonNull final SupportSQLiteDatabase db2) {
            List list = ((RoomDatabase) EpubDatabase_Impl.this).mCallbacks;
            if (list != null) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    ((RoomDatabase.Callback) it.next()).onCreate(db2);
                }
            }
        }

        @Override // androidx.room.RoomOpenHelper.Delegate
        public void onOpen(@NonNull final SupportSQLiteDatabase db2) {
            ((RoomDatabase) EpubDatabase_Impl.this).mDatabase = db2;
            EpubDatabase_Impl.this.internalInitInvalidationTracker(db2);
            List list = ((RoomDatabase) EpubDatabase_Impl.this).mCallbacks;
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
            map.put("uuid", new TableInfo.Column("uuid", "TEXT", true, 1, null, 1));
            map.put(RenameBookActivity.f20441j, new TableInfo.Column(RenameBookActivity.f20441j, "TEXT", false, 0, null, 1));
            map.put("userId", new TableInfo.Column("userId", "TEXT", false, 0, null, 1));
            map.put("content", new TableInfo.Column("content", "TEXT", false, 0, null, 1));
            map.put("fileId", new TableInfo.Column("fileId", "INTEGER", true, 0, null, 1));
            map.put("contentId", new TableInfo.Column("contentId", "INTEGER", true, 0, null, 1));
            map.put("offset", new TableInfo.Column("offset", "INTEGER", true, 0, null, 1));
            map.put(C41381a.f150575i, new TableInfo.Column(C41381a.f150575i, "INTEGER", true, 0, null, 1));
            map.put("version", new TableInfo.Column("version", "INTEGER", true, 0, null, 1));
            map.put("operation", new TableInfo.Column("operation", "INTEGER", true, 0, null, 1));
            TableInfo tableInfo = new TableInfo("bookMark", map, new HashSet(0), new HashSet(0));
            TableInfo tableInfo2 = TableInfo.read(db2, "bookMark");
            if (!tableInfo.equals(tableInfo2)) {
                return new RoomOpenHelper.ValidationResult(false, "bookMark(com.chaoxing.reader.epub.mark.BookMarks).\n Expected:\n" + tableInfo + "\n Found:\n" + tableInfo2);
            }
            HashMap map2 = new HashMap(17);
            map2.put("uuid", new TableInfo.Column("uuid", "TEXT", true, 1, null, 1));
            map2.put(RenameBookActivity.f20441j, new TableInfo.Column(RenameBookActivity.f20441j, "TEXT", false, 0, null, 1));
            map2.put("userId", new TableInfo.Column("userId", "TEXT", false, 0, null, 1));
            map2.put("content", new TableInfo.Column("content", "TEXT", false, 0, null, 1));
            map2.put("fileId", new TableInfo.Column("fileId", "INTEGER", true, 0, null, 1));
            map2.put("fileId2", new TableInfo.Column("fileId2", "INTEGER", true, 0, null, 1));
            map2.put("contentId", new TableInfo.Column("contentId", "INTEGER", true, 0, null, 1));
            map2.put("contentId2", new TableInfo.Column("contentId2", "INTEGER", true, 0, null, 1));
            map2.put("offset", new TableInfo.Column("offset", "INTEGER", true, 0, null, 1));
            map2.put("offset2", new TableInfo.Column("offset2", "INTEGER", true, 0, null, 1));
            map2.put("type", new TableInfo.Column("type", "INTEGER", true, 0, null, 1));
            map2.put(C41381a.f150575i, new TableInfo.Column(C41381a.f150575i, "INTEGER", true, 0, null, 1));
            map2.put(LabelVersions.MODIFY_TIME, new TableInfo.Column(LabelVersions.MODIFY_TIME, "INTEGER", true, 0, null, 1));
            map2.put("mark", new TableInfo.Column("mark", "TEXT", false, 0, null, 1));
            map2.put("noteId", new TableInfo.Column("noteId", "TEXT", false, 0, null, 1));
            map2.put("version", new TableInfo.Column("version", "INTEGER", true, 0, null, 1));
            map2.put("operation", new TableInfo.Column("operation", "INTEGER", true, 0, null, 1));
            TableInfo tableInfo3 = new TableInfo("note", map2, new HashSet(0), new HashSet(0));
            TableInfo tableInfo4 = TableInfo.read(db2, "note");
            if (!tableInfo3.equals(tableInfo4)) {
                return new RoomOpenHelper.ValidationResult(false, "note(com.chaoxing.reader.epub.mark.PageMark).\n Expected:\n" + tableInfo3 + "\n Found:\n" + tableInfo4);
            }
            HashMap map3 = new HashMap(11);
            map3.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, 1));
            map3.put("name", new TableInfo.Column("name", "TEXT", false, 0, null, 1));
            map3.put("downloadLink", new TableInfo.Column("downloadLink", "TEXT", false, 0, null, 1));
            map3.put("fileSize", new TableInfo.Column("fileSize", "INTEGER", true, 0, null, 1));
            map3.put("objectId", new TableInfo.Column("objectId", "TEXT", false, 0, null, 1));
            map3.put("suffix", new TableInfo.Column("suffix", "TEXT", false, 0, null, 1));
            map3.put("image_2x", new TableInfo.Column("image_2x", "TEXT", false, 0, null, 1));
            map3.put("image_3x", new TableInfo.Column("image_3x", "TEXT", false, 0, null, 1));
            map3.put("breakPoint", new TableInfo.Column("breakPoint", "INTEGER", true, 0, null, 1));
            map3.put("fontPath", new TableInfo.Column("fontPath", "TEXT", false, 0, null, 1));
            map3.put("downLoadState", new TableInfo.Column("downLoadState", "INTEGER", true, 0, null, 1));
            TableInfo tableInfo5 = new TableInfo("bookFont", map3, new HashSet(0), new HashSet(0));
            TableInfo tableInfo6 = TableInfo.read(db2, "bookFont");
            if (tableInfo5.equals(tableInfo6)) {
                return new RoomOpenHelper.ValidationResult(true, null);
            }
            return new RoomOpenHelper.ValidationResult(false, "bookFont(com.chaoxing.reader.epub.BookFont).\n Expected:\n" + tableInfo5 + "\n Found:\n" + tableInfo6);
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
                NBSSQLiteInstrumentation.execSQL((SQLiteDatabase) writableDatabase, "DELETE FROM `bookMark`");
            } else {
                writableDatabase.execSQL("DELETE FROM `bookMark`");
            }
            if (writableDatabase instanceof SQLiteDatabase) {
                NBSSQLiteInstrumentation.execSQL((SQLiteDatabase) writableDatabase, "DELETE FROM `note`");
            } else {
                writableDatabase.execSQL("DELETE FROM `note`");
            }
            if (writableDatabase instanceof SQLiteDatabase) {
                NBSSQLiteInstrumentation.execSQL((SQLiteDatabase) writableDatabase, "DELETE FROM `bookFont`");
            } else {
                writableDatabase.execSQL("DELETE FROM `bookFont`");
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
        return new InvalidationTracker(this, new HashMap(0), new HashMap(0), "bookMark", "note", "bookFont");
    }

    @Override // androidx.room.RoomDatabase
    @NonNull
    public SupportSQLiteOpenHelper createOpenHelper(@NonNull final DatabaseConfiguration config) {
        return config.sqliteOpenHelperFactory.create(SupportSQLiteOpenHelper.Configuration.builder(config.context).name(config.name).callback(new RoomOpenHelper(config, new C23631a(2), "afd66e8c23fecff61f844febb86d975d", "8f699db876b7636133051d7a89895145")).build());
    }

    @Override // com.chaoxing.reader.epub.p263db.EpubDatabase
    /* renamed from: g */
    public InterfaceC37989a mo95485g() {
        InterfaceC37989a interfaceC37989a;
        if (this.f88012f != null) {
            return this.f88012f;
        }
        synchronized (this) {
            try {
                if (this.f88012f == null) {
                    this.f88012f = new C37990b(this);
                }
                interfaceC37989a = this.f88012f;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return interfaceC37989a;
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
        map.put(InterfaceC37991c.class, C37992d.m156473m());
        map.put(InterfaceC37994f.class, C37995g.m156509m());
        map.put(InterfaceC37989a.class, C37990b.m156457j());
        return map;
    }

    @Override // com.chaoxing.reader.epub.p263db.EpubDatabase
    /* renamed from: h */
    public InterfaceC37991c mo95486h() {
        InterfaceC37991c interfaceC37991c;
        if (this.f88010d != null) {
            return this.f88010d;
        }
        synchronized (this) {
            try {
                if (this.f88010d == null) {
                    this.f88010d = new C37992d(this);
                }
                interfaceC37991c = this.f88010d;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return interfaceC37991c;
    }

    @Override // com.chaoxing.reader.epub.p263db.EpubDatabase
    /* renamed from: k */
    public InterfaceC37994f mo95487k() {
        InterfaceC37994f interfaceC37994f;
        if (this.f88011e != null) {
            return this.f88011e;
        }
        synchronized (this) {
            try {
                if (this.f88011e == null) {
                    this.f88011e = new C37995g(this);
                }
                interfaceC37994f = this.f88011e;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return interfaceC37994f;
    }
}
