package androidx.sqlite.driver;

import android.database.sqlite.SQLiteDatabase;
import androidx.annotation.RestrictTo;
import androidx.sqlite.SQLite;
import androidx.sqlite.SQLiteConnection;
import androidx.sqlite.SQLiteStatement;
import kotlin.KotlinNothingValueException;
import kotlin.jvm.internal.C35645f0;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class AndroidSQLiteConnection implements SQLiteConnection {

    /* renamed from: db */
    @NotNull
    private final SQLiteDatabase f1826db;

    public AndroidSQLiteConnection(@NotNull SQLiteDatabase db2) {
        C35645f0.m144276p(db2, "db");
        this.f1826db = db2;
    }

    @Override // androidx.sqlite.SQLiteConnection, java.lang.AutoCloseable
    public void close() {
        this.f1826db.close();
    }

    @NotNull
    public final SQLiteDatabase getDb() {
        return this.f1826db;
    }

    @Override // androidx.sqlite.SQLiteConnection
    @NotNull
    public SQLiteStatement prepare(@NotNull String sql) {
        C35645f0.m144276p(sql, "sql");
        if (this.f1826db.isOpen()) {
            return AndroidSQLiteStatement.Companion.create(this.f1826db, sql);
        }
        SQLite.throwSQLiteException(21, "connection is closed");
        throw new KotlinNothingValueException();
    }
}
