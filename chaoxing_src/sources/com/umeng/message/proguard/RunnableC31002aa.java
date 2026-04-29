package com.umeng.message.proguard;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.umeng.message.common.UPLog;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.umeng.message.proguard.aa */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class RunnableC31002aa implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ String f119711a;

    /* renamed from: b */
    public final /* synthetic */ String f119712b;

    /* renamed from: c */
    public final /* synthetic */ String f119713c;

    /* renamed from: d */
    public final /* synthetic */ C31008ag f119714d;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public RunnableC31002aa(C31008ag c31008ag, String str, String str2, String str3) {
        this.f119714d = c31008ag;
        this.f119711a = str;
        this.f119712b = str2;
        this.f119713c = str3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        NBSRunnableInstrumentation.preRunMethod(this);
        try {
            C31008ag.m126650a(this.f119714d, this.f119711a, this.f119712b, this.f119713c);
            NBSRunnableInstrumentation.sufRunMethod(this);
        } catch (Throwable th2) {
            UPLog.m126625e("Track", th2);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }
}
