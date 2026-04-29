package com.networkbench.agent.impl.crash.p389a;

import com.baidu.speech.asr.SpeechConstant;
import com.networkbench.agent.impl.NBSAgent;
import com.networkbench.agent.impl.harvest.type.HarvestableObject;
import com.networkbench.agent.impl.session.SpanFormat;
import com.networkbench.agent.impl.util.C29705p;
import com.networkbench.com.google.gson.JsonArray;
import com.networkbench.com.google.gson.JsonObject;
import com.networkbench.com.google.gson.JsonPrimitive;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.crash.a.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29216b extends HarvestableObject implements SpanFormat {

    /* renamed from: c */
    private static final int f110166c = 60;

    /* renamed from: a */
    public int f110167a = 60;

    /* renamed from: b */
    JsonArray f110168b;

    @Override // com.networkbench.agent.impl.session.SpanFormat
    public void reset() {
        this.f110168b = null;
    }

    @Override // com.networkbench.agent.impl.harvest.type.HarvestableObject, com.networkbench.agent.impl.harvest.type.BaseHarvestable, com.networkbench.agent.impl.harvest.type.Harvestable
    public JsonObject asJsonObject() {
        JsonObject jsonObject = new JsonObject();
        jsonObject.add("type", new JsonPrimitive("customError"));
        jsonObject.add("interval", new JsonPrimitive((Number) Integer.valueOf(this.f110167a)));
        jsonObject.add("timestamp", new JsonPrimitive((Number) Long.valueOf(C29705p.m119822v().m119926g(System.currentTimeMillis()))));
        jsonObject.add(SpeechConstant.DEV, m117260a());
        jsonObject.add("errs", this.f110168b);
        return jsonObject;
    }

    @Override // com.networkbench.agent.impl.session.SpanFormat
    public boolean checkData() {
        return this.f110168b.size() == 0;
    }

    public C29216b(JsonArray jsonArray) {
        this.f110168b = jsonArray;
    }

    /* renamed from: a */
    private JsonArray m117260a() {
        try {
            return NBSAgent.getDeviceData().asJsonArray();
        } catch (Throwable unused) {
            return new JsonArray();
        }
    }

    @Override // com.networkbench.agent.impl.session.SpanFormat
    public String formatInfo() {
        if (checkData()) {
            return "";
        }
        return "customError" + asJsonObject().toString() + "\n";
    }
}
