package com.networkbench.agent.impl.plugin;

import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import com.networkbench.agent.impl.data.p394c.C29272d;
import com.networkbench.agent.impl.harvest.ConfigurationName;
import com.networkbench.agent.impl.harvest.type.HarvestableType;
import com.networkbench.agent.impl.p391d.C29245h;
import com.networkbench.agent.impl.plugin.p421f.AbstractC29599i;
import com.networkbench.agent.impl.plugin.p421f.C29600j;
import com.networkbench.agent.impl.plugin.p422g.p423a.C29608b;
import com.networkbench.agent.impl.plugin.p422g.p423a.C29612f;
import com.networkbench.agent.impl.plugin.p422g.p423a.p424a.C29606c;
import com.networkbench.agent.impl.util.C29682ag;
import com.networkbench.agent.impl.util.C29705p;
import com.networkbench.agent.impl.util.C29709t;
import com.networkbench.agent.impl.util.p430b.C29688c;
import com.networkbench.com.google.gson.JsonObject;
import com.networkbench.com.google.gson.JsonPrimitive;
import java.util.Map;
import org.json.JSONObject;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.plugin.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29569b extends AbstractC29614h {

    /* renamed from: r */
    private static C29600j f111590r = new C29600j();

    /* renamed from: a */
    String f111591a;

    /* renamed from: b */
    String f111592b;

    /* renamed from: c */
    String f111593c;

    /* renamed from: d */
    long f111594d;

    /* renamed from: e */
    JSONObject f111595e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.networkbench.agent.impl.plugin.b$a */
    public class a implements Runnable {
        /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
        @Override // java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void run() {
            try {
            } catch (Throwable th2) {
                try {
                    if (th2 instanceof InterruptedException) {
                        C29569b.this.f111860l = false;
                    } else {
                        C29569b.this.f111593c = th2.getMessage();
                        C29569b.this.f111860l = true;
                        C29245h.m117490q("DnsRunnable   has an error : " + th2.getMessage());
                    }
                    if (C29688c.m119731c()) {
                    }
                } catch (Throwable th3) {
                    if (C29688c.m119731c()) {
                        C29569b.this.f111860l = false;
                    }
                    C29569b c29569b = C29569b.this;
                    c29569b.f111865q.m119063a(c29569b.f111857i.f110513a);
                    throw th3;
                }
            }
            if (C29709t.m120038a(C29705p.m119822v().m119833K())) {
                if (!TextUtils.isEmpty(C29569b.this.f111856h) && !C29682ag.m119675m(C29569b.this.f111856h)) {
                    C29608b.m119111a(C29569b.this.f111856h, new C29612f(), new C29608b.a() { // from class: com.networkbench.agent.impl.plugin.b.a.1
                        @Override // com.networkbench.agent.impl.plugin.p422g.p423a.C29608b.a
                        /* renamed from: a */
                        public void mo118906a(C29608b.b bVar) {
                            C29569b c29569b2 = C29569b.this;
                            String str = bVar.f111831d;
                            c29569b2.f111593c = str;
                            C29606c[] c29606cArr = bVar.f111830c;
                            if (c29606cArr == null) {
                                c29569b2.f111593c = str;
                                return;
                            }
                            for (C29606c c29606c : c29606cArr) {
                                if (c29606c.f111819d == 1 && TextUtils.isEmpty(C29569b.this.f111592b)) {
                                    C29569b c29569b3 = C29569b.this;
                                    c29569b3.f111592b = c29606c.f111818c;
                                    c29569b3.f111594d = bVar.f111829b;
                                }
                                if (c29606c.f111819d == 5) {
                                    C29569b.this.f111591a = c29606c.f111818c;
                                }
                            }
                        }
                    });
                    AbstractC29614h.f111853f.mo117454a("dns plugin dnsHostName:" + C29569b.this.f111856h + "  cname:" + C29569b.this.f111591a + ", ip:" + C29569b.this.f111592b + ", dnsTime:" + C29569b.this.f111594d + ", errorDesc:" + C29569b.this.f111593c);
                    C29569b.this.f111860l = true;
                }
                if (C29688c.m119731c()) {
                }
            } else {
                C29569b c29569b2 = C29569b.this;
                c29569b2.f111593c = "No network";
                c29569b2.f111860l = true;
                C29245h.m117478e(" DnsRunnable  error :  断网 返回....");
                if (C29688c.m119731c()) {
                    C29569b.this.f111860l = false;
                }
            }
            C29569b c29569b3 = C29569b.this;
            c29569b3.f111865q.m119063a(c29569b3.f111857i.f110513a);
        }

        public a() {
        }
    }

    @Override // com.networkbench.agent.impl.plugin.AbstractC29614h
    /* renamed from: a */
    public void mo118875a() {
        C29688c.m119730a().m119733a(new a());
    }

    public C29569b(AbstractC29599i abstractC29599i, C29272d c29272d) {
        super(HarvestableType.OBJECT, abstractC29599i, c29272d);
        try {
            this.f111591a = "";
            this.f111592b = "";
            this.f111593c = "";
            this.f111858j = new C29590f(c29272d.f110516d, (String) this.f111865q.m119067e().get(ConfigurationName.PLUGIN_HOSTNAME_CONTEXT));
            mo118876a(abstractC29599i.m119067e());
        } catch (Throwable unused) {
        }
    }

    @Override // com.networkbench.agent.impl.plugin.AbstractC29614h
    /* renamed from: a */
    public void mo118876a(Map<String, Object> map) {
        try {
            JSONObject jSONObject = this.f111857i.f110516d;
            this.f111595e = jSONObject;
            String strOptString = jSONObject.optString("host");
            this.f111856h = strOptString;
            if (strOptString.equals("$host")) {
                this.f111856h = (String) this.f111865q.m119067e().get(ConfigurationName.PLUGIN_HOSTNAME_CONTEXT);
            }
        } catch (Throwable unused) {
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
        JsonObject jsonObject2 = new JsonObject();
        String str2 = this.f111856h;
        if (str2 == null) {
            str2 = "";
        }
        jsonObject2.add("host", new JsonPrimitive(str2));
        String str3 = this.f111592b;
        if (str3 == null) {
            str3 = "";
        }
        jsonObject2.add(IjkMediaPlayer.OnNativeInvokeListener.ARG_IP, new JsonPrimitive(str3));
        String str4 = this.f111591a;
        if (str4 == null) {
            str4 = "";
        }
        jsonObject2.add("cname", new JsonPrimitive(str4));
        jsonObject2.add("tm", new JsonPrimitive((Number) Long.valueOf(this.f111594d)));
        String str5 = this.f111593c;
        jsonObject2.add(NotificationCompat.CATEGORY_ERROR, new JsonPrimitive(str5 != null ? str5 : ""));
        JsonObject jsonObject3 = new JsonObject();
        jsonObject3.add("result", jsonObject2);
        return jsonObject3;
    }

    @Override // com.networkbench.agent.impl.plugin.AbstractC29614h
    /* renamed from: b */
    public boolean mo118877b() {
        if (!this.f111863o) {
            return true;
        }
        if (!f111590r.m119070a(System.currentTimeMillis())) {
            return false;
        }
        f111590r.m119071b(System.currentTimeMillis());
        return true;
    }
}
