package kotlinx.coroutines.internal;

import androidx.concurrent.futures.C0995a;
import h50.InterfaceC33545c;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.C35328a1;
import kotlin.C35487h2;
import kotlin.InterfaceC36762y0;
import kotlin.Result;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.InterfaceC35450i;
import kotlin.jvm.internal.C35639c0;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlinx.coroutines.AbstractC36779a1;
import kotlinx.coroutines.AbstractC37091k1;
import kotlinx.coroutines.C36828d0;
import kotlinx.coroutines.C36855e3;
import kotlinx.coroutines.C37018h0;
import kotlinx.coroutines.C37103m3;
import kotlinx.coroutines.C37114p;
import kotlinx.coroutines.C37125r0;
import kotlinx.coroutines.CoroutineContextKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.InterfaceC36798c2;
import kotlinx.coroutines.InterfaceC37109o;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p50.InterfaceC38922g;
import p50.InterfaceC38939x;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nDispatchedContinuation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DispatchedContinuation.kt\nkotlinx/coroutines/internal/DispatchedContinuation\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 DispatchedContinuation.kt\nkotlinx/coroutines/internal/DispatchedContinuationKt\n+ 4 DispatchedTask.kt\nkotlinx/coroutines/DispatchedTaskKt\n+ 5 CoroutineContext.kt\nkotlinx/coroutines/CoroutineContextKt\n*L\n1#1,317:1\n243#1,8:381\n255#1:389\n256#1,2:400\n258#1:404\n1#2:318\n1#2:324\n1#2:365\n297#3,5:319\n302#3,12:325\n314#3:359\n297#3,5:360\n302#3,12:366\n314#3:419\n200#4,3:337\n203#4,14:345\n200#4,3:378\n203#4,14:405\n95#5,5:340\n107#5,10:390\n118#5,2:402\n107#5,13:420\n*S KotlinDebug\n*F\n+ 1 DispatchedContinuation.kt\nkotlinx/coroutines/internal/DispatchedContinuation\n*L\n224#1:381,8\n225#1:389\n225#1:400,2\n225#1:404\n202#1:324\n223#1:365\n202#1:319,5\n202#1:325,12\n202#1:359\n223#1:360,5\n223#1:366,12\n223#1:419\n202#1:337,3\n202#1:345,14\n223#1:378,3\n223#1:405,14\n203#1:340,5\n225#1:390,10\n225#1:402,2\n255#1:420,13\n*E\n"})
@InterfaceC36762y0
/* renamed from: kotlinx.coroutines.internal.l */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C37054l<T> extends AbstractC36779a1<T> implements InterfaceC33545c, InterfaceC35446e<T> {

    @NotNull
    private static final AtomicReferenceFieldUpdater _reusableCancellableContinuation$FU = AtomicReferenceFieldUpdater.newUpdater(C37054l.class, Object.class, "_reusableCancellableContinuation");

    @InterfaceC38939x
    @Nullable
    private volatile Object _reusableCancellableContinuation;

    @InterfaceC38922g
    @Nullable
    public Object _state;

    @InterfaceC38922g
    @NotNull
    public final InterfaceC35446e<T> continuation;

    @InterfaceC38922g
    @NotNull
    public final Object countOrElement;

    @InterfaceC38922g
    @NotNull
    public final CoroutineDispatcher dispatcher;

    /* JADX WARN: Multi-variable type inference failed */
    public C37054l(@NotNull CoroutineDispatcher coroutineDispatcher, @NotNull InterfaceC35446e<? super T> interfaceC35446e) {
        super(-1);
        this.dispatcher = coroutineDispatcher;
        this.continuation = interfaceC35446e;
        this._state = C37056m.f137208a;
        this.countOrElement = ThreadContextKt.m152432b(getContext());
    }

    @Override // h50.InterfaceC33545c
    @Nullable
    public StackTraceElement getStackTraceElement() {
        return null;
    }

    private final C37114p<?> getReusableCancellableContinuation() {
        Object obj = _reusableCancellableContinuation$FU.get(this);
        if (obj instanceof C37114p) {
            return (C37114p) obj;
        }
        return null;
    }

    public final void awaitReusability$kotlinx_coroutines_core() {
        while (_reusableCancellableContinuation$FU.get(this) == C37056m.f137209b) {
        }
    }

    @Override // kotlinx.coroutines.AbstractC36779a1
    public void cancelCompletedResult$kotlinx_coroutines_core(@Nullable Object obj, @NotNull Throwable th2) {
        if (obj instanceof C36828d0) {
            ((C36828d0) obj).f136813b.invoke(th2);
        }
    }

    @Nullable
    public final C37114p<T> claimReusableCancellableContinuation$kotlinx_coroutines_core() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = _reusableCancellableContinuation$FU;
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj == null) {
                _reusableCancellableContinuation$FU.set(this, C37056m.f137209b);
                return null;
            }
            if (obj instanceof C37114p) {
                if (C0995a.m1537a(_reusableCancellableContinuation$FU, this, obj, C37056m.f137209b)) {
                    return (C37114p) obj;
                }
            } else if (obj != C37056m.f137209b && !(obj instanceof Throwable)) {
                throw new IllegalStateException(("Inconsistent state " + obj).toString());
            }
        }
    }

    public final void dispatchYield$kotlinx_coroutines_core(@NotNull InterfaceC35450i interfaceC35450i, T t11) {
        this._state = t11;
        this.resumeMode = 1;
        this.dispatcher.dispatchYield(interfaceC35450i, this);
    }

    @Override // h50.InterfaceC33545c
    @Nullable
    public InterfaceC33545c getCallerFrame() {
        InterfaceC35446e<T> interfaceC35446e = this.continuation;
        if (interfaceC35446e instanceof InterfaceC33545c) {
            return (InterfaceC33545c) interfaceC35446e;
        }
        return null;
    }

    @Override // kotlin.coroutines.InterfaceC35446e
    @NotNull
    public InterfaceC35450i getContext() {
        return this.continuation.getContext();
    }

    public final boolean isReusable$kotlinx_coroutines_core() {
        return _reusableCancellableContinuation$FU.get(this) != null;
    }

    public final boolean postponeCancellation$kotlinx_coroutines_core(@NotNull Throwable th2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = _reusableCancellableContinuation$FU;
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            C37063p0 c37063p0 = C37056m.f137209b;
            if (C35645f0.m144267g(obj, c37063p0)) {
                if (C0995a.m1537a(_reusableCancellableContinuation$FU, this, c37063p0, th2)) {
                    return true;
                }
            } else {
                if (obj instanceof Throwable) {
                    return true;
                }
                if (C0995a.m1537a(_reusableCancellableContinuation$FU, this, obj, null)) {
                    return false;
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0029 A[DONT_GENERATE] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void resumeUndispatchedWith$kotlinx_coroutines_core(@NotNull Object obj) {
        InterfaceC35446e<T> interfaceC35446e = this.continuation;
        Object obj2 = this.countOrElement;
        InterfaceC35450i context = interfaceC35446e.getContext();
        Object objM152433c = ThreadContextKt.m152433c(context, obj2);
        C37103m3<?> c37103m3M151014g = objM152433c != ThreadContextKt.f137172a ? CoroutineContextKt.m151014g(interfaceC35446e, context, objM152433c) : null;
        try {
            this.continuation.resumeWith(obj);
            C35487h2 c35487h2 = C35487h2.f133515a;
        } finally {
            C35639c0.m144233d(1);
            if (c37103m3M151014g == null || c37103m3M151014g.m152690k0()) {
                ThreadContextKt.m152431a(context, objM152433c);
            }
            C35639c0.m144232c(1);
        }
    }

    @Override // kotlin.coroutines.InterfaceC35446e
    public void resumeWith(@NotNull Object obj) {
        InterfaceC35450i context = this.continuation.getContext();
        Object objM152354d = C37018h0.m152354d(obj, null, 1, null);
        if (this.dispatcher.isDispatchNeeded(context)) {
            this._state = objM152354d;
            this.resumeMode = 0;
            this.dispatcher.dispatch(context, this);
            return;
        }
        AbstractC37091k1 abstractC37091k1M151750b = C36855e3.f136889a.m151750b();
        if (abstractC37091k1M151750b.isUnconfinedLoopActive()) {
            this._state = objM152354d;
            this.resumeMode = 0;
            abstractC37091k1M151750b.dispatchUnconfined(this);
            return;
        }
        abstractC37091k1M151750b.incrementUseCount(true);
        try {
            InterfaceC35450i context2 = getContext();
            Object objM152433c = ThreadContextKt.m152433c(context2, this.countOrElement);
            try {
                this.continuation.resumeWith(obj);
                C35487h2 c35487h2 = C35487h2.f133515a;
                while (abstractC37091k1M151750b.processUnconfinedEvent()) {
                }
            } finally {
                ThreadContextKt.m152431a(context2, objM152433c);
            }
        } finally {
            try {
            } finally {
            }
        }
    }

    @Override // kotlinx.coroutines.AbstractC36779a1
    @Nullable
    public Object takeState$kotlinx_coroutines_core() {
        Object obj = this._state;
        this._state = C37056m.f137208a;
        return obj;
    }

    @NotNull
    public String toString() {
        return "DispatchedContinuation[" + this.dispatcher + ", " + C37125r0.m152750c(this.continuation) + ']';
    }

    @Nullable
    public final Throwable tryReleaseClaimedContinuation$kotlinx_coroutines_core(@NotNull InterfaceC37109o<?> interfaceC37109o) {
        C37063p0 c37063p0;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = _reusableCancellableContinuation$FU;
        do {
            Object obj = atomicReferenceFieldUpdater.get(this);
            c37063p0 = C37056m.f137209b;
            if (obj != c37063p0) {
                if (obj instanceof Throwable) {
                    if (C0995a.m1537a(_reusableCancellableContinuation$FU, this, obj, null)) {
                        return (Throwable) obj;
                    }
                    throw new IllegalArgumentException("Failed requirement.");
                }
                throw new IllegalStateException(("Inconsistent state " + obj).toString());
            }
        } while (!C0995a.m1537a(_reusableCancellableContinuation$FU, this, c37063p0, interfaceC37109o));
        return null;
    }

    private final void loop$atomicfu(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, InterfaceC39210l<Object, C35487h2> interfaceC39210l, Object obj) {
        while (true) {
            interfaceC39210l.invoke(atomicReferenceFieldUpdater.get(obj));
        }
    }

    public final void release$kotlinx_coroutines_core() {
        awaitReusability$kotlinx_coroutines_core();
        C37114p<?> reusableCancellableContinuation = getReusableCancellableContinuation();
        if (reusableCancellableContinuation != null) {
            reusableCancellableContinuation.detachChild$kotlinx_coroutines_core();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x008b A[Catch: all -> 0x0061, DONT_GENERATE, TryCatch #1 {all -> 0x0061, blocks: (B:10:0x0038, B:12:0x0046, B:14:0x004c, B:29:0x0091, B:17:0x0063, B:19:0x0073, B:23:0x0080, B:25:0x0085, B:28:0x008e, B:27:0x008b, B:34:0x00a2, B:36:0x00a7, B:39:0x00b0, B:40:0x00b3, B:38:0x00ad, B:22:0x0079), top: B:49:0x0038, inners: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void resumeCancellableWith$kotlinx_coroutines_core(@NotNull Object obj, @Nullable InterfaceC39210l<? super Throwable, C35487h2> interfaceC39210l) {
        InterfaceC36798c2 interfaceC36798c2;
        C37103m3<?> c37103m3M151014g;
        Object objM152353c = C37018h0.m152353c(obj, interfaceC39210l);
        if (this.dispatcher.isDispatchNeeded(getContext())) {
            this._state = objM152353c;
            this.resumeMode = 1;
            this.dispatcher.dispatch(getContext(), this);
            return;
        }
        AbstractC37091k1 abstractC37091k1M151750b = C36855e3.f136889a.m151750b();
        if (abstractC37091k1M151750b.isUnconfinedLoopActive()) {
            this._state = objM152353c;
            this.resumeMode = 1;
            abstractC37091k1M151750b.dispatchUnconfined(this);
            return;
        }
        abstractC37091k1M151750b.incrementUseCount(true);
        try {
            interfaceC36798c2 = (InterfaceC36798c2) getContext().get(InterfaceC36798c2.f136715y0);
        } catch (Throwable th2) {
            try {
                handleFatalException$kotlinx_coroutines_core(th2, null);
                C35639c0.m144233d(1);
            } catch (Throwable th3) {
                C35639c0.m144233d(1);
                abstractC37091k1M151750b.decrementUseCount(true);
                C35639c0.m144232c(1);
                throw th3;
            }
        }
        if (interfaceC36798c2 != null && !interfaceC36798c2.isActive()) {
            CancellationException cancellationException = interfaceC36798c2.getCancellationException();
            cancelCompletedResult$kotlinx_coroutines_core(objM152353c, cancellationException);
            Result.C35324a c35324a = Result.Companion;
            resumeWith(Result.m170506constructorimpl(C35328a1.m140684a(cancellationException)));
        } else {
            InterfaceC35446e<T> interfaceC35446e = this.continuation;
            Object obj2 = this.countOrElement;
            InterfaceC35450i context = interfaceC35446e.getContext();
            Object objM152433c = ThreadContextKt.m152433c(context, obj2);
            if (objM152433c != ThreadContextKt.f137172a) {
                c37103m3M151014g = CoroutineContextKt.m151014g(interfaceC35446e, context, objM152433c);
            } else {
                c37103m3M151014g = null;
            }
            try {
                this.continuation.resumeWith(obj);
                C35487h2 c35487h2 = C35487h2.f133515a;
                abstractC37091k1M151750b.decrementUseCount(true);
                C35639c0.m144232c(1);
            } finally {
                C35639c0.m144233d(1);
                if (c37103m3M151014g == null || c37103m3M151014g.m152690k0()) {
                    ThreadContextKt.m152431a(context, objM152433c);
                }
                C35639c0.m144232c(1);
            }
        }
        while (abstractC37091k1M151750b.processUnconfinedEvent()) {
        }
        C35639c0.m144233d(1);
        abstractC37091k1M151750b.decrementUseCount(true);
        C35639c0.m144232c(1);
    }

    public final boolean resumeCancelled$kotlinx_coroutines_core(@Nullable Object obj) {
        InterfaceC36798c2 interfaceC36798c2 = (InterfaceC36798c2) getContext().get(InterfaceC36798c2.f136715y0);
        if (interfaceC36798c2 != null && !interfaceC36798c2.isActive()) {
            CancellationException cancellationException = interfaceC36798c2.getCancellationException();
            cancelCompletedResult$kotlinx_coroutines_core(obj, cancellationException);
            Result.C35324a c35324a = Result.Companion;
            resumeWith(Result.m170506constructorimpl(C35328a1.m140684a(cancellationException)));
            return true;
        }
        return false;
    }

    public static /* synthetic */ void get_state$kotlinx_coroutines_core$annotations() {
    }

    @Override // kotlinx.coroutines.AbstractC36779a1
    @NotNull
    public InterfaceC35446e<T> getDelegate$kotlinx_coroutines_core() {
        return this;
    }
}
