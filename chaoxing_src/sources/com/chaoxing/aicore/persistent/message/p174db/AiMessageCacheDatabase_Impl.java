package com.chaoxing.aicore.persistent.message.p174db;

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
import androidx.sqlite.p003db.SupportSQLiteDatabase;
import androidx.sqlite.p003db.SupportSQLiteOpenHelper;
import anet.channel.strategy.dispatch.DispatchConstants;
import com.bumptech.glide.load.engine.executor.ExecutorServiceC4937a;
import com.chaoxing.aicore.persistent.message.C5281m;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSSQLiteInstrumentation;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p026c2.C2656b;
import p180d2.C5693b;
import p353t5.C7274b;
import p353t5.C7276d;
import p353t5.InterfaceC7273a;
import p353t5.InterfaceC7275c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class AiMessageCacheDatabase_Impl extends AiMessageCacheDatabase {

    /* renamed from: j */
    public volatile InterfaceC7273a f15326j;

    /* renamed from: k */
    public volatile InterfaceC7275c f15327k;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.aicore.persistent.message.db.AiMessageCacheDatabase_Impl$a */
    public class C5270a extends RoomOpenHelper.Delegate {
        public C5270a(int version) {
            super(version);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.room.RoomOpenHelper.Delegate
        public void createAllTables(@NonNull final SupportSQLiteDatabase db) throws SQLException {
            boolean z9 = db instanceof SQLiteDatabase;
            if (z9) {
                NBSSQLiteInstrumentation.execSQL((SQLiteDatabase) db, "CREATE TABLE IF NOT EXISTS `ai_message_cache` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `msg_id` TEXT, `uid` TEXT, `to_uid` TEXT, `msg_type` TEXT, `msg` TEXT, `msg_state` INTEGER NOT NULL DEFAULT 1, `read_state` INTEGER NOT NULL, `play_state` INTEGER NOT NULL, `delete_state` INTEGER NOT NULL, `extra` TEXT, `create_time` INTEGER NOT NULL, `update_time` INTEGER NOT NULL, `s_message_id` TEXT, `s_conversation_id` TEXT, `cx_agent_session_id` TEXT, `robot_id` TEXT, `platform` TEXT, `taskName` TEXT, `taskId` TEXT)");
            } else {
                db.execSQL("CREATE TABLE IF NOT EXISTS `ai_message_cache` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `msg_id` TEXT, `uid` TEXT, `to_uid` TEXT, `msg_type` TEXT, `msg` TEXT, `msg_state` INTEGER NOT NULL DEFAULT 1, `read_state` INTEGER NOT NULL, `play_state` INTEGER NOT NULL, `delete_state` INTEGER NOT NULL, `extra` TEXT, `create_time` INTEGER NOT NULL, `update_time` INTEGER NOT NULL, `s_message_id` TEXT, `s_conversation_id` TEXT, `cx_agent_session_id` TEXT, `robot_id` TEXT, `platform` TEXT, `taskName` TEXT, `taskId` TEXT)");
            }
            if (z9) {
                NBSSQLiteInstrumentation.execSQL((SQLiteDatabase) db, "CREATE INDEX IF NOT EXISTS `index_ai_message_cache_uid_to_uid` ON `ai_message_cache` (`uid`, `to_uid`)");
            } else {
                db.execSQL("CREATE INDEX IF NOT EXISTS `index_ai_message_cache_uid_to_uid` ON `ai_message_cache` (`uid`, `to_uid`)");
            }
            if (z9) {
                NBSSQLiteInstrumentation.execSQL((SQLiteDatabase) db, "CREATE UNIQUE INDEX IF NOT EXISTS `index_ai_message_cache_msg_id` ON `ai_message_cache` (`msg_id`)");
            } else {
                db.execSQL("CREATE UNIQUE INDEX IF NOT EXISTS `index_ai_message_cache_msg_id` ON `ai_message_cache` (`msg_id`)");
            }
            if (z9) {
                NBSSQLiteInstrumentation.execSQL((SQLiteDatabase) db, "CREATE TABLE IF NOT EXISTS `ai_robot_cache` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `app_id` TEXT, `app_key` TEXT, `robot_id` TEXT, `name` TEXT, `icon` TEXT, `desc` TEXT, `source` TEXT, `sourceConfig` TEXT, `createTime` INTEGER NOT NULL, `updateTime` INTEGER NOT NULL)");
            } else {
                db.execSQL("CREATE TABLE IF NOT EXISTS `ai_robot_cache` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `app_id` TEXT, `app_key` TEXT, `robot_id` TEXT, `name` TEXT, `icon` TEXT, `desc` TEXT, `source` TEXT, `sourceConfig` TEXT, `createTime` INTEGER NOT NULL, `updateTime` INTEGER NOT NULL)");
            }
            if (z9) {
                NBSSQLiteInstrumentation.execSQL((SQLiteDatabase) db, "CREATE UNIQUE INDEX IF NOT EXISTS `index_ai_robot_cache_robot_id_source` ON `ai_robot_cache` (`robot_id`, `source`)");
            } else {
                db.execSQL("CREATE UNIQUE INDEX IF NOT EXISTS `index_ai_robot_cache_robot_id_source` ON `ai_robot_cache` (`robot_id`, `source`)");
            }
            if (z9) {
                NBSSQLiteInstrumentation.execSQL((SQLiteDatabase) db, RoomMasterTable.CREATE_QUERY);
            } else {
                db.execSQL(RoomMasterTable.CREATE_QUERY);
            }
            if (z9) {
                NBSSQLiteInstrumentation.execSQL((SQLiteDatabase) db, "INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '42e2ea356b160709795a9d702f86a833')");
            } else {
                db.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '42e2ea356b160709795a9d702f86a833')");
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.room.RoomOpenHelper.Delegate
        public void dropAllTables(@NonNull final SupportSQLiteDatabase db) throws SQLException {
            boolean z9 = db instanceof SQLiteDatabase;
            if (z9) {
                NBSSQLiteInstrumentation.execSQL((SQLiteDatabase) db, "DROP TABLE IF EXISTS `ai_message_cache`");
            } else {
                db.execSQL("DROP TABLE IF EXISTS `ai_message_cache`");
            }
            if (z9) {
                NBSSQLiteInstrumentation.execSQL((SQLiteDatabase) db, "DROP TABLE IF EXISTS `ai_robot_cache`");
            } else {
                db.execSQL("DROP TABLE IF EXISTS `ai_robot_cache`");
            }
            List list = ((RoomDatabase) AiMessageCacheDatabase_Impl.this).mCallbacks;
            if (list != null) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    ((RoomDatabase.Callback) it.next()).onDestructiveMigration(db);
                }
            }
        }

        @Override // androidx.room.RoomOpenHelper.Delegate
        public void onCreate(@NonNull final SupportSQLiteDatabase db) {
            List list = ((RoomDatabase) AiMessageCacheDatabase_Impl.this).mCallbacks;
            if (list != null) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    ((RoomDatabase.Callback) it.next()).onCreate(db);
                }
            }
        }

        @Override // androidx.room.RoomOpenHelper.Delegate
        public void onOpen(@NonNull final SupportSQLiteDatabase db) {
            ((RoomDatabase) AiMessageCacheDatabase_Impl.this).mDatabase = db;
            AiMessageCacheDatabase_Impl.this.internalInitInvalidationTracker(db);
            List list = ((RoomDatabase) AiMessageCacheDatabase_Impl.this).mCallbacks;
            if (list != null) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    ((RoomDatabase.Callback) it.next()).onOpen(db);
                }
            }
        }

        @Override // androidx.room.RoomOpenHelper.Delegate
        @NonNull
        public RoomOpenHelper.ValidationResult onValidateSchema(@NonNull final SupportSQLiteDatabase db) {
            HashMap map = new HashMap(20);
            map.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, 1));
            map.put("msg_id", new TableInfo.Column("msg_id", C5281m.f15347c, false, 0, null, 1));
            map.put("uid", new TableInfo.Column("uid", C5281m.f15347c, false, 0, null, 1));
            map.put("to_uid", new TableInfo.Column("to_uid", C5281m.f15347c, false, 0, null, 1));
            map.put("msg_type", new TableInfo.Column("msg_type", C5281m.f15347c, false, 0, null, 1));
            map.put("msg", new TableInfo.Column("msg", C5281m.f15347c, false, 0, null, 1));
            map.put("msg_state", new TableInfo.Column("msg_state", "INTEGER", true, 0, "1", 1));
            map.put("read_state", new TableInfo.Column("read_state", "INTEGER", true, 0, null, 1));
            map.put("play_state", new TableInfo.Column("play_state", "INTEGER", true, 0, null, 1));
            map.put("delete_state", new TableInfo.Column("delete_state", "INTEGER", true, 0, null, 1));
            map.put("extra", new TableInfo.Column("extra", C5281m.f15347c, false, 0, null, 1));
            map.put("create_time", new TableInfo.Column("create_time", "INTEGER", true, 0, null, 1));
            map.put("update_time", new TableInfo.Column("update_time", "INTEGER", true, 0, null, 1));
            map.put("s_message_id", new TableInfo.Column("s_message_id", C5281m.f15347c, false, 0, null, 1));
            map.put("s_conversation_id", new TableInfo.Column("s_conversation_id", C5281m.f15347c, false, 0, null, 1));
            map.put("cx_agent_session_id", new TableInfo.Column("cx_agent_session_id", C5281m.f15347c, false, 0, null, 1));
            map.put("robot_id", new TableInfo.Column("robot_id", C5281m.f15347c, false, 0, null, 1));
            map.put(DispatchConstants.PLATFORM, new TableInfo.Column(DispatchConstants.PLATFORM, C5281m.f15347c, false, 0, null, 1));
            map.put("taskName", new TableInfo.Column("taskName", C5281m.f15347c, false, 0, null, 1));
            map.put("taskId", new TableInfo.Column("taskId", C5281m.f15347c, false, 0, null, 1));
            HashSet hashSet = new HashSet(0);
            HashSet hashSet2 = new HashSet(2);
            hashSet2.add(new TableInfo.Index("index_ai_message_cache_uid_to_uid", false, Arrays.asList("uid", "to_uid"), Arrays.asList("ASC", "ASC")));
            hashSet2.add(new TableInfo.Index("index_ai_message_cache_msg_id", true, Arrays.asList("msg_id"), Arrays.asList("ASC")));
            TableInfo tableInfo = new TableInfo("ai_message_cache", map, hashSet, hashSet2);
            TableInfo tableInfo2 = TableInfo.read(db, "ai_message_cache");
            if (!tableInfo.equals(tableInfo2)) {
                return new RoomOpenHelper.ValidationResult(false, "ai_message_cache(com.chaoxing.aicore.persistent.message.db.model.AiMessageCache).\n Expected:\n" + tableInfo + "\n Found:\n" + tableInfo2);
            }
            HashMap map2 = new HashMap(11);
            map2.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, 1));
            map2.put(C2656b.f2097K0, new TableInfo.Column(C2656b.f2097K0, C5281m.f15347c, false, 0, null, 1));
            map2.put(C5693b.f17696h, new TableInfo.Column(C5693b.f17696h, C5281m.f15347c, false, 0, null, 1));
            map2.put("robot_id", new TableInfo.Column("robot_id", C5281m.f15347c, false, 0, null, 1));
            map2.put("name", new TableInfo.Column("name", C5281m.f15347c, false, 0, null, 1));
            map2.put("icon", new TableInfo.Column("icon", C5281m.f15347c, false, 0, null, 1));
            map2.put("desc", new TableInfo.Column("desc", C5281m.f15347c, false, 0, null, 1));
            map2.put(ExecutorServiceC4937a.f14218b, new TableInfo.Column(ExecutorServiceC4937a.f14218b, C5281m.f15347c, false, 0, null, 1));
            map2.put("sourceConfig", new TableInfo.Column("sourceConfig", C5281m.f15347c, false, 0, null, 1));
            map2.put("createTime", new TableInfo.Column("createTime", "INTEGER", true, 0, null, 1));
            map2.put("updateTime", new TableInfo.Column("updateTime", "INTEGER", true, 0, null, 1));
            HashSet hashSet3 = new HashSet(0);
            HashSet hashSet4 = new HashSet(1);
            hashSet4.add(new TableInfo.Index("index_ai_robot_cache_robot_id_source", true, Arrays.asList("robot_id", ExecutorServiceC4937a.f14218b), Arrays.asList("ASC", "ASC")));
            TableInfo tableInfo3 = new TableInfo("ai_robot_cache", map2, hashSet3, hashSet4);
            TableInfo tableInfo4 = TableInfo.read(db, "ai_robot_cache");
            if (tableInfo3.equals(tableInfo4)) {
                return new RoomOpenHelper.ValidationResult(true, null);
            }
            return new RoomOpenHelper.ValidationResult(false, "ai_robot_cache(com.chaoxing.aicore.persistent.message.db.model.AiRobotCache).\n Expected:\n" + tableInfo3 + "\n Found:\n" + tableInfo4);
        }

        @Override // androidx.room.RoomOpenHelper.Delegate
        public void onPreMigrate(@NonNull final SupportSQLiteDatabase db) {
            DBUtil.dropFtsSyncTriggers(db);
        }

        @Override // androidx.room.RoomOpenHelper.Delegate
        public void onPostMigrate(@NonNull final SupportSQLiteDatabase db) {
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
        } catch (Throwable th) {
            super.endTransaction();
            writableDatabase.query("PRAGMA wal_checkpoint(FULL)").close();
            if (!writableDatabase.inTransaction()) {
                if (writableDatabase instanceof SQLiteDatabase) {
                    NBSSQLiteInstrumentation.execSQL((SQLiteDatabase) writableDatabase, "VACUUM");
                } else {
                    writableDatabase.execSQL("VACUUM");
                }
            }
            throw th;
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
        return config.sqliteOpenHelperFactory.create(SupportSQLiteOpenHelper.Configuration.builder(config.context).name(config.name).callback(new RoomOpenHelper(config, new C5270a(7), "42e2ea356b160709795a9d702f86a833", "352cc50e6f80c856580f8ebde0afaf2b")).build());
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
        map.put(InterfaceC7273a.class, C7274b.m24431u());
        map.put(InterfaceC7275c.class, C7276d.m24440e());
        return map;
    }

    @Override // com.chaoxing.aicore.persistent.message.p174db.AiMessageCacheDatabase
    /* renamed from: i */
    public InterfaceC7273a mo16101i() {
        InterfaceC7273a interfaceC7273a;
        if (this.f15326j != null) {
            return this.f15326j;
        }
        synchronized (this) {
            try {
                if (this.f15326j == null) {
                    this.f15326j = new C7274b(this);
                }
                interfaceC7273a = this.f15326j;
            } catch (Throwable th) {
                throw th;
            }
        }
        return interfaceC7273a;
    }

    @Override // com.chaoxing.aicore.persistent.message.p174db.AiMessageCacheDatabase
    /* renamed from: j */
    public InterfaceC7275c mo16102j() {
        InterfaceC7275c interfaceC7275c;
        if (this.f15327k != null) {
            return this.f15327k;
        }
        synchronized (this) {
            try {
                if (this.f15327k == null) {
                    this.f15327k = new C7276d(this);
                }
                interfaceC7275c = this.f15327k;
            } catch (Throwable th) {
                throw th;
            }
        }
        return interfaceC7275c;
    }
}
