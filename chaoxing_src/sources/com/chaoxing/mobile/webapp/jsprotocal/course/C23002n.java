package com.chaoxing.mobile.webapp.jsprotocal.course;

import android.app.Activity;
import com.chaoxing.mobile.resource.C21097f;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.p295ui.WebClient;
import ml.C37768e;
import org.json.JSONException;
import org.json.JSONObject;
import p1161zl.C41950c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_EXIT_COURSE")
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.course.n */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23002n extends AbstractC22898a {
    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) throws InterruptedException {
        if (value != null) {
            try {
                C37768e.m155323q(this.f84530a).m155327j(AccountManager.m97946E().m97969F().getUid(), "100000002", new JSONObject(value).optString("clazzid"), "");
                C21097f.m83252H().m83269I(this.f84530a);
            } catch (JSONException e11) {
                e11.printStackTrace();
            }
        }
        C41950c.m169863q(this.f84530a, System.currentTimeMillis());
        C41950c.m169864r(this.f84530a, System.currentTimeMillis());
        m91909j().finish();
    }

    public C23002n(Activity activity, WebClient webClient) {
        super(activity, webClient);
    }
}
