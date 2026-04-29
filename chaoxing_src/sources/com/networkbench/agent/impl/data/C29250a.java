package com.networkbench.agent.impl.data;

import com.networkbench.agent.impl.harvest.type.HarvestableObject;
import com.networkbench.agent.impl.util.C29676aa;
import com.networkbench.agent.impl.util.C29705p;
import com.networkbench.com.google.gson.JsonObject;
import com.networkbench.com.google.gson.JsonPrimitive;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.data.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29250a extends HarvestableObject {

    /* renamed from: a */
    JsonObject f110359a;

    /* renamed from: b */
    private String f110360b;

    /* renamed from: c */
    private String f110361c;

    /* renamed from: d */
    private long f110362d;

    /* renamed from: e */
    private String f110363e;

    public C29250a(C29705p c29705p, String str, long j11) {
        this.f110359a = new JsonObject();
        j11 = j11 <= 0 ? System.currentTimeMillis() : j11;
        this.f110360b = m117542a(c29705p.m119917e());
        this.f110361c = C29676aa.m119434a();
        this.f110362d = c29705p.m119916e(j11);
        this.f110363e = m117542a(str);
    }

    /* renamed from: a */
    public JsonObject m117543a() {
        return this.f110359a;
    }

    /* renamed from: a */
    private String m117542a(String str) {
        return str == null ? "" : str;
    }

    @Override // com.networkbench.agent.impl.harvest.type.HarvestableObject, com.networkbench.agent.impl.harvest.type.BaseHarvestable, com.networkbench.agent.impl.harvest.type.Harvestable
    public JsonObject asJsonObject() {
        this.f110359a.add("bname", new JsonPrimitive(this.f110360b));
        this.f110359a.add("suuid", new JsonPrimitive(this.f110361c));
        this.f110359a.add("timestamp", new JsonPrimitive((Number) Long.valueOf(this.f110362d)));
        this.f110359a.add("session_id", new JsonPrimitive(this.f110363e));
        return this.f110359a;
    }

    public C29250a(C29705p c29705p, String str) {
        this.f110359a = new JsonObject();
        this.f110360b = m117542a(c29705p.m119917e());
        this.f110361c = C29676aa.m119434a();
        this.f110362d = c29705p.m119900az();
        this.f110363e = m117542a(str);
    }
}
