package com.networkbench.agent.impl.instrumentation;

import android.os.AsyncTask;
import com.networkbench.agent.impl.asyncaction.C29123m;
import com.networkbench.agent.impl.p391d.C29243f;
import com.networkbench.agent.impl.p391d.InterfaceC29242e;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class NBSAsyncTaskInstrument {
    private static final InterfaceC29242e log = C29243f.m117462a();
    private static C29123m handlerController = new C29123m();

    public static final AsyncTask<Object, Object, Object> execute(AsyncTask asyncTask, Object... objArr) {
        try {
            handlerController.m116860a(asyncTask);
            return asyncTask.execute(objArr);
        } catch (Throwable th2) {
            try {
                log.mo117455a("error AsyncTask execute ", th2);
                return asyncTask.execute(objArr);
            } catch (Throwable unused) {
                return asyncTask.execute(objArr);
            }
        }
    }

    public static final AsyncTask<Object, Object, Object> executeOnExecutor(AsyncTask asyncTask, Executor executor, Object... objArr) {
        try {
            handlerController.m116860a(asyncTask);
            return asyncTask.executeOnExecutor(executor, objArr);
        } catch (Throwable th2) {
            try {
                log.mo117455a("error AsyncTask executeOnExecutor ", th2);
                return asyncTask.executeOnExecutor(executor, objArr);
            } catch (Throwable unused) {
                return asyncTask.executeOnExecutor(executor, objArr);
            }
        }
    }
}
