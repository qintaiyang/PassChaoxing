package com.hyphenate.push.platform.fcm;

import android.content.Context;
import android.text.TextUtils;
import com.hyphenate.push.EMPushConfig;
import com.hyphenate.push.EMPushHelper;
import com.hyphenate.push.EMPushType;
import com.hyphenate.push.PushListener;
import com.hyphenate.push.platform.AbstractC28164a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.hyphenate.push.platform.fcm.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C28165a extends AbstractC28164a {

    /* renamed from: c */
    private static final String f105841c = "EMFCMPush";

    @Override // com.hyphenate.push.platform.AbstractC28164a
    /* renamed from: a */
    public void mo113201a(Context context) {
    }

    @Override // com.hyphenate.push.platform.AbstractC28164a
    /* renamed from: a */
    public void mo113202a(Context context, EMPushConfig eMPushConfig, PushListener pushListener) {
        if (!(pushListener != null ? pushListener.isSupportPush(mo113203b(), eMPushConfig) : true)) {
            EMPushHelper.getInstance().onErrorResponse(mo113203b(), 1500L);
            return;
        }
        String fCMPushToken = EMPushHelper.getInstance().getFCMPushToken();
        if (TextUtils.isEmpty(fCMPushToken) && pushListener != null) {
            fCMPushToken = pushListener.getPushToken(mo113203b(), eMPushConfig);
            if (!TextUtils.isEmpty(fCMPushToken)) {
                try {
                    EMPushHelper.getInstance().setFCMPushToken(fCMPushToken);
                } catch (Exception e11) {
                    e11.printStackTrace();
                }
            }
        }
        if (TextUtils.isEmpty(fCMPushToken)) {
            return;
        }
        EMPushHelper.getInstance().onReceiveToken(mo113203b(), fCMPushToken);
    }

    @Override // com.hyphenate.push.platform.AbstractC28164a
    /* renamed from: b */
    public EMPushType mo113203b() {
        return EMPushType.FCM;
    }

    @Override // com.hyphenate.push.platform.AbstractC28164a
    /* renamed from: a */
    public String mo113200a(EMPushConfig eMPushConfig) {
        return eMPushConfig.getFcmSenderId();
    }
}
