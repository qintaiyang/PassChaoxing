package kotlinx.coroutines.scheduling;

import java.io.Closeable;
import java.util.ArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import kotlin.C35487h2;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.jvm.internal.Ref;
import kotlin.random.Random;
import kotlinx.coroutines.AbstractC36790b;
import kotlinx.coroutines.C36795c;
import kotlinx.coroutines.C37125r0;
import kotlinx.coroutines.internal.C37053k0;
import kotlinx.coroutines.internal.C37063p0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p50.InterfaceC38922g;
import p50.InterfaceC38939x;
import q50.InterfaceC39210l;
import y50.C41577u;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nCoroutineScheduler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CoroutineScheduler.kt\nkotlinx/coroutines/scheduling/CoroutineScheduler\n+ 2 Tasks.kt\nkotlinx/coroutines/scheduling/TasksKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Synchronized.common.kt\nkotlinx/coroutines/internal/Synchronized_commonKt\n+ 5 Synchronized.kt\nkotlinx/coroutines/internal/SynchronizedKt\n+ 6 Tasks.kt\nkotlinx/coroutines/scheduling/Task\n+ 7 CoroutineScheduler.kt\nkotlinx/coroutines/scheduling/CoroutineScheduler$Worker\n*L\n1#1,1033:1\n285#1:1036\n283#1:1037\n283#1:1038\n285#1:1039\n280#1:1045\n281#1,5:1046\n291#1:1052\n283#1:1053\n284#1:1054\n283#1:1060\n284#1:1061\n280#1:1062\n288#1:1063\n283#1:1064\n283#1:1067\n284#1:1068\n285#1:1069\n93#2:1034\n93#2:1051\n1#3:1035\n28#4,4:1040\n28#4,4:1055\n20#5:1044\n20#5:1059\n90#6:1065\n610#7:1066\n*S KotlinDebug\n*F\n+ 1 CoroutineScheduler.kt\nkotlinx/coroutines/scheduling/CoroutineScheduler\n*L\n281#1:1036\n288#1:1037\n289#1:1038\n298#1:1039\n347#1:1045\n375#1:1046,5\n398#1:1052\n445#1:1053\n446#1:1054\n482#1:1060\n483#1:1061\n489#1:1062\n498#1:1063\n498#1:1064\n576#1:1067\n577#1:1068\n578#1:1069\n119#1:1034\n395#1:1051\n347#1:1040,4\n478#1:1055,4\n347#1:1044\n478#1:1059\n515#1:1065\n522#1:1066\n*E\n"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class CoroutineScheduler implements Executor, Closeable {

    /* renamed from: h */
    @NotNull
    public static final C37172a f137421h = new C37172a(null);

    /* renamed from: i */
    @NotNull
    public static final AtomicLongFieldUpdater f137422i = AtomicLongFieldUpdater.newUpdater(CoroutineScheduler.class, "parkedWorkersStack");

    /* renamed from: j */
    @NotNull
    public static final AtomicLongFieldUpdater f137423j = AtomicLongFieldUpdater.newUpdater(CoroutineScheduler.class, "controlState");

    /* renamed from: k */
    @NotNull
    public static final AtomicIntegerFieldUpdater f137424k = AtomicIntegerFieldUpdater.newUpdater(CoroutineScheduler.class, "_isTerminated");

    /* renamed from: l */
    @InterfaceC38922g
    @NotNull
    public static final C37063p0 f137425l = new C37063p0("NOT_IN_STACK");

    /* renamed from: m */
    public static final int f137426m = -1;

    /* renamed from: n */
    public static final int f137427n = 0;

    /* renamed from: o */
    public static final int f137428o = 1;

    /* renamed from: p */
    public static final int f137429p = 21;

    /* renamed from: q */
    public static final long f137430q = 2097151;

    /* renamed from: r */
    public static final long f137431r = 4398044413952L;

    /* renamed from: s */
    public static final int f137432s = 42;

    /* renamed from: t */
    public static final long f137433t = 9223367638808264704L;

    /* renamed from: u */
    public static final int f137434u = 1;

    /* renamed from: v */
    public static final int f137435v = 2097150;

    /* renamed from: w */
    public static final long f137436w = 2097151;

    /* renamed from: x */
    public static final long f137437x = -2097152;

    /* renamed from: y */
    public static final long f137438y = 2097152;

    @InterfaceC38939x
    private volatile int _isTerminated;

    /* renamed from: a */
    @InterfaceC38922g
    public final int f137439a;

    /* renamed from: b */
    @InterfaceC38922g
    public final int f137440b;

    /* renamed from: c */
    @InterfaceC38922g
    public final long f137441c;

    @InterfaceC38939x
    private volatile long controlState;

    /* renamed from: d */
    @InterfaceC38922g
    @NotNull
    public final String f137442d;

    /* renamed from: e */
    @InterfaceC38922g
    @NotNull
    public final C37179e f137443e;

    /* renamed from: f */
    @InterfaceC38922g
    @NotNull
    public final C37179e f137444f;

    /* renamed from: g */
    @InterfaceC38922g
    @NotNull
    public final C37053k0<C37174c> f137445g;

    @InterfaceC38939x
    private volatile long parkedWorkersStack;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum WorkerState {
        CPU_ACQUIRED,
        BLOCKING,
        PARKING,
        DORMANT,
        TERMINATED
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlinx.coroutines.scheduling.CoroutineScheduler$a */
    public static final class C37172a {
        public /* synthetic */ C37172a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public C37172a() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35673t0({"SMAP\nCoroutineScheduler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CoroutineScheduler.kt\nkotlinx/coroutines/scheduling/CoroutineScheduler$Worker\n+ 2 CoroutineScheduler.kt\nkotlinx/coroutines/scheduling/CoroutineScheduler\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Tasks.kt\nkotlinx/coroutines/scheduling/Task\n+ 5 Synchronized.common.kt\nkotlinx/coroutines/internal/Synchronized_commonKt\n+ 6 Synchronized.kt\nkotlinx/coroutines/internal/SynchronizedKt\n*L\n1#1,1033:1\n298#2:1034\n285#2:1035\n299#2,4:1036\n304#2:1040\n294#2,2:1041\n294#2,2:1045\n280#2:1052\n289#2:1053\n283#2:1054\n280#2:1055\n1#3:1043\n90#4:1044\n28#5,4:1047\n20#6:1051\n*S KotlinDebug\n*F\n+ 1 CoroutineScheduler.kt\nkotlinx/coroutines/scheduling/CoroutineScheduler$Worker\n*L\n665#1:1034\n665#1:1035\n665#1:1036,4\n679#1:1040\n753#1:1041,2\n807#1:1045,2\n855#1:1052\n881#1:1053\n881#1:1054\n963#1:1055\n790#1:1044\n851#1:1047,4\n851#1:1051\n*E\n"})
    /* renamed from: kotlinx.coroutines.scheduling.CoroutineScheduler$c */
    public final class C37174c extends Thread {

        @NotNull
        private static final AtomicIntegerFieldUpdater workerCtl$FU = AtomicIntegerFieldUpdater.newUpdater(C37174c.class, "workerCtl");
        private volatile int indexInArray;

        @InterfaceC38922g
        @NotNull
        public final C37190p localQueue;

        @InterfaceC38922g
        public boolean mayHaveLocalTasks;
        private long minDelayUntilStealableTaskNs;

        @Nullable
        private volatile Object nextParkedWorker;
        private int rngState;

        @InterfaceC38922g
        @NotNull
        public WorkerState state;

        @NotNull
        private final Ref.ObjectRef<AbstractRunnableC37184j> stolenTask;
        private long terminationDeadline;

        @InterfaceC38939x
        private volatile int workerCtl;

        private C37174c() {
            setDaemon(true);
            this.localQueue = new C37190p();
            this.stolenTask = new Ref.ObjectRef<>();
            this.state = WorkerState.DORMANT;
            this.nextParkedWorker = CoroutineScheduler.f137425l;
            this.rngState = Random.Default.nextInt();
        }

        private final AbstractRunnableC37184j pollGlobalQueues() {
            if (nextInt(2) == 0) {
                AbstractRunnableC37184j abstractRunnableC37184jM152604h = CoroutineScheduler.this.f137443e.m152604h();
                return abstractRunnableC37184jM152604h != null ? abstractRunnableC37184jM152604h : CoroutineScheduler.this.f137444f.m152604h();
            }
            AbstractRunnableC37184j abstractRunnableC37184jM152604h2 = CoroutineScheduler.this.f137444f.m152604h();
            return abstractRunnableC37184jM152604h2 != null ? abstractRunnableC37184jM152604h2 : CoroutineScheduler.this.f137443e.m152604h();
        }

        private final void runWorker() {
            loop0: while (true) {
                boolean z11 = false;
                while (!CoroutineScheduler.this.isTerminated() && this.state != WorkerState.TERMINATED) {
                    AbstractRunnableC37184j abstractRunnableC37184jFindTask = findTask(this.mayHaveLocalTasks);
                    if (abstractRunnableC37184jFindTask != null) {
                        this.minDelayUntilStealableTaskNs = 0L;
                        executeTask(abstractRunnableC37184jFindTask);
                    } else {
                        this.mayHaveLocalTasks = false;
                        if (this.minDelayUntilStealableTaskNs == 0) {
                            tryPark();
                        } else if (z11) {
                            tryReleaseCpu(WorkerState.PARKING);
                            Thread.interrupted();
                            LockSupport.parkNanos(this.minDelayUntilStealableTaskNs);
                            this.minDelayUntilStealableTaskNs = 0L;
                        } else {
                            z11 = true;
                        }
                    }
                }
                break loop0;
            }
            tryReleaseCpu(WorkerState.TERMINATED);
        }

        private final void afterTask(int i11) {
            if (i11 == 0) {
                return;
            }
            CoroutineScheduler.f137423j.addAndGet(CoroutineScheduler.this, CoroutineScheduler.f137437x);
            if (this.state != WorkerState.TERMINATED) {
                this.state = WorkerState.DORMANT;
            }
        }

        private final void beforeTask(int i11) {
            if (i11 != 0 && tryReleaseCpu(WorkerState.BLOCKING)) {
                CoroutineScheduler.this.m152971z0();
            }
        }

        private final void executeTask(AbstractRunnableC37184j abstractRunnableC37184j) {
            int iMo152981f0 = abstractRunnableC37184j.taskContext.mo152981f0();
            idleReset(iMo152981f0);
            beforeTask(iMo152981f0);
            CoroutineScheduler.this.m152968w0(abstractRunnableC37184j);
            afterTask(iMo152981f0);
        }

        private final AbstractRunnableC37184j findAnyTask(boolean z11) {
            AbstractRunnableC37184j abstractRunnableC37184jPollGlobalQueues;
            AbstractRunnableC37184j abstractRunnableC37184jPollGlobalQueues2;
            if (z11) {
                boolean z12 = nextInt(CoroutineScheduler.this.f137439a * 2) == 0;
                if (z12 && (abstractRunnableC37184jPollGlobalQueues2 = pollGlobalQueues()) != null) {
                    return abstractRunnableC37184jPollGlobalQueues2;
                }
                AbstractRunnableC37184j abstractRunnableC37184jM152997h = this.localQueue.m152997h();
                if (abstractRunnableC37184jM152997h != null) {
                    return abstractRunnableC37184jM152997h;
                }
                if (!z12 && (abstractRunnableC37184jPollGlobalQueues = pollGlobalQueues()) != null) {
                    return abstractRunnableC37184jPollGlobalQueues;
                }
            } else {
                AbstractRunnableC37184j abstractRunnableC37184jPollGlobalQueues3 = pollGlobalQueues();
                if (abstractRunnableC37184jPollGlobalQueues3 != null) {
                    return abstractRunnableC37184jPollGlobalQueues3;
                }
            }
            return trySteal(3);
        }

        private final AbstractRunnableC37184j findBlockingTask() {
            AbstractRunnableC37184j abstractRunnableC37184jM152998i = this.localQueue.m152998i();
            if (abstractRunnableC37184jM152998i != null) {
                return abstractRunnableC37184jM152998i;
            }
            AbstractRunnableC37184j abstractRunnableC37184jM152604h = CoroutineScheduler.this.f137444f.m152604h();
            return abstractRunnableC37184jM152604h == null ? trySteal(1) : abstractRunnableC37184jM152604h;
        }

        private final AbstractRunnableC37184j findCpuTask() {
            AbstractRunnableC37184j abstractRunnableC37184jM153000k = this.localQueue.m153000k();
            if (abstractRunnableC37184jM153000k != null) {
                return abstractRunnableC37184jM153000k;
            }
            AbstractRunnableC37184j abstractRunnableC37184jM152604h = CoroutineScheduler.this.f137444f.m152604h();
            return abstractRunnableC37184jM152604h == null ? trySteal(2) : abstractRunnableC37184jM152604h;
        }

        private final void idleReset(int i11) {
            this.terminationDeadline = 0L;
            if (this.state == WorkerState.PARKING) {
                this.state = WorkerState.BLOCKING;
            }
        }

        private final boolean inStack() {
            return this.nextParkedWorker != CoroutineScheduler.f137425l;
        }

        private final void park() {
            if (this.terminationDeadline == 0) {
                this.terminationDeadline = System.nanoTime() + CoroutineScheduler.this.f137441c;
            }
            LockSupport.parkNanos(CoroutineScheduler.this.f137441c);
            if (System.nanoTime() - this.terminationDeadline >= 0) {
                this.terminationDeadline = 0L;
                tryTerminateWorker();
            }
        }

        private final boolean tryAcquireCpuPermit() {
            long j11;
            if (this.state == WorkerState.CPU_ACQUIRED) {
                return true;
            }
            CoroutineScheduler coroutineScheduler = CoroutineScheduler.this;
            AtomicLongFieldUpdater atomicLongFieldUpdater = CoroutineScheduler.f137423j;
            do {
                j11 = atomicLongFieldUpdater.get(coroutineScheduler);
                if (((int) ((CoroutineScheduler.f137433t & j11) >> 42)) == 0) {
                    return false;
                }
            } while (!CoroutineScheduler.f137423j.compareAndSet(coroutineScheduler, j11, j11 - 4398046511104L));
            this.state = WorkerState.CPU_ACQUIRED;
            return true;
        }

        private final AbstractRunnableC37184j trySteal(int i11) {
            int i12 = (int) (CoroutineScheduler.f137423j.get(CoroutineScheduler.this) & 2097151);
            if (i12 < 2) {
                return null;
            }
            int iNextInt = nextInt(i12);
            CoroutineScheduler coroutineScheduler = CoroutineScheduler.this;
            long jMin = Long.MAX_VALUE;
            for (int i13 = 0; i13 < i12; i13++) {
                iNextInt++;
                if (iNextInt > i12) {
                    iNextInt = 1;
                }
                C37174c c37174cM152495b = coroutineScheduler.f137445g.m152495b(iNextInt);
                if (c37174cM152495b != null && c37174cM152495b != this) {
                    long jM153005p = c37174cM152495b.localQueue.m153005p(i11, this.stolenTask);
                    if (jM153005p == -1) {
                        Ref.ObjectRef<AbstractRunnableC37184j> objectRef = this.stolenTask;
                        AbstractRunnableC37184j abstractRunnableC37184j = objectRef.element;
                        objectRef.element = null;
                        return abstractRunnableC37184j;
                    }
                    if (jM153005p > 0) {
                        jMin = Math.min(jMin, jM153005p);
                    }
                }
            }
            if (jMin == Long.MAX_VALUE) {
                jMin = 0;
            }
            this.minDelayUntilStealableTaskNs = jMin;
            return null;
        }

        private final void tryTerminateWorker() {
            CoroutineScheduler coroutineScheduler = CoroutineScheduler.this;
            synchronized (coroutineScheduler.f137445g) {
                try {
                    if (coroutineScheduler.isTerminated()) {
                        return;
                    }
                    if (((int) (CoroutineScheduler.f137423j.get(coroutineScheduler) & 2097151)) <= coroutineScheduler.f137439a) {
                        return;
                    }
                    if (workerCtl$FU.compareAndSet(this, -1, 1)) {
                        int i11 = this.indexInArray;
                        setIndexInArray(0);
                        coroutineScheduler.m152965u0(this, i11, 0);
                        int andDecrement = (int) (2097151 & CoroutineScheduler.f137423j.getAndDecrement(coroutineScheduler));
                        if (andDecrement != i11) {
                            C37174c c37174cM152495b = coroutineScheduler.f137445g.m152495b(andDecrement);
                            C35645f0.m144273m(c37174cM152495b);
                            C37174c c37174c = c37174cM152495b;
                            coroutineScheduler.f137445g.m152496c(i11, c37174c);
                            c37174c.setIndexInArray(i11);
                            coroutineScheduler.m152965u0(c37174c, andDecrement, i11);
                        }
                        coroutineScheduler.f137445g.m152496c(andDecrement, null);
                        C35487h2 c35487h2 = C35487h2.f133515a;
                        this.state = WorkerState.TERMINATED;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        public final int getIndexInArray() {
            return this.indexInArray;
        }

        @Nullable
        public final Object getNextParkedWorker() {
            return this.nextParkedWorker;
        }

        public final int getWorkerCtl() {
            return this.workerCtl;
        }

        public final boolean isIo() {
            return this.state == WorkerState.BLOCKING;
        }

        public final int nextInt(int i11) {
            int i12 = this.rngState;
            int i13 = i12 ^ (i12 << 13);
            int i14 = i13 ^ (i13 >> 17);
            int i15 = i14 ^ (i14 << 5);
            this.rngState = i15;
            int i16 = i11 - 1;
            return (i16 & i11) == 0 ? i15 & i16 : (i15 & Integer.MAX_VALUE) % i11;
        }

        public final long runSingleTask() {
            boolean z11 = this.state == WorkerState.CPU_ACQUIRED;
            AbstractRunnableC37184j abstractRunnableC37184jFindCpuTask = z11 ? findCpuTask() : findBlockingTask();
            if (abstractRunnableC37184jFindCpuTask == null) {
                long j11 = this.minDelayUntilStealableTaskNs;
                if (j11 == 0) {
                    return -1L;
                }
                return j11;
            }
            CoroutineScheduler.this.m152968w0(abstractRunnableC37184jFindCpuTask);
            if (!z11) {
                CoroutineScheduler.f137423j.addAndGet(CoroutineScheduler.this, CoroutineScheduler.f137437x);
            }
            return 0L;
        }

        public final void setIndexInArray(int i11) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(CoroutineScheduler.this.f137442d);
            sb2.append("-worker-");
            sb2.append(i11 == 0 ? "TERMINATED" : String.valueOf(i11));
            setName(sb2.toString());
            this.indexInArray = i11;
        }

        public final void setNextParkedWorker(@Nullable Object obj) {
            this.nextParkedWorker = obj;
        }

        public final boolean tryReleaseCpu(@NotNull WorkerState workerState) {
            WorkerState workerState2 = this.state;
            boolean z11 = workerState2 == WorkerState.CPU_ACQUIRED;
            if (z11) {
                CoroutineScheduler.f137423j.addAndGet(CoroutineScheduler.this, 4398046511104L);
            }
            if (workerState2 != workerState) {
                this.state = workerState;
            }
            return z11;
        }

        private final void tryPark() {
            if (!inStack()) {
                CoroutineScheduler.this.m152964t0(this);
                return;
            }
            workerCtl$FU.set(this, -1);
            while (inStack() && workerCtl$FU.get(this) == -1 && !CoroutineScheduler.this.isTerminated() && this.state != WorkerState.TERMINATED) {
                tryReleaseCpu(WorkerState.PARKING);
                Thread.interrupted();
                park();
            }
        }

        @Nullable
        public final AbstractRunnableC37184j findTask(boolean z11) {
            if (tryAcquireCpuPermit()) {
                return findAnyTask(z11);
            }
            return findBlockingTask();
        }

        @NotNull
        public final CoroutineScheduler getScheduler() {
            return CoroutineScheduler.this;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            runWorker();
        }

        public C37174c(CoroutineScheduler coroutineScheduler, int i11) {
            this();
            setIndexInArray(i11);
        }
    }

    public CoroutineScheduler(int i11, int i12, long j11, @NotNull String str) {
        this.f137439a = i11;
        this.f137440b = i12;
        this.f137441c = j11;
        this.f137442d = str;
        if (i11 < 1) {
            throw new IllegalArgumentException(("Core pool size " + i11 + " should be at least 1").toString());
        }
        if (i12 < i11) {
            throw new IllegalArgumentException(("Max pool size " + i12 + " should be greater than or equals to core pool size " + i11).toString());
        }
        if (i12 > 2097150) {
            throw new IllegalArgumentException(("Max pool size " + i12 + " should not exceed maximal supported number of threads 2097150").toString());
        }
        if (j11 <= 0) {
            throw new IllegalArgumentException(("Idle worker keep alive time " + j11 + " must be positive").toString());
        }
        this.f137443e = new C37179e();
        this.f137444f = new C37179e();
        this.f137445g = new C37053k0<>((i11 + 1) * 2);
        this.controlState = i11 << 42;
        this._isTerminated = 0;
    }

    @Override // java.util.concurrent.Executor
    public void execute(@NotNull Runnable runnable) {
        m152943l0(this, runnable, null, false, 6, null);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlinx.coroutines.scheduling.CoroutineScheduler$b */
    public /* synthetic */ class C37173b {

        /* renamed from: a */
        public static final /* synthetic */ int[] f137446a;

        static {
            int[] iArr = new int[WorkerState.values().length];
            try {
                iArr[WorkerState.PARKING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[WorkerState.BLOCKING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[WorkerState.CPU_ACQUIRED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[WorkerState.DORMANT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[WorkerState.TERMINATED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            f137446a = iArr;
        }
    }

    /* renamed from: D0 */
    public static /* synthetic */ boolean m152941D0(CoroutineScheduler coroutineScheduler, long j11, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            j11 = f137423j.get(coroutineScheduler);
        }
        return coroutineScheduler.m152946C0(j11);
    }

    /* renamed from: l0 */
    public static /* synthetic */ void m152943l0(CoroutineScheduler coroutineScheduler, Runnable runnable, InterfaceC37185k interfaceC37185k, boolean z11, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            interfaceC37185k = C37188n.f137476i;
        }
        if ((i11 & 4) != 0) {
            z11 = false;
        }
        coroutineScheduler.m152953i0(runnable, interfaceC37185k, z11);
    }

    /* renamed from: A0 */
    public final AbstractRunnableC37184j m152944A0(C37174c c37174c, AbstractRunnableC37184j abstractRunnableC37184j, boolean z11) {
        if (c37174c == null || c37174c.state == WorkerState.TERMINATED) {
            return abstractRunnableC37184j;
        }
        if (abstractRunnableC37184j.taskContext.mo152981f0() == 0 && c37174c.state == WorkerState.BLOCKING) {
            return abstractRunnableC37184j;
        }
        c37174c.mayHaveLocalTasks = true;
        return c37174c.localQueue.m152991a(abstractRunnableC37184j, z11);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws InterruptedException {
        m152969x0(10000L);
    }

    /* renamed from: h */
    public final boolean m152951h(AbstractRunnableC37184j abstractRunnableC37184j) {
        return abstractRunnableC37184j.taskContext.mo152981f0() == 1 ? this.f137444f.m152597a(abstractRunnableC37184j) : this.f137443e.m152597a(abstractRunnableC37184j);
    }

    public final boolean isTerminated() {
        return f137424k.get(this) != 0;
    }

    /* renamed from: m0 */
    public final int m152955m0() {
        return (int) ((f137423j.get(this) & f137433t) >> 42);
    }

    /* renamed from: o0 */
    public final long m152957o0() {
        return f137423j.addAndGet(this, 2097152L);
    }

    /* renamed from: p */
    public final int m152958p() {
        synchronized (this.f137445g) {
            try {
                if (isTerminated()) {
                    return -1;
                }
                AtomicLongFieldUpdater atomicLongFieldUpdater = f137423j;
                long j11 = atomicLongFieldUpdater.get(this);
                int i11 = (int) (j11 & 2097151);
                int iM168385u = C41577u.m168385u(i11 - ((int) ((j11 & f137431r) >> 21)), 0);
                if (iM168385u >= this.f137439a) {
                    return 0;
                }
                if (i11 >= this.f137440b) {
                    return 0;
                }
                int i12 = ((int) (f137423j.get(this) & 2097151)) + 1;
                if (i12 <= 0 || this.f137445g.m152495b(i12) != null) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                C37174c c37174c = new C37174c(this, i12);
                this.f137445g.m152496c(i12, c37174c);
                if (i12 != ((int) (2097151 & atomicLongFieldUpdater.incrementAndGet(this)))) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                int i13 = iM168385u + 1;
                c37174c.start();
                return i13;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: p0 */
    public final int m152959p0() {
        return (int) (f137423j.incrementAndGet(this) & 2097151);
    }

    @NotNull
    /* renamed from: q */
    public final AbstractRunnableC37184j m152960q(@NotNull Runnable runnable, @NotNull InterfaceC37185k interfaceC37185k) {
        long jMo152983a = C37188n.f137473f.mo152983a();
        if (!(runnable instanceof AbstractRunnableC37184j)) {
            return new C37187m(runnable, jMo152983a, interfaceC37185k);
        }
        AbstractRunnableC37184j abstractRunnableC37184j = (AbstractRunnableC37184j) runnable;
        abstractRunnableC37184j.submissionTime = jMo152983a;
        abstractRunnableC37184j.taskContext = interfaceC37185k;
        return abstractRunnableC37184j;
    }

    /* renamed from: s0 */
    public final C37174c m152963s0() {
        AtomicLongFieldUpdater atomicLongFieldUpdater = f137422i;
        while (true) {
            long j11 = atomicLongFieldUpdater.get(this);
            C37174c c37174cM152495b = this.f137445g.m152495b((int) (2097151 & j11));
            if (c37174cM152495b == null) {
                return null;
            }
            long j12 = (2097152 + j11) & f137437x;
            int iM152962r0 = m152962r0(c37174cM152495b);
            if (iM152962r0 >= 0 && f137422i.compareAndSet(this, j11, iM152962r0 | j12)) {
                c37174cM152495b.setNextParkedWorker(f137425l);
                return c37174cM152495b;
            }
        }
    }

    @NotNull
    public String toString() {
        ArrayList arrayList = new ArrayList();
        int iM152494a = this.f137445g.m152494a();
        int i11 = 0;
        int i12 = 0;
        int i13 = 0;
        int i14 = 0;
        int i15 = 0;
        for (int i16 = 1; i16 < iM152494a; i16++) {
            C37174c c37174cM152495b = this.f137445g.m152495b(i16);
            if (c37174cM152495b != null) {
                int iM152995f = c37174cM152495b.localQueue.m152995f();
                int i17 = C37173b.f137446a[c37174cM152495b.state.ordinal()];
                if (i17 == 1) {
                    i13++;
                } else if (i17 == 2) {
                    i12++;
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(iM152995f);
                    sb2.append('b');
                    arrayList.add(sb2.toString());
                } else if (i17 == 3) {
                    i11++;
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append(iM152995f);
                    sb3.append('c');
                    arrayList.add(sb3.toString());
                } else if (i17 == 4) {
                    i14++;
                    if (iM152995f > 0) {
                        StringBuilder sb4 = new StringBuilder();
                        sb4.append(iM152995f);
                        sb4.append('d');
                        arrayList.add(sb4.toString());
                    }
                } else if (i17 == 5) {
                    i15++;
                }
            }
        }
        long j11 = f137423j.get(this);
        return this.f137442d + '@' + C37125r0.m152749b(this) + "[Pool Size {core = " + this.f137439a + ", max = " + this.f137440b + "}, Worker States {CPU = " + i11 + ", blocking = " + i12 + ", parked = " + i13 + ", dormant = " + i14 + ", terminated = " + i15 + "}, running workers queues = " + arrayList + ", global CPU queue size = " + this.f137443e.m152599c() + ", global blocking queue size = " + this.f137444f.m152599c() + ", Control State {created workers= " + ((int) (2097151 & j11)) + ", blocking tasks = " + ((int) ((f137431r & j11) >> 21)) + ", CPUs acquired = " + (this.f137439a - ((int) ((f137433t & j11) >> 42))) + "}]";
    }

    /* renamed from: u0 */
    public final void m152965u0(@NotNull C37174c c37174c, int i11, int i12) {
        AtomicLongFieldUpdater atomicLongFieldUpdater = f137422i;
        while (true) {
            long j11 = atomicLongFieldUpdater.get(this);
            int iM152962r0 = (int) (2097151 & j11);
            long j12 = (2097152 + j11) & f137437x;
            if (iM152962r0 == i11) {
                iM152962r0 = i12 == 0 ? m152962r0(c37174c) : i12;
            }
            if (iM152962r0 >= 0 && f137422i.compareAndSet(this, j11, j12 | iM152962r0)) {
                return;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x005b  */
    /* renamed from: x0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m152969x0(long j11) throws InterruptedException {
        int i11;
        AbstractRunnableC37184j abstractRunnableC37184jM152604h;
        if (f137424k.compareAndSet(this, 0, 1)) {
            C37174c c37174cM152947D = m152947D();
            synchronized (this.f137445g) {
                i11 = (int) (f137423j.get(this) & 2097151);
            }
            if (1 <= i11) {
                int i12 = 1;
                while (true) {
                    C37174c c37174cM152495b = this.f137445g.m152495b(i12);
                    C35645f0.m144273m(c37174cM152495b);
                    C37174c c37174c = c37174cM152495b;
                    if (c37174c != c37174cM152947D) {
                        while (c37174c.isAlive()) {
                            LockSupport.unpark(c37174c);
                            c37174c.join(j11);
                        }
                        c37174c.localQueue.m152996g(this.f137444f);
                    }
                    if (i12 == i11) {
                        break;
                    } else {
                        i12++;
                    }
                }
            }
            this.f137444f.m152598b();
            this.f137443e.m152598b();
            while (true) {
                if (c37174cM152947D == null) {
                    abstractRunnableC37184jM152604h = this.f137443e.m152604h();
                    if (abstractRunnableC37184jM152604h == null && (abstractRunnableC37184jM152604h = this.f137444f.m152604h()) == null) {
                        break;
                    }
                } else {
                    abstractRunnableC37184jM152604h = c37174cM152947D.findTask(true);
                    if (abstractRunnableC37184jM152604h != null) {
                        continue;
                    }
                }
                m152968w0(abstractRunnableC37184jM152604h);
            }
            if (c37174cM152947D != null) {
                c37174cM152947D.tryReleaseCpu(WorkerState.TERMINATED);
            }
            f137422i.set(this, 0L);
            f137423j.set(this, 0L);
        }
    }

    /* renamed from: y0 */
    public final void m152970y0(long j11, boolean z11) {
        if (z11 || m152948E0() || m152946C0(j11)) {
            return;
        }
        m152948E0();
    }

    /* renamed from: B0 */
    public final boolean m152945B0() {
        long j11;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f137423j;
        do {
            j11 = atomicLongFieldUpdater.get(this);
            if (((int) ((f137433t & j11) >> 42)) != 0) {
            } else {
                return false;
            }
        } while (!f137423j.compareAndSet(this, j11, j11 - 4398046511104L));
        return true;
    }

    /* renamed from: C0 */
    public final boolean m152946C0(long j11) {
        if (C41577u.m168385u(((int) (2097151 & j11)) - ((int) ((j11 & f137431r) >> 21)), 0) < this.f137439a) {
            int iM152958p = m152958p();
            if (iM152958p == 1 && this.f137439a > 1) {
                m152958p();
            }
            if (iM152958p > 0) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: D */
    public final C37174c m152947D() {
        C37174c c37174c;
        Thread threadCurrentThread = Thread.currentThread();
        if (threadCurrentThread instanceof C37174c) {
            c37174c = (C37174c) threadCurrentThread;
        } else {
            c37174c = null;
        }
        if (c37174c == null || !C35645f0.m144267g(CoroutineScheduler.this, this)) {
            return null;
        }
        return c37174c;
    }

    /* renamed from: E0 */
    public final boolean m152948E0() {
        C37174c c37174cM152963s0;
        do {
            c37174cM152963s0 = m152963s0();
            if (c37174cM152963s0 == null) {
                return false;
            }
        } while (!C37174c.workerCtl$FU.compareAndSet(c37174cM152963s0, -1, 0));
        LockSupport.unpark(c37174cM152963s0);
        return true;
    }

    /* renamed from: c0 */
    public final void m152949c0() {
        f137423j.addAndGet(this, f137437x);
    }

    /* renamed from: f0 */
    public final int m152950f0() {
        return (int) (f137423j.getAndDecrement(this) & 2097151);
    }

    /* renamed from: i0 */
    public final void m152953i0(@NotNull Runnable runnable, @NotNull InterfaceC37185k interfaceC37185k, boolean z11) {
        boolean z12;
        long jAddAndGet;
        AbstractC36790b abstractC36790bM151149b = C36795c.m151149b();
        if (abstractC36790bM151149b != null) {
            abstractC36790bM151149b.m151121e();
        }
        AbstractRunnableC37184j abstractRunnableC37184jM152960q = m152960q(runnable, interfaceC37185k);
        boolean z13 = false;
        if (abstractRunnableC37184jM152960q.taskContext.mo152981f0() == 1) {
            z12 = true;
        } else {
            z12 = false;
        }
        if (z12) {
            jAddAndGet = f137423j.addAndGet(this, 2097152L);
        } else {
            jAddAndGet = 0;
        }
        C37174c c37174cM152947D = m152947D();
        AbstractRunnableC37184j abstractRunnableC37184jM152944A0 = m152944A0(c37174cM152947D, abstractRunnableC37184jM152960q, z11);
        if (abstractRunnableC37184jM152944A0 != null && !m152951h(abstractRunnableC37184jM152944A0)) {
            throw new RejectedExecutionException(this.f137442d + " was terminated");
        }
        if (z11 && c37174cM152947D != null) {
            z13 = true;
        }
        if (z12) {
            m152970y0(jAddAndGet, z13);
        } else {
            if (z13) {
                return;
            }
            m152971z0();
        }
    }

    /* renamed from: n0 */
    public final int m152956n0() {
        return (int) (f137423j.get(this) & 2097151);
    }

    /* renamed from: q0 */
    public final void m152961q0(AtomicLongFieldUpdater atomicLongFieldUpdater, InterfaceC39210l<? super Long, C35487h2> interfaceC39210l, Object obj) {
        while (true) {
            interfaceC39210l.invoke(Long.valueOf(atomicLongFieldUpdater.get(obj)));
        }
    }

    /* renamed from: r0 */
    public final int m152962r0(C37174c c37174c) {
        Object nextParkedWorker = c37174c.getNextParkedWorker();
        while (nextParkedWorker != f137425l) {
            if (nextParkedWorker == null) {
                return 0;
            }
            C37174c c37174c2 = (C37174c) nextParkedWorker;
            int indexInArray = c37174c2.getIndexInArray();
            if (indexInArray != 0) {
                return indexInArray;
            }
            nextParkedWorker = c37174c2.getNextParkedWorker();
        }
        return -1;
    }

    /* renamed from: t0 */
    public final boolean m152964t0(@NotNull C37174c c37174c) {
        long j11;
        long j12;
        int indexInArray;
        if (c37174c.getNextParkedWorker() != f137425l) {
            return false;
        }
        AtomicLongFieldUpdater atomicLongFieldUpdater = f137422i;
        do {
            j11 = atomicLongFieldUpdater.get(this);
            j12 = (2097152 + j11) & f137437x;
            indexInArray = c37174c.getIndexInArray();
            c37174c.setNextParkedWorker(this.f137445g.m152495b((int) (2097151 & j11)));
        } while (!f137422i.compareAndSet(this, j11, j12 | indexInArray));
        return true;
    }

    /* renamed from: v */
    public final int m152966v(long j11) {
        return (int) (j11 & 2097151);
    }

    /* renamed from: v0 */
    public final long m152967v0() {
        return f137423j.addAndGet(this, 4398046511104L);
    }

    /* renamed from: w0 */
    public final void m152968w0(@NotNull AbstractRunnableC37184j abstractRunnableC37184j) {
        try {
            abstractRunnableC37184j.run();
        } catch (Throwable th2) {
            try {
                Thread threadCurrentThread = Thread.currentThread();
                threadCurrentThread.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread, th2);
                AbstractC36790b abstractC36790bM151149b = C36795c.m151149b();
                if (abstractC36790bM151149b != null) {
                    abstractC36790bM151149b.m151122f();
                }
            } finally {
                AbstractC36790b abstractC36790bM151149b2 = C36795c.m151149b();
                if (abstractC36790bM151149b2 != null) {
                    abstractC36790bM151149b2.m151122f();
                }
            }
        }
    }

    /* renamed from: z0 */
    public final void m152971z0() {
        if (m152948E0() || m152941D0(this, 0L, 1, null)) {
            return;
        }
        m152948E0();
    }

    /* renamed from: i */
    public final int m152952i(long j11) {
        return (int) ((j11 & f137433t) >> 42);
    }

    /* renamed from: j */
    public final int m152954j(long j11) {
        return (int) ((j11 & f137431r) >> 21);
    }

    public /* synthetic */ CoroutineScheduler(int i11, int i12, long j11, String str, int i13, DefaultConstructorMarker defaultConstructorMarker) {
        this(i11, i12, (i13 & 4) != 0 ? C37188n.f137472e : j11, (i13 & 8) != 0 ? C37188n.f137468a : str);
    }
}
