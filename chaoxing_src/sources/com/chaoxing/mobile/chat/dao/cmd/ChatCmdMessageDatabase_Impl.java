package com.chaoxing.mobile.chat.dao.cmd;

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
import cf.C3187b;
import cf.InterfaceC3186a;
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
public final class ChatCmdMessageDatabase_Impl extends ChatCmdMessageDatabase {

    /* renamed from: d */
    public volatile InterfaceC3186a f28190d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.dao.cmd.ChatCmdMessageDatabase_Impl$a */
    public class C8618a extends RoomOpenHelper.Delegate {
        public C8618a(int version) {
            super(version);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.room.RoomOpenHelper.Delegate
        public void createAllTables(@NonNull final SupportSQLiteDatabase db2) throws SQLException {
            boolean z11 = db2 instanceof SQLiteDatabase;
            if (z11) {
                NBSSQLiteInstrumentation.execSQL((SQLiteDatabase) db2, "CREATE TABLE IF NOT EXISTS `chat_cmd_message_info` (`messageId` TEXT NOT NULL, `conversationId` TEXT, `chatType` INTEGER NOT NULL, `from` TEXT, `to` TEXT, `action` TEXT, `extStr` TEXT, `timestamp` INTEGER NOT NULL, PRIMARY KEY(`messageId`))");
            } else {
                db2.execSQL("CREATE TABLE IF NOT EXISTS `chat_cmd_message_info` (`messageId` TEXT NOT NULL, `conversationId` TEXT, `chatType` INTEGER NOT NULL, `from` TEXT, `to` TEXT, `action` TEXT, `extStr` TEXT, `timestamp` INTEGER NOT NULL, PRIMARY KEY(`messageId`))");
            }
            if (z11) {
                NBSSQLiteInstrumentation.execSQL((SQLiteDatabase) db2, RoomMasterTable.CREATE_QUERY);
            } else {
                db2.execSQL(RoomMasterTable.CREATE_QUERY);
            }
            if (z11) {
                NBSSQLiteInstrumentation.execSQL((SQLiteDatabase) db2, "INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '00a62d9a85745e6e550a646a1ba0166c')");
            } else {
                db2.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '00a62d9a85745e6e550a646a1ba0166c')");
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.room.RoomOpenHelper.Delegate
        public void dropAllTables(@NonNull final SupportSQLiteDatabase db2) throws SQLException {
            if (db2 instanceof SQLiteDatabase) {
                NBSSQLiteInstrumentation.execSQL((SQLiteDatabase) db2, "DROP TABLE IF EXISTS `chat_cmd_message_info`");
            } else {
                db2.execSQL("DROP TABLE IF EXISTS `chat_cmd_message_info`");
            }
            List list = ((RoomDatabase) ChatCmdMessageDatabase_Impl.this).mCallbacks;
            if (list != null) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    ((RoomDatabase.Callback) it.next()).onDestructiveMigration(db2);
                }
            }
        }

        @Override // androidx.room.RoomOpenHelper.Delegate
        public void onCreate(@NonNull final SupportSQLiteDatabase db2) {
            List list = ((RoomDatabase) ChatCmdMessageDatabase_Impl.this).mCallbacks;
            if (list != null) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    ((RoomDatabase.Callback) it.next()).onCreate(db2);
                }
            }
        }

        @Override // androidx.room.RoomOpenHelper.Delegate
        public void onOpen(@NonNull final SupportSQLiteDatabase db2) {
            ((RoomDatabase) ChatCmdMessageDatabase_Impl.this).mDatabase = db2;
            ChatCmdMessageDatabase_Impl.this.internalInitInvalidationTracker(db2);
            List list = ((RoomDatabase) ChatCmdMessageDatabase_Impl.this).mCallbacks;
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
            HashMap map = new HashMap(8);
            map.put("messageId", new TableInfo.Column("messageId", "TEXT", true, 1, null, 1));
            map.put("conversationId", new TableInfo.Column("conversationId", "TEXT", false, 0, null, 1));
            map.put("chatType", new TableInfo.Column("chatType", "INTEGER", true, 0, null, 1));
            map.put("from", new TableInfo.Column("from", "TEXT", false, 0, null, 1));
            map.put("to", new TableInfo.Column("to", "TEXT", false, 0, null, 1));
            map.put("action", new TableInfo.Column("action", "TEXT", false, 0, null, 1));
            map.put("extStr", new TableInfo.Column("extStr", "TEXT", false, 0, null, 1));
            map.put("timestamp", new TableInfo.Column("timestamp", "INTEGER", true, 0, null, 1));
            TableInfo tableInfo = new TableInfo("chat_cmd_message_info", map, new HashSet(0), new HashSet(0));
            TableInfo tableInfo2 = TableInfo.read(db2, "chat_cmd_message_info");
            if (tableInfo.equals(tableInfo2)) {
                return new RoomOpenHelper.ValidationResult(true, null);
            }
            return new RoomOpenHelper.ValidationResult(false, "chat_cmd_message_info(com.chaoxing.mobile.chat.dao.cmd.ChatCmdMessageBean).\n Expected:\n" + tableInfo + "\n Found:\n" + tableInfo2);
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
                NBSSQLiteInstrumentation.execSQL((SQLiteDatabase) writableDatabase, "DELETE FROM `chat_cmd_message_info`");
            } else {
                writableDatabase.execSQL("DELETE FROM `chat_cmd_message_info`");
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
        return new InvalidationTracker(this, new HashMap(0), new HashMap(0), "chat_cmd_message_info");
    }

    @Override // androidx.room.RoomDatabase
    @NonNull
    public SupportSQLiteOpenHelper createOpenHelper(@NonNull final DatabaseConfiguration config) {
        return config.sqliteOpenHelperFactory.create(SupportSQLiteOpenHelper.Configuration.builder(config.context).name(config.name).callback(new RoomOpenHelper(config, new C8618a(1), "00a62d9a85745e6e550a646a1ba0166c", "877861771e33cc5049bda16644bba52d")).build());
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
        map.put(InterfaceC3186a.class, C3187b.m5484d());
        return map;
    }

    @Override // com.chaoxing.mobile.chat.dao.cmd.ChatCmdMessageDatabase
    /* renamed from: h */
    public InterfaceC3186a mo32531h() {
        InterfaceC3186a interfaceC3186a;
        if (this.f28190d != null) {
            return this.f28190d;
        }
        synchronized (this) {
            try {
                if (this.f28190d == null) {
                    this.f28190d = new C3187b(this);
                }
                interfaceC3186a = this.f28190d;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return interfaceC3186a;
    }
}
