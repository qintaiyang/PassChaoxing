package com.chaoxing.mobile.webapp.jsprotocal.exam;

import android.app.Activity;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.chaoxing.mobile.webapp.jsprotocal.web.C23247c0;
import com.fanzhou.p295ui.WebClient;
import com.fanzhou.util.C26117w;
import gh.C33356a;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_PHONE_ENVIRONMENT_CHECK")
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.exam.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23029d extends AbstractC22898a {

    /* renamed from: k */
    public String f85050k;

    /* renamed from: l */
    public int f85051l;

    /* renamed from: G */
    public final void m92467G() {
        if (C33356a.m135189b(this.f84530a) || C33356a.m135190c(this.f84530a)) {
            C6335d.m22919d().mo22905d(this.f85050k, "isOpenDevelopmentSetting:" + C33356a.m135189b(this.f84530a) + "_isUSBDebugSetting:" + C33356a.m135190c(this.f84530a));
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("developSettingEnable", C33356a.m135189b(this.f84530a) ? 1 : 0);
                jSONObject.put("usbDebugEnable", C33356a.m135190c(this.f84530a) ? 1 : 0);
                jSONObject.put("canMockPosition", C33356a.m135188a(this.f84530a) ? 1 : 0);
                m91916q(jSONObject.toString());
            } catch (JSONException e11) {
                e11.printStackTrace();
            }
        }
    }

    @Subscribe
    public void onChanged(C23247c0 o11) {
        if (o11 == null || o11.m93147a() || this.f85051l != 1) {
            return;
        }
        m92467G();
    }

    public C23029d(Activity activity, WebClient webClient) {
        super(activity, webClient);
        this.f85050k = "EnvironmentInfoJsExecutor";
        EventBus.getDefault().register(this);
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void destory() {
        super.destory();
        EventBus.getDefault().unregister(this);
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        if (!C26117w.m106865q(value)) {
            try {
                int iOptInt = new JSONObject(value).optInt("enabled");
                this.f85051l = iOptInt;
                if (iOptInt == 1) {
                    m92467G();
                }
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
    }
}
