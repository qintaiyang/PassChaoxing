package com.networkbench.agent.impl.harvest.p406a;

import com.networkbench.agent.impl.harvest.HarvestConnection;
import com.networkbench.agent.impl.harvest.p409c.AbstractC29433c;
import com.networkbench.agent.impl.util.C29677ab;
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
/* renamed from: com.networkbench.agent.impl.harvest.a.n */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29421n extends AbstractC29415h {

    /* renamed from: a */
    private static final String f111141a = "Date";

    /* renamed from: c */
    private void m118445c(String str) {
        if (C29713x.m120074c(str)) {
            return;
        }
        new C29677ab(C29705p.m119822v().m119833K()).m119477a(HarvestConnection.INIT_SP_TAG, str);
    }

    @Override // com.networkbench.agent.impl.harvest.p406a.AbstractC29415h
    /* renamed from: a */
    public String mo118345a() {
        return m118424a("/getMobileRedirectHost");
    }

    @Override // com.networkbench.agent.impl.harvest.p406a.AbstractC29415h
    /* renamed from: b */
    public void mo118347b(HttpURLConnection httpURLConnection) {
    }

    /* renamed from: b */
    private void m118444b(AbstractC29433c abstractC29433c, Map<String, Object> map) {
        abstractC29433c.m118480c("error");
        if (map.get("result") instanceof Map) {
            Map map2 = (Map) map.get("result");
            abstractC29433c.m118477b(((Double) map2.get(Constants.KEY_ERROR_CODE)).intValue());
            abstractC29433c.m118479b(map2.get("errorMessage").toString());
        }
    }

    @Override // com.networkbench.agent.impl.harvest.p406a.AbstractC29415h
    /* renamed from: a */
    public AbstractC29433c mo118344a(String str, AbstractC29433c abstractC29433c) {
        try {
            m118441a(abstractC29433c, str);
            return abstractC29433c;
        } catch (Exception e11) {
            this.f111122d.mo117455a("error redirect getHarvestResponse", e11);
            return abstractC29433c;
        }
    }

    public C29421n(String str, boolean z11) {
        super(str, z11);
        m118425b("RedirectUrl");
    }

    /* renamed from: a */
    private void m118441a(AbstractC29433c abstractC29433c, String str) {
        abstractC29433c.m118482d(str);
        this.f111122d.mo117454a("RedirectUrl:" + str);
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
                this.f111122d.mo117454a("init disabledTimeout error:" + str);
                try {
                    abstractC29433c.m118473a(TimeUnit.DAYS.toMillis(1L));
                } catch (Throwable unused2) {
                    this.f111122d.mo117454a("setDisabledTime disabledTimeout error:" + str);
                }
            }
        }
        Map<String, Object> map = (Map) new GsonBuilder().create().fromJson(str, new TypeToken<Map<String, Object>>() { // from class: com.networkbench.agent.impl.harvest.a.n.1
        }.getType());
        if (map != null && map.size() != 0) {
            String str2 = (String) map.get("status");
            if ("success".equals(str2)) {
                m118445c(str);
                m118442a(abstractC29433c, map);
                return;
            } else {
                if ("error".equals(str2)) {
                    m118444b(abstractC29433c, map);
                    return;
                }
                return;
            }
        }
        this.f111122d.mo117454a("Failed to retrieve collector response: cause responseResult is null");
    }

    @Override // com.networkbench.agent.impl.harvest.p406a.AbstractC29415h
    /* renamed from: c */
    public void mo118427c(HttpURLConnection httpURLConnection) {
        if (httpURLConnection.getHeaderField("Date") != null) {
            C29420m.m118433a().m118437a(httpURLConnection.getHeaderField("Date"));
        }
    }

    /* renamed from: a */
    private void m118442a(AbstractC29433c abstractC29433c, Map<String, Object> map) {
        abstractC29433c.m118480c("success");
        this.f111122d.mo117454a("result content:" + map.get("result"));
        abstractC29433c.m118479b(map.containsKey("result") ? map.get("result").toString() : "");
        m118443a(map);
    }

    /* renamed from: a */
    private void m118443a(Map<String, Object> map) {
        C29420m.m118433a().m118438a(map);
    }
}
