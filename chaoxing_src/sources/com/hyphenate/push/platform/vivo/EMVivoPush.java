package com.hyphenate.push.platform.vivo;

import android.content.Context;
import android.content.pm.PackageManager;
import com.hyphenate.push.EMPushConfig;
import com.hyphenate.push.EMPushHelper;
import com.hyphenate.push.EMPushType;
import com.hyphenate.push.PushListener;
import com.hyphenate.push.platform.AbstractC28164a;
import com.hyphenate.util.EMLog;
import com.vivo.push.IPushActionListener;
import com.vivo.push.PushClient;
import com.vivo.push.PushConfig;
import com.vivo.push.listener.IPushQueryActionListener;
import com.vivo.push.util.VivoPushException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class EMVivoPush extends AbstractC28164a {

    /* renamed from: c */
    private static final String f105848c = "EMVivoPush";

    @Override // com.hyphenate.push.platform.AbstractC28164a
    /* renamed from: a */
    public void mo113201a(Context context) {
    }

    @Override // com.hyphenate.push.platform.AbstractC28164a
    /* renamed from: a */
    public void mo113202a(final Context context, EMPushConfig eMPushConfig, PushListener pushListener) throws PackageManager.NameNotFoundException {
        EMLog.m113210d(f105848c, "vivo onRegister isAgreePrivacyStatement " + eMPushConfig.isAgreePrivacyStatement());
        try {
            PushClient.getInstance(context).checkManifest();
            PushClient.getInstance(context).initialize(new PushConfig.Builder().agreePrivacyStatement(eMPushConfig.isAgreePrivacyStatement()).build());
            PushClient.getInstance(context).turnOnPush(new IPushActionListener() { // from class: com.hyphenate.push.platform.vivo.EMVivoPush.1
                @Override // com.vivo.push.IPushActionListener
                public void onStateChanged(int i11) {
                    EMLog.m113210d(EMVivoPush.f105848c, "turnOnPush onStateChanged state: " + i11);
                    if (i11 == 0) {
                        PushClient.getInstance(context).getRegId(new IPushQueryActionListener() { // from class: com.hyphenate.push.platform.vivo.EMVivoPush.1.1
                            @Override // com.vivo.push.listener.IPushRequestListener
                            public void onFail(Integer num) {
                                EMLog.m113211e(EMVivoPush.f105848c, "getRegId  onFail: " + num);
                                EMPushHelper.getInstance().onErrorResponse(EMVivoPush.this.mo113203b(), (long) num.intValue());
                            }

                            @Override // com.vivo.push.listener.IPushRequestListener
                            public void onSuccess(String str) {
                                EMLog.m113210d(EMVivoPush.f105848c, "getRegId  onSuccess: " + str);
                                EMPushHelper.getInstance().onReceiveToken(EMVivoPush.this.mo113203b(), str);
                            }
                        });
                    }
                }
            });
        } catch (VivoPushException e11) {
            EMLog.m113211e(f105848c, "Vivo init failed: " + e11.getCode() + " " + e11.getMessage());
        }
    }

    @Override // com.hyphenate.push.platform.AbstractC28164a
    /* renamed from: b */
    public EMPushType mo113203b() {
        return EMPushType.VIVOPUSH;
    }

    @Override // com.hyphenate.push.platform.AbstractC28164a
    /* renamed from: a */
    public String mo113200a(EMPushConfig eMPushConfig) {
        return eMPushConfig.getVivoAppId() + "#" + eMPushConfig.getVivoAppKey();
    }
}
