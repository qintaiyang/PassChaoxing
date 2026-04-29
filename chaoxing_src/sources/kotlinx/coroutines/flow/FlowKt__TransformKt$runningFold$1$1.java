package kotlinx.coroutines.flow;

import kotlin.C35328a1;
import kotlin.C35487h2;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.intrinsics.C35460b;
import kotlin.jvm.internal.Ref;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39215q;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class FlowKt__TransformKt$runningFold$1$1<T> implements InterfaceC36952f {

    /* renamed from: a */
    public final /* synthetic */ Ref.ObjectRef<R> f137032a;

    /* renamed from: b */
    public final /* synthetic */ InterfaceC39215q<R, T, InterfaceC35446e<? super R>, Object> f137033b;

    /* renamed from: c */
    public final /* synthetic */ InterfaceC36952f<R> f137034c;

    /* JADX WARN: Multi-variable type inference failed */
    public FlowKt__TransformKt$runningFold$1$1(Ref.ObjectRef<R> objectRef, InterfaceC39215q<? super R, ? super T, ? super InterfaceC35446e<? super R>, ? extends Object> interfaceC39215q, InterfaceC36952f<? super R> interfaceC36952f) {
        this.f137032a = objectRef;
        this.f137033b = interfaceC39215q;
        this.f137034c = interfaceC36952f;
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x006e, code lost:
    
        if (r7.emit(r8, r0) == r1) goto L22;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.InterfaceC36952f
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object emit(T t11, @NotNull InterfaceC35446e<? super C35487h2> interfaceC35446e) throws Throwable {
        FlowKt__TransformKt$runningFold$1$1$emit$1 flowKt__TransformKt$runningFold$1$1$emit$1;
        Ref.ObjectRef objectRef;
        FlowKt__TransformKt$runningFold$1$1<T> flowKt__TransformKt$runningFold$1$1;
        if (interfaceC35446e instanceof FlowKt__TransformKt$runningFold$1$1$emit$1) {
            flowKt__TransformKt$runningFold$1$1$emit$1 = (FlowKt__TransformKt$runningFold$1$1$emit$1) interfaceC35446e;
            int i11 = flowKt__TransformKt$runningFold$1$1$emit$1.label;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                flowKt__TransformKt$runningFold$1$1$emit$1.label = i11 - Integer.MIN_VALUE;
            } else {
                flowKt__TransformKt$runningFold$1$1$emit$1 = new FlowKt__TransformKt$runningFold$1$1$emit$1(this, interfaceC35446e);
            }
        }
        T t12 = (T) flowKt__TransformKt$runningFold$1$1$emit$1.result;
        Object objM143544l = C35460b.m143544l();
        int i12 = flowKt__TransformKt$runningFold$1$1$emit$1.label;
        if (i12 == 0) {
            C35328a1.m140697n(t12);
            Ref.ObjectRef objectRef2 = this.f137032a;
            InterfaceC39215q<R, T, InterfaceC35446e<? super R>, Object> interfaceC39215q = this.f137033b;
            T t13 = objectRef2.element;
            flowKt__TransformKt$runningFold$1$1$emit$1.L$0 = this;
            flowKt__TransformKt$runningFold$1$1$emit$1.L$1 = objectRef2;
            flowKt__TransformKt$runningFold$1$1$emit$1.label = 1;
            Object objInvoke = interfaceC39215q.invoke(t13, t11, flowKt__TransformKt$runningFold$1$1$emit$1);
            if (objInvoke != objM143544l) {
                t12 = (T) objInvoke;
                objectRef = objectRef2;
                flowKt__TransformKt$runningFold$1$1 = this;
            }
            return objM143544l;
        }
        if (i12 != 1) {
            if (i12 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C35328a1.m140697n(t12);
            return C35487h2.f133515a;
        }
        objectRef = (Ref.ObjectRef) flowKt__TransformKt$runningFold$1$1$emit$1.L$1;
        flowKt__TransformKt$runningFold$1$1 = (FlowKt__TransformKt$runningFold$1$1) flowKt__TransformKt$runningFold$1$1$emit$1.L$0;
        C35328a1.m140697n(t12);
        objectRef.element = t12;
        InterfaceC36952f<R> interfaceC36952f = flowKt__TransformKt$runningFold$1$1.f137034c;
        T t14 = flowKt__TransformKt$runningFold$1$1.f137032a.element;
        flowKt__TransformKt$runningFold$1$1$emit$1.L$0 = null;
        flowKt__TransformKt$runningFold$1$1$emit$1.L$1 = null;
        flowKt__TransformKt$runningFold$1$1$emit$1.label = 2;
    }
}
