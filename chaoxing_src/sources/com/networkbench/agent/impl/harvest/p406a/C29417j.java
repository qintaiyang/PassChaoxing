package com.networkbench.agent.impl.harvest.p406a;

import com.networkbench.agent.impl.NBSAgent;
import com.networkbench.agent.impl.data.p394c.C29269a;
import com.networkbench.agent.impl.harvest.p409c.AbstractC29433c;
import com.networkbench.agent.impl.util.C29705p;
import com.networkbench.agent.impl.util.C29713x;
import com.networkbench.com.google.gson.GsonBuilder;
import com.networkbench.com.google.gson.reflect.TypeToken;
import com.taobao.accs.common.Constants;
import java.net.HttpURLConnection;
import java.util.Map;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.harvest.a.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29417j extends AbstractC29415h {
    @Override // com.networkbench.agent.impl.harvest.p406a.AbstractC29415h
    /* renamed from: a */
    public String mo118345a() {
        return m118431d();
    }

    @Override // com.networkbench.agent.impl.harvest.p406a.AbstractC29415h
    /* renamed from: b */
    public void mo118347b(HttpURLConnection httpURLConnection) {
    }

    /* renamed from: b */
    private void m118430b(String str, AbstractC29433c abstractC29433c) {
        JSONObject jSONObject;
        if (abstractC29433c == null || C29713x.m120074c(str)) {
            return;
        }
        abstractC29433c.m118482d(str);
        synchronized (this) {
            try {
                try {
                    jSONObject = new JSONObject(str);
                } catch (Throwable th2) {
                    this.f111122d.mo117455a("Error while unpacking ExtensionUrl response during connect", th2);
                }
                try {
                    String string = jSONObject.getString("status");
                    if (string.equals("success")) {
                        try {
                            abstractC29433c.m118474a(C29269a.m117711a().m117714a(jSONObject.getJSONObject("result")));
                        } catch (Throwable unused) {
                        }
                    } else if (string.equals("error")) {
                        Map map = (Map) new GsonBuilder().create().fromJson(str, new TypeToken<Map<String, Object>>() { // from class: com.networkbench.agent.impl.harvest.a.j.1
                        }.getType());
                        abstractC29433c.m118480c("error");
                        if (map.get("result") instanceof Map) {
                            Map map2 = (Map) map.get("result");
                            abstractC29433c.m118477b(((Double) map2.get(Constants.KEY_ERROR_CODE)).intValue());
                            abstractC29433c.m118479b(map2.get("errorMessage").toString());
                        }
                        this.f111122d.mo117454a(abstractC29433c.toString());
                    }
                } catch (Throwable unused2) {
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    /* renamed from: d */
    private String m118431d() {
        return m118424a("/getTaskDefs?version=" + NBSAgent.getTaskDataVersion() + "&token=" + C29705p.m119822v().m119834L());
    }

    @Override // com.networkbench.agent.impl.harvest.p406a.AbstractC29415h
    /* renamed from: a */
    public AbstractC29433c mo118344a(String str, AbstractC29433c abstractC29433c) {
        try {
            m118430b(str, abstractC29433c);
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
        return super.mo118344a(str, abstractC29433c);
    }

    public C29417j(String str, boolean z11) {
        super(str, z11);
        m118425b("ExtensionUrl");
    }
}
