package com.networkbench.agent.impl.data;

import android.text.TextUtils;
import com.networkbench.agent.impl.harvest.HarvestConfiguration;
import com.networkbench.agent.impl.harvest.HttpLibType;
import com.networkbench.agent.impl.harvest.RequestMethodType;
import com.networkbench.agent.impl.harvest.type.HarvestableArray;
import com.networkbench.agent.impl.p391d.C29243f;
import com.networkbench.agent.impl.p391d.InterfaceC29242e;
import com.networkbench.agent.impl.p396e.p398b.C29317b;
import com.networkbench.agent.impl.session.screen.NBSBitmapBeansControl;
import com.networkbench.agent.impl.socket.C29649r;
import com.networkbench.agent.impl.util.C29680ae;
import com.networkbench.agent.impl.util.C29682ag;
import com.networkbench.agent.impl.util.C29705p;
import com.networkbench.agent.impl.util.C29706q;
import com.networkbench.com.google.gson.JsonArray;
import com.networkbench.com.google.gson.JsonObject;
import com.networkbench.com.google.gson.JsonPrimitive;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.data.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29285f extends HarvestableArray {

    /* renamed from: t */
    private static final InterfaceC29242e f110564t = C29243f.m117462a();

    /* renamed from: a */
    public HashMap<String, String> f110565a;

    /* renamed from: b */
    public HashMap<String, String> f110566b;

    /* renamed from: c */
    HashMap<String, JsonObject> f110567c;

    /* renamed from: d */
    private final String f110568d;

    /* renamed from: e */
    private final int f110569e;

    /* renamed from: f */
    private long f110570f;

    /* renamed from: g */
    private String f110571g;

    /* renamed from: h */
    private Map f110572h;

    /* renamed from: i */
    private int f110573i;

    /* renamed from: j */
    private final String f110574j;

    /* renamed from: k */
    private final String f110575k;

    /* renamed from: l */
    private final String f110576l;

    /* renamed from: m */
    private Map<String, Object> f110577m;

    /* renamed from: n */
    private final String f110578n;

    /* renamed from: o */
    private final String f110579o;

    /* renamed from: p */
    private String f110580p;

    /* renamed from: q */
    private String f110581q;

    /* renamed from: r */
    private Long f110582r;

    /* renamed from: s */
    private String f110583s;

    /* renamed from: u */
    private RequestMethodType f110584u;

    /* renamed from: v */
    private String f110585v;

    /* renamed from: w */
    private HttpLibType f110586w;

    /* renamed from: x */
    private int f110587x;

    /* renamed from: y */
    private String f110588y;

    /* renamed from: z */
    private String f110589z;

    public C29285f(String str, String str2, String str3, String str4, int i11, String str5, String str6, Map<String, Object> map, String str7, RequestMethodType requestMethodType, String str8, HttpLibType httpLibType, int i12, String str9, HashMap map2, HashMap map3, Map map4) {
        this.f110565a = new HashMap<>();
        this.f110566b = new HashMap<>();
        this.f110586w = HttpLibType.URLConnection;
        this.f110567c = new HashMap<>();
        this.f110589z = "";
        this.f110569e = i11;
        this.f110573i = 1;
        this.f110568d = str;
        this.f110574j = str5;
        this.f110575k = str6;
        this.f110577m = map;
        this.f110578n = str3;
        this.f110579o = str2;
        this.f110576l = str7;
        this.f110584u = requestMethodType;
        this.f110583s = str4;
        this.f110585v = str8;
        this.f110586w = httpLibType;
        this.f110587x = i12;
        this.f110588y = str9;
        this.f110565a = map2;
        this.f110566b = map3;
        this.f110572h = map4;
        this.f110570f = System.currentTimeMillis();
        this.f110571g = NBSBitmapBeansControl.getInstance().getSessionId();
    }

    /* renamed from: a */
    public Map m117797a() {
        return this.f110572h;
    }

    /* renamed from: b */
    public int m117804b() {
        return this.f110587x;
    }

    /* renamed from: c */
    public String m117806c() {
        return this.f110588y;
    }

    /* renamed from: d */
    public String m117808d() {
        return this.f110576l;
    }

    /* renamed from: g */
    public int m117811g() {
        int port;
        try {
            port = new URL(this.f110568d).getPort();
        } catch (Throwable th2) {
            f110564t.mo117461e("error getPortFromUrl: " + th2.getMessage());
            port = -1;
        }
        return port == -1 ? this.f110568d.startsWith("https://") ? 443 : 80 : port;
    }

    /* renamed from: d */
    private void m117795d(String str) {
        this.f110571g = str;
    }

    /* renamed from: t */
    private String m117796t() {
        JsonObject jsonObject = new JsonObject();
        JsonObject jsonObject2 = new JsonObject();
        C29682ag.m119602a(jsonObject2, this.f110577m, this.f110565a);
        jsonObject.add("params", jsonObject2);
        jsonObject.add("requestParams", new JsonPrimitive(optional(this.f110578n)));
        String strM117817m = m117817m();
        if (TextUtils.isEmpty(strM117817m)) {
            jsonObject.add("response", new JsonPrimitive(""));
        } else {
            jsonObject.add("response", new JsonPrimitive(strM117817m));
        }
        jsonObject.add("stacktrace", new JsonPrimitive(optional(this.f110575k)));
        jsonObject.add("message", new JsonPrimitive(this.f110576l));
        return jsonObject.toString();
    }

    /* renamed from: a */
    public void m117803a(Map map) {
        this.f110572h = map;
    }

    @Override // com.networkbench.agent.impl.harvest.type.HarvestableArray, com.networkbench.agent.impl.harvest.type.BaseHarvestable, com.networkbench.agent.impl.harvest.type.Harvestable
    public JsonArray asJsonArray() {
        JsonArray jsonArray = new JsonArray();
        jsonArray.add(new JsonPrimitive(this.f110568d));
        C29682ag.m119601a(jsonArray, this.f110579o);
        if (this.f110584u != null) {
            jsonArray.add(new JsonPrimitive((Number) Integer.valueOf(this.f110584u.ordinal())));
        } else {
            jsonArray.add(new JsonPrimitive((Number) Integer.valueOf(RequestMethodType.GET.ordinal())));
        }
        jsonArray.add(new JsonPrimitive((Number) Integer.valueOf(this.f110586w.ordinal())));
        jsonArray.add(new JsonPrimitive(this.f110583s));
        jsonArray.add(new JsonPrimitive((Number) Integer.valueOf(this.f110569e)));
        jsonArray.add(new JsonPrimitive((Number) Long.valueOf(this.f110573i)));
        jsonArray.add(new JsonPrimitive(m117796t()));
        String str = this.f110585v;
        if (str == null) {
            str = "";
        }
        jsonArray.add(new JsonPrimitive(str));
        if (C29705p.m119822v().m119883ah()) {
            jsonArray.add(new JsonPrimitive((Number) Integer.valueOf(this.f110587x)));
        } else {
            jsonArray.add(new JsonPrimitive((Number) 0));
        }
        String str2 = this.f110588y;
        if (str2 == null) {
            str2 = "";
        }
        jsonArray.add(new JsonPrimitive(str2));
        HashMap<String, JsonObject> map = this.f110567c;
        if (map != null) {
            jsonArray.add(C29682ag.m119629c((Map<String, JsonObject>) map));
        } else {
            jsonArray.add(new JsonObject());
        }
        if (C29705p.m119822v().m119844V()) {
            jsonArray.add(new JsonPrimitive(""));
            C29705p c29705pM119822v = C29705p.m119822v();
            String str3 = this.f110571g;
            jsonArray.add(new JsonPrimitive(new C29250a(c29705pM119822v, str3 != null ? str3 : "", this.f110570f).asJsonObject().toString()));
        }
        return jsonArray;
    }

    /* renamed from: b */
    public void m117805b(String str) {
        this.f110580p = str;
    }

    /* renamed from: c */
    public void m117807c(String str) {
        this.f110589z = str;
    }

    /* renamed from: e */
    public String m117809e() {
        return this.f110575k;
    }

    /* renamed from: f */
    public String m117810f() {
        try {
            return new URL(this.f110568d).getHost();
        } catch (Exception e11) {
            f110564t.mo117461e("DownloadPlugin get hostName error: " + e11.getMessage());
            return "";
        }
    }

    /* renamed from: h */
    public HashMap<String, JsonObject> m117812h() {
        return this.f110567c;
    }

    /* renamed from: i */
    public String m117813i() {
        return this.f110583s;
    }

    /* renamed from: j */
    public String m117814j() {
        return this.f110568d;
    }

    /* renamed from: k */
    public int m117815k() {
        return this.f110569e;
    }

    /* renamed from: l */
    public int m117816l() {
        return this.f110573i;
    }

    /* renamed from: m */
    public String m117817m() {
        String str = this.f110574j;
        if (str == null) {
            return "";
        }
        int errRspSize = HarvestConfiguration.getDefaultHarvestConfiguration().getErrRspSize();
        if (this.f110574j.length() <= errRspSize) {
            return str;
        }
        f110564t.mo117461e("HTTP Error response body is too large. Truncating to " + errRspSize + " bytes.");
        return str.substring(0, errRspSize);
    }

    /* renamed from: n */
    public String m117818n() {
        return this.f110581q;
    }

    /* renamed from: p */
    public String m117820p() {
        return this.f110580p;
    }

    /* renamed from: q */
    public Long m117821q() {
        return this.f110582r;
    }

    /* renamed from: r */
    public void m117822r() {
        this.f110573i++;
    }

    /* renamed from: s */
    public RequestMethodType m117823s() {
        return this.f110584u;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("url:" + this.f110568d);
        sb2.append(" url:" + this.f110568d);
        sb2.append(" remoteIP:" + this.f110583s);
        sb2.append(" httpStatusCode:" + this.f110569e);
        sb2.append(" errorCount:" + this.f110573i);
        sb2.append(" responseBody:" + this.f110574j);
        sb2.append(" requestmethod:" + this.f110584u.ordinal());
        sb2.append(" stackTrace:" + this.f110575k);
        sb2.append(" cdnVendorName:" + this.f110585v);
        sb2.append(" userActionId:" + this.f110588y);
        return sb2.toString();
    }

    /* renamed from: a */
    public void m117798a(int i11) {
        this.f110587x = i11;
    }

    /* renamed from: a */
    private void m117794a(C29317b c29317b, String str) {
        if (c29317b.m118012l() != 901) {
            String strM119554c = C29680ae.m119554c(str);
            if (!TextUtils.isEmpty(strM119554c)) {
                this.f110583s = strM119554c;
            }
            if (TextUtils.isEmpty(this.f110583s) && c29317b.m118010j() == HttpLibType.OkHttp) {
                Map<String, String> map = C29649r.f112018b;
                this.f110583s = map.get(str) != null ? map.get(str) : "";
                return;
            }
            return;
        }
        this.f110583s = "";
    }

    /* renamed from: a */
    public void m117802a(String str) {
        this.f110583s = str;
    }

    /* renamed from: a */
    public void m117801a(Long l11) {
        this.f110582r = l11;
    }

    /* renamed from: a */
    public void m117800a(RequestMethodType requestMethodType) {
        this.f110584u = requestMethodType;
    }

    /* renamed from: a */
    public void m117799a(HttpLibType httpLibType) {
        this.f110586w = httpLibType;
    }

    /* renamed from: o */
    public void m117819o() {
    }

    public C29285f(C29317b c29317b) {
        this(c29317b.m118011k(), c29317b.m118007g(), c29317b.m118009i(), c29317b.m118017q(), c29317b.m118012l(), c29317b.m118013m(), c29317b.m118014n(), c29317b.m118015o(), "", c29317b.m118008h(), c29317b.m118018r(), c29317b.m118010j(), c29317b.m118006f(), c29317b.m118005e(), c29317b.f110739c, c29317b.f110740d, c29317b.m118002c());
        m117801a(Long.valueOf(c29317b.mo117970b()));
        m117807c(c29317b.m118004d());
        m117794a(c29317b, C29706q.m119980a(c29317b.m118011k()));
        m117795d(c29317b.m118019s());
    }
}
