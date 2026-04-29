package com.hyphenate.push.platform.oppo;

import android.content.Context;
import com.heytap.msp.push.HeytapPushManager;
import com.heytap.msp.push.callback.ICallBackResultService;
import com.hyphenate.push.EMPushConfig;
import com.hyphenate.push.EMPushHelper;
import com.hyphenate.push.EMPushType;
import com.hyphenate.push.PushListener;
import com.hyphenate.push.platform.AbstractC28164a;
import com.hyphenate.util.EMLog;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class EMOppoPush extends AbstractC28164a {

    /* renamed from: c */
    private static final String f105847c = "EMOppoPush";

    @Override // com.hyphenate.push.platform.AbstractC28164a
    /* renamed from: a */
    public void mo113201a(Context context) {
    }

    @Override // com.hyphenate.push.platform.AbstractC28164a
    /* renamed from: a */
    public void mo113202a(Context context, EMPushConfig eMPushConfig, PushListener pushListener) {
        if (HeytapPushManager.isSupportPush(context)) {
            HeytapPushManager.register(context, eMPushConfig.getOppoAppKey(), eMPushConfig.getOppoAppSecret(), new ICallBackResultService() { // from class: com.hyphenate.push.platform.oppo.EMOppoPush.1
                @Override // com.heytap.msp.push.callback.ICallBackResultService
                public void onError(int i11, String str, String str2, String str3) {
                    EMLog.m113211e(EMOppoPush.f105847c, "Oppo init failed: " + i11 + " " + str + str2 + " " + str3);
                }

                @Override // com.heytap.msp.push.callback.ICallBackResultService
                public void onRegister(int i11, String str, String str2, String str3) {
                    if (i11 == 0) {
                        EMPushHelper.getInstance().onReceiveToken(EMOppoPush.this.mo113203b(), str);
                    } else {
                        EMPushHelper.getInstance().onErrorResponse(EMOppoPush.this.mo113203b(), i11);
                    }
                }

                @Override // com.heytap.msp.push.callback.ICallBackResultService
                public void onGetNotificationStatus(int i11, int i12) {
                }

                @Override // com.heytap.msp.push.callback.ICallBackResultService
                public void onGetPushStatus(int i11, int i12) {
                }

                @Override // com.heytap.msp.push.callback.ICallBackResultService
                public void onSetPushTime(int i11, String str) {
                }

                @Override // com.heytap.msp.push.callback.ICallBackResultService
                public void onUnRegister(int i11, String str, String str2) {
                }
            });
        } else {
            EMPushHelper.getInstance().onErrorResponse(mo113203b(), 1500L);
        }
    }

    @Override // com.hyphenate.push.platform.AbstractC28164a
    /* renamed from: b */
    public EMPushType mo113203b() {
        return EMPushType.OPPOPUSH;
    }

    @Override // com.hyphenate.push.platform.AbstractC28164a
    /* renamed from: a */
    public String mo113200a(EMPushConfig eMPushConfig) {
        return eMPushConfig.getOppoAppKey();
    }
}
