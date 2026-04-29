package com.chaoxing.mobile.push.mfr;

import com.chaoxing.android.log.C6335d;
import com.chaoxing.mobile.push.C20731s;
import com.chaoxing.mobile.push.MyHuaWeiPushService;
import com.huawei.hms.push.HmsMessageService;
import com.huawei.hms.push.RemoteMessage;
import org.android.agoo.huawei.HuaweiRcvService;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class MyHmsMessageService extends HmsMessageService {

    /* renamed from: b */
    public final HuaweiRcvService f76084b = new HuaweiRcvService();

    /* renamed from: c */
    public final MyHuaWeiPushService f76085c = new MyHuaWeiPushService();

    @Override // com.huawei.hms.push.HmsMessageService
    public void onMessageReceived(RemoteMessage remoteMessage) {
        this.f76084b.onMessageReceived(remoteMessage);
        this.f76085c.onMessageReceived(remoteMessage);
    }

    @Override // com.huawei.hms.push.HmsMessageService
    public void onNewToken(String s11) {
        this.f76084b.onNewToken(s11);
        this.f76085c.onNewToken(s11);
        C6335d.m22919d().m23008u().mo22909i(C20731s.f76153g, "友盟推送注册成功：huaWeiRegId：-------->  " + s11);
    }

    @Override // com.huawei.hms.push.HmsMessageService
    public void onMessageSent(String s11) {
        super.onMessageSent(s11);
        this.f76084b.onMessageSent(s11);
        this.f76085c.onMessageSent(s11);
    }

    @Override // com.huawei.hms.push.HmsMessageService
    public void onSendError(String s11, Exception e11) {
        super.onSendError(s11, e11);
        this.f76084b.onSendError(s11, e11);
        this.f76085c.onSendError(s11, e11);
    }

    @Override // com.huawei.hms.push.HmsMessageService
    public void onTokenError(Exception e11) {
        super.onTokenError(e11);
        this.f76084b.onTokenError(e11);
        this.f76085c.onTokenError(e11);
    }
}
