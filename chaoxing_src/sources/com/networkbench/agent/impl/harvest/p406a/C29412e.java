package com.networkbench.agent.impl.harvest.p406a;

import com.networkbench.agent.impl.NBSAgent;
import com.networkbench.agent.impl.data.p394c.C29269a;
import com.networkbench.agent.impl.harvest.HarvestConfiguration;
import com.networkbench.agent.impl.harvest.p409c.AbstractC29433c;
import com.networkbench.agent.impl.p391d.C29243f;
import com.networkbench.agent.impl.p391d.InterfaceC29242e;
import com.networkbench.agent.impl.util.C29705p;
import com.networkbench.agent.impl.util.C29713x;
import com.networkbench.com.google.gson.GsonBuilder;
import com.networkbench.com.google.gson.reflect.TypeToken;
import com.taobao.accs.common.Constants;
import java.net.HttpURLConnection;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.harvest.a.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29412e extends AbstractC29415h {

    /* renamed from: a */
    public static final String f111115a = "SymmetryKey";

    /* renamed from: b */
    public static String f111116b = "";

    /* renamed from: c */
    public static String f111117c = "";

    /* renamed from: f */
    private final InterfaceC29242e f111118f;

    @Override // com.networkbench.agent.impl.harvest.p406a.AbstractC29415h
    /* renamed from: a */
    public String mo118345a() {
        return m118424a("/initMobileApp?version=" + NBSAgent.getHttpDataVersion());
    }

    @Override // com.networkbench.agent.impl.harvest.p406a.AbstractC29415h
    /* renamed from: a */
    public AbstractC29433c mo118344a(String str, AbstractC29433c abstractC29433c) {
        m118422a(abstractC29433c, str);
        return abstractC29433c;
    }

    public C29412e(String str, boolean z11) {
        super(str, z11);
        this.f111118f = C29243f.m117462a();
        m118425b("ConnectionUrl");
    }

    @Override // com.networkbench.agent.impl.harvest.p406a.AbstractC29415h
    /* renamed from: a */
    public void mo118421a(long j11) {
        long jCurrentTimeMillis = System.currentTimeMillis() - j11;
        if (Math.abs(jCurrentTimeMillis) >= 20000) {
            C29705p.m119822v().m119933h(jCurrentTimeMillis);
        } else {
            C29705p.m119822v().m119933h(0L);
        }
    }

    /* renamed from: a */
    public void m118422a(AbstractC29433c abstractC29433c, String str) {
        if (abstractC29433c.m118485e()) {
            try {
                if (C29713x.m120074c(str)) {
                    abstractC29433c.m118473a(TimeUnit.DAYS.toMillis(1L));
                    return;
                } else {
                    abstractC29433c.m118473a(TimeUnit.MINUTES.toMillis(new JSONObject(str).getLong("disabledTimeout")));
                    return;
                }
            } catch (Throwable unused) {
                this.f111118f.mo117454a("init disabledTimeout error:" + str);
                abstractC29433c.m118473a(TimeUnit.DAYS.toMillis(1L));
            }
        }
        if (C29713x.m120074c(str)) {
            return;
        }
        abstractC29433c.m118482d(str);
        synchronized (this) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                String string = jSONObject.getString("status");
                if (string.equals("success")) {
                    abstractC29433c.m118475a(new HarvestConfiguration().parseHarvestConfigFromResult(jSONObject.getJSONObject("result")));
                    abstractC29433c.m118474a(C29269a.m117711a());
                } else if (string.equals("error")) {
                    Map map = (Map) new GsonBuilder().create().fromJson(str, new TypeToken<Map<String, Object>>() { // from class: com.networkbench.agent.impl.harvest.a.e.1
                    }.getType());
                    abstractC29433c.m118480c("error");
                    if (map.get("result") instanceof Map) {
                        Map map2 = (Map) map.get("result");
                        abstractC29433c.m118477b(((Double) map2.get(Constants.KEY_ERROR_CODE)).intValue());
                        abstractC29433c.m118479b(map2.get("errorMessage").toString());
                    }
                    this.f111118f.mo117454a(abstractC29433c.toString());
                }
            } finally {
            }
        }
    }

    @Override // com.networkbench.agent.impl.harvest.p406a.AbstractC29415h
    /* renamed from: b */
    public void mo118347b(HttpURLConnection httpURLConnection) {
    }
}
