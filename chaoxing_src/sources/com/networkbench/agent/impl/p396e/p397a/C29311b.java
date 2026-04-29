package com.networkbench.agent.impl.p396e.p397a;

import com.networkbench.agent.impl.NBSAppAgent;
import com.networkbench.agent.impl.data.C29285f;
import com.networkbench.agent.impl.data.C29286g;
import com.networkbench.agent.impl.harvest.Harvest;
import com.networkbench.agent.impl.harvest.NetworkPerfMetrics;
import com.networkbench.agent.impl.p391d.C29245h;
import com.networkbench.agent.impl.p396e.EnumC29327f;
import com.networkbench.agent.impl.p396e.InterfaceC29309a;
import com.networkbench.agent.impl.p396e.p398b.C29317b;
import com.networkbench.agent.impl.util.C29705p;
import com.networkbench.agent.impl.util.C29709t;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.e.a.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29311b extends C29313d {
    public C29311b() {
        super(EnumC29327f.HttpError);
    }

    @Override // com.networkbench.agent.impl.p396e.p397a.C29313d, com.networkbench.agent.impl.p396e.p397a.InterfaceC29312c
    /* renamed from: a */
    public void mo117975a(InterfaceC29309a interfaceC29309a) {
        C29285f c29285f = new C29285f((C29317b) interfaceC29309a);
        Harvest.addHttpErrorForScene(c29285f);
        try {
            if (C29705p.m119822v().m119870aG()) {
                NetworkPerfMetrics networkPerfMetrics = new NetworkPerfMetrics();
                networkPerfMetrics.getErrorDatas().m117826a(c29285f);
                NBSAppAgent.debugLog(networkPerfMetrics.asJsonObject().toString(), "TingyunSDK_network");
            }
        } catch (Throwable th2) {
            C29245h.m117490q("addNetwork error debuglog has error :" + th2.getMessage());
        }
    }

    @Override // com.networkbench.agent.impl.harvest.HarvestAdapter, com.networkbench.agent.impl.harvest.HarvestLifecycleAware
    public void onHarvestFilter() {
        C29286g httpErrors = Harvest.getInstance().getHarvestData().getHttpErrors();
        if (httpErrors != null) {
            ArrayList arrayList = new ArrayList();
            for (C29285f c29285f : httpErrors.m117827b()) {
                if (C29709t.m120053e(c29285f.m117814j()) || C29709t.m120037a(c29285f.m117815k(), c29285f.m117814j())) {
                    arrayList.add(c29285f);
                }
                if (!C29709t.m120048c(c29285f.m117815k())) {
                    C29245h.m117480g(" NBSNetworkUtil.isError :  此条数据不为error 特此删除 : " + c29285f.toString());
                    arrayList.add(c29285f);
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                httpErrors.m117828b((C29285f) it.next());
            }
        }
    }
}
