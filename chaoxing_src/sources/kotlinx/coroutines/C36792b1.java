package kotlinx.coroutines;

import kotlin.C35328a1;
import kotlin.C35487h2;
import kotlin.InterfaceC36762y0;
import kotlin.Result;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.InterfaceC35450i;
import kotlin.jvm.internal.C35639c0;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlinx.coroutines.internal.C37054l;
import kotlinx.coroutines.internal.ThreadContextKt;
import org.jetbrains.annotations.NotNull;
import q50.InterfaceC39199a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nDispatchedTask.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DispatchedTask.kt\nkotlinx/coroutines/DispatchedTaskKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 DispatchedContinuation.kt\nkotlinx/coroutines/internal/DispatchedContinuation\n+ 4 CoroutineContext.kt\nkotlinx/coroutines/CoroutineContextKt\n+ 5 StackTraceRecovery.kt\nkotlinx/coroutines/internal/StackTraceRecoveryKt\n*L\n1#1,222:1\n200#1,17:240\n1#2:223\n255#3:224\n256#3,2:235\n258#3:239\n107#4,10:225\n118#4,2:237\n61#5,2:257\n*S KotlinDebug\n*F\n+ 1 DispatchedTask.kt\nkotlinx/coroutines/DispatchedTaskKt\n*L\n190#1:240,17\n178#1:224\n178#1:235,2\n178#1:239\n178#1:225,10\n178#1:237,2\n220#1:257,2\n*E\n"})
/* renamed from: kotlinx.coroutines.b1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C36792b1 {

    /* renamed from: a */
    public static final int f136705a = 0;

    /* renamed from: b */
    public static final int f136706b = 1;

    /* renamed from: c */
    public static final int f136707c = 2;

    /* renamed from: d */
    public static final int f136708d = 4;

    /* renamed from: e */
    public static final int f136709e = -1;

    /* renamed from: c */
    public static final boolean m151137c(int i11) {
        return i11 == 1 || i11 == 2;
    }

    /* renamed from: d */
    public static final boolean m151138d(int i11) {
        return i11 == 2;
    }

    /* renamed from: h */
    public static final void m151142h(@NotNull AbstractC36779a1<?> abstractC36779a1, @NotNull AbstractC37091k1 abstractC37091k1, @NotNull InterfaceC39199a<C35487h2> interfaceC39199a) {
        abstractC37091k1.incrementUseCount(true);
        try {
            interfaceC39199a.invoke();
            do {
            } while (abstractC37091k1.processUnconfinedEvent());
            C35639c0.m144233d(1);
        } catch (Throwable th2) {
            try {
                abstractC36779a1.handleFatalException$kotlinx_coroutines_core(th2, null);
                C35639c0.m144233d(1);
            } catch (Throwable th3) {
                C35639c0.m144233d(1);
                abstractC37091k1.decrementUseCount(true);
                C35639c0.m144232c(1);
                throw th3;
            }
        }
        abstractC37091k1.decrementUseCount(true);
        C35639c0.m144232c(1);
    }

    /* renamed from: f */
    public static final void m151140f(AbstractC36779a1<?> abstractC36779a1) {
        AbstractC37091k1 abstractC37091k1M151750b = C36855e3.f136889a.m151750b();
        if (abstractC37091k1M151750b.isUnconfinedLoopActive()) {
            abstractC37091k1M151750b.dispatchUnconfined(abstractC36779a1);
            return;
        }
        abstractC37091k1M151750b.incrementUseCount(true);
        try {
            m151139e(abstractC36779a1, abstractC36779a1.getDelegate$kotlinx_coroutines_core(), true);
            do {
            } while (abstractC37091k1M151750b.processUnconfinedEvent());
        } finally {
            try {
            } finally {
            }
        }
    }

    /* renamed from: g */
    public static final void m151141g(@NotNull InterfaceC35446e<?> interfaceC35446e, @NotNull Throwable th2) {
        Result.C35324a c35324a = Result.Companion;
        interfaceC35446e.resumeWith(Result.m170506constructorimpl(C35328a1.m140684a(th2)));
    }

    /* renamed from: a */
    public static final <T> void m151135a(@NotNull AbstractC36779a1<? super T> abstractC36779a1, int i11) {
        boolean z11;
        InterfaceC35446e<? super T> delegate$kotlinx_coroutines_core = abstractC36779a1.getDelegate$kotlinx_coroutines_core();
        if (i11 == 4) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (!z11 && (delegate$kotlinx_coroutines_core instanceof C37054l) && m151137c(i11) == m151137c(abstractC36779a1.resumeMode)) {
            CoroutineDispatcher coroutineDispatcher = ((C37054l) delegate$kotlinx_coroutines_core).dispatcher;
            InterfaceC35450i context = delegate$kotlinx_coroutines_core.getContext();
            if (coroutineDispatcher.isDispatchNeeded(context)) {
                coroutineDispatcher.dispatch(context, abstractC36779a1);
                return;
            } else {
                m151140f(abstractC36779a1);
                return;
            }
        }
        m151139e(abstractC36779a1, delegate$kotlinx_coroutines_core, z11);
    }

    /* renamed from: e */
    public static final <T> void m151139e(@NotNull AbstractC36779a1<? super T> abstractC36779a1, @NotNull InterfaceC35446e<? super T> interfaceC35446e, boolean z11) {
        Object successfulResult$kotlinx_coroutines_core;
        C37103m3<?> c37103m3M151014g;
        Object objTakeState$kotlinx_coroutines_core = abstractC36779a1.takeState$kotlinx_coroutines_core();
        Throwable exceptionalResult$kotlinx_coroutines_core = abstractC36779a1.getExceptionalResult$kotlinx_coroutines_core(objTakeState$kotlinx_coroutines_core);
        if (exceptionalResult$kotlinx_coroutines_core != null) {
            Result.C35324a c35324a = Result.Companion;
            successfulResult$kotlinx_coroutines_core = C35328a1.m140684a(exceptionalResult$kotlinx_coroutines_core);
        } else {
            Result.C35324a c35324a2 = Result.Companion;
            successfulResult$kotlinx_coroutines_core = abstractC36779a1.getSuccessfulResult$kotlinx_coroutines_core(objTakeState$kotlinx_coroutines_core);
        }
        Object objM170506constructorimpl = Result.m170506constructorimpl(successfulResult$kotlinx_coroutines_core);
        if (z11) {
            C35645f0.m144274n(interfaceC35446e, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<T of kotlinx.coroutines.DispatchedTaskKt.resume>");
            C37054l c37054l = (C37054l) interfaceC35446e;
            InterfaceC35446e<T> interfaceC35446e2 = c37054l.continuation;
            Object obj = c37054l.countOrElement;
            InterfaceC35450i context = interfaceC35446e2.getContext();
            Object objM152433c = ThreadContextKt.m152433c(context, obj);
            if (objM152433c != ThreadContextKt.f137172a) {
                c37103m3M151014g = CoroutineContextKt.m151014g(interfaceC35446e2, context, objM152433c);
            } else {
                c37103m3M151014g = null;
            }
            try {
                c37054l.continuation.resumeWith(objM170506constructorimpl);
                C35487h2 c35487h2 = C35487h2.f133515a;
                if (c37103m3M151014g != null && !c37103m3M151014g.m152690k0()) {
                    return;
                }
                ThreadContextKt.m152431a(context, objM152433c);
                return;
            } catch (Throwable th2) {
                if (c37103m3M151014g == null || c37103m3M151014g.m152690k0()) {
                    ThreadContextKt.m152431a(context, objM152433c);
                }
                throw th2;
            }
        }
        interfaceC35446e.resumeWith(objM170506constructorimpl);
    }

    @InterfaceC36762y0
    /* renamed from: b */
    public static /* synthetic */ void m151136b() {
    }
}
