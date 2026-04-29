package kotlinx.coroutines.flow;

import com.huawei.hms.push.constant.RemoteMessageConst;
import h50.InterfaceC33546d;
import kotlin.C35328a1;
import kotlin.C35487h2;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.intrinsics.C35460b;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.InterfaceC37110o0;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ReceiveChannel;
import kotlinx.coroutines.flow.internal.C36976l;
import kotlinx.coroutines.selects.SelectImplementation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39215q;

/* JADX INFO: Add missing generic type declarations: [T] */
/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nDelay.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Delay.kt\nkotlinx/coroutines/flow/FlowKt__DelayKt$sample$2\n+ 2 Select.kt\nkotlinx/coroutines/selects/SelectKt\n*L\n1#1,415:1\n55#2,8:416\n*S KotlinDebug\n*F\n+ 1 Delay.kt\nkotlinx/coroutines/flow/FlowKt__DelayKt$sample$2\n*L\n284#1:416,8\n*E\n"})
@InterfaceC33546d(m135785c = "kotlinx.coroutines.flow.FlowKt__DelayKt$sample$2", m135786f = "Delay.kt", m135787i = {0, 0, 0, 0}, m135788l = {423}, m135789m = "invokeSuspend", m135790n = {"downstream", "values", "lastValue", RemoteMessageConst.Notification.TICKER}, m135791s = {"L$0", "L$1", "L$2", "L$3"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class FlowKt__DelayKt$sample$2<T> extends SuspendLambda implements InterfaceC39215q<InterfaceC37110o0, InterfaceC36952f<? super T>, InterfaceC35446e<? super C35487h2>, Object> {
    final /* synthetic */ long $periodMillis;
    final /* synthetic */ InterfaceC36951e<T> $this_sample;
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    Object L$2;
    Object L$3;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public FlowKt__DelayKt$sample$2(long j11, InterfaceC36951e<? extends T> interfaceC36951e, InterfaceC35446e<? super FlowKt__DelayKt$sample$2> interfaceC35446e) {
        super(3, interfaceC35446e);
        this.$periodMillis = j11;
        this.$this_sample = interfaceC36951e;
    }

    @Override // q50.InterfaceC39215q
    @Nullable
    public final Object invoke(@NotNull InterfaceC37110o0 interfaceC37110o0, @NotNull InterfaceC36952f<? super T> interfaceC36952f, @Nullable InterfaceC35446e<? super C35487h2> interfaceC35446e) {
        FlowKt__DelayKt$sample$2 flowKt__DelayKt$sample$2 = new FlowKt__DelayKt$sample$2(this.$periodMillis, this.$this_sample, interfaceC35446e);
        flowKt__DelayKt$sample$2.L$0 = interfaceC37110o0;
        flowKt__DelayKt$sample$2.L$1 = interfaceC36952f;
        return flowKt__DelayKt$sample$2.invokeSuspend(C35487h2.f133515a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
        InterfaceC36952f interfaceC36952f;
        ReceiveChannel receiveChannel;
        ReceiveChannel receiveChannelM151837g;
        Ref.ObjectRef objectRef;
        Object objM143544l = C35460b.m143544l();
        int i11 = this.label;
        if (i11 != 0) {
            if (i11 == 1) {
                receiveChannelM151837g = (ReceiveChannel) this.L$3;
                objectRef = (Ref.ObjectRef) this.L$2;
                receiveChannel = (ReceiveChannel) this.L$1;
                interfaceC36952f = (InterfaceC36952f) this.L$0;
                C35328a1.m140697n(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            C35328a1.m140697n(obj);
            InterfaceC37110o0 interfaceC37110o0 = (InterfaceC37110o0) this.L$0;
            InterfaceC36952f interfaceC36952f2 = (InterfaceC36952f) this.L$1;
            ReceiveChannel receiveChannelM151455h = ProduceKt.m151455h(interfaceC37110o0, null, -1, new FlowKt__DelayKt$sample$2$values$1(this.$this_sample, null), 1, null);
            Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
            interfaceC36952f = interfaceC36952f2;
            receiveChannel = receiveChannelM151455h;
            receiveChannelM151837g = FlowKt__DelayKt.m151837g(interfaceC37110o0, this.$periodMillis, 0L, 2, null);
            objectRef = objectRef2;
        }
        while (objectRef.element != C36976l.f137130c) {
            SelectImplementation selectImplementation = new SelectImplementation(getContext());
            selectImplementation.mo153040b(receiveChannel.mo151289f(), new FlowKt__DelayKt$sample$2$1$1(objectRef, receiveChannelM151837g, null));
            selectImplementation.mo153040b(receiveChannelM151837g.mo151314t(), new FlowKt__DelayKt$sample$2$1$2(objectRef, interfaceC36952f, null));
            this.L$0 = interfaceC36952f;
            this.L$1 = receiveChannel;
            this.L$2 = objectRef;
            this.L$3 = receiveChannelM151837g;
            this.label = 1;
            if (selectImplementation.mo153050y(this) == objM143544l) {
                return objM143544l;
            }
        }
        return C35487h2.f133515a;
    }
}
