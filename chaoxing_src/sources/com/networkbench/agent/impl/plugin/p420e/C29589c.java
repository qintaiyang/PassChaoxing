package com.networkbench.agent.impl.plugin.p420e;

import com.networkbench.agent.impl.data.p394c.C29272d;
import com.networkbench.agent.impl.harvest.ConfigurationName;
import com.networkbench.agent.impl.harvest.type.HarvestableType;
import com.networkbench.agent.impl.p391d.C29245h;
import com.networkbench.agent.impl.plugin.AbstractC29614h;
import com.networkbench.agent.impl.plugin.C29590f;
import com.networkbench.agent.impl.plugin.p421f.AbstractC29599i;
import com.networkbench.agent.impl.plugin.p421f.C29600j;
import com.networkbench.agent.impl.util.C29705p;
import com.networkbench.agent.impl.util.C29709t;
import com.networkbench.agent.impl.util.p430b.C29688c;
import com.networkbench.com.google.gson.JsonArray;
import com.networkbench.com.google.gson.JsonObject;
import com.networkbench.com.google.gson.JsonPrimitive;
import java.io.IOException;
import java.net.InetAddress;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.plugin.e.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29589c extends AbstractC29614h {

    /* renamed from: e */
    private static final int f111731e = 3;

    /* renamed from: u */
    private static C29600j f111732u = new C29600j();

    /* renamed from: a */
    JSONObject f111733a;

    /* renamed from: b */
    private int f111734b;

    /* renamed from: c */
    private C29588b f111735c;

    /* renamed from: d */
    private String f111736d;

    /* renamed from: r */
    private int f111737r;

    /* renamed from: s */
    private String f111738s;

    /* renamed from: t */
    private String f111739t;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.networkbench.agent.impl.plugin.e.c$a */
    public class a implements Runnable {
        public a() {
        }

        /* JADX WARN: Removed duplicated region for block: B:8:0x0037  */
        @Override // java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void run() {
            try {
                C29245h.m117489p("PingRunnable run ...");
            } catch (Throwable th2) {
                try {
                    if (th2 instanceof InterruptedException) {
                        C29589c.this.f111860l = false;
                    }
                    if (th2 instanceof IOException) {
                        C29589c.this.f111739t = th2.getMessage();
                        C29589c.this.f111860l = true;
                        AbstractC29614h.f111853f.mo117460d("pingPlugin errorDesc: " + C29589c.this.f111739t + ", isEndSuccess:" + C29589c.this.f111860l);
                    }
                    AbstractC29614h.f111853f.mo117460d("PingPlugin error: " + th2);
                    if (C29688c.m119731c()) {
                    }
                } catch (Throwable th3) {
                    if (C29688c.m119731c()) {
                        C29589c.this.f111860l = false;
                        AbstractC29614h.f111853f.mo117460d("pingPlugin NBSThreadExecutor.isExecutorServiceStop()");
                    }
                    C29245h.m117489p("ping sceneSubject onResponse");
                    ((AbstractC29614h) C29589c.this).f111865q.m119063a(C29589c.this.f111857i.f110513a);
                    throw th3;
                }
            }
            if (C29709t.m120038a(C29705p.m119822v().m119833K())) {
                InetAddress.getByName(C29589c.this.f111856h);
                AbstractC29614h.f111853f.mo117454a("PingPlugin begin run");
                C29589c c29589c = C29589c.this;
                c29589c.f111738s = c29589c.m119124a(C29705p.m119822v().m119833K());
                AbstractC29614h.f111853f.mo117454a("dnsServer:" + C29589c.this.f111738s);
                String str = C29589c.this.f111856h;
                if (str == null || str.equals("")) {
                    C29589c.this.f111860l = false;
                } else {
                    HashMap map = new HashMap();
                    map.put("-c", C29589c.this.f111734b + "");
                    map.put("-s", C29589c.this.f111737r + "");
                    C29588b c29588b = C29589c.this.f111735c;
                    C29589c c29589c2 = C29589c.this;
                    c29588b.m119011a(c29589c2.f111856h, map, c29589c2.f111734b);
                    C29589c c29589c3 = C29589c.this;
                    c29589c3.f111739t = c29589c3.f111735c.m119010a();
                    C29589c c29589c4 = C29589c.this;
                    c29589c4.f111736d = c29589c4.f111735c.m119012b();
                    AbstractC29614h.f111853f.mo117454a("PingPlugin getErrorData:" + C29589c.this.f111739t);
                    C29589c.this.f111860l = true;
                }
                if (C29688c.m119731c()) {
                }
            } else {
                C29589c.this.f111739t = "No network";
                C29589c.this.f111860l = true;
                C29245h.m117478e(" PingRunnable  error :  断网 返回....");
                if (C29688c.m119731c()) {
                    C29589c.this.f111860l = false;
                    AbstractC29614h.f111853f.mo117460d("pingPlugin NBSThreadExecutor.isExecutorServiceStop()");
                }
            }
            C29245h.m117489p("ping sceneSubject onResponse");
            ((AbstractC29614h) C29589c.this).f111865q.m119063a(C29589c.this.f111857i.f110513a);
        }
    }

    public C29589c(AbstractC29599i abstractC29599i, C29272d c29272d) {
        super(HarvestableType.OBJECT, abstractC29599i, c29272d);
        C29245h.m117478e("PingPlugin 注册ping监听 :");
        this.f111735c = new C29588b();
        this.f111738s = "";
        this.f111736d = "";
        this.f111737r = 56;
        this.f111734b = 3;
        this.f111858j = new C29590f(c29272d.f110516d, (String) this.f111865q.m119067e().get(ConfigurationName.PLUGIN_HOSTNAME_CONTEXT));
        mo118876a(abstractC29599i.m119067e());
    }

    /* renamed from: n */
    private JsonArray m119041n() {
        try {
            C29588b c29588b = this.f111735c;
            if (c29588b != null) {
                return c29588b.m119017g();
            }
        } catch (Throwable th2) {
            AbstractC29614h.f111853f.mo117460d("error getPingData:" + th2.getMessage());
        }
        return new JsonArray();
    }

    /* renamed from: o */
    private int m119042o() {
        try {
            C29588b c29588b = this.f111735c;
            if (c29588b != null) {
                return c29588b.m119014d();
            }
            return 0;
        } catch (Throwable unused) {
            return 0;
        }
    }

    /* renamed from: p */
    private int m119043p() {
        try {
            C29588b c29588b = this.f111735c;
            if (c29588b != null) {
                return c29588b.m119013c();
            }
            return 0;
        } catch (Throwable unused) {
            return 0;
        }
    }

    /* renamed from: q */
    private float m119044q() {
        try {
            C29588b c29588b = this.f111735c;
            if (c29588b != null) {
                return Float.valueOf(c29588b.m119020j()).floatValue();
            }
            return 0.0f;
        } catch (Throwable unused) {
            return 0.0f;
        }
    }

    /* renamed from: r */
    private float m119045r() {
        try {
            C29588b c29588b = this.f111735c;
            if (c29588b != null) {
                return Float.valueOf(c29588b.m119022l()).floatValue();
            }
            return 0.0f;
        } catch (Throwable unused) {
            return 0.0f;
        }
    }

    /* renamed from: s */
    private float m119046s() {
        try {
            C29588b c29588b = this.f111735c;
            if (c29588b != null) {
                return Float.valueOf(c29588b.m119021k()).floatValue();
            }
            return 0.0f;
        } catch (Throwable unused) {
            return 0.0f;
        }
    }

    /* renamed from: t */
    private double m119047t() {
        try {
            C29588b c29588b = this.f111735c;
            if (c29588b == null) {
                return 0.0d;
            }
            String strM119023m = c29588b.m119023m();
            if (strM119023m == null || strM119023m.equals("")) {
                strM119023m = "0";
            }
            return Math.round(Double.valueOf(strM119023m).doubleValue() * 1000.0d) / 1000.0d;
        } catch (Throwable unused) {
            return 0.0d;
        }
    }

    /* renamed from: u */
    private float m119048u() {
        try {
            C29588b c29588b = this.f111735c;
            if (c29588b != null) {
                return c29588b.m119018h();
            }
            return 0.0f;
        } catch (Throwable unused) {
            return 0.0f;
        }
    }

    @Override // com.networkbench.agent.impl.harvest.type.BaseHarvestable, com.networkbench.agent.impl.harvest.type.Harvestable
    public JsonObject asJsonObject() {
        JsonObject jsonObject = new JsonObject();
        String str = this.f111856h;
        if (str == null) {
            str = "";
        }
        jsonObject.add("host", new JsonPrimitive(str));
        String str2 = this.f111736d;
        if (str2 == null) {
            str2 = "";
        }
        jsonObject.add(IjkMediaPlayer.OnNativeInvokeListener.ARG_IP, new JsonPrimitive(str2));
        String str3 = this.f111738s;
        jsonObject.add("dnsserver", new JsonPrimitive(str3 != null ? str3 : ""));
        jsonObject.add("successCount", new JsonPrimitive((Number) Integer.valueOf(m119042o())));
        jsonObject.add("failCount", new JsonPrimitive((Number) Integer.valueOf(m119043p() - m119042o())));
        jsonObject.add("sumTm", new JsonPrimitive((Number) Float.valueOf(m119048u())));
        jsonObject.add("min", new JsonPrimitive((Number) Float.valueOf(m119046s())));
        jsonObject.add("avg", new JsonPrimitive((Number) Float.valueOf(m119044q())));
        jsonObject.add("max", new JsonPrimitive((Number) Float.valueOf(m119045r())));
        jsonObject.add("stddev", new JsonPrimitive((Number) Double.valueOf(m119047t())));
        jsonObject.add("error", new JsonPrimitive(m119027a(this.f111739t)));
        jsonObject.add("data", m119041n());
        JsonObject jsonObject2 = new JsonObject();
        jsonObject2.add("result", jsonObject);
        return jsonObject2;
    }

    @Override // com.networkbench.agent.impl.plugin.AbstractC29614h
    /* renamed from: b */
    public boolean mo118877b() {
        if (!this.f111863o) {
            return true;
        }
        if (!f111732u.m119070a(System.currentTimeMillis())) {
            return false;
        }
        f111732u.m119071b(System.currentTimeMillis());
        return true;
    }

    @Override // com.networkbench.agent.impl.plugin.AbstractC29614h
    /* renamed from: a */
    public void mo118875a() {
        C29688c.m119730a().m119733a(new a());
    }

    @Override // com.networkbench.agent.impl.plugin.AbstractC29614h
    /* renamed from: a */
    public void mo118876a(Map<String, Object> map) {
        AbstractC29614h.f111853f.mo117454a("action.argumentsJson" + this.f111857i.f110516d);
        JSONObject jSONObject = this.f111857i.f110516d;
        if (jSONObject == null) {
            return;
        }
        try {
            this.f111733a = jSONObject;
            this.f111856h = jSONObject.optString("host", "");
        } catch (Throwable unused) {
            this.f111856h = "";
        }
        try {
            int iOptInt = this.f111733a.optInt("count", 3);
            this.f111734b = iOptInt;
            if (iOptInt > 100) {
                this.f111734b = 100;
            }
            if (this.f111734b <= 0) {
                this.f111734b = 3;
            }
        } catch (Throwable unused2) {
            this.f111734b = 3;
        }
        try {
            int iOptInt2 = this.f111733a.optInt(ConfigurationName.PING_PAYLOAD, 56);
            this.f111737r = iOptInt2;
            if (iOptInt2 < 16) {
                this.f111737r = 56;
            }
            if (this.f111737r > 65507) {
                this.f111737r = 65507;
            }
        } catch (Throwable unused3) {
            this.f111737r = 56;
        }
        try {
            this.f111864p = this.f111733a.optInt("execFrequency", 60);
        } catch (Throwable unused4) {
            this.f111864p = 60;
        }
        if (this.f111856h.equals("$host")) {
            this.f111856h = (String) map.get(ConfigurationName.PLUGIN_HOSTNAME_CONTEXT);
        }
    }

    /* renamed from: a */
    public static String m119027a(String str) {
        if (str != null) {
            if (!str.toLowerCase().contains("unknown host") && !str.toLowerCase().contains("unable to resolve host")) {
                if (str.toLowerCase().contains("is unreachable")) {
                    return "timeout";
                }
                str.equals("No network");
                return str;
            }
            return "fail to resolve address";
        }
        return "";
    }
}
