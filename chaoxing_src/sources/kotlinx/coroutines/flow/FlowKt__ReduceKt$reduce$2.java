package kotlinx.coroutines.flow;

import kotlin.C35328a1;
import kotlin.C35487h2;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.intrinsics.C35460b;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.flow.internal.C36976l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39215q;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class FlowKt__ReduceKt$reduce$2<T> implements InterfaceC36952f {

    /* renamed from: a */
    public final /* synthetic */ Ref.ObjectRef<Object> f136992a;

    /* renamed from: b */
    public final /* synthetic */ InterfaceC39215q<S, T, InterfaceC35446e<? super S>, Object> f136993b;

    /* JADX WARN: Multi-variable type inference failed */
    public FlowKt__ReduceKt$reduce$2(Ref.ObjectRef<Object> objectRef, InterfaceC39215q<? super S, ? super T, ? super InterfaceC35446e<? super S>, ? extends Object> interfaceC39215q) {
        this.f136992a = objectRef;
        this.f136993b = interfaceC39215q;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.InterfaceC36952f
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object emit(T t11, @NotNull InterfaceC35446e<? super C35487h2> interfaceC35446e) throws Throwable {
        FlowKt__ReduceKt$reduce$2$emit$1 flowKt__ReduceKt$reduce$2$emit$1;
        Ref.ObjectRef<Object> objectRef;
        T t12;
        Ref.ObjectRef<Object> objectRef2;
        if (interfaceC35446e instanceof FlowKt__ReduceKt$reduce$2$emit$1) {
            flowKt__ReduceKt$reduce$2$emit$1 = (FlowKt__ReduceKt$reduce$2$emit$1) interfaceC35446e;
            int i11 = flowKt__ReduceKt$reduce$2$emit$1.label;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                flowKt__ReduceKt$reduce$2$emit$1.label = i11 - Integer.MIN_VALUE;
            } else {
                flowKt__ReduceKt$reduce$2$emit$1 = new FlowKt__ReduceKt$reduce$2$emit$1(this, interfaceC35446e);
            }
        }
        Object obj = flowKt__ReduceKt$reduce$2$emit$1.result;
        Object objM143544l = C35460b.m143544l();
        int i12 = flowKt__ReduceKt$reduce$2$emit$1.label;
        if (i12 == 0) {
            C35328a1.m140697n(obj);
            objectRef = this.f136992a;
            Object obj2 = objectRef.element;
            if (obj2 != C36976l.f137128a) {
                InterfaceC39215q<S, T, InterfaceC35446e<? super S>, Object> interfaceC39215q = this.f136993b;
                flowKt__ReduceKt$reduce$2$emit$1.L$0 = objectRef;
                flowKt__ReduceKt$reduce$2$emit$1.label = 1;
                Object objInvoke = interfaceC39215q.invoke(obj2, t11, flowKt__ReduceKt$reduce$2$emit$1);
                if (objInvoke == objM143544l) {
                    return objM143544l;
                }
                t12 = objInvoke;
                objectRef2 = objectRef;
            }
            objectRef.element = t11;
            return C35487h2.f133515a;
        }
        if (i12 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        objectRef2 = (Ref.ObjectRef) flowKt__ReduceKt$reduce$2$emit$1.L$0;
        C35328a1.m140697n(obj);
        t12 = obj;
        T t13 = t12;
        objectRef = objectRef2;
        t11 = t13;
        objectRef.element = t11;
        return C35487h2.f133515a;
    }
}
