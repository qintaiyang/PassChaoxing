package com.networkbench.agent.impl.data.type;

import com.networkbench.agent.impl.NBSAppAgent;
import com.networkbench.agent.impl.data.p393b.C29267a;
import com.networkbench.agent.impl.harvest.Harvest;
import com.networkbench.agent.impl.harvest.type.HarvestableArray;
import com.networkbench.agent.impl.util.C29705p;
import com.networkbench.agent.impl.util.Logger;
import com.networkbench.agent.impl.util.p430b.C29688c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.data.type.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29299h extends C29267a {

    /* renamed from: e */
    protected final String f110685e = "NBSAgent.AppStartDatas";

    @Override // com.networkbench.agent.impl.data.p393b.C29267a
    /* renamed from: a */
    public void mo117699a(HarvestableArray harvestableArray) {
        super.mo117699a(harvestableArray);
        C29688c.m119730a().m119733a(new Runnable() { // from class: com.networkbench.agent.impl.data.type.h.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    if (Harvest.getInstance().getHarvester() != null) {
                        synchronized (((C29267a) C29299h.this).f110502a) {
                            try {
                                Logger.debug("NBSAgent.AppStartDatas", "upload app launch data immediately when add");
                                if (C29705p.m119822v().m119870aG()) {
                                    NBSAppAgent.debugLog(C29299h.this.asJsonObject().toString(), "TingyunSDK_appStart");
                                }
                                Harvest.getInstance().getHarvester().sendBatchDataNoCommonData(C29299h.this.formatInfo());
                                C29299h.this.reset();
                            } catch (Throwable th2) {
                                throw th2;
                            }
                        }
                    }
                } catch (Throwable th3) {
                    Logger.warning("NBSAgent.AppStartDatas", "core params is not init success, skip to send launch data" + th3.getMessage());
                }
            }
        });
    }

    public C29299h() {
        this.f110503b = "appStarts";
        this.f110504c = "starts";
        this.f110505d = "appStart";
    }
}
