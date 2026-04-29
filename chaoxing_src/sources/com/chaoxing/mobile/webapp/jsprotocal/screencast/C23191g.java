package com.chaoxing.mobile.webapp.jsprotocal.screencast;

import android.app.Activity;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.chaoxing.study.screencast.ClassCastScreenManager;
import com.chaoxing.study.screencast.InterfaceC24744a;
import com.fanzhou.p295ui.WebClient;
import com.fanzhou.util.C26117w;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_SCREEN_CAST_STATUS_CHANGED")
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.screencast.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23191g extends AbstractC22898a {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.screencast.g$a */
    public class a implements InterfaceC24744a {
        public a() {
        }

        @Override // com.chaoxing.study.screencast.InterfaceC24744a
        /* renamed from: a */
        public void mo33693a(int status) {
            C23191g.this.m92998H(status);
        }

        @Override // com.chaoxing.study.screencast.InterfaceC24744a
        public void onError(String s11) {
        }

        @Override // com.chaoxing.study.screencast.InterfaceC24744a
        /* renamed from: f */
        public void mo33694f() {
        }
    }

    /* renamed from: H */
    public void m92998H(int status) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("status", status);
            m91916q(jSONObject.toString());
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    public C23191g(Activity activity, WebClient webClient) {
        super(activity, webClient);
    }

    /* renamed from: G */
    public final void m92997G(String message) {
        ClassCastScreenManager.m101093h().m101122a0(this.f84530a, message, true, -1, new a());
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        if (C26117w.m106865q(value)) {
            return;
        }
        try {
            m92997G(new JSONObject(value).optString("message"));
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }
}
