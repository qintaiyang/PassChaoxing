package com.networkbench.agent.impl.data.p395d;

import com.networkbench.agent.impl.data.p392a.C29258h;
import com.networkbench.agent.impl.data.p392a.C29263m;
import com.networkbench.agent.impl.harvest.Harvest;
import com.networkbench.agent.impl.harvest.type.HarvestableArray;
import com.networkbench.agent.impl.util.C29682ag;
import com.networkbench.agent.impl.util.C29705p;
import com.networkbench.com.google.gson.JsonArray;
import com.networkbench.com.google.gson.JsonObject;
import com.networkbench.com.google.gson.JsonPrimitive;
import com.umeng.analytics.pro.C30777bt;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.data.d.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29277d extends HarvestableArray {

    /* renamed from: a */
    public static C29275b f110538a;

    /* renamed from: c */
    private int f110540c;

    /* renamed from: d */
    private String f110541d;

    /* renamed from: e */
    private long f110542e;

    /* renamed from: f */
    private int f110543f;

    /* renamed from: h */
    private C29263m f110545h;

    /* renamed from: b */
    public long f110539b = 10000;

    /* renamed from: g */
    private C29275b f110544g = C29258h.f110430b;

    /* renamed from: h */
    private boolean m117741h() {
        return this.f110543f > 0;
    }

    /* renamed from: a */
    public C29263m m117743a() {
        return this.f110545h;
    }

    @Override // com.networkbench.agent.impl.harvest.type.HarvestableArray, com.networkbench.agent.impl.harvest.type.BaseHarvestable, com.networkbench.agent.impl.harvest.type.Harvestable
    public JsonArray asJsonArray() {
        JsonArray jsonArray = new JsonArray();
        jsonArray.add(new JsonPrimitive((Number) Integer.valueOf(this.f110540c)));
        jsonArray.add(new JsonPrimitive(this.f110541d));
        jsonArray.add(new JsonPrimitive((Number) Long.valueOf(this.f110542e)));
        if (this.f110545h != null) {
            jsonArray.add(new JsonPrimitive((Number) Long.valueOf(this.f110545h.f110467f.m117677d())));
        } else {
            jsonArray.add(new JsonPrimitive((Number) Long.valueOf(this.f110542e)));
        }
        jsonArray.add(new JsonPrimitive((Number) Integer.valueOf(m117740g())));
        jsonArray.add(new JsonPrimitive(m117747e()));
        jsonArray.add(new JsonPrimitive(m117742i()));
        if (this.f110545h == null || !m117741h()) {
            jsonArray.add(new JsonPrimitive(""));
        } else {
            jsonArray.add(new JsonPrimitive(m117746d().toString()));
        }
        if (C29705p.m119822v().m119844V()) {
            JsonObject jsonObject = new JsonObject();
            jsonObject.add("suuid", new JsonPrimitive(C29705p.m119822v().m119912d(System.currentTimeMillis())));
            jsonObject.add("bname", new JsonPrimitive(C29705p.m119822v().m119917e()));
            jsonObject.add("timestamp", new JsonPrimitive((Number) Long.valueOf(C29705p.m119822v().m119900az())));
            jsonArray.add(new JsonPrimitive(jsonObject.toString()));
        }
        return jsonArray;
    }

    /* renamed from: b */
    public int m117744b() {
        return this.f110543f;
    }

    /* renamed from: c */
    public String m117745c() {
        return this.f110541d;
    }

    /* renamed from: d */
    public JsonObject m117746d() {
        JsonObject jsonObject = new JsonObject();
        jsonObject.add(C30777bt.f118049w, new JsonArray());
        jsonObject.add("mem", new JsonArray());
        jsonObject.add("stacks", this.f110545h.asJson());
        return jsonObject;
    }

    /* renamed from: e */
    public String m117747e() {
        C29275b c29275b = this.f110544g;
        return c29275b == null ? "" : c29275b.toJsonString();
    }

    /* renamed from: f */
    public boolean m117748f() {
        C29705p.f112214B.mo117454a("pageLoadTime:" + this.f110542e + ", maxDurationTime:" + this.f110539b);
        return this.f110542e > this.f110539b;
    }

    public C29277d(int i11, String str, C29263m c29263m) {
        this.f110540c = i11;
        this.f110541d = str;
        this.f110545h = c29263m;
        this.f110542e = c29263m.f110467f.m117678e();
    }

    /* renamed from: g */
    private int m117740g() {
        int iCalcState = Harvest.getInstance().getConfiguration().calcState(this.f110542e, this.f110545h.f110467f.m117677d());
        this.f110543f = iCalcState;
        return iCalcState;
    }

    /* renamed from: i */
    private String m117742i() {
        if (m117741h()) {
            return C29682ag.m119587a(C29705p.m119822v().m119833K(), false);
        }
        return "";
    }
}
