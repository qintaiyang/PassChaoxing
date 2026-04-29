package kotlinx.coroutines.flow;

import kotlin.C35487h2;
import kotlin.DeprecationLevel;
import kotlin.InterfaceC35700o;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.intrinsics.C35460b;
import kotlin.jvm.internal.C35639c0;
import kotlinx.coroutines.C37084j;
import kotlinx.coroutines.InterfaceC36798c2;
import kotlinx.coroutines.InterfaceC37110o0;
import kotlinx.coroutines.flow.internal.C36975k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39214p;
import q50.InterfaceC39215q;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final /* synthetic */ class FlowKt__CollectKt {
    @Nullable
    /* renamed from: a */
    public static final Object m151814a(@NotNull InterfaceC36951e<?> interfaceC36951e, @NotNull InterfaceC35446e<? super C35487h2> interfaceC35446e) {
        Object objCollect = interfaceC36951e.collect(C36975k.f137127a, interfaceC35446e);
        return objCollect == C35460b.m143544l() ? objCollect : C35487h2.f133515a;
    }

    @InterfaceC35700o(level = DeprecationLevel.HIDDEN, message = "Backwards compatibility with JS and K/N")
    /* renamed from: b */
    public static final /* synthetic */ <T> Object m151815b(InterfaceC36951e<? extends T> interfaceC36951e, InterfaceC39214p<? super T, ? super InterfaceC35446e<? super C35487h2>, ? extends Object> interfaceC39214p, InterfaceC35446e<? super C35487h2> interfaceC35446e) {
        Object objCollect = interfaceC36951e.collect(new FlowKt__CollectKt$collect$3(interfaceC39214p), interfaceC35446e);
        return objCollect == C35460b.m143544l() ? objCollect : C35487h2.f133515a;
    }

    @InterfaceC35700o(level = DeprecationLevel.HIDDEN, message = "Backwards compatibility with JS and K/N")
    /* renamed from: c */
    public static final /* synthetic */ <T> Object m151816c(InterfaceC36951e<? extends T> interfaceC36951e, InterfaceC39214p<? super T, ? super InterfaceC35446e<? super C35487h2>, ? extends Object> interfaceC39214p, InterfaceC35446e<? super C35487h2> interfaceC35446e) {
        FlowKt__CollectKt$collect$3 flowKt__CollectKt$collect$3 = new FlowKt__CollectKt$collect$3(interfaceC39214p);
        C35639c0.m144234e(0);
        interfaceC36951e.collect(flowKt__CollectKt$collect$3, interfaceC35446e);
        C35639c0.m144234e(1);
        return C35487h2.f133515a;
    }

    @Nullable
    /* renamed from: d */
    public static final <T> Object m151817d(@NotNull InterfaceC36951e<? extends T> interfaceC36951e, @NotNull InterfaceC39215q<? super Integer, ? super T, ? super InterfaceC35446e<? super C35487h2>, ? extends Object> interfaceC39215q, @NotNull InterfaceC35446e<? super C35487h2> interfaceC35446e) {
        Object objCollect = interfaceC36951e.collect(new FlowKt__CollectKt$collectIndexed$2(interfaceC39215q), interfaceC35446e);
        return objCollect == C35460b.m143544l() ? objCollect : C35487h2.f133515a;
    }

    /* renamed from: e */
    public static final <T> Object m151818e(InterfaceC36951e<? extends T> interfaceC36951e, InterfaceC39215q<? super Integer, ? super T, ? super InterfaceC35446e<? super C35487h2>, ? extends Object> interfaceC39215q, InterfaceC35446e<? super C35487h2> interfaceC35446e) {
        FlowKt__CollectKt$collectIndexed$2 flowKt__CollectKt$collectIndexed$2 = new FlowKt__CollectKt$collectIndexed$2(interfaceC39215q);
        C35639c0.m144234e(0);
        interfaceC36951e.collect(flowKt__CollectKt$collectIndexed$2, interfaceC35446e);
        C35639c0.m144234e(1);
        return C35487h2.f133515a;
    }

    @NotNull
    /* renamed from: h */
    public static final <T> InterfaceC36798c2 m151821h(@NotNull InterfaceC36951e<? extends T> interfaceC36951e, @NotNull InterfaceC37110o0 interfaceC37110o0) {
        return C37084j.m152652f(interfaceC37110o0, null, null, new FlowKt__CollectKt$launchIn$1(interfaceC36951e, null), 3, null);
    }

    @Nullable
    /* renamed from: f */
    public static final <T> Object m151819f(@NotNull InterfaceC36951e<? extends T> interfaceC36951e, @NotNull InterfaceC39214p<? super T, ? super InterfaceC35446e<? super C35487h2>, ? extends Object> interfaceC39214p, @NotNull InterfaceC35446e<? super C35487h2> interfaceC35446e) {
        Object objM152226x = C36953g.m152226x(C36954h.m152238d(C36953g.m152141X0(interfaceC36951e, interfaceC39214p), 0, null, 2, null), interfaceC35446e);
        if (objM152226x == C35460b.m143544l()) {
            return objM152226x;
        }
        return C35487h2.f133515a;
    }

    @Nullable
    /* renamed from: g */
    public static final <T> Object m151820g(@NotNull InterfaceC36952f<? super T> interfaceC36952f, @NotNull InterfaceC36951e<? extends T> interfaceC36951e, @NotNull InterfaceC35446e<? super C35487h2> interfaceC35446e) {
        C36953g.m152200o0(interfaceC36952f);
        Object objCollect = interfaceC36951e.collect(interfaceC36952f, interfaceC35446e);
        if (objCollect == C35460b.m143544l()) {
            return objCollect;
        }
        return C35487h2.f133515a;
    }
}
