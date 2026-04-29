package com.chaoxing.aicore.persistent.message.p207db;

import android.content.Context;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;
import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import androidx.room.migration.Migration;
import androidx.sqlite.p020db.SupportSQLiteDatabase;
import com.chaoxing.aicore.persistent.message.p207db.model.AiMessageCache;
import com.chaoxing.aicore.persistent.message.p207db.model.AiRobotCache;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSSQLiteInstrumentation;
import p957t5.InterfaceC40192a;
import p957t5.InterfaceC40194c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Database(entities = {AiMessageCache.class, AiRobotCache.class}, exportSchema = false, version = 7)
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public abstract class AiMessageCacheDatabase extends RoomDatabase {

    /* renamed from: a */
    public static final String f17044a = "cxai_message";

    /* renamed from: b */
    public static volatile AiMessageCacheDatabase f17045b;

    /* renamed from: c */
    public static volatile String f17046c;

    /* renamed from: d */
    public static final Migration f17047d = new C5790a(1, 2);

    /* renamed from: e */
    public static final Migration f17048e = new C5791b(2, 3);

    /* renamed from: f */
    public static final Migration f17049f = new C5792c(3, 4);

    /* renamed from: g */
    public static final Migration f17050g = new C5793d(4, 5);

    /* renamed from: h */
    public static final Migration f17051h = new C5794e(5, 6);

    /* renamed from: i */
    public static final Migration f17052i = new C5795f(6, 7);

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.aicore.persistent.message.db.AiMessageCacheDatabase$a */
    public class C5790a extends Migration {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.room.migration.Migration
        public void migrate(SupportSQLiteDatabase database) throws SQLException {
            boolean z11 = database instanceof SQLiteDatabase;
            if (z11) {
                NBSSQLiteInstrumentation.execSQL((SQLiteDatabase) database, "ALTER TABLE ai_message_cache ADD COLUMN s_message_id TEXT");
            } else {
                database.execSQL("ALTER TABLE ai_message_cache ADD COLUMN s_message_id TEXT");
            }
            if (z11) {
                NBSSQLiteInstrumentation.execSQL((SQLiteDatabase) database, "ALTER TABLE ai_message_cache ADD COLUMN s_conversation_id TEXT");
            } else {
                database.execSQL("ALTER TABLE ai_message_cache ADD COLUMN s_conversation_id TEXT");
            }
        }

        public C5790a(int startVersion, int endVersion) {
            super(startVersion, endVersion);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.aicore.persistent.message.db.AiMessageCacheDatabase$b */
    public class C5791b extends Migration {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.room.migration.Migration
        public void migrate(SupportSQLiteDatabase database) throws SQLException {
            if (database instanceof SQLiteDatabase) {
                NBSSQLiteInstrumentation.execSQL((SQLiteDatabase) database, "ALTER TABLE ai_message_cache ADD COLUMN cx_agent_session_id TEXT");
            } else {
                database.execSQL("ALTER TABLE ai_message_cache ADD COLUMN cx_agent_session_id TEXT");
            }
        }

        public C5791b(int startVersion, int endVersion) {
            super(startVersion, endVersion);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.aicore.persistent.message.db.AiMessageCacheDatabase$c */
    public class C5792c extends Migration {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.room.migration.Migration
        public void migrate(SupportSQLiteDatabase database) throws SQLException {
            boolean z11 = database instanceof SQLiteDatabase;
            if (z11) {
                NBSSQLiteInstrumentation.execSQL((SQLiteDatabase) database, "ALTER TABLE ai_message_cache ADD COLUMN robot_id TEXT");
            } else {
                database.execSQL("ALTER TABLE ai_message_cache ADD COLUMN robot_id TEXT");
            }
            if (z11) {
                NBSSQLiteInstrumentation.execSQL((SQLiteDatabase) database, "ALTER TABLE ai_message_cache ADD COLUMN platform TEXT");
            } else {
                database.execSQL("ALTER TABLE ai_message_cache ADD COLUMN platform TEXT");
            }
        }

        public C5792c(int startVersion, int endVersion) {
            super(startVersion, endVersion);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.aicore.persistent.message.db.AiMessageCacheDatabase$d */
    public class C5793d extends Migration {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.room.migration.Migration
        public void migrate(SupportSQLiteDatabase database) throws SQLException {
            boolean z11 = database instanceof SQLiteDatabase;
            if (z11) {
                NBSSQLiteInstrumentation.execSQL((SQLiteDatabase) database, "ALTER TABLE ai_message_cache ADD COLUMN taskName TEXT");
            } else {
                database.execSQL("ALTER TABLE ai_message_cache ADD COLUMN taskName TEXT");
            }
            if (z11) {
                NBSSQLiteInstrumentation.execSQL((SQLiteDatabase) database, "ALTER TABLE ai_message_cache ADD COLUMN taskId TEXT");
            } else {
                database.execSQL("ALTER TABLE ai_message_cache ADD COLUMN taskId TEXT");
            }
        }

        public C5793d(int startVersion, int endVersion) {
            super(startVersion, endVersion);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.aicore.persistent.message.db.AiMessageCacheDatabase$e */
    public class C5794e extends Migration {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.room.migration.Migration
        public void migrate(SupportSQLiteDatabase database) throws SQLException {
            if (database instanceof SQLiteDatabase) {
                NBSSQLiteInstrumentation.execSQL((SQLiteDatabase) database, "ALTER TABLE ai_message_cache ADD COLUMN msg_state INTEGER NOT NULL DEFAULT 1");
            } else {
                database.execSQL("ALTER TABLE ai_message_cache ADD COLUMN msg_state INTEGER NOT NULL DEFAULT 1");
            }
        }

        public C5794e(int startVersion, int endVersion) {
            super(startVersion, endVersion);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.aicore.persistent.message.db.AiMessageCacheDatabase$f */
    public class C5795f extends Migration {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.room.migration.Migration
        public void migrate(SupportSQLiteDatabase database) throws SQLException {
            boolean z11 = database instanceof SQLiteDatabase;
            if (z11) {
                NBSSQLiteInstrumentation.execSQL((SQLiteDatabase) database, "CREATE TABLE IF NOT EXISTS `ai_robot_cache` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `app_id` TEXT, `app_key` TEXT, `robot_id` TEXT, `name` TEXT, `icon` TEXT, `desc` TEXT, `source` TEXT, `sourceConfig` TEXT, `createTime` INTEGER NOT NULL, `updateTime` INTEGER NOT NULL)");
            } else {
                database.execSQL("CREATE TABLE IF NOT EXISTS `ai_robot_cache` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `app_id` TEXT, `app_key` TEXT, `robot_id` TEXT, `name` TEXT, `icon` TEXT, `desc` TEXT, `source` TEXT, `sourceConfig` TEXT, `createTime` INTEGER NOT NULL, `updateTime` INTEGER NOT NULL)");
            }
            if (z11) {
                NBSSQLiteInstrumentation.execSQL((SQLiteDatabase) database, "CREATE UNIQUE INDEX IF NOT EXISTS `index_ai_robot_cache_robot_id_source` ON `ai_robot_cache` (`robot_id`, `source`)");
            } else {
                database.execSQL("CREATE UNIQUE INDEX IF NOT EXISTS `index_ai_robot_cache_robot_id_source` ON `ai_robot_cache` (`robot_id`, `source`)");
            }
        }

        public C5795f(int startVersion, int endVersion) {
            super(startVersion, endVersion);
        }
    }

    /* renamed from: i */
    public abstract InterfaceC40192a mo19361i();

    /* renamed from: j */
    public abstract InterfaceC40194c mo19362j();

    /* renamed from: h */
    public static AiMessageCacheDatabase m19360h(Context context, String puid) {
        if (f17045b == null || !TextUtils.equals(f17046c, puid)) {
            synchronized (AiMessageCacheDatabase.class) {
                try {
                    if (f17045b == null || !TextUtils.equals(f17046c, puid)) {
                        f17045b = m19359g(context.getApplicationContext(), puid);
                        f17046c = puid;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f17045b;
    }

    /* renamed from: g */
    public static AiMessageCacheDatabase m19359g(Context appContext, String puid) {
        boolean zIsEmpty = TextUtils.isEmpty(puid);
        String str = f17044a;
        if (!zIsEmpty) {
            str = f17044a + "_" + puid;
        }
        return (AiMessageCacheDatabase) Room.databaseBuilder(appContext, AiMessageCacheDatabase.class, str).addMigrations(f17047d).addMigrations(f17048e).addMigrations(f17049f).addMigrations(f17050g).addMigrations(f17051h).addMigrations(f17052i).build();
    }
}
