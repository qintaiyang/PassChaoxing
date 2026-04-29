package com.chaoxing.aicore.persistent.notice.p208db;

import android.content.Context;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;
import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import androidx.room.migration.Migration;
import androidx.sqlite.p020db.SupportSQLiteDatabase;
import com.chaoxing.aicore.persistent.notice.p208db.model.AiNoticeCache;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSSQLiteInstrumentation;
import p1039w5.InterfaceC41129a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Database(entities = {AiNoticeCache.class}, exportSchema = false, version = 3)
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public abstract class AiNoticeCacheDatabase extends RoomDatabase {

    /* renamed from: a */
    public static final String f17117a = "ai_notice_cache";

    /* renamed from: b */
    public static volatile AiNoticeCacheDatabase f17118b;

    /* renamed from: c */
    public static volatile String f17119c;

    /* renamed from: d */
    public static final Migration f17120d = new C5833a(1, 2);

    /* renamed from: e */
    public static final Migration f17121e = new C5834b(2, 3);

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.aicore.persistent.notice.db.AiNoticeCacheDatabase$a */
    public class C5833a extends Migration {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.room.migration.Migration
        public void migrate(SupportSQLiteDatabase database) throws SQLException {
            if (database instanceof SQLiteDatabase) {
                NBSSQLiteInstrumentation.execSQL((SQLiteDatabase) database, "ALTER TABLE ai_notice_cache ADD COLUMN  readStatus INTEGER");
            } else {
                database.execSQL("ALTER TABLE ai_notice_cache ADD COLUMN  readStatus INTEGER");
            }
        }

        public C5833a(int startVersion, int endVersion) {
            super(startVersion, endVersion);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.aicore.persistent.notice.db.AiNoticeCacheDatabase$b */
    public class C5834b extends Migration {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.room.migration.Migration
        public void migrate(SupportSQLiteDatabase database) throws SQLException {
            if (database instanceof SQLiteDatabase) {
                NBSSQLiteInstrumentation.execSQL((SQLiteDatabase) database, "ALTER TABLE ai_notice_cache ADD COLUMN  pushMessage INTEGER NOT NULL DEFAULT 0 ");
            } else {
                database.execSQL("ALTER TABLE ai_notice_cache ADD COLUMN  pushMessage INTEGER NOT NULL DEFAULT 0 ");
            }
        }

        public C5834b(int startVersion, int endVersion) {
            super(startVersion, endVersion);
        }
    }

    /* renamed from: i */
    public abstract InterfaceC41129a mo19536i();

    /* renamed from: h */
    public static AiNoticeCacheDatabase m19535h(Context context, String puid) {
        if (f17118b == null || !TextUtils.equals(f17119c, puid)) {
            synchronized (AiNoticeCacheDatabase.class) {
                try {
                    if (f17118b == null || !TextUtils.equals(f17119c, puid)) {
                        f17118b = m19534g(context, puid);
                        f17119c = puid;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f17118b;
    }

    /* renamed from: g */
    public static AiNoticeCacheDatabase m19534g(Context appContext, String puid) {
        boolean zIsEmpty = TextUtils.isEmpty(puid);
        String str = f17117a;
        if (!zIsEmpty) {
            str = f17117a + "_" + puid;
        }
        return (AiNoticeCacheDatabase) Room.databaseBuilder(appContext, AiNoticeCacheDatabase.class, str).addMigrations(f17120d).addMigrations(f17121e).build();
    }
}
