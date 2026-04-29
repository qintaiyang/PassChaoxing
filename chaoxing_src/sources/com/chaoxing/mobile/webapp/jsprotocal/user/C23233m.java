package com.chaoxing.mobile.webapp.jsprotocal.user;

import android.app.Activity;
import android.content.Intent;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.chaoxing.mobile.webapp.p260ui.WebAppViewerActivity;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.p295ui.WebClient;
import com.fanzhou.util.C26117w;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_OPEN_ABOUTUSER_READTIME")
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.user.m */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23233m extends AbstractC22898a {
    /* renamed from: G */
    public final void m93124G(Activity mActivity) {
        Intent intent = new Intent(mActivity, (Class<?>) WebAppViewerActivity.class);
        intent.putExtra("url", C21883s.m87290v4());
        intent.putExtra("useClientTool", 1);
        mActivity.startActivity(intent);
    }

    public C23233m(Activity activity, WebClient webClient) {
        super(activity, webClient);
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        if (!C26117w.m106865q(value)) {
            try {
                JSONObject jSONObject = new JSONObject(value);
                int iOptInt = jSONObject.optInt("puid");
                jSONObject.optString("realname");
                jSONObject.optInt("sex");
                if (C26117w.m106852d(AccountManager.m97946E().m97969F().getPuid(), iOptInt + "")) {
                    m93124G(this.f84530a);
                }
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
    }
}
