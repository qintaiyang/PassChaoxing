package com.networkbench.agent.impl.data.p395d;

import com.networkbench.agent.impl.data.p393b.C29267a;
import com.networkbench.agent.impl.harvest.Harvest;
import com.networkbench.agent.impl.harvest.type.HarvestableArray;
import com.networkbench.agent.impl.p391d.C29245h;
import com.umeng.analytics.pro.C30836f;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.data.d.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29280g extends C29267a {
    /* renamed from: a */
    public void m117765a(List<HarvestableArray> list) {
        if (!m117764a(list.size())) {
            this.f110502a.addAll(list);
            return;
        }
        Iterator<HarvestableArray> it = list.iterator();
        while (it.hasNext()) {
            mo117699a(it.next());
        }
    }

    /* renamed from: e */
    public int m117766e() {
        return this.f110502a.size();
    }

    public C29280g() {
        this.f110504c = C30836f.f118393t;
        this.f110503b = "pageMetrics";
        this.f110505d = "page";
    }

    @Override // com.networkbench.agent.impl.data.p393b.C29267a
    /* renamed from: a */
    public void mo117699a(HarvestableArray harvestableArray) {
        try {
            if (m117764a(1)) {
                this.f110502a.remove(0);
            }
            this.f110502a.add(harvestableArray);
        } catch (Throwable th2) {
            C29245h.m117483j("NBSPageData add() has an error : " + th2);
        }
    }

    /* renamed from: a */
    private boolean m117764a(int i11) {
        return this.f110502a.size() + i11 > Harvest.getInstance().getConfiguration().getUiPages();
    }
}
