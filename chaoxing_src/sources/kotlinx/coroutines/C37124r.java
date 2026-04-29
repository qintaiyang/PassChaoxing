package kotlinx.coroutines;

import h50.C33548f;
import kotlin.C35487h2;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.intrinsics.C35460b;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.jvm.internal.C35639c0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlinx.coroutines.internal.C37054l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nCancellableContinuation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 CompletionHandler.kt\nkotlinx/coroutines/CompletionHandlerKt\n*L\n1#1,386:1\n1#2:387\n19#3:388\n*S KotlinDebug\n*F\n+ 1 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n*L\n380#1:388\n*E\n"})
/* renamed from: kotlinx.coroutines.r */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C37124r {
    /* renamed from: d */
    public static final <T> Object m152745d(InterfaceC39210l<? super InterfaceC37109o<? super T>, C35487h2> interfaceC39210l, InterfaceC35446e<? super T> interfaceC35446e) {
        C35639c0.m144234e(0);
        C37114p c37114p = new C37114p(IntrinsicsKt__IntrinsicsJvmKt.m143537e(interfaceC35446e), 1);
        c37114p.initCancellability();
        interfaceC39210l.invoke(c37114p);
        Object result = c37114p.getResult();
        if (result == C35460b.m143544l()) {
            C33548f.m135800c(interfaceC35446e);
        }
        C35639c0.m144234e(1);
        return result;
    }

    /* renamed from: f */
    public static final <T> Object m152747f(InterfaceC39210l<? super C37114p<? super T>, C35487h2> interfaceC39210l, InterfaceC35446e<? super T> interfaceC35446e) {
        C35639c0.m144234e(0);
        C37114p c37114pM152743b = m152743b(IntrinsicsKt__IntrinsicsJvmKt.m143537e(interfaceC35446e));
        try {
            interfaceC39210l.invoke(c37114pM152743b);
            Object result = c37114pM152743b.getResult();
            if (result == C35460b.m143544l()) {
                C33548f.m135800c(interfaceC35446e);
            }
            C35639c0.m144234e(1);
            return result;
        } catch (Throwable th2) {
            c37114pM152743b.releaseClaimedReusableContinuation$kotlinx_coroutines_core();
            throw th2;
        }
    }

    @InterfaceC37239y1
    /* renamed from: a */
    public static final void m152742a(@NotNull InterfaceC37109o<?> interfaceC37109o, @NotNull InterfaceC37014g1 interfaceC37014g1) {
        interfaceC37109o.invokeOnCancellation(new C37019h1(interfaceC37014g1));
    }

    @NotNull
    /* renamed from: b */
    public static final <T> C37114p<T> m152743b(@NotNull InterfaceC35446e<? super T> interfaceC35446e) {
        if (!(interfaceC35446e instanceof C37054l)) {
            return new C37114p<>(interfaceC35446e, 1);
        }
        C37114p<T> c37114pClaimReusableCancellableContinuation$kotlinx_coroutines_core = ((C37054l) interfaceC35446e).claimReusableCancellableContinuation$kotlinx_coroutines_core();
        if (c37114pClaimReusableCancellableContinuation$kotlinx_coroutines_core != null) {
            if (!c37114pClaimReusableCancellableContinuation$kotlinx_coroutines_core.resetStateReusable()) {
                c37114pClaimReusableCancellableContinuation$kotlinx_coroutines_core = null;
            }
            if (c37114pClaimReusableCancellableContinuation$kotlinx_coroutines_core != null) {
                return c37114pClaimReusableCancellableContinuation$kotlinx_coroutines_core;
            }
        }
        return new C37114p<>(interfaceC35446e, 2);
    }

    @Nullable
    /* renamed from: c */
    public static final <T> Object m152744c(@NotNull InterfaceC39210l<? super InterfaceC37109o<? super T>, C35487h2> interfaceC39210l, @NotNull InterfaceC35446e<? super T> interfaceC35446e) {
        C37114p c37114p = new C37114p(IntrinsicsKt__IntrinsicsJvmKt.m143537e(interfaceC35446e), 1);
        c37114p.initCancellability();
        interfaceC39210l.invoke(c37114p);
        Object result = c37114p.getResult();
        if (result == C35460b.m143544l()) {
            C33548f.m135800c(interfaceC35446e);
        }
        return result;
    }

    @Nullable
    /* renamed from: e */
    public static final <T> Object m152746e(@NotNull InterfaceC39210l<? super C37114p<? super T>, C35487h2> interfaceC39210l, @NotNull InterfaceC35446e<? super T> interfaceC35446e) {
        C37114p c37114pM152743b = m152743b(IntrinsicsKt__IntrinsicsJvmKt.m143537e(interfaceC35446e));
        try {
            interfaceC39210l.invoke(c37114pM152743b);
            Object result = c37114pM152743b.getResult();
            if (result == C35460b.m143544l()) {
                C33548f.m135800c(interfaceC35446e);
            }
            return result;
        } catch (Throwable th2) {
            c37114pM152743b.releaseClaimedReusableContinuation$kotlinx_coroutines_core();
            throw th2;
        }
    }
}
