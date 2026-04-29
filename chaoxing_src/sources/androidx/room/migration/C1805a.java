package androidx.room.migration;

import androidx.room.driver.SupportSQLiteConnection;
import androidx.sqlite.SQLiteConnection;
import androidx.sqlite.p003db.SupportSQLiteDatabase;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: androidx.room.migration.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final /* synthetic */ class C1805a {
    /* renamed from: a */
    public static void m1179a(AutoMigrationSpec autoMigrationSpec, @NotNull SQLiteConnection sQLiteConnection) {
        f0.p(sQLiteConnection, "connection");
        if (sQLiteConnection instanceof SupportSQLiteConnection) {
            autoMigrationSpec.onPostMigrate(((SupportSQLiteConnection) sQLiteConnection).getDb());
        }
    }

    /* renamed from: b */
    public static void m1180b(AutoMigrationSpec autoMigrationSpec, @NotNull SupportSQLiteDatabase supportSQLiteDatabase) {
        f0.p(supportSQLiteDatabase, "db");
    }
}
