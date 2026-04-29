package com.networkbench.agent.impl.plugin.p416a;

import com.networkbench.agent.impl.data.p394c.C29272d;
import com.networkbench.agent.impl.harvest.ConfigurationName;
import com.networkbench.agent.impl.harvest.type.HarvestableType;
import com.networkbench.agent.impl.plugin.AbstractC29614h;
import com.networkbench.agent.impl.plugin.p421f.AbstractC29599i;
import com.networkbench.agent.impl.plugin.p421f.C29600j;
import com.networkbench.agent.impl.util.C29705p;
import com.networkbench.com.google.gson.JsonArray;
import com.networkbench.com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.plugin.a.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29567b extends AbstractC29614h {

    /* renamed from: e */
    private static C29600j f111579e = new C29600j();

    /* renamed from: a */
    JSONObject f111580a;

    /* renamed from: b */
    private int f111581b;

    /* renamed from: c */
    private JSONArray f111582c;

    /* renamed from: d */
    private List<C29566a> f111583d;

    @Override // com.networkbench.agent.impl.plugin.AbstractC29614h
    /* renamed from: a */
    public void mo118875a() {
        try {
            if (C29705p.m119822v().m119889an()) {
                this.f111583d = C29568c.m118881a().m118895a(this.f111582c, this.f111581b);
            }
            List<C29566a> list = this.f111583d;
            if (list != null && list.size() > 0) {
                this.f111860l = true;
            }
        } finally {
            try {
            } finally {
            }
        }
    }

    @Override // com.networkbench.agent.impl.plugin.AbstractC29614h
    /* renamed from: f */
    public boolean mo118878f() {
        return true;
    }

    public C29567b(AbstractC29599i abstractC29599i, C29272d c29272d) {
        super(HarvestableType.OBJECT, abstractC29599i, c29272d);
        this.f111583d = new ArrayList();
        mo118876a(abstractC29599i.m119067e());
    }

    @Override // com.networkbench.agent.impl.harvest.type.BaseHarvestable, com.networkbench.agent.impl.harvest.type.Harvestable
    public JsonObject asJsonObject() {
        JsonArray jsonArray = new JsonArray();
        Iterator<C29566a> it = this.f111583d.iterator();
        while (it.hasNext()) {
            jsonArray.add(it.next().asJson());
        }
        JsonObject jsonObject = new JsonObject();
        jsonObject.add("cellInfos", jsonArray);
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
        if (!f111579e.m119070a(System.currentTimeMillis())) {
            return false;
        }
        f111579e.m119071b(System.currentTimeMillis());
        return true;
    }

    @Override // com.networkbench.agent.impl.plugin.AbstractC29614h
    /* renamed from: a */
    public void mo118876a(Map<String, Object> map) {
        try {
            JSONObject jSONObject = this.f111857i.f110516d;
            this.f111580a = jSONObject;
            if (jSONObject == null) {
                this.f111860l = false;
            } else {
                this.f111582c = jSONObject.optJSONArray("type");
                this.f111581b = this.f111580a.optInt(ConfigurationName.CELLINFO_LIMIT);
            }
        } catch (Throwable unused) {
        }
    }
}
