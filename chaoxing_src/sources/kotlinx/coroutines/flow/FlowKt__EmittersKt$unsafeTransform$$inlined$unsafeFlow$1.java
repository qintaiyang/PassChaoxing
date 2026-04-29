package kotlinx.coroutines.flow;

import kotlin.C35487h2;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.intrinsics.C35460b;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.C35639c0;
import kotlin.jvm.internal.InterfaceC35673t0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39215q;

/* JADX INFO: Add missing generic type declarations: [R] */
/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1\n+ 2 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n*L\n1#1,113:1\n51#2,5:114\n*E\n"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class FlowKt__EmittersKt$unsafeTransform$$inlined$unsafeFlow$1<R> implements InterfaceC36951e<R> {

    /* renamed from: a */
    public final /* synthetic */ InterfaceC36951e f136933a;

    /* renamed from: b */
    public final /* synthetic */ InterfaceC39215q f136934b;

    @Nullable
    /* renamed from: d */
    public Object m151854d(@NotNull InterfaceC36952f interfaceC36952f, @NotNull InterfaceC35446e interfaceC35446e) {
        C35639c0.m144234e(4);
        new ContinuationImpl(interfaceC35446e) { // from class: kotlinx.coroutines.flow.FlowKt__EmittersKt$unsafeTransform$$inlined$unsafeFlow$1.1
            int label;
            /* synthetic */ Object result;

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) {
                this.result = obj;
                this.label |= Integer.MIN_VALUE;
                return FlowKt__EmittersKt$unsafeTransform$$inlined$unsafeFlow$1.this.collect(null, this);
            }
        };
        C35639c0.m144234e(5);
        InterfaceC36951e interfaceC36951e = this.f136933a;
        FlowKt__EmittersKt$unsafeTransform$1$1 flowKt__EmittersKt$unsafeTransform$1$1 = new FlowKt__EmittersKt$unsafeTransform$1$1(this.f136934b, interfaceC36952f);
        C35639c0.m144234e(0);
        interfaceC36951e.collect(flowKt__EmittersKt$unsafeTransform$1$1, interfaceC35446e);
        C35639c0.m144234e(1);
        return C35487h2.f133515a;
    }

    public FlowKt__EmittersKt$unsafeTransform$$inlined$unsafeFlow$1(InterfaceC36951e interfaceC36951e, InterfaceC39215q interfaceC39215q) {
        this.f136933a = interfaceC36951e;
        this.f136934b = interfaceC39215q;
    }

    @Override // kotlinx.coroutines.flow.InterfaceC36951e
    @Nullable
    public Object collect(@NotNull InterfaceC36952f<? super R> interfaceC36952f, @NotNull InterfaceC35446e<? super C35487h2> interfaceC35446e) {
        Object objCollect = this.f136933a.collect(new FlowKt__EmittersKt$unsafeTransform$1$1(this.f136934b, interfaceC36952f), interfaceC35446e);
        return objCollect == C35460b.m143544l() ? objCollect : C35487h2.f133515a;
    }
}
