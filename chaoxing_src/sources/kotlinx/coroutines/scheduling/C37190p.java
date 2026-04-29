package kotlinx.coroutines.scheduling;

import androidx.concurrent.futures.C0995a;
import e50.C32727a;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.jvm.internal.Ref;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p50.InterfaceC38939x;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nWorkQueue.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WorkQueue.kt\nkotlinx/coroutines/scheduling/WorkQueue\n+ 2 Tasks.kt\nkotlinx/coroutines/scheduling/TasksKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 WorkQueue.kt\nkotlinx/coroutines/scheduling/WorkQueueKt\n*L\n1#1,255:1\n93#2:256\n93#2:257\n93#2:258\n93#2:261\n93#2:262\n1#3:259\n25#4:260\n*S KotlinDebug\n*F\n+ 1 WorkQueue.kt\nkotlinx/coroutines/scheduling/WorkQueue\n*L\n95#1:256\n162#1:257\n185#1:258\n205#1:261\n249#1:262\n205#1:260\n*E\n"})
/* renamed from: kotlinx.coroutines.scheduling.p */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C37190p {

    /* renamed from: b */
    @NotNull
    public static final AtomicReferenceFieldUpdater f137479b = AtomicReferenceFieldUpdater.newUpdater(C37190p.class, Object.class, "lastScheduledTask");

    /* renamed from: c */
    @NotNull
    public static final AtomicIntegerFieldUpdater f137480c = AtomicIntegerFieldUpdater.newUpdater(C37190p.class, "producerIndex");

    /* renamed from: d */
    @NotNull
    public static final AtomicIntegerFieldUpdater f137481d = AtomicIntegerFieldUpdater.newUpdater(C37190p.class, "consumerIndex");

    /* renamed from: e */
    @NotNull
    public static final AtomicIntegerFieldUpdater f137482e = AtomicIntegerFieldUpdater.newUpdater(C37190p.class, "blockingTasksInBuffer");

    /* renamed from: a */
    @NotNull
    public final AtomicReferenceArray<AbstractRunnableC37184j> f137483a = new AtomicReferenceArray<>(128);

    @InterfaceC38939x
    private volatile int blockingTasksInBuffer;

    @InterfaceC38939x
    private volatile int consumerIndex;

    @InterfaceC38939x
    @Nullable
    private volatile Object lastScheduledTask;

    @InterfaceC38939x
    private volatile int producerIndex;

    @Nullable
    /* renamed from: i */
    public final AbstractRunnableC37184j m152998i() {
        return m153002m(true);
    }

    @Nullable
    /* renamed from: k */
    public final AbstractRunnableC37184j m153000k() {
        return m153002m(false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: p */
    public final long m153005p(int i11, @NotNull Ref.ObjectRef<AbstractRunnableC37184j> objectRef) {
        T tM152999j = i11 == 3 ? m152999j() : m153003n(i11);
        if (tM152999j == 0) {
            return m153006q(i11, objectRef);
        }
        objectRef.element = tM152999j;
        return -1L;
    }

    /* renamed from: b */
    public static /* synthetic */ AbstractRunnableC37184j m152990b(C37190p c37190p, AbstractRunnableC37184j abstractRunnableC37184j, boolean z11, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z11 = false;
        }
        return c37190p.m152991a(abstractRunnableC37184j, z11);
    }

    @Nullable
    /* renamed from: a */
    public final AbstractRunnableC37184j m152991a(@NotNull AbstractRunnableC37184j abstractRunnableC37184j, boolean z11) {
        if (z11) {
            return m152992c(abstractRunnableC37184j);
        }
        AbstractRunnableC37184j abstractRunnableC37184j2 = (AbstractRunnableC37184j) f137479b.getAndSet(this, abstractRunnableC37184j);
        if (abstractRunnableC37184j2 == null) {
            return null;
        }
        return m152992c(abstractRunnableC37184j2);
    }

    /* renamed from: d */
    public final void m152993d(AbstractRunnableC37184j abstractRunnableC37184j) {
        if (abstractRunnableC37184j == null || abstractRunnableC37184j.taskContext.mo152981f0() != 1) {
            return;
        }
        f137482e.decrementAndGet(this);
    }

    /* renamed from: e */
    public final int m152994e() {
        return f137480c.get(this) - f137481d.get(this);
    }

    /* renamed from: f */
    public final int m152995f() {
        return f137479b.get(this) != null ? m152994e() + 1 : m152994e();
    }

    /* renamed from: g */
    public final void m152996g(@NotNull C37179e c37179e) {
        AbstractRunnableC37184j abstractRunnableC37184j = (AbstractRunnableC37184j) f137479b.getAndSet(this, null);
        if (abstractRunnableC37184j != null) {
            c37179e.m152597a(abstractRunnableC37184j);
        }
        while (m153001l(c37179e)) {
        }
    }

    @Nullable
    /* renamed from: h */
    public final AbstractRunnableC37184j m152997h() {
        AbstractRunnableC37184j abstractRunnableC37184j = (AbstractRunnableC37184j) f137479b.getAndSet(this, null);
        return abstractRunnableC37184j == null ? m152999j() : abstractRunnableC37184j;
    }

    /* renamed from: j */
    public final AbstractRunnableC37184j m152999j() {
        AbstractRunnableC37184j andSet;
        while (true) {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f137481d;
            int i11 = atomicIntegerFieldUpdater.get(this);
            if (i11 - f137480c.get(this) == 0) {
                return null;
            }
            int i12 = i11 & 127;
            if (atomicIntegerFieldUpdater.compareAndSet(this, i11, i11 + 1) && (andSet = this.f137483a.getAndSet(i12, null)) != null) {
                m152993d(andSet);
                return andSet;
            }
        }
    }

    /* renamed from: m */
    public final AbstractRunnableC37184j m153002m(boolean z11) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        AbstractRunnableC37184j abstractRunnableC37184j;
        do {
            atomicReferenceFieldUpdater = f137479b;
            abstractRunnableC37184j = (AbstractRunnableC37184j) atomicReferenceFieldUpdater.get(this);
            if (abstractRunnableC37184j != null) {
                if ((abstractRunnableC37184j.taskContext.mo152981f0() == 1) == z11) {
                }
            }
            int i11 = f137481d.get(this);
            int i12 = f137480c.get(this);
            while (i11 != i12) {
                if (z11 && f137482e.get(this) == 0) {
                    return null;
                }
                i12--;
                AbstractRunnableC37184j abstractRunnableC37184jM153004o = m153004o(i12, z11);
                if (abstractRunnableC37184jM153004o != null) {
                    return abstractRunnableC37184jM153004o;
                }
            }
            return null;
        } while (!C0995a.m1537a(atomicReferenceFieldUpdater, this, abstractRunnableC37184j, null));
        return abstractRunnableC37184j;
    }

    /* renamed from: n */
    public final AbstractRunnableC37184j m153003n(int i11) {
        int i12 = f137481d.get(this);
        int i13 = f137480c.get(this);
        boolean z11 = i11 == 1;
        while (i12 != i13) {
            if (z11 && f137482e.get(this) == 0) {
                return null;
            }
            int i14 = i12 + 1;
            AbstractRunnableC37184j abstractRunnableC37184jM153004o = m153004o(i12, z11);
            if (abstractRunnableC37184jM153004o != null) {
                return abstractRunnableC37184jM153004o;
            }
            i12 = i14;
        }
        return null;
    }

    /* renamed from: o */
    public final AbstractRunnableC37184j m153004o(int i11, boolean z11) {
        int i12 = i11 & 127;
        AbstractRunnableC37184j abstractRunnableC37184j = this.f137483a.get(i12);
        if (abstractRunnableC37184j != null) {
            if ((abstractRunnableC37184j.taskContext.mo152981f0() == 1) == z11 && C32727a.m133099a(this.f137483a, i12, abstractRunnableC37184j, null)) {
                if (z11) {
                    f137482e.decrementAndGet(this);
                }
                return abstractRunnableC37184j;
            }
        }
        return null;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [T, java.lang.Object, kotlinx.coroutines.scheduling.j] */
    /* renamed from: q */
    public final long m153006q(int i11, Ref.ObjectRef<AbstractRunnableC37184j> objectRef) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        ?? r12;
        do {
            atomicReferenceFieldUpdater = f137479b;
            r12 = (AbstractRunnableC37184j) atomicReferenceFieldUpdater.get(this);
            if (r12 == 0) {
                return -2L;
            }
            if (((r12.taskContext.mo152981f0() != 1 ? 2 : 1) & i11) == 0) {
                return -2L;
            }
            long jMo152983a = C37188n.f137473f.mo152983a() - r12.submissionTime;
            long j11 = C37188n.f137469b;
            if (jMo152983a < j11) {
                return j11 - jMo152983a;
            }
        } while (!C0995a.m1537a(atomicReferenceFieldUpdater, this, r12, null));
        objectRef.element = r12;
        return -1L;
    }

    /* renamed from: c */
    public final AbstractRunnableC37184j m152992c(AbstractRunnableC37184j abstractRunnableC37184j) {
        if (m152994e() == 127) {
            return abstractRunnableC37184j;
        }
        if (abstractRunnableC37184j.taskContext.mo152981f0() == 1) {
            f137482e.incrementAndGet(this);
        }
        int i11 = f137480c.get(this) & 127;
        while (this.f137483a.get(i11) != null) {
            Thread.yield();
        }
        this.f137483a.lazySet(i11, abstractRunnableC37184j);
        f137480c.incrementAndGet(this);
        return null;
    }

    /* renamed from: l */
    public final boolean m153001l(C37179e c37179e) {
        AbstractRunnableC37184j abstractRunnableC37184jM152999j = m152999j();
        if (abstractRunnableC37184jM152999j == null) {
            return false;
        }
        c37179e.m152597a(abstractRunnableC37184jM152999j);
        return true;
    }
}
