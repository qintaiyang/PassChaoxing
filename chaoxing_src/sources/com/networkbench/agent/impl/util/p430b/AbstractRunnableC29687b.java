package com.networkbench.agent.impl.util.p430b;

import com.networkbench.agent.impl.util.Logger;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.util.b.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public abstract class AbstractRunnableC29687b implements Runnable {
    String TAG;
    String name;

    public abstract void operation();

    public AbstractRunnableC29687b(String str, String str2) {
        this.name = str;
        this.TAG = str2;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            operation();
        } catch (Throwable th2) {
            Logger.debug(this.TAG, this.name + "NBSThread  run has an error : " + th2.getMessage());
        }
    }
}
