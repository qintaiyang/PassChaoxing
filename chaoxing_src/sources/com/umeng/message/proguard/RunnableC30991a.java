package com.umeng.message.proguard;

import android.app.Application;
import android.content.Context;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.umeng.message.MessageSharedPrefs;
import com.umeng.message.common.UPLog;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.umeng.message.proguard.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class RunnableC30991a implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ Context f119666a;

    /* renamed from: b */
    public final /* synthetic */ C31087f f119667b;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public RunnableC30991a(C31087f c31087f, Application application) {
        this.f119667b = c31087f;
        this.f119666a = application;
    }

    @Override // java.lang.Runnable
    public final void run() {
        NBSRunnableInstrumentation.preRunMethod(this);
        try {
            if (!this.f119667b.f119891d.f120049i) {
                String strM126871a = C31286x0.m126871a(MessageSharedPrefs.getInstance(this.f119666a).f119613b.m126875a("ia_cfg"), (String) null);
                if (strM126871a != null && strM126871a.length() > 0) {
                    strM126871a = new String(C30997a5.m126642a(strM126871a));
                }
                if (strM126871a != null && strM126871a.length() > 0) {
                    UPLog.m126627i("Pop", "init config", strM126871a);
                    this.f119667b.f119891d.m126767a(new JSONObject(strM126871a));
                    MessageSharedPrefs messageSharedPrefs = MessageSharedPrefs.getInstance(AbstractC31313z5.m126914a());
                    C31286x0.m126872b(messageSharedPrefs.f119613b.m126875a("ia_count"), String.valueOf(this.f119667b.f119891d.f120042b));
                    C31286x0.m126872b(messageSharedPrefs.f119613b.m126875a("ia_ttl"), String.valueOf(this.f119667b.f119891d.f120044d));
                }
            }
            this.f119667b.f119890c.m126752b();
            NBSRunnableInstrumentation.sufRunMethod(this);
        } catch (Throwable unused) {
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }
}
