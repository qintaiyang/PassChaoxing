package com.chaoxing.mobile.webapp.jsprotocal.resource;

import android.app.Activity;
import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import com.chaoxing.mobile.recent.C20745m;
import com.chaoxing.mobile.resource.Resource;
import com.chaoxing.mobile.resource.p246ui.ResourceLog;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.p295ui.WebClient;
import com.fanzhou.util.C26117w;
import ml.C37771h;
import org.json.JSONObject;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_TOP_RECENT_RECORD")
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.resource.z */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23184z extends AbstractC22898a {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.resource.z$a */
    public class a implements InterfaceC40499d<String> {
        public a() {
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(String s11) {
            if (!C26117w.m106867s(s11)) {
                C23184z.this.m91916q(s11);
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
        }
    }

    /* renamed from: H */
    public final Resource m92990H(JSONObject jsonObject) {
        try {
            String strOptString = jsonObject.optString("key");
            String strOptString2 = jsonObject.optString("cataid");
            int iOptInt = jsonObject.optInt("topsign");
            String strOptString3 = jsonObject.optString("content");
            Resource resource = new Resource();
            resource.setCataid(strOptString2);
            resource.setKey(strOptString);
            resource.setTopsign(iOptInt);
            resource.setContent(strOptString3);
            return resource;
        } catch (Exception e11) {
            e11.printStackTrace();
            return null;
        }
    }

    public C23184z(Activity activity, WebClient webClient) {
        super(activity, webClient);
    }

    /* renamed from: G */
    public static /* synthetic */ String m92989G(C23184z c23184z, String str) throws Throwable {
        c23184z.getClass();
        try {
            JSONObject jSONObject = new JSONObject(str);
            Resource resourceM92990H = c23184z.m92990H(jSONObject);
            if (resourceM92990H == null) {
                return null;
            }
            if (resourceM92990H.getTopsign() > 0) {
                resourceM92990H.setShowInHp(1);
            }
            Context applicationContext = c23184z.m91909j().getApplicationContext();
            ResourceLog resourceLogM155390t = C37771h.m155367z(c23184z.m91909j()).m155390t(AccountManager.m97946E().m97969F().getUid(), resourceM92990H.getCataid(), resourceM92990H.getKey());
            if (resourceLogM155390t != null && resourceLogM155390t.getTopSign() == 1 && resourceM92990H.getTopsign() == 1) {
                jSONObject.put("status", C20745m.m82080e().m82082d(applicationContext, resourceM92990H, resourceLogM155390t) ? 1 : 0);
            } else {
                boolean zM82086i = C20745m.m82080e().m82086i(applicationContext, resourceM92990H, resourceLogM155390t, resourceM92990H.getTopsign());
                C20745m.m82080e().m82085h(resourceM92990H);
                jSONObject.put("status", zM82086i ? 1 : 0);
            }
            return jSONObject.toString();
        } catch (Exception e11) {
            e11.printStackTrace();
            return null;
        }
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(final String value) {
        if (C26117w.m106867s(value)) {
            return;
        }
        C40496a.m164887c().mo31222a(new InterfaceC40498c() { // from class: com.chaoxing.mobile.webapp.jsprotocal.resource.y
            @Override // p985ud.InterfaceC40498c
            public final Object doInBackground() {
                return C23184z.m92989G(this.f85583a, value);
            }
        }).mo31204a((LifecycleOwner) m91909j(), new a());
    }
}
