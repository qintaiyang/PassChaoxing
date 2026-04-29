package androidx.sqlite.p020db;

import java.io.Closeable;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public interface SupportSQLiteProgram extends Closeable {
    void bindBlob(int i11, @NotNull byte[] bArr);

    void bindDouble(int i11, double d11);

    void bindLong(int i11, long j11);

    void bindNull(int i11);

    void bindString(int i11, @NotNull String str);

    void clearBindings();
}
