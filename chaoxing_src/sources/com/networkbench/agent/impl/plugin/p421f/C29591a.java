package com.networkbench.agent.impl.plugin.p421f;

import com.networkbench.agent.impl.NBSAppAgent;
import com.networkbench.agent.impl.harvest.Harvest;
import com.networkbench.agent.impl.p377b.C29141k;
import com.networkbench.agent.impl.plugin.AbstractC29614h;
import com.networkbench.agent.impl.plugin.EnumC29586e;
import com.networkbench.agent.impl.util.C29705p;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.plugin.f.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29591a extends AbstractC29599i {

    /* renamed from: a */
    boolean f111744a;

    /* renamed from: g */
    private C29141k f111745g;

    public C29591a(C29141k c29141k, boolean z11) {
        super(EnumC29586e.after_anr);
        this.f111744a = z11;
        this.f111745g = c29141k;
    }

    @Override // com.networkbench.agent.impl.plugin.p421f.AbstractC29599i
    /* renamed from: a */
    public void mo119049a() {
        for (AbstractC29614h abstractC29614h : this.f111764b) {
            if (abstractC29614h.f111860l && abstractC29614h.f111857i.m117729a()) {
                this.f111745g.m117005b().put(abstractC29614h.f111857i.f110517e, C29596f.m119053a(abstractC29614h));
            }
        }
        try {
            Harvest.getInstance().getHarvestData().blockInfos.add(this.f111745g);
            if (C29705p.m119822v().m119870aG()) {
                NBSAppAgent.debugLog(this.f111745g.toJsonString(), "TingyunSDK_anr");
            }
        } catch (Throwable unused) {
        }
    }
}
