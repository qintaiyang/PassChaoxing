package kotlinx.coroutines.flow;

import h50.InterfaceC33546d;
import java.util.concurrent.CancellationException;
import kotlin.C35328a1;
import kotlin.C35487h2;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.intrinsics.C35460b;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.channels.C36816j;
import kotlinx.coroutines.channels.ReceiveChannel;
import kotlinx.coroutines.flow.internal.C36976l;
import kotlinx.coroutines.flow.internal.ChildCancelledException;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39214p;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nDelay.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Delay.kt\nkotlinx/coroutines/flow/FlowKt__DelayKt$sample$2$1$1\n+ 2 Channel.kt\nkotlinx/coroutines/channels/ChannelKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,415:1\n514#2,6:416\n530#2,4:422\n534#2:427\n1#3:426\n*S KotlinDebug\n*F\n+ 1 Delay.kt\nkotlinx/coroutines/flow/FlowKt__DelayKt$sample$2$1$1\n*L\n287#1:416,6\n288#1:422,4\n288#1:427\n*E\n"})
@InterfaceC33546d(m135785c = "kotlinx.coroutines.flow.FlowKt__DelayKt$sample$2$1$1", m135786f = "Delay.kt", m135787i = {}, m135788l = {}, m135789m = "invokeSuspend", m135790n = {}, m135791s = {})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class FlowKt__DelayKt$sample$2$1$1 extends SuspendLambda implements InterfaceC39214p<C36816j<? extends Object>, InterfaceC35446e<? super C35487h2>, Object> {
    final /* synthetic */ Ref.ObjectRef<Object> $lastValue;
    final /* synthetic */ ReceiveChannel<C35487h2> $ticker;
    /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlowKt__DelayKt$sample$2$1$1(Ref.ObjectRef<Object> objectRef, ReceiveChannel<C35487h2> receiveChannel, InterfaceC35446e<? super FlowKt__DelayKt$sample$2$1$1> interfaceC35446e) {
        super(2, interfaceC35446e);
        this.$lastValue = objectRef;
        this.$ticker = receiveChannel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final InterfaceC35446e<C35487h2> create(@Nullable Object obj, @NotNull InterfaceC35446e<?> interfaceC35446e) {
        FlowKt__DelayKt$sample$2$1$1 flowKt__DelayKt$sample$2$1$1 = new FlowKt__DelayKt$sample$2$1$1(this.$lastValue, this.$ticker, interfaceC35446e);
        flowKt__DelayKt$sample$2$1$1.L$0 = obj;
        return flowKt__DelayKt$sample$2$1$1;
    }

    @Override // q50.InterfaceC39214p
    public /* bridge */ /* synthetic */ Object invoke(C36816j<? extends Object> c36816j, InterfaceC35446e<? super C35487h2> interfaceC35446e) {
        return m170522invokeWpGqRn0(c36816j.m151516o(), interfaceC35446e);
    }

    @Nullable
    /* renamed from: invoke-WpGqRn0, reason: not valid java name */
    public final Object m170522invokeWpGqRn0(@NotNull Object obj, @Nullable InterfaceC35446e<? super C35487h2> interfaceC35446e) {
        return ((FlowKt__DelayKt$sample$2$1$1) create(C36816j.m151503b(obj), interfaceC35446e)).invokeSuspend(C35487h2.f133515a);
    }

    /* JADX WARN: Type inference failed for: r4v4, types: [T, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v8, types: [T, kotlinx.coroutines.internal.p0] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
        C35460b.m143544l();
        if (this.label == 0) {
            C35328a1.m140697n(obj);
            ?? M151516o = ((C36816j) this.L$0).m151516o();
            Ref.ObjectRef<Object> objectRef = this.$lastValue;
            boolean z11 = M151516o instanceof C36816j.c;
            if (!z11) {
                objectRef.element = M151516o;
            }
            ReceiveChannel<C35487h2> receiveChannel = this.$ticker;
            if (z11) {
                Throwable thM151507f = C36816j.m151507f(M151516o);
                if (thM151507f == null) {
                    receiveChannel.cancel((CancellationException) new ChildCancelledException());
                    objectRef.element = C36976l.f137130c;
                } else {
                    throw thM151507f;
                }
            }
            return C35487h2.f133515a;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
