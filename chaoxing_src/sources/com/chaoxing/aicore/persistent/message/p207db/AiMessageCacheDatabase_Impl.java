package com.chaoxing.aicore.persistent.message.p207db;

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
import com.meizu.cloud.pushsdk.constants.PushConstants;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSSQLiteInstrumentation;
import com.tencent.open.SocialConstants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p1083xe.C41381a;
import p502d2.C32377b;
import p957t5.C40193b;
import p957t5.C40195d;
import p957t5.InterfaceC40192a;
import p957t5.InterfaceC40194c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class AiMessageCacheDatabase_Impl extends AiMessageCacheDatabase {

    /* renamed from: j */
    public volatile InterfaceC40192a f17053j;

    /* renamed from: k */
    public volatile InterfaceC40194c f17054k;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.aicore.persistent.message.db.AiMessageCacheDatabase_Impl$a */
    public class C5796a extends RoomOpenHelper.Delegate {
        public C5796a(int version) {
            super(version);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.room.RoomOpenHelper.Delegate
        public void createAllTables(@NonNull final SupportSQLiteDatabase db2) throws SQLException {
            boolean z11 = db2 instanceof SQLiteDatabase;
            if (z11) {
                NBSSQLiteInstrumentation.execSQL((SQLiteDatabase) db2, "CREATE TABLE IF NOT EXISTS `ai_message_cache` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `msg_id` TEXT, `uid` TEXT, `to_uid` TEXT, `msg_type` TEXT, `msg` TEXT, `msg_state` INTEGER NOT NULL DEFAULT 1, `read_state` INTEGER NOT NULL, `play_state` INTEGER NOT NULL, `delete_state` INTEGER NOT NULL, `extra` TEXT, `create_time` INTEGER NOT NULL, `update_time` INTEGER NOT NULL, `s_message_id` TEXT, `s_conversation_id` TEXT, `cx_agent_session_id` TEXT, `robot_id` TEXT, `platform` TEXT, `taskName` TEXT, `taskId` TEXT)");
            } else {
                db2.execSQL("CREATE TABLE IF NOT EXISTS `ai_message_cache` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `msg_id` TEXT, `uid` TEXT, `to_uid` TEXT, `msg_type` TEXT, `msg` TEXT, `msg_state` INTEGER NOT NULL DEFAULT 1, `read_state` INTEGER NOT NULL, `play_state` INTEGER NOT NULL, `delete_state` INTEGER NOT NULL, `extra` TEXT, `create_time` INTEGER NOT NULL, `update_time` INTEGER NOT NULL, `s_message_id` TEXT, `s_conversation_id` TEXT, `cx_agent_session_id` TEXT, `robot_id` TEXT, `platform` TEXT, `taskName` TEXT, `taskId` TEXT)");
            }
            if (z11) {
                NBSSQLiteInstrumentation.execSQL((SQLiteDatabase) db2, "CREATE INDEX IF NOT EXISTS `index_ai_message_cache_uid_to_uid` ON `ai_message_cache` (`uid`, `to_uid`)");
            } else {
                db2.execSQL("CREATE INDEX IF NOT EXISTS `index_ai_message_cache_uid_to_uid` ON `ai_message_cache` (`uid`, `to_uid`)");
            }
            if (z11) {
                NBSSQLiteInstrumentation.execSQL((SQLiteDatabase) db2, "CREATE UNIQUE INDEX IF NOT EXISTS `index_ai_message_cache_msg_id` ON `ai_message_cache` (`msg_id`)");
            } else {
                db2.execSQL("CREATE UNIQUE INDEX IF NOT EXISTS `index_ai_message_cache_msg_id` ON `ai_message_cache` (`msg_id`)");
            }
            if (z11) {
                NBSSQLiteInstrumentation.execSQL((SQLiteDatabase) db2, "CREATE TABLE IF NOT EXISTS `ai_robot_cache` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `app_id` TEXT, `app_key` TEXT, `robot_id` TEXT, `name` TEXT, `icon` TEXT, `desc` TEXT, `source` TEXT, `sourceConfig` TEXT, `createTime` INTEGER NOT NULL, `updateTime` INTEGER NOT NULL)");
            } else {
                db2.execSQL("CREATE TABLE IF NOT EXISTS `ai_robot_cache` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `app_id` TEXT, `app_key` TEXT, `robot_id` TEXT, `name` TEXT, `icon` TEXT, `desc` TEXT, `source` TEXT, `sourceConfig` TEXT, `createTime` INTEGER NOT NULL, `updateTime` INTEGER NOT NULL)");
            }
            if (z11) {
                NBSSQLiteInstrumentation.execSQL((SQLiteDatabase) db2, "CREATE UNIQUE INDEX IF NOT EXISTS `index_ai_robot_cache_robot_id_source` ON `ai_robot_cache` (`robot_id`, `source`)");
            } else {
                db2.execSQL("CREATE UNIQUE INDEX IF NOT EXISTS `index_ai_robot_cache_robot_id_source` ON `ai_robot_cache` (`robot_id`, `source`)");
            }
            if (z11) {
                NBSSQLiteInstrumentation.execSQL((SQLiteDatabase) db2, RoomMasterTable.CREATE_QUERY);
            } else {
                db2.execSQL(RoomMasterTable.CREATE_QUERY);
            }
            if (z11) {
                NBSSQLiteInstrumentation.execSQL((SQLiteDatabase) db2, "INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '42e2ea356b160709795a9d702f86a833')");
            } else {
                db2.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '42e2ea356b160709795a9d702f86a833')");
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.room.RoomOpenHelper.Delegate
        public void dropAllTables(@NonNull final SupportSQLiteDatabase db2) throws SQLException {
            boolean z11 = db2 instanceof SQLiteDatabase;
            if (z11) {
                NBSSQLiteInstrumentation.execSQL((SQLiteDatabase) db2, "DROP TABLE IF EXISTS `ai_message_cache`");
            } else {
                db2.execSQL("DROP TABLE IF EXISTS `ai_message_cache`");
            }
            if (z11) {
                NBSSQLiteInstrumentation.execSQL((SQLiteDatabase) db2, "DROP TABLE IF EXISTS `ai_robot_cache`");
            } else {
                db2.execSQL("DROP TABLE IF EXISTS `ai_robot_cache`");
            }
            List list = ((RoomDatabase) AiMessageCacheDatabase_Impl.this).mCallbacks;
            if (list != null) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    ((RoomDatabase.Callback) it.next()).onDestructiveMigration(db2);
                }
            }
        }

        @Override // androidx.room.RoomOpenHelper.Delegate
        public void onCreate(@NonNull final SupportSQLiteDatabase db2) {
            List list = ((RoomDatabase) AiMessageCacheDatabase_Impl.this).mCallbacks;
            if (list != null) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    ((RoomDatabase.Callback) it.next()).onCreate(db2);
                }
            }
        }

        @Override // androidx.room.RoomOpenHelper.Delegate
        public void onOpen(@NonNull final SupportSQLiteDatabase db2) {
            ((RoomDatabase) AiMessageCacheDatabase_Impl.this).mDatabase = db2;
            AiMessageCacheDatabase_Impl.this.internalInitInvalidationTracker(db2);
            List list = ((RoomDatabase) AiMessageCacheDatabase_Impl.this).mCallbacks;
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
            HashMap map = new HashMap(20);
            map.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, 1));
            map.put("msg_id", new TableInfo.Column("msg_id", "TEXT", false, 0, null, 1));
            map.put("uid", new TableInfo.Column("uid", "TEXT", false, 0, null, 1));
            map.put("to_uid", new TableInfo.Column("to_uid", "TEXT", false, 0, null, 1));
            map.put("msg_type", new TableInfo.Column("msg_type", "TEXT", false, 0, null, 1));
            map.put("msg", new TableInfo.Column("msg", "TEXT", false, 0, null, 1));
            map.put("msg_state", new TableInfo.Column("msg_state", "INTEGER", true, 0, "1", 1));
            map.put("read_state", new TableInfo.Column("read_state", "INTEGER", true, 0, null, 1));
            map.put("play_state", new TableInfo.Column("play_state", "INTEGER", true, 0, null, 1));
            map.put("delete_state", new TableInfo.Column("delete_state", "INTEGER", true, 0, null, 1));
            map.put(PushConstants.EXTRA, new TableInfo.Column(PushConstants.EXTRA, "TEXT", false, 0, null, 1));
            map.put("create_time", new TableInfo.Column("create_time", "INTEGER", true, 0, null, 1));
            map.put("update_time", new TableInfo.Column("update_time", "INTEGER", true, 0, null, 1));
            map.put("s_message_id", new TableInfo.Column("s_message_id", "TEXT", false, 0, null, 1));
            map.put("s_conversation_id", new TableInfo.Column("s_conversation_id", "TEXT", false, 0, null, 1));
            map.put("cx_agent_session_id", new TableInfo.Column("cx_agent_session_id", "TEXT", false, 0, null, 1));
            map.put("robot_id", new TableInfo.Column("robot_id", "TEXT", false, 0, null, 1));
            map.put("platform", new TableInfo.Column("platform", "TEXT", false, 0, null, 1));
            map.put("taskName", new TableInfo.Column("taskName", "TEXT", false, 0, null, 1));
            map.put("taskId", new TableInfo.Column("taskId", "TEXT", false, 0, null, 1));
            HashSet hashSet = new HashSet(0);
            HashSet hashSet2 = new HashSet(2);
            hashSet2.add(new TableInfo.Index("index_ai_message_cache_uid_to_uid", false, Arrays.asList("uid", "to_uid"), Arrays.asList("ASC", "ASC")));
            hashSet2.add(new TableInfo.Index("index_ai_message_cache_msg_id", true, Arrays.asList("msg_id"), Arrays.asList("ASC")));
            TableInfo tableInfo = new TableInfo("ai_message_cache", map, hashSet, hashSet2);
            TableInfo tableInfo2 = TableInfo.read(db2, "ai_message_cache");
            if (!tableInfo.equals(tableInfo2)) {
                return new RoomOpenHelper.ValidationResult(false, "ai_message_cache(com.chaoxing.aicore.persistent.message.db.model.AiMessageCache).\n Expected:\n" + tableInfo + "\n Found:\n" + tableInfo2);
            }
            HashMap map2 = new HashMap(11);
            map2.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, 1));
            map2.put("app_id", new TableInfo.Column("app_id", "TEXT", false, 0, null, 1));
            map2.put(C32377b.f125354h, new TableInfo.Column(C32377b.f125354h, "TEXT", false, 0, null, 1));
            map2.put("robot_id", new TableInfo.Column("robot_id", "TEXT", false, 0, null, 1));
            map2.put("name", new TableInfo.Column("name", "TEXT", false, 0, null, 1));
            map2.put("icon", new TableInfo.Column("icon", "TEXT", false, 0, null, 1));
            map2.put(SocialConstants.PARAM_APP_DESC, new TableInfo.Column(SocialConstants.PARAM_APP_DESC, "TEXT", false, 0, null, 1));
            map2.put("source", new TableInfo.Column("source", "TEXT", false, 0, null, 1));
            map2.put("sourceConfig", new TableInfo.Column("sourceConfig", "TEXT", false, 0, null, 1));
            map2.put(C41381a.f150575i, new TableInfo.Column(C41381a.f150575i, "INTEGER", true, 0, null, 1));
            map2.put("updateTime", new TableInfo.Column("updateTime", "INTEGER", true, 0, null, 1));
            HashSet hashSet3 = new HashSet(0);
            HashSet hashSet4 = new HashSet(1);
            hashSet4.add(new TableInfo.Index("index_ai_robot_cache_robot_id_source", true, Arrays.asList("robot_id", "source"), Arrays.asList("ASC", "ASC")));
            TableInfo tableInfo3 = new TableInfo("ai_robot_cache", map2, hashSet3, hashSet4);
            TableInfo tableInfo4 = TableInfo.read(db2, "ai_robot_cache");
            if (tableInfo3.equals(tableInfo4)) {
                return new RoomOpenHelper.ValidationResult(true, null);
            }
            return new RoomOpenHelper.ValidationResult(false, "ai_robot_cache(com.chaoxing.aicore.persistent.message.db.model.AiRobotCache).\n Expected:\n" + tableInfo3 + "\n Found:\n" + tableInfo4);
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
                NBSSQLiteInstrumentation.execSQL((SQLiteDatabase) writableDatabase, "DELETE FROM `ai_message_cache`");
            } else {
                writableDatabase.execSQL("DELETE FROM `ai_message_cache`");
            }
            if (writableDatabase instanceof SQLiteDatabase) {
                NBSSQLiteInstrumentation.execSQL((SQLiteDatabase) writableDatabase, "DELETE FROM `ai_robot_cache`");
            } else {
                writableDatabase.execSQL("DELETE FROM `ai_robot_cache`");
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
        return new InvalidationTracker(this, new HashMap(0), new HashMap(0), "ai_message_cache", "ai_robot_cache");
    }

    @Override // androidx.room.RoomDatabase
    @NonNull
    public SupportSQLiteOpenHelper createOpenHelper(@NonNull final DatabaseConfiguration config) {
        return config.sqliteOpenHelperFactory.create(SupportSQLiteOpenHelper.Configuration.builder(config.context).name(config.name).callback(new RoomOpenHelper(config, new C5796a(7), "42e2ea356b160709795a9d702f86a833", "352cc50e6f80c856580f8ebde0afaf2b")).build());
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
        map.put(InterfaceC40192a.class, C40193b.m163331u());
        map.put(InterfaceC40194c.class, C40195d.m163340e());
        return map;
    }

    @Override // com.chaoxing.aicore.persistent.message.p207db.AiMessageCacheDatabase
    /* renamed from: i */
    public InterfaceC40192a mo19361i() {
        InterfaceC40192a interfaceC40192a;
        if (this.f17053j != null) {
            return this.f17053j;
        }
        synchronized (this) {
            try {
                if (this.f17053j == null) {
                    this.f17053j = new C40193b(this);
                }
                interfaceC40192a = this.f17053j;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return interfaceC40192a;
    }

    @Override // com.chaoxing.aicore.persistent.message.p207db.AiMessageCacheDatabase
    /* renamed from: j */
    public InterfaceC40194c mo19362j() {
        InterfaceC40194c interfaceC40194c;
        if (this.f17054k != null) {
            return this.f17054k;
        }
        synchronized (this) {
            try {
                if (this.f17054k == null) {
                    this.f17054k = new C40195d(this);
                }
                interfaceC40194c = this.f17054k;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return interfaceC40194c;
    }
}
