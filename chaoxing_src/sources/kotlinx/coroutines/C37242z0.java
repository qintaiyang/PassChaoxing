package kotlinx.coroutines;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.C35487h2;
import kotlin.InterfaceC36762y0;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.InterfaceC35450i;
import kotlin.coroutines.intrinsics.C35460b;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlinx.coroutines.internal.C37055l0;
import kotlinx.coroutines.internal.C37056m;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p50.InterfaceC38922g;
import p50.InterfaceC38939x;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC36762y0
/* renamed from: kotlinx.coroutines.z0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C37242z0<T> extends C37055l0<T> {

    /* renamed from: a */
    @NotNull
    public static final AtomicIntegerFieldUpdater f137574a = AtomicIntegerFieldUpdater.newUpdater(C37242z0.class, "_decision");

    @InterfaceC38922g
    @InterfaceC38939x
    private volatile int _decision;

    @NotNull
    /* renamed from: l0 */
    public static final AtomicIntegerFieldUpdater m153195l0() {
        return f137574a;
    }

    /* renamed from: n0 */
    public final boolean m153198n0() {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f137574a;
        do {
            int i11 = atomicIntegerFieldUpdater.get(this);
            if (i11 != 0) {
                if (i11 == 1) {
                    return false;
                }
                throw new IllegalStateException("Already resumed");
            }
        } while (!f137574a.compareAndSet(this, 0, 2));
        return true;
    }

    /* renamed from: o0 */
    public final boolean m153199o0() {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f137574a;
        do {
            int i11 = atomicIntegerFieldUpdater.get(this);
            if (i11 != 0) {
                if (i11 == 2) {
                    return false;
                }
                throw new IllegalStateException("Already suspended");
            }
        } while (!f137574a.compareAndSet(this, 0, 1));
        return true;
    }

    public C37242z0(@NotNull InterfaceC35450i interfaceC35450i, @NotNull InterfaceC35446e<? super T> interfaceC35446e) {
        super(interfaceC35450i, interfaceC35446e);
    }

    /* renamed from: m0 */
    private final void m153196m0(AtomicIntegerFieldUpdater atomicIntegerFieldUpdater, InterfaceC39210l<? super Integer, C35487h2> interfaceC39210l, Object obj) {
        while (true) {
            interfaceC39210l.invoke(Integer.valueOf(atomicIntegerFieldUpdater.get(obj)));
        }
    }

    @Override // kotlinx.coroutines.internal.C37055l0, kotlinx.coroutines.JobSupport
    public void afterCompletion(@Nullable Object obj) {
        afterResume(obj);
    }

    @Override // kotlinx.coroutines.internal.C37055l0, kotlinx.coroutines.AbstractC36777a
    public void afterResume(@Nullable Object obj) {
        if (m153198n0()) {
            return;
        }
        C37056m.m152501e(IntrinsicsKt__IntrinsicsJvmKt.m143537e(this.uCont), C37018h0.m152351a(obj, this.uCont), null, 2, null);
    }

    @Nullable
    /* renamed from: k0 */
    public final Object m153197k0() {
        if (m153199o0()) {
            return C35460b.m143544l();
        }
        Object objM152661h = C37087j2.m152661h(getState$kotlinx_coroutines_core());
        if (!(objM152661h instanceof C36796c0)) {
            return objM152661h;
        }
        throw ((C36796c0) objM152661h).f136713a;
    }
}
