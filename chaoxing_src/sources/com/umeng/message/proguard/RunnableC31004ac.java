package com.umeng.message.proguard;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.umeng.message.MessageSharedPrefs;
import com.umeng.message.common.UPLog;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.umeng.message.proguard.ac */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class RunnableC31004ac implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ String f119716a;

    /* renamed from: b */
    public final /* synthetic */ MessageSharedPrefs f119717b;

    /* renamed from: c */
    public final /* synthetic */ C31008ag f119718c;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public RunnableC31004ac(C31008ag c31008ag, String str, MessageSharedPrefs messageSharedPrefs) {
        this.f119718c = c31008ag;
        this.f119716a = str;
        this.f119717b = messageSharedPrefs;
    }

    @Override // java.lang.Runnable
    public final void run() {
        NBSRunnableInstrumentation.preRunMethod(this);
        try {
            this.f119718c.f119734a.m126657a(this.f119716a);
            UPLog.m126627i("Track", "trackRegister deviceToken:", this.f119717b.m126609a());
        } catch (Throwable th2) {
            try {
                UPLog.m126625e("Track", th2);
            } finally {
                C31008ag.f119733e = false;
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }
    }
}
