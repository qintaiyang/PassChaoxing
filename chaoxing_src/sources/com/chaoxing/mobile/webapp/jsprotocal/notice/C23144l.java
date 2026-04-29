package com.chaoxing.mobile.webapp.jsprotocal.notice;

import android.app.Activity;
import android.content.Intent;
import android.text.TextUtils;
import com.chaoxing.mobile.notify.p239ui.NoticeBodyActivity;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.fanzhou.p295ui.WebClient;
import hk.C33668q;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_OPEN_NOTICE_BYID")
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.notice.l */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23144l extends AbstractC22898a {
    /* renamed from: G */
    public final void m92704G(String value) {
        if (TextUtils.isEmpty(value)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(value);
            int iOptInt = jSONObject.optInt("NoticeID");
            int iOptInt2 = jSONObject.optInt("ClazzId");
            String strOptString = jSONObject.optString("idCode");
            if (iOptInt == 0 && TextUtils.isEmpty(strOptString)) {
                return;
            }
            Intent intent = new Intent(this.f84530a, (Class<?>) NoticeBodyActivity.class);
            intent.putExtra(C33668q.f128738h, iOptInt);
            intent.putExtra("clazzId", iOptInt2);
            intent.putExtra("idCode", strOptString);
            this.f84530a.startActivity(intent);
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }

    public C23144l(Activity activity, WebClient webClient) {
        super(activity, webClient);
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        m92704G(value);
    }
}
