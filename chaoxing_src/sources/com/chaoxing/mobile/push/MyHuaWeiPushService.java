package com.chaoxing.mobile.push;

import android.content.Intent;
import android.text.TextUtils;
import com.chaoxing.android.log.C6335d;
import com.huawei.hms.push.HmsMessageService;
import com.huawei.hms.push.RemoteMessage;
import com.huawei.hms.push.SendException;
import java.util.Arrays;
import org.android.agoo.control.NotifManager;
import org.android.agoo.huawei.HuaweiRcvService;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class MyHuaWeiPushService extends HmsMessageService {

    /* renamed from: b */
    public static final String f76041b = "MyHuaWeiPushService";

    /* renamed from: c */
    public static final String f76042c = "com.huawei.codelabpush.action";

    /* renamed from: c */
    public static /* synthetic */ Void m81861c(MyHuaWeiPushService myHuaWeiPushService, String str) {
        myHuaWeiPushService.m81864f(str);
        return null;
    }

    /* renamed from: d */
    public final void m81862d(RemoteMessage message) {
        C6335d.m22919d().mo22905d(f76041b, "Processing now.");
    }

    /* renamed from: e */
    public final void m81863e(String token) {
        C6335d.m22919d().mo22909i(f76041b, "sending token to server. token:" + token);
    }

    /* renamed from: f */
    public final void m81864f(String token) {
        if (TextUtils.isEmpty(token)) {
            return;
        }
        NotifManager notifManager = new NotifManager();
        notifManager.init(this);
        notifManager.reportThirdPushToken(token, HuaweiRcvService.HUAWEI_TOKEN);
    }

    /* renamed from: g */
    public final void m81865g(RemoteMessage message) {
        C6335d.m22919d().mo22905d(f76041b, "Start new Job processing.");
    }

    @Override // com.huawei.hms.push.HmsMessageService
    public void onMessageReceived(RemoteMessage message) {
        C6335d.m22919d().mo22909i(f76041b, "onMessageReceived is called");
        if (message == null) {
            C6335d.m22919d().mo22907e(f76041b, "Received message entity is null!");
            return;
        }
        C6335d.m22919d().mo22909i(f76041b, "getCollapseKey: " + message.getCollapseKey() + "\n getData: " + message.getData() + "\n getFrom: " + message.getFrom() + "\n getTo: " + message.getTo() + "\n getMessageId: " + message.getMessageId() + "\n getMessageType: " + message.getMessageType() + "\n getSendTime: " + message.getSentTime() + "\n getTtl: " + message.getTtl() + "\n getSendMode: " + message.getSendMode() + "\n getReceiptMode: " + message.getReceiptMode() + "\n getOriginalUrgency: " + message.getOriginalUrgency() + "\n getUrgency: " + message.getUrgency() + "\n getToken: " + message.getToken());
        RemoteMessage.Notification notification = message.getNotification();
        if (notification != null) {
            C6335d.m22919d().mo22909i(f76041b, "\n getTitle: " + notification.getTitle() + "\n getTitleLocalizationKey: " + notification.getTitleLocalizationKey() + "\n getTitleLocalizationArgs: " + Arrays.toString(notification.getTitleLocalizationArgs()) + "\n getBody: " + notification.getBody() + "\n getBodyLocalizationKey: " + notification.getBodyLocalizationKey() + "\n getBodyLocalizationArgs: " + Arrays.toString(notification.getBodyLocalizationArgs()) + "\n getIcon: " + notification.getIcon() + "\n getImageUrl: " + notification.getImageUrl() + "\n getSound: " + notification.getSound() + "\n getTag: " + notification.getTag() + "\n getColor: " + notification.getColor() + "\n getClickAction: " + notification.getClickAction() + "\n getIntentUri: " + notification.getIntentUri() + "\n getChannelId: " + notification.getChannelId() + "\n getLink: " + notification.getLink() + "\n getNotifyId: " + notification.getNotifyId() + "\n isDefaultLight: " + notification.isDefaultLight() + "\n isDefaultSound: " + notification.isDefaultSound() + "\n isDefaultVibrate: " + notification.isDefaultVibrate() + "\n getWhen: " + notification.getWhen() + "\n getLightSettings: " + Arrays.toString(notification.getLightSettings()) + "\n isLocalOnly: " + notification.isLocalOnly() + "\n getBadgeNumber: " + notification.getBadgeNumber() + "\n isAutoCancel: " + notification.isAutoCancel() + "\n getImportance: " + notification.getImportance() + "\n getTicker: " + notification.getTicker() + "\n getVibrateConfig: " + Arrays.toString(notification.getVibrateConfig()) + "\n getVisibility: " + notification.getVisibility());
        }
        Intent intent = new Intent();
        intent.setAction(f76042c);
        intent.putExtra("method", "onMessageReceived");
        intent.putExtra("msg", "onMessageReceived called, message id:" + message.getMessageId() + ", payload data:" + message.getData());
        sendBroadcast(intent);
        m81862d(message);
    }

    @Override // com.huawei.hms.push.HmsMessageService
    public void onMessageSent(String msgId) {
        C6335d.m22919d().mo22909i(f76041b, "onMessageSent called, Message id:" + msgId);
        Intent intent = new Intent();
        intent.setAction(f76042c);
        intent.putExtra("method", "onMessageSent");
        intent.putExtra("msg", "onMessageSent called, Message id:" + msgId);
        sendBroadcast(intent);
    }

    @Override // com.huawei.hms.push.HmsMessageService
    public void onNewToken(final String token) {
        C6335d.m22919d().m23008u().mo22909i(f76041b, "received refresh token:" + token);
        if (!TextUtils.isEmpty(token)) {
            C20714f.m81886n().m81916x(token);
            C40496a.m164886b().mo31222a(new InterfaceC40498c() { // from class: com.chaoxing.mobile.push.i
                @Override // p985ud.InterfaceC40498c
                public final Object doInBackground() {
                    return MyHuaWeiPushService.m81861c(this.f76076a, token);
                }
            }).execute();
        } else {
            C6335d.m22919d().m23008u().mo22907e(f76041b, "register huawei hms push token fail!");
        }
    }

    @Override // com.huawei.hms.push.HmsMessageService
    public void onSendError(String msgId, Exception exception) {
        C6335d.m22919d().mo22909i(f76041b, "onSendError called, message id:" + msgId + ", ErrCode:" + ((SendException) exception).getErrorCode() + ", description:" + exception.getMessage());
        Intent intent = new Intent();
        intent.setAction(f76042c);
        intent.putExtra("method", "onSendError");
        intent.putExtra("msg", "onSendError called, message id:" + msgId + ", ErrCode:" + ((SendException) exception).getErrorCode() + ", description:" + exception.getMessage());
        sendBroadcast(intent);
    }

    @Override // com.huawei.hms.push.HmsMessageService
    public void onTokenError(Exception e11) {
        super.onTokenError(e11);
    }
}
