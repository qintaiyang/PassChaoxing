package com.umeng.message.proguard;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import org.json.JSONArray;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.umeng.message.proguard.i2 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class RunnableC31123i2 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ C31119h9 f119966a;

    /* renamed from: b */
    public final /* synthetic */ boolean f119967b;

    /* renamed from: c */
    public final /* synthetic */ AbstractC31122i1 f119968c;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public RunnableC31123i2(C31119h9 c31119h9, boolean z11, AbstractC31122i1 abstractC31122i1) {
        this.f119966a = c31119h9;
        this.f119967b = z11;
        this.f119968c = abstractC31122i1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        NBSRunnableInstrumentation.preRunMethod(this);
        C31134j2 c31134j2 = C31134j2.f119994a;
        C31119h9 c31119h9 = this.f119966a;
        boolean z11 = this.f119967b;
        AbstractC31122i1 abstractC31122i1 = this.f119968c;
        synchronized (c31134j2) {
            try {
                if (!z11) {
                    abstractC31122i1.mo126703a("click invalid. start app fail!");
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return;
                }
                boolean zM126800a = true;
                if (c31119h9.f119945b.optBoolean("exposed_timeout", false)) {
                    AbstractC31172m7.m126776b(new RunnableC31133j1(c31119h9, 2, 3000, null, null));
                    C31295x9.f120368d.mo2395d(AbstractC31242t0.m126821a("Track"), AbstractC31242t0.m126822a("click invalid. exposed timeout!"));
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return;
                }
                int iOptInt = c31119h9.f119945b.optInt("clk_tp", 0);
                if (iOptInt == 1 || iOptInt == 2) {
                    if (c31119h9.f119945b.optBoolean("click_upload", false)) {
                        C31295x9.f120368d.mo2395d(AbstractC31242t0.m126821a("Track"), AbstractC31242t0.m126822a("click has report."));
                        NBSRunnableInstrumentation.sufRunMethod(this);
                        return;
                    }
                    JSONArray jSONArrayOptJSONArray = c31119h9.f119945b.optJSONArray("clk");
                    long jOptLong = c31119h9.f119945b.optLong("exposed_duration", -1L);
                    if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                        int length = jSONArrayOptJSONArray.length();
                        for (int i11 = 0; i11 < length; i11++) {
                            zM126800a &= AbstractC31216q7.m126800a(5, c31119h9, jSONArrayOptJSONArray.optString(i11).replaceAll("__TP__", String.valueOf(iOptInt)).replaceAll("__CD__", String.valueOf(jOptLong)));
                        }
                        try {
                            c31119h9.f119945b.put("click_upload", zM126800a);
                        } catch (Exception unused) {
                        }
                        if (zM126800a) {
                            abstractC31122i1.mo126702a();
                        } else {
                            abstractC31122i1.mo126703a("click invalid. report fail, please check network!");
                        }
                    } else {
                        C31295x9.f120368d.mo2398i(AbstractC31242t0.m126821a("Track"), AbstractC31242t0.m126822a("click invalid. clk value empty!"));
                        NBSRunnableInstrumentation.sufRunMethod(this);
                        return;
                    }
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            } catch (Throwable th2) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                throw th2;
            }
        }
    }
}
