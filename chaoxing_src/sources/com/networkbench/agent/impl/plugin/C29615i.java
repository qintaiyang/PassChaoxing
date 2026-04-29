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
/* renamed from: com.networkbench.agent.impl.plugin.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29615i extends AbstractC29614h {

    /* renamed from: d */
    private static C29600j f111866d = new C29600j();

    /* renamed from: a */
    String f111867a;

    /* renamed from: b */
    String f111868b;

    /* renamed from: c */
    JSONObject f111869c;

    @Override // com.networkbench.agent.impl.plugin.AbstractC29614h
    /* renamed from: a */
    public void mo118875a() {
        try {
            if (TextUtils.isEmpty(this.f111868b)) {
                this.f111860l = false;
            } else {
                this.f111860l = true;
            }
        } finally {
            try {
            } finally {
            }
        }
    }

    public C29615i(AbstractC29599i abstractC29599i, C29272d c29272d) {
        super(HarvestableType.OBJECT, abstractC29599i, c29272d);
        this.f111858j = new C29590f(c29272d.f110516d, (String) this.f111865q.m119067e().get(ConfigurationName.PLUGIN_HOSTNAME_CONTEXT));
        mo118876a(abstractC29599i.m119067e());
    }

    @Override // com.networkbench.agent.impl.harvest.type.BaseHarvestable, com.networkbench.agent.impl.harvest.type.Harvestable
    public JsonObject asJsonObject() {
        if (TextUtils.isEmpty(this.f111868b)) {
            this.f111860l = false;
        }
        JsonObject jsonObject = new JsonObject();
        String str = this.f111867a;
        String str2 = this.f111868b;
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
        if (!f111866d.m119070a(System.currentTimeMillis())) {
            return false;
        }
        f111866d.m119071b(System.currentTimeMillis());
        return true;
    }

    @Override // com.networkbench.agent.impl.plugin.AbstractC29614h
    /* renamed from: a */
    public void mo118876a(Map<String, Object> map) {
        try {
            JSONObject jSONObject = this.f111857i.f110516d;
            this.f111869c = jSONObject;
            this.f111867a = jSONObject.optString("key", "");
            HashMap map2 = (HashMap) map.get(ConfigurationName.REQUEST_HEADERS);
            if (map2 != null) {
                this.f111868b = (String) map2.get(String.valueOf(this.f111867a).toLowerCase());
            }
        } catch (Throwable unused) {
            this.f111860l = false;
        }
    }
}
