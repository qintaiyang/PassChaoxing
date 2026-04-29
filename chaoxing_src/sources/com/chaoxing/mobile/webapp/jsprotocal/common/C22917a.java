package com.chaoxing.mobile.webapp.jsprotocal.common;

import android.app.Activity;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22908c;
import com.chaoxing.mobile.webapp.jsprotocal.InterfaceC22900b;
import com.fanzhou.p295ui.WebClient;
import ie.C33960f;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_ANDROID_BACK_INTERCEPT")
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.common.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C22917a extends AbstractC22898a {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.common.a$a */
    public class a extends AbstractC22908c {

        /* renamed from: a */
        public final /* synthetic */ String f84621a;

        public a(final String val$data) {
            this.f84621a = val$data;
        }

        @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22908c
        /* renamed from: a */
        public boolean mo91951a() {
            C22917a c22917a = C22917a.this;
            c22917a.m91917r(c22917a.m91911l(), this.f84621a);
            return true;
        }
    }

    public C22917a(Activity activity, WebClient webClient) {
        super(activity, webClient);
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        try {
            if (!C33960f.m137127c(value)) {
                JSONObject jSONObject = new JSONObject(value);
                boolean zOptBoolean = jSONObject.optBoolean("intercept");
                String strOptString = jSONObject.optString("data");
                if (m91909j() instanceof InterfaceC22900b) {
                    InterfaceC22900b interfaceC22900b = (InterfaceC22900b) m91909j();
                    if (zOptBoolean) {
                        interfaceC22900b.mo91925z4(new a(strOptString));
                    } else {
                        interfaceC22900b.mo91925z4(null);
                    }
                }
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }
}
