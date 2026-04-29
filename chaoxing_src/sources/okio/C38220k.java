package okio;

import java.io.EOFException;
import kotlin.jvm.internal.C35645f0;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: okio.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C38220k implements InterfaceC38192e1 {
    @Override // okio.InterfaceC38192e1
    @NotNull
    public C38204i1 timeout() {
        return C38204i1.NONE;
    }

    @Override // okio.InterfaceC38192e1
    public void write(@NotNull C38223l source, long j11) throws EOFException {
        C35645f0.m144276p(source, "source");
        source.skip(j11);
    }

    @Override // okio.InterfaceC38192e1, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    @Override // okio.InterfaceC38192e1, java.io.Flushable
    public void flush() {
    }
}
