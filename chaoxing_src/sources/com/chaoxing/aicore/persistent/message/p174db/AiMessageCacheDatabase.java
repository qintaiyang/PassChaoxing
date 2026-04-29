package com.chaoxing.aicore.persistent.message.p174db;

import android.content.Context;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;
import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import androidx.room.migration.Migration;
import androidx.sqlite.p003db.SupportSQLiteDatabase;
import com.chaoxing.aicore.persistent.message.p174db.model.AiMessageCache;
import com.chaoxing.aicore.persistent.message.p174db.model.AiRobotCache;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSSQLiteInstrumentation;
import p353t5.InterfaceC7273a;
import p353t5.InterfaceC7275c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Database(entities = {AiMessageCache.class, AiRobotCache.class}, exportSchema = false, version = 7)
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public abstract class AiMessageCacheDatabase extends RoomDatabase {

    /* renamed from: a */
    public static final String f15317a = "cxai_message";

    /* renamed from: b */
    public static volatile AiMessageCacheDatabase f15318b;

    /* renamed from: c */
    public static volatile String f15319c;

    /* renamed from: d */
    public static final Migration f15320d = new C5264a(1, 2);

    /* renamed from: e */
    public static final Migration f15321e = new C5265b(2, 3);

    /* renamed from: f */
    public static final Migration f15322f = new C5266c(3, 4);

    /* renamed from: g */
    public static final Migration f15323g = new C5267d(4, 5);

    /* renamed from: h */
    public static final Migration f15324h = new C5268e(5, 6);

    /* renamed from: i */
    public static final Migration f15325i = new C5269f(6, 7);

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.aicore.persistent.message.db.AiMessageCacheDatabase$a */
    public class C5264a extends Migration {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.room.migration.Migration
        public void migrate(SupportSQLiteDatabase database) throws SQLException {
            boolean z9 = database instanceof SQLiteDatabase;
            if (z9) {
                NBSSQLiteInstrumentation.execSQL((SQLiteDatabase) database, "ALTER TABLE ai_message_cache ADD COLUMN s_message_id TEXT");
            } else {
                database.execSQL("ALTER TABLE ai_message_cache ADD COLUMN s_message_id TEXT");
            }
            if (z9) {
                NBSSQLiteInstrumentation.execSQL((SQLiteDatabase) database, "ALTER TABLE ai_message_cache ADD COLUMN s_conversation_id TEXT");
            } else {
                database.execSQL("ALTER TABLE ai_message_cache ADD COLUMN s_conversation_id TEXT");
            }
        }

        public C5264a(int startVersion, int endVersion) {
            super(startVersion, endVersion);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.aicore.persistent.message.db.AiMessageCacheDatabase$b */
    public class C5265b extends Migration {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.room.migration.Migration
        public void migrate(SupportSQLiteDatabase database) throws SQLException {
            if (database instanceof SQLiteDatabase) {
                NBSSQLiteInstrumentation.execSQL((SQLiteDatabase) database, "ALTER TABLE ai_message_cache ADD COLUMN cx_agent_session_id TEXT");
            } else {
                database.execSQL("ALTER TABLE ai_message_cache ADD COLUMN cx_agent_session_id TEXT");
            }
        }

        public C5265b(int startVersion, int endVersion) {
            super(startVersion, endVersion);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.aicore.persistent.message.db.AiMessageCacheDatabase$c */
    public class C5266c extends Migration {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.room.migration.Migration
        public void migrate(SupportSQLiteDatabase database) throws SQLException {
            boolean z9 = database instanceof SQLiteDatabase;
            if (z9) {
                NBSSQLiteInstrumentation.execSQL((SQLiteDatabase) database, "ALTER TABLE ai_message_cache ADD COLUMN robot_id TEXT");
            } else {
                database.execSQL("ALTER TABLE ai_message_cache ADD COLUMN robot_id TEXT");
            }
            if (z9) {
                NBSSQLiteInstrumentation.execSQL((SQLiteDatabase) database, "ALTER TABLE ai_message_cache ADD COLUMN platform TEXT");
            } else {
                database.execSQL("ALTER TABLE ai_message_cache ADD COLUMN platform TEXT");
            }
        }

        public C5266c(int startVersion, int endVersion) {
            super(startVersion, endVersion);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.aicore.persistent.message.db.AiMessageCacheDatabase$d */
    public class C5267d extends Migration {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.room.migration.Migration
        public void migrate(SupportSQLiteDatabase database) throws SQLException {
            boolean z9 = database instanceof SQLiteDatabase;
            if (z9) {
                NBSSQLiteInstrumentation.execSQL((SQLiteDatabase) database, "ALTER TABLE ai_message_cache ADD COLUMN taskName TEXT");
            } else {
                database.execSQL("ALTER TABLE ai_message_cache ADD COLUMN taskName TEXT");
            }
            if (z9) {
                NBSSQLiteInstrumentation.execSQL((SQLiteDatabase) database, "ALTER TABLE ai_message_cache ADD COLUMN taskId TEXT");
            } else {
                database.execSQL("ALTER TABLE ai_message_cache ADD COLUMN taskId TEXT");
            }
        }

        public C5267d(int startVersion, int endVersion) {
            super(startVersion, endVersion);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.aicore.persistent.message.db.AiMessageCacheDatabase$e */
    public class C5268e extends Migration {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.room.migration.Migration
        public void migrate(SupportSQLiteDatabase database) throws SQLException {
            if (database instanceof SQLiteDatabase) {
                NBSSQLiteInstrumentation.execSQL((SQLiteDatabase) database, "ALTER TABLE ai_message_cache ADD COLUMN msg_state INTEGER NOT NULL DEFAULT 1");
            } else {
                database.execSQL("ALTER TABLE ai_message_cache ADD COLUMN msg_state INTEGER NOT NULL DEFAULT 1");
            }
        }

        public C5268e(int startVersion, int endVersion) {
            super(startVersion, endVersion);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.aicore.persistent.message.db.AiMessageCacheDatabase$f */
    public class C5269f extends Migration {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.room.migration.Migration
        public void migrate(SupportSQLiteDatabase database) throws SQLException {
            boolean z9 = database instanceof SQLiteDatabase;
            if (z9) {
                NBSSQLiteInstrumentation.execSQL((SQLiteDatabase) database, "CREATE TABLE IF NOT EXISTS `ai_robot_cache` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `app_id` TEXT, `app_key` TEXT, `robot_id` TEXT, `name` TEXT, `icon` TEXT, `desc` TEXT, `source` TEXT, `sourceConfig` TEXT, `createTime` INTEGER NOT NULL, `updateTime` INTEGER NOT NULL)");
            } else {
                database.execSQL("CREATE TABLE IF NOT EXISTS `ai_robot_cache` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `app_id` TEXT, `app_key` TEXT, `robot_id` TEXT, `name` TEXT, `icon` TEXT, `desc` TEXT, `source` TEXT, `sourceConfig` TEXT, `createTime` INTEGER NOT NULL, `updateTime` INTEGER NOT NULL)");
            }
            if (z9) {
                NBSSQLiteInstrumentation.execSQL((SQLiteDatabase) database, "CREATE UNIQUE INDEX IF NOT EXISTS `index_ai_robot_cache_robot_id_source` ON `ai_robot_cache` (`robot_id`, `source`)");
            } else {
                database.execSQL("CREATE UNIQUE INDEX IF NOT EXISTS `index_ai_robot_cache_robot_id_source` ON `ai_robot_cache` (`robot_id`, `source`)");
            }
        }

        public C5269f(int startVersion, int endVersion) {
            super(startVersion, endVersion);
        }
    }

    /* renamed from: i */
    public abstract InterfaceC7273a mo16101i();

    /* renamed from: j */
    public abstract InterfaceC7275c mo16102j();

    /* renamed from: h */
    public static AiMessageCacheDatabase m16100h(Context context, String puid) {
        if (f15318b == null || !TextUtils.equals(f15319c, puid)) {
            synchronized (AiMessageCacheDatabase.class) {
                try {
                    if (f15318b == null || !TextUtils.equals(f15319c, puid)) {
                        f15318b = m16099g(context.getApplicationContext(), puid);
                        f15319c = puid;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f15318b;
    }

    /* renamed from: g */
    public static AiMessageCacheDatabase m16099g(Context appContext, String puid) {
        boolean zIsEmpty = TextUtils.isEmpty(puid);
        String str = f15317a;
        if (!zIsEmpty) {
            str = f15317a + "_" + puid;
        }
        return (AiMessageCacheDatabase) Room.databaseBuilder(appContext, AiMessageCacheDatabase.class, str).addMigrations(f15320d).addMigrations(f15321e).addMigrations(f15322f).addMigrations(f15323g).addMigrations(f15324h).addMigrations(f15325i).build();
    }
}
