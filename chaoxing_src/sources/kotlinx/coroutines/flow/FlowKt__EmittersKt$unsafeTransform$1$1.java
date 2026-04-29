package kotlinx.coroutines.flow;

import kotlin.C35328a1;
import kotlin.C35487h2;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.intrinsics.C35460b;
import kotlin.jvm.internal.C35639c0;
import kotlin.jvm.internal.InterfaceC35673t0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39215q;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n*L\n1#1,222:1\n*E\n"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class FlowKt__EmittersKt$unsafeTransform$1$1<T> implements InterfaceC36952f {

    /* renamed from: a */
    public final /* synthetic */ InterfaceC39215q<InterfaceC36952f<? super R>, T, InterfaceC35446e<? super C35487h2>, Object> f136939a;

    /* renamed from: b */
    public final /* synthetic */ InterfaceC36952f<R> f136940b;

    @Nullable
    /* renamed from: a */
    public final Object m151856a(T t11, @NotNull InterfaceC35446e<? super C35487h2> interfaceC35446e) {
        C35639c0.m144234e(4);
        new FlowKt__EmittersKt$unsafeTransform$1$1$emit$1(this, interfaceC35446e);
        C35639c0.m144234e(5);
        this.f136939a.invoke(this.f136940b, t11, interfaceC35446e);
        return C35487h2.f133515a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public FlowKt__EmittersKt$unsafeTransform$1$1(InterfaceC39215q<? super InterfaceC36952f<? super R>, ? super T, ? super InterfaceC35446e<? super C35487h2>, ? extends Object> interfaceC39215q, InterfaceC36952f<? super R> interfaceC36952f) {
        this.f136939a = interfaceC39215q;
        this.f136940b = interfaceC36952f;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.InterfaceC36952f
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object emit(T t11, @NotNull InterfaceC35446e<? super C35487h2> interfaceC35446e) throws Throwable {
        FlowKt__EmittersKt$unsafeTransform$1$1$emit$1 flowKt__EmittersKt$unsafeTransform$1$1$emit$1;
        if (interfaceC35446e instanceof FlowKt__EmittersKt$unsafeTransform$1$1$emit$1) {
            flowKt__EmittersKt$unsafeTransform$1$1$emit$1 = (FlowKt__EmittersKt$unsafeTransform$1$1$emit$1) interfaceC35446e;
            int i11 = flowKt__EmittersKt$unsafeTransform$1$1$emit$1.label;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                flowKt__EmittersKt$unsafeTransform$1$1$emit$1.label = i11 - Integer.MIN_VALUE;
            } else {
                flowKt__EmittersKt$unsafeTransform$1$1$emit$1 = new FlowKt__EmittersKt$unsafeTransform$1$1$emit$1(this, interfaceC35446e);
            }
        }
        Object obj = flowKt__EmittersKt$unsafeTransform$1$1$emit$1.result;
        Object objM143544l = C35460b.m143544l();
        int i12 = flowKt__EmittersKt$unsafeTransform$1$1$emit$1.label;
        if (i12 == 0) {
            C35328a1.m140697n(obj);
            InterfaceC39215q<InterfaceC36952f<? super R>, T, InterfaceC35446e<? super C35487h2>, Object> interfaceC39215q = this.f136939a;
            Object obj2 = this.f136940b;
            flowKt__EmittersKt$unsafeTransform$1$1$emit$1.label = 1;
            if (interfaceC39215q.invoke(obj2, t11, flowKt__EmittersKt$unsafeTransform$1$1$emit$1) == objM143544l) {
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
