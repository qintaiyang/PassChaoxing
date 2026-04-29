package com.chaoxing.mobile.webapp.jsprotocal.note;

import android.app.Activity;
import android.text.TextUtils;
import com.android.common.utils.CommonUtils;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.note.C17387u;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.fanzhou.p295ui.WebClient;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_OPEN_LOG_LIST")
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.note.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23106a extends AbstractC22898a {
    public C23106a(Activity activity, WebClient webClient) {
        super(activity, webClient);
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        if (CommonUtils.isFastClick()) {
            return;
        }
        String string = m91909j().getString(C8207R.string.site_id_worklogs);
        int iOptInt = C17387u.f62349d;
        if (!TextUtils.isEmpty(string)) {
            try {
                JSONObject jSONObject = new JSONObject(value);
                String strOptString = jSONObject.optString("proIdStr", m91909j().getString(C8207R.string.site_id_worklogs));
                iOptInt = jSONObject.optInt("type", C17387u.f62349d);
                string = strOptString;
            } catch (Exception e11) {
                e11.printStackTrace();
                string = m91909j().getString(C8207R.string.site_id_worklogs);
                iOptInt = C17387u.f62349d;
            }
        }
        C17387u.m67740b(this.f84530a, string, iOptInt);
    }
}
