package androidx.room.migration;

import androidx.room.driver.SupportSQLiteConnection;
import androidx.sqlite.SQLiteConnection;
import androidx.sqlite.p020db.SupportSQLiteDatabase;
import kotlin.jvm.internal.C35645f0;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: androidx.room.migration.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final /* synthetic */ class C2001a {
    /* renamed from: a */
    public static void m2115a(AutoMigrationSpec autoMigrationSpec, @NotNull SQLiteConnection connection) {
        C35645f0.m144276p(connection, "connection");
        if (connection instanceof SupportSQLiteConnection) {
            autoMigrationSpec.onPostMigrate(((SupportSQLiteConnection) connection).getDb());
        }
    }

    /* renamed from: b */
    public static void m2116b(AutoMigrationSpec autoMigrationSpec, @NotNull SupportSQLiteDatabase db2) {
        C35645f0.m144276p(db2, "db");
    }
}
