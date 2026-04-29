package kotlinx.coroutines.flow.internal;

import kotlin.C35487h2;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.InterfaceC35450i;
import kotlin.coroutines.intrinsics.C35460b;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.InterfaceC36951e;
import kotlinx.coroutines.flow.InterfaceC36952f;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlinx.coroutines.flow.internal.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C36969e<T> extends ChannelFlowOperator<T, T> {
    public /* synthetic */ C36969e(InterfaceC36951e interfaceC36951e, InterfaceC35450i interfaceC35450i, int i11, BufferOverflow bufferOverflow, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(interfaceC36951e, (i12 & 2) != 0 ? EmptyCoroutineContext.INSTANCE : interfaceC35450i, (i12 & 4) != 0 ? -3 : i11, (i12 & 8) != 0 ? BufferOverflow.SUSPEND : bufferOverflow);
    }

    @Override // kotlinx.coroutines.flow.internal.ChannelFlow
    @NotNull
    /* renamed from: i */
    public ChannelFlow<T> mo151790i(@NotNull InterfaceC35450i interfaceC35450i, int i11, @NotNull BufferOverflow bufferOverflow) {
        return new C36969e(this.f137093d, interfaceC35450i, i11, bufferOverflow);
    }

    @Override // kotlinx.coroutines.flow.internal.ChannelFlow
    @NotNull
    /* renamed from: j */
    public InterfaceC36951e<T> mo152067j() {
        return (InterfaceC36951e<T>) this.f137093d;
    }

    @Override // kotlinx.coroutines.flow.internal.ChannelFlowOperator
    @Nullable
    /* renamed from: r */
    public Object mo152252r(@NotNull InterfaceC36952f<? super T> interfaceC36952f, @NotNull InterfaceC35446e<? super C35487h2> interfaceC35446e) {
        Object objCollect = this.f137093d.collect(interfaceC36952f, interfaceC35446e);
        return objCollect == C35460b.m143544l() ? objCollect : C35487h2.f133515a;
    }

    public C36969e(@NotNull InterfaceC36951e<? extends T> interfaceC36951e, @NotNull InterfaceC35450i interfaceC35450i, int i11, @NotNull BufferOverflow bufferOverflow) {
        super(interfaceC36951e, interfaceC35450i, i11, bufferOverflow);
    }
}
