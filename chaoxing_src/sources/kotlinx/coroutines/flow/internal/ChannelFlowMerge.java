package kotlinx.coroutines.flow.internal;

import kotlin.C35487h2;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.InterfaceC35450i;
import kotlin.coroutines.intrinsics.C35460b;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.coroutines.InterfaceC36798c2;
import kotlinx.coroutines.InterfaceC37110o0;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.channels.InterfaceC36823q;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ReceiveChannel;
import kotlinx.coroutines.flow.InterfaceC36951e;
import kotlinx.coroutines.sync.SemaphoreKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class ChannelFlowMerge<T> extends ChannelFlow<T> {

    /* renamed from: d */
    @NotNull
    public final InterfaceC36951e<InterfaceC36951e<T>> f137087d;

    /* renamed from: e */
    public final int f137088e;

    public /* synthetic */ ChannelFlowMerge(InterfaceC36951e interfaceC36951e, int i11, InterfaceC35450i interfaceC35450i, int i12, BufferOverflow bufferOverflow, int i13, DefaultConstructorMarker defaultConstructorMarker) {
        this(interfaceC36951e, i11, (i13 & 4) != 0 ? EmptyCoroutineContext.INSTANCE : interfaceC35450i, (i13 & 8) != 0 ? -2 : i12, (i13 & 16) != 0 ? BufferOverflow.SUSPEND : bufferOverflow);
    }

    @Override // kotlinx.coroutines.flow.internal.ChannelFlow
    @NotNull
    /* renamed from: d */
    public String mo152066d() {
        return "concurrency=" + this.f137088e;
    }

    @Override // kotlinx.coroutines.flow.internal.ChannelFlow
    @Nullable
    /* renamed from: h */
    public Object mo151789h(@NotNull InterfaceC36823q<? super T> interfaceC36823q, @NotNull InterfaceC35446e<? super C35487h2> interfaceC35446e) {
        Object objCollect = this.f137087d.collect(new ChannelFlowMerge$collectTo$2((InterfaceC36798c2) interfaceC35446e.getContext().get(InterfaceC36798c2.f136715y0), SemaphoreKt.m153134b(this.f137088e, 0, 2, null), interfaceC36823q, new C36977m(interfaceC36823q)), interfaceC35446e);
        return objCollect == C35460b.m143544l() ? objCollect : C35487h2.f133515a;
    }

    @Override // kotlinx.coroutines.flow.internal.ChannelFlow
    @NotNull
    /* renamed from: i */
    public ChannelFlow<T> mo151790i(@NotNull InterfaceC35450i interfaceC35450i, int i11, @NotNull BufferOverflow bufferOverflow) {
        return new ChannelFlowMerge(this.f137087d, this.f137088e, interfaceC35450i, i11, bufferOverflow);
    }

    @Override // kotlinx.coroutines.flow.internal.ChannelFlow
    @NotNull
    /* renamed from: m */
    public ReceiveChannel<T> mo152068m(@NotNull InterfaceC37110o0 interfaceC37110o0) {
        return ProduceKt.m151452e(interfaceC37110o0, this.f137084a, this.f137085b, m152245k());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ChannelFlowMerge(@NotNull InterfaceC36951e<? extends InterfaceC36951e<? extends T>> interfaceC36951e, int i11, @NotNull InterfaceC35450i interfaceC35450i, int i12, @NotNull BufferOverflow bufferOverflow) {
        super(interfaceC35450i, i12, bufferOverflow);
        this.f137087d = interfaceC36951e;
        this.f137088e = i11;
    }
}
