package kotlinx.coroutines.flow;

import kotlin.C35328a1;
import kotlin.C35487h2;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.intrinsics.C35460b;
import kotlin.jvm.internal.C35639c0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlinx.coroutines.flow.internal.AbortFlowException;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39214p;

/* JADX INFO: Add missing generic type declarations: [T] */
/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nLimit.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Limit.kt\nkotlinx/coroutines/flow/FlowKt__LimitKt$collectWhile$collector$1\n*L\n1#1,141:1\n*E\n"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class FlowKt__LimitKt$collectWhile$collector$1<T> implements InterfaceC36952f<T> {

    /* renamed from: a */
    public final /* synthetic */ InterfaceC39214p<T, InterfaceC35446e<? super Boolean>, Object> f136959a;

    @Nullable
    /* renamed from: a */
    public Object m151873a(T t11, @NotNull InterfaceC35446e<? super C35487h2> interfaceC35446e) {
        C35639c0.m144234e(4);
        new FlowKt__LimitKt$collectWhile$collector$1$emit$1(this, interfaceC35446e);
        C35639c0.m144234e(5);
        if (((Boolean) this.f136959a.invoke(t11, interfaceC35446e)).booleanValue()) {
            return C35487h2.f133515a;
        }
        throw new AbortFlowException(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public FlowKt__LimitKt$collectWhile$collector$1(InterfaceC39214p<? super T, ? super InterfaceC35446e<? super Boolean>, ? extends Object> interfaceC39214p) {
        this.f136959a = interfaceC39214p;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.InterfaceC36952f
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object emit(T t11, @NotNull InterfaceC35446e<? super C35487h2> interfaceC35446e) throws Throwable {
        FlowKt__LimitKt$collectWhile$collector$1$emit$1 flowKt__LimitKt$collectWhile$collector$1$emit$1;
        FlowKt__LimitKt$collectWhile$collector$1<T> flowKt__LimitKt$collectWhile$collector$1;
        if (interfaceC35446e instanceof FlowKt__LimitKt$collectWhile$collector$1$emit$1) {
            flowKt__LimitKt$collectWhile$collector$1$emit$1 = (FlowKt__LimitKt$collectWhile$collector$1$emit$1) interfaceC35446e;
            int i11 = flowKt__LimitKt$collectWhile$collector$1$emit$1.label;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                flowKt__LimitKt$collectWhile$collector$1$emit$1.label = i11 - Integer.MIN_VALUE;
            } else {
                flowKt__LimitKt$collectWhile$collector$1$emit$1 = new FlowKt__LimitKt$collectWhile$collector$1$emit$1(this, interfaceC35446e);
            }
        }
        Object objInvoke = flowKt__LimitKt$collectWhile$collector$1$emit$1.result;
        Object objM143544l = C35460b.m143544l();
        int i12 = flowKt__LimitKt$collectWhile$collector$1$emit$1.label;
        if (i12 == 0) {
            C35328a1.m140697n(objInvoke);
            InterfaceC39214p<T, InterfaceC35446e<? super Boolean>, Object> interfaceC39214p = this.f136959a;
            flowKt__LimitKt$collectWhile$collector$1$emit$1.L$0 = this;
            flowKt__LimitKt$collectWhile$collector$1$emit$1.label = 1;
            objInvoke = interfaceC39214p.invoke(t11, flowKt__LimitKt$collectWhile$collector$1$emit$1);
            if (objInvoke == objM143544l) {
                return objM143544l;
            }
            flowKt__LimitKt$collectWhile$collector$1 = this;
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            flowKt__LimitKt$collectWhile$collector$1 = (FlowKt__LimitKt$collectWhile$collector$1) flowKt__LimitKt$collectWhile$collector$1$emit$1.L$0;
            C35328a1.m140697n(objInvoke);
        }
        if (((Boolean) objInvoke).booleanValue()) {
            return C35487h2.f133515a;
        }
        throw new AbortFlowException(flowKt__LimitKt$collectWhile$collector$1);
    }
}
