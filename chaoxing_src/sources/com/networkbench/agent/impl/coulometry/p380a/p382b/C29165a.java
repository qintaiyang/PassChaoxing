package com.networkbench.agent.impl.coulometry.p380a.p382b;

import com.networkbench.agent.impl.harvest.type.HarvestableObject;
import com.networkbench.com.google.gson.JsonObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.coulometry.a.b.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29165a extends HarvestableObject {

    /* renamed from: a */
    private String f110036a;

    /* renamed from: b */
    private String f110037b;

    /* renamed from: a */
    public String m117099a() {
        return this.f110036a;
    }

    /* renamed from: b */
    public String m117101b() {
        return this.f110037b;
    }

    /* renamed from: a */
    public void m117100a(String str) {
        this.f110036a = str;
    }

    @Override // com.networkbench.agent.impl.harvest.type.HarvestableObject, com.networkbench.agent.impl.harvest.type.BaseHarvestable, com.networkbench.agent.impl.harvest.type.Harvestable
    public JsonObject asJsonObject() {
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("name", this.f110036a);
        jsonObject.addProperty("value", this.f110037b);
        return jsonObject;
    }

    /* renamed from: b */
    public void m117102b(String str) {
        this.f110037b = str;
    }

    public C29165a(String str, String str2) {
        this.f110036a = str;
        this.f110037b = str2;
    }
}
