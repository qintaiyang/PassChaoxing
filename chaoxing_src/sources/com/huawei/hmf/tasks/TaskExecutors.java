package com.huawei.hmf.tasks;

import com.huawei.hmf.tasks.p304a.C27227a;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class TaskExecutors {
    private static final TaskExecutors INSTANCE = new TaskExecutors();
    private final ExecutorService mBackground = C27227a.m109377a();
    private final Executor mImmediate = new ImmediateExecutor();
    private final Executor mUiThread = C27227a.m109378b();

    public static final class ImmediateExecutor implements Executor {
        @Override // java.util.concurrent.Executor
        public final void execute(Runnable runnable) {
            runnable.run();
        }
    }

    public static ExecutorService background() {
        return INSTANCE.mBackground;
    }

    public static Executor immediate() {
        return INSTANCE.mImmediate;
    }

    public static Executor uiThread() {
        return INSTANCE.mUiThread;
    }

    private TaskExecutors() {
    }
}
