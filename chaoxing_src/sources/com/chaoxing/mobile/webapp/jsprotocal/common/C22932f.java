package com.chaoxing.mobile.webapp.jsprotocal.common;

import android.app.Activity;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.fanzhou.p295ui.WebClient;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_SAFE_FLAGS")
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.common.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C22932f extends AbstractC22898a {
    /* renamed from: G */
    public final void m92057G() {
        Activity activity = this.f84530a;
        if (activity == null || activity.getWindow() == null) {
            return;
        }
        this.f84530a.getWindow().addFlags(8192);
    }

    /* renamed from: H */
    public final void m92058H() {
        Activity activity = this.f84530a;
        if (activity == null || activity.getWindow() == null) {
            return;
        }
        this.f84530a.getWindow().clearFlags(8192);
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        try {
            int iOptInt = new JSONObject(value).optInt("changeSafeFlag", 0);
            if (iOptInt == 0) {
                m92058H();
            } else if (iOptInt == 1) {
                m92057G();
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    public C22932f(Activity activity, WebClient webClient) {
        super(activity, webClient);
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void destory() {
        m92058H();
        super.destory();
    }
}
