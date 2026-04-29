package com.networkbench.agent.impl.webview.p432b;

import androidx.core.app.NotificationCompat;
import com.baidu.speech.asr.SpeechConstant;
import com.networkbench.agent.impl.NBSAgent;
import com.networkbench.agent.impl.harvest.type.HarvestableObject;
import com.networkbench.agent.impl.util.C29705p;
import com.networkbench.com.google.gson.JsonObject;
import com.networkbench.com.google.gson.JsonPrimitive;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.webview.b.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29726f extends HarvestableObject {

    /* renamed from: a */
    private String f112507a;

    /* renamed from: b */
    private int f112508b;

    /* renamed from: c */
    private C29722b f112509c = new C29722b();

    /* renamed from: d */
    private C29722b f112510d = new C29722b();

    /* renamed from: a */
    public void m120267a() {
        this.f112510d.m120148c();
        this.f112509c.m120148c();
    }

    @Override // com.networkbench.agent.impl.harvest.type.HarvestableObject, com.networkbench.agent.impl.harvest.type.BaseHarvestable, com.networkbench.agent.impl.harvest.type.Harvestable
    public JsonObject asJsonObject() {
        JsonObject jsonObject = new JsonObject();
        jsonObject.add("type", new JsonPrimitive("webviewPerfMetrics2"));
        jsonObject.add("interval", new JsonPrimitive((Number) Long.valueOf(C29705p.m119822v().m119970s())));
        jsonObject.add("timestamp", new JsonPrimitive((Number) Long.valueOf(C29705p.m119822v().m119926g(System.currentTimeMillis()))));
        jsonObject.add(SpeechConstant.DEV, NBSAgent.getDeviceData().asJson());
        jsonObject.add("pf", this.f112509c.asJsonArray());
        jsonObject.add(NotificationCompat.CATEGORY_ERROR, this.f112510d.asJsonArray());
        return jsonObject;
    }

    /* renamed from: b */
    public C29722b m120268b() {
        return this.f112509c;
    }

    /* renamed from: c */
    public C29722b m120269c() {
        return this.f112510d;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("type:webviewPerfMetrics2");
        sb2.append(", pf:" + this.f112509c.toString());
        sb2.append(", err:" + this.f112510d.toString());
        return sb2.toString();
    }
}
