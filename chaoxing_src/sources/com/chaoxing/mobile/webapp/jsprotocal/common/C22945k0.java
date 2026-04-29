package com.chaoxing.mobile.webapp.jsprotocal.common;

import android.app.Activity;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.fanzhou.p295ui.WebClient;
import org.json.JSONException;
import org.json.JSONObject;
import us.C40562a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_GYROSCOPE_ROTATE_CHANGE")
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.common.k0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C22945k0 extends AbstractC22898a {

    /* renamed from: k */
    public int f84749k;

    /* renamed from: l */
    public C40562a f84750l;

    /* renamed from: m */
    public C40562a.b f84751m;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.common.k0$a */
    public class a implements C40562a.b {
        public a() {
        }

        @Override // us.C40562a.b
        /* renamed from: a */
        public void mo92164a(double v11, double v12, double v22) {
            C22945k0.this.m91916q(C22945k0.this.m92163H(v11, v12, v22));
        }
    }

    /* renamed from: I */
    private void m92162I(String value) {
        try {
            int iOptInt = new JSONObject(value).optInt("enable");
            this.f84749k = iOptInt;
            if (iOptInt == 1) {
                this.f84750l.m165039b(this.f84751m);
            } else {
                this.f84750l.m165040c();
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: H */
    public final String m92163H(double x11, double y11, double z11) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("x", x11);
            jSONObject.put("y", y11);
            jSONObject.put("z", z11);
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
        return jSONObject.toString();
    }

    public C22945k0(Activity activity, WebClient webClient) {
        super(activity, webClient);
        this.f84751m = new a();
        this.f84750l = new C40562a();
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        m92162I(value);
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a
    /* renamed from: o */
    public void mo91914o() {
        super.mo91914o();
        this.f84750l.m165040c();
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a
    /* renamed from: p */
    public void mo91915p() {
        super.mo91915p();
        this.f84750l.m165039b(this.f84751m);
    }
}
