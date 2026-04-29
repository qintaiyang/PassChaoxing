package okio;

import java.io.IOException;
import kotlin.DeprecationLevel;
import kotlin.InterfaceC35700o;
import kotlin.InterfaceC36765z0;
import kotlin.jvm.internal.C35645f0;
import org.jetbrains.annotations.NotNull;
import p50.InterfaceC38925j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: okio.v */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public abstract class AbstractC38244v implements InterfaceC38198g1 {

    @NotNull
    private final InterfaceC38198g1 delegate;

    public AbstractC38244v(@NotNull InterfaceC38198g1 delegate) {
        C35645f0.m144276p(delegate, "delegate");
        this.delegate = delegate;
    }

    @InterfaceC38925j(name = "-deprecated_delegate")
    @InterfaceC35700o(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @InterfaceC36765z0(expression = "delegate", imports = {}))
    @NotNull
    /* renamed from: -deprecated_delegate, reason: not valid java name */
    public final InterfaceC38198g1 m170663deprecated_delegate() {
        return this.delegate;
    }

    @Override // okio.InterfaceC38198g1, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.delegate.close();
    }

    @InterfaceC38925j(name = "delegate")
    @NotNull
    public final InterfaceC38198g1 delegate() {
        return this.delegate;
    }

    @Override // okio.InterfaceC38198g1
    public long read(@NotNull C38223l sink, long j11) throws IOException {
        C35645f0.m144276p(sink, "sink");
        return this.delegate.read(sink, j11);
    }

    @Override // okio.InterfaceC38198g1
    @NotNull
    public C38204i1 timeout() {
        return this.delegate.timeout();
    }

    @NotNull
    public String toString() {
        return getClass().getSimpleName() + '(' + this.delegate + ')';
    }
}
