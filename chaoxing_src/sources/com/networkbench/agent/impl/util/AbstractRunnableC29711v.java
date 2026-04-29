package com.networkbench.agent.impl.util;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.util.v */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public abstract class AbstractRunnableC29711v implements Runnable {
    public abstract void tryCatchRun();

    @Override // java.lang.Runnable
    public void run() {
        try {
            tryCatchRun();
        } catch (Throwable unused) {
        }
    }
}
