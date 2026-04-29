package com.networkbench.agent.impl.base.loop;

import android.os.Handler;
import android.os.HandlerThread;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class LoopThread extends HandlerThread {

    @NotNull
    public static final LoopThread INSTANCE;

    @NotNull
    private static final Handler LOOP_HANDLER;

    static {
        LoopThread loopThread = new LoopThread();
        INSTANCE = loopThread;
        loopThread.start();
        LOOP_HANDLER = new Handler(loopThread.getLooper());
    }

    private LoopThread() {
        super("LoopThread", 10);
    }

    @NotNull
    public final Handler getLOOP_HANDLER$koom_monitor_base_release() {
        return LOOP_HANDLER;
    }
}
