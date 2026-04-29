package com.networkbench.agent.impl.p415m;

import com.networkbench.agent.impl.harvest.type.HarvestableArray;
import com.networkbench.agent.impl.util.C29682ag;
import com.networkbench.agent.impl.util.C29705p;
import com.networkbench.com.google.gson.JsonArray;
import com.networkbench.com.google.gson.JsonPrimitive;
import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.m.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29533a extends HarvestableArray {

    /* renamed from: a */
    private String f111470a;

    /* renamed from: b */
    private String f111471b;

    /* renamed from: c */
    private Map<String, Object> f111472c;

    /* renamed from: d */
    private long f111473d;

    /* renamed from: a */
    public String m118764a() {
        return this.f111470a;
    }

    /* renamed from: b */
    public String m118768b() {
        return this.f111471b;
    }

    /* renamed from: a */
    public void m118766a(String str) {
        this.f111470a = str;
    }

    @Override // com.networkbench.agent.impl.harvest.type.HarvestableArray, com.networkbench.agent.impl.harvest.type.BaseHarvestable, com.networkbench.agent.impl.harvest.type.Harvestable
    public JsonArray asJsonArray() {
        JsonArray jsonArray = new JsonArray();
        jsonArray.add(new JsonPrimitive((Number) Long.valueOf(this.f111473d)));
        jsonArray.add(new JsonPrimitive(this.f111470a));
        String str = this.f111471b;
        if (str == null) {
            str = "";
        }
        jsonArray.add(new JsonPrimitive(str));
        jsonArray.add(C29682ag.m119584a(this.f111472c));
        return jsonArray;
    }

    /* renamed from: b */
    public void m118769b(String str) {
        this.f111471b = str;
    }

    /* renamed from: c */
    public Map<String, Object> m118770c() {
        return this.f111472c;
    }

    /* renamed from: d */
    public long m118771d() {
        return this.f111473d;
    }

    public C29533a(String str, String str2, Map<String, Object> map) {
        this.f111470a = str;
        this.f111471b = str2;
        HashMap map2 = new HashMap();
        this.f111472c = map2;
        if (map != null) {
            map2.putAll(map);
        }
        this.f111473d = C29705p.m119822v().m119926g(System.currentTimeMillis());
    }

    /* renamed from: a */
    public void m118767a(Map<String, Object> map) {
        this.f111472c = map;
    }

    /* renamed from: a */
    public void m118765a(long j11) {
        this.f111473d = j11;
    }
}
