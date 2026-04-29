package com.chaoxing.dao.care;

import androidx.annotation.NonNull;
import androidx.room.InvalidationTracker;
import androidx.room.RoomMasterTable;
import androidx.room.RoomOpenDelegate;
import androidx.room.migration.AutoMigrationSpec;
import androidx.room.migration.Migration;
import androidx.room.util.DBUtil;
import androidx.room.util.TableInfo;
import androidx.sqlite.SQLite;
import androidx.sqlite.SQLiteConnection;
import bf.C2970w;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import za.C41918g;
import za.InterfaceC41912a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public final class SpecialCareDatabase_Impl extends SpecialCareDatabase {

    /* renamed from: d */
    public volatile InterfaceC41912a f21316d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.dao.care.SpecialCareDatabase_Impl$a */
    public class C6829a extends RoomOpenDelegate {
        public C6829a(int version, String identityHash, String legacyIdentityHash) {
            super(version, identityHash, legacyIdentityHash);
        }

        @Override // androidx.room.RoomOpenDelegate
        public void createAllTables(@NonNull final SQLiteConnection connection) {
            SQLite.execSQL(connection, "CREATE TABLE IF NOT EXISTS `special_care_info` (`ftuid` TEXT NOT NULL, `tuid` TEXT NOT NULL, `id` TEXT, `insertTime` TEXT, PRIMARY KEY(`ftuid`))");
            SQLite.execSQL(connection, RoomMasterTable.CREATE_QUERY);
            SQLite.execSQL(connection, "INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '46c9133b9f5d8d56e99c82aa09bd3b6d')");
        }

        @Override // androidx.room.RoomOpenDelegate
        public void dropAllTables(@NonNull final SQLiteConnection connection) {
            SQLite.execSQL(connection, "DROP TABLE IF EXISTS `special_care_info`");
        }

        @Override // androidx.room.RoomOpenDelegate
        public void onOpen(@NonNull final SQLiteConnection connection) {
            SpecialCareDatabase_Impl.this.internalInitInvalidationTracker(connection);
        }

        @Override // androidx.room.RoomOpenDelegate
        @NonNull
        public RoomOpenDelegate.ValidationResult onValidateSchema(@NonNull final SQLiteConnection connection) {
            HashMap map = new HashMap(4);
            map.put("ftuid", new TableInfo.Column("ftuid", "TEXT", true, 1, null, 1));
            map.put(C2970w.f3128i, new TableInfo.Column(C2970w.f3128i, "TEXT", true, 0, null, 1));
            map.put("id", new TableInfo.Column("id", "TEXT", false, 0, null, 1));
            map.put("insertTime", new TableInfo.Column("insertTime", "TEXT", false, 0, null, 1));
            TableInfo tableInfo = new TableInfo(SpecialCareInfo.TABLE_NAME, map, new HashSet(0), new HashSet(0));
            TableInfo tableInfo2 = TableInfo.read(connection, SpecialCareInfo.TABLE_NAME);
            if (tableInfo.equals(tableInfo2)) {
                return new RoomOpenDelegate.ValidationResult(true, null);
            }
            return new RoomOpenDelegate.ValidationResult(false, "special_care_info(com.chaoxing.dao.care.SpecialCareInfo).\n Expected:\n" + tableInfo + "\n Found:\n" + tableInfo2);
        }

        @Override // androidx.room.RoomOpenDelegate
        public void onPreMigrate(@NonNull final SQLiteConnection connection) {
            DBUtil.dropFtsSyncTriggers(connection);
        }

        @Override // androidx.room.RoomOpenDelegate
        public void onCreate(@NonNull final SQLiteConnection connection) {
        }

        @Override // androidx.room.RoomOpenDelegate
        public void onPostMigrate(@NonNull final SQLiteConnection connection) {
        }
    }

    @Override // androidx.room.RoomDatabase
    public void clearAllTables() {
        super.performClear(false, SpecialCareInfo.TABLE_NAME);
    }

    @Override // androidx.room.RoomDatabase
    @NonNull
    public InvalidationTracker createInvalidationTracker() {
        return new InvalidationTracker(this, new HashMap(0), new HashMap(0), SpecialCareInfo.TABLE_NAME);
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
        map.put(InterfaceC41912a.class, C41918g.m169500j());
        return map;
    }

    @Override // com.chaoxing.dao.care.SpecialCareDatabase
    /* renamed from: i */
    public InterfaceC41912a mo25017i() {
        InterfaceC41912a interfaceC41912a;
        if (this.f21316d != null) {
            return this.f21316d;
        }
        synchronized (this) {
            try {
                if (this.f21316d == null) {
                    this.f21316d = new C41918g(this);
                }
                interfaceC41912a = this.f21316d;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return interfaceC41912a;
    }

    @Override // androidx.room.RoomDatabase
    @NonNull
    /* renamed from: k, reason: merged with bridge method [inline-methods] */
    public RoomOpenDelegate createOpenDelegate() {
        return new C6829a(1, "46c9133b9f5d8d56e99c82aa09bd3b6d", "011b3a3a5ca83c598de9711379962449");
    }
}
