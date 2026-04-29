package kotlinx.coroutines.flow.internal;

import kotlin.jvm.internal.InterfaceC35673t0;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.InterfaceC36991u;
import kotlinx.coroutines.flow.SharedFlowImpl;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nAbstractSharedFlow.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AbstractSharedFlow.kt\nkotlinx/coroutines/flow/internal/SubscriptionCountStateFlow\n+ 2 Synchronized.common.kt\nkotlinx/coroutines/internal/Synchronized_commonKt\n+ 3 Synchronized.kt\nkotlinx/coroutines/internal/SynchronizedKt\n*L\n1#1,132:1\n28#2,4:133\n28#2,4:138\n20#3:137\n20#3:142\n*S KotlinDebug\n*F\n+ 1 AbstractSharedFlow.kt\nkotlinx/coroutines/flow/internal/SubscriptionCountStateFlow\n*L\n126#1:133,4\n128#1:138,4\n126#1:137\n128#1:142\n*E\n"})
/* renamed from: kotlinx.coroutines.flow.internal.o */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C36979o extends SharedFlowImpl<Integer> implements InterfaceC36991u<Integer> {
    @Override // kotlinx.coroutines.flow.InterfaceC36991u
    @NotNull
    /* renamed from: c0, reason: merged with bridge method [inline-methods] */
    public Integer getValue() {
        Integer numValueOf;
        synchronized (this) {
            numValueOf = Integer.valueOf(m152038O().intValue());
        }
        return numValueOf;
    }

    /* renamed from: d0 */
    public final boolean m152283d0(int i11) {
        boolean zMo152054e;
        synchronized (this) {
            zMo152054e = mo152054e(Integer.valueOf(m152038O().intValue() + i11));
        }
        return zMo152054e;
    }

    public C36979o(int i11) {
        super(1, Integer.MAX_VALUE, BufferOverflow.DROP_OLDEST);
        mo152054e(Integer.valueOf(i11));
    }
}
