package androidx.core.os;

import android.os.Trace;
import kotlin.InterfaceC35700o;
import kotlin.InterfaceC36765z0;
import kotlin.jvm.internal.C35639c0;
import org.jetbrains.annotations.NotNull;
import q50.InterfaceC39199a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class TraceKt {
    @InterfaceC35700o(message = "Use androidx.tracing.Trace instead", replaceWith = @InterfaceC36765z0(expression = "trace(sectionName, block)", imports = {"androidx.tracing.trace"}))
    public static final <T> T trace(@NotNull String str, @NotNull InterfaceC39199a<? extends T> interfaceC39199a) {
        Trace.beginSection(str);
        try {
            return interfaceC39199a.invoke();
        } finally {
            C35639c0.m144233d(1);
            Trace.endSection();
            C35639c0.m144232c(1);
        }
    }
}
