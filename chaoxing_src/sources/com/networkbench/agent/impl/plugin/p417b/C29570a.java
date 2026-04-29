package com.networkbench.agent.impl.plugin.p417b;

import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import com.networkbench.agent.impl.data.p394c.C29272d;
import com.networkbench.agent.impl.harvest.ConfigurationName;
import com.networkbench.agent.impl.harvest.type.HarvestableType;
import com.networkbench.agent.impl.p391d.C29245h;
import com.networkbench.agent.impl.plugin.AbstractC29614h;
import com.networkbench.agent.impl.plugin.p421f.AbstractC29599i;
import com.networkbench.agent.impl.plugin.p421f.C29600j;
import com.networkbench.agent.impl.util.C29682ag;
import com.networkbench.agent.impl.util.C29705p;
import com.networkbench.agent.impl.util.C29709t;
import com.networkbench.agent.impl.util.p430b.C29688c;
import com.networkbench.com.google.gson.JsonArray;
import com.networkbench.com.google.gson.JsonObject;
import com.networkbench.com.google.gson.JsonPrimitive;
import com.taobao.accs.utl.BaseMonitor;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.plugin.b.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29570a extends AbstractC29614h {

    /* renamed from: s */
    private static C29600j f111597s = new C29600j();

    /* renamed from: a */
    HashMap<String, String> f111598a;

    /* renamed from: b */
    JSONObject f111599b;

    /* renamed from: c */
    private String f111600c;

    /* renamed from: d */
    private int f111601d;

    /* renamed from: e */
    private C29571b f111602e;

    /* renamed from: r */
    private JSONArray f111603r;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.networkbench.agent.impl.plugin.b.a$a */
    public class a implements Runnable {
        /* JADX WARN: Removed duplicated region for block: B:8:0x0041  */
        @Override // java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void run() {
            try {
                C29570a.this.f111602e = new C29571b(C29570a.this.f111600c, C29570a.this.f111601d);
            } catch (Throwable th2) {
                try {
                    AbstractC29614h.f111853f.mo117461e("DownloadPlugin error: " + th2.getMessage());
                    C29570a c29570a = C29570a.this;
                    c29570a.f111860l = true;
                    if (c29570a.f111602e != null) {
                        C29570a.this.f111602e.f111607a = th2.getMessage();
                    }
                    if (th2 instanceof InterruptedException) {
                        C29570a.this.f111860l = false;
                    }
                    if (C29688c.m119731c()) {
                    }
                } catch (Throwable th3) {
                    if (C29688c.m119731c()) {
                        C29570a.this.f111860l = false;
                    }
                    ((AbstractC29614h) C29570a.this).f111865q.m119063a(C29570a.this.f111857i.f110513a);
                    throw th3;
                }
            }
            if (C29709t.m120038a(C29705p.m119822v().m119833K())) {
                if (!TextUtils.isEmpty(C29570a.this.f111600c)) {
                    C29570a.this.f111602e.m118912a();
                    C29570a.this.f111860l = true;
                }
                if (C29688c.m119731c()) {
                }
            } else {
                C29570a.this.f111602e.f111607a = "No network";
                C29570a.this.f111860l = true;
                C29245h.m117478e(" DownloadRunnable  error :  断网 返回....");
                if (C29688c.m119731c()) {
                    C29570a.this.f111860l = false;
                }
            }
            ((AbstractC29614h) C29570a.this).f111865q.m119063a(C29570a.this.f111857i.f110513a);
        }

        public a() {
        }
    }

    @Override // com.networkbench.agent.impl.plugin.AbstractC29614h
    /* renamed from: f */
    public boolean mo118878f() {
        return true;
    }

    public C29570a(AbstractC29599i abstractC29599i, C29272d c29272d) {
        super(HarvestableType.OBJECT, abstractC29599i, c29272d);
        this.f111601d = 5;
        this.f111598a = new HashMap<>();
        mo118876a(abstractC29599i.m119067e());
    }

    @Override // com.networkbench.agent.impl.harvest.type.BaseHarvestable, com.networkbench.agent.impl.harvest.type.Harvestable
    public JsonObject asJsonObject() {
        JsonArray jsonArray = new JsonArray();
        if (this.f111603r != null) {
            for (int i11 = 0; i11 < this.f111603r.length(); i11++) {
                String strValueOf = String.valueOf(this.f111603r.opt(i11));
                if (this.f111602e.f111616j.containsKey(strValueOf)) {
                    this.f111598a.put(strValueOf, this.f111602e.f111616j.get(strValueOf).get(0));
                }
                jsonArray.add(new JsonPrimitive(strValueOf));
            }
        }
        JsonObject jsonObject = new JsonObject();
        jsonObject.add("url", new JsonPrimitive(this.f111600c));
        jsonObject.add("host", new JsonPrimitive(this.f111602e.f111611e));
        String str = this.f111602e.f111610d;
        if (str == null) {
            str = "";
        }
        jsonObject.add(IjkMediaPlayer.OnNativeInvokeListener.ARG_IP, new JsonPrimitive(str));
        String str2 = this.f111602e.f111609c;
        if (str2 == null) {
            str2 = "";
        }
        jsonObject.add("cname", new JsonPrimitive(str2));
        jsonObject.add(BaseMonitor.COUNT_POINT_DNS, new JsonPrimitive((Number) Long.valueOf(this.f111602e.f111612f)));
        jsonObject.add("connect", new JsonPrimitive((Number) Integer.valueOf(this.f111602e.f111615i)));
        C29571b c29571b = this.f111602e;
        jsonObject.add("total", new JsonPrimitive((Number) Long.valueOf(c29571b == null ? 0L : c29571b.f111608b)));
        jsonObject.add("size", new JsonPrimitive((Number) Integer.valueOf(this.f111602e.f111613g)));
        C29571b c29571b2 = this.f111602e;
        jsonObject.add(NotificationCompat.CATEGORY_ERROR, new JsonPrimitive(c29571b2 != null ? c29571b2.f111607a : ""));
        jsonObject.add(ConfigurationName.DOWNLOAD_RSHEAD, C29682ag.m119638d(this.f111598a));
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
        if (!f111597s.m119070a(System.currentTimeMillis())) {
            return false;
        }
        f111597s.m119071b(System.currentTimeMillis());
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
        try {
            JSONObject jSONObject = this.f111857i.f110516d;
            this.f111599b = jSONObject;
            try {
                this.f111600c = jSONObject.optString("url");
            } catch (Throwable unused) {
                this.f111860l = false;
            }
            this.f111601d = this.f111599b.optInt(ConfigurationName.DOWNLOAD_SIZE_LIMIT, 5);
            try {
                this.f111603r = this.f111599b.optJSONArray(ConfigurationName.DOWNLOAD_RSHEAD);
            } catch (Throwable unused2) {
                this.f111603r = null;
            }
            try {
                this.f111864p = this.f111599b.optInt("execFrequency", 60);
            } catch (Throwable unused3) {
                this.f111864p = 60;
            }
        } catch (Throwable unused4) {
        }
    }
}
