package com.networkbench.agent.impl.harvest.p406a;

import android.text.TextUtils;
import com.networkbench.agent.impl.NBSAgent;
import com.networkbench.agent.impl.harvest.HarvestConfiguration;
import com.networkbench.agent.impl.harvest.p409c.AbstractC29433c;
import com.networkbench.agent.impl.util.C29705p;
import com.networkbench.com.google.gson.GsonBuilder;
import com.networkbench.com.google.gson.reflect.TypeToken;
import com.taobao.accs.common.Constants;
import java.net.HttpURLConnection;
import java.util.Map;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.harvest.a.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29416i extends AbstractC29415h {
    @Override // com.networkbench.agent.impl.harvest.p406a.AbstractC29415h
    /* renamed from: a */
    public String mo118345a() {
        return m118428d();
    }

    /* renamed from: d */
    private String m118428d() {
        return m118424a("/reportTaskData?version=" + NBSAgent.getTaskDataVersion() + "&token=" + C29705p.m119822v().m119834L());
    }

    @Override // com.networkbench.agent.impl.harvest.p406a.AbstractC29415h
    /* renamed from: a */
    public AbstractC29433c mo118344a(String str, AbstractC29433c abstractC29433c) {
        abstractC29433c.m118472a(0);
        m118429a(abstractC29433c, str);
        return abstractC29433c;
    }

    public C29416i(String str, boolean z11) {
        super(str, z11);
        m118425b("ExtensionSendUrl");
    }

    /* renamed from: a */
    public void m118429a(AbstractC29433c abstractC29433c, String str) {
        if (abstractC29433c == null || TextUtils.isEmpty(str)) {
            return;
        }
        abstractC29433c.m118482d(str);
        synchronized (this) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                String string = jSONObject.getString("status");
                if (string.equals("success")) {
                    abstractC29433c.m118475a(new HarvestConfiguration().parseHarvestConfigFromResult(jSONObject.getJSONObject("result")));
                } else if (string.equals("error")) {
                    Map map = (Map) new GsonBuilder().create().fromJson(str, new TypeToken<Map<String, Object>>() { // from class: com.networkbench.agent.impl.harvest.a.i.1
                    }.getType());
                    abstractC29433c.m118480c("error");
                    if (map.get("result") instanceof Map) {
                        Map map2 = (Map) map.get("result");
                        abstractC29433c.m118477b(((Double) map2.get(Constants.KEY_ERROR_CODE)).intValue());
                        abstractC29433c.m118479b(map2.get("errorMessage").toString());
                    }
                    this.f111122d.mo117454a(abstractC29433c.toString());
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
