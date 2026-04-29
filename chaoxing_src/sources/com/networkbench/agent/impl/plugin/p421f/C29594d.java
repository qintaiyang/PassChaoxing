package com.networkbench.agent.impl.plugin.p421f;

import com.networkbench.agent.impl.harvest.ActionData;
import com.networkbench.agent.impl.harvest.ConfigurationName;
import com.networkbench.agent.impl.harvest.Harvest;
import com.networkbench.agent.impl.p391d.C29245h;
import com.networkbench.agent.impl.plugin.AbstractC29614h;
import com.networkbench.agent.impl.plugin.EnumC29586e;
import com.networkbench.agent.impl.util.C29682ag;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.plugin.f.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29594d extends AbstractC29599i {

    /* renamed from: a */
    private ActionData f111751a;

    public C29594d(ActionData actionData) {
        super(EnumC29586e.after_net);
        this.f111751a = actionData;
        m119064a(ConfigurationName.REQUEST_HEADERS, actionData.requestHeaderParam);
        m119064a(ConfigurationName.RESPONSE_HEADERS, actionData.responseHeaderParam);
        m119064a(ConfigurationName.PLUGIN_HOSTNAME_CONTEXT, C29682ag.m119677n(actionData.getUrl()));
        m119064a("port", Integer.valueOf(C29682ag.m119678o(actionData.getUrl())));
    }

    @Override // com.networkbench.agent.impl.plugin.p421f.AbstractC29599i
    /* renamed from: a */
    public void mo119049a() {
        ActionData actionData;
        C29245h.m117478e("NetworkScene completeSceneData :--------");
        for (AbstractC29614h abstractC29614h : this.f111764b) {
            if (abstractC29614h.f111860l && abstractC29614h.f111857i.m117729a() && (actionData = this.f111751a) != null && actionData.getUnknown() != null) {
                this.f111751a.getUnknown().put(abstractC29614h.f111857i.f110517e, C29596f.m119053a(abstractC29614h));
            }
        }
        Harvest.addHttpTransactionForScene(this.f111751a);
    }
}
