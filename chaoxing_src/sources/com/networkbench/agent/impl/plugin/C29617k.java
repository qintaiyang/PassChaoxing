package com.networkbench.agent.impl.plugin;

import com.networkbench.agent.impl.data.p394c.C29272d;
import com.networkbench.agent.impl.harvest.type.HarvestableType;
import com.networkbench.agent.impl.plugin.p421f.AbstractC29599i;
import com.networkbench.agent.impl.plugin.p421f.C29600j;
import com.networkbench.com.google.gson.JsonArray;
import com.networkbench.com.google.gson.JsonObject;
import com.networkbench.com.google.gson.JsonPrimitive;
import java.util.Map;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.plugin.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29617k extends AbstractC29614h {

    /* renamed from: d */
    private static C29600j f111874d = new C29600j();

    /* renamed from: a */
    int f111875a;

    /* renamed from: b */
    JsonArray f111876b;

    /* renamed from: c */
    JSONObject f111877c;

    @Override // com.networkbench.agent.impl.plugin.AbstractC29614h
    /* renamed from: f */
    public boolean mo118878f() {
        return true;
    }

    public C29617k(AbstractC29599i abstractC29599i, C29272d c29272d) {
        super(HarvestableType.OBJECT, abstractC29599i, c29272d);
        mo118876a(abstractC29599i.m119067e());
    }

    @Override // com.networkbench.agent.impl.plugin.AbstractC29614h
    /* renamed from: a */
    public void mo118876a(Map<String, Object> map) {
        this.f111877c = this.f111857i.f110516d;
    }

    @Override // com.networkbench.agent.impl.harvest.type.BaseHarvestable, com.networkbench.agent.impl.harvest.type.Harvestable
    public JsonObject asJsonObject() {
        new JsonObject().add("count", new JsonPrimitive((Number) Integer.valueOf(this.f111875a)));
        JsonObject jsonObject = new JsonObject();
        jsonObject.add("logs", this.f111876b);
        JsonObject jsonObject2 = new JsonObject();
        jsonObject2.add("result", jsonObject);
        return jsonObject2;
    }

    @Override // com.networkbench.agent.impl.plugin.AbstractC29614h
    /* renamed from: b */
    public boolean mo118877b() {
        if (!this.f111863o) {
            return true;
        }
        if (!f111874d.m119070a(System.currentTimeMillis())) {
            return false;
        }
        f111874d.m119071b(System.currentTimeMillis());
        return true;
    }
}
