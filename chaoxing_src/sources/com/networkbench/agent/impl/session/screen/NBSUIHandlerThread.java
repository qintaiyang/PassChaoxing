package com.networkbench.agent.impl.session.screen;

import android.os.HandlerThread;
import android.os.Looper;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class NBSUIHandlerThread {
    private static NBSUIHandlerThread instance;
    private HandlerThread uiHandlerThread;

    public static synchronized NBSUIHandlerThread getInstance() {
        try {
            if (instance == null) {
                instance = new NBSUIHandlerThread();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return instance;
    }

    public Looper getUIHandlerLooper() {
        return this.uiHandlerThread.getLooper();
    }

    private NBSUIHandlerThread() {
        HandlerThread handlerThread = new HandlerThread("nbs ui handler");
        this.uiHandlerThread = handlerThread;
        handlerThread.start();
    }
}
