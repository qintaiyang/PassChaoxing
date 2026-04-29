package kotlinx.coroutines.flow.internal;

import java.util.Iterator;
import kotlin.C35487h2;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.InterfaceC35450i;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlinx.coroutines.C37084j;
import kotlinx.coroutines.InterfaceC37110o0;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.channels.InterfaceC36823q;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ReceiveChannel;
import kotlinx.coroutines.flow.InterfaceC36951e;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nMerge.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Merge.kt\nkotlinx/coroutines/flow/internal/ChannelLimitedFlowMerge\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,100:1\n1855#2,2:101\n*S KotlinDebug\n*F\n+ 1 Merge.kt\nkotlinx/coroutines/flow/internal/ChannelLimitedFlowMerge\n*L\n95#1:101,2\n*E\n"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class ChannelLimitedFlowMerge<T> extends ChannelFlow<T> {

    /* renamed from: d */
    @NotNull
    public final Iterable<InterfaceC36951e<T>> f137099d;

    public /* synthetic */ ChannelLimitedFlowMerge(Iterable iterable, InterfaceC35450i interfaceC35450i, int i11, BufferOverflow bufferOverflow, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(iterable, (i12 & 2) != 0 ? EmptyCoroutineContext.INSTANCE : interfaceC35450i, (i12 & 4) != 0 ? -2 : i11, (i12 & 8) != 0 ? BufferOverflow.SUSPEND : bufferOverflow);
    }

    @Override // kotlinx.coroutines.flow.internal.ChannelFlow
    @Nullable
    /* renamed from: h */
    public Object mo151789h(@NotNull InterfaceC36823q<? super T> interfaceC36823q, @NotNull InterfaceC35446e<? super C35487h2> interfaceC35446e) {
        C36977m c36977m = new C36977m(interfaceC36823q);
        Iterator<InterfaceC36951e<T>> it = this.f137099d.iterator();
        while (it.hasNext()) {
            C37084j.m152652f(interfaceC36823q, null, null, new ChannelLimitedFlowMerge$collectTo$2$1(it.next(), c36977m, null), 3, null);
        }
        return C35487h2.f133515a;
    }

    @Override // kotlinx.coroutines.flow.internal.ChannelFlow
    @NotNull
    /* renamed from: i */
    public ChannelFlow<T> mo151790i(@NotNull InterfaceC35450i interfaceC35450i, int i11, @NotNull BufferOverflow bufferOverflow) {
        return new ChannelLimitedFlowMerge(this.f137099d, interfaceC35450i, i11, bufferOverflow);
    }

    @Override // kotlinx.coroutines.flow.internal.ChannelFlow
    @NotNull
    /* renamed from: m */
    public ReceiveChannel<T> mo152068m(@NotNull InterfaceC37110o0 interfaceC37110o0) {
        return ProduceKt.m151452e(interfaceC37110o0, this.f137084a, this.f137085b, m152245k());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ChannelLimitedFlowMerge(@NotNull Iterable<? extends InterfaceC36951e<? extends T>> iterable, @NotNull InterfaceC35450i interfaceC35450i, int i11, @NotNull BufferOverflow bufferOverflow) {
        super(interfaceC35450i, i11, bufferOverflow);
        this.f137099d = iterable;
    }
}
