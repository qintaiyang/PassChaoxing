package com.hyphenate.push.platform.p322mi;

import android.content.Context;
import android.text.TextUtils;
import com.hyphenate.push.EMPushConfig;
import com.hyphenate.push.EMPushHelper;
import com.hyphenate.push.EMPushType;
import com.hyphenate.push.PushListener;
import com.hyphenate.push.platform.AbstractC28164a;
import com.xiaomi.mipush.sdk.MiPushClient;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.hyphenate.push.platform.mi.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C28169a extends AbstractC28164a {

    /* renamed from: c */
    private static final String f105843c = "EMMiPush";

    @Override // com.hyphenate.push.platform.AbstractC28164a
    /* renamed from: a */
    public void mo113201a(Context context) {
    }

    @Override // com.hyphenate.push.platform.AbstractC28164a
    /* renamed from: a */
    public void mo113202a(Context context, EMPushConfig eMPushConfig, PushListener pushListener) {
        String regId = MiPushClient.getRegId(context);
        if (TextUtils.isEmpty(regId)) {
            MiPushClient.registerPush(context, eMPushConfig.getMiAppId(), eMPushConfig.getMiAppKey());
        } else {
            EMPushHelper.getInstance().onReceiveToken(mo113203b(), regId);
        }
    }

    @Override // com.hyphenate.push.platform.AbstractC28164a
    /* renamed from: b */
    public EMPushType mo113203b() {
        return EMPushType.MIPUSH;
    }

    @Override // com.hyphenate.push.platform.AbstractC28164a
    /* renamed from: a */
    public String mo113200a(EMPushConfig eMPushConfig) {
        return eMPushConfig.getMiAppId();
    }
}
