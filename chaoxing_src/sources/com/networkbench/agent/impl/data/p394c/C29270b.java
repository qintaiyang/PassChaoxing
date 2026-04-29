package com.networkbench.agent.impl.data.p394c;

import com.networkbench.agent.impl.NBSAgent;
import com.networkbench.agent.impl.harvest.type.HarvestableObject;
import com.networkbench.agent.impl.plugin.AbstractC29614h;
import com.networkbench.agent.impl.session.screen.NBSBitmapBeansControl;
import com.networkbench.agent.impl.util.C29705p;
import com.networkbench.com.google.gson.JsonObject;
import com.networkbench.com.google.gson.JsonPrimitive;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.data.c.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29270b extends HarvestableObject {

    /* renamed from: a */
    AbstractC29614h f110510a;

    @Override // com.networkbench.agent.impl.harvest.type.HarvestableObject, com.networkbench.agent.impl.harvest.type.BaseHarvestable, com.networkbench.agent.impl.harvest.type.Harvestable
    public JsonObject asJsonObject() {
        JsonObject jsonObjectAsJsonObject = this.f110510a.asJsonObject();
        if (jsonObjectAsJsonObject != null) {
            jsonObjectAsJsonObject.add("taskId", new JsonPrimitive(this.f110510a.f111857i.f110513a));
            jsonObjectAsJsonObject.add("timestamp", new JsonPrimitive((Number) Long.valueOf(C29705p.m119822v().m119916e(this.f110510a.m119126c()))));
            jsonObjectAsJsonObject.add("session_id", new JsonPrimitive(NBSBitmapBeansControl.getInstance().getSessionId()));
            jsonObjectAsJsonObject.add("plugin", new JsonPrimitive(this.f110510a.f111857i.f110515c));
            jsonObjectAsJsonObject.add("pluginVer", new JsonPrimitive(NBSAgent.getTaskDataVersion()));
        }
        return jsonObjectAsJsonObject;
    }

    public C29270b(AbstractC29614h abstractC29614h) {
        this.f110510a = abstractC29614h;
    }
}
