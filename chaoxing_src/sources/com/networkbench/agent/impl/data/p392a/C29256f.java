package com.networkbench.agent.impl.data.p392a;

import com.baidu.platform.comapi.map.MapBundleKey;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.meizu.cloud.pushsdk.notification.model.BrightRemindSetting;
import com.networkbench.agent.impl.p396e.p398b.C29316a;
import com.networkbench.agent.impl.util.C29705p;
import com.networkbench.agent.impl.util.C29709t;
import com.networkbench.com.google.gson.JsonArray;
import com.networkbench.com.google.gson.JsonObject;
import com.networkbench.com.google.gson.JsonPrimitive;
import com.taobao.accs.utl.BaseMonitor;
import com.umeng.analytics.pro.C30836f;
import java.util.List;
import java.util.Vector;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.data.a.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29256f {

    /* renamed from: a */
    public List<C29316a> f110399a = new Vector();

    /* renamed from: b */
    public int f110400b;

    /* renamed from: c */
    public int f110401c;

    /* renamed from: d */
    public int f110402d;

    /* renamed from: e */
    public int f110403e;

    /* renamed from: f */
    private long f110404f;

    /* renamed from: g */
    private long f110405g;

    /* renamed from: d */
    private JsonArray m117567d() {
        return m117568e();
    }

    /* renamed from: a */
    public void m117571a(long j11) {
        this.f110405g = j11;
    }

    /* renamed from: b */
    public long m117573b() {
        return this.f110405g;
    }

    /* renamed from: c */
    public JsonObject m117575c() {
        JsonObject jsonObject = new JsonObject();
        jsonObject.add("reqs", m117567d());
        return jsonObject;
    }

    /* renamed from: d */
    private long m117566d(C29316a c29316a) {
        return c29316a.mo117970b() + c29316a.m117990c().m116758C();
    }

    /* renamed from: e */
    private JsonArray m117568e() {
        JsonArray jsonArray = new JsonArray();
        for (C29316a c29316a : this.f110399a) {
            if (c29316a.mo117970b() >= this.f110404f && c29316a.mo117970b() <= this.f110405g) {
                jsonArray.add(m117565c(c29316a));
            }
        }
        return jsonArray;
    }

    /* renamed from: a */
    public long m117569a() {
        return this.f110404f;
    }

    /* renamed from: b */
    public JsonObject m117574b(C29316a c29316a) {
        JsonObject jsonObject = new JsonObject();
        if (c29316a != null) {
            if (c29316a.m117990c().m116808s() > 600 || c29316a.m117990c().m116808s() == -1 || c29316a.m117990c().m116810u() == -1) {
                this.f110400b++;
                this.f110401c++;
            } else if (C29709t.m120050d(c29316a.m117990c().m116808s())) {
                this.f110402d++;
                this.f110401c++;
            }
            this.f110403e++;
            jsonObject.add("offset", new JsonPrimitive((Number) Long.valueOf(c29316a.m117990c().m116757B() - this.f110404f)));
            jsonObject.add("url", new JsonPrimitive(c29316a.m117993f()));
            jsonObject.add(RemoteMessageConst.MessageBody.PARAM, c29316a.m117990c().m116811v() == null ? new JsonPrimitive("") : new JsonPrimitive(c29316a.m117990c().m116811v()));
            jsonObject.add("method", new JsonPrimitive((Number) Integer.valueOf(c29316a.m117990c().m116806q().ordinal())));
            jsonObject.add("hc", new JsonPrimitive((Number) Integer.valueOf(c29316a.m117990c().m116808s())));
            jsonObject.add("ec", new JsonPrimitive((Number) Integer.valueOf(c29316a.m117990c().m116810u())));
            jsonObject.add(C30836f.f118351ac, new JsonPrimitive((Number) Integer.valueOf(c29316a.m117990c().m116758C())));
            jsonObject.add(BaseMonitor.COUNT_POINT_DNS, new JsonPrimitive((Number) Integer.valueOf(c29316a.m117990c().m116800k())));
            jsonObject.add("tcp", new JsonPrimitive((Number) Integer.valueOf(c29316a.m117990c().m116802m())));
            jsonObject.add("ssl", new JsonPrimitive((Number) Integer.valueOf(c29316a.m117990c().m116803n())));
            jsonObject.add("fp", new JsonPrimitive((Number) Integer.valueOf(c29316a.m117990c().m116804o())));
            jsonObject.add("rp", new JsonPrimitive((Number) Integer.valueOf(c29316a.m117990c().m116776b())));
            jsonObject.add("lq", new JsonPrimitive((Number) Integer.valueOf(c29316a.m117990c().m116780c())));
            jsonObject.add("bs", new JsonPrimitive((Number) Long.valueOf(c29316a.m117990c().m116812w())));
            jsonObject.add(BrightRemindSetting.BRIGHT_REMIND, new JsonPrimitive((Number) Long.valueOf(c29316a.m117990c().m116813x())));
            jsonObject.add(MapBundleKey.MapObjKey.OBJ_TEXT, c29316a.m117990c().m116814y() == null ? null : new JsonPrimitive(c29316a.m117990c().m116814y()));
            if (C29705p.m119822v().m119844V()) {
                jsonObject.add("txn", c29316a.m117990c().m116815z() != null ? new JsonPrimitive(c29316a.m117990c().m116815z()) : null);
            }
        }
        return jsonObject;
    }

    public C29256f(long j11) {
        this.f110404f = j11;
    }

    /* renamed from: c */
    private JsonObject m117565c(C29316a c29316a) {
        return m117574b(c29316a);
    }

    /* renamed from: a */
    public void m117572a(C29316a c29316a) {
        this.f110399a.add(c29316a);
    }

    /* renamed from: c */
    private long m117564c(long j11) {
        return j11 == -1 ? j11 : j11 - this.f110404f;
    }

    /* renamed from: a */
    public JsonArray m117570a(long j11, String str) {
        JsonArray jsonArray = new JsonArray();
        jsonArray.add(new JsonPrimitive((Number) Long.valueOf(j11)));
        if (str == null) {
            str = "";
        }
        jsonArray.add(new JsonPrimitive(str));
        return jsonArray;
    }

    /* renamed from: b */
    private long m117563b(long j11) {
        return j11 == -1 ? j11 : j11 - this.f110404f;
    }
}
