package androidx.sqlite.p003db.framework;

import android.database.sqlite.SQLiteProgram;
import androidx.sqlite.p003db.SupportSQLiteProgram;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class FrameworkSQLiteProgram implements SupportSQLiteProgram {

    @NotNull
    private final SQLiteProgram delegate;

    public FrameworkSQLiteProgram(@NotNull SQLiteProgram sQLiteProgram) {
        f0.p(sQLiteProgram, "delegate");
        this.delegate = sQLiteProgram;
    }

    @Override // androidx.sqlite.p003db.SupportSQLiteProgram
    public void bindBlob(int i9, @NotNull byte[] bArr) {
        f0.p(bArr, "value");
        this.delegate.bindBlob(i9, bArr);
    }

    @Override // androidx.sqlite.p003db.SupportSQLiteProgram
    public void bindDouble(int i9, double d10) {
        this.delegate.bindDouble(i9, d10);
    }

    @Override // androidx.sqlite.p003db.SupportSQLiteProgram
    public void bindLong(int i9, long j9) {
        this.delegate.bindLong(i9, j9);
    }

    @Override // androidx.sqlite.p003db.SupportSQLiteProgram
    public void bindNull(int i9) {
        this.delegate.bindNull(i9);
    }

    @Override // androidx.sqlite.p003db.SupportSQLiteProgram
    public void bindString(int i9, @NotNull String str) {
        f0.p(str, "value");
        this.delegate.bindString(i9, str);
    }

    @Override // androidx.sqlite.p003db.SupportSQLiteProgram
    public void clearBindings() {
        this.delegate.clearBindings();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.delegate.close();
    }
}
