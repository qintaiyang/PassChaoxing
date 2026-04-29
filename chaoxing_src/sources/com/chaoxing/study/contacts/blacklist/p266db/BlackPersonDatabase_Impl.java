package com.chaoxing.study.contacts.blacklist.p266db;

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
import com.chaoxing.reader.epub.mark.LabelVersions;
import com.tencent.open.SocialConstants;
import gs.C33401j;
import gs.C33408q;
import gs.InterfaceC33392a;
import gs.InterfaceC33402k;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public final class BlackPersonDatabase_Impl extends BlackPersonDatabase {

    /* renamed from: c */
    public volatile InterfaceC33392a f90907c;

    /* renamed from: d */
    public volatile InterfaceC33402k f90908d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.blacklist.db.BlackPersonDatabase_Impl$a */
    public class C24160a extends RoomOpenDelegate {
        public C24160a(int version, String identityHash, String legacyIdentityHash) {
            super(version, identityHash, legacyIdentityHash);
        }

        @Override // androidx.room.RoomOpenDelegate
        public void createAllTables(@NonNull final SQLiteConnection connection) {
            SQLite.execSQL(connection, "CREATE TABLE IF NOT EXISTS `BlackPersonEntity` (`thePuid` TEXT NOT NULL, `deleted` INTEGER NOT NULL, `desc` TEXT, `fullPinyin` TEXT, `name` TEXT, `pic` TEXT, `simplepinyin` TEXT, `type` INTEGER NOT NULL, `updateTime` INTEGER NOT NULL, PRIMARY KEY(`thePuid`))");
            SQLite.execSQL(connection, "CREATE TABLE IF NOT EXISTS `BlackedPersonEntity` (`thePuid` TEXT NOT NULL, `deleted` INTEGER NOT NULL, `desc` TEXT, `fullPinyin` TEXT, `name` TEXT, `pic` TEXT, `simplepinyin` TEXT, `type` INTEGER NOT NULL, `updateTime` INTEGER NOT NULL, PRIMARY KEY(`thePuid`))");
            SQLite.execSQL(connection, RoomMasterTable.CREATE_QUERY);
            SQLite.execSQL(connection, "INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, 'b9da10641e8b59ebfea29802b0f8ceb3')");
        }

        @Override // androidx.room.RoomOpenDelegate
        public void dropAllTables(@NonNull final SQLiteConnection connection) {
            SQLite.execSQL(connection, "DROP TABLE IF EXISTS `BlackPersonEntity`");
            SQLite.execSQL(connection, "DROP TABLE IF EXISTS `BlackedPersonEntity`");
        }

        @Override // androidx.room.RoomOpenDelegate
        public void onOpen(@NonNull final SQLiteConnection connection) {
            BlackPersonDatabase_Impl.this.internalInitInvalidationTracker(connection);
        }

        @Override // androidx.room.RoomOpenDelegate
        @NonNull
        public RoomOpenDelegate.ValidationResult onValidateSchema(@NonNull final SQLiteConnection connection) {
            HashMap map = new HashMap(9);
            map.put("thePuid", new TableInfo.Column("thePuid", "TEXT", true, 1, null, 1));
            map.put(LabelVersions.DELETED, new TableInfo.Column(LabelVersions.DELETED, "INTEGER", true, 0, null, 1));
            map.put(SocialConstants.PARAM_APP_DESC, new TableInfo.Column(SocialConstants.PARAM_APP_DESC, "TEXT", false, 0, null, 1));
            map.put("fullPinyin", new TableInfo.Column("fullPinyin", "TEXT", false, 0, null, 1));
            map.put("name", new TableInfo.Column("name", "TEXT", false, 0, null, 1));
            map.put("pic", new TableInfo.Column("pic", "TEXT", false, 0, null, 1));
            map.put("simplepinyin", new TableInfo.Column("simplepinyin", "TEXT", false, 0, null, 1));
            map.put("type", new TableInfo.Column("type", "INTEGER", true, 0, null, 1));
            map.put("updateTime", new TableInfo.Column("updateTime", "INTEGER", true, 0, null, 1));
            TableInfo tableInfo = new TableInfo("BlackPersonEntity", map, new HashSet(0), new HashSet(0));
            TableInfo tableInfo2 = TableInfo.read(connection, "BlackPersonEntity");
            if (!tableInfo.equals(tableInfo2)) {
                return new RoomOpenDelegate.ValidationResult(false, "BlackPersonEntity(com.chaoxing.study.contacts.blacklist.model.BlackPersonEntity).\n Expected:\n" + tableInfo + "\n Found:\n" + tableInfo2);
            }
            HashMap map2 = new HashMap(9);
            map2.put("thePuid", new TableInfo.Column("thePuid", "TEXT", true, 1, null, 1));
            map2.put(LabelVersions.DELETED, new TableInfo.Column(LabelVersions.DELETED, "INTEGER", true, 0, null, 1));
            map2.put(SocialConstants.PARAM_APP_DESC, new TableInfo.Column(SocialConstants.PARAM_APP_DESC, "TEXT", false, 0, null, 1));
            map2.put("fullPinyin", new TableInfo.Column("fullPinyin", "TEXT", false, 0, null, 1));
            map2.put("name", new TableInfo.Column("name", "TEXT", false, 0, null, 1));
            map2.put("pic", new TableInfo.Column("pic", "TEXT", false, 0, null, 1));
            map2.put("simplepinyin", new TableInfo.Column("simplepinyin", "TEXT", false, 0, null, 1));
            map2.put("type", new TableInfo.Column("type", "INTEGER", true, 0, null, 1));
            map2.put("updateTime", new TableInfo.Column("updateTime", "INTEGER", true, 0, null, 1));
            TableInfo tableInfo3 = new TableInfo("BlackedPersonEntity", map2, new HashSet(0), new HashSet(0));
            TableInfo tableInfo4 = TableInfo.read(connection, "BlackedPersonEntity");
            if (tableInfo3.equals(tableInfo4)) {
                return new RoomOpenDelegate.ValidationResult(true, null);
            }
            return new RoomOpenDelegate.ValidationResult(false, "BlackedPersonEntity(com.chaoxing.study.contacts.blacklist.model.BlackedPersonEntity).\n Expected:\n" + tableInfo3 + "\n Found:\n" + tableInfo4);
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
        super.performClear(false, "BlackPersonEntity", "BlackedPersonEntity");
    }

    @Override // androidx.room.RoomDatabase
    @NonNull
    public InvalidationTracker createInvalidationTracker() {
        return new InvalidationTracker(this, new HashMap(0), new HashMap(0), "BlackPersonEntity", "BlackedPersonEntity");
    }

    @Override // com.chaoxing.study.contacts.blacklist.p266db.BlackPersonDatabase
    /* renamed from: g */
    public InterfaceC33392a mo98288g() {
        InterfaceC33392a interfaceC33392a;
        if (this.f90907c != null) {
            return this.f90907c;
        }
        synchronized (this) {
            try {
                if (this.f90907c == null) {
                    this.f90907c = new C33401j(this);
                }
                interfaceC33392a = this.f90907c;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return interfaceC33392a;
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
        map.put(InterfaceC33392a.class, C33401j.m135335p());
        map.put(InterfaceC33402k.class, C33408q.m135346j());
        return map;
    }

    @Override // com.chaoxing.study.contacts.blacklist.p266db.BlackPersonDatabase
    /* renamed from: h */
    public InterfaceC33402k mo98289h() {
        InterfaceC33402k interfaceC33402k;
        if (this.f90908d != null) {
            return this.f90908d;
        }
        synchronized (this) {
            try {
                if (this.f90908d == null) {
                    this.f90908d = new C33408q(this);
                }
                interfaceC33402k = this.f90908d;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return interfaceC33402k;
    }

    @Override // androidx.room.RoomDatabase
    @NonNull
    /* renamed from: l, reason: merged with bridge method [inline-methods] */
    public RoomOpenDelegate createOpenDelegate() {
        return new C24160a(1, "b9da10641e8b59ebfea29802b0f8ceb3", "63d7ca82cc8afd1f265c5ae01d3e2550");
    }
}
