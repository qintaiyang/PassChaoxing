package com.chaoxing.mobile.webapp.jsprotocal.notice;

import android.app.Activity;
import android.text.TextUtils;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.fanzhou.p295ui.WebClient;
import hk.C33666o;
import hk.C33668q;
import org.greenrobot.eventbus.EventBus;
import org.json.JSONException;
import org.json.JSONObject;
import p658ik.C33988j;
import p658ik.C33989k;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_UPDATE_NOTICE_LIST")
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.notice.n */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23146n extends AbstractC22898a {
    public C23146n(Activity activity, WebClient webClient) {
        super(activity, webClient);
    }

    /* renamed from: G */
    public final void m92708G(String value) {
        if (!TextUtils.isEmpty(value)) {
            try {
                JSONObject jSONObject = new JSONObject(value);
                int iOptInt = jSONObject.optInt(C33668q.f128738h);
                jSONObject.optInt(C33666o.f128677K);
                if (iOptInt == 0) {
                    return;
                }
                EventBus.getDefault().post(new C33988j(iOptInt));
                EventBus.getDefault().post(new C33989k("1"));
            } catch (JSONException e11) {
                e11.printStackTrace();
            }
        }
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        m92708G(value);
    }
}
