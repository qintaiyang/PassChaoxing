package com.networkbench.agent.impl.plugin.p421f;

import com.networkbench.agent.impl.harvest.Harvest;
import com.networkbench.agent.impl.p391d.C29245h;
import com.networkbench.agent.impl.plugin.AbstractC29614h;
import com.networkbench.agent.impl.plugin.C29590f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.plugin.f.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29595e {

    /* renamed from: a */
    public long f111752a;

    /* renamed from: b */
    public boolean f111753b;

    public C29595e(long j11, boolean z11) {
        this.f111752a = j11;
        this.f111753b = z11;
    }

    /* renamed from: a */
    public boolean m119052a(AbstractC29614h abstractC29614h) {
        int interval = (int) Harvest.getInstance().getConfiguration().getInterval();
        try {
            C29245h.m117478e("taskId 包含...checkTime");
            if (abstractC29614h.f111858j instanceof C29590f) {
                C29245h.m117478e("taskId 包含...checkTime1111111");
                int i11 = abstractC29614h.f111864p;
                C29245h.m117478e(i11 + "...........");
                if (i11 <= 0) {
                    interval = 60;
                } else {
                    interval = i11;
                }
            }
            C29245h.m117478e("taskId 包含...checkTime22222");
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
        if (System.currentTimeMillis() - this.f111752a < interval * 1000) {
            return true;
        }
        return false;
    }
}
