package com.networkbench.agent.impl.coulometry.p380a.p381a;

import com.baidu.platform.comapi.map.MapBundleKey;
import com.networkbench.agent.impl.data.C29250a;
import com.networkbench.agent.impl.session.screen.NBSBitmapBeansControl;
import com.networkbench.agent.impl.util.C29682ag;
import com.networkbench.agent.impl.util.C29705p;
import com.networkbench.com.google.gson.JsonArray;
import com.networkbench.com.google.gson.JsonObject;
import com.networkbench.com.google.gson.JsonPrimitive;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.coulometry.a.a.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29163b {

    /* renamed from: a */
    private long f110012a;

    /* renamed from: b */
    private int f110013b;

    /* renamed from: g */
    private String f110018g;

    /* renamed from: h */
    private String f110019h;

    /* renamed from: i */
    private long f110020i;

    /* renamed from: k */
    private JsonArray f110022k;

    /* renamed from: l */
    private JsonArray f110023l;

    /* renamed from: n */
    private long f110025n;

    /* renamed from: m */
    private int f110024m = 100;

    /* renamed from: c */
    private String f110014c = "2";

    /* renamed from: d */
    private String f110015d = "";

    /* renamed from: e */
    private String f110016e = "";

    /* renamed from: f */
    private String f110017f = "";

    /* renamed from: j */
    private JsonArray f110021j = new JsonArray();

    /* renamed from: a */
    public void m117097a(StackTraceElement[] stackTraceElementArr) {
        JsonArray jsonArray = new JsonArray();
        jsonArray.add(new JsonPrimitive((Number) Long.valueOf(Thread.currentThread().getId())));
        jsonArray.add(new JsonPrimitive(Thread.currentThread().getName() == null ? "" : Thread.currentThread().getName()));
        jsonArray.add(new JsonPrimitive(C29682ag.m119596a(this.f110024m, stackTraceElementArr, 7).toString()));
        this.f110021j.add(jsonArray);
    }

    /* renamed from: b */
    public JsonObject m117098b() {
        JsonObject jsonObject = new JsonObject();
        jsonObject.add("timestamp", new JsonPrimitive((Number) Long.valueOf(C29705p.m119822v().m119921f(this.f110020i))));
        jsonObject.add("type", new JsonPrimitive((Number) Integer.valueOf(this.f110013b)));
        jsonObject.add("platform", new JsonPrimitive(this.f110014c));
        jsonObject.add("msg", new JsonPrimitive(this.f110015d));
        jsonObject.add("stack", this.f110021j);
        jsonObject.add("image", this.f110022k);
        jsonObject.add(MapBundleKey.MapObjKey.OBJ_BID, new JsonPrimitive(this.f110016e));
        if (C29705p.m119822v().m119844V()) {
            jsonObject.add("obv", new JsonPrimitive(""));
        }
        jsonObject.add("meta", new JsonPrimitive(this.f110017f));
        if (C29705p.m119822v().m119844V()) {
            JsonArray jsonArray = this.f110023l;
            if (jsonArray == null) {
                jsonArray = new JsonArray();
            }
            jsonObject.add("trail", jsonArray);
            jsonObject.add("addit", new JsonPrimitive(this.f110018g));
            jsonObject.add("sruuid", new JsonPrimitive(this.f110019h));
            jsonObject.add("custom", new JsonPrimitive(new C29250a(C29705p.m119822v(), NBSBitmapBeansControl.getInstance().getSessionIdRefresh(), this.f110020i).asJsonObject().toString()));
        }
        return jsonObject;
    }

    public C29163b(int i11, StackTraceElement[] stackTraceElementArr) {
        this.f110013b = i11;
        m117097a(stackTraceElementArr);
        this.f110023l = C29682ag.m119628c();
        this.f110018g = C29682ag.m119587a(C29705p.m119822v().m119833K(), false);
        this.f110019h = C29705p.m119822v().m119912d(System.currentTimeMillis());
        this.f110022k = new JsonArray();
        this.f110025n = System.nanoTime();
        this.f110020i = System.currentTimeMillis();
    }

    /* renamed from: a */
    public String m117096a() {
        return this.f110025n + "";
    }
}
