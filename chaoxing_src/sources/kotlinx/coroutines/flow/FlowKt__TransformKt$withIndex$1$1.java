package kotlinx.coroutines.flow;

import kotlin.C35328a1;
import kotlin.C35487h2;
import kotlin.collections.C35435z0;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.intrinsics.C35460b;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.jvm.internal.Ref;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nTransform.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt$withIndex$1$1\n+ 2 FlowExceptions.common.kt\nkotlinx/coroutines/flow/internal/FlowExceptions_commonKt\n*L\n1#1,136:1\n32#2,4:137\n*S KotlinDebug\n*F\n+ 1 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt$withIndex$1$1\n*L\n71#1:137,4\n*E\n"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class FlowKt__TransformKt$withIndex$1$1<T> implements InterfaceC36952f {

    /* renamed from: a */
    public final /* synthetic */ InterfaceC36952f<C35435z0<? extends T>> f137038a;

    /* renamed from: b */
    public final /* synthetic */ Ref.IntRef f137039b;

    /* JADX WARN: Multi-variable type inference failed */
    public FlowKt__TransformKt$withIndex$1$1(InterfaceC36952f<? super C35435z0<? extends T>> interfaceC36952f, Ref.IntRef intRef) {
        this.f137038a = interfaceC36952f;
        this.f137039b = intRef;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.InterfaceC36952f
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object emit(T t11, @NotNull InterfaceC35446e<? super C35487h2> interfaceC35446e) throws Throwable {
        FlowKt__TransformKt$withIndex$1$1$emit$1 flowKt__TransformKt$withIndex$1$1$emit$1;
        if (interfaceC35446e instanceof FlowKt__TransformKt$withIndex$1$1$emit$1) {
            flowKt__TransformKt$withIndex$1$1$emit$1 = (FlowKt__TransformKt$withIndex$1$1$emit$1) interfaceC35446e;
            int i11 = flowKt__TransformKt$withIndex$1$1$emit$1.label;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                flowKt__TransformKt$withIndex$1$1$emit$1.label = i11 - Integer.MIN_VALUE;
            } else {
                flowKt__TransformKt$withIndex$1$1$emit$1 = new FlowKt__TransformKt$withIndex$1$1$emit$1(this, interfaceC35446e);
            }
        }
        Object obj = flowKt__TransformKt$withIndex$1$1$emit$1.result;
        Object objM143544l = C35460b.m143544l();
        int i12 = flowKt__TransformKt$withIndex$1$1$emit$1.label;
        if (i12 == 0) {
            C35328a1.m140697n(obj);
            InterfaceC36952f<C35435z0<? extends T>> interfaceC36952f = this.f137038a;
            Ref.IntRef intRef = this.f137039b;
            int i13 = intRef.element;
            intRef.element = i13 + 1;
            if (i13 < 0) {
                throw new ArithmeticException("Index overflow has happened");
            }
            C35435z0<? extends T> c35435z0 = new C35435z0<>(i13, t11);
            flowKt__TransformKt$withIndex$1$1$emit$1.label = 1;
            if (interfaceC36952f.emit(c35435z0, flowKt__TransformKt$withIndex$1$1$emit$1) == objM143544l) {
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
