package com.heytap.mcssdk.p301f;

import android.content.Context;
import com.heytap.mcssdk.PushService;
import com.heytap.mcssdk.constant.MessageConstant;
import com.heytap.mcssdk.p298c.C27106b;
import com.heytap.mcssdk.utils.C27124d;
import com.heytap.mcssdk.utils.C27126f;
import com.heytap.mcssdk.utils.Utils;
import com.heytap.msp.push.callback.ICallBackResultService;
import com.heytap.msp.push.callback.IDataMessageCallBackService;
import com.heytap.msp.push.callback.IGetAppNotificationCallBackService;
import com.heytap.msp.push.callback.ISetAppNotificationCallBackService;
import com.heytap.msp.push.mode.BaseMode;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;

/* renamed from: com.heytap.mcssdk.f.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C27117a implements InterfaceC27119c {
    @Override // com.heytap.mcssdk.p301f.InterfaceC27119c
    /* renamed from: a */
    public void mo109156a(Context context, BaseMode baseMode, IDataMessageCallBackService iDataMessageCallBackService) {
        if (baseMode != null && baseMode.getType() == 4105) {
            final C27106b c27106b = (C27106b) baseMode;
            C27124d.m109179b("mcssdk-CallBackResultProcessor:" + c27106b.toString());
            C27126f.m109209b(new Runnable() { // from class: com.heytap.mcssdk.f.a.1
                public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                @Override // java.lang.Runnable
                public void run() throws NumberFormatException {
                    NBSRunnableInstrumentation.preRunMethod(this);
                    C27117a.this.m109154a(c27106b, PushService.getInstance());
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m109154a(C27106b c27106b, PushService pushService) throws NumberFormatException {
        int i11;
        if (c27106b == null) {
            C27124d.m109191e("message is null , please check param of parseCommandMessage(2)");
        }
        if (pushService == null) {
            C27124d.m109191e("pushService is null , please check param of parseCommandMessage(2)");
            return;
        }
        if (pushService.getPushCallback() == null) {
            C27124d.m109191e("pushService.getPushCallback() is null , please check param of parseCommandMessage(2)");
            return;
        }
        int iM109116e = c27106b.m109116e();
        if (iM109116e == 12287) {
            ICallBackResultService pushCallback = pushService.getPushCallback();
            if (pushCallback != null) {
                pushCallback.onError(c27106b.m109120g(), c27106b.m109118f(), c27106b.m109123i(), c27106b.m109122h());
                return;
            }
            return;
        }
        if (iM109116e == 12298) {
            pushService.getPushCallback().onSetPushTime(c27106b.m109120g(), c27106b.m109118f());
            return;
        }
        if (iM109116e == 12306) {
            pushService.getPushCallback().onGetPushStatus(c27106b.m109120g(), Utils.parseInt(c27106b.m109118f()));
            return;
        }
        if (iM109116e == 12309) {
            pushService.getPushCallback().onGetNotificationStatus(c27106b.m109120g(), Utils.parseInt(c27106b.m109118f()));
            return;
        }
        if (iM109116e == 12289) {
            if (c27106b.m109120g() == 0) {
                pushService.setRegisterID(c27106b.m109118f());
            }
            pushService.getPushCallback().onRegister(c27106b.m109120g(), c27106b.m109118f(), c27106b.m109123i(), c27106b.m109122h());
            return;
        }
        if (iM109116e == 12290) {
            pushService.getPushCallback().onUnRegister(c27106b.m109120g(), c27106b.m109123i(), c27106b.m109122h());
            return;
        }
        switch (iM109116e) {
            case MessageConstant.CommandId.COMMAND_APP_NOTIFICATION_OPEN /* 12316 */:
            case MessageConstant.CommandId.COMMAND_APP_NOTIFICATION_CLOSE /* 12317 */:
                ISetAppNotificationCallBackService pushSetAppNotificationCallBack = pushService.getPushSetAppNotificationCallBack();
                if (pushSetAppNotificationCallBack != null) {
                    pushSetAppNotificationCallBack.onSetAppNotificationSwitch(c27106b.m109120g());
                    break;
                }
                break;
            case MessageConstant.CommandId.COMMAND_APP_NOTIFICATION_GET /* 12318 */:
                try {
                    i11 = Integer.parseInt(c27106b.m109118f());
                } catch (Exception unused) {
                    i11 = 0;
                }
                IGetAppNotificationCallBackService pushGetAppNotificationCallBack = pushService.getPushGetAppNotificationCallBack();
                if (pushGetAppNotificationCallBack != null) {
                    pushGetAppNotificationCallBack.onGetAppNotificationSwitch(c27106b.m109120g(), i11);
                    break;
                }
                break;
        }
    }
}
