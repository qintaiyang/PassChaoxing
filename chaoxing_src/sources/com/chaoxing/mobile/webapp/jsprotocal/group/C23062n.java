package com.chaoxing.mobile.webapp.jsprotocal.group;

import android.app.Activity;
import android.os.Bundle;
import android.text.TextUtils;
import com.chaoxing.library.app.C8107h;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.note.p238ui.FlowerDynamicListFragment;
import com.chaoxing.mobile.resource.flower.UserFlowerDetailDialog;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.contacts.C24207u;
import com.fanzhou.p295ui.WebClient;
import com.fanzhou.util.C26117w;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_OPEN_ABOUTUSER_TOPICS")
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.group.n */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23062n extends AbstractC22898a {
    /* renamed from: G */
    public final void m92543G(Activity mActivity, String title, String puid, String realName, int sex) {
        Bundle bundle = new Bundle();
        if (TextUtils.isEmpty(puid)) {
            return;
        }
        bundle.putString("puid", puid);
        bundle.putInt("gender", sex);
        bundle.putString("aboutUserName", C24207u.m98746M(mActivity).m98813Z(puid, realName));
        bundle.putString("tag", UserFlowerDetailDialog.f77516A);
        bundle.putString("title", title);
        C8107h.m31047b(mActivity, FlowerDynamicListFragment.class, bundle, true);
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        if (C26117w.m106865q(value)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(value);
            int iOptInt = jSONObject.optInt("puid");
            String strOptString = jSONObject.optString("realname");
            int iOptInt2 = jSONObject.optInt("sex");
            String puid = AccountManager.m97946E().m97969F().getPuid();
            StringBuilder sb2 = new StringBuilder();
            sb2.append(iOptInt);
            sb2.append("");
            String string = C26117w.m106852d(puid, sb2.toString()) ? this.f84530a.getString(C8207R.string.js_xuexitong_myTopic) : iOptInt2 == 0 ? this.f84530a.getString(C8207R.string.js_xuexitong_herTopic) : iOptInt2 == 1 ? this.f84530a.getString(C8207R.string.js_xuexitong_hisTopic) : this.f84530a.getString(C8207R.string.js_xuexitong_taTopic);
            m92543G(this.f84530a, string, iOptInt + "", strOptString, iOptInt2);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    public C23062n(Activity activity, WebClient webClient) {
        super(activity, webClient);
    }
}
