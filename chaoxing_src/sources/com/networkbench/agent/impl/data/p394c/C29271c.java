package com.networkbench.agent.impl.data.p394c;

import com.baidu.speech.asr.SpeechConstant;
import com.chaoxing.fanya.aphone.C6929b;
import com.networkbench.agent.impl.NBSAgent;
import com.networkbench.agent.impl.NBSAppAgent;
import com.networkbench.agent.impl.crash.C29230j;
import com.networkbench.agent.impl.harvest.type.HarvestableObject;
import com.networkbench.agent.impl.p391d.C29245h;
import com.networkbench.agent.impl.plugin.p421f.C29592b;
import com.networkbench.agent.impl.session.SpanFormat;
import com.networkbench.agent.impl.util.C29693d;
import com.networkbench.agent.impl.util.C29703n;
import com.networkbench.agent.impl.util.C29705p;
import com.networkbench.com.google.gson.JsonArray;
import com.networkbench.com.google.gson.JsonObject;
import com.networkbench.com.google.gson.JsonParser;
import com.networkbench.com.google.gson.JsonPrimitive;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.data.c.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29271c extends HarvestableObject implements SpanFormat {

    /* renamed from: a */
    public final List<HarvestableObject> f110511a = new CopyOnWriteArrayList();

    /* renamed from: b */
    private C29230j f110512b;

    /* renamed from: a */
    public void m117725a(C29270b c29270b) {
        C29705p.f112214B.mo117454a("NBSPluginDatas addPlugindata" + c29270b.asJsonObject().toString());
        this.f110511a.add(c29270b);
        try {
            if (C29705p.m119822v().m119870aG()) {
                NBSAppAgent.debugLog(c29270b.asJsonObject().toString(), "TingyunSDK_task");
            }
        } catch (Throwable th2) {
            C29245h.m117490q("addPlugindata debuglog has error :" + th2.getMessage());
        }
    }

    @Override // com.networkbench.agent.impl.harvest.type.HarvestableObject, com.networkbench.agent.impl.harvest.type.BaseHarvestable, com.networkbench.agent.impl.harvest.type.Harvestable
    public synchronized JsonObject asJsonObject() {
        JsonObject jsonObject;
        jsonObject = new JsonObject();
        jsonObject.add("type", new JsonPrimitive("taskData"));
        jsonObject.add(SpeechConstant.DEV, NBSAgent.getDeviceData().asJsonArray());
        jsonObject.add("data", m117720d());
        C29245h.m117478e("NBSPluginDatas : " + jsonObject.toString());
        return jsonObject;
    }

    /* renamed from: d */
    private JsonArray m117720d() {
        JsonArray jsonArray = new JsonArray();
        Iterator<HarvestableObject> it = this.f110511a.iterator();
        while (it.hasNext()) {
            jsonArray.add(it.next().asJson());
        }
        return jsonArray;
    }

    /* renamed from: f */
    private void m117722f() {
        if (this.f110512b == null) {
            this.f110512b = new C29230j(C29705p.m119822v().m119833K(), C29592b.f111746a);
        }
    }

    /* renamed from: c */
    public int m117727c() {
        return this.f110511a.size();
    }

    @Override // com.networkbench.agent.impl.session.SpanFormat
    public boolean checkData() {
        return this.f110511a.size() == 0;
    }

    @Override // com.networkbench.agent.impl.session.SpanFormat
    public void reset() {
        this.f110511a.clear();
    }

    /* renamed from: e */
    private JsonArray m117721e() throws C29693d {
        m117722f();
        List<String> listMo117375a = this.f110512b.mo117375a();
        if (listMo117375a.size() > 0) {
            return m117723a(listMo117375a);
        }
        throw new C29693d("not exist store crash task");
    }

    /* renamed from: b */
    public void m117726b() {
        m117722f();
        this.f110512b.mo117381d();
    }

    @Override // com.networkbench.agent.impl.session.SpanFormat
    public String formatInfo() {
        if (checkData()) {
            return "";
        }
        return C6929b.f21816b + asJsonObject().toString() + "\n";
    }

    /* renamed from: a */
    public String m117724a() throws C29693d {
        JsonObject jsonObject = new JsonObject();
        jsonObject.add("type", new JsonPrimitive("taskData"));
        jsonObject.add(SpeechConstant.DEV, NBSAgent.getDeviceData().asJsonArray());
        jsonObject.add("data", m117721e());
        return C6929b.f21816b + jsonObject.toString() + "\n";
    }

    /* renamed from: a */
    public JsonArray m117723a(List<String> list) {
        JsonArray jsonArray = new JsonArray();
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            try {
                String strM119810c = C29703n.m119810c(it.next());
                C29705p.f112214B.mo117454a("crashTask in sp:" + strM119810c);
                jsonArray.addAll(new JsonParser().parse(strM119810c).getAsJsonArray());
            } catch (Throwable th2) {
                C29705p.f112214B.mo117455a("error when get crash task in sp:", th2);
            }
        }
        return jsonArray;
    }
}
