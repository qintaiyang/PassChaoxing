package com.networkbench.agent.impl.base.loop;

import android.os.Handler;
import com.networkbench.agent.impl.base.Monitor;
import com.networkbench.agent.impl.base.loop.LoopMonitor;
import java.util.concurrent.Callable;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public abstract class LoopMonitor<C> extends Monitor<C> implements Callable<LoopState> {

    @NotNull
    public static final Companion Companion = new Companion(null);
    private static final long DEFAULT_LOOP_INTERVAL = 1000;
    private volatile boolean mIsLoopStopped = true;
    private final LoopMonitor$mLoopRunnable$1 mLoopRunnable = new Runnable() { // from class: com.networkbench.agent.impl.base.loop.LoopMonitor$mLoopRunnable$1
        @Override // java.lang.Runnable
        public void run() {
            try {
                if (!C35645f0.m144267g(this.this$0.call(), LoopMonitor.LoopState.Terminate.INSTANCE) && !this.this$0.mIsLoopStopped) {
                    this.this$0.getLoopHandler().removeCallbacks(this);
                    this.this$0.getLoopHandler().postDelayed(this, this.this$0.getLoopInterval());
                }
            } catch (Throwable unused) {
            }
        }
    };

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static abstract class LoopState {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        public static final class Continue extends LoopState {

            @NotNull
            public static final Continue INSTANCE = new Continue();

            private Continue() {
                super(null);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        public static final class Terminate extends LoopState {

            @NotNull
            public static final Terminate INSTANCE = new Terminate();

            private Terminate() {
                super(null);
            }
        }

        private LoopState() {
        }

        public /* synthetic */ LoopState(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public void stopLoop() {
        this.mIsLoopStopped = true;
        getLoopHandler().removeCallbacks(this.mLoopRunnable);
    }

    public static /* synthetic */ void startLoop$default(LoopMonitor loopMonitor, boolean z11, boolean z12, long j11, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: startLoop");
        }
        if ((i11 & 1) != 0) {
            z11 = true;
        }
        if ((i11 & 2) != 0) {
            z12 = false;
        }
        if ((i11 & 4) != 0) {
            j11 = 0;
        }
        loopMonitor.startLoop(z11, z12, j11);
    }

    public long getLoopInterval() {
        return 1000L;
    }

    public void startLoop(boolean z11, boolean z12, long j11) {
        if (z11) {
            getLoopHandler().removeCallbacks(this.mLoopRunnable);
        }
        if (z12) {
            getLoopHandler().postAtFrontOfQueue(this.mLoopRunnable);
        } else {
            getLoopHandler().postDelayed(this.mLoopRunnable, j11);
        }
        this.mIsLoopStopped = false;
    }

    @NotNull
    public Handler getLoopHandler() {
        return getCommonConfig().getLoopHandlerInvoker$koom_monitor_base_release().invoke();
    }
}
