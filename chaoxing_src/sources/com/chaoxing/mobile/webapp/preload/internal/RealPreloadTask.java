package com.chaoxing.mobile.webapp.preload.internal;

import com.chaoxing.android.log.AbstractC6346o;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.mobile.webapp.preload.PreloadTask;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class RealPreloadTask implements Runnable {
    private InterfaceC23284a preloadCallback;
    private PreloadTask preloadTask;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
    private PreloadState preloadState = PreloadState.INIT;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum PreloadState {
        INIT,
        LOADING,
        LOAD_SUCCESS,
        LOAD_FAIL
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.preload.internal.RealPreloadTask$a */
    public interface InterfaceC23284a {
        /* renamed from: a */
        void mo93284a(boolean success);
    }

    public RealPreloadTask(PreloadTask preloadTask) {
        this.preloadTask = preloadTask;
    }

    public PreloadTask getTask() {
        return this.preloadTask;
    }

    public String getUniqueId() {
        return C23287c.m93287b(this.preloadTask);
    }

    public boolean isNeedReload() {
        PreloadState preloadState = this.preloadState;
        return preloadState == PreloadState.INIT || preloadState == PreloadState.LOAD_FAIL;
    }

    public void setPreloadCallback(InterfaceC23284a callback) {
        this.preloadCallback = callback;
    }

    public void setTask(PreloadTask preloadTask) {
        this.preloadTask = preloadTask;
        this.preloadState = PreloadState.INIT;
    }

    @Override // java.lang.Runnable
    public void run() {
        NBSRunnableInstrumentation.preRunMethod(this);
        PreloadState preloadState = this.preloadState;
        PreloadState preloadState2 = PreloadState.LOAD_SUCCESS;
        if (preloadState == preloadState2) {
            InterfaceC23284a interfaceC23284a = this.preloadCallback;
            if (interfaceC23284a != null) {
                interfaceC23284a.mo93284a(true);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            return;
        }
        AbstractC6346o abstractC6346oM22919d = C6335d.m22919d();
        String str = PreloadDispatcher.f85876f;
        abstractC6346oM22919d.mo22905d(str, "preload task loading:" + getUniqueId());
        this.preloadState = PreloadState.LOADING;
        try {
            if (this.preloadTask != null) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                boolean zBooleanValue = this.preloadTask.getData().booleanValue();
                if (!zBooleanValue) {
                    preloadState2 = PreloadState.LOAD_FAIL;
                }
                this.preloadState = preloadState2;
                InterfaceC23284a interfaceC23284a2 = this.preloadCallback;
                if (interfaceC23284a2 != null) {
                    interfaceC23284a2.mo93284a(zBooleanValue);
                }
                C6335d.m22919d().mo22905d(str, "preload task loaded:" + getUniqueId() + " time:" + (System.currentTimeMillis() - jCurrentTimeMillis));
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
        } catch (Throwable unused) {
            C6335d.m22919d().mo22905d(PreloadDispatcher.f85876f, "preload task " + getUniqueId() + " error");
        }
        this.preloadState = PreloadState.LOAD_FAIL;
        InterfaceC23284a interfaceC23284a3 = this.preloadCallback;
        if (interfaceC23284a3 != null) {
            interfaceC23284a3.mo93284a(false);
        }
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
