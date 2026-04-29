package com.chaoxing.mobile.webapp.jsprotocal.login;

import android.app.Activity;
import android.text.TextUtils;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.chaoxing.mobile.webapp.p260ui.WebAppWebViewer;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.p295ui.WebClient;
import ie.C33960f;
import ml.C37778o;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = WebAppWebViewer.f86102F)
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.login.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23075c extends AbstractC22898a {
    public C23075c(Activity activity, WebClient webClient) {
        super(activity, webClient);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: G */
    public void m92571G(String str) {
        int iM98014e0;
        if (!TextUtils.isEmpty(str) && m91910k() != null && m91910k().isAdded()) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                String strOptString = jSONObject.optString(C37778o.f139430l);
                int iOptInt = jSONObject.optInt("loginId");
                if (!AccountManager.m97946E().m98012c0()) {
                    if (C33960f.m137137m(strOptString)) {
                        iOptInt = AccountManager.m97946E().m97981L(strOptString);
                    }
                    boolean zM98009Z = AccountManager.m97946E().m98009Z(iOptInt);
                    iM98014e0 = zM98009Z;
                    if (zM98009Z != 0) {
                        iM98014e0 = AccountManager.m97946E().m98014e0(iOptInt);
                    }
                } else {
                    iM98014e0 = 0;
                }
                jSONObject.put("status", iM98014e0);
                m91916q(jSONObject.toString());
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        m92571G(value);
    }
}
