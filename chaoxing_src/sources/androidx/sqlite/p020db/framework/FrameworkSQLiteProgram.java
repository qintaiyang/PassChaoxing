package androidx.sqlite.p020db.framework;

import android.database.sqlite.SQLiteProgram;
import androidx.sqlite.p020db.SupportSQLiteProgram;
import kotlin.jvm.internal.C35645f0;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class FrameworkSQLiteProgram implements SupportSQLiteProgram {

    @NotNull
    private final SQLiteProgram delegate;

    public FrameworkSQLiteProgram(@NotNull SQLiteProgram delegate) {
        C35645f0.m144276p(delegate, "delegate");
        this.delegate = delegate;
    }

    @Override // androidx.sqlite.p020db.SupportSQLiteProgram
    public void bindBlob(int i11, @NotNull byte[] value) {
        C35645f0.m144276p(value, "value");
        this.delegate.bindBlob(i11, value);
    }

    @Override // androidx.sqlite.p020db.SupportSQLiteProgram
    public void bindDouble(int i11, double d11) {
        this.delegate.bindDouble(i11, d11);
    }

    @Override // androidx.sqlite.p020db.SupportSQLiteProgram
    public void bindLong(int i11, long j11) {
        this.delegate.bindLong(i11, j11);
    }

    @Override // androidx.sqlite.p020db.SupportSQLiteProgram
    public void bindNull(int i11) {
        this.delegate.bindNull(i11);
    }

    @Override // androidx.sqlite.p020db.SupportSQLiteProgram
    public void bindString(int i11, @NotNull String value) {
        C35645f0.m144276p(value, "value");
        this.delegate.bindString(i11, value);
    }

    @Override // androidx.sqlite.p020db.SupportSQLiteProgram
    public void clearBindings() {
        this.delegate.clearBindings();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.delegate.close();
    }
}
