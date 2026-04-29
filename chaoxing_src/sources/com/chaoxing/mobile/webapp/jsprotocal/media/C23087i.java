package com.chaoxing.mobile.webapp.jsprotocal.media;

import android.app.Activity;
import android.content.DialogInterface;
import android.content.Intent;
import android.text.TextUtils;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.live.C16651j3;
import com.chaoxing.mobile.live.C16669n1;
import com.chaoxing.mobile.live.C16689r1;
import com.chaoxing.mobile.live.LiveParams;
import com.chaoxing.mobile.live.LiveService;
import com.chaoxing.mobile.live.OpenLiveActivity;
import com.chaoxing.mobile.rklive.C21727k1;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.p295ui.WebClient;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import ga.C33328b;
import ie.C33967m;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONException;
import org.json.JSONObject;
import p1063wv.C41243d;
import p629hj.C33645h;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_OPEN_LIVE")
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.media.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23087i extends AbstractC22898a {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.media.i$a */
    public class a implements DialogInterface.OnClickListener {
        public a() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            dialog.dismiss();
        }
    }

    /* renamed from: G */
    public final void m92598G(LiveParams liveParams) {
        if (!C33328b.m135101a(this.f84530a)) {
            this.f84530a.startActivity(new Intent(this.f84530a, (Class<?>) OpenLiveActivity.class));
            return;
        }
        Intent intent = new Intent(this.f84530a, (Class<?>) LiveService.class);
        intent.putExtra("flag", "live");
        intent.putExtra("liveParams", liveParams);
        intent.putExtra("subTitle", liveParams.getLiveTitle());
        this.f84530a.startService(intent);
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        LiveParams liveParams;
        JSONObject jSONObjectOptJSONObject;
        if (C26117w.m106865q(value)) {
            return;
        }
        if (C16689r1.m64771c()) {
            C16689r1.m64774f(this.f84530a);
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(value);
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("config");
            String strOptString = "0";
            if (jSONObjectOptJSONObject2 != null) {
                strOptString = jSONObjectOptJSONObject2.optString("isStartFloatView");
                int iOptInt = jSONObjectOptJSONObject2.optInt("qualityLevel", 2);
                C33967m.m137216w(this.f84530a, C16669n1.f59436b, C16669n1.f59437c + AccountManager.m97946E().m97969F().getPuid(), iOptInt);
            }
            String strOptString2 = jSONObject.optString("description");
            if (C26117w.m106865q(strOptString2) && (jSONObjectOptJSONObject = jSONObject.optJSONObject("description")) != null) {
                strOptString2 = jSONObjectOptJSONObject.toString();
            }
            if (C26117w.m106865q(strOptString2) || (liveParams = (LiveParams) C41243d.m166798a().m107935r(strOptString2, LiveParams.class)) == null) {
                return;
            }
            if (liveParams.getIsYunShi() == 1) {
                C21727k1.m86034j(this.f84530a, liveParams, liveParams.getLiveTitle(), true);
                return;
            }
            if (liveParams.getLivestatus() != 0 && liveParams.getModeType() == 1) {
                if (C26117w.m106852d(liveParams.getPuid() + "", AccountManager.m97946E().m97969F().getPuid())) {
                    CustomerDialog customerDialog = new CustomerDialog(m91909j());
                    customerDialog.m24879v("你正在其他设备开启直播");
                    customerDialog.m24869N(this.f84530a.getString(C8207R.string.comment_ok), new a());
                    customerDialog.show();
                    return;
                }
            }
            if ("1".equals(strOptString)) {
                m92598G(liveParams);
            } else {
                C16651j3.m64725s(this.f84530a, strOptString2, TextUtils.isEmpty(liveParams.getLiveTitle()) ? liveParams.getViewerName() : liveParams.getLiveTitle(), true);
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    @Subscribe
    public void onLivePassword(C33645h event) {
        if (C26119y.m106919e0(this.f84530a)) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("checkPwd", event.m136011a());
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
        this.f84533d.m106555y("CLIENT_OPEN_LIVE", jSONObject.toString());
    }

    public C23087i(Activity activity, WebClient webClient) {
        super(activity, webClient);
        EventBus.getDefault().register(this);
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void destory() {
        EventBus.getDefault().unregister(this);
    }
}
