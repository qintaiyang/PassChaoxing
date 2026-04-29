package kotlinx.coroutines.flow;

import androidx.concurrent.futures.C0995a;
import h50.C33548f;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.C35487h2;
import kotlin.Result;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.intrinsics.C35460b;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlinx.coroutines.C37114p;
import kotlinx.coroutines.flow.internal.AbstractC36967c;
import kotlinx.coroutines.flow.internal.C36966b;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p50.InterfaceC38939x;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nStateFlow.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowSlot\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n*L\n1#1,428:1\n1#2:429\n314#3,11:430\n*S KotlinDebug\n*F\n+ 1 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowSlot\n*L\n298#1:430,11\n*E\n"})
/* renamed from: kotlinx.coroutines.flow.w */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C36993w extends AbstractC36967c<StateFlowImpl<?>> {

    /* renamed from: a */
    @NotNull
    public static final AtomicReferenceFieldUpdater f137152a = AtomicReferenceFieldUpdater.newUpdater(C36993w.class, Object.class, "_state");

    @InterfaceC38939x
    @Nullable
    private volatile Object _state;

    @Override // kotlinx.coroutines.flow.internal.AbstractC36967c
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean mo152272a(@NotNull StateFlowImpl<?> stateFlowImpl) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f137152a;
        if (atomicReferenceFieldUpdater.get(this) != null) {
            return false;
        }
        atomicReferenceFieldUpdater.set(this, C36992v.f137150a);
        return true;
    }

    @Nullable
    /* renamed from: e */
    public final Object m152308e(@NotNull InterfaceC35446e<? super C35487h2> interfaceC35446e) {
        C37114p c37114p = new C37114p(IntrinsicsKt__IntrinsicsJvmKt.m143537e(interfaceC35446e), 1);
        c37114p.initCancellability();
        if (!C0995a.m1537a(f137152a, this, C36992v.f137150a, c37114p)) {
            Result.C35324a c35324a = Result.Companion;
            c37114p.resumeWith(Result.m170506constructorimpl(C35487h2.f133515a));
        }
        Object result = c37114p.getResult();
        if (result == C35460b.m143544l()) {
            C33548f.m135800c(interfaceC35446e);
        }
        return result == C35460b.m143544l() ? result : C35487h2.f133515a;
    }

    @Override // kotlinx.coroutines.flow.internal.AbstractC36967c
    @NotNull
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public InterfaceC35446e<C35487h2>[] mo152273b(@NotNull StateFlowImpl<?> stateFlowImpl) {
        f137152a.set(this, null);
        return C36966b.f137122a;
    }

    /* renamed from: h */
    public final void m152311h() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f137152a;
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj == null || obj == C36992v.f137151b) {
                return;
            }
            if (obj == C36992v.f137150a) {
                if (C0995a.m1537a(f137152a, this, obj, C36992v.f137151b)) {
                    return;
                }
            } else if (C0995a.m1537a(f137152a, this, obj, C36992v.f137150a)) {
                Result.C35324a c35324a = Result.Companion;
                ((C37114p) obj).resumeWith(Result.m170506constructorimpl(C35487h2.f133515a));
                return;
            }
        }
    }

    /* renamed from: i */
    public final boolean m152312i() {
        Object andSet = f137152a.getAndSet(this, C36992v.f137150a);
        C35645f0.m144273m(andSet);
        return andSet == C36992v.f137151b;
    }

    /* renamed from: g */
    public final void m152310g(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, InterfaceC39210l<Object, C35487h2> interfaceC39210l, Object obj) {
        while (true) {
            interfaceC39210l.invoke(atomicReferenceFieldUpdater.get(obj));
        }
    }
}
