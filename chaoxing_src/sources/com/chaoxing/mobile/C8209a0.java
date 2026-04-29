package com.chaoxing.mobile;

import android.content.Context;
import com.chaoxing.study.account.AccountManager;
import com.networkbench.agent.impl.NBSAppAgent;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.a0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C8209a0 {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.a0$a */
    public class a implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            NBSAppAgent.setUserIdentifier(AccountManager.m97946E().m97969F().getPuid());
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* renamed from: b */
    public static void m31508b(Context context) {
        NBSAppAgent.setLicenseKey("06e64917fc9b40c8a19c9b7d02110e24").start(context.getApplicationContext());
    }

    /* renamed from: a */
    public static void m31507a() {
        if (!AccountManager.m97946E().m98012c0()) {
            new Thread(new a()).start();
        }
    }
}
