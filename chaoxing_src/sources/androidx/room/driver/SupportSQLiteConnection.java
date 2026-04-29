package androidx.room.driver;

import androidx.annotation.RestrictTo;
import androidx.sqlite.SQLiteConnection;
import androidx.sqlite.p020db.SupportSQLiteDatabase;
import java.io.IOException;
import kotlin.jvm.internal.C35645f0;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class SupportSQLiteConnection implements SQLiteConnection {

    /* renamed from: db */
    @NotNull
    private final SupportSQLiteDatabase f1768db;

    public SupportSQLiteConnection(@NotNull SupportSQLiteDatabase db2) {
        C35645f0.m144276p(db2, "db");
        this.f1768db = db2;
    }

    @Override // androidx.sqlite.SQLiteConnection, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f1768db.close();
    }

    @NotNull
    public final SupportSQLiteDatabase getDb() {
        return this.f1768db;
    }

    @Override // androidx.sqlite.SQLiteConnection
    @NotNull
    public SupportSQLiteStatement prepare(@NotNull String sql) {
        C35645f0.m144276p(sql, "sql");
        return SupportSQLiteStatement.Companion.create(this.f1768db, sql);
    }
}
