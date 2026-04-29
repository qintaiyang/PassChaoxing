package com.networkbench.agent.impl.data.p392a;

import android.text.TextUtils;
import com.networkbench.agent.impl.data.C29250a;
import com.networkbench.agent.impl.harvest.type.HarvestableArray;
import com.networkbench.agent.impl.session.screen.NBSBitmapBeansControl;
import com.networkbench.agent.impl.util.C29682ag;
import com.networkbench.agent.impl.util.C29705p;
import com.networkbench.com.google.gson.JsonArray;
import com.networkbench.com.google.gson.JsonObject;
import com.networkbench.com.google.gson.JsonPrimitive;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.data.a.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29253c extends HarvestableArray {

    /* renamed from: c */
    JsonObject f110381c;

    /* renamed from: e */
    private String f110383e;

    /* renamed from: f */
    private String f110384f;

    /* renamed from: g */
    private Map<String, Object> f110385g;

    /* renamed from: i */
    private String f110387i;

    /* renamed from: j */
    private long f110388j;

    /* renamed from: m */
    private int f110391m;

    /* renamed from: n */
    private int f110392n;

    /* renamed from: a */
    public boolean f110379a = false;

    /* renamed from: h */
    private int f110386h = 2;

    /* renamed from: k */
    private long f110389k = -1;

    /* renamed from: l */
    private int f110390l = 0;

    /* renamed from: o */
    private int f110393o = 0;

    /* renamed from: p */
    private int f110394p = 0;

    /* renamed from: d */
    private String f110382d = NBSBitmapBeansControl.getInstance().getSessionIdRefresh();

    /* renamed from: q */
    private long f110395q = System.currentTimeMillis();

    /* renamed from: b */
    public C29256f f110380b = new C29256f(System.currentTimeMillis());

    /* renamed from: a */
    public void m117557a(String str) {
        if (str == null) {
            str = "";
        }
        this.f110384f = str;
    }

    /* renamed from: b */
    private JsonObject m117553b() {
        JsonObject jsonObject = new JsonObject();
        jsonObject.add("name", new JsonPrimitive(this.f110383e));
        jsonObject.add("tag", new JsonPrimitive(this.f110384f));
        jsonObject.add("cust", new JsonPrimitive(C29682ag.m119584a(this.f110385g).toString()));
        return jsonObject;
    }

    /* renamed from: d */
    private long m117555d() {
        return this.f110380b.m117573b() - this.f110380b.m117569a();
    }

    @Override // com.networkbench.agent.impl.harvest.type.HarvestableArray, com.networkbench.agent.impl.harvest.type.BaseHarvestable, com.networkbench.agent.impl.harvest.type.Harvestable
    public JsonArray asJsonArray() {
        JsonArray jsonArray = new JsonArray();
        C29256f c29256f = this.f110380b;
        if (c29256f != null) {
            this.f110381c = c29256f.m117575c();
            C29256f c29256f2 = this.f110380b;
            this.f110391m = c29256f2.f110403e;
            this.f110392n = c29256f2.f110401c;
            this.f110393o = c29256f2.f110402d;
            this.f110394p = c29256f2.f110400b;
        }
        long jM117555d = m117555d();
        jsonArray.add(new JsonPrimitive((Number) Integer.valueOf(this.f110386h)));
        jsonArray.add(new JsonPrimitive(this.f110387i));
        jsonArray.add(new JsonPrimitive((Number) Long.valueOf(jM117555d)));
        jsonArray.add(new JsonPrimitive((Number) Long.valueOf(this.f110389k)));
        jsonArray.add(new JsonPrimitive((Number) 0));
        jsonArray.add(new JsonPrimitive((Number) Integer.valueOf(this.f110391m)));
        jsonArray.add(new JsonPrimitive((Number) Integer.valueOf(this.f110392n)));
        jsonArray.add(new JsonPrimitive(m117554c()));
        jsonArray.add(new JsonPrimitive(""));
        if (C29705p.m119822v().m119844V()) {
            jsonArray.add(new JsonPrimitive((Number) Integer.valueOf(this.f110393o)));
            jsonArray.add(new JsonPrimitive((Number) Integer.valueOf(this.f110394p)));
            jsonArray.add(new JsonPrimitive(this.f110381c.toString()));
            jsonArray.add(new JsonPrimitive(m117553b().toString()));
            jsonArray.add(new JsonPrimitive(""));
        }
        if (C29705p.m119822v().m119844V()) {
            C29705p c29705pM119822v = C29705p.m119822v();
            String str = this.f110382d;
            C29256f c29256f3 = this.f110380b;
            jsonArray.add(new JsonPrimitive(new C29250a(c29705pM119822v, str, c29256f3 != null ? c29256f3.m117569a() : System.currentTimeMillis()).asJsonObject().toString()));
            jsonArray.add(new JsonPrimitive(""));
        }
        return jsonArray;
    }

    public C29253c(String str, String str2) {
        this.f110383e = str;
        if (TextUtils.isEmpty(str2)) {
            this.f110387i = "customAction#" + str;
            return;
        }
        this.f110387i = str2 + "#" + str;
    }

    /* renamed from: c */
    private String m117554c() {
        return C29682ag.m119587a(C29705p.m119822v().m119833K(), false);
    }

    /* renamed from: a */
    public void m117558a(Map map) {
        this.f110385g = map;
    }

    /* renamed from: a */
    public long m117556a() {
        return this.f110395q;
    }
}
