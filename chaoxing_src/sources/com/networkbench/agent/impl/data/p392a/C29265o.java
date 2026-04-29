package com.networkbench.agent.impl.data.p392a;

import com.baidu.platform.comapi.map.MapBundleKey;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.meizu.cloud.pushsdk.notification.model.BrightRemindSetting;
import com.networkbench.agent.impl.data.type.SlowStartState;
import com.networkbench.agent.impl.p396e.p398b.C29316a;
import com.networkbench.agent.impl.util.C29705p;
import com.networkbench.agent.impl.util.C29709t;
import com.networkbench.com.google.gson.JsonArray;
import com.networkbench.com.google.gson.JsonObject;
import com.networkbench.com.google.gson.JsonPrimitive;
import com.taobao.accs.common.Constants;
import com.taobao.accs.utl.BaseMonitor;
import com.umeng.analytics.pro.C30836f;
import java.util.List;
import java.util.Vector;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.data.a.o */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29265o {

    /* renamed from: b */
    public int f110485b;

    /* renamed from: c */
    public int f110486c;

    /* renamed from: d */
    public int f110487d;

    /* renamed from: e */
    public int f110488e;

    /* renamed from: f */
    long f110489f;

    /* renamed from: h */
    private long f110491h;

    /* renamed from: i */
    private long f110492i;

    /* renamed from: a */
    public List<C29316a> f110484a = new Vector();

    /* renamed from: g */
    public JsonArray f110490g = new JsonArray();

    /* renamed from: c */
    private JsonArray m117667c(C29316a c29316a) {
        JsonArray jsonArray = new JsonArray();
        jsonArray.add(new JsonPrimitive((Number) Long.valueOf(m117665b(c29316a.mo117970b()))));
        jsonArray.add(new JsonPrimitive((Number) Long.valueOf(m117665b(c29316a.mo117970b()))));
        jsonArray.add(new JsonPrimitive((Number) Long.valueOf(m117666c(m117668d(c29316a)))));
        jsonArray.add(new JsonPrimitive(c29316a.f110734d));
        jsonArray.add(new JsonPrimitive((Number) Integer.valueOf(SlowStartState.SegmentType.NETWORK.getValue())));
        jsonArray.add(new JsonPrimitive((Number) Integer.valueOf(SlowStartState.CallType.ASYNC.getValue())));
        jsonArray.add(m117669a(c29316a.f110733c, c29316a.f110734d));
        jsonArray.add(m117675b(c29316a));
        jsonArray.add(new JsonArray());
        jsonArray.add(new JsonPrimitive((Number) 0));
        return jsonArray;
    }

    /* renamed from: d */
    private long m117668d(C29316a c29316a) {
        return c29316a.m117990c().m116787e() == 0 ? c29316a.mo117970b() + c29316a.m117990c().m116758C() : c29316a.m117990c().m116787e();
    }

    /* renamed from: a */
    public void m117671a() {
        this.f110488e = 0;
        this.f110486c = 0;
        this.f110487d = 0;
        this.f110485b = 0;
        this.f110490g = new JsonArray();
    }

    /* renamed from: b */
    public long m117674b() {
        return this.f110492i;
    }

    /* renamed from: b */
    public JsonObject m117675b(C29316a c29316a) {
        JsonObject jsonObject = new JsonObject();
        if (c29316a == null) {
            return jsonObject;
        }
        if (C29709t.m120037a(c29316a.m117990c().m116808s(), c29316a.m117993f())) {
            c29316a.m117990c().m116791f(200);
            c29316a.m117986a(0);
        }
        if (c29316a.m117990c().m116808s() > 600 || c29316a.m117990c().m116808s() == -1 || c29316a.m117990c().m116810u() == -1) {
            this.f110485b++;
            this.f110486c++;
        } else if (C29709t.m120050d(c29316a.m117990c().m116808s())) {
            this.f110487d++;
            this.f110486c++;
        }
        this.f110488e++;
        jsonObject.add("host", new JsonPrimitive(c29316a.m117990c().m116801l()));
        jsonObject.add("url", new JsonPrimitive(c29316a.m117993f()));
        jsonObject.add("httpStatus", new JsonPrimitive((Number) Integer.valueOf(c29316a.m117990c().m116808s())));
        jsonObject.add(Constants.KEY_ERROR_CODE, new JsonPrimitive((Number) Integer.valueOf(c29316a.m117990c().m116810u())));
        jsonObject.add("bytesSent", new JsonPrimitive((Number) Long.valueOf(c29316a.m117990c().m116812w())));
        jsonObject.add("bytesReceived", new JsonPrimitive((Number) Long.valueOf(c29316a.m117990c().m116813x())));
        jsonObject.add(BaseMonitor.COUNT_POINT_DNS, new JsonPrimitive((Number) Integer.valueOf(c29316a.m117990c().m116800k())));
        jsonObject.add("conn", new JsonPrimitive((Number) Integer.valueOf(c29316a.m117990c().m116802m())));
        jsonObject.add("fp", new JsonPrimitive((Number) Integer.valueOf(c29316a.m117990c().m116804o())));
        jsonObject.add("ssl", new JsonPrimitive((Number) Integer.valueOf(c29316a.m117990c().m116803n())));
        JsonPrimitive jsonPrimitive = null;
        jsonObject.add("txData", c29316a.m117990c().m116814y() == null ? null : new JsonPrimitive(c29316a.m117990c().m116814y()));
        try {
            JsonObject jsonObject2 = new JsonObject();
            jsonObject2.add("offset", new JsonPrimitive((Number) Long.valueOf(c29316a.m117990c().m116757B() - this.f110491h)));
            jsonObject2.add("url", new JsonPrimitive(c29316a.m117993f() == null ? "" : c29316a.m117993f()));
            jsonObject2.add(RemoteMessageConst.MessageBody.PARAM, c29316a.m117990c().m116811v() == null ? new JsonPrimitive("") : new JsonPrimitive(c29316a.m117990c().m116811v()));
            jsonObject2.add("method", new JsonPrimitive((Number) Integer.valueOf(c29316a.m117990c().m116806q().ordinal())));
            jsonObject2.add("hc", new JsonPrimitive((Number) Integer.valueOf(c29316a.m117990c().m116808s())));
            jsonObject2.add("ec", new JsonPrimitive((Number) Integer.valueOf(c29316a.m117990c().m116810u())));
            jsonObject2.add(C30836f.f118351ac, new JsonPrimitive((Number) Integer.valueOf(c29316a.m117990c().m116758C())));
            jsonObject2.add(BaseMonitor.COUNT_POINT_DNS, new JsonPrimitive((Number) Integer.valueOf(c29316a.m117990c().m116800k())));
            jsonObject2.add("tcp", new JsonPrimitive((Number) Integer.valueOf(c29316a.m117990c().m116802m())));
            jsonObject2.add("ssl", new JsonPrimitive((Number) Integer.valueOf(c29316a.m117990c().m116803n())));
            jsonObject2.add("fp", new JsonPrimitive((Number) Integer.valueOf(c29316a.m117990c().m116804o())));
            jsonObject2.add("rp", new JsonPrimitive((Number) Integer.valueOf(c29316a.m117990c().m116776b())));
            jsonObject2.add("lq", new JsonPrimitive((Number) Integer.valueOf(c29316a.m117990c().m116780c())));
            jsonObject2.add("bs", new JsonPrimitive((Number) Long.valueOf(c29316a.m117990c().m116812w())));
            jsonObject2.add(BrightRemindSetting.BRIGHT_REMIND, new JsonPrimitive((Number) Long.valueOf(c29316a.m117990c().m116813x())));
            jsonObject2.add(MapBundleKey.MapObjKey.OBJ_TEXT, c29316a.m117990c().m116814y() == null ? null : new JsonPrimitive(c29316a.m117990c().m116814y()));
            if (C29705p.m119822v().m119844V()) {
                jsonObject.add("txDataNew", c29316a.m117990c().m116815z() == null ? null : new JsonPrimitive(c29316a.m117990c().m116815z()));
                if (c29316a.m117990c().m116815z() != null) {
                    jsonPrimitive = new JsonPrimitive(c29316a.m117990c().m116815z());
                }
                jsonObject2.add("txn", jsonPrimitive);
            }
            this.f110490g.add(jsonObject2);
            return jsonObject;
        } catch (Throwable th2) {
            C29705p.f112214B.mo117455a("completeSegmentParams has an error ", th2);
            return jsonObject;
        }
    }

    /* renamed from: e */
    public long m117678e() {
        return this.f110492i - this.f110491h;
    }

    public C29265o(long j11, long j12, String str) {
        this.f110491h = j11;
        this.f110492i = j12;
    }

    /* renamed from: d */
    public long m117677d() {
        long jM117676c = m117676c() - this.f110491h;
        return jM117676c < m117678e() ? m117678e() : jM117676c;
    }

    /* renamed from: a */
    public void m117672a(long j11) {
        this.f110492i = j11;
    }

    /* renamed from: a */
    public void m117673a(C29316a c29316a) {
        this.f110484a.add(c29316a);
    }

    /* renamed from: a */
    public JsonArray m117669a(long j11, String str) {
        JsonArray jsonArray = new JsonArray();
        jsonArray.add(new JsonPrimitive((Number) Long.valueOf(j11)));
        if (str == null) {
            str = "";
        }
        jsonArray.add(new JsonPrimitive(str));
        return jsonArray;
    }

    /* renamed from: a */
    public JsonArray m117670a(C29263m c29263m) {
        JsonArray jsonArrayM117660c;
        JsonArray jsonArray = new JsonArray();
        if (c29263m != null && (jsonArrayM117660c = c29263m.m117660c(c29263m)) != null) {
            jsonArray.add(jsonArrayM117660c);
        }
        for (C29316a c29316a : this.f110484a) {
            if (c29316a.mo117970b() >= this.f110491h && c29316a.mo117970b() <= this.f110492i) {
                jsonArray.add(m117667c(c29316a));
            }
        }
        return jsonArray;
    }

    /* renamed from: c */
    public long m117676c() {
        for (C29316a c29316a : this.f110484a) {
            if (c29316a.mo117970b() >= this.f110491h && c29316a.mo117970b() <= this.f110492i) {
                long jM117668d = m117668d(c29316a);
                if (jM117668d > this.f110489f) {
                    this.f110489f = jM117668d;
                }
            }
        }
        C29705p.f112214B.mo117454a("networkExitTimeStamp: " + this.f110489f);
        return this.f110489f;
    }

    /* renamed from: c */
    private long m117666c(long j11) {
        return j11 == -1 ? j11 : j11 - this.f110491h;
    }

    /* renamed from: b */
    private long m117665b(long j11) {
        return j11 == -1 ? j11 : j11 - this.f110491h;
    }
}
