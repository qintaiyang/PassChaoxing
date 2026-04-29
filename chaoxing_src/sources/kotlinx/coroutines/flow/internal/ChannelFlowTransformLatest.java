package kotlinx.coroutines.flow.internal;

import kotlin.C35487h2;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.InterfaceC35450i;
import kotlin.coroutines.intrinsics.C35460b;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlinx.coroutines.C37115p0;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.InterfaceC36951e;
import kotlinx.coroutines.flow.InterfaceC36952f;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39215q;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nMerge.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Merge.kt\nkotlinx/coroutines/flow/internal/ChannelFlowTransformLatest\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,100:1\n1#2:101\n*E\n"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class ChannelFlowTransformLatest<T, R> extends ChannelFlowOperator<T, R> {

    /* renamed from: e */
    @NotNull
    public final InterfaceC39215q<InterfaceC36952f<? super R>, T, InterfaceC35446e<? super C35487h2>, Object> f137094e;

    public /* synthetic */ ChannelFlowTransformLatest(InterfaceC39215q interfaceC39215q, InterfaceC36951e interfaceC36951e, InterfaceC35450i interfaceC35450i, int i11, BufferOverflow bufferOverflow, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(interfaceC39215q, interfaceC36951e, (i12 & 4) != 0 ? EmptyCoroutineContext.INSTANCE : interfaceC35450i, (i12 & 8) != 0 ? -2 : i11, (i12 & 16) != 0 ? BufferOverflow.SUSPEND : bufferOverflow);
    }

    @Override // kotlinx.coroutines.flow.internal.ChannelFlow
    @NotNull
    /* renamed from: i */
    public ChannelFlow<R> mo151790i(@NotNull InterfaceC35450i interfaceC35450i, int i11, @NotNull BufferOverflow bufferOverflow) {
        return new ChannelFlowTransformLatest(this.f137094e, this.f137093d, interfaceC35450i, i11, bufferOverflow);
    }

    @Override // kotlinx.coroutines.flow.internal.ChannelFlowOperator
    @Nullable
    /* renamed from: r */
    public Object mo152252r(@NotNull InterfaceC36952f<? super R> interfaceC36952f, @NotNull InterfaceC35446e<? super C35487h2> interfaceC35446e) {
        Object objM152719g = C37115p0.m152719g(new ChannelFlowTransformLatest$flowCollect$3(this, interfaceC36952f, null), interfaceC35446e);
        return objM152719g == C35460b.m143544l() ? objM152719g : C35487h2.f133515a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ChannelFlowTransformLatest(@NotNull InterfaceC39215q<? super InterfaceC36952f<? super R>, ? super T, ? super InterfaceC35446e<? super C35487h2>, ? extends Object> interfaceC39215q, @NotNull InterfaceC36951e<? extends T> interfaceC36951e, @NotNull InterfaceC35450i interfaceC35450i, int i11, @NotNull BufferOverflow bufferOverflow) {
        super(interfaceC36951e, interfaceC35450i, i11, bufferOverflow);
        this.f137094e = interfaceC39215q;
    }
}
