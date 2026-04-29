package com.networkbench.agent.impl.harvest.p409c;

import com.networkbench.agent.impl.data.p394c.C29269a;
import com.networkbench.agent.impl.p391d.C29245h;
import com.networkbench.agent.impl.util.C29713x;
import com.taobao.accs.common.Constants;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.harvest.c.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29431a extends AbstractC29433c {

    /* renamed from: a */
    Map<String, Object> f111177a;

    @Override // com.networkbench.agent.impl.harvest.p409c.AbstractC29433c
    /* renamed from: a */
    public void mo118470a(String str) throws Exception {
        if (m118485e()) {
            try {
                if (C29713x.m120074c(str)) {
                    m118473a(TimeUnit.DAYS.toMillis(1L));
                }
                m118473a(TimeUnit.MINUTES.toMillis(new JSONObject(str).getLong("disabledTimeout")));
                return;
            } catch (Throwable unused) {
                C29245h.m117490q("parseResult disabledTimeout error:" + str);
                try {
                    m118473a(TimeUnit.DAYS.toMillis(1L));
                    return;
                } catch (Throwable unused2) {
                    C29245h.m117490q("setDisabledTime disabledTimeout error:" + str);
                    return;
                }
            }
        }
        if (str != null) {
            Map<String, Object> mapM118484e = m118484e(str);
            if (mapM118484e != null && mapM118484e.size() != 0) {
                String str2 = (String) mapM118484e.get("status");
                this.f111179c = str2;
                if ("success".equals(str2)) {
                    if (mapM118484e.containsKey("result")) {
                        this.f111177a = (Map) mapM118484e.get("result");
                        try {
                            m118474a(C29269a.m117711a().m117714a(new JSONObject(str).getJSONObject("result")));
                            return;
                        } catch (Throwable unused3) {
                            return;
                        }
                    }
                    return;
                }
                if ("error".equals(this.f111179c) && (mapM118484e.get("result") instanceof Map)) {
                    Map map = (Map) mapM118484e.get("result");
                    this.f111180d = ((Double) map.get(Constants.KEY_ERROR_CODE)).intValue();
                    this.f111181e = map.get("errorMessage").toString();
                    return;
                }
                return;
            }
            return;
        }
        throw new IllegalArgumentException("parseResult result is null");
    }
}
