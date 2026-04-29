package kotlinx.coroutines;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import p50.InterfaceC38922g;
import p50.InterfaceC38939x;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlinx.coroutines.c0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C36796c0 {

    /* renamed from: b */
    @NotNull
    public static final AtomicIntegerFieldUpdater f136712b = AtomicIntegerFieldUpdater.newUpdater(C36796c0.class, "_handled");

    @InterfaceC38939x
    private volatile int _handled;

    /* renamed from: a */
    @InterfaceC38922g
    @NotNull
    public final Throwable f136713a;

    public C36796c0(@NotNull Throwable th2, boolean z11) {
        this.f136713a = th2;
        this._handled = z11 ? 1 : 0;
    }

    /* renamed from: a */
    public final boolean m151159a() {
        return f136712b.get(this) != 0;
    }

    /* renamed from: b */
    public final boolean m151160b() {
        return f136712b.compareAndSet(this, 0, 1);
    }

    @NotNull
    public String toString() {
        return C37125r0.m152748a(this) + '[' + this.f136713a + ']';
    }

    public /* synthetic */ C36796c0(Throwable th2, boolean z11, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(th2, (i11 & 2) != 0 ? false : z11);
    }
}
