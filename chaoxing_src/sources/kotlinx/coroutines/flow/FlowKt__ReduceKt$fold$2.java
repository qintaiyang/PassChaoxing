package kotlinx.coroutines.flow;

import kotlin.C35328a1;
import kotlin.C35487h2;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.intrinsics.C35460b;
import kotlin.jvm.internal.C35639c0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.jvm.internal.Ref;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39215q;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nReduce.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Reduce.kt\nkotlinx/coroutines/flow/FlowKt__ReduceKt$fold$2\n*L\n1#1,172:1\n*E\n"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class FlowKt__ReduceKt$fold$2<T> implements InterfaceC36952f {

    /* renamed from: a */
    public final /* synthetic */ Ref.ObjectRef<R> f136990a;

    /* renamed from: b */
    public final /* synthetic */ InterfaceC39215q<R, T, InterfaceC35446e<? super R>, Object> f136991b;

    @Nullable
    /* renamed from: a */
    public final Object m151937a(T t11, @NotNull InterfaceC35446e<? super C35487h2> interfaceC35446e) {
        C35639c0.m144234e(4);
        new FlowKt__ReduceKt$fold$2$emit$1(this, interfaceC35446e);
        C35639c0.m144234e(5);
        Ref.ObjectRef<R> objectRef = this.f136990a;
        objectRef.element = (T) this.f136991b.invoke(objectRef.element, t11, interfaceC35446e);
        return C35487h2.f133515a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public FlowKt__ReduceKt$fold$2(Ref.ObjectRef<R> objectRef, InterfaceC39215q<? super R, ? super T, ? super InterfaceC35446e<? super R>, ? extends Object> interfaceC39215q) {
        this.f136990a = objectRef;
        this.f136991b = interfaceC39215q;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.InterfaceC36952f
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object emit(T t11, @NotNull InterfaceC35446e<? super C35487h2> interfaceC35446e) throws Throwable {
        FlowKt__ReduceKt$fold$2$emit$1 flowKt__ReduceKt$fold$2$emit$1;
        Ref.ObjectRef objectRef;
        if (interfaceC35446e instanceof FlowKt__ReduceKt$fold$2$emit$1) {
            flowKt__ReduceKt$fold$2$emit$1 = (FlowKt__ReduceKt$fold$2$emit$1) interfaceC35446e;
            int i11 = flowKt__ReduceKt$fold$2$emit$1.label;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                flowKt__ReduceKt$fold$2$emit$1.label = i11 - Integer.MIN_VALUE;
            } else {
                flowKt__ReduceKt$fold$2$emit$1 = new FlowKt__ReduceKt$fold$2$emit$1(this, interfaceC35446e);
            }
        }
        T t12 = (T) flowKt__ReduceKt$fold$2$emit$1.result;
        Object objM143544l = C35460b.m143544l();
        int i12 = flowKt__ReduceKt$fold$2$emit$1.label;
        if (i12 == 0) {
            C35328a1.m140697n(t12);
            Ref.ObjectRef objectRef2 = this.f136990a;
            InterfaceC39215q<R, T, InterfaceC35446e<? super R>, Object> interfaceC39215q = this.f136991b;
            T t13 = objectRef2.element;
            flowKt__ReduceKt$fold$2$emit$1.L$0 = objectRef2;
            flowKt__ReduceKt$fold$2$emit$1.label = 1;
            Object objInvoke = interfaceC39215q.invoke(t13, t11, flowKt__ReduceKt$fold$2$emit$1);
            if (objInvoke == objM143544l) {
                return objM143544l;
            }
            t12 = (T) objInvoke;
            objectRef = objectRef2;
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            objectRef = (Ref.ObjectRef) flowKt__ReduceKt$fold$2$emit$1.L$0;
            C35328a1.m140697n(t12);
        }
        objectRef.element = t12;
        return C35487h2.f133515a;
    }
}
