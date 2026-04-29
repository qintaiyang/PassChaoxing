package kotlinx.coroutines.flow.internal;

import kotlin.C35487h2;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.InterfaceC35447f;
import kotlin.coroutines.InterfaceC35450i;
import kotlin.coroutines.intrinsics.C35460b;
import kotlin.jvm.internal.C35645f0;
import kotlinx.coroutines.CoroutineContextKt;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.channels.InterfaceC36823q;
import kotlinx.coroutines.flow.InterfaceC36951e;
import kotlinx.coroutines.flow.InterfaceC36952f;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p50.InterfaceC38922g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public abstract class ChannelFlowOperator<S, T> extends ChannelFlow<T> {

    /* renamed from: d */
    @InterfaceC38922g
    @NotNull
    public final InterfaceC36951e<S> f137093d;

    @Nullable
    /* renamed from: r */
    public abstract Object mo152252r(@NotNull InterfaceC36952f<? super T> interfaceC36952f, @NotNull InterfaceC35446e<? super C35487h2> interfaceC35446e);

    /* renamed from: o */
    public static /* synthetic */ <S, T> Object m152249o(ChannelFlowOperator<S, T> channelFlowOperator, InterfaceC36952f<? super T> interfaceC36952f, InterfaceC35446e<? super C35487h2> interfaceC35446e) {
        if (channelFlowOperator.f137085b == -3) {
            InterfaceC35450i context = interfaceC35446e.getContext();
            InterfaceC35450i interfaceC35450iM151011d = CoroutineContextKt.m151011d(context, channelFlowOperator.f137084a);
            if (C35645f0.m144267g(interfaceC35450iM151011d, context)) {
                Object objMo152252r = channelFlowOperator.mo152252r(interfaceC36952f, interfaceC35446e);
                return objMo152252r == C35460b.m143544l() ? objMo152252r : C35487h2.f133515a;
            }
            InterfaceC35447f.b bVar = InterfaceC35447f.f133496v0;
            if (C35645f0.m144267g(interfaceC35450iM151011d.get(bVar), context.get(bVar))) {
                Object objM152251q = channelFlowOperator.m152251q(interfaceC36952f, interfaceC35450iM151011d, interfaceC35446e);
                return objM152251q == C35460b.m143544l() ? objM152251q : C35487h2.f133515a;
            }
        }
        Object objCollect = super.collect(interfaceC36952f, interfaceC35446e);
        return objCollect == C35460b.m143544l() ? objCollect : C35487h2.f133515a;
    }

    /* renamed from: p */
    public static /* synthetic */ <S, T> Object m152250p(ChannelFlowOperator<S, T> channelFlowOperator, InterfaceC36823q<? super T> interfaceC36823q, InterfaceC35446e<? super C35487h2> interfaceC35446e) {
        Object objMo152252r = channelFlowOperator.mo152252r(new C36977m(interfaceC36823q), interfaceC35446e);
        return objMo152252r == C35460b.m143544l() ? objMo152252r : C35487h2.f133515a;
    }

    @Override // kotlinx.coroutines.flow.internal.ChannelFlow
    @NotNull
    public String toString() {
        return this.f137093d + " -> " + super.toString();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ChannelFlowOperator(@NotNull InterfaceC36951e<? extends S> interfaceC36951e, @NotNull InterfaceC35450i interfaceC35450i, int i11, @NotNull BufferOverflow bufferOverflow) {
        super(interfaceC35450i, i11, bufferOverflow);
        this.f137093d = interfaceC36951e;
    }

    @Override // kotlinx.coroutines.flow.internal.ChannelFlow, kotlinx.coroutines.flow.InterfaceC36951e
    @Nullable
    public Object collect(@NotNull InterfaceC36952f<? super T> interfaceC36952f, @NotNull InterfaceC35446e<? super C35487h2> interfaceC35446e) {
        return m152249o(this, interfaceC36952f, interfaceC35446e);
    }

    @Override // kotlinx.coroutines.flow.internal.ChannelFlow
    @Nullable
    /* renamed from: h */
    public Object mo151789h(@NotNull InterfaceC36823q<? super T> interfaceC36823q, @NotNull InterfaceC35446e<? super C35487h2> interfaceC35446e) {
        return m152250p(this, interfaceC36823q, interfaceC35446e);
    }

    /* renamed from: q */
    public final Object m152251q(InterfaceC36952f<? super T> interfaceC36952f, InterfaceC35450i interfaceC35450i, InterfaceC35446e<? super C35487h2> interfaceC35446e) {
        Object objM152277d = C36968d.m152277d(interfaceC35450i, C36968d.m152278e(interfaceC36952f, interfaceC35446e.getContext()), null, new ChannelFlowOperator$collectWithContextUndispatched$2(this, null), interfaceC35446e, 4, null);
        if (objM152277d == C35460b.m143544l()) {
            return objM152277d;
        }
        return C35487h2.f133515a;
    }
}
