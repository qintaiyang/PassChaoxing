package kotlinx.coroutines.flow;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.C35487h2;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.InterfaceC35450i;
import kotlin.coroutines.intrinsics.C35460b;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlinx.coroutines.InterfaceC37110o0;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.channels.InterfaceC36823q;
import kotlinx.coroutines.channels.ReceiveChannel;
import kotlinx.coroutines.flow.internal.C36977m;
import kotlinx.coroutines.flow.internal.ChannelFlow;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p50.InterfaceC38939x;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nChannels.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Channels.kt\nkotlinx/coroutines/flow/ChannelAsFlow\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,176:1\n1#2:177\n*E\n"})
/* renamed from: kotlinx.coroutines.flow.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C36948b<T> extends ChannelFlow<T> {

    /* renamed from: f */
    @NotNull
    public static final AtomicIntegerFieldUpdater f137078f = AtomicIntegerFieldUpdater.newUpdater(C36948b.class, "consumed");

    @InterfaceC38939x
    private volatile int consumed;

    /* renamed from: d */
    @NotNull
    public final ReceiveChannel<T> f137079d;

    /* renamed from: e */
    public final boolean f137080e;

    public /* synthetic */ C36948b(ReceiveChannel receiveChannel, boolean z11, InterfaceC35450i interfaceC35450i, int i11, BufferOverflow bufferOverflow, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(receiveChannel, z11, (i12 & 4) != 0 ? EmptyCoroutineContext.INSTANCE : interfaceC35450i, (i12 & 8) != 0 ? -3 : i11, (i12 & 16) != 0 ? BufferOverflow.SUSPEND : bufferOverflow);
    }

    @Override // kotlinx.coroutines.flow.internal.ChannelFlow, kotlinx.coroutines.flow.InterfaceC36951e
    @Nullable
    public Object collect(@NotNull InterfaceC36952f<? super T> interfaceC36952f, @NotNull InterfaceC35446e<? super C35487h2> interfaceC35446e) throws Throwable {
        if (this.f137085b != -3) {
            Object objCollect = super.collect(interfaceC36952f, interfaceC35446e);
            return objCollect == C35460b.m143544l() ? objCollect : C35487h2.f133515a;
        }
        m152069n();
        Object objM151811e = FlowKt__ChannelsKt.m151811e(interfaceC36952f, this.f137079d, this.f137080e, interfaceC35446e);
        return objM151811e == C35460b.m143544l() ? objM151811e : C35487h2.f133515a;
    }

    @Override // kotlinx.coroutines.flow.internal.ChannelFlow
    @NotNull
    /* renamed from: d */
    public String mo152066d() {
        return "channel=" + this.f137079d;
    }

    @Override // kotlinx.coroutines.flow.internal.ChannelFlow
    @Nullable
    /* renamed from: h */
    public Object mo151789h(@NotNull InterfaceC36823q<? super T> interfaceC36823q, @NotNull InterfaceC35446e<? super C35487h2> interfaceC35446e) throws Throwable {
        Object objM151811e = FlowKt__ChannelsKt.m151811e(new C36977m(interfaceC36823q), this.f137079d, this.f137080e, interfaceC35446e);
        return objM151811e == C35460b.m143544l() ? objM151811e : C35487h2.f133515a;
    }

    @Override // kotlinx.coroutines.flow.internal.ChannelFlow
    @NotNull
    /* renamed from: i */
    public ChannelFlow<T> mo151790i(@NotNull InterfaceC35450i interfaceC35450i, int i11, @NotNull BufferOverflow bufferOverflow) {
        return new C36948b(this.f137079d, this.f137080e, interfaceC35450i, i11, bufferOverflow);
    }

    @Override // kotlinx.coroutines.flow.internal.ChannelFlow
    @NotNull
    /* renamed from: j */
    public InterfaceC36951e<T> mo152067j() {
        return new C36948b(this.f137079d, this.f137080e, null, 0, null, 28, null);
    }

    /* renamed from: n */
    public final void m152069n() {
        if (this.f137080e && f137078f.getAndSet(this, 1) != 0) {
            throw new IllegalStateException("ReceiveChannel.consumeAsFlow can be collected just once");
        }
    }

    @Override // kotlinx.coroutines.flow.internal.ChannelFlow
    @NotNull
    /* renamed from: m */
    public ReceiveChannel<T> mo152068m(@NotNull InterfaceC37110o0 interfaceC37110o0) {
        m152069n();
        if (this.f137085b == -3) {
            return this.f137079d;
        }
        return super.mo152068m(interfaceC37110o0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C36948b(@NotNull ReceiveChannel<? extends T> receiveChannel, boolean z11, @NotNull InterfaceC35450i interfaceC35450i, int i11, @NotNull BufferOverflow bufferOverflow) {
        super(interfaceC35450i, i11, bufferOverflow);
        this.f137079d = receiveChannel;
        this.f137080e = z11;
        this.consumed = 0;
    }
}
