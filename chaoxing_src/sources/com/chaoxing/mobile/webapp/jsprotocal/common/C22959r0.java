package com.chaoxing.mobile.webapp.jsprotocal.common;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import com.chaoxing.mobile.group.p230ui.GroupReportActivity;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.p295ui.WebClient;
import com.fanzhou.util.C26117w;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_OPEN_REPORT_PAGE")
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.common.r0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C22959r0 extends AbstractC22898a {
    /* renamed from: H */
    private void m92215H(String type, long sourceId, String sourceIdstr, String sourceContent) {
        Intent intent = new Intent(this.f84530a, (Class<?>) GroupReportActivity.class);
        Bundle bundle = new Bundle();
        bundle.putString("uid", AccountManager.m97946E().m97969F().getUid());
        bundle.putString("puid", AccountManager.m97946E().m97969F().getPuid());
        bundle.putString("type", type);
        bundle.putLong("sourceId", sourceId);
        bundle.putString("sourceIdstr", sourceIdstr);
        bundle.putString("sourceContent", sourceContent);
        intent.putExtra("args", bundle);
        m91910k().startActivity(intent);
    }

    public C22959r0(Activity activity, WebClient webClient) {
        super(activity, webClient);
    }

    /* renamed from: G */
    public final void m92216G(String value) {
        if (C26117w.m106865q(value)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(value);
            m92215H(jSONObject.optString("type"), jSONObject.optLong("sourceId", 0L), jSONObject.optString("sourceIdstr"), jSONObject.optString("sourceContent"));
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        m92216G(value);
    }
}
