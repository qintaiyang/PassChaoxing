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
public final class FlowKt__TransformKt$runningReduce$1$1<T> implements InterfaceC36952f {

    /* renamed from: a */
    public final /* synthetic */ Ref.ObjectRef<Object> f137035a;

    /* renamed from: b */
    public final /* synthetic */ InterfaceC39215q<T, T, InterfaceC35446e<? super T>, Object> f137036b;

    /* renamed from: c */
    public final /* synthetic */ InterfaceC36952f<T> f137037c;

    /* JADX WARN: Multi-variable type inference failed */
    public FlowKt__TransformKt$runningReduce$1$1(Ref.ObjectRef<Object> objectRef, InterfaceC39215q<? super T, ? super T, ? super InterfaceC35446e<? super T>, ? extends Object> interfaceC39215q, InterfaceC36952f<? super T> interfaceC36952f) {
        this.f137035a = objectRef;
        this.f137036b = interfaceC39215q;
        this.f137037c = interfaceC36952f;
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x0077, code lost:
    
        if (r8.emit(r9, r0) != r1) goto L27;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.InterfaceC36952f
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object emit(T t11, @NotNull InterfaceC35446e<? super C35487h2> interfaceC35446e) throws Throwable {
        FlowKt__TransformKt$runningReduce$1$1$emit$1 flowKt__TransformKt$runningReduce$1$1$emit$1;
        Ref.ObjectRef<Object> objectRef;
        T t12;
        Ref.ObjectRef<Object> objectRef2;
        FlowKt__TransformKt$runningReduce$1$1<T> flowKt__TransformKt$runningReduce$1$1;
        if (interfaceC35446e instanceof FlowKt__TransformKt$runningReduce$1$1$emit$1) {
            flowKt__TransformKt$runningReduce$1$1$emit$1 = (FlowKt__TransformKt$runningReduce$1$1$emit$1) interfaceC35446e;
            int i11 = flowKt__TransformKt$runningReduce$1$1$emit$1.label;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                flowKt__TransformKt$runningReduce$1$1$emit$1.label = i11 - Integer.MIN_VALUE;
            } else {
                flowKt__TransformKt$runningReduce$1$1$emit$1 = new FlowKt__TransformKt$runningReduce$1$1$emit$1(this, interfaceC35446e);
            }
        }
        Object obj = flowKt__TransformKt$runningReduce$1$1$emit$1.result;
        Object objM143544l = C35460b.m143544l();
        int i12 = flowKt__TransformKt$runningReduce$1$1$emit$1.label;
        if (i12 == 0) {
            C35328a1.m140697n(obj);
            objectRef = this.f137035a;
            Object obj2 = objectRef.element;
            if (obj2 != C36976l.f137128a) {
                InterfaceC39215q<T, T, InterfaceC35446e<? super T>, Object> interfaceC39215q = this.f137036b;
                flowKt__TransformKt$runningReduce$1$1$emit$1.L$0 = this;
                flowKt__TransformKt$runningReduce$1$1$emit$1.L$1 = objectRef;
                flowKt__TransformKt$runningReduce$1$1$emit$1.label = 1;
                Object objInvoke = interfaceC39215q.invoke(obj2, t11, flowKt__TransformKt$runningReduce$1$1$emit$1);
                if (objInvoke != objM143544l) {
                    t12 = objInvoke;
                    objectRef2 = objectRef;
                    flowKt__TransformKt$runningReduce$1$1 = this;
                }
                return objM143544l;
            }
            flowKt__TransformKt$runningReduce$1$1 = this;
            objectRef.element = t11;
            InterfaceC36952f<T> interfaceC36952f = flowKt__TransformKt$runningReduce$1$1.f137037c;
            T t13 = flowKt__TransformKt$runningReduce$1$1.f137035a.element;
            flowKt__TransformKt$runningReduce$1$1$emit$1.L$0 = null;
            flowKt__TransformKt$runningReduce$1$1$emit$1.L$1 = null;
            flowKt__TransformKt$runningReduce$1$1$emit$1.label = 2;
        } else {
            if (i12 != 1) {
                if (i12 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C35328a1.m140697n(obj);
                return C35487h2.f133515a;
            }
            objectRef2 = (Ref.ObjectRef) flowKt__TransformKt$runningReduce$1$1$emit$1.L$1;
            flowKt__TransformKt$runningReduce$1$1 = (FlowKt__TransformKt$runningReduce$1$1) flowKt__TransformKt$runningReduce$1$1$emit$1.L$0;
            C35328a1.m140697n(obj);
            t12 = obj;
        }
        T t14 = t12;
        objectRef = objectRef2;
        t11 = t14;
        objectRef.element = t11;
        InterfaceC36952f<T> interfaceC36952f2 = flowKt__TransformKt$runningReduce$1$1.f137037c;
        T t132 = flowKt__TransformKt$runningReduce$1$1.f137035a.element;
        flowKt__TransformKt$runningReduce$1$1$emit$1.L$0 = null;
        flowKt__TransformKt$runningReduce$1$1$emit$1.L$1 = null;
        flowKt__TransformKt$runningReduce$1$1$emit$1.label = 2;
    }
}
