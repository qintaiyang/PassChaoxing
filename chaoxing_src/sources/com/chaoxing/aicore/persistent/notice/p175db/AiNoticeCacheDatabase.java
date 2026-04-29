package com.chaoxing.aicore.persistent.notice.p175db;

import android.content.Context;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;
import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import androidx.room.migration.Migration;
import androidx.sqlite.p003db.SupportSQLiteDatabase;
import com.chaoxing.aicore.persistent.notice.p175db.model.AiNoticeCache;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSSQLiteInstrumentation;
import p383w5.InterfaceC7688a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Database(entities = {AiNoticeCache.class}, exportSchema = false, version = 3)
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public abstract class AiNoticeCacheDatabase extends RoomDatabase {

    /* renamed from: a */
    public static final String f15390a = "ai_notice_cache";

    /* renamed from: b */
    public static volatile AiNoticeCacheDatabase f15391b;

    /* renamed from: c */
    public static volatile String f15392c;

    /* renamed from: d */
    public static final Migration f15393d = new C5307a(1, 2);

    /* renamed from: e */
    public static final Migration f15394e = new C5308b(2, 3);

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.aicore.persistent.notice.db.AiNoticeCacheDatabase$a */
    public class C5307a extends Migration {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.room.migration.Migration
        public void migrate(SupportSQLiteDatabase database) throws SQLException {
            if (database instanceof SQLiteDatabase) {
                NBSSQLiteInstrumentation.execSQL((SQLiteDatabase) database, "ALTER TABLE ai_notice_cache ADD COLUMN  readStatus INTEGER");
            } else {
                database.execSQL("ALTER TABLE ai_notice_cache ADD COLUMN  readStatus INTEGER");
            }
        }

        public C5307a(int startVersion, int endVersion) {
            super(startVersion, endVersion);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.aicore.persistent.notice.db.AiNoticeCacheDatabase$b */
    public class C5308b extends Migration {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.room.migration.Migration
        public void migrate(SupportSQLiteDatabase database) throws SQLException {
            if (database instanceof SQLiteDatabase) {
                NBSSQLiteInstrumentation.execSQL((SQLiteDatabase) database, "ALTER TABLE ai_notice_cache ADD COLUMN  pushMessage INTEGER NOT NULL DEFAULT 0 ");
            } else {
                database.execSQL("ALTER TABLE ai_notice_cache ADD COLUMN  pushMessage INTEGER NOT NULL DEFAULT 0 ");
            }
        }

        public C5308b(int startVersion, int endVersion) {
            super(startVersion, endVersion);
        }
    }

    /* renamed from: i */
    public abstract InterfaceC7688a mo16276i();

    /* renamed from: h */
    public static AiNoticeCacheDatabase m16275h(Context context, String puid) {
        if (f15391b == null || !TextUtils.equals(f15392c, puid)) {
            synchronized (AiNoticeCacheDatabase.class) {
                try {
                    if (f15391b == null || !TextUtils.equals(f15392c, puid)) {
                        f15391b = m16274g(context, puid);
                        f15392c = puid;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f15391b;
    }

    /* renamed from: g */
    public static AiNoticeCacheDatabase m16274g(Context appContext, String puid) {
        boolean zIsEmpty = TextUtils.isEmpty(puid);
        String str = f15390a;
        if (!zIsEmpty) {
            str = f15390a + "_" + puid;
        }
        return (AiNoticeCacheDatabase) Room.databaseBuilder(appContext, AiNoticeCacheDatabase.class, str).addMigrations(f15393d).addMigrations(f15394e).build();
    }
}
