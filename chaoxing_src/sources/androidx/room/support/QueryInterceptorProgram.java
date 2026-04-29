package androidx.room.support;

import androidx.sqlite.p020db.SupportSQLiteProgram;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.C35645f0;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class QueryInterceptorProgram implements SupportSQLiteProgram {

    @NotNull
    private final List<Object> bindArgsCache = new ArrayList();

    @Override // androidx.sqlite.p020db.SupportSQLiteProgram
    public void bindNull(int i11) {
        saveArgsToCache(i11, null);
    }

    private final void saveArgsToCache(int i11, Object obj) {
        int size;
        int i12 = i11 - 1;
        if (i12 >= this.bindArgsCache.size() && (size = this.bindArgsCache.size()) <= i12) {
            while (true) {
                this.bindArgsCache.add(null);
                if (size == i12) {
                    break;
                } else {
                    size++;
                }
            }
        }
        this.bindArgsCache.set(i12, obj);
    }

    @Override // androidx.sqlite.p020db.SupportSQLiteProgram
    public void bindBlob(int i11, @NotNull byte[] value) {
        C35645f0.m144276p(value, "value");
        saveArgsToCache(i11, value);
    }

    @Override // androidx.sqlite.p020db.SupportSQLiteProgram
    public void bindString(int i11, @NotNull String value) {
        C35645f0.m144276p(value, "value");
        saveArgsToCache(i11, value);
    }

    @Override // androidx.sqlite.p020db.SupportSQLiteProgram
    public void clearBindings() {
        this.bindArgsCache.clear();
    }

    @NotNull
    public final List<Object> getBindArgsCache$room_runtime_release() {
        return this.bindArgsCache;
    }

    @Override // androidx.sqlite.p020db.SupportSQLiteProgram
    public void bindDouble(int i11, double d11) {
        saveArgsToCache(i11, Double.valueOf(d11));
    }

    @Override // androidx.sqlite.p020db.SupportSQLiteProgram
    public void bindLong(int i11, long j11) {
        saveArgsToCache(i11, Long.valueOf(j11));
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }
}
