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
/* renamed from: com.networkbench.agent.impl.data.a.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29260j extends HarvestableArray {

    /* renamed from: b */
    public long f110445b;

    /* renamed from: c */
    public long f110446c;

    /* renamed from: d */
    public C29265o f110447d;

    /* renamed from: e */
    public String f110448e;

    /* renamed from: f */
    long f110449f;

    /* renamed from: i */
    private long f110452i;

    /* renamed from: j */
    private int f110453j;

    /* renamed from: l */
    private int f110455l;

    /* renamed from: m */
    private int f110456m;

    /* renamed from: p */
    private String f110459p;

    /* renamed from: a */
    public Map<String, Object> f110444a = new ConcurrentHashMap();

    /* renamed from: h */
    private String f110451h = "";

    /* renamed from: n */
    private int f110457n = 0;

    /* renamed from: o */
    private int f110458o = 0;

    /* renamed from: g */
    private String f110450g = NBSBitmapBeansControl.getInstance().getSessionIdRefresh();

    /* renamed from: k */
    private int f110454k = 0;

    /* renamed from: c */
    private JsonObject m117619c() {
        JsonObject jsonObject = new JsonObject();
        jsonObject.add(C30777bt.f118049w, new JsonArray());
        jsonObject.add("mem", new JsonArray());
        jsonObject.add("stacks", m117630a(this));
        return jsonObject;
    }

    /* renamed from: d */
    private long m117620d() {
        long j11 = this.f110449f;
        return j11 != 0 ? j11 : this.f110446c;
    }

    /* renamed from: a */
    public void m117632a(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.f110451h = str;
    }

    /* renamed from: b */
    public String m117634b(String str) {
        String[] strArrSplit;
        return (TextUtils.isEmpty(str) || (strArrSplit = str.split("#", 2)) == null || strArrSplit.length != 2) ? str : strArrSplit[1];
    }

    /* renamed from: e */
    private void m117622e() {
        if (this.f110455l > 0) {
            C29705p.f112214B.mo117454a("countAvailability  ActionFailureThreshold: " + Harvest.getActionFailureThreshold());
            if ((this.f110456m * 100) / this.f110455l >= Harvest.getActionFailureThreshold()) {
                this.f110453j |= C29257g.a.networkError.m117590a();
            }
        }
    }

    /* renamed from: i */
    private int m117626i() {
        if (this.f110453j == C29257g.a.normal.m117590a()) {
            return this.f110453j;
        }
        int i11 = this.f110453j;
        C29257g.a aVar = C29257g.a.networkError;
        if ((i11 & aVar.m117590a()) != 0) {
            int iM117590a = aVar.m117590a();
            this.f110453j = iM117590a;
            return iM117590a;
        }
        int i12 = this.f110453j;
        C29257g.a aVar2 = C29257g.a.kartun;
        if ((i12 & aVar2.m117590a()) != 0) {
            int iM117590a2 = aVar2.m117590a();
            this.f110453j = iM117590a2;
            return iM117590a2;
        }
        int i13 = this.f110453j;
        C29257g.a aVar3 = C29257g.a.slowAction;
        if ((i13 & aVar3.m117590a()) == 0) {
            return this.f110453j;
        }
        int iM117590a3 = aVar3.m117590a();
        this.f110453j = iM117590a3;
        return iM117590a3;
    }

    /* renamed from: j */
    private long m117627j() {
        long jM117676c = this.f110447d.m117676c() - this.f110446c;
        C29705p.f112214B.mo117454a("contentTime:" + jM117676c + ", endTime:" + this.f110445b + ", blockTime:" + this.f110452i + ", startTime:" + this.f110446c);
        return (jM117676c < 0 || jM117676c < this.f110452i) ? this.f110452i : jM117676c;
    }

    @Override // com.networkbench.agent.impl.harvest.type.HarvestableArray, com.networkbench.agent.impl.harvest.type.BaseHarvestable, com.networkbench.agent.impl.harvest.type.Harvestable
    public JsonArray asJsonArray() {
        JsonArray jsonArray = new JsonArray();
        C29265o c29265o = this.f110447d;
        if (c29265o != null) {
            c29265o.m117671a();
            this.f110459p = m117619c().toString();
            C29265o c29265o2 = this.f110447d;
            this.f110455l = c29265o2.f110488e;
            this.f110456m = c29265o2.f110486c;
            this.f110457n = c29265o2.f110487d;
            this.f110458o = c29265o2.f110485b;
        }
        C29705p.f112214B.mo117460d("request_count:" + this.f110455l + ", nbsSlowStartTraceString : " + this.f110459p);
        m117622e();
        long jM117627j = m117627j();
        m117621d(jM117627j);
        jsonArray.add(new JsonPrimitive((Number) Integer.valueOf(this.f110454k)));
        jsonArray.add(new JsonPrimitive(this.f110448e));
        jsonArray.add(new JsonPrimitive((Number) Long.valueOf(jM117627j)));
        jsonArray.add(new JsonPrimitive((Number) Long.valueOf(this.f110452i)));
        jsonArray.add(new JsonPrimitive((Number) Integer.valueOf(m117626i())));
        jsonArray.add(new JsonPrimitive((Number) Integer.valueOf(this.f110455l)));
        jsonArray.add(new JsonPrimitive((Number) Integer.valueOf(this.f110456m)));
        jsonArray.add(new JsonPrimitive(m117624g()));
        jsonArray.add(new JsonPrimitive(m117623f()));
        if (C29705p.m119822v().m119844V()) {
            jsonArray.add(new JsonPrimitive((Number) Integer.valueOf(this.f110457n)));
            jsonArray.add(new JsonPrimitive((Number) Integer.valueOf(this.f110458o)));
            if (this.f110447d != null) {
                JsonObject jsonObject = new JsonObject();
                jsonObject.add("reqs", this.f110447d.f110490g);
                jsonArray.add(new JsonPrimitive(jsonObject.toString()));
            } else {
                jsonArray.add(new JsonPrimitive(""));
            }
            JsonObject jsonObject2 = new JsonObject();
            jsonObject2.add("name", new JsonPrimitive(m117634b(this.f110448e)));
            jsonObject2.add("tag", new JsonPrimitive(this.f110451h));
            jsonObject2.add("cust", new JsonPrimitive(C29682ag.m119584a(this.f110444a).toString()));
            jsonArray.add(new JsonPrimitive(jsonObject2.toString()));
            jsonArray.add(new JsonPrimitive(""));
            if (C29705p.m119822v().m119844V()) {
                jsonArray.add(new JsonPrimitive(new C29250a(C29705p.m119822v(), this.f110450g, this.f110446c).asJsonObject().toString()));
                jsonArray.add(new JsonPrimitive(""));
            }
        }
        return jsonArray;
    }

    public C29260j(long j11, int i11, String str) {
        this.f110446c = j11;
        long j12 = i11;
        this.f110445b = j12;
        this.f110448e = str;
        this.f110447d = new C29265o(j11, j12, str);
    }

    /* renamed from: d */
    private void m117621d(long j11) {
        C29705p.f112214B.mo117454a("slowUserAction threshold:" + Harvest.getInstance().getConfiguration().getSlowUserActionThreshold());
        if (j11 > Harvest.getInstance().getConfiguration().getSlowUserActionThreshold()) {
            this.f110453j |= C29257g.a.slowAction.m117590a();
        }
    }

    /* renamed from: f */
    private String m117623f() {
        if (m117625h()) {
            return this.f110459p;
        }
        return "";
    }

    /* renamed from: g */
    private String m117624g() {
        if (m117625h()) {
            return C29682ag.m119587a(C29705p.m119822v().m119833K(), false);
        }
        return "";
    }

    /* renamed from: h */
    private boolean m117625h() {
        if (C29705p.m119822v().m119957n() || (this.f110453j & C29257g.a.networkError.m117590a()) != 0 || (this.f110453j & C29257g.a.kartun.m117590a()) != 0 || (this.f110453j & C29257g.a.slowAction.m117590a()) != 0) {
            return true;
        }
        return false;
    }

    /* renamed from: a */
    public void m117631a(long j11) {
        this.f110445b = j11;
        this.f110447d.m117672a(j11);
        this.f110452i = j11 - this.f110446c;
    }

    /* renamed from: c */
    private long m117618c(long j11) {
        return j11 == -1 ? j11 : j11 - this.f110446c;
    }

    /* renamed from: b */
    public void m117635b(long j11) {
        this.f110449f = j11;
    }

    /* renamed from: a */
    public JsonArray m117630a(C29260j c29260j) {
        JsonArray jsonArray = new JsonArray();
        if (c29260j == null) {
            return jsonArray;
        }
        jsonArray.add(new JsonPrimitive((Number) 0));
        jsonArray.add(new JsonPrimitive((Number) 0));
        jsonArray.add(new JsonPrimitive((Number) Long.valueOf(c29260j.f110445b - m117620d())));
        jsonArray.add(new JsonPrimitive(c29260j.f110448e));
        jsonArray.add(new JsonPrimitive((Number) 0));
        jsonArray.add(new JsonPrimitive((Number) 1));
        jsonArray.add(m117629a(2L, "main"));
        jsonArray.add(new JsonObject());
        jsonArray.add(this.f110447d.m117670a((C29263m) null));
        jsonArray.add(new JsonArray());
        jsonArray.add(new JsonPrimitive((Number) 0));
        return jsonArray;
    }

    /* renamed from: b */
    public long m117633b() {
        return this.f110452i;
    }

    /* renamed from: a */
    public JsonArray m117629a(long j11, String str) {
        JsonArray jsonArray = new JsonArray();
        jsonArray.add(new JsonPrimitive((Number) Long.valueOf(j11)));
        if (str == null) {
            str = "";
        }
        jsonArray.add(new JsonPrimitive(str));
        return jsonArray;
    }

    /* renamed from: a */
    public long m117628a() {
        return this.f110446c;
    }
}
