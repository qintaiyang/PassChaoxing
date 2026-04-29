package kotlinx.coroutines.flow;

import h50.C33543a;
import kotlin.C35487h2;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.intrinsics.C35460b;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.C35639c0;
import kotlin.jvm.internal.InterfaceC35673t0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39215q;

/* JADX INFO: Add missing generic type declarations: [T] */
/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nCollect.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Collect.kt\nkotlinx/coroutines/flow/FlowKt__CollectKt$collectIndexed$2\n+ 2 FlowExceptions.common.kt\nkotlinx/coroutines/flow/internal/FlowExceptions_commonKt\n*L\n1#1,118:1\n32#2,4:119\n*S KotlinDebug\n*F\n+ 1 Collect.kt\nkotlinx/coroutines/flow/FlowKt__CollectKt$collectIndexed$2\n*L\n62#1:119,4\n*E\n"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class FlowKt__CollectKt$collectIndexed$2<T> implements InterfaceC36952f<T> {

    /* renamed from: a */
    public int f136917a;

    /* renamed from: b */
    public final /* synthetic */ InterfaceC39215q<Integer, T, InterfaceC35446e<? super C35487h2>, Object> f136918b;

    @Nullable
    /* renamed from: a */
    public Object m151823a(T t11, @NotNull final InterfaceC35446e<? super C35487h2> interfaceC35446e) {
        C35639c0.m144234e(4);
        new ContinuationImpl(interfaceC35446e) { // from class: kotlinx.coroutines.flow.FlowKt__CollectKt$collectIndexed$2$emit$1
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
        InterfaceC39215q<Integer, T, InterfaceC35446e<? super C35487h2>, Object> interfaceC39215q = this.f136918b;
        int i11 = this.f136917a;
        this.f136917a = i11 + 1;
        if (i11 < 0) {
            throw new ArithmeticException("Index overflow has happened");
        }
        interfaceC39215q.invoke(Integer.valueOf(i11), t11, interfaceC35446e);
        return C35487h2.f133515a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public FlowKt__CollectKt$collectIndexed$2(InterfaceC39215q<? super Integer, ? super T, ? super InterfaceC35446e<? super C35487h2>, ? extends Object> interfaceC39215q) {
        this.f136918b = interfaceC39215q;
    }

    @Override // kotlinx.coroutines.flow.InterfaceC36952f
    @Nullable
    public Object emit(T t11, @NotNull InterfaceC35446e<? super C35487h2> interfaceC35446e) {
        InterfaceC39215q<Integer, T, InterfaceC35446e<? super C35487h2>, Object> interfaceC39215q = this.f136918b;
        int i11 = this.f136917a;
        this.f136917a = i11 + 1;
        if (i11 < 0) {
            throw new ArithmeticException("Index overflow has happened");
        }
        Object objInvoke = interfaceC39215q.invoke(C33543a.m135782f(i11), t11, interfaceC35446e);
        return objInvoke == C35460b.m143544l() ? objInvoke : C35487h2.f133515a;
    }
}
