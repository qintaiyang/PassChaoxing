package androidx.test.platform.tracing;

import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.test.annotation.ExperimentalTestApi;
import java.io.Closeable;
import p1029vw.InterfaceC40828o;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@ExperimentalTestApi
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public interface Tracer {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @ExperimentalTestApi
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public interface Span extends Closeable {
        @NonNull
        @InterfaceC40828o
        Span beginChildSpan(@NonNull String name);

        @Override // java.io.Closeable, java.lang.AutoCloseable
        void close();
    }

    @NonNull
    @InterfaceC40828o
    Span beginSpan(@NonNull String name);
}
