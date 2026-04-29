package com.networkbench.agent.impl.instrumentation;

import android.os.AsyncTask;
import android.os.Handler;
import android.os.HandlerThread;
import com.networkbench.agent.impl.asyncaction.C29118h;
import com.networkbench.agent.impl.asyncaction.C29122l;
import com.networkbench.agent.impl.asyncaction.C29126p;
import com.networkbench.agent.impl.asyncaction.NBSRunnableHandler;
import com.networkbench.agent.impl.p391d.C29243f;
import com.networkbench.agent.impl.p391d.InterfaceC29242e;
import com.networkbench.agent.impl.util.C29705p;
import com.networkbench.agent.impl.util.C29715z;
import com.networkbench.agent.impl.util.Logger;
import java.util.concurrent.Callable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class NBSRunnableInstrumentation {
    private static final String TAG = "NBSAgent.NBSRunnableInstrumentation";
    private static final InterfaceC29242e log = C29243f.m117462a();
    private static final C29118h controller = new C29118h();

    private static NBSRunnableInspect getRunnableInspect(Object obj) throws Exception {
        Object objM120090a = C29715z.m120090a(obj, "nbsHandler");
        if (objM120090a != null && (objM120090a instanceof NBSRunnableInspect)) {
            return (NBSRunnableInspect) objM120090a;
        }
        Logger.debug(TAG, "not find nbsHandler, please check");
        return null;
    }

    private static boolean isObjectValid(Object obj) {
        return (obj instanceof Runnable) || (obj instanceof Handler) || (obj instanceof AsyncTask) || (obj instanceof Callable);
    }

    public static void threadStartInstrument(Thread thread) {
        try {
            if (controller.m116843a()) {
                if (thread instanceof HandlerThread) {
                    log.mo117454a("thread is HandlerThread, not instrument");
                } else {
                    wrapperThread(thread).start();
                }
            }
        } catch (Throwable th2) {
            try {
                log.mo117455a("threadStartInstrument error:", th2);
            } finally {
                thread.start();
            }
        }
    }

    /* renamed from: a */
    public static C29126p m118546a() {
        return C29126p.m116874a();
    }

    public static void preRunMethod(Object obj) {
        NBSRunnableInspect runnableInspect;
        try {
            if (C29705p.m119822v().m119883ah() && obj != null && isObjectValid(obj) && (runnableInspect = getRunnableInspect(obj)) != null) {
                runnableInspect.preRunMethod();
            }
        } catch (Throwable th2) {
            Logger.error(TAG, "preRunMethod error", th2);
        }
    }

    public static void sufRunMethod(Object obj) {
        NBSRunnableInspect runnableInspect;
        try {
            if (C29705p.m119822v().m119883ah() && obj != null && isObjectValid(obj) && (runnableInspect = getRunnableInspect(obj)) != null) {
                runnableInspect.sufRunMethod();
            }
        } catch (Throwable th2) {
            Logger.error(TAG, "sufRunMethod error", th2);
        }
    }

    private static Thread wrapperThread(Thread thread) {
        return new C29122l(thread, new NBSRunnableHandler(m118546a()));
    }
}
