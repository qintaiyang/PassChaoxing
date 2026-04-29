package com.umeng.message.proguard;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.umeng.analytics.pro.C30761bd;
import org.json.JSONArray;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.umeng.message.proguard.i4 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class RunnableC31125i4 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ C31119h9 f119971a;

    /* renamed from: b */
    public final /* synthetic */ AbstractC31122i1 f119972b;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public RunnableC31125i4(C31119h9 c31119h9, AbstractC31122i1 abstractC31122i1) {
        this.f119971a = c31119h9;
        this.f119972b = abstractC31122i1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        NBSRunnableInstrumentation.preRunMethod(this);
        this.f119971a.f119954k = System.currentTimeMillis();
        C31134j2 c31134j2 = C31134j2.f119994a;
        C31119h9 c31119h9 = this.f119971a;
        AbstractC31122i1 abstractC31122i1 = this.f119972b;
        synchronized (c31134j2) {
            try {
                if (!c31119h9.f119945b.optBoolean("expose_upload", false)) {
                    if (c31119h9.f119945b.optBoolean("exposed_timeout", false)) {
                        abstractC31122i1.mo126703a("expose invalid. load -> show timeout, interval:" + Math.max(5000, c31119h9.f119945b.optInt("imp_jg", 5000)));
                        NBSRunnableInstrumentation.sufRunMethod(this);
                        return;
                    }
                    JSONArray jSONArrayOptJSONArray = c31119h9.f119945b.optJSONArray("win");
                    if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                        int length = jSONArrayOptJSONArray.length();
                        for (int i11 = 0; i11 < length; i11++) {
                            AbstractC31216q7.m126800a(10, c31119h9, jSONArrayOptJSONArray.optString(i11));
                        }
                    }
                    JSONArray jSONArrayOptJSONArray2 = c31119h9.f119945b.optJSONArray(C30761bd.f117864c);
                    boolean zM126800a = true;
                    if (jSONArrayOptJSONArray2 != null && jSONArrayOptJSONArray2.length() > 0) {
                        int length2 = jSONArrayOptJSONArray2.length();
                        for (int i12 = 0; i12 < length2; i12++) {
                            zM126800a &= AbstractC31216q7.m126800a(4, c31119h9, jSONArrayOptJSONArray2.optString(i12));
                        }
                        try {
                            c31119h9.f119945b.put("expose_upload", zM126800a);
                        } catch (Exception unused) {
                        }
                        if (zM126800a) {
                            abstractC31122i1.mo126702a();
                        } else {
                            abstractC31122i1.mo126703a("expose invalid. report fail, please check network!");
                        }
                    } else {
                        C31295x9.f120368d.mo2395d(AbstractC31242t0.m126821a("Track"), AbstractC31242t0.m126822a("expose invalid. imp value empty."));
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
