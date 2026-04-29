package com.networkbench.agent.impl.data.p392a;

import android.text.TextUtils;
import com.networkbench.agent.impl.data.C29250a;
import com.networkbench.agent.impl.data.p392a.C29257g;
import com.networkbench.agent.impl.harvest.Harvest;
import com.networkbench.agent.impl.harvest.type.HarvestableArray;
import com.networkbench.agent.impl.session.screen.NBSBitmapBeansControl;
import com.networkbench.agent.impl.util.C29682ag;
import com.networkbench.agent.impl.util.C29705p;
import com.networkbench.com.google.gson.JsonArray;
import com.networkbench.com.google.gson.JsonObject;
import com.networkbench.com.google.gson.JsonPrimitive;
import com.umeng.analytics.pro.C30777bt;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.data.a.m */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29263m extends HarvestableArray {

    /* renamed from: d */
    public long f110465d;

    /* renamed from: e */
    public long f110466e;

    /* renamed from: f */
    public C29265o f110467f;

    /* renamed from: g */
    public String f110468g;

    /* renamed from: h */
    long f110469h;

    /* renamed from: k */
    private long f110472k;

    /* renamed from: l */
    private int f110473l;

    /* renamed from: n */
    private int f110475n;

    /* renamed from: o */
    private int f110476o;

    /* renamed from: r */
    private String f110479r;

    /* renamed from: a */
    public C29263m f110462a = null;

    /* renamed from: b */
    public C29263m f110463b = null;

    /* renamed from: c */
    public Map<String, Object> f110464c = new ConcurrentHashMap();

    /* renamed from: j */
    private String f110471j = "";

    /* renamed from: p */
    private int f110477p = 0;

    /* renamed from: q */
    private int f110478q = 0;

    /* renamed from: i */
    private String f110470i = NBSBitmapBeansControl.getInstance().getSessionIdRefresh();

    /* renamed from: m */
    private int f110474m = 0;

    /* renamed from: c */
    private JsonObject m117641c() {
        JsonObject jsonObject = new JsonObject();
        jsonObject.add(C30777bt.f118049w, new JsonArray());
        jsonObject.add("mem", new JsonArray());
        jsonObject.add("stacks", m117660c(this));
        return jsonObject;
    }

    /* renamed from: d */
    private long m117642d() {
        long j11 = this.f110469h;
        return j11 != 0 ? j11 : this.f110466e;
    }

    /* renamed from: a */
    public void m117653a(C29263m c29263m) {
        this.f110463b = c29263m;
    }

    /* renamed from: b */
    public long m117657b(C29263m c29263m) {
        C29263m c29263m2 = c29263m.f110463b;
        if (c29263m2 != null) {
            m117657b(c29263m2);
        }
        return c29263m.f110466e;
    }

    /* renamed from: e */
    private void m117644e() {
        if (this.f110475n > 0) {
            C29705p.f112214B.mo117454a("countAvailability  ActionFailureThreshold: " + Harvest.getActionFailureThreshold());
            if ((this.f110476o * 100) / this.f110475n >= Harvest.getActionFailureThreshold()) {
                this.f110473l |= C29257g.a.networkError.m117590a();
            }
        }
    }

    /* renamed from: h */
    private boolean m117647h() {
        return ((this.f110473l & C29257g.a.networkError.m117590a()) == 0 && (this.f110473l & C29257g.a.kartun.m117590a()) == 0 && (this.f110473l & C29257g.a.slowAction.m117590a()) == 0) ? false : true;
    }

    /* renamed from: i */
    private int m117648i() {
        if (this.f110473l == C29257g.a.normal.m117590a()) {
            return this.f110473l;
        }
        int i11 = this.f110473l;
        C29257g.a aVar = C29257g.a.networkError;
        if ((i11 & aVar.m117590a()) != 0) {
            int iM117590a = aVar.m117590a();
            this.f110473l = iM117590a;
            return iM117590a;
        }
        int i12 = this.f110473l;
        C29257g.a aVar2 = C29257g.a.kartun;
        if ((i12 & aVar2.m117590a()) != 0) {
            int iM117590a2 = aVar2.m117590a();
            this.f110473l = iM117590a2;
            return iM117590a2;
        }
        int i13 = this.f110473l;
        C29257g.a aVar3 = C29257g.a.slowAction;
        if ((i13 & aVar3.m117590a()) == 0) {
            return this.f110473l;
        }
        int iM117590a3 = aVar3.m117590a();
        this.f110473l = iM117590a3;
        return iM117590a3;
    }

    /* renamed from: j */
    private long m117649j() {
        long jM117676c = this.f110467f.m117676c() - this.f110466e;
        C29705p.f112214B.mo117454a("contentTime:" + jM117676c + ", endTime:" + this.f110465d + ", blockTime:" + this.f110472k + ", startTime:" + this.f110466e);
        return (jM117676c < 0 || jM117676c < this.f110472k) ? this.f110472k : jM117676c;
    }

    /* renamed from: a */
    public void m117655a(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.f110471j = str;
    }

    @Override // com.networkbench.agent.impl.harvest.type.HarvestableArray, com.networkbench.agent.impl.harvest.type.BaseHarvestable, com.networkbench.agent.impl.harvest.type.Harvestable
    public JsonArray asJsonArray() {
        JsonArray jsonArray = new JsonArray();
        C29265o c29265o = this.f110467f;
        if (c29265o != null) {
            c29265o.m117671a();
            this.f110479r = m117641c().toString();
            C29265o c29265o2 = this.f110467f;
            this.f110475n = c29265o2.f110488e;
            this.f110476o = c29265o2.f110486c;
            this.f110477p = c29265o2.f110487d;
            this.f110478q = c29265o2.f110485b;
        }
        C29705p.f112214B.mo117460d("request_count:" + this.f110475n + ", nbsSlowStartTraceString : " + this.f110479r);
        m117644e();
        long jM117649j = m117649j();
        m117643d(jM117649j);
        jsonArray.add(new JsonPrimitive((Number) Integer.valueOf(this.f110474m)));
        jsonArray.add(new JsonPrimitive(this.f110468g));
        jsonArray.add(new JsonPrimitive((Number) Long.valueOf(jM117649j)));
        jsonArray.add(new JsonPrimitive((Number) Long.valueOf(this.f110472k)));
        jsonArray.add(new JsonPrimitive((Number) Integer.valueOf(m117648i())));
        jsonArray.add(new JsonPrimitive((Number) Integer.valueOf(this.f110475n)));
        jsonArray.add(new JsonPrimitive((Number) Integer.valueOf(this.f110476o)));
        jsonArray.add(new JsonPrimitive(m117646g()));
        jsonArray.add(new JsonPrimitive(m117645f()));
        if (C29705p.m119822v().m119844V()) {
            jsonArray.add(new JsonPrimitive((Number) Integer.valueOf(this.f110477p)));
            jsonArray.add(new JsonPrimitive((Number) Integer.valueOf(this.f110478q)));
            if (this.f110467f != null) {
                JsonObject jsonObject = new JsonObject();
                jsonObject.add("reqs", this.f110467f.f110490g);
                jsonArray.add(new JsonPrimitive(jsonObject.toString()));
            } else {
                jsonArray.add(new JsonPrimitive(""));
            }
            JsonObject jsonObject2 = new JsonObject();
            jsonObject2.add("name", new JsonPrimitive(m117658b(this.f110468g)));
            jsonObject2.add("tag", new JsonPrimitive(this.f110471j));
            jsonObject2.add("cust", new JsonPrimitive(C29682ag.m119584a(this.f110464c).toString()));
            jsonArray.add(new JsonPrimitive(jsonObject2.toString()));
            jsonArray.add(new JsonPrimitive(""));
            if (C29705p.m119822v().m119844V()) {
                jsonArray.add(new JsonPrimitive(new C29250a(C29705p.m119822v(), this.f110470i, this.f110466e).asJsonObject().toString()));
                jsonArray.add(new JsonPrimitive(""));
            }
        }
        return jsonArray;
    }

    public C29263m(long j11, int i11, String str) {
        this.f110466e = j11;
        long j12 = i11;
        this.f110465d = j12;
        this.f110468g = str;
        this.f110467f = new C29265o(j11, j12, str);
    }

    /* renamed from: d */
    private void m117643d(long j11) {
        C29705p.f112214B.mo117454a("slowUserAction threshold:" + Harvest.getInstance().getConfiguration().getSlowUserActionThreshold());
        if (j11 > Harvest.getInstance().getConfiguration().getSlowUserActionThreshold()) {
            this.f110473l |= C29257g.a.slowAction.m117590a();
        }
    }

    /* renamed from: f */
    private String m117645f() {
        if (m117647h()) {
            return this.f110479r;
        }
        return "";
    }

    /* renamed from: g */
    private String m117646g() {
        if (m117647h()) {
            return C29682ag.m119587a(C29705p.m119822v().m119833K(), false);
        }
        return "";
    }

    /* renamed from: a */
    public void m117652a(long j11) {
        this.f110465d = j11;
        this.f110467f.m117672a(j11);
        this.f110472k = j11 - this.f110466e;
    }

    /* renamed from: b */
    public long m117656b() {
        return this.f110466e;
    }

    /* renamed from: b */
    public String m117658b(String str) {
        String[] strArrSplit;
        return (TextUtils.isEmpty(str) || (strArrSplit = str.split("#", 2)) == null || strArrSplit.length != 2) ? str : strArrSplit[1];
    }

    /* renamed from: c */
    public JsonArray m117660c(C29263m c29263m) {
        JsonArray jsonArray = new JsonArray();
        if (c29263m == null) {
            return jsonArray;
        }
        if (c29263m.f110463b != null) {
            jsonArray.add(new JsonPrimitive((Number) 0));
            jsonArray.add(new JsonPrimitive((Number) Long.valueOf(c29263m.m117656b() - m117642d())));
        } else {
            jsonArray.add(new JsonPrimitive((Number) 0));
            jsonArray.add(new JsonPrimitive((Number) 0));
        }
        jsonArray.add(new JsonPrimitive((Number) Long.valueOf(c29263m.f110465d - m117642d())));
        jsonArray.add(new JsonPrimitive(c29263m.f110468g));
        jsonArray.add(new JsonPrimitive((Number) 0));
        jsonArray.add(new JsonPrimitive((Number) 1));
        jsonArray.add(m117651a(2L, "main"));
        jsonArray.add(new JsonObject());
        jsonArray.add(this.f110467f.m117670a(this.f110462a));
        jsonArray.add(new JsonArray());
        jsonArray.add(new JsonPrimitive((Number) 0));
        return jsonArray;
    }

    /* renamed from: a */
    public long m117650a() {
        return this.f110472k;
    }

    /* renamed from: a */
    public void m117654a(C29263m c29263m, C29263m c29263m2) {
        C29263m c29263m3 = c29263m.f110462a;
        if (c29263m3 == null) {
            c29263m.f110462a = c29263m2;
            c29263m2.m117653a(c29263m);
        } else {
            c29263m3.m117654a(c29263m3, c29263m2);
        }
    }

    /* renamed from: b */
    public void m117659b(long j11) {
        this.f110469h = j11;
    }

    /* renamed from: a */
    public JsonArray m117651a(long j11, String str) {
        JsonArray jsonArray = new JsonArray();
        jsonArray.add(new JsonPrimitive((Number) Long.valueOf(j11)));
        if (str == null) {
            str = "";
        }
        jsonArray.add(new JsonPrimitive(str));
        return jsonArray;
    }

    /* renamed from: c */
    private long m117640c(long j11) {
        return j11 == -1 ? j11 : j11 - this.f110466e;
    }
}
