package com.networkbench.agent.impl.p414l;

import com.networkbench.agent.impl.harvest.Harvest;
import com.networkbench.agent.impl.harvest.Harvester;
import com.networkbench.agent.impl.p391d.C29245h;
import com.networkbench.agent.impl.p415m.C29538f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.l.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29517c extends Thread {
    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        C29538f c29538fM118798a;
        try {
            Harvester harvester = Harvest.getInstance().getHarvester();
            if (harvester != null && !harvester.getIsSendState().get()) {
                try {
                    C29245h.m117497x("NBSDataRunnble run...");
                    harvester.getIsSendState().set(true);
                    harvester.saveHttpData();
                    harvester.saveReplayData();
                } catch (Throwable unused) {
                }
                harvester.getIsSendState().set(false);
            }
            if (!C29538f.m118798a().f111485c.get()) {
                try {
                    C29538f.m118798a().f111485c.set(true);
                    C29538f.m118798a().m118801h();
                    c29538fM118798a = C29538f.m118798a();
                } catch (Throwable unused2) {
                    c29538fM118798a = C29538f.m118798a();
                }
                c29538fM118798a.f111485c.set(false);
            }
        } catch (Throwable th2) {
            C29245h.m117490q("NBSDataRunnble run has an error : " + th2.getMessage());
        }
    }
}
