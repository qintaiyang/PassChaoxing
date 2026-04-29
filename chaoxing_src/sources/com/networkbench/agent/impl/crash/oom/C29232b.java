package com.networkbench.agent.impl.crash.oom;

import com.networkbench.agent.impl.harvest.type.HarvestableObject;
import com.networkbench.agent.impl.util.Logger;
import com.networkbench.com.google.gson.Gson;
import com.networkbench.com.google.gson.JsonArray;
import com.networkbench.com.google.gson.JsonObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.crash.oom.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29232b extends HarvestableObject {

    /* renamed from: a */
    private static final String f110273a = "NBSAgent.OOMData";

    /* renamed from: b */
    private C29235e f110274b;

    /* renamed from: c */
    private OOMJsonParser f110275c;

    public C29232b(boolean z11) {
        try {
            this.f110274b = new C29235e(z11);
        } catch (Throwable unused) {
        }
    }

    /* renamed from: a */
    public void m117406a(String str) {
        try {
            Logger.debug(f110273a, "configOOMHprofReport begin");
            OOMJsonParser oOMJsonParser = (OOMJsonParser) new Gson().fromJson(str, OOMJsonParser.class);
            this.f110275c = oOMJsonParser;
            oOMJsonParser.setSearchReference();
            if (this.f110275c.runningInfo == null) {
                Logger.debug(f110273a, "runningInfo == null 222");
            }
        } catch (Throwable th2) {
            Logger.error(f110273a, "oomJsonParser init error", th2);
        }
    }

    /* renamed from: b */
    private JsonArray m117403b() {
        OOMJsonParser oOMJsonParser = this.f110275c;
        return oOMJsonParser != null ? oOMJsonParser.getLeakReferenceChain() : new JsonArray();
    }

    /* renamed from: c */
    private JsonArray m117404c() {
        OOMJsonParser oOMJsonParser = this.f110275c;
        return oOMJsonParser != null ? oOMJsonParser.getBigObjectReference() : new JsonArray();
    }

    public C29232b() {
    }

    @Override // com.networkbench.agent.impl.harvest.type.HarvestableObject, com.networkbench.agent.impl.harvest.type.BaseHarvestable, com.networkbench.agent.impl.harvest.type.Harvestable
    public JsonObject asJsonObject() {
        return m117405a(m117402a());
    }

    /* renamed from: a */
    private JsonObject m117402a() {
        C29235e c29235e = this.f110274b;
        return c29235e != null ? c29235e.asJsonObject() : new JsonObject();
    }

    /* renamed from: a */
    public JsonObject m117405a(JsonObject jsonObject) {
        JsonObject jsonObject2 = new JsonObject();
        jsonObject2.add("memory", jsonObject);
        jsonObject2.add("refs", m117403b());
        jsonObject2.add("bigobject", m117404c());
        return jsonObject2;
    }
}
