package com.networkbench.agent.impl.plugin.p421f;

import com.networkbench.agent.impl.NBSAgent;
import com.networkbench.agent.impl.p391d.C29245h;
import com.networkbench.agent.impl.plugin.AbstractC29614h;
import com.networkbench.com.google.gson.JsonObject;
import com.networkbench.com.google.gson.JsonPrimitive;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.plugin.f.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29596f {
    /* renamed from: a */
    public static JsonObject m119053a(AbstractC29614h abstractC29614h) {
        JsonObject jsonObjectAsJsonObject = abstractC29614h.asJsonObject();
        jsonObjectAsJsonObject.add("plugin", new JsonPrimitive(abstractC29614h.f111857i.f110515c));
        jsonObjectAsJsonObject.add("pluginVer", new JsonPrimitive(NBSAgent.getTaskDataVersion()));
        C29245h.m117478e("createUnknownData : " + jsonObjectAsJsonObject.toString());
        return jsonObjectAsJsonObject;
    }
}
