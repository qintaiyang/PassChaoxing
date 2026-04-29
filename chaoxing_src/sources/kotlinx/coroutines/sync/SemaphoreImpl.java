package kotlinx.coroutines.sync;

import androidx.concurrent.futures.C0995a;
import e50.C32727a;
import h50.C33548f;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.C35487h2;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.intrinsics.C35460b;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlinx.coroutines.C37114p;
import kotlinx.coroutines.C37124r;
import kotlinx.coroutines.InterfaceC37109o;
import kotlinx.coroutines.InterfaceC37113o3;
import kotlinx.coroutines.internal.AbstractC37057m0;
import kotlinx.coroutines.internal.C37042f;
import kotlinx.coroutines.internal.C37059n0;
import kotlinx.coroutines.selects.InterfaceC37204j;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p50.InterfaceC38939x;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nSemaphore.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Semaphore.kt\nkotlinx/coroutines/sync/SemaphoreImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n+ 4 ConcurrentLinkedList.kt\nkotlinx/coroutines/internal/ConcurrentLinkedListKt\n+ 5 Semaphore.kt\nkotlinx/coroutines/sync/SemaphoreSegment\n*L\n1#1,397:1\n205#1,10:411\n205#1,10:421\n1#2:398\n332#3,12:399\n72#4,3:431\n46#4,8:434\n72#4,3:445\n46#4,8:448\n375#5:442\n375#5:443\n367#5:444\n378#5:456\n367#5:457\n375#5:458\n*S KotlinDebug\n*F\n+ 1 Semaphore.kt\nkotlinx/coroutines/sync/SemaphoreImpl\n*L\n197#1:411,10\n221#1:421,10\n187#1:399,12\n289#1:431,3\n289#1:434,8\n322#1:445,3\n322#1:448,8\n293#1:442\n299#1:443\n313#1:444\n328#1:456\n334#1:457\n337#1:458\n*E\n"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class SemaphoreImpl implements InterfaceC37215b {

    /* renamed from: c */
    @NotNull
    public static final AtomicReferenceFieldUpdater f137551c = AtomicReferenceFieldUpdater.newUpdater(SemaphoreImpl.class, Object.class, "head");

    /* renamed from: d */
    @NotNull
    public static final AtomicLongFieldUpdater f137552d = AtomicLongFieldUpdater.newUpdater(SemaphoreImpl.class, "deqIdx");

    /* renamed from: e */
    @NotNull
    public static final AtomicReferenceFieldUpdater f137553e = AtomicReferenceFieldUpdater.newUpdater(SemaphoreImpl.class, Object.class, "tail");

    /* renamed from: f */
    @NotNull
    public static final AtomicLongFieldUpdater f137554f = AtomicLongFieldUpdater.newUpdater(SemaphoreImpl.class, "enqIdx");

    /* renamed from: g */
    @NotNull
    public static final AtomicIntegerFieldUpdater f137555g = AtomicIntegerFieldUpdater.newUpdater(SemaphoreImpl.class, "_availablePermits");

    @InterfaceC38939x
    private volatile int _availablePermits;

    /* renamed from: a */
    public final int f137556a;

    /* renamed from: b */
    @NotNull
    public final InterfaceC39210l<Throwable, C35487h2> f137557b;

    @InterfaceC38939x
    private volatile long deqIdx;

    @InterfaceC38939x
    private volatile long enqIdx;

    @InterfaceC38939x
    @Nullable
    private volatile Object head;

    @InterfaceC38939x
    @Nullable
    private volatile Object tail;

    @Override // kotlinx.coroutines.sync.InterfaceC37215b
    /* renamed from: a */
    public boolean mo153121a() {
        while (true) {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f137555g;
            int i11 = atomicIntegerFieldUpdater.get(this);
            if (i11 > this.f137556a) {
                m153128k();
            } else {
                if (i11 <= 0) {
                    return false;
                }
                if (atomicIntegerFieldUpdater.compareAndSet(this, i11, i11 - 1)) {
                    return true;
                }
            }
        }
    }

    @Override // kotlinx.coroutines.sync.InterfaceC37215b
    /* renamed from: b */
    public int mo153122b() {
        return Math.max(f137555g.get(this), 0);
    }

    /* renamed from: j */
    public final boolean m153127j(InterfaceC37113o3 interfaceC37113o3) {
        Object objM152463g;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f137553e;
        C37216c c37216c = (C37216c) atomicReferenceFieldUpdater.get(this);
        long andIncrement = f137554f.getAndIncrement(this);
        SemaphoreImpl$addAcquireToQueue$createNewSegment$1 semaphoreImpl$addAcquireToQueue$createNewSegment$1 = SemaphoreImpl$addAcquireToQueue$createNewSegment$1.INSTANCE;
        long j11 = andIncrement / SemaphoreKt.f137563f;
        loop0: while (true) {
            objM152463g = C37042f.m152463g(c37216c, j11, semaphoreImpl$addAcquireToQueue$createNewSegment$1);
            if (!C37059n0.m152521h(objM152463g)) {
                AbstractC37057m0 abstractC37057m0M152519f = C37059n0.m152519f(objM152463g);
                while (true) {
                    AbstractC37057m0 abstractC37057m0 = (AbstractC37057m0) atomicReferenceFieldUpdater.get(this);
                    if (abstractC37057m0.f137211c >= abstractC37057m0M152519f.f137211c) {
                        break loop0;
                    }
                    if (!abstractC37057m0M152519f.m152505s()) {
                        break;
                    }
                    if (C0995a.m1537a(atomicReferenceFieldUpdater, this, abstractC37057m0, abstractC37057m0M152519f)) {
                        if (abstractC37057m0.m152503o()) {
                            abstractC37057m0.m152486l();
                        }
                    } else if (abstractC37057m0M152519f.m152503o()) {
                        abstractC37057m0M152519f.m152486l();
                    }
                }
            } else {
                break;
            }
        }
        C37216c c37216c2 = (C37216c) C37059n0.m152519f(objM152463g);
        int i11 = (int) (andIncrement % SemaphoreKt.f137563f);
        if (C32727a.m133099a(c37216c2.m153151v(), i11, null, interfaceC37113o3)) {
            interfaceC37113o3.invokeOnCancellation(c37216c2, i11);
            return true;
        }
        if (!C32727a.m133099a(c37216c2.m153151v(), i11, SemaphoreKt.f137559b, SemaphoreKt.f137560c)) {
            return false;
        }
        if (interfaceC37113o3 instanceof InterfaceC37109o) {
            C35645f0.m144274n(interfaceC37113o3, "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuation<kotlin.Unit>");
            ((InterfaceC37109o) interfaceC37113o3).resume(C35487h2.f133515a, this.f137557b);
        } else {
            if (!(interfaceC37113o3 instanceof InterfaceC37204j)) {
                throw new IllegalStateException(("unexpected: " + interfaceC37113o3).toString());
            }
            ((InterfaceC37204j) interfaceC37113o3).mo153043g(C35487h2.f133515a);
        }
        return true;
    }

    /* renamed from: k */
    public final void m153128k() {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i11;
        int i12;
        do {
            atomicIntegerFieldUpdater = f137555g;
            i11 = atomicIntegerFieldUpdater.get(this);
            i12 = this.f137556a;
            if (i11 <= i12) {
                return;
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i11, i12));
    }

    /* renamed from: l */
    public final int m153129l() {
        int andDecrement;
        do {
            andDecrement = f137555g.getAndDecrement(this);
        } while (andDecrement > this.f137556a);
        return andDecrement;
    }

    /* renamed from: n */
    public final boolean m153131n(Object obj) {
        if (!(obj instanceof InterfaceC37109o)) {
            if (obj instanceof InterfaceC37204j) {
                return ((InterfaceC37204j) obj).mo153046k(this, C35487h2.f133515a);
            }
            throw new IllegalStateException(("unexpected: " + obj).toString());
        }
        C35645f0.m144274n(obj, "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuation<kotlin.Unit>");
        InterfaceC37109o interfaceC37109o = (InterfaceC37109o) obj;
        Object objTryResume = interfaceC37109o.tryResume(C35487h2.f133515a, null, this.f137557b);
        if (objTryResume == null) {
            return false;
        }
        interfaceC37109o.completeResume(objTryResume);
        return true;
    }

    /* renamed from: o */
    public final boolean m153132o() {
        Object objM152463g;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f137551c;
        C37216c c37216c = (C37216c) atomicReferenceFieldUpdater.get(this);
        long andIncrement = f137552d.getAndIncrement(this);
        long j11 = andIncrement / SemaphoreKt.f137563f;
        SemaphoreImpl$tryResumeNextFromQueue$createNewSegment$1 semaphoreImpl$tryResumeNextFromQueue$createNewSegment$1 = SemaphoreImpl$tryResumeNextFromQueue$createNewSegment$1.INSTANCE;
        loop0: while (true) {
            objM152463g = C37042f.m152463g(c37216c, j11, semaphoreImpl$tryResumeNextFromQueue$createNewSegment$1);
            if (C37059n0.m152521h(objM152463g)) {
                break;
            }
            AbstractC37057m0 abstractC37057m0M152519f = C37059n0.m152519f(objM152463g);
            while (true) {
                AbstractC37057m0 abstractC37057m0 = (AbstractC37057m0) atomicReferenceFieldUpdater.get(this);
                if (abstractC37057m0.f137211c >= abstractC37057m0M152519f.f137211c) {
                    break loop0;
                }
                if (!abstractC37057m0M152519f.m152505s()) {
                    break;
                }
                if (C0995a.m1537a(atomicReferenceFieldUpdater, this, abstractC37057m0, abstractC37057m0M152519f)) {
                    if (abstractC37057m0.m152503o()) {
                        abstractC37057m0.m152486l();
                    }
                } else if (abstractC37057m0M152519f.m152503o()) {
                    abstractC37057m0M152519f.m152486l();
                }
            }
        }
        C37216c c37216c2 = (C37216c) C37059n0.m152519f(objM152463g);
        c37216c2.m152476b();
        if (c37216c2.f137211c > j11) {
            return false;
        }
        int i11 = (int) (andIncrement % SemaphoreKt.f137563f);
        Object andSet = c37216c2.m153151v().getAndSet(i11, SemaphoreKt.f137559b);
        if (andSet != null) {
            if (andSet == SemaphoreKt.f137562e) {
                return false;
            }
            return m153131n(andSet);
        }
        int i12 = SemaphoreKt.f137558a;
        for (int i13 = 0; i13 < i12; i13++) {
            if (c37216c2.m153151v().get(i11) == SemaphoreKt.f137560c) {
                return true;
            }
        }
        return !C32727a.m133099a(c37216c2.m153151v(), i11, SemaphoreKt.f137559b, SemaphoreKt.f137561d);
    }

    @Override // kotlinx.coroutines.sync.InterfaceC37215b
    public void release() {
        do {
            int andIncrement = f137555g.getAndIncrement(this);
            if (andIncrement >= this.f137556a) {
                m153128k();
                throw new IllegalStateException(("The number of released permits cannot be greater than " + this.f137556a).toString());
            }
            if (andIncrement >= 0) {
                return;
            }
        } while (!m153132o());
    }

    public SemaphoreImpl(int i11, int i12) {
        this.f137556a = i11;
        if (i11 > 0) {
            if (i12 >= 0 && i12 <= i11) {
                C37216c c37216c = new C37216c(0L, null, 2);
                this.head = c37216c;
                this.tail = c37216c;
                this._availablePermits = i11 - i12;
                this.f137557b = new InterfaceC39210l<Throwable, C35487h2>() { // from class: kotlinx.coroutines.sync.SemaphoreImpl$onCancellationRelease$1
                    @Override // q50.InterfaceC39210l
                    public /* bridge */ /* synthetic */ C35487h2 invoke(Throwable th2) {
                        invoke2(th2);
                        return C35487h2.f133515a;
                    }

                    {
                        super(1);
                    }

                    /* renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(@NotNull Throwable th2) {
                        this.this$0.release();
                    }
                };
                return;
            }
            throw new IllegalArgumentException(("The number of acquired permits should be in 0.." + i11).toString());
        }
        throw new IllegalArgumentException(("Semaphore should have at least 1 permit, but had " + i11).toString());
    }

    /* renamed from: h */
    public static /* synthetic */ Object m153120h(SemaphoreImpl semaphoreImpl, InterfaceC35446e<? super C35487h2> interfaceC35446e) {
        if (semaphoreImpl.m153129l() > 0) {
            return C35487h2.f133515a;
        }
        Object objM153126i = semaphoreImpl.m153126i(interfaceC35446e);
        if (objM153126i == C35460b.m143544l()) {
            return objM153126i;
        }
        return C35487h2.f133515a;
    }

    @Override // kotlinx.coroutines.sync.InterfaceC37215b
    @Nullable
    /* renamed from: c */
    public Object mo153123c(@NotNull InterfaceC35446e<? super C35487h2> interfaceC35446e) {
        return m153120h(this, interfaceC35446e);
    }

    /* renamed from: f */
    public final <W> void m153124f(W w11, InterfaceC39210l<? super W, Boolean> interfaceC39210l, InterfaceC39210l<? super W, C35487h2> interfaceC39210l2) {
        while (m153129l() <= 0) {
            if (interfaceC39210l.invoke(w11).booleanValue()) {
                return;
            }
        }
        interfaceC39210l2.invoke(w11);
    }

    /* renamed from: g */
    public final void m153125g(@NotNull InterfaceC37109o<? super C35487h2> interfaceC37109o) {
        while (m153129l() <= 0) {
            C35645f0.m144274n(interfaceC37109o, "null cannot be cast to non-null type kotlinx.coroutines.Waiter");
            if (m153127j((InterfaceC37113o3) interfaceC37109o)) {
                return;
            }
        }
        interfaceC37109o.resume(C35487h2.f133515a, this.f137557b);
    }

    /* renamed from: i */
    public final Object m153126i(InterfaceC35446e<? super C35487h2> interfaceC35446e) {
        C37114p c37114pM152743b = C37124r.m152743b(IntrinsicsKt__IntrinsicsJvmKt.m143537e(interfaceC35446e));
        try {
            if (!m153127j(c37114pM152743b)) {
                m153125g(c37114pM152743b);
            }
            Object result = c37114pM152743b.getResult();
            if (result == C35460b.m143544l()) {
                C33548f.m135800c(interfaceC35446e);
            }
            if (result == C35460b.m143544l()) {
                return result;
            }
            return C35487h2.f133515a;
        } catch (Throwable th2) {
            c37114pM152743b.releaseClaimedReusableContinuation$kotlinx_coroutines_core();
            throw th2;
        }
    }

    /* renamed from: m */
    public final void m153130m(@NotNull InterfaceC37204j<?> interfaceC37204j, @Nullable Object obj) {
        while (m153129l() <= 0) {
            C35645f0.m144274n(interfaceC37204j, "null cannot be cast to non-null type kotlinx.coroutines.Waiter");
            if (m153127j((InterfaceC37113o3) interfaceC37204j)) {
                return;
            }
        }
        interfaceC37204j.mo153043g(C35487h2.f133515a);
    }
}
