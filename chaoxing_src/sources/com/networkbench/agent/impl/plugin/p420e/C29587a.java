package com.networkbench.agent.impl.plugin.p420e;

import com.networkbench.agent.impl.harvest.type.HarvestableArray;
import com.networkbench.com.google.gson.JsonArray;
import com.networkbench.com.google.gson.JsonPrimitive;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.plugin.e.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29587a extends HarvestableArray {

    /* renamed from: a */
    int f111721a = -1;

    /* renamed from: b */
    int f111722b = -1;

    /* renamed from: c */
    int f111723c = -1;

    /* renamed from: d */
    float f111724d = -1.0f;

    /* renamed from: a */
    public void m118997a() {
        this.f111724d = Math.round(this.f111724d * 1000.0f) / 1000.0f;
    }

    @Override // com.networkbench.agent.impl.harvest.type.HarvestableArray, com.networkbench.agent.impl.harvest.type.BaseHarvestable, com.networkbench.agent.impl.harvest.type.Harvestable
    public JsonArray asJsonArray() {
        JsonArray jsonArray = new JsonArray();
        jsonArray.add(new JsonPrimitive((Number) Integer.valueOf(this.f111721a)));
        jsonArray.add(new JsonPrimitive((Number) Integer.valueOf(this.f111722b)));
        jsonArray.add(new JsonPrimitive((Number) Integer.valueOf(this.f111723c)));
        jsonArray.add(new JsonPrimitive((Number) Float.valueOf(this.f111724d)));
        return jsonArray;
    }

    public String toString() {
        return "PingData{ps=" + this.f111721a + ", seq=" + this.f111722b + ", ttl=" + this.f111723c + ", time=" + this.f111724d + '}';
    }
}
