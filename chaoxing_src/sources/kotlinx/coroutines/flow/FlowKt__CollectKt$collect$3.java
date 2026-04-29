package kotlinx.coroutines.flow;

import kotlin.C35487h2;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.intrinsics.C35460b;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.C35639c0;
import kotlin.jvm.internal.InterfaceC35673t0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39214p;

/* JADX INFO: Add missing generic type declarations: [T] */
/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nCollect.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Collect.kt\nkotlinx/coroutines/flow/FlowKt__CollectKt$collect$3\n*L\n1#1,118:1\n*E\n"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class FlowKt__CollectKt$collect$3<T> implements InterfaceC36952f<T> {

    /* renamed from: a */
    public final /* synthetic */ InterfaceC39214p<T, InterfaceC35446e<? super C35487h2>, Object> f136916a;

    @Nullable
    /* renamed from: a */
    public Object m151822a(T t11, @NotNull final InterfaceC35446e<? super C35487h2> interfaceC35446e) {
        C35639c0.m144234e(4);
        new ContinuationImpl(interfaceC35446e) { // from class: kotlinx.coroutines.flow.FlowKt__CollectKt$collect$3$emit$1
            int label;
            /* synthetic */ Object result;

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) {
                this.result = obj;
                this.label |= Integer.MIN_VALUE;
                return this.this$0.emit(null, this);
            }
        };
        C35639c0.m144234e(5);
        this.f136916a.invoke(t11, interfaceC35446e);
        return C35487h2.f133515a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public FlowKt__CollectKt$collect$3(InterfaceC39214p<? super T, ? super InterfaceC35446e<? super C35487h2>, ? extends Object> interfaceC39214p) {
        this.f136916a = interfaceC39214p;
    }

    @Override // kotlinx.coroutines.flow.InterfaceC36952f
    @Nullable
    public Object emit(T t11, @NotNull InterfaceC35446e<? super C35487h2> interfaceC35446e) {
        Object objInvoke = this.f136916a.invoke(t11, interfaceC35446e);
        return objInvoke == C35460b.m143544l() ? objInvoke : C35487h2.f133515a;
    }
}
