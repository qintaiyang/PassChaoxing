package com.chaoxing.mobile.webapp.jsprotocal.course;

import android.app.Activity;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.fanzhou.p295ui.WebClient;
import com.fanzhou.util.C26117w;
import ie.C33968n;
import ie.InterfaceC33958d;
import ng.C37952a;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_CHANGE_OVERLAY_EVENT")
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.course.m0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23001m0 extends AbstractC22898a {

    /* renamed from: k */
    public int f84910k;

    /* renamed from: l */
    public String f84911l;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.course.m0$a */
    public class a implements InterfaceC33958d {
        public a() {
        }

        @Override // ie.InterfaceC33958d
        public void run() throws Throwable {
            C23001m0.this.m92322H(0);
        }
    }

    /* renamed from: H */
    public final void m92322H(int eventType) {
        if (eventType == 1) {
            C37952a.m156319a().m156326h(this.f84530a);
            C37952a.m156319a().m156325g(this.f84530a, "");
        } else {
            C37952a.m156319a().m156326h(null);
            C37952a.m156319a().m156325g(this.f84530a, this.f84911l);
        }
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void destory() {
        C33968n.m137221b(new a());
    }

    public C23001m0(Activity activity, WebClient webClient) {
        super(activity, webClient);
    }

    /* renamed from: I */
    private void m92321I(String value) {
        try {
            if (C26117w.m106867s(value)) {
                return;
            }
            JSONObject jSONObject = new JSONObject(value);
            this.f84910k = jSONObject.optInt("eventType", -1);
            this.f84911l = jSONObject.optString(C37952a.f140201d);
            m92322H(this.f84910k);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        m92321I(value);
    }
}
