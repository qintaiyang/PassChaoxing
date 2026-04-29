package androidx.tracing;

import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@RequiresApi(29)
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
final class TraceApi29Impl {
    public static void setCounter(@NonNull String str, int i11) {
        android.os.Trace.setCounter(str, i11);
    }

    private TraceApi29Impl() {
    }

    public static void beginAsyncSection(@NonNull String str, int i11) {
        android.os.Trace.beginAsyncSection(str, i11);
    }

    public static void endAsyncSection(@NonNull String str, int i11) {
        android.os.Trace.endAsyncSection(str, i11);
    }
}
