package com.chaoxing.mobile.push.mfr;

import android.content.Context;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.mobile.push.C20731s;
import com.hyphenate.push.platform.vivo.EMVivoMsgReceiver;
import com.vivo.push.sdk.OpenClientPushMessageReceiver;
import org.android.agoo.vivo.PushMessageReceiverImpl;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class MyVivoReceiver extends OpenClientPushMessageReceiver {

    /* renamed from: a */
    public final PushMessageReceiverImpl f76089a = new PushMessageReceiverImpl();

    /* renamed from: b */
    public final EMVivoMsgReceiver f76090b = new EMVivoMsgReceiver();

    @Override // com.vivo.push.sdk.OpenClientPushMessageReceiver, com.vivo.push.sdk.PushMessageCallback
    public void onReceiveRegId(Context context, String regId) {
        C6335d.m22919d().m23008u().mo22909i(C20731s.f76153g, "友盟推送注册成功：vivoRegId：-------->  " + regId);
        this.f76089a.onReceiveRegId(context, regId);
        this.f76090b.onReceiveRegId(context, regId);
    }
}
