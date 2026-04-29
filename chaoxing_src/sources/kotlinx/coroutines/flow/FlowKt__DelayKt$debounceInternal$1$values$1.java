package kotlinx.coroutines.flow;

import h50.InterfaceC33546d;
import kotlin.C35328a1;
import kotlin.C35487h2;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.intrinsics.C35460b;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.channels.InterfaceC36823q;
import kotlinx.coroutines.flow.internal.C36976l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39214p;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC33546d(m135785c = "kotlinx.coroutines.flow.FlowKt__DelayKt$debounceInternal$1$values$1", m135786f = "Delay.kt", m135787i = {}, m135788l = {210}, m135789m = "invokeSuspend", m135790n = {}, m135791s = {})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class FlowKt__DelayKt$debounceInternal$1$values$1 extends SuspendLambda implements InterfaceC39214p<InterfaceC36823q<? super Object>, InterfaceC35446e<? super C35487h2>, Object> {
    final /* synthetic */ InterfaceC36951e<T> $this_debounceInternal;
    private /* synthetic */ Object L$0;
    int label;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlinx.coroutines.flow.FlowKt__DelayKt$debounceInternal$1$values$1$1 */
    public static final class C368791<T> implements InterfaceC36952f {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC36823q<Object> f136923a;

        public C368791(InterfaceC36823q<Object> interfaceC36823q) {
            this.f136923a = interfaceC36823q;
        }

        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        @Override // kotlinx.coroutines.flow.InterfaceC36952f
        @Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object emit(T t11, @NotNull InterfaceC35446e<? super C35487h2> interfaceC35446e) throws Throwable {
            FlowKt__DelayKt$debounceInternal$1$values$1$1$emit$1 flowKt__DelayKt$debounceInternal$1$values$1$1$emit$1;
            if (interfaceC35446e instanceof FlowKt__DelayKt$debounceInternal$1$values$1$1$emit$1) {
                flowKt__DelayKt$debounceInternal$1$values$1$1$emit$1 = (FlowKt__DelayKt$debounceInternal$1$values$1$1$emit$1) interfaceC35446e;
                int i11 = flowKt__DelayKt$debounceInternal$1$values$1$1$emit$1.label;
                if ((i11 & Integer.MIN_VALUE) != 0) {
                    flowKt__DelayKt$debounceInternal$1$values$1$1$emit$1.label = i11 - Integer.MIN_VALUE;
                } else {
                    flowKt__DelayKt$debounceInternal$1$values$1$1$emit$1 = new FlowKt__DelayKt$debounceInternal$1$values$1$1$emit$1(this, interfaceC35446e);
                }
            }
            Object obj = flowKt__DelayKt$debounceInternal$1$values$1$1$emit$1.result;
            Object objM143544l = C35460b.m143544l();
            int i12 = flowKt__DelayKt$debounceInternal$1$values$1$1$emit$1.label;
            if (i12 == 0) {
                C35328a1.m140697n(obj);
                InterfaceC36823q<Object> interfaceC36823q = this.f136923a;
                if (t11 == null) {
                    t11 = (T) C36976l.f137128a;
                }
                flowKt__DelayKt$debounceInternal$1$values$1$1$emit$1.label = 1;
                if (interfaceC36823q.mo151192x(t11, flowKt__DelayKt$debounceInternal$1$values$1$1$emit$1) == objM143544l) {
                    return objM143544l;
                }
            } else {
                if (i12 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C35328a1.m140697n(obj);
            }
            return C35487h2.f133515a;
        }
    }

    @Override // q50.InterfaceC39214p
    public /* bridge */ /* synthetic */ Object invoke(InterfaceC36823q<? super Object> interfaceC36823q, InterfaceC35446e<? super C35487h2> interfaceC35446e) {
        return invoke2((InterfaceC36823q<Object>) interfaceC36823q, interfaceC35446e);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public FlowKt__DelayKt$debounceInternal$1$values$1(InterfaceC36951e<? extends T> interfaceC36951e, InterfaceC35446e<? super FlowKt__DelayKt$debounceInternal$1$values$1> interfaceC35446e) {
        super(2, interfaceC35446e);
        this.$this_debounceInternal = interfaceC36951e;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final InterfaceC35446e<C35487h2> create(@Nullable Object obj, @NotNull InterfaceC35446e<?> interfaceC35446e) {
        FlowKt__DelayKt$debounceInternal$1$values$1 flowKt__DelayKt$debounceInternal$1$values$1 = new FlowKt__DelayKt$debounceInternal$1$values$1(this.$this_debounceInternal, interfaceC35446e);
        flowKt__DelayKt$debounceInternal$1$values$1.L$0 = obj;
        return flowKt__DelayKt$debounceInternal$1$values$1;
    }

    @Nullable
    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(@NotNull InterfaceC36823q<Object> interfaceC36823q, @Nullable InterfaceC35446e<? super C35487h2> interfaceC35446e) {
        return ((FlowKt__DelayKt$debounceInternal$1$values$1) create(interfaceC36823q, interfaceC35446e)).invokeSuspend(C35487h2.f133515a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
        Object objM143544l = C35460b.m143544l();
        int i11 = this.label;
        if (i11 != 0) {
            if (i11 == 1) {
                C35328a1.m140697n(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            C35328a1.m140697n(obj);
            InterfaceC36823q interfaceC36823q = (InterfaceC36823q) this.L$0;
            InterfaceC36951e<T> interfaceC36951e = this.$this_debounceInternal;
            C368791 c368791 = new C368791(interfaceC36823q);
            this.label = 1;
            if (interfaceC36951e.collect(c368791, this) == objM143544l) {
                return objM143544l;
            }
        }
        return C35487h2.f133515a;
    }
}
