package aq;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import com.chaoxing.android.log.C6335d;
import com.tencent.p447mm.opensdk.modelbase.BaseReq;
import com.tencent.p447mm.opensdk.modelbase.BaseResp;
import com.tencent.p447mm.opensdk.openapi.IWXAPI;
import com.tencent.p447mm.opensdk.openapi.IWXAPIEventHandler;
import com.tencent.p447mm.opensdk.openapi.WXAPIFactory;
import org.greenrobot.eventbus.EventBus;
import p1053wk.C41212a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: aq.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
public class ActivityC2794b extends Activity implements IWXAPIEventHandler {

    /* renamed from: b */
    public static final String f2738b = "WXPayEntryActivity";

    /* renamed from: a */
    public IWXAPI f2739a;

    @Override // android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        IWXAPI iwxapiCreateWXAPI = WXAPIFactory.createWXAPI(this, "wx8b5220847f7bb64f");
        this.f2739a = iwxapiCreateWXAPI;
        iwxapiCreateWXAPI.handleIntent(getIntent(), this);
    }

    @Override // android.app.Activity
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        setIntent(intent);
        this.f2739a.handleIntent(intent, this);
    }

    @Override // com.tencent.p447mm.opensdk.openapi.IWXAPIEventHandler
    public void onResp(BaseResp resp) {
        C6335d.m22919d().mo22905d("WXPayEntryActivity", "onPayFinish, errCode = " + resp.errCode + ";resp.getType()=" + resp.getType());
        if (resp.getType() == 5) {
            if (resp.errCode == 0) {
                EventBus.getDefault().post(new C41212a(true));
            } else {
                EventBus.getDefault().post(new C41212a(false));
            }
        }
        finish();
    }

    @Override // com.tencent.p447mm.opensdk.openapi.IWXAPIEventHandler
    public void onReq(BaseReq req) {
    }
}
