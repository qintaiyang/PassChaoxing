package com.chaoxing.mobile.webapp.jsprotocal.screencast;

import android.app.Activity;
import android.content.Intent;
import androidx.fragment.app.FragmentActivity;
import com.chaoxing.mobile.course.screenRecorder.C11621e;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.fanzhou.p295ui.WebClient;
import ie.C33960f;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_SCREEN_RECORDER")
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.screencast.l */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23196l extends AbstractC22898a {

    /* renamed from: k */
    public int f85599k;

    /* renamed from: l */
    public String f85600l;

    /* renamed from: G */
    public String m93002G() {
        return System.currentTimeMillis() + "";
    }

    public C23196l(Activity activity, WebClient webClient) {
        super(activity, webClient);
        this.f85599k = 0;
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    /* renamed from: a */
    public void mo88545a(int requestCode, int resultCode, Intent data) {
        super.mo88545a(requestCode, resultCode, data);
        C11621e.m44782z().m44794L(m91910k().requireActivity(), requestCode, resultCode, data);
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void destory() {
        C11621e.m44782z().m44790H();
        super.destory();
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        if (C33960f.m137127c(value)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(value);
            this.f85599k = jSONObject.optInt("enable", 0);
            this.f85600l = jSONObject.optString("funConfig");
            if (this.f85599k == 1) {
                C11621e.m44782z().m44793K(this.f85600l);
                C11621e.m44782z().m44797O(this.f84533d);
                C11621e.m44782z().m44796N(m93002G());
                C11621e.m44782z().m44803U((FragmentActivity) this.f84530a);
                return;
            }
            C11621e.m44782z().m44787E();
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }
}
