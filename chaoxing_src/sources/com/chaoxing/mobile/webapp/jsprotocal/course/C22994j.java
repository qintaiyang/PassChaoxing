package com.chaoxing.mobile.webapp.jsprotocal.course;

import android.app.Activity;
import com.chaoxing.mobile.study.course.VerificationHelper;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.fanzhou.p295ui.WebClient;
import com.fanzhou.util.C26117w;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_UNLOCK_SAFE_FILTER")
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.course.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C22994j extends AbstractC22898a {
    /* renamed from: G */
    public final void m92265G(String value) {
        try {
            if (new JSONObject(value).optInt("status", 0) == 1) {
                VerificationHelper.m88082c().m88085e();
                this.f84530a.finish();
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    public C22994j(Activity activity, WebClient webClient) {
        super(activity, webClient);
    }

    /* renamed from: H */
    private void m92264H(String value) {
        if (C26117w.m106865q(value)) {
            return;
        }
        m92265G(value);
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void destory() {
        super.destory();
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        m92264H(value);
    }
}
