package kotlinx.coroutines.internal;

import java.util.concurrent.CancellationException;
import kotlin.C35328a1;
import kotlin.C35487h2;
import kotlin.Result;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.InterfaceC35450i;
import kotlin.jvm.internal.C35639c0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlinx.coroutines.AbstractC37091k1;
import kotlinx.coroutines.C36855e3;
import kotlinx.coroutines.C37018h0;
import kotlinx.coroutines.C37103m3;
import kotlinx.coroutines.CoroutineContextKt;
import kotlinx.coroutines.InterfaceC36798c2;
import kotlinx.coroutines.InterfaceC37239y1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p50.InterfaceC38922g;
import q50.InterfaceC39199a;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nDispatchedContinuation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DispatchedContinuation.kt\nkotlinx/coroutines/internal/DispatchedContinuationKt\n+ 2 DispatchedContinuation.kt\nkotlinx/coroutines/internal/DispatchedContinuation\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 DispatchedTask.kt\nkotlinx/coroutines/DispatchedTaskKt\n+ 5 CoroutineContext.kt\nkotlinx/coroutines/CoroutineContextKt\n*L\n1#1,317:1\n297#1,5:325\n302#1,12:331\n314#1:387\n301#1:389\n302#1,12:391\n314#1:420\n217#2,7:318\n224#2:346\n243#2,8:347\n225#2:355\n255#2:356\n256#2,2:367\n258#2:371\n227#2:372\n229#2:388\n1#3:330\n1#3:390\n1#3:421\n200#4,3:343\n203#4,14:373\n200#4,17:403\n200#4,17:422\n107#5,10:357\n118#5,2:369\n*S KotlinDebug\n*F\n+ 1 DispatchedContinuation.kt\nkotlinx/coroutines/internal/DispatchedContinuationKt\n*L\n282#1:325,5\n282#1:331,12\n282#1:387\n287#1:389\n287#1:391,12\n287#1:420\n282#1:318,7\n282#1:346\n282#1:347,8\n282#1:355\n282#1:356\n282#1:367,2\n282#1:371\n282#1:372\n282#1:388\n282#1:330\n287#1:390\n282#1:343,3\n282#1:373,14\n287#1:403,17\n313#1:422,17\n282#1:357,10\n282#1:369,2\n*E\n"})
/* renamed from: kotlinx.coroutines.internal.m */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C37056m {

    /* renamed from: a */
    @NotNull
    public static final C37063p0 f137208a = new C37063p0("UNDEFINED");

    /* renamed from: b */
    @InterfaceC38922g
    @NotNull
    public static final C37063p0 f137209b = new C37063p0("REUSABLE_CLAIMED");

    /* renamed from: b */
    public static final boolean m152498b(C37054l<?> c37054l, Object obj, int i11, boolean z11, InterfaceC39199a<C35487h2> interfaceC39199a) {
        AbstractC37091k1 abstractC37091k1M151750b = C36855e3.f136889a.m151750b();
        if (z11 && abstractC37091k1M151750b.isUnconfinedQueueEmpty()) {
            return false;
        }
        if (abstractC37091k1M151750b.isUnconfinedLoopActive()) {
            c37054l._state = obj;
            c37054l.resumeMode = i11;
            abstractC37091k1M151750b.dispatchUnconfined(c37054l);
            return true;
        }
        abstractC37091k1M151750b.incrementUseCount(true);
        try {
            interfaceC39199a.invoke();
            do {
            } while (abstractC37091k1M151750b.processUnconfinedEvent());
            C35639c0.m144233d(1);
        } catch (Throwable th2) {
            try {
                c37054l.handleFatalException$kotlinx_coroutines_core(th2, null);
                C35639c0.m144233d(1);
            } catch (Throwable th3) {
                C35639c0.m144233d(1);
                abstractC37091k1M151750b.decrementUseCount(true);
                C35639c0.m144232c(1);
                throw th3;
            }
        }
        abstractC37091k1M151750b.decrementUseCount(true);
        C35639c0.m144232c(1);
        return false;
    }

    /* renamed from: c */
    public static /* synthetic */ boolean m152499c(C37054l c37054l, Object obj, int i11, boolean z11, InterfaceC39199a interfaceC39199a, int i12, Object obj2) {
        if ((i12 & 4) != 0) {
            z11 = false;
        }
        AbstractC37091k1 abstractC37091k1M151750b = C36855e3.f136889a.m151750b();
        if (z11 && abstractC37091k1M151750b.isUnconfinedQueueEmpty()) {
            return false;
        }
        if (abstractC37091k1M151750b.isUnconfinedLoopActive()) {
            c37054l._state = obj;
            c37054l.resumeMode = i11;
            abstractC37091k1M151750b.dispatchUnconfined(c37054l);
            return true;
        }
        abstractC37091k1M151750b.incrementUseCount(true);
        try {
            interfaceC39199a.invoke();
            do {
            } while (abstractC37091k1M151750b.processUnconfinedEvent());
            C35639c0.m144233d(1);
        } catch (Throwable th2) {
            try {
                c37054l.handleFatalException$kotlinx_coroutines_core(th2, null);
                C35639c0.m144233d(1);
            } catch (Throwable th3) {
                C35639c0.m144233d(1);
                abstractC37091k1M151750b.decrementUseCount(true);
                C35639c0.m144232c(1);
                throw th3;
            }
        }
        abstractC37091k1M151750b.decrementUseCount(true);
        C35639c0.m144232c(1);
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x008f A[Catch: all -> 0x0068, DONT_GENERATE, TryCatch #0 {all -> 0x0068, blocks: (B:11:0x003f, B:13:0x004d, B:15:0x0053, B:28:0x0092, B:18:0x006a, B:20:0x007a, B:25:0x0089, B:27:0x008f, B:33:0x009f, B:36:0x00a8, B:35:0x00a5, B:23:0x0080), top: B:45:0x003f, inners: #1 }] */
    @InterfaceC37239y1
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final <T> void m152500d(@NotNull InterfaceC35446e<? super T> interfaceC35446e, @NotNull Object obj, @Nullable InterfaceC39210l<? super Throwable, C35487h2> interfaceC39210l) {
        InterfaceC36798c2 interfaceC36798c2;
        if (!(interfaceC35446e instanceof C37054l)) {
            interfaceC35446e.resumeWith(obj);
            return;
        }
        C37054l c37054l = (C37054l) interfaceC35446e;
        Object objM152353c = C37018h0.m152353c(obj, interfaceC39210l);
        if (c37054l.dispatcher.isDispatchNeeded(c37054l.getContext())) {
            c37054l._state = objM152353c;
            c37054l.resumeMode = 1;
            c37054l.dispatcher.dispatch(c37054l.getContext(), c37054l);
            return;
        }
        AbstractC37091k1 abstractC37091k1M151750b = C36855e3.f136889a.m151750b();
        if (abstractC37091k1M151750b.isUnconfinedLoopActive()) {
            c37054l._state = objM152353c;
            c37054l.resumeMode = 1;
            abstractC37091k1M151750b.dispatchUnconfined(c37054l);
            return;
        }
        abstractC37091k1M151750b.incrementUseCount(true);
        try {
            interfaceC36798c2 = (InterfaceC36798c2) c37054l.getContext().get(InterfaceC36798c2.f136715y0);
        } finally {
            try {
            } finally {
            }
        }
        if (interfaceC36798c2 == null || interfaceC36798c2.isActive()) {
            InterfaceC35446e<T> interfaceC35446e2 = c37054l.continuation;
            Object obj2 = c37054l.countOrElement;
            InterfaceC35450i context = interfaceC35446e2.getContext();
            Object objM152433c = ThreadContextKt.m152433c(context, obj2);
            C37103m3<?> c37103m3M151014g = objM152433c != ThreadContextKt.f137172a ? CoroutineContextKt.m151014g(interfaceC35446e2, context, objM152433c) : null;
            try {
                c37054l.continuation.resumeWith(obj);
                C35487h2 c35487h2 = C35487h2.f133515a;
            } finally {
                if (c37103m3M151014g == null || c37103m3M151014g.m152690k0()) {
                    ThreadContextKt.m152431a(context, objM152433c);
                }
            }
        }
        CancellationException cancellationException = interfaceC36798c2.getCancellationException();
        c37054l.cancelCompletedResult$kotlinx_coroutines_core(objM152353c, cancellationException);
        Result.C35324a c35324a = Result.Companion;
        c37054l.resumeWith(Result.m170506constructorimpl(C35328a1.m140684a(cancellationException)));
        while (abstractC37091k1M151750b.processUnconfinedEvent()) {
        }
    }

    /* renamed from: e */
    public static /* synthetic */ void m152501e(InterfaceC35446e interfaceC35446e, Object obj, InterfaceC39210l interfaceC39210l, int i11, Object obj2) {
        if ((i11 & 2) != 0) {
            interfaceC39210l = null;
        }
        m152500d(interfaceC35446e, obj, interfaceC39210l);
    }

    /* renamed from: f */
    public static final boolean m152502f(@NotNull C37054l<? super C35487h2> c37054l) {
        C35487h2 c35487h2 = C35487h2.f133515a;
        AbstractC37091k1 abstractC37091k1M151750b = C36855e3.f136889a.m151750b();
        if (abstractC37091k1M151750b.isUnconfinedQueueEmpty()) {
            return false;
        }
        if (abstractC37091k1M151750b.isUnconfinedLoopActive()) {
            c37054l._state = c35487h2;
            c37054l.resumeMode = 1;
            abstractC37091k1M151750b.dispatchUnconfined(c37054l);
            return true;
        }
        abstractC37091k1M151750b.incrementUseCount(true);
        try {
            c37054l.run();
            do {
            } while (abstractC37091k1M151750b.processUnconfinedEvent());
        } finally {
            try {
                return false;
            } finally {
            }
        }
        return false;
    }
}
