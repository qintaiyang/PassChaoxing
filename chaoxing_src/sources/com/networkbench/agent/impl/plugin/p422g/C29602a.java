package com.networkbench.agent.impl.plugin.p422g;

import android.text.TextUtils;
import com.networkbench.agent.impl.data.p394c.C29272d;
import com.networkbench.agent.impl.harvest.ConfigurationName;
import com.networkbench.agent.impl.harvest.type.HarvestableType;
import com.networkbench.agent.impl.p391d.C29245h;
import com.networkbench.agent.impl.plugin.AbstractC29614h;
import com.networkbench.agent.impl.plugin.C29590f;
import com.networkbench.agent.impl.plugin.p421f.AbstractC29599i;
import com.networkbench.agent.impl.plugin.p421f.C29600j;
import com.networkbench.agent.impl.plugin.p422g.p423a.C29608b;
import com.networkbench.agent.impl.plugin.p422g.p423a.C29611e;
import com.networkbench.agent.impl.plugin.p422g.p423a.C29612f;
import com.networkbench.agent.impl.plugin.p422g.p423a.p424a.C29606c;
import com.networkbench.agent.impl.util.C29682ag;
import com.networkbench.agent.impl.util.C29705p;
import com.networkbench.agent.impl.util.C29709t;
import com.networkbench.agent.impl.util.p430b.C29688c;
import com.networkbench.com.google.gson.JsonObject;
import com.networkbench.com.google.gson.JsonPrimitive;
import java.io.IOException;
import java.net.InetAddress;
import java.util.Map;
import org.json.JSONObject;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.plugin.g.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29602a extends AbstractC29614h {

    /* renamed from: e */
    private static final int f111772e = 1;

    /* renamed from: r */
    private static final String f111773r = "80";

    /* renamed from: y */
    private static C29600j f111774y = new C29600j();

    /* renamed from: a */
    JSONObject f111775a;

    /* renamed from: b */
    private int f111776b;

    /* renamed from: c */
    private String f111777c;

    /* renamed from: d */
    private String f111778d;

    /* renamed from: s */
    private int f111779s;

    /* renamed from: t */
    private int f111780t;

    /* renamed from: u */
    private int f111781u;

    /* renamed from: v */
    private float f111782v;

    /* renamed from: w */
    private String f111783w;

    /* renamed from: x */
    private String f111784x;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.networkbench.agent.impl.plugin.g.a$a */
    public class a implements Runnable {
        @Override // java.lang.Runnable
        public void run() {
            try {
            } catch (Throwable th2) {
                try {
                    if (th2 instanceof InterruptedException) {
                        C29602a.this.f111860l = false;
                    }
                    if (th2 instanceof IOException) {
                        C29602a.this.f111783w = th2.getMessage();
                        C29602a.this.f111860l = true;
                        AbstractC29614h.f111853f.mo117460d("tpPlugin errorDesc: " + C29602a.this.f111783w + ", isEndSuccess:" + C29602a.this.f111860l);
                    }
                    AbstractC29614h.f111853f.mo117455a("PingRunnable error: ", th2);
                    if (C29688c.m119731c()) {
                    }
                } catch (Throwable th3) {
                    if (C29688c.m119731c()) {
                        C29602a.this.f111860l = false;
                    }
                    ((AbstractC29614h) C29602a.this).f111865q.m119063a(C29602a.this.f111857i.f110513a);
                    throw th3;
                }
            }
            if (!C29709t.m120038a(C29705p.m119822v().m119833K())) {
                C29602a.this.f111783w = "No network";
                C29602a.this.f111860l = true;
                C29245h.m117478e(" TcpPingRunnable  error :  断网 返回....");
                if (C29688c.m119731c()) {
                    C29602a.this.f111860l = false;
                }
                ((AbstractC29614h) C29602a.this).f111865q.m119063a(C29602a.this.f111857i.f110513a);
                return;
            }
            if (!TextUtils.isEmpty(C29602a.this.f111856h)) {
                InetAddress.getByName(C29602a.this.f111856h);
                C29602a c29602a = C29602a.this;
                c29602a.f111784x = c29602a.m119124a(C29705p.m119822v().m119833K());
                AbstractC29614h.f111853f.mo117454a("tcpping dnsServer:" + C29602a.this.f111784x);
                C29602a c29602a2 = C29602a.this;
                C29611e.m119115a(c29602a2.f111856h, c29602a2.f111779s, C29602a.this.f111776b, new C29612f(), new C29611e.a() { // from class: com.networkbench.agent.impl.plugin.g.a.a.1
                    @Override // com.networkbench.agent.impl.plugin.p422g.p423a.C29611e.a
                    /* renamed from: a */
                    public void mo119094a(C29611e.b bVar) {
                        if (bVar == null) {
                            C29602a.this.f111860l = false;
                            return;
                        }
                        AbstractC29614h.f111853f.mo117454a("tcpping complete result:" + bVar.toString());
                        C29602a.this.f111777c = bVar.f111844b;
                        C29602a.this.f111780t = bVar.f111849g - bVar.f111850h;
                        C29602a.this.f111781u = bVar.f111850h;
                        C29602a.this.f111782v = bVar.f111847e;
                        C29602a.this.f111783w = bVar.f111851i;
                    }
                });
                if (C29682ag.m119675m(C29602a.this.f111856h)) {
                    C29602a.this.f111778d = "";
                } else {
                    try {
                        C29608b.m119111a(C29602a.this.f111856h, new C29612f(), new C29608b.a() { // from class: com.networkbench.agent.impl.plugin.g.a.a.2
                            @Override // com.networkbench.agent.impl.plugin.p422g.p423a.C29608b.a
                            /* renamed from: a */
                            public void mo118906a(C29608b.b bVar) {
                                C29606c[] c29606cArr;
                                if (bVar == null || (c29606cArr = bVar.f111830c) == null) {
                                    C29602a.this.f111860l = false;
                                    return;
                                }
                                for (C29606c c29606c : c29606cArr) {
                                    if (c29606c.f111819d == 5) {
                                        C29602a.this.f111778d = c29606c.f111818c;
                                    }
                                }
                            }
                        });
                    } catch (Throwable unused) {
                        C29602a.this.f111778d = "";
                    }
                }
                C29602a.this.f111860l = true;
            }
            if (C29688c.m119731c()) {
                C29602a.this.f111860l = false;
            }
            ((AbstractC29614h) C29602a.this).f111865q.m119063a(C29602a.this.f111857i.f110513a);
        }

        public a() {
        }
    }

    public C29602a(AbstractC29599i abstractC29599i, C29272d c29272d) {
        super(HarvestableType.OBJECT, abstractC29599i, c29272d);
        this.f111779s = 80;
        this.f111783w = "";
        this.f111858j = new C29590f(c29272d.f110516d, (String) this.f111865q.m119067e().get(ConfigurationName.PLUGIN_HOSTNAME_CONTEXT));
        mo118876a(abstractC29599i.m119067e());
    }

    @Override // com.networkbench.agent.impl.harvest.type.BaseHarvestable, com.networkbench.agent.impl.harvest.type.Harvestable
    public JsonObject asJsonObject() {
        JsonObject jsonObject = new JsonObject();
        try {
            JsonObject jsonObject2 = new JsonObject();
            String str = this.f111856h;
            String str2 = "";
            if (str == null) {
                str = "";
            }
            jsonObject2.add("host", new JsonPrimitive(str));
            jsonObject2.add("port", new JsonPrimitive(String.valueOf(this.f111779s)));
            String str3 = this.f111777c;
            if (str3 == null) {
                str3 = "";
            }
            jsonObject2.add(IjkMediaPlayer.OnNativeInvokeListener.ARG_IP, new JsonPrimitive(str3));
            String str4 = this.f111784x;
            if (str4 == null) {
                str4 = "";
            }
            jsonObject2.add("dnsserver", new JsonPrimitive(str4));
            String str5 = this.f111778d;
            if (str5 != null) {
                str2 = str5;
            }
            jsonObject2.add("cname", new JsonPrimitive(str2));
            jsonObject2.add("successCount", new JsonPrimitive((Number) Integer.valueOf(this.f111780t)));
            jsonObject2.add("failCount", new JsonPrimitive((Number) Integer.valueOf(this.f111781u)));
            jsonObject2.add("sumTm", new JsonPrimitive((Number) Float.valueOf(this.f111782v)));
            jsonObject2.add("error", new JsonPrimitive(m119077a(this.f111783w)));
            jsonObject.add("result", jsonObject2);
            return jsonObject;
        } catch (Throwable th2) {
            AbstractC29614h.f111853f.mo117460d("tcpPlugin asJsonObject error:" + th2.getMessage());
            return jsonObject;
        }
    }

    @Override // com.networkbench.agent.impl.plugin.AbstractC29614h
    /* renamed from: b */
    public boolean mo118877b() {
        if (!this.f111863o) {
            return true;
        }
        if (!f111774y.m119070a(System.currentTimeMillis())) {
            return false;
        }
        f111774y.m119071b(System.currentTimeMillis());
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
        JSONObject jSONObject = this.f111857i.f110516d;
        if (jSONObject == null) {
            return;
        }
        try {
            this.f111775a = jSONObject;
            this.f111856h = jSONObject.optString("host", "");
        } catch (Throwable unused) {
            this.f111856h = "";
        }
        try {
            this.f111864p = this.f111775a.optInt("execFrequency", 60);
        } catch (Throwable unused2) {
            this.f111864p = 60;
        }
        try {
            this.f111776b = this.f111775a.optInt(ConfigurationName.TCP_PING_REPEAT, 1);
        } catch (Throwable unused3) {
            this.f111776b = 1;
        }
        if (this.f111856h.equals("$host")) {
            this.f111856h = (String) map.get(ConfigurationName.PLUGIN_HOSTNAME_CONTEXT);
        }
        if (this.f111775a.optString("port").equals("$port")) {
            Object obj = map.get("port");
            if (obj != null) {
                this.f111779s = ((Integer) obj).intValue();
                return;
            }
            return;
        }
        try {
            this.f111779s = Integer.parseInt(this.f111775a.optString("port", f111773r));
        } catch (Throwable unused4) {
            this.f111779s = 80;
        }
    }

    /* renamed from: a */
    public static String m119077a(String str) {
        AbstractC29614h.f111853f.mo117454a("getErrrData raw errorDesc:" + str);
        if (str != null) {
            if (!str.toLowerCase().contains("unknown host") && !str.toLowerCase().contains("unable to resolve host")) {
                if (!str.toLowerCase().contains("is unreachable") && !str.toLowerCase().contains("failed to connect to")) {
                    if (str.equals("No network")) {
                        return str;
                    }
                    if (!str.equals("")) {
                    }
                }
                return "timeout";
            }
            return "fail to resolve address";
        }
        return "";
    }
}
