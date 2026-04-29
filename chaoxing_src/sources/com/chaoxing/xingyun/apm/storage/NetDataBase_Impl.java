package com.chaoxing.xingyun.apm.storage;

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
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p1083xe.C41381a;
import p999uu.C40572h;
import p999uu.InterfaceC40565a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public final class NetDataBase_Impl extends NetDataBase {

    /* renamed from: c */
    public volatile InterfaceC40565a f95648c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.xingyun.apm.storage.NetDataBase_Impl$a */
    public class C25192a extends RoomOpenDelegate {
        public C25192a(int version, String identityHash, String legacyIdentityHash) {
            super(version, identityHash, legacyIdentityHash);
        }

        @Override // androidx.room.RoomOpenDelegate
        public void createAllTables(@NonNull final SQLiteConnection connection) {
            SQLite.execSQL(connection, "CREATE TABLE IF NOT EXISTS `monitor_net` (`recordId` TEXT NOT NULL, `data` TEXT, `extras` TEXT, `state` INTEGER NOT NULL, `createTime` INTEGER NOT NULL, PRIMARY KEY(`recordId`))");
            SQLite.execSQL(connection, RoomMasterTable.CREATE_QUERY);
            SQLite.execSQL(connection, "INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, 'f233f7f5aa818eaca0239bb76e83d7b3')");
        }

        @Override // androidx.room.RoomOpenDelegate
        public void dropAllTables(@NonNull final SQLiteConnection connection) {
            SQLite.execSQL(connection, "DROP TABLE IF EXISTS `monitor_net`");
        }

        @Override // androidx.room.RoomOpenDelegate
        public void onOpen(@NonNull final SQLiteConnection connection) {
            NetDataBase_Impl.this.internalInitInvalidationTracker(connection);
        }

        @Override // androidx.room.RoomOpenDelegate
        @NonNull
        public RoomOpenDelegate.ValidationResult onValidateSchema(@NonNull final SQLiteConnection connection) {
            HashMap map = new HashMap(5);
            map.put("recordId", new TableInfo.Column("recordId", "TEXT", true, 1, null, 1));
            map.put("data", new TableInfo.Column("data", "TEXT", false, 0, null, 1));
            map.put("extras", new TableInfo.Column("extras", "TEXT", false, 0, null, 1));
            map.put("state", new TableInfo.Column("state", "INTEGER", true, 0, null, 1));
            map.put(C41381a.f150575i, new TableInfo.Column(C41381a.f150575i, "INTEGER", true, 0, null, 1));
            TableInfo tableInfo = new TableInfo("monitor_net", map, new HashSet(0), new HashSet(0));
            TableInfo tableInfo2 = TableInfo.read(connection, "monitor_net");
            if (tableInfo.equals(tableInfo2)) {
                return new RoomOpenDelegate.ValidationResult(true, null);
            }
            return new RoomOpenDelegate.ValidationResult(false, "monitor_net(com.chaoxing.xingyun.apm.storage.model.NetModel).\n Expected:\n" + tableInfo + "\n Found:\n" + tableInfo2);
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
        super.performClear(false, "monitor_net");
    }

    @Override // androidx.room.RoomDatabase
    @NonNull
    public InvalidationTracker createInvalidationTracker() {
        return new InvalidationTracker(this, new HashMap(0), new HashMap(0), "monitor_net");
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
        map.put(InterfaceC40565a.class, C40572h.m165053m());
        return map;
    }

    @Override // com.chaoxing.xingyun.apm.storage.NetDataBase
    /* renamed from: i */
    public InterfaceC40565a mo102887i() {
        InterfaceC40565a interfaceC40565a;
        if (this.f95648c != null) {
            return this.f95648c;
        }
        synchronized (this) {
            try {
                if (this.f95648c == null) {
                    this.f95648c = new C40572h(this);
                }
                interfaceC40565a = this.f95648c;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return interfaceC40565a;
    }

    @Override // androidx.room.RoomDatabase
    @NonNull
    /* renamed from: k, reason: merged with bridge method [inline-methods] */
    public RoomOpenDelegate createOpenDelegate() {
        return new C25192a(1, "f233f7f5aa818eaca0239bb76e83d7b3", "932d3200a5707ec85bb981272312b3c0");
    }
}
