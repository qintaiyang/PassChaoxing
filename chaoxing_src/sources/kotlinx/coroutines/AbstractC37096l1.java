package kotlinx.coroutines;

import androidx.concurrent.futures.C0995a;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.C35487h2;
import kotlin.DeprecationLevel;
import kotlin.InterfaceC35700o;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.InterfaceC35450i;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlinx.coroutines.InterfaceC37230w0;
import kotlinx.coroutines.internal.C37080y;
import kotlinx.coroutines.internal.C37081y0;
import kotlinx.coroutines.internal.InterfaceC37083z0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p50.InterfaceC38922g;
import p50.InterfaceC38939x;
import q50.InterfaceC39210l;
import y50.C41577u;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nEventLoop.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EventLoop.common.kt\nkotlinx/coroutines/EventLoopImplBase\n+ 2 ThreadSafeHeap.kt\nkotlinx/coroutines/internal/ThreadSafeHeap\n+ 3 Synchronized.common.kt\nkotlinx/coroutines/internal/Synchronized_commonKt\n+ 4 Synchronized.kt\nkotlinx/coroutines/internal/SynchronizedKt\n+ 5 EventLoop.kt\nkotlinx/coroutines/EventLoopKt\n+ 6 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,543:1\n60#2:544\n61#2,7:550\n28#3,4:545\n20#4:549\n56#5:557\n1#6:558\n*S KotlinDebug\n*F\n+ 1 EventLoop.common.kt\nkotlinx/coroutines/EventLoopImplBase\n*L\n269#1:544\n269#1:550,7\n269#1:545,4\n269#1:549\n280#1:557\n*E\n"})
/* renamed from: kotlinx.coroutines.l1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public abstract class AbstractC37096l1 extends AbstractC37101m1 implements InterfaceC37230w0 {

    @InterfaceC38939x
    @Nullable
    private volatile Object _delayed;

    @InterfaceC38939x
    private volatile int _isCompleted = 0;

    @InterfaceC38939x
    @Nullable
    private volatile Object _queue;

    @NotNull
    private static final AtomicReferenceFieldUpdater _queue$FU = AtomicReferenceFieldUpdater.newUpdater(AbstractC37096l1.class, Object.class, "_queue");

    @NotNull
    private static final AtomicReferenceFieldUpdater _delayed$FU = AtomicReferenceFieldUpdater.newUpdater(AbstractC37096l1.class, Object.class, "_delayed");

    @NotNull
    private static final AtomicIntegerFieldUpdater _isCompleted$FU = AtomicIntegerFieldUpdater.newUpdater(AbstractC37096l1.class, "_isCompleted");

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35673t0({"SMAP\nEventLoop.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EventLoop.common.kt\nkotlinx/coroutines/EventLoopImplBase$DelayedResumeTask\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,543:1\n1#2:544\n*E\n"})
    /* renamed from: kotlinx.coroutines.l1$a */
    public final class a extends c {

        @NotNull
        private final InterfaceC37109o<C35487h2> cont;

        /* JADX WARN: Multi-variable type inference failed */
        public a(long j11, @NotNull InterfaceC37109o<? super C35487h2> interfaceC37109o) {
            super(j11);
            this.cont = interfaceC37109o;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.cont.resumeUndispatched(AbstractC37096l1.this, C35487h2.f133515a);
        }

        @Override // kotlinx.coroutines.AbstractC37096l1.c
        @NotNull
        public String toString() {
            return super.toString() + this.cont;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlinx.coroutines.l1$b */
    public static final class b extends c {

        @NotNull
        private final Runnable block;

        @Override // java.lang.Runnable
        public void run() {
            this.block.run();
        }

        @Override // kotlinx.coroutines.AbstractC37096l1.c
        @NotNull
        public String toString() {
            return super.toString() + this.block;
        }

        public b(long j11, @NotNull Runnable runnable) {
            super(j11);
            this.block = runnable;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35673t0({"SMAP\nEventLoop.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EventLoop.common.kt\nkotlinx/coroutines/EventLoopImplBase$DelayedTask\n+ 2 Synchronized.common.kt\nkotlinx/coroutines/internal/Synchronized_commonKt\n+ 3 Synchronized.kt\nkotlinx/coroutines/internal/SynchronizedKt\n+ 4 ThreadSafeHeap.kt\nkotlinx/coroutines/internal/ThreadSafeHeap\n*L\n1#1,543:1\n28#2,4:544\n28#2,4:550\n28#2,4:562\n20#3:548\n20#3:554\n20#3:566\n72#4:549\n73#4,7:555\n*S KotlinDebug\n*F\n+ 1 EventLoop.common.kt\nkotlinx/coroutines/EventLoopImplBase$DelayedTask\n*L\n437#1:544,4\n439#1:550,4\n479#1:562,4\n437#1:548\n439#1:554\n479#1:566\n439#1:549\n439#1:555,7\n*E\n"})
    @NBSInstrumented
    /* renamed from: kotlinx.coroutines.l1$c */
    public static abstract class c implements Runnable, Comparable<c>, InterfaceC37014g1, InterfaceC37083z0 {

        @Nullable
        private volatile Object _heap;

        @InterfaceC38922g
        public long nanoTime;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        private int index = -1;

        @Override // kotlinx.coroutines.InterfaceC37014g1
        public final void dispose() {
            synchronized (this) {
                try {
                    Object obj = this._heap;
                    if (obj == C37111o1.f137298a) {
                        return;
                    }
                    d dVar = obj instanceof d ? (d) obj : null;
                    if (dVar != null) {
                        dVar.m152639k(this);
                    }
                    this._heap = C37111o1.f137298a;
                    C35487h2 c35487h2 = C35487h2.f133515a;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        public final int scheduleTask(long j11, @NotNull d dVar, @NotNull AbstractC37096l1 abstractC37096l1) {
            synchronized (this) {
                if (this._heap == C37111o1.f137298a) {
                    return 2;
                }
                synchronized (dVar) {
                    try {
                        c cVarM152634f = dVar.m152634f();
                        if (abstractC37096l1.isCompleted()) {
                            return 1;
                        }
                        if (cVarM152634f == null) {
                            dVar.f137289c = j11;
                        } else {
                            long j12 = cVarM152634f.nanoTime;
                            if (j12 - j11 < 0) {
                                j11 = j12;
                            }
                            if (j11 - dVar.f137289c > 0) {
                                dVar.f137289c = j11;
                            }
                        }
                        long j13 = this.nanoTime;
                        long j14 = dVar.f137289c;
                        if (j13 - j14 < 0) {
                            this.nanoTime = j14;
                        }
                        dVar.m152629a(this);
                        return 0;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
        }

        public c(long j11) {
            this.nanoTime = j11;
        }

        @Override // java.lang.Comparable
        public int compareTo(@NotNull c cVar) {
            long j11 = this.nanoTime - cVar.nanoTime;
            if (j11 > 0) {
                return 1;
            }
            return j11 < 0 ? -1 : 0;
        }

        @Override // kotlinx.coroutines.internal.InterfaceC37083z0
        @Nullable
        public C37081y0<?> getHeap() {
            Object obj = this._heap;
            if (obj instanceof C37081y0) {
                return (C37081y0) obj;
            }
            return null;
        }

        @Override // kotlinx.coroutines.internal.InterfaceC37083z0
        public int getIndex() {
            return this.index;
        }

        @Override // kotlinx.coroutines.internal.InterfaceC37083z0
        public void setHeap(@Nullable C37081y0<?> c37081y0) {
            if (this._heap == C37111o1.f137298a) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            this._heap = c37081y0;
        }

        @Override // kotlinx.coroutines.internal.InterfaceC37083z0
        public void setIndex(int i11) {
            this.index = i11;
        }

        public final boolean timeToExecute(long j11) {
            return j11 - this.nanoTime >= 0;
        }

        @NotNull
        public String toString() {
            return "Delayed[nanos=" + this.nanoTime + ']';
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlinx.coroutines.l1$d */
    public static final class d extends C37081y0<c> {

        /* renamed from: c */
        @InterfaceC38922g
        public long f137289c;

        public d(long j11) {
            this.f137289c = j11;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isCompleted() {
        return _isCompleted$FU.get(this) != 0;
    }

    /* renamed from: m0 */
    public final void m152676m0() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = _queue$FU;
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj == null) {
                if (C0995a.m1537a(_queue$FU, this, null, C37111o1.f137305h)) {
                    return;
                }
            } else if (obj instanceof C37080y) {
                ((C37080y) obj).m152610d();
                return;
            } else {
                if (obj == C37111o1.f137305h) {
                    return;
                }
                C37080y c37080y = new C37080y(8, true);
                C35645f0.m144274n(obj, "null cannot be cast to non-null type java.lang.Runnable{ kotlinx.coroutines.RunnableKt.Runnable }");
                c37080y.m152607a((Runnable) obj);
                if (C0995a.m1537a(_queue$FU, this, obj, c37080y)) {
                    return;
                }
            }
        }
    }

    /* renamed from: n0 */
    public final Runnable m152677n0() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = _queue$FU;
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj == null) {
                return null;
            }
            if (obj instanceof C37080y) {
                C35645f0.m144274n(obj, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeTaskQueueCore<java.lang.Runnable{ kotlinx.coroutines.RunnableKt.Runnable }>{ kotlinx.coroutines.EventLoop_commonKt.Queue<java.lang.Runnable{ kotlinx.coroutines.RunnableKt.Runnable }> }");
                C37080y c37080y = (C37080y) obj;
                Object objM152620n = c37080y.m152620n();
                if (objM152620n != C37080y.f137254t) {
                    return (Runnable) objM152620n;
                }
                C0995a.m1537a(_queue$FU, this, obj, c37080y.m152619m());
            } else {
                if (obj == C37111o1.f137305h) {
                    return null;
                }
                if (C0995a.m1537a(_queue$FU, this, obj, null)) {
                    C35645f0.m144274n(obj, "null cannot be cast to non-null type java.lang.Runnable{ kotlinx.coroutines.RunnableKt.Runnable }");
                    return (Runnable) obj;
                }
            }
        }
    }

    /* renamed from: o0 */
    public final boolean m152678o0(Runnable runnable) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = _queue$FU;
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (isCompleted()) {
                return false;
            }
            if (obj == null) {
                if (C0995a.m1537a(_queue$FU, this, null, runnable)) {
                    return true;
                }
            } else if (obj instanceof C37080y) {
                C35645f0.m144274n(obj, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeTaskQueueCore<java.lang.Runnable{ kotlinx.coroutines.RunnableKt.Runnable }>{ kotlinx.coroutines.EventLoop_commonKt.Queue<java.lang.Runnable{ kotlinx.coroutines.RunnableKt.Runnable }> }");
                C37080y c37080y = (C37080y) obj;
                int iM152607a = c37080y.m152607a(runnable);
                if (iM152607a == 0) {
                    return true;
                }
                if (iM152607a == 1) {
                    C0995a.m1537a(_queue$FU, this, obj, c37080y.m152619m());
                } else if (iM152607a == 2) {
                    return false;
                }
            } else {
                if (obj == C37111o1.f137305h) {
                    return false;
                }
                C37080y c37080y2 = new C37080y(8, true);
                C35645f0.m144274n(obj, "null cannot be cast to non-null type java.lang.Runnable{ kotlinx.coroutines.RunnableKt.Runnable }");
                c37080y2.m152607a((Runnable) obj);
                c37080y2.m152607a(runnable);
                if (C0995a.m1537a(_queue$FU, this, obj, c37080y2)) {
                    return true;
                }
            }
        }
    }

    public final void resetAll() {
        _queue$FU.set(this, null);
        _delayed$FU.set(this, null);
    }

    /* renamed from: s0 */
    public final void m152681s0(boolean z11) {
        _isCompleted$FU.set(this, z11 ? 1 : 0);
    }

    @Override // kotlinx.coroutines.AbstractC37091k1
    public void shutdown() {
        C36855e3.f136889a.m151751c();
        m152681s0(true);
        m152676m0();
        while (processNextEvent() <= 0) {
        }
        m152679q0();
    }

    /* renamed from: t0 */
    public final boolean m152682t0(c cVar) {
        d dVar = (d) _delayed$FU.get(this);
        return (dVar != null ? dVar.m152637i() : null) == cVar;
    }

    /* renamed from: p0 */
    private final void m152675p0(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, InterfaceC39210l<Object, C35487h2> interfaceC39210l, Object obj) {
        while (true) {
            interfaceC39210l.invoke(atomicReferenceFieldUpdater.get(obj));
        }
    }

    @Override // kotlinx.coroutines.InterfaceC37230w0
    @InterfaceC35700o(level = DeprecationLevel.ERROR, message = "Deprecated without replacement as an internal method never intended for public use")
    @Nullable
    public Object delay(long j11, @NotNull InterfaceC35446e<? super C35487h2> interfaceC35446e) {
        return InterfaceC37230w0.a.m153174a(this, j11, interfaceC35446e);
    }

    @Override // kotlinx.coroutines.CoroutineDispatcher
    public final void dispatch(@NotNull InterfaceC35450i interfaceC35450i, @NotNull Runnable runnable) {
        enqueue(runnable);
    }

    public void enqueue(@NotNull Runnable runnable) {
        if (m152678o0(runnable)) {
            unpark();
        } else {
            RunnableC37169s0.INSTANCE.enqueue(runnable);
        }
    }

    @Override // kotlinx.coroutines.AbstractC37091k1
    public long getNextTime() {
        c cVarM152637i;
        long jNanoTime;
        if (super.getNextTime() == 0) {
            return 0L;
        }
        Object obj = _queue$FU.get(this);
        if (obj != null) {
            if (obj instanceof C37080y) {
                if (!((C37080y) obj).m152614h()) {
                    return 0L;
                }
            } else {
                if (obj != C37111o1.f137305h) {
                    return 0L;
                }
                return Long.MAX_VALUE;
            }
        }
        d dVar = (d) _delayed$FU.get(this);
        if (dVar == null || (cVarM152637i = dVar.m152637i()) == null) {
            return Long.MAX_VALUE;
        }
        long j11 = cVarM152637i.nanoTime;
        AbstractC36790b abstractC36790bM151149b = C36795c.m151149b();
        if (abstractC36790bM151149b != null) {
            jNanoTime = abstractC36790bM151149b.m151118b();
        } else {
            jNanoTime = System.nanoTime();
        }
        return C41577u.m168388v(j11 - jNanoTime, 0L);
    }

    @Override // kotlinx.coroutines.InterfaceC37230w0
    @NotNull
    public InterfaceC37014g1 invokeOnTimeout(long j11, @NotNull Runnable runnable, @NotNull InterfaceC35450i interfaceC35450i) {
        return InterfaceC37230w0.a.m153175b(this, j11, runnable, interfaceC35450i);
    }

    @Override // kotlinx.coroutines.AbstractC37091k1
    public boolean isEmpty() {
        if (!isUnconfinedQueueEmpty()) {
            return false;
        }
        d dVar = (d) _delayed$FU.get(this);
        if (dVar != null && !dVar.m152636h()) {
            return false;
        }
        Object obj = _queue$FU.get(this);
        if (obj == null) {
            return true;
        }
        if (obj instanceof C37080y) {
            return ((C37080y) obj).m152614h();
        }
        if (obj != C37111o1.f137305h) {
            return false;
        }
        return true;
    }

    @Override // kotlinx.coroutines.AbstractC37091k1
    public long processNextEvent() {
        long jNanoTime;
        c cVarM152640l;
        boolean zM152678o0;
        if (processUnconfinedEvent()) {
            return 0L;
        }
        d dVar = (d) _delayed$FU.get(this);
        if (dVar != null && !dVar.m152636h()) {
            AbstractC36790b abstractC36790bM151149b = C36795c.m151149b();
            if (abstractC36790bM151149b != null) {
                jNanoTime = abstractC36790bM151149b.m151118b();
            } else {
                jNanoTime = System.nanoTime();
            }
            do {
                synchronized (dVar) {
                    try {
                        c cVarM152634f = dVar.m152634f();
                        cVarM152640l = null;
                        if (cVarM152634f != null) {
                            c cVar = cVarM152634f;
                            if (cVar.timeToExecute(jNanoTime)) {
                                zM152678o0 = m152678o0(cVar);
                            } else {
                                zM152678o0 = false;
                            }
                            if (zM152678o0) {
                                cVarM152640l = dVar.m152640l(0);
                            }
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            } while (cVarM152640l != null);
        }
        Runnable runnableM152677n0 = m152677n0();
        if (runnableM152677n0 != null) {
            runnableM152677n0.run();
            return 0L;
        }
        return getNextTime();
    }

    /* renamed from: q0 */
    public final void m152679q0() {
        long jNanoTime;
        c cVarM152642n;
        AbstractC36790b abstractC36790bM151149b = C36795c.m151149b();
        if (abstractC36790bM151149b != null) {
            jNanoTime = abstractC36790bM151149b.m151118b();
        } else {
            jNanoTime = System.nanoTime();
        }
        while (true) {
            d dVar = (d) _delayed$FU.get(this);
            if (dVar != null && (cVarM152642n = dVar.m152642n()) != null) {
                reschedule(jNanoTime, cVarM152642n);
            } else {
                return;
            }
        }
    }

    /* renamed from: r0 */
    public final int m152680r0(long j11, c cVar) {
        if (isCompleted()) {
            return 1;
        }
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = _delayed$FU;
        d dVar = (d) atomicReferenceFieldUpdater.get(this);
        if (dVar == null) {
            C0995a.m1537a(atomicReferenceFieldUpdater, this, null, new d(j11));
            Object obj = atomicReferenceFieldUpdater.get(this);
            C35645f0.m144273m(obj);
            dVar = (d) obj;
        }
        return cVar.scheduleTask(j11, dVar, this);
    }

    public final void schedule(long j11, @NotNull c cVar) {
        int iM152680r0 = m152680r0(j11, cVar);
        if (iM152680r0 != 0) {
            if (iM152680r0 != 1) {
                if (iM152680r0 != 2) {
                    throw new IllegalStateException("unexpected result");
                }
                return;
            } else {
                reschedule(j11, cVar);
                return;
            }
        }
        if (m152682t0(cVar)) {
            unpark();
        }
    }

    @NotNull
    public final InterfaceC37014g1 scheduleInvokeOnTimeout(long j11, @NotNull Runnable runnable) {
        long jNanoTime;
        long jM152706d = C37111o1.m152706d(j11);
        if (jM152706d < 4611686018427387903L) {
            AbstractC36790b abstractC36790bM151149b = C36795c.m151149b();
            if (abstractC36790bM151149b != null) {
                jNanoTime = abstractC36790bM151149b.m151118b();
            } else {
                jNanoTime = System.nanoTime();
            }
            b bVar = new b(jM152706d + jNanoTime, runnable);
            schedule(jNanoTime, bVar);
            return bVar;
        }
        return C37117p2.f137308a;
    }

    @Override // kotlinx.coroutines.InterfaceC37230w0
    public void scheduleResumeAfterDelay(long j11, @NotNull InterfaceC37109o<? super C35487h2> interfaceC37109o) {
        long jNanoTime;
        long jM152706d = C37111o1.m152706d(j11);
        if (jM152706d < 4611686018427387903L) {
            AbstractC36790b abstractC36790bM151149b = C36795c.m151149b();
            if (abstractC36790bM151149b != null) {
                jNanoTime = abstractC36790bM151149b.m151118b();
            } else {
                jNanoTime = System.nanoTime();
            }
            a aVar = new a(jM152706d + jNanoTime, interfaceC37109o);
            schedule(jNanoTime, aVar);
            C37124r.m152742a(interfaceC37109o, aVar);
        }
    }
}
