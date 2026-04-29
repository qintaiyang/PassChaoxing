package kotlinx.coroutines.flow.internal;

import kotlin.C35487h2;
import kotlin.InterfaceC36762y0;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.intrinsics.C35460b;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlinx.coroutines.C37115p0;
import kotlinx.coroutines.flow.InterfaceC36951e;
import kotlinx.coroutines.flow.InterfaceC36952f;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39199a;
import q50.InterfaceC39215q;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nCombine.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Combine.kt\nkotlinx/coroutines/flow/internal/CombineKt\n+ 2 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt\n*L\n1#1,143:1\n107#2:144\n*S KotlinDebug\n*F\n+ 1 Combine.kt\nkotlinx/coroutines/flow/internal/CombineKt\n*L\n86#1:144\n*E\n"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class CombineKt {

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35673t0({"SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1\n+ 2 Combine.kt\nkotlinx/coroutines/flow/internal/CombineKt\n*L\n1#1,113:1\n87#2:114\n142#2:115\n*E\n"})
    /* renamed from: kotlinx.coroutines.flow.internal.CombineKt$a */
    public static final class C36959a<R> implements InterfaceC36951e<R> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC36951e f137100a;

        /* renamed from: b */
        public final /* synthetic */ InterfaceC36951e f137101b;

        /* renamed from: c */
        public final /* synthetic */ InterfaceC39215q f137102c;

        public C36959a(InterfaceC36951e interfaceC36951e, InterfaceC36951e interfaceC36951e2, InterfaceC39215q interfaceC39215q) {
            this.f137100a = interfaceC36951e;
            this.f137101b = interfaceC36951e2;
            this.f137102c = interfaceC39215q;
        }

        @Override // kotlinx.coroutines.flow.InterfaceC36951e
        @Nullable
        public Object collect(@NotNull InterfaceC36952f<? super R> interfaceC36952f, @NotNull InterfaceC35446e<? super C35487h2> interfaceC35446e) {
            Object objM152719g = C37115p0.m152719g(new CombineKt$zipImpl$1$1(interfaceC36952f, this.f137100a, this.f137101b, this.f137102c, null), interfaceC35446e);
            return objM152719g == C35460b.m143544l() ? objM152719g : C35487h2.f133515a;
        }
    }

    @InterfaceC36762y0
    @Nullable
    /* renamed from: a */
    public static final <R, T> Object m152254a(@NotNull InterfaceC36952f<? super R> interfaceC36952f, @NotNull InterfaceC36951e<? extends T>[] interfaceC36951eArr, @NotNull InterfaceC39199a<T[]> interfaceC39199a, @NotNull InterfaceC39215q<? super InterfaceC36952f<? super R>, ? super T[], ? super InterfaceC35446e<? super C35487h2>, ? extends Object> interfaceC39215q, @NotNull InterfaceC35446e<? super C35487h2> interfaceC35446e) {
        Object objM152256a = FlowCoroutineKt.m152256a(new CombineKt$combineInternal$2(interfaceC36951eArr, interfaceC39199a, interfaceC39215q, interfaceC36952f, null), interfaceC35446e);
        return objM152256a == C35460b.m143544l() ? objM152256a : C35487h2.f133515a;
    }

    @NotNull
    /* renamed from: b */
    public static final <T1, T2, R> InterfaceC36951e<R> m152255b(@NotNull InterfaceC36951e<? extends T1> interfaceC36951e, @NotNull InterfaceC36951e<? extends T2> interfaceC36951e2, @NotNull InterfaceC39215q<? super T1, ? super T2, ? super InterfaceC35446e<? super R>, ? extends Object> interfaceC39215q) {
        return new C36959a(interfaceC36951e2, interfaceC36951e, interfaceC39215q);
    }
}
