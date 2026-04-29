package com.chaoxing.mobile.webapp.jsprotocal.resource;

import android.app.Activity;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.p295ui.WebClient;
import com.fanzhou.util.C26117w;
import java.util.Iterator;
import java.util.List;
import me.C37736a;
import org.json.JSONException;
import org.json.JSONObject;
import p1161zl.C41949b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_APP_SUBSCRIPTION_STATUS")
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.resource.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23158a extends AbstractC22898a {
    /* renamed from: G */
    public boolean m92934G(String appId, boolean isAppId) {
        List<String> listM169843f = C41949b.m169838g(this.f84530a).m169843f();
        if (listM169843f != null && !listM169843f.isEmpty()) {
            Iterator<String> it = listM169843f.iterator();
            while (it.hasNext()) {
                C37736a c37736aM155211o = C37736a.m155211o(m91909j(), it.next());
                if (isAppId ? c37736aM155211o.m155223s(appId, AccountManager.m97946E().m97969F().getUid(), AccountManager.m97946E().m97969F().getFid()) : c37736aM155211o.m155224t(appId, AccountManager.m97946E().m97969F().getUid(), AccountManager.m97946E().m97969F().getFid())) {
                    return true;
                }
            }
        }
        return false;
    }

    public C23158a(Activity activity, WebClient webClient) {
        super(activity, webClient);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: H */
    public void m92935H(String str) {
        int iM92934G;
        if (!C26117w.m106867s(str)) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                String strOptString = jSONObject.optString("appid");
                if (C26117w.m106867s(strOptString)) {
                    String strOptString2 = jSONObject.optString("appurl");
                    if (C26117w.m106867s(strOptString2)) {
                        return;
                    } else {
                        iM92934G = m92934G(strOptString2, false);
                    }
                } else {
                    iM92934G = m92934G(strOptString, true);
                }
                try {
                    jSONObject.put("status", iM92934G);
                    m91917r(m91911l(), jSONObject.toString());
                } catch (JSONException e11) {
                    e11.printStackTrace();
                }
            } catch (JSONException e12) {
                e12.printStackTrace();
            }
        }
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        m92935H(value);
    }
}
