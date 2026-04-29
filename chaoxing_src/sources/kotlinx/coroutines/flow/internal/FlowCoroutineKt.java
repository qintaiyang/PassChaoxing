package kotlinx.coroutines.flow.internal;

import f70.C32988b;
import h50.C33548f;
import kotlin.C35487h2;
import kotlin.InterfaceC35330b;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.intrinsics.C35460b;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlinx.coroutines.InterfaceC37110o0;
import kotlinx.coroutines.flow.InterfaceC36951e;
import kotlinx.coroutines.flow.InterfaceC36952f;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39214p;
import q50.InterfaceC39215q;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nFlowCoroutine.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FlowCoroutine.kt\nkotlinx/coroutines/flow/internal/FlowCoroutineKt\n+ 2 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt\n*L\n1#1,63:1\n107#2:64\n*S KotlinDebug\n*F\n+ 1 FlowCoroutine.kt\nkotlinx/coroutines/flow/internal/FlowCoroutineKt\n*L\n50#1:64\n*E\n"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class FlowCoroutineKt {

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35673t0({"SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1\n+ 2 FlowCoroutine.kt\nkotlinx/coroutines/flow/internal/FlowCoroutineKt\n*L\n1#1,113:1\n51#2,2:114\n*E\n"})
    /* renamed from: kotlinx.coroutines.flow.internal.FlowCoroutineKt$a */
    public static final class C36964a<R> implements InterfaceC36951e<R> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC39215q f137112a;

        public C36964a(InterfaceC39215q interfaceC39215q) {
            this.f137112a = interfaceC39215q;
        }

        @Override // kotlinx.coroutines.flow.InterfaceC36951e
        @Nullable
        public Object collect(@NotNull InterfaceC36952f<? super R> interfaceC36952f, @NotNull InterfaceC35446e<? super C35487h2> interfaceC35446e) {
            Object objM152256a = FlowCoroutineKt.m152256a(new FlowCoroutineKt$scopedFlow$1$1(this.f137112a, interfaceC36952f, null), interfaceC35446e);
            return objM152256a == C35460b.m143544l() ? objM152256a : C35487h2.f133515a;
        }
    }

    @Nullable
    /* renamed from: a */
    public static final <R> Object m152256a(@InterfaceC35330b @NotNull InterfaceC39214p<? super InterfaceC37110o0, ? super InterfaceC35446e<? super R>, ? extends Object> interfaceC39214p, @NotNull InterfaceC35446e<? super R> interfaceC35446e) {
        C36971g c36971g = new C36971g(interfaceC35446e.getContext(), interfaceC35446e);
        Object objM134065e = C32988b.m134065e(c36971g, c36971g, interfaceC39214p);
        if (objM134065e == C35460b.m143544l()) {
            C33548f.m135800c(interfaceC35446e);
        }
        return objM134065e;
    }

    @NotNull
    /* renamed from: b */
    public static final <R> InterfaceC36951e<R> m152257b(@InterfaceC35330b @NotNull InterfaceC39215q<? super InterfaceC37110o0, ? super InterfaceC36952f<? super R>, ? super InterfaceC35446e<? super C35487h2>, ? extends Object> interfaceC39215q) {
        return new C36964a(interfaceC39215q);
    }
}
