package com.networkbench.agent.impl.plugin.p421f;

import com.networkbench.agent.impl.data.C29285f;
import com.networkbench.agent.impl.harvest.ActionData;
import com.networkbench.agent.impl.harvest.ConfigurationName;
import com.networkbench.agent.impl.harvest.Harvest;
import com.networkbench.agent.impl.p391d.C29245h;
import com.networkbench.agent.impl.plugin.AbstractC29614h;
import com.networkbench.agent.impl.plugin.EnumC29586e;
import com.networkbench.agent.impl.util.C29682ag;
import com.networkbench.com.google.gson.JsonObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.plugin.f.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29593c extends AbstractC29599i {

    /* renamed from: a */
    private C29285f f111749a;

    /* renamed from: g */
    private ActionData f111750g;

    public C29593c(ActionData actionData, C29285f c29285f) {
        super(EnumC29586e.after_error);
        this.f111750g = actionData;
        this.f111749a = c29285f;
        m119064a(ConfigurationName.REQUEST_HEADERS, actionData.requestHeaderParam);
        m119064a(ConfigurationName.RESPONSE_HEADERS, actionData.responseHeaderParam);
        m119064a(ConfigurationName.PLUGIN_HOSTNAME_CONTEXT, C29682ag.m119677n(actionData.getUrl()));
        m119064a("port", Integer.valueOf(C29682ag.m119678o(actionData.getUrl())));
    }

    @Override // com.networkbench.agent.impl.plugin.p421f.AbstractC29599i
    /* renamed from: a */
    public void mo119049a() {
        C29245h.m117478e("NetworkScene completeSceneData :--------");
        for (AbstractC29614h abstractC29614h : this.f111764b) {
            if (abstractC29614h.f111860l && abstractC29614h.f111857i.m117729a()) {
                JsonObject jsonObjectM119053a = C29596f.m119053a(abstractC29614h);
                ActionData actionData = this.f111750g;
                if (actionData != null && actionData.getUnknown() != null) {
                    this.f111750g.getUnknown().put(abstractC29614h.f111857i.f110517e, jsonObjectM119053a);
                }
                C29285f c29285f = this.f111749a;
                if (c29285f != null && c29285f.m117812h() != null) {
                    this.f111749a.m117812h().put(abstractC29614h.f111857i.f110517e, jsonObjectM119053a);
                }
            }
        }
        Harvest.addHttpErrorForScene(this.f111749a);
        Harvest.addHttpTransaction(this.f111750g);
    }

    /* renamed from: b */
    public C29285f m119051b() {
        return this.f111749a;
    }
}
