package com.networkbench.agent.impl.plugin;

import android.text.TextUtils;
import com.networkbench.agent.impl.data.p394c.C29272d;
import com.networkbench.agent.impl.harvest.ConfigurationName;
import com.networkbench.agent.impl.harvest.type.HarvestableType;
import com.networkbench.agent.impl.plugin.p421f.AbstractC29599i;
import com.networkbench.agent.impl.plugin.p421f.C29600j;
import com.networkbench.com.google.gson.JsonObject;
import com.networkbench.com.google.gson.JsonPrimitive;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.plugin.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29616j extends AbstractC29614h {

    /* renamed from: d */
    private static C29600j f111870d = new C29600j();

    /* renamed from: a */
    String f111871a;

    /* renamed from: b */
    String f111872b;

    /* renamed from: c */
    JSONObject f111873c;

    @Override // com.networkbench.agent.impl.plugin.AbstractC29614h
    /* renamed from: a */
    public void mo118875a() {
        if (TextUtils.isEmpty(this.f111872b)) {
            this.f111860l = false;
        } else {
            this.f111860l = true;
        }
        this.f111865q.m119063a(this.f111857i.f110513a);
    }

    public C29616j(AbstractC29599i abstractC29599i, C29272d c29272d) {
        super(HarvestableType.OBJECT, abstractC29599i, c29272d);
        this.f111858j = new C29590f(c29272d.f110516d, (String) this.f111865q.m119067e().get(ConfigurationName.PLUGIN_HOSTNAME_CONTEXT));
        mo118876a(abstractC29599i.m119067e());
    }

    @Override // com.networkbench.agent.impl.harvest.type.BaseHarvestable, com.networkbench.agent.impl.harvest.type.Harvestable
    public JsonObject asJsonObject() {
        if (TextUtils.isEmpty(this.f111872b)) {
            this.f111860l = false;
        }
        JsonObject jsonObject = new JsonObject();
        String str = this.f111871a;
        String str2 = this.f111872b;
        if (str2 == null) {
            str2 = "";
        }
        jsonObject.add(str, new JsonPrimitive(str2));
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
        if (!f111870d.m119070a(System.currentTimeMillis())) {
            return false;
        }
        f111870d.m119071b(System.currentTimeMillis());
        return true;
    }

    @Override // com.networkbench.agent.impl.plugin.AbstractC29614h
    /* renamed from: a */
    public void mo118876a(Map<String, Object> map) {
        try {
            this.f111871a = this.f111857i.f110516d.optString("key", "");
            HashMap map2 = (HashMap) map.get(ConfigurationName.RESPONSE_HEADERS);
            if (map2 != null) {
                this.f111872b = (String) map2.get(String.valueOf(this.f111871a).toLowerCase());
            }
        } catch (Throwable unused) {
            this.f111860l = false;
        }
    }
}
