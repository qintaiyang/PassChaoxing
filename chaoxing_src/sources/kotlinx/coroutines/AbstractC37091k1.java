package kotlinx.coroutines;

import kotlin.collections.C35395m;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlinx.coroutines.internal.C37068s;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nEventLoop.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EventLoop.common.kt\nkotlinx/coroutines/EventLoop\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,543:1\n1#2:544\n*E\n"})
/* renamed from: kotlinx.coroutines.k1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public abstract class AbstractC37091k1 extends CoroutineDispatcher {
    private boolean shared;

    @Nullable
    private C35395m<AbstractC36779a1<?>> unconfinedQueue;
    private long useCount;

    public boolean shouldBeProcessedFromContext() {
        return false;
    }

    public static /* synthetic */ void decrementUseCount$default(AbstractC37091k1 abstractC37091k1, boolean z11, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: decrementUseCount");
        }
        if ((i11 & 1) != 0) {
            z11 = false;
        }
        abstractC37091k1.decrementUseCount(z11);
    }

    public static /* synthetic */ void incrementUseCount$default(AbstractC37091k1 abstractC37091k1, boolean z11, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: incrementUseCount");
        }
        if ((i11 & 1) != 0) {
            z11 = false;
        }
        abstractC37091k1.incrementUseCount(z11);
    }

    public final void decrementUseCount(boolean z11) {
        long jM152671l0 = this.useCount - m152671l0(z11);
        this.useCount = jM152671l0;
        if (jM152671l0 <= 0 && this.shared) {
            shutdown();
        }
    }

    public final void dispatchUnconfined(@NotNull AbstractC36779a1<?> abstractC36779a1) {
        C35395m<AbstractC36779a1<?>> c35395m = this.unconfinedQueue;
        if (c35395m == null) {
            c35395m = new C35395m<>();
            this.unconfinedQueue = c35395m;
        }
        c35395m.addLast(abstractC36779a1);
    }

    public long getNextTime() {
        C35395m<AbstractC36779a1<?>> c35395m = this.unconfinedQueue;
        return (c35395m == null || c35395m.isEmpty()) ? Long.MAX_VALUE : 0L;
    }

    public final void incrementUseCount(boolean z11) {
        this.useCount += m152671l0(z11);
        if (z11) {
            return;
        }
        this.shared = true;
    }

    public final boolean isActive() {
        return this.useCount > 0;
    }

    public final boolean isUnconfinedLoopActive() {
        return this.useCount >= m152671l0(true);
    }

    public final boolean isUnconfinedQueueEmpty() {
        C35395m<AbstractC36779a1<?>> c35395m = this.unconfinedQueue;
        if (c35395m != null) {
            return c35395m.isEmpty();
        }
        return true;
    }

    /* renamed from: l0 */
    public final long m152671l0(boolean z11) {
        return z11 ? 4294967296L : 1L;
    }

    public final boolean processUnconfinedEvent() {
        AbstractC36779a1<?> abstractC36779a1M142700w;
        C35395m<AbstractC36779a1<?>> c35395m = this.unconfinedQueue;
        if (c35395m == null || (abstractC36779a1M142700w = c35395m.m142700w()) == null) {
            return false;
        }
        abstractC36779a1M142700w.run();
        return true;
    }

    public boolean isEmpty() {
        return isUnconfinedQueueEmpty();
    }

    @Override // kotlinx.coroutines.CoroutineDispatcher
    @NotNull
    public final CoroutineDispatcher limitedParallelism(int i11) {
        C37068s.m152564a(i11);
        return this;
    }

    public long processNextEvent() {
        if (!processUnconfinedEvent()) {
            return Long.MAX_VALUE;
        }
        return 0L;
    }

    public void shutdown() {
    }
}
