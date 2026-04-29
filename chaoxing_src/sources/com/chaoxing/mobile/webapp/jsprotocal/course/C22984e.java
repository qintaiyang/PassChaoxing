package com.chaoxing.mobile.webapp.jsprotocal.course;

import android.app.Activity;
import androidx.lifecycle.Observer;
import be.C2947a;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.fanzhou.p295ui.WebClient;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_ACTION_EVENT")
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.course.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C22984e extends AbstractC22898a {

    /* renamed from: m */
    public static String f84846m = "webActionEvent";

    /* renamed from: k */
    public Observer<? super Object> f84847k;

    /* renamed from: l */
    public int f84848l;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.course.e$a */
    public class a implements Observer<Object> {
        public a() {
        }

        @Override // androidx.lifecycle.Observer
        public void onChanged(Object o11) {
            if (C22984e.this.f84848l == 1) {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("actionStatus", o11);
                    C6335d.m22919d().m23008u().mo22952m("CLIENT_ACTION_EVENT:event_json:" + jSONObject.toString());
                    C22984e.this.m91916q(jSONObject.toString());
                } catch (JSONException e11) {
                    throw new RuntimeException(e11);
                }
            }
        }
    }

    /* renamed from: H */
    private void m92245H(String value) {
        try {
            this.f84848l = new JSONObject(value).optInt("enable", -1);
            C2947a.m4223g(f84846m).observe(m91910k(), this.f84847k);
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }

    public C22984e(Activity activity, WebClient webClient) {
        super(activity, webClient);
        this.f84847k = new a();
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        m92245H(value);
    }
}
