package com.networkbench.agent.impl.base;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.ExecutorService;
import kotlin.C35487h2;
import kotlin.concurrent.C35438b;
import kotlin.jvm.internal.C35645f0;
import org.jetbrains.annotations.NotNull;
import q50.InterfaceC39199a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class Monitor_ThreadKt {

    @NotNull
    private static final Handler mainHandler = new Handler(Looper.getMainLooper());

    public static final void postOnMainThread(long j11, @NotNull InterfaceC39199a<C35487h2> block) {
        C35645f0.m144276p(block, "block");
        mainHandler.postDelayed(new Monitor_ThreadKt$sam$java_lang_Runnable$0(block), j11);
    }

    public static /* synthetic */ void postOnMainThread$default(long j11, InterfaceC39199a interfaceC39199a, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            j11 = 0;
        }
        postOnMainThread(j11, (InterfaceC39199a<C35487h2>) interfaceC39199a);
    }

    public static final void async(long j11, @NotNull final InterfaceC39199a<C35487h2> block) {
        ExecutorService executorServiceInvoke;
        C35645f0.m144276p(block, "block");
        if (j11 != 0) {
            mainHandler.postDelayed(new Runnable() { // from class: com.networkbench.agent.impl.base.Monitor_ThreadKt.async.1
                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r2v1, types: [com.networkbench.agent.impl.base.Monitor_ThreadKt$sam$java_lang_Runnable$0] */
                @Override // java.lang.Runnable
                public final void run() {
                    ExecutorService executorServiceInvoke2;
                    InterfaceC39199a<ExecutorService> executorServiceInvoker$koom_monitor_base_release = MonitorManager.INSTANCE.getCommonConfig$koom_monitor_base_release().getExecutorServiceInvoker$koom_monitor_base_release();
                    if (executorServiceInvoker$koom_monitor_base_release != null && (executorServiceInvoke2 = executorServiceInvoker$koom_monitor_base_release.invoke()) != null) {
                        InterfaceC39199a monitor_ThreadKt$sam$java_lang_Runnable$0 = block;
                        if (monitor_ThreadKt$sam$java_lang_Runnable$0 != null) {
                            monitor_ThreadKt$sam$java_lang_Runnable$0 = new Monitor_ThreadKt$sam$java_lang_Runnable$0(monitor_ThreadKt$sam$java_lang_Runnable$0);
                        }
                        if (executorServiceInvoke2.submit((Runnable) monitor_ThreadKt$sam$java_lang_Runnable$0) != null) {
                            return;
                        }
                    }
                    C35438b.m143489c(false, false, null, null, 0, new InterfaceC39199a<C35487h2>() { // from class: com.networkbench.agent.impl.base.Monitor_ThreadKt.async.1.1
                        @Override // q50.InterfaceC39199a
                        public /* bridge */ /* synthetic */ C35487h2 invoke() {
                            invoke2();
                            return C35487h2.f133515a;
                        }

                        {
                            super(0);
                        }

                        /* renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2() {
                            block.invoke();
                        }
                    }, 31, null);
                }
            }, j11);
            return;
        }
        InterfaceC39199a<ExecutorService> executorServiceInvoker$koom_monitor_base_release = MonitorManager.INSTANCE.getCommonConfig$koom_monitor_base_release().getExecutorServiceInvoker$koom_monitor_base_release();
        if (executorServiceInvoker$koom_monitor_base_release == null || (executorServiceInvoke = executorServiceInvoker$koom_monitor_base_release.invoke()) == null || executorServiceInvoke.submit(new Monitor_ThreadKt$sam$java_lang_Runnable$0(block)) == null) {
            C35438b.m143489c(false, false, null, null, 0, new InterfaceC39199a<C35487h2>() { // from class: com.networkbench.agent.impl.base.Monitor_ThreadKt.async.2
                @Override // q50.InterfaceC39199a
                public /* bridge */ /* synthetic */ C35487h2 invoke() {
                    invoke2();
                    return C35487h2.f133515a;
                }

                {
                    super(0);
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    block.invoke();
                }
            }, 31, null);
        }
    }

    public static /* synthetic */ void async$default(long j11, InterfaceC39199a interfaceC39199a, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            j11 = 0;
        }
        async(j11, interfaceC39199a);
    }

    @NotNull
    public static final Handler getMainHandler() {
        return mainHandler;
    }

    public static final void postOnMainThread(long j11, @NotNull Runnable runnable) {
        C35645f0.m144276p(runnable, "runnable");
        mainHandler.postDelayed(runnable, j11);
    }

    public static /* synthetic */ void postOnMainThread$default(long j11, Runnable runnable, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            j11 = 0;
        }
        postOnMainThread(j11, runnable);
    }

    public static final void removeCallbacks(@NotNull Runnable runnable) {
        C35645f0.m144276p(runnable, "runnable");
        mainHandler.removeCallbacks(runnable);
    }

    public static final void runOnMainThread(@NotNull InterfaceC39199a<C35487h2> block) {
        C35645f0.m144276p(block, "block");
        if (C35645f0.m144267g(Looper.myLooper(), Looper.getMainLooper())) {
            block.invoke();
        } else {
            mainHandler.post(new Monitor_ThreadKt$sam$java_lang_Runnable$0(block));
        }
    }
}
