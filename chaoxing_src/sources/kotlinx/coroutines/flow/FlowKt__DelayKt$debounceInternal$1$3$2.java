package kotlinx.coroutines.flow;

import com.chaoxing.mobile.group.p230ui.OneKeyOperationActivity;
import h50.InterfaceC33546d;
import kotlin.C35328a1;
import kotlin.C35487h2;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.intrinsics.C35460b;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.channels.C36816j;
import kotlinx.coroutines.flow.internal.C36976l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39214p;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nDelay.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Delay.kt\nkotlinx/coroutines/flow/FlowKt__DelayKt$debounceInternal$1$3$2\n+ 2 Channel.kt\nkotlinx/coroutines/channels/ChannelKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Symbol.kt\nkotlinx/coroutines/internal/Symbol\n*L\n1#1,415:1\n514#2,6:416\n530#2,4:422\n534#2:428\n1#3:426\n18#4:427\n*S KotlinDebug\n*F\n+ 1 Delay.kt\nkotlinx/coroutines/flow/FlowKt__DelayKt$debounceInternal$1$3$2\n*L\n238#1:416,6\n239#1:422,4\n239#1:428\n242#1:427\n*E\n"})
@InterfaceC33546d(m135785c = "kotlinx.coroutines.flow.FlowKt__DelayKt$debounceInternal$1$3$2", m135786f = "Delay.kt", m135787i = {0}, m135788l = {OneKeyOperationActivity.f53343q}, m135789m = "invokeSuspend", m135790n = {"$this$onFailure_u2dWpGqRn0$iv"}, m135791s = {"L$0"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class FlowKt__DelayKt$debounceInternal$1$3$2 extends SuspendLambda implements InterfaceC39214p<C36816j<? extends Object>, InterfaceC35446e<? super C35487h2>, Object> {
    final /* synthetic */ InterfaceC36952f<T> $downstream;
    final /* synthetic */ Ref.ObjectRef<Object> $lastValue;
    /* synthetic */ Object L$0;
    Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public FlowKt__DelayKt$debounceInternal$1$3$2(Ref.ObjectRef<Object> objectRef, InterfaceC36952f<? super T> interfaceC36952f, InterfaceC35446e<? super FlowKt__DelayKt$debounceInternal$1$3$2> interfaceC35446e) {
        super(2, interfaceC35446e);
        this.$lastValue = objectRef;
        this.$downstream = interfaceC36952f;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final InterfaceC35446e<C35487h2> create(@Nullable Object obj, @NotNull InterfaceC35446e<?> interfaceC35446e) {
        FlowKt__DelayKt$debounceInternal$1$3$2 flowKt__DelayKt$debounceInternal$1$3$2 = new FlowKt__DelayKt$debounceInternal$1$3$2(this.$lastValue, this.$downstream, interfaceC35446e);
        flowKt__DelayKt$debounceInternal$1$3$2.L$0 = obj;
        return flowKt__DelayKt$debounceInternal$1$3$2;
    }

    @Override // q50.InterfaceC39214p
    public /* bridge */ /* synthetic */ Object invoke(C36816j<? extends Object> c36816j, InterfaceC35446e<? super C35487h2> interfaceC35446e) {
        return m170521invokeWpGqRn0(c36816j.m151516o(), interfaceC35446e);
    }

    @Nullable
    /* renamed from: invoke-WpGqRn0, reason: not valid java name */
    public final Object m170521invokeWpGqRn0(@NotNull Object obj, @Nullable InterfaceC35446e<? super C35487h2> interfaceC35446e) {
        return ((FlowKt__DelayKt$debounceInternal$1$3$2) create(C36816j.m151503b(obj), interfaceC35446e)).invokeSuspend(C35487h2.f133515a);
    }

    /* JADX WARN: Type inference failed for: r7v3, types: [T, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v6, types: [T, kotlinx.coroutines.internal.p0] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
        Ref.ObjectRef<Object> objectRef;
        Ref.ObjectRef<Object> objectRef2;
        Object objM143544l = C35460b.m143544l();
        int i11 = this.label;
        if (i11 != 0) {
            if (i11 == 1) {
                objectRef2 = (Ref.ObjectRef) this.L$1;
                C35328a1.m140697n(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            C35328a1.m140697n(obj);
            ?? M151516o = ((C36816j) this.L$0).m151516o();
            objectRef = this.$lastValue;
            boolean z11 = M151516o instanceof C36816j.c;
            if (!z11) {
                objectRef.element = M151516o;
            }
            InterfaceC36952f<T> interfaceC36952f = this.$downstream;
            if (z11) {
                Throwable thM151507f = C36816j.m151507f(M151516o);
                if (thM151507f == null) {
                    Object obj2 = objectRef.element;
                    if (obj2 != null) {
                        if (obj2 == C36976l.f137128a) {
                            obj2 = null;
                        }
                        this.L$0 = M151516o;
                        this.L$1 = objectRef;
                        this.label = 1;
                        if (interfaceC36952f.emit(obj2, this) == objM143544l) {
                            return objM143544l;
                        }
                        objectRef2 = objectRef;
                    }
                    objectRef.element = C36976l.f137130c;
                } else {
                    throw thM151507f;
                }
            }
            return C35487h2.f133515a;
        }
        objectRef = objectRef2;
        objectRef.element = C36976l.f137130c;
        return C35487h2.f133515a;
    }
}
