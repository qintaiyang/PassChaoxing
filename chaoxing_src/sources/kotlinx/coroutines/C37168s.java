package kotlinx.coroutines;

import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.coroutines.InterfaceC35446e;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p50.InterfaceC38939x;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlinx.coroutines.s */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C37168s extends C36796c0 {

    /* renamed from: c */
    @NotNull
    public static final AtomicIntegerFieldUpdater f137420c = AtomicIntegerFieldUpdater.newUpdater(C37168s.class, "_resumed");

    @InterfaceC38939x
    private volatile int _resumed;

    public C37168s(@NotNull InterfaceC35446e<?> interfaceC35446e, @Nullable Throwable th2, boolean z11) {
        if (th2 == null) {
            th2 = new CancellationException("Continuation " + interfaceC35446e + " was cancelled normally");
        }
        super(th2, z11);
        this._resumed = 0;
    }

    /* renamed from: c */
    public final boolean m152934c() {
        return f137420c.compareAndSet(this, 0, 1);
    }
}
