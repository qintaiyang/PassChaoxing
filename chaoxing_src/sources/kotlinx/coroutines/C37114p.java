package kotlinx.coroutines;

import androidx.concurrent.futures.C0995a;
import h50.InterfaceC33545c;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.C35487h2;
import kotlin.InterfaceC36762y0;
import kotlin.KotlinNothingValueException;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.InterfaceC35450i;
import kotlin.coroutines.intrinsics.C35460b;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlinx.coroutines.InterfaceC36798c2;
import kotlinx.coroutines.internal.AbstractC37057m0;
import kotlinx.coroutines.internal.C37054l;
import kotlinx.coroutines.internal.C37063p0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p50.InterfaceC38925j;
import p50.InterfaceC38939x;
import q50.InterfaceC39199a;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nCancellableContinuationImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CancellableContinuationImpl.kt\nkotlinx/coroutines/CancellableContinuationImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 CancellableContinuationImpl.kt\nkotlinx/coroutines/CancellableContinuationImplKt\n+ 4 CompletionHandler.kt\nkotlinx/coroutines/CompletionHandlerKt\n+ 5 StackTraceRecovery.kt\nkotlinx/coroutines/internal/StackTraceRecoveryKt\n*L\n1#1,662:1\n230#1,2:666\n232#1,8:669\n230#1,10:677\n230#1,10:688\n1#2:663\n24#3:664\n24#3:665\n22#3:687\n21#3:698\n22#3,3:699\n21#3:702\n22#3,3:703\n22#3:711\n21#3,4:712\n22#4:668\n13#4:710\n61#5,2:706\n61#5,2:708\n61#5,2:716\n*S KotlinDebug\n*F\n+ 1 CancellableContinuationImpl.kt\nkotlinx/coroutines/CancellableContinuationImpl\n*L\n246#1:666,2\n246#1:669,8\n249#1:677,10\n254#1:688,10\n72#1:664\n158#1:665\n252#1:687\n277#1:698\n278#1:699,3\n287#1:702\n288#1:703,3\n389#1:711\n392#1:712,4\n246#1:668\n350#1:710\n329#1:706,2\n339#1:708,2\n613#1:716,2\n*E\n"})
@InterfaceC36762y0
/* renamed from: kotlinx.coroutines.p */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C37114p<T> extends AbstractC36779a1<T> implements InterfaceC37109o<T>, InterfaceC33545c, InterfaceC37113o3 {

    @InterfaceC38939x
    private volatile int _decisionAndIndex;

    @InterfaceC38939x
    @Nullable
    private volatile Object _parentHandle;

    @InterfaceC38939x
    @Nullable
    private volatile Object _state;

    @NotNull
    private final InterfaceC35450i context;

    @NotNull
    private final InterfaceC35446e<T> delegate;

    @NotNull
    private static final AtomicIntegerFieldUpdater _decisionAndIndex$FU = AtomicIntegerFieldUpdater.newUpdater(C37114p.class, "_decisionAndIndex");

    @NotNull
    private static final AtomicReferenceFieldUpdater _state$FU = AtomicReferenceFieldUpdater.newUpdater(C37114p.class, Object.class, "_state");

    @NotNull
    private static final AtomicReferenceFieldUpdater _parentHandle$FU = AtomicReferenceFieldUpdater.newUpdater(C37114p.class, Object.class, "_parentHandle");

    private final void loop$atomicfu(AtomicIntegerFieldUpdater atomicIntegerFieldUpdater, InterfaceC39210l<? super Integer, C35487h2> interfaceC39210l, Object obj) {
        while (true) {
            interfaceC39210l.invoke(Integer.valueOf(atomicIntegerFieldUpdater.get(obj)));
        }
    }

    private final boolean tryResume() {
        int i11;
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = _decisionAndIndex$FU;
        do {
            i11 = atomicIntegerFieldUpdater.get(this);
            int i12 = i11 >> 29;
            if (i12 != 0) {
                if (i12 == 1) {
                    return false;
                }
                throw new IllegalStateException("Already resumed");
            }
        } while (!_decisionAndIndex$FU.compareAndSet(this, i11, 1073741824 + (536870911 & i11)));
        return true;
    }

    public final void callCancelHandler(@NotNull AbstractC37099m abstractC37099m, @Nullable Throwable th2) {
        try {
            abstractC37099m.mo151744l(th2);
        } catch (Throwable th3) {
            C37095l0.m152673b(getContext(), new CompletionHandlerException("Exception in invokeOnCancellation handler for " + this, th3));
        }
    }

    @Override // h50.InterfaceC33545c
    @Nullable
    public StackTraceElement getStackTraceElement() {
        return null;
    }

    @Override // kotlinx.coroutines.InterfaceC37113o3
    public void invokeOnCancellation(@NotNull AbstractC37057m0<?> abstractC37057m0, int i11) {
        int i12;
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = _decisionAndIndex$FU;
        do {
            i12 = atomicIntegerFieldUpdater.get(this);
            if ((i12 & 536870911) != 536870911) {
                throw new IllegalStateException("invokeOnCancellation should be called at most once");
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i12, ((i12 >> 29) << 29) + i11));
        invokeOnCancellationImpl(abstractC37057m0);
    }

    private final Void alreadyResumedError(Object obj) {
        throw new IllegalStateException(("Already resumed, but proposed with update " + obj).toString());
    }

    private final void callSegmentOnCancellation(AbstractC37057m0<?> abstractC37057m0, Throwable th2) {
        int i11 = _decisionAndIndex$FU.get(this) & 536870911;
        if (i11 == 536870911) {
            throw new IllegalStateException("The index for Segment.onCancellation(..) is broken");
        }
        try {
            abstractC37057m0.mo151525q(i11, th2, getContext());
        } catch (Throwable th3) {
            C37095l0.m152673b(getContext(), new CompletionHandlerException("Exception in invokeOnCancellation handler for " + this, th3));
        }
    }

    private final InterfaceC37014g1 getParentHandle() {
        return (InterfaceC37014g1) _parentHandle$FU.get(this);
    }

    private final void invokeOnCancellationImpl(Object obj) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = _state$FU;
        while (true) {
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            if (!(obj2 instanceof C36827d)) {
                if (obj2 instanceof AbstractC37099m ? true : obj2 instanceof AbstractC37057m0) {
                    multipleHandlersError(obj, obj2);
                } else {
                    if (obj2 instanceof C36796c0) {
                        C36796c0 c36796c0 = (C36796c0) obj2;
                        if (!c36796c0.m151160b()) {
                            multipleHandlersError(obj, obj2);
                        }
                        if (obj2 instanceof C37168s) {
                            Throwable th2 = c36796c0.f136713a;
                            if (obj instanceof AbstractC37099m) {
                                callCancelHandler((AbstractC37099m) obj, th2);
                                return;
                            } else {
                                C35645f0.m144274n(obj, "null cannot be cast to non-null type kotlinx.coroutines.internal.Segment<*>");
                                callSegmentOnCancellation((AbstractC37057m0) obj, th2);
                                return;
                            }
                        }
                        return;
                    }
                    if (obj2 instanceof C36791b0) {
                        C36791b0 c36791b0 = (C36791b0) obj2;
                        if (c36791b0.f136701b != null) {
                            multipleHandlersError(obj, obj2);
                        }
                        if (obj instanceof AbstractC37057m0) {
                            return;
                        }
                        C35645f0.m144274n(obj, "null cannot be cast to non-null type kotlinx.coroutines.CancelHandler");
                        AbstractC37099m abstractC37099m = (AbstractC37099m) obj;
                        if (c36791b0.m151133h()) {
                            callCancelHandler(abstractC37099m, c36791b0.f136704e);
                            return;
                        } else {
                            if (C0995a.m1537a(_state$FU, this, obj2, C36791b0.m151126g(c36791b0, null, abstractC37099m, null, null, null, 29, null))) {
                                return;
                            }
                        }
                    } else {
                        if (obj instanceof AbstractC37057m0) {
                            return;
                        }
                        C35645f0.m144274n(obj, "null cannot be cast to non-null type kotlinx.coroutines.CancelHandler");
                        if (C0995a.m1537a(_state$FU, this, obj2, new C36791b0(obj2, (AbstractC37099m) obj, null, null, null, 28, null))) {
                            return;
                        }
                    }
                }
            } else if (C0995a.m1537a(_state$FU, this, obj2, obj)) {
                return;
            }
        }
    }

    private final boolean isReusable() {
        if (!C36792b1.m151138d(this.resumeMode)) {
            return false;
        }
        InterfaceC35446e<T> interfaceC35446e = this.delegate;
        C35645f0.m144274n(interfaceC35446e, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<*>");
        return ((C37054l) interfaceC35446e).isReusable$kotlinx_coroutines_core();
    }

    private final void loop$atomicfu(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, InterfaceC39210l<Object, C35487h2> interfaceC39210l, Object obj) {
        while (true) {
            interfaceC39210l.invoke(atomicReferenceFieldUpdater.get(obj));
        }
    }

    private final AbstractC37099m makeCancelHandler(InterfaceC39210l<? super Throwable, C35487h2> interfaceC39210l) {
        return interfaceC39210l instanceof AbstractC37099m ? (AbstractC37099m) interfaceC39210l : new C37243z1(interfaceC39210l);
    }

    private final void multipleHandlersError(Object obj, Object obj2) {
        throw new IllegalStateException(("It's prohibited to register multiple handlers, tried to register " + obj + ", already has " + obj2).toString());
    }

    private final void resumeImpl(Object obj, int i11, InterfaceC39210l<? super Throwable, C35487h2> interfaceC39210l) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = _state$FU;
        while (true) {
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            if (!(obj2 instanceof InterfaceC37122q2)) {
                Object obj3 = obj;
                InterfaceC39210l<? super Throwable, C35487h2> interfaceC39210l2 = interfaceC39210l;
                if (obj2 instanceof C37168s) {
                    C37168s c37168s = (C37168s) obj2;
                    if (c37168s.m152934c()) {
                        if (interfaceC39210l2 != null) {
                            callOnCancellation(interfaceC39210l2, c37168s.f136713a);
                            return;
                        }
                        return;
                    }
                }
                alreadyResumedError(obj3);
                throw new KotlinNothingValueException();
            }
            Object obj4 = obj;
            int i12 = i11;
            InterfaceC39210l<? super Throwable, C35487h2> interfaceC39210l3 = interfaceC39210l;
            if (C0995a.m1537a(_state$FU, this, obj2, resumedState((InterfaceC37122q2) obj2, obj4, i12, interfaceC39210l3, null))) {
                detachChildIfNonResuable();
                dispatchResume(i12);
                return;
            } else {
                obj = obj4;
                i11 = i12;
                interfaceC39210l = interfaceC39210l3;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void resumeImpl$default(C37114p c37114p, Object obj, int i11, InterfaceC39210l interfaceC39210l, int i12, Object obj2) {
        if (obj2 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: resumeImpl");
        }
        if ((i12 & 4) != 0) {
            interfaceC39210l = null;
        }
        c37114p.resumeImpl(obj, i11, interfaceC39210l);
    }

    private final Object resumedState(InterfaceC37122q2 interfaceC37122q2, Object obj, int i11, InterfaceC39210l<? super Throwable, C35487h2> interfaceC39210l, Object obj2) {
        if (obj instanceof C36796c0) {
            return obj;
        }
        if ((C36792b1.m151137c(i11) || obj2 != null) && !(interfaceC39210l == null && !(interfaceC37122q2 instanceof AbstractC37099m) && obj2 == null)) {
            return new C36791b0(obj, interfaceC37122q2 instanceof AbstractC37099m ? (AbstractC37099m) interfaceC37122q2 : null, interfaceC39210l, obj2, null, 16, null);
        }
        return obj;
    }

    private final C37063p0 tryResumeImpl(Object obj, Object obj2, InterfaceC39210l<? super Throwable, C35487h2> interfaceC39210l) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = _state$FU;
        while (true) {
            Object obj3 = atomicReferenceFieldUpdater.get(this);
            if (!(obj3 instanceof InterfaceC37122q2)) {
                Object obj4 = obj2;
                if ((obj3 instanceof C36791b0) && obj4 != null && ((C36791b0) obj3).f136703d == obj4) {
                    return C37119q.f137317g;
                }
                return null;
            }
            Object obj5 = obj;
            Object obj6 = obj2;
            InterfaceC39210l<? super Throwable, C35487h2> interfaceC39210l2 = interfaceC39210l;
            if (C0995a.m1537a(_state$FU, this, obj3, resumedState((InterfaceC37122q2) obj3, obj5, this.resumeMode, interfaceC39210l2, obj6))) {
                detachChildIfNonResuable();
                return C37119q.f137317g;
            }
            obj = obj5;
            interfaceC39210l = interfaceC39210l2;
            obj2 = obj6;
        }
    }

    private final boolean trySuspend() {
        int i11;
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = _decisionAndIndex$FU;
        do {
            i11 = atomicIntegerFieldUpdater.get(this);
            int i12 = i11 >> 29;
            if (i12 != 0) {
                if (i12 == 2) {
                    return false;
                }
                throw new IllegalStateException("Already suspended");
            }
        } while (!_decisionAndIndex$FU.compareAndSet(this, i11, 536870912 + (536870911 & i11)));
        return true;
    }

    @Override // kotlinx.coroutines.InterfaceC37109o
    public boolean cancel(@Nullable Throwable th2) {
        Object obj;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = _state$FU;
        do {
            obj = atomicReferenceFieldUpdater.get(this);
            if (!(obj instanceof InterfaceC37122q2)) {
                return false;
            }
        } while (!C0995a.m1537a(_state$FU, this, obj, new C37168s(this, th2, (obj instanceof AbstractC37099m) || (obj instanceof AbstractC37057m0))));
        InterfaceC37122q2 interfaceC37122q2 = (InterfaceC37122q2) obj;
        if (interfaceC37122q2 instanceof AbstractC37099m) {
            callCancelHandler((AbstractC37099m) obj, th2);
        } else if (interfaceC37122q2 instanceof AbstractC37057m0) {
            callSegmentOnCancellation((AbstractC37057m0) obj, th2);
        }
        detachChildIfNonResuable();
        dispatchResume(this.resumeMode);
        return true;
    }

    @Override // kotlinx.coroutines.AbstractC36779a1
    public void cancelCompletedResult$kotlinx_coroutines_core(@Nullable Object obj, @NotNull Throwable th2) {
        Throwable th3;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = _state$FU;
        while (true) {
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            if (obj2 instanceof InterfaceC37122q2) {
                throw new IllegalStateException("Not completed");
            }
            if (obj2 instanceof C36796c0) {
                return;
            }
            if (obj2 instanceof C36791b0) {
                C36791b0 c36791b0 = (C36791b0) obj2;
                if (c36791b0.m151133h()) {
                    throw new IllegalStateException("Must be called at most once");
                }
                Throwable th4 = th2;
                th3 = th4;
                if (C0995a.m1537a(_state$FU, this, obj2, C36791b0.m151126g(c36791b0, null, null, null, null, th4, 15, null))) {
                    c36791b0.m151134i(this, th3);
                    return;
                }
            } else {
                th3 = th2;
                if (C0995a.m1537a(_state$FU, this, obj2, new C36791b0(obj2, null, null, null, th3, 14, null))) {
                    return;
                }
            }
            th2 = th3;
        }
    }

    @Override // kotlinx.coroutines.InterfaceC37109o
    public void completeResume(@NotNull Object obj) {
        dispatchResume(this.resumeMode);
    }

    @Override // h50.InterfaceC33545c
    @Nullable
    public InterfaceC33545c getCallerFrame() {
        InterfaceC35446e<T> interfaceC35446e = this.delegate;
        if (interfaceC35446e instanceof InterfaceC33545c) {
            return (InterfaceC33545c) interfaceC35446e;
        }
        return null;
    }

    @Override // kotlin.coroutines.InterfaceC35446e
    @NotNull
    public InterfaceC35450i getContext() {
        return this.context;
    }

    @Override // kotlinx.coroutines.AbstractC36779a1
    @NotNull
    public final InterfaceC35446e<T> getDelegate$kotlinx_coroutines_core() {
        return this.delegate;
    }

    @Nullable
    public final Object getState$kotlinx_coroutines_core() {
        return _state$FU.get(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.coroutines.AbstractC36779a1
    public <T> T getSuccessfulResult$kotlinx_coroutines_core(@Nullable Object obj) {
        return obj instanceof C36791b0 ? (T) ((C36791b0) obj).f136700a : obj;
    }

    @NotNull
    public String nameString() {
        return "CancellableContinuation";
    }

    public final void releaseClaimedReusableContinuation$kotlinx_coroutines_core() {
        Throwable thTryReleaseClaimedContinuation$kotlinx_coroutines_core;
        InterfaceC35446e<T> interfaceC35446e = this.delegate;
        C37054l c37054l = interfaceC35446e instanceof C37054l ? (C37054l) interfaceC35446e : null;
        if (c37054l == null || (thTryReleaseClaimedContinuation$kotlinx_coroutines_core = c37054l.tryReleaseClaimedContinuation$kotlinx_coroutines_core(this)) == null) {
            return;
        }
        detachChild$kotlinx_coroutines_core();
        cancel(thTryReleaseClaimedContinuation$kotlinx_coroutines_core);
    }

    @InterfaceC38925j(name = "resetStateReusable")
    public final boolean resetStateReusable() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = _state$FU;
        Object obj = atomicReferenceFieldUpdater.get(this);
        if ((obj instanceof C36791b0) && ((C36791b0) obj).f136703d != null) {
            detachChild$kotlinx_coroutines_core();
            return false;
        }
        _decisionAndIndex$FU.set(this, 536870911);
        atomicReferenceFieldUpdater.set(this, C36827d.f136811a);
        return true;
    }

    @Override // kotlinx.coroutines.InterfaceC37109o
    public void resume(T t11, @Nullable InterfaceC39210l<? super Throwable, C35487h2> interfaceC39210l) {
        resumeImpl(t11, this.resumeMode, interfaceC39210l);
    }

    @Override // kotlinx.coroutines.InterfaceC37109o
    public void resumeUndispatched(@NotNull CoroutineDispatcher coroutineDispatcher, T t11) {
        InterfaceC35446e<T> interfaceC35446e = this.delegate;
        C37054l c37054l = interfaceC35446e instanceof C37054l ? (C37054l) interfaceC35446e : null;
        resumeImpl$default(this, t11, (c37054l != null ? c37054l.dispatcher : null) == coroutineDispatcher ? 4 : this.resumeMode, null, 4, null);
    }

    @Override // kotlinx.coroutines.InterfaceC37109o
    public void resumeUndispatchedWithException(@NotNull CoroutineDispatcher coroutineDispatcher, @NotNull Throwable th2) {
        InterfaceC35446e<T> interfaceC35446e = this.delegate;
        C37054l c37054l = interfaceC35446e instanceof C37054l ? (C37054l) interfaceC35446e : null;
        resumeImpl$default(this, new C36796c0(th2, false, 2, null), (c37054l != null ? c37054l.dispatcher : null) == coroutineDispatcher ? 4 : this.resumeMode, null, 4, null);
    }

    @NotNull
    public String toString() {
        return nameString() + '(' + C37125r0.m152750c(this.delegate) + "){" + getStateDebugRepresentation() + "}@" + C37125r0.m152749b(this);
    }

    @Override // kotlinx.coroutines.InterfaceC37109o
    @Nullable
    public Object tryResumeWithException(@NotNull Throwable th2) {
        return tryResumeImpl(new C36796c0(th2, false, 2, null), null, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C37114p(@NotNull InterfaceC35446e<? super T> interfaceC35446e, int i11) {
        super(i11);
        this.delegate = interfaceC35446e;
        this.context = interfaceC35446e.getContext();
        this._decisionAndIndex = 536870911;
        this._state = C36827d.f136811a;
    }

    private final void callCancelHandlerSafely(InterfaceC39199a<C35487h2> interfaceC39199a) {
        try {
            interfaceC39199a.invoke();
        } catch (Throwable th2) {
            C37095l0.m152673b(getContext(), new CompletionHandlerException("Exception in invokeOnCancellation handler for " + this, th2));
        }
    }

    private final boolean cancelLater(Throwable th2) {
        if (!isReusable()) {
            return false;
        }
        InterfaceC35446e<T> interfaceC35446e = this.delegate;
        C35645f0.m144274n(interfaceC35446e, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<*>");
        return ((C37054l) interfaceC35446e).postponeCancellation$kotlinx_coroutines_core(th2);
    }

    private final void detachChildIfNonResuable() {
        if (!isReusable()) {
            detachChild$kotlinx_coroutines_core();
        }
    }

    private final void dispatchResume(int i11) {
        if (tryResume()) {
            return;
        }
        C36792b1.m151135a(this, i11);
    }

    private final String getStateDebugRepresentation() {
        Object state$kotlinx_coroutines_core = getState$kotlinx_coroutines_core();
        if (state$kotlinx_coroutines_core instanceof InterfaceC37122q2) {
            return "Active";
        }
        if (state$kotlinx_coroutines_core instanceof C37168s) {
            return "Cancelled";
        }
        return "Completed";
    }

    private final InterfaceC37014g1 installParentHandle() {
        InterfaceC36798c2 interfaceC36798c2 = (InterfaceC36798c2) getContext().get(InterfaceC36798c2.f136715y0);
        if (interfaceC36798c2 == null) {
            return null;
        }
        InterfaceC37014g1 interfaceC37014g1M151167g = InterfaceC36798c2.a.m151167g(interfaceC36798c2, true, false, new C37217t(this), 2, null);
        C0995a.m1537a(_parentHandle$FU, this, null, interfaceC37014g1M151167g);
        return interfaceC37014g1M151167g;
    }

    private final void update$atomicfu(AtomicIntegerFieldUpdater atomicIntegerFieldUpdater, InterfaceC39210l<? super Integer, Integer> interfaceC39210l, Object obj) {
        int i11;
        do {
            i11 = atomicIntegerFieldUpdater.get(obj);
        } while (!atomicIntegerFieldUpdater.compareAndSet(obj, i11, interfaceC39210l.invoke(Integer.valueOf(i11)).intValue()));
    }

    public final void callOnCancellation(@NotNull InterfaceC39210l<? super Throwable, C35487h2> interfaceC39210l, @NotNull Throwable th2) {
        try {
            interfaceC39210l.invoke(th2);
        } catch (Throwable th3) {
            C37095l0.m152673b(getContext(), new CompletionHandlerException("Exception in resume onCancellation handler for " + this, th3));
        }
    }

    public final void detachChild$kotlinx_coroutines_core() {
        InterfaceC37014g1 parentHandle = getParentHandle();
        if (parentHandle == null) {
            return;
        }
        parentHandle.dispose();
        _parentHandle$FU.set(this, C37117p2.f137308a);
    }

    @NotNull
    public Throwable getContinuationCancellationCause(@NotNull InterfaceC36798c2 interfaceC36798c2) {
        return interfaceC36798c2.getCancellationException();
    }

    @Override // kotlinx.coroutines.AbstractC36779a1
    @Nullable
    public Throwable getExceptionalResult$kotlinx_coroutines_core(@Nullable Object obj) {
        Throwable exceptionalResult$kotlinx_coroutines_core = super.getExceptionalResult$kotlinx_coroutines_core(obj);
        if (exceptionalResult$kotlinx_coroutines_core != null) {
            return exceptionalResult$kotlinx_coroutines_core;
        }
        return null;
    }

    @InterfaceC36762y0
    @Nullable
    public final Object getResult() {
        InterfaceC36798c2 interfaceC36798c2;
        boolean zIsReusable = isReusable();
        if (trySuspend()) {
            if (getParentHandle() == null) {
                installParentHandle();
            }
            if (zIsReusable) {
                releaseClaimedReusableContinuation$kotlinx_coroutines_core();
            }
            return C35460b.m143544l();
        }
        if (zIsReusable) {
            releaseClaimedReusableContinuation$kotlinx_coroutines_core();
        }
        Object state$kotlinx_coroutines_core = getState$kotlinx_coroutines_core();
        if (!(state$kotlinx_coroutines_core instanceof C36796c0)) {
            if (C36792b1.m151137c(this.resumeMode) && (interfaceC36798c2 = (InterfaceC36798c2) getContext().get(InterfaceC36798c2.f136715y0)) != null && !interfaceC36798c2.isActive()) {
                CancellationException cancellationException = interfaceC36798c2.getCancellationException();
                cancelCompletedResult$kotlinx_coroutines_core(state$kotlinx_coroutines_core, cancellationException);
                throw cancellationException;
            }
            return getSuccessfulResult$kotlinx_coroutines_core(state$kotlinx_coroutines_core);
        }
        throw ((C36796c0) state$kotlinx_coroutines_core).f136713a;
    }

    @Override // kotlinx.coroutines.InterfaceC37109o
    public void initCancellability() {
        InterfaceC37014g1 interfaceC37014g1InstallParentHandle = installParentHandle();
        if (interfaceC37014g1InstallParentHandle != null && isCompleted()) {
            interfaceC37014g1InstallParentHandle.dispose();
            _parentHandle$FU.set(this, C37117p2.f137308a);
        }
    }

    @Override // kotlinx.coroutines.InterfaceC37109o
    public boolean isActive() {
        return getState$kotlinx_coroutines_core() instanceof InterfaceC37122q2;
    }

    @Override // kotlinx.coroutines.InterfaceC37109o
    public boolean isCancelled() {
        return getState$kotlinx_coroutines_core() instanceof C37168s;
    }

    @Override // kotlinx.coroutines.InterfaceC37109o
    public boolean isCompleted() {
        return !(getState$kotlinx_coroutines_core() instanceof InterfaceC37122q2);
    }

    public final void parentCancelled$kotlinx_coroutines_core(@NotNull Throwable th2) {
        if (cancelLater(th2)) {
            return;
        }
        cancel(th2);
        detachChildIfNonResuable();
    }

    @Override // kotlin.coroutines.InterfaceC35446e
    public void resumeWith(@NotNull Object obj) {
        resumeImpl$default(this, C37018h0.m152352b(obj, this), this.resumeMode, null, 4, null);
    }

    @Override // kotlinx.coroutines.AbstractC36779a1
    @Nullable
    public Object takeState$kotlinx_coroutines_core() {
        return getState$kotlinx_coroutines_core();
    }

    @Override // kotlinx.coroutines.InterfaceC37109o
    public void invokeOnCancellation(@NotNull InterfaceC39210l<? super Throwable, C35487h2> interfaceC39210l) {
        invokeOnCancellationImpl(makeCancelHandler(interfaceC39210l));
    }

    @Override // kotlinx.coroutines.InterfaceC37109o
    @Nullable
    public Object tryResume(T t11, @Nullable Object obj) {
        return tryResumeImpl(t11, obj, null);
    }

    private final void callCancelHandler(InterfaceC39210l<? super Throwable, C35487h2> interfaceC39210l, Throwable th2) {
        try {
            interfaceC39210l.invoke(th2);
        } catch (Throwable th3) {
            C37095l0.m152673b(getContext(), new CompletionHandlerException("Exception in invokeOnCancellation handler for " + this, th3));
        }
    }

    @Override // kotlinx.coroutines.InterfaceC37109o
    @Nullable
    public Object tryResume(T t11, @Nullable Object obj, @Nullable InterfaceC39210l<? super Throwable, C35487h2> interfaceC39210l) {
        return tryResumeImpl(t11, obj, interfaceC39210l);
    }
}
