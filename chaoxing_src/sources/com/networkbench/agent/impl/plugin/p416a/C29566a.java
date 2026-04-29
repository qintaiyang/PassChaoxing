package com.networkbench.agent.impl.plugin.p416a;

import anet.channel.strategy.dispatch.DispatchConstants;
import com.networkbench.agent.impl.harvest.type.HarvestableObject;
import com.networkbench.com.google.gson.JsonObject;
import com.networkbench.com.google.gson.JsonPrimitive;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.plugin.a.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29566a extends HarvestableObject {

    /* renamed from: b */
    int f111570b;

    /* renamed from: d */
    int f111572d;

    /* renamed from: e */
    int f111573e;

    /* renamed from: f */
    int f111574f;

    /* renamed from: g */
    int f111575g;

    /* renamed from: h */
    int f111576h;

    /* renamed from: i */
    int f111577i;

    /* renamed from: j */
    int f111578j;

    /* renamed from: a */
    boolean f111569a = false;

    /* renamed from: c */
    String f111571c = "";

    @Override // com.networkbench.agent.impl.harvest.type.HarvestableObject, com.networkbench.agent.impl.harvest.type.BaseHarvestable, com.networkbench.agent.impl.harvest.type.Harvestable
    public JsonObject asJsonObject() {
        JsonObject jsonObject = new JsonObject();
        try {
            int iIntValue = Integer.valueOf(this.f111571c).intValue();
            int i11 = this.f111572d;
            int i12 = this.f111573e;
            if (iIntValue != i11 + i12) {
                this.f111571c = String.valueOf(i11 + i12);
            }
        } catch (Throwable unused) {
            this.f111571c = String.valueOf(this.f111572d + this.f111573e);
        }
        jsonObject.add("rg", new JsonPrimitive(Boolean.valueOf(this.f111569a)));
        jsonObject.add("nt", new JsonPrimitive((Number) Integer.valueOf(this.f111570b)));
        String str = this.f111571c;
        if (str == null) {
            str = "";
        }
        jsonObject.add("no", new JsonPrimitive(str));
        jsonObject.add("mcc", new JsonPrimitive((Number) Integer.valueOf(this.f111572d)));
        jsonObject.add(DispatchConstants.MNC, new JsonPrimitive((Number) Integer.valueOf(this.f111573e)));
        jsonObject.add("cid", new JsonPrimitive((Number) Integer.valueOf(this.f111574f)));
        jsonObject.add("pci", new JsonPrimitive((Number) Integer.valueOf(this.f111575g)));
        jsonObject.add("earfcn", new JsonPrimitive((Number) Integer.valueOf(this.f111576h)));
        jsonObject.add("rsrp", new JsonPrimitive((Number) Integer.valueOf(this.f111577i)));
        jsonObject.add("rsrq", new JsonPrimitive((Number) Integer.valueOf(this.f111578j)));
        return jsonObject;
    }
}
