package kotlinx.coroutines.internal;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.C35487h2;
import kotlin.DeprecationLevel;
import kotlin.InterfaceC35700o;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.InterfaceC35450i;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlinx.coroutines.C37095l0;
import kotlinx.coroutines.C37218t0;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.InterfaceC37014g1;
import kotlinx.coroutines.InterfaceC37109o;
import kotlinx.coroutines.InterfaceC37170s1;
import kotlinx.coroutines.InterfaceC37230w0;
import kotlinx.coroutines.InterfaceC37239y1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p50.InterfaceC38939x;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nLimitedDispatcher.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LimitedDispatcher.kt\nkotlinx/coroutines/internal/LimitedDispatcher\n+ 2 Synchronized.common.kt\nkotlinx/coroutines/internal/Synchronized_commonKt\n+ 3 Synchronized.kt\nkotlinx/coroutines/internal/SynchronizedKt\n*L\n1#1,134:1\n66#1,8:135\n66#1,8:143\n28#2,4:151\n28#2,4:156\n20#3:155\n20#3:160\n*S KotlinDebug\n*F\n+ 1 LimitedDispatcher.kt\nkotlinx/coroutines/internal/LimitedDispatcher\n*L\n48#1:135,8\n55#1:143,8\n79#1:151,4\n92#1:156,4\n79#1:155\n92#1:160\n*E\n"})
/* renamed from: kotlinx.coroutines.internal.r */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C37066r extends CoroutineDispatcher implements InterfaceC37230w0 {

    /* renamed from: f */
    @NotNull
    public static final AtomicIntegerFieldUpdater f137223f = AtomicIntegerFieldUpdater.newUpdater(C37066r.class, "runningWorkers");

    /* renamed from: a */
    @NotNull
    public final CoroutineDispatcher f137224a;

    /* renamed from: b */
    public final int f137225b;

    /* renamed from: c */
    public final /* synthetic */ InterfaceC37230w0 f137226c;

    /* renamed from: d */
    @NotNull
    public final C37078x<Runnable> f137227d;

    /* renamed from: e */
    @NotNull
    public final Object f137228e;

    @InterfaceC38939x
    private volatile int runningWorkers;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: kotlinx.coroutines.internal.r$a */
    public final class a implements Runnable {

        @NotNull
        private Runnable currentTask;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public a(@NotNull Runnable runnable) {
            this.currentTask = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            int i11 = 0;
            while (true) {
                try {
                    this.currentTask.run();
                } catch (Throwable th2) {
                    C37095l0.m152673b(EmptyCoroutineContext.INSTANCE, th2);
                }
                Runnable runnableM152561o0 = C37066r.this.m152561o0();
                if (runnableM152561o0 == null) {
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return;
                }
                this.currentTask = runnableM152561o0;
                i11++;
                if (i11 >= 16 && C37066r.this.f137224a.isDispatchNeeded(C37066r.this)) {
                    C37066r.this.f137224a.dispatch(C37066r.this, this);
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return;
                }
            }
        }
    }

    @Override // kotlinx.coroutines.InterfaceC37230w0
    @InterfaceC35700o(level = DeprecationLevel.ERROR, message = "Deprecated without replacement as an internal method never intended for public use")
    @Nullable
    public Object delay(long j11, @NotNull InterfaceC35446e<? super C35487h2> interfaceC35446e) {
        return this.f137226c.delay(j11, interfaceC35446e);
    }

    @Override // kotlinx.coroutines.CoroutineDispatcher
    public void dispatch(@NotNull InterfaceC35450i interfaceC35450i, @NotNull Runnable runnable) {
        Runnable runnableM152561o0;
        this.f137227d.m152597a(runnable);
        if (f137223f.get(this) >= this.f137225b || !m152562p0() || (runnableM152561o0 = m152561o0()) == null) {
            return;
        }
        this.f137224a.dispatch(this, new a(runnableM152561o0));
    }

    @Override // kotlinx.coroutines.CoroutineDispatcher
    @InterfaceC37239y1
    public void dispatchYield(@NotNull InterfaceC35450i interfaceC35450i, @NotNull Runnable runnable) {
        Runnable runnableM152561o0;
        this.f137227d.m152597a(runnable);
        if (f137223f.get(this) >= this.f137225b || !m152562p0() || (runnableM152561o0 = m152561o0()) == null) {
            return;
        }
        this.f137224a.dispatchYield(this, new a(runnableM152561o0));
    }

    @Override // kotlinx.coroutines.InterfaceC37230w0
    @NotNull
    public InterfaceC37014g1 invokeOnTimeout(long j11, @NotNull Runnable runnable, @NotNull InterfaceC35450i interfaceC35450i) {
        return this.f137226c.invokeOnTimeout(j11, runnable, interfaceC35450i);
    }

    /* renamed from: n0 */
    public final void m152560n0(Runnable runnable, InterfaceC39210l<? super a, C35487h2> interfaceC39210l) {
        Runnable runnableM152561o0;
        this.f137227d.m152597a(runnable);
        if (f137223f.get(this) < this.f137225b && m152562p0() && (runnableM152561o0 = m152561o0()) != null) {
            interfaceC39210l.invoke(new a(runnableM152561o0));
        }
    }

    /* renamed from: o0 */
    public final Runnable m152561o0() {
        while (true) {
            Runnable runnableM152604h = this.f137227d.m152604h();
            if (runnableM152604h != null) {
                return runnableM152604h;
            }
            synchronized (this.f137228e) {
                AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f137223f;
                atomicIntegerFieldUpdater.decrementAndGet(this);
                if (this.f137227d.m152599c() == 0) {
                    return null;
                }
                atomicIntegerFieldUpdater.incrementAndGet(this);
            }
        }
    }

    /* renamed from: p0 */
    public final boolean m152562p0() {
        synchronized (this.f137228e) {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f137223f;
            if (atomicIntegerFieldUpdater.get(this) >= this.f137225b) {
                return false;
            }
            atomicIntegerFieldUpdater.incrementAndGet(this);
            return true;
        }
    }

    @Override // kotlinx.coroutines.InterfaceC37230w0
    public void scheduleResumeAfterDelay(long j11, @NotNull InterfaceC37109o<? super C35487h2> interfaceC37109o) {
        this.f137226c.scheduleResumeAfterDelay(j11, interfaceC37109o);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C37066r(@NotNull CoroutineDispatcher coroutineDispatcher, int i11) {
        InterfaceC37230w0 interfaceC37230w0;
        this.f137224a = coroutineDispatcher;
        this.f137225b = i11;
        if (coroutineDispatcher instanceof InterfaceC37230w0) {
            interfaceC37230w0 = (InterfaceC37230w0) coroutineDispatcher;
        } else {
            interfaceC37230w0 = null;
        }
        this.f137226c = interfaceC37230w0 == null ? C37218t0.m153154a() : interfaceC37230w0;
        this.f137227d = new C37078x<>(false);
        this.f137228e = new Object();
    }

    @Override // kotlinx.coroutines.CoroutineDispatcher
    @InterfaceC37170s1
    @NotNull
    public CoroutineDispatcher limitedParallelism(int i11) {
        C37068s.m152564a(i11);
        if (i11 >= this.f137225b) {
            return this;
        }
        return super.limitedParallelism(i11);
    }
}
