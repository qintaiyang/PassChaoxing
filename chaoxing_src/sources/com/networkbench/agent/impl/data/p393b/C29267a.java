package com.networkbench.agent.impl.data.p393b;

import com.baidu.speech.asr.SpeechConstant;
import com.networkbench.agent.impl.NBSAgent;
import com.networkbench.agent.impl.harvest.Harvest;
import com.networkbench.agent.impl.harvest.type.HarvestableArray;
import com.networkbench.agent.impl.harvest.type.HarvestableObject;
import com.networkbench.agent.impl.p391d.C29245h;
import com.networkbench.agent.impl.session.SpanFormat;
import com.networkbench.agent.impl.util.C29705p;
import com.networkbench.com.google.gson.JsonArray;
import com.networkbench.com.google.gson.JsonObject;
import com.networkbench.com.google.gson.JsonPrimitive;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.data.b.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29267a extends HarvestableObject implements SpanFormat {

    /* renamed from: a */
    protected final List<HarvestableArray> f110502a = new CopyOnWriteArrayList();

    /* renamed from: b */
    public String f110503b = "";

    /* renamed from: c */
    protected String f110504c = "";

    /* renamed from: d */
    protected String f110505d = "";

    /* renamed from: a */
    public JsonArray m117698a() {
        JsonArray jsonArray = new JsonArray();
        Iterator<HarvestableArray> it = this.f110502a.iterator();
        while (it.hasNext()) {
            jsonArray.add(it.next().asJson());
        }
        return jsonArray;
    }

    /* renamed from: b */
    public void m117701b(HarvestableArray harvestableArray) {
        this.f110502a.remove(harvestableArray);
    }

    /* renamed from: e */
    private String m117697e() {
        return this.f110503b;
    }

    @Override // com.networkbench.agent.impl.harvest.type.HarvestableObject, com.networkbench.agent.impl.harvest.type.BaseHarvestable, com.networkbench.agent.impl.harvest.type.Harvestable
    public JsonObject asJsonObject() {
        JsonObject jsonObject = new JsonObject();
        jsonObject.add("type", new JsonPrimitive(m117697e()));
        jsonObject.add("interval", new JsonPrimitive((Number) Long.valueOf(C29705p.m119822v().m119970s())));
        jsonObject.add("timestamp", new JsonPrimitive((Number) Long.valueOf(C29705p.m119822v().m119926g(System.currentTimeMillis()))));
        jsonObject.add(SpeechConstant.DEV, NBSAgent.getDeviceData().asJson());
        jsonObject.add(this.f110504c, m117698a());
        return jsonObject;
    }

    /* renamed from: b */
    public int m117700b() {
        return this.f110502a.size();
    }

    /* renamed from: c */
    public List<HarvestableArray> m117702c() {
        return this.f110502a;
    }

    @Override // com.networkbench.agent.impl.session.SpanFormat
    public boolean checkData() {
        return this.f110502a.size() == 0;
    }

    /* renamed from: d */
    public String m117703d() {
        if (checkData()) {
            return "";
        }
        return this.f110505d + asJsonObject().toString() + "\n";
    }

    @Override // com.networkbench.agent.impl.session.SpanFormat
    public String formatInfo() {
        if (checkData()) {
            return "";
        }
        return this.f110505d + asJsonObject().toString() + "\n";
    }

    @Override // com.networkbench.agent.impl.session.SpanFormat
    public void reset() {
        Harvest.getInstance().getHarvestData().getPageDatas().m117702c().removeAll(this.f110502a);
        this.f110502a.clear();
    }

    /* renamed from: a */
    public void mo117699a(HarvestableArray harvestableArray) {
        try {
            this.f110502a.add(harvestableArray);
        } catch (Exception e11) {
            C29245h.m117483j("NBSEventActions add() has an error : " + e11);
        }
    }
}
