package com.chaoxing.mobile.webapp.jsprotocal.metting;

import android.app.Activity;
import android.content.Intent;
import android.content.res.Resources;
import android.text.TextUtils;
import com.chaoxing.android.log.AbstractC6346o;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.chat.manager.C8713f1;
import com.chaoxing.mobile.conferencesw.LessonOnlineManager;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.fanzhou.p295ui.WebClient;
import com.rkcloud.conferenceengine.constants.RKConfErrorCode;
import me.C37737b;
import org.json.JSONException;
import org.json.JSONObject;
import p584ft.C33147g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_START_WISDOM_SCREEN")
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.metting.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23103k extends AbstractC22898a {

    /* renamed from: l */
    public static final String f85256l = "k";

    /* renamed from: k */
    public LessonOnlineManager f85257k;

    public C23103k(Activity activity, WebClient webClient) {
        super(activity, webClient);
    }

    /* renamed from: G */
    public final void m92621G(String value) throws Resources.NotFoundException, NumberFormatException {
        AbstractC6346o abstractC6346oM23008u = C6335d.m22919d().m23008u();
        String str = f85256l;
        abstractC6346oM23008u.mo22909i(str, "onShowScreen: value " + value);
        if (TextUtils.isEmpty(value) || C33147g.m134601b(1000L)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(value);
            C6335d.m22919d().m23008u().mo22909i(str, "onShowScreen: jsonObject " + jSONObject);
            C8713f1.m33124J().m33165S(jSONObject.optInt("uid"), jSONObject.optString(C37737b.f139172f), jSONObject.optString("rtcToken"), jSONObject.optString("channelCode"), jSONObject.optString("type"), jSONObject.optInt("sdkType"), this.f84533d);
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    /* renamed from: a */
    public void mo88545a(int requestCode, int resultCode, Intent data) {
        RKConfErrorCode rKConfErrorCodeM41974T2;
        super.mo88545a(requestCode, resultCode, data);
        if (requestCode == 10086 && data != null) {
            C6335d.m22919d().m23008u().mo22909i(f85256l, " CAPTURE_PERMISSION_REQUEST_CODE " + this.f85257k);
            LessonOnlineManager lessonOnlineManager = this.f85257k;
            if (lessonOnlineManager == null) {
                rKConfErrorCodeM41974T2 = null;
            } else {
                rKConfErrorCodeM41974T2 = lessonOnlineManager.m41974T2(true, data, false);
            }
            if (rKConfErrorCodeM41974T2 == null || rKConfErrorCodeM41974T2.getCode() != RKConfErrorCode.SUCCESS.getCode()) {
                C6518a.m23606k(m91909j(), m91909j().getString(C8207R.string.control_failed)).m23623s();
            }
        }
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) throws Resources.NotFoundException, NumberFormatException {
        this.f85257k = LessonOnlineManager.m41732W3(m91909j());
        m92621G(value);
    }
}
