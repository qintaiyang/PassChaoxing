package com.networkbench.agent.impl.data.p392a;

import com.networkbench.agent.impl.NBSAppAgent;
import com.networkbench.agent.impl.data.p393b.C29267a;
import com.networkbench.agent.impl.harvest.Harvest;
import com.networkbench.agent.impl.p391d.C29245h;
import com.networkbench.agent.impl.util.C29705p;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.data.a.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29259i extends C29267a {
    public C29259i() {
        this.f110503b = "userActions";
        this.f110504c = "actions";
        this.f110505d = "userAction";
    }

    /* renamed from: a */
    public void m117617a(C29257g c29257g) {
        try {
            if (C29705p.m119822v().m119870aG()) {
                NBSAppAgent.debugLog(c29257g.toJsonString(), "TingyunSDK_userAction");
            }
            if (c29257g.m117589e() >= 18000) {
                return;
            }
            if (this.f110502a.size() >= Harvest.getInstance().getConfiguration().getUserActions()) {
                this.f110502a.remove(0);
            }
            this.f110502a.add(c29257g);
        } catch (Throwable th2) {
            C29245h.m117483j("NBSEventActions add() has an error : " + th2);
        }
    }
}
