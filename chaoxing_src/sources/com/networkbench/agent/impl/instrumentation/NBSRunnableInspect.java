package com.networkbench.agent.impl.instrumentation;

import com.networkbench.agent.impl.asyncaction.C29121k;
import com.networkbench.agent.impl.asyncaction.C29126p;
import com.networkbench.agent.impl.asyncaction.NBSRunnableHandler;
import com.networkbench.agent.impl.util.C29705p;
import com.networkbench.agent.impl.util.Logger;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class NBSRunnableInspect {
    private static final String TAG = "NBSAgent.NBSRunnableInspect";
    private long initTimeStamp;
    private NBSRunnableHandler runnableHandler;

    public void releaseHandler() {
        this.runnableHandler = null;
    }

    public NBSRunnableInspect() {
        try {
            if (requestEnvionmentFit()) {
                Logger.debug(TAG, "request envionment is ok");
                this.runnableHandler = new NBSRunnableHandler(getTraceEngineAdapter());
            }
            this.initTimeStamp = System.currentTimeMillis();
        } catch (Throwable th2) {
            Logger.error(TAG, "error init NBSRunnableInspect", th2);
        }
    }

    public void preRunMethod() {
        try {
            NBSRunnableHandler nBSRunnableHandler = this.runnableHandler;
            if (nBSRunnableHandler != null) {
                nBSRunnableHandler.preMethod();
                C29121k.m116854a(this);
            }
        } catch (Throwable th2) {
            Logger.error(TAG, "error preRunMethod", th2);
        }
    }

    public void sufRunMethod() {
        try {
            NBSRunnableHandler nBSRunnableHandler = this.runnableHandler;
            if (nBSRunnableHandler != null) {
                nBSRunnableHandler.sufMethod();
                releaseHandler();
                C29121k.m116855b(this);
            }
        } catch (Throwable th2) {
            Logger.error(TAG, "error sufRunMethod", th2);
        }
    }

    private C29126p getTraceEngineAdapter() {
        return C29126p.m116874a();
    }

    private boolean requestEnvionmentFit() {
        if (!C29705p.m119822v().m119883ah()) {
            Logger.debug(TAG, "ui is closed");
            return false;
        }
        C29126p traceEngineAdapter = getTraceEngineAdapter();
        if (traceEngineAdapter == null || traceEngineAdapter.m116885d() == null) {
            return false;
        }
        return true;
    }

    public boolean isOverTime() {
        if (System.currentTimeMillis() - this.initTimeStamp >= 60000) {
            return true;
        }
        return false;
    }
}
