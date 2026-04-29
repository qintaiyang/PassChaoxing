package com.chaoxing.mobile.push.mfr;

import com.chaoxing.android.log.C6335d;
import com.chaoxing.mobile.C13476g;
import com.chaoxing.mobile.push.C20714f;
import com.chaoxing.mobile.push.C20731s;
import com.hihonor.push.sdk.HonorMessageService;
import com.hihonor.push.sdk.HonorPushDataMsg;
import org.android.agoo.honor.HonorMsgService;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class MyHonorMsgService extends HonorMessageService {

    /* renamed from: d */
    public final HonorMsgService f76086d = new HonorMsgService();

    @Override // com.hihonor.push.sdk.HonorMessageService
    public void onMessageReceived(HonorPushDataMsg honorPushDataMsg) {
        this.f76086d.onMessageReceived(honorPushDataMsg);
    }

    @Override // com.hihonor.push.sdk.HonorMessageService
    public void onNewToken(String s11) {
        this.f76086d.onNewToken(s11);
        C20714f.m81886n().m81910k(C13476g.f46370l, s11);
        C6335d.m22919d().m23008u().mo22909i(C20731s.f76153g, "友盟推送注册成功：honorRegId：-------->  " + s11);
    }
}
