package com.chaoxing.mobile.webapp.jsprotocal.web;

import android.app.Activity;
import com.chaoxing.mobile.main.p235ui.MainTabActivity;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.fanzhou.p295ui.WebClient;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_ABANDON_FLAG")
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.web.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23242a extends AbstractC22898a {
    /* renamed from: G */
    public void m93145G(String value) {
        if (C26119y.m106919e0(this.f84530a)) {
            return;
        }
        try {
            if (this.f84530a instanceof MainTabActivity) {
                return;
            }
            if ((C26117w.m106865q(value) ? 0 : new JSONObject(value).optInt("abandonFlag", 0)) == 1) {
                this.f84530a.setResult(-1);
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        } finally {
            this.f84530a.finish();
        }
    }

    public C23242a(Activity activity, WebClient webClient) {
        super(activity, webClient);
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        m93145G(value);
    }
}
