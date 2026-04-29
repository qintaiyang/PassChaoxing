package com.chaoxing.mobile.webapp.jsprotocal.web;

import android.app.Activity;
import android.content.Intent;
import android.text.TextUtils;
import com.chaoxing.mobile.main.p235ui.MainTabActivity;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.fanzhou.p295ui.WebClient;
import org.greenrobot.eventbus.EventBus;
import org.json.JSONObject;
import p923rj.C39574b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_MAIN_TAB_CHANGE")
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.web.p */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23261p extends AbstractC22898a {
    /* renamed from: G */
    public final void m93158G(String value) {
        try {
            EventBus.getDefault().post(new C39574b(new JSONObject(value).optInt("selectIndex", 0)));
            Intent intent = new Intent(m91909j(), (Class<?>) MainTabActivity.class);
            intent.setFlags(67108864);
            intent.addFlags(536870912);
            m91909j().startActivity(intent);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    public C23261p(Activity activity, WebClient webClient) {
        super(activity, webClient);
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        if (TextUtils.isEmpty(value)) {
            return;
        }
        m93158G(value);
    }
}
