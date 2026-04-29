package kotlinx.coroutines.scheduling;

import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.coroutines.InterfaceC35450i;
import kotlinx.coroutines.ExecutorCoroutineDispatcher;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p50.InterfaceC38939x;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlinx.coroutines.scheduling.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class ExecutorC37180f extends ExecutorCoroutineDispatcher implements InterfaceC37185k, Executor {

    /* renamed from: g */
    @NotNull
    public static final AtomicIntegerFieldUpdater f137455g = AtomicIntegerFieldUpdater.newUpdater(ExecutorC37180f.class, "inFlightTasks");

    /* renamed from: b */
    @NotNull
    public final C37178d f137456b;

    /* renamed from: c */
    public final int f137457c;

    /* renamed from: d */
    @Nullable
    public final String f137458d;

    /* renamed from: e */
    public final int f137459e;

    /* renamed from: f */
    @NotNull
    public final ConcurrentLinkedQueue<Runnable> f137460f = new ConcurrentLinkedQueue<>();

    @InterfaceC38939x
    private volatile int inFlightTasks;

    @Override // kotlinx.coroutines.CoroutineDispatcher
    public void dispatch(@NotNull InterfaceC35450i interfaceC35450i, @NotNull Runnable runnable) {
        m152982m0(runnable, false);
    }

    @Override // kotlinx.coroutines.CoroutineDispatcher
    public void dispatchYield(@NotNull InterfaceC35450i interfaceC35450i, @NotNull Runnable runnable) {
        m152982m0(runnable, true);
    }

    @Override // java.util.concurrent.Executor
    public void execute(@NotNull Runnable runnable) {
        m152982m0(runnable, false);
    }

    @Override // kotlinx.coroutines.scheduling.InterfaceC37185k
    /* renamed from: D */
    public void mo152980D() {
        Runnable runnablePoll = this.f137460f.poll();
        if (runnablePoll != null) {
            this.f137456b.m152978p0(runnablePoll, this, true);
            return;
        }
        f137455g.decrementAndGet(this);
        Runnable runnablePoll2 = this.f137460f.poll();
        if (runnablePoll2 == null) {
            return;
        }
        m152982m0(runnablePoll2, true);
    }

    @Override // kotlinx.coroutines.ExecutorCoroutineDispatcher, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        throw new IllegalStateException("Close cannot be invoked on LimitingBlockingDispatcher");
    }

    @Override // kotlinx.coroutines.scheduling.InterfaceC37185k
    /* renamed from: f0 */
    public int mo152981f0() {
        return this.f137459e;
    }

    /* renamed from: m0 */
    public final void m152982m0(Runnable runnable, boolean z11) {
        do {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f137455g;
            if (atomicIntegerFieldUpdater.incrementAndGet(this) <= this.f137457c) {
                this.f137456b.m152978p0(runnable, this, z11);
                return;
            }
            this.f137460f.add(runnable);
            if (atomicIntegerFieldUpdater.decrementAndGet(this) >= this.f137457c) {
                return;
            } else {
                runnable = this.f137460f.poll();
            }
        } while (runnable != null);
    }

    @Override // kotlinx.coroutines.CoroutineDispatcher
    @NotNull
    public String toString() {
        String str = this.f137458d;
        if (str != null) {
            return str;
        }
        return super.toString() + "[dispatcher = " + this.f137456b + ']';
    }

    public ExecutorC37180f(@NotNull C37178d c37178d, int i11, @Nullable String str, int i12) {
        this.f137456b = c37178d;
        this.f137457c = i11;
        this.f137458d = str;
        this.f137459e = i12;
    }

    @Override // kotlinx.coroutines.ExecutorCoroutineDispatcher
    @NotNull
    /* renamed from: l0 */
    public Executor mo151022l0() {
        return this;
    }
}
