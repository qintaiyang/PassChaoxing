package kotlinx.coroutines.flow;

import h50.InterfaceC33546d;
import kotlin.C35328a1;
import kotlin.C35487h2;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.intrinsics.C35460b;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.flow.internal.C36976l;
import kotlinx.coroutines.internal.C37063p0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nDelay.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Delay.kt\nkotlinx/coroutines/flow/FlowKt__DelayKt$debounceInternal$1$3$1\n+ 2 Symbol.kt\nkotlinx/coroutines/internal/Symbol\n*L\n1#1,415:1\n18#2:416\n*S KotlinDebug\n*F\n+ 1 Delay.kt\nkotlinx/coroutines/flow/FlowKt__DelayKt$debounceInternal$1$3$1\n*L\n232#1:416\n*E\n"})
@InterfaceC33546d(m135785c = "kotlinx.coroutines.flow.FlowKt__DelayKt$debounceInternal$1$3$1", m135786f = "Delay.kt", m135787i = {}, m135788l = {232}, m135789m = "invokeSuspend", m135790n = {}, m135791s = {})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class FlowKt__DelayKt$debounceInternal$1$3$1 extends SuspendLambda implements InterfaceC39210l<InterfaceC35446e<? super C35487h2>, Object> {
    final /* synthetic */ InterfaceC36952f<T> $downstream;
    final /* synthetic */ Ref.ObjectRef<Object> $lastValue;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public FlowKt__DelayKt$debounceInternal$1$3$1(InterfaceC36952f<? super T> interfaceC36952f, Ref.ObjectRef<Object> objectRef, InterfaceC35446e<? super FlowKt__DelayKt$debounceInternal$1$3$1> interfaceC35446e) {
        super(1, interfaceC35446e);
        this.$downstream = interfaceC36952f;
        this.$lastValue = objectRef;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final InterfaceC35446e<C35487h2> create(@NotNull InterfaceC35446e<?> interfaceC35446e) {
        return new FlowKt__DelayKt$debounceInternal$1$3$1(this.$downstream, this.$lastValue, interfaceC35446e);
    }

    @Override // q50.InterfaceC39210l
    @Nullable
    public final Object invoke(@Nullable InterfaceC35446e<? super C35487h2> interfaceC35446e) {
        return ((FlowKt__DelayKt$debounceInternal$1$3$1) create(interfaceC35446e)).invokeSuspend(C35487h2.f133515a);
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
            InterfaceC36952f<T> interfaceC36952f = this.$downstream;
            C37063p0 c37063p0 = C36976l.f137128a;
            Object obj2 = this.$lastValue.element;
            if (obj2 == c37063p0) {
                obj2 = null;
            }
            this.label = 1;
            if (interfaceC36952f.emit(obj2, this) == objM143544l) {
                return objM143544l;
            }
        }
        this.$lastValue.element = null;
        return C35487h2.f133515a;
    }
}
