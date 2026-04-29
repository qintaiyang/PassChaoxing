package com.chaoxing.mobile.push;

import android.content.Context;
import android.text.TextUtils;
import com.hihonor.push.sdk.HonorPushClient;
import com.huawei.agconnect.config.AGConnectServicesConfig;
import com.huawei.hms.aaid.HmsInstanceId;
import com.huawei.hms.common.ApiException;
import com.huawei.hms.mlsdk.common.AgConnectInfo;
import com.huawei.hms.push.HmsMessaging;
import com.hyphenate.chat.EMClient;
import com.hyphenate.util.EMLog;
import uz.C40592d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.push.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C20715g {

    /* renamed from: a */
    public static final String f76074a = "HMSPushHelper";

    /* renamed from: b */
    public static C20715g f76075b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.push.g$a */
    public class a extends Thread {
        final /* synthetic */ Context val$context;

        public a(final Context val$context) {
            this.val$context = val$context;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            try {
                String token = HmsInstanceId.getInstance(this.val$context).getToken(AGConnectServicesConfig.fromContext(this.val$context).getString(AgConnectInfo.AgConnectKey.APPLICATION_ID), HmsMessaging.DEFAULT_TOKEN_SCOPE);
                EMLog.m113210d("HWHMSPush", "get huawei hms push token:" + token);
                if (token == null || token.equals("")) {
                    EMLog.m113211e("HWHMSPush", "register huawei hms push token fail!");
                    return;
                }
                EMLog.m113210d("HWHMSPush", "register huawei hms push token success token:" + token);
                C20714f.m81886n().m81916x(token);
            } catch (ApiException e11) {
                EMLog.m113211e("HWHMSPush", "get huawei hms push token failed, " + e11);
            }
        }
    }

    /* renamed from: b */
    public static C20715g m81927b() {
        if (f76075b == null) {
            f76075b = new C20715g();
        }
        return f76075b;
    }

    /* renamed from: a */
    public void m81928a(Context context) {
        if (HonorPushClient.getInstance().checkSupportHonorPush(context)) {
            C20714f.m81886n().m81915w();
            return;
        }
        if (EMClient.getInstance().isFCMAvailable()) {
            return;
        }
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            if (TextUtils.isEmpty((String) cls.getDeclaredMethod(C40592d.f148095f, String.class).invoke(cls, "ro.build.version.emui"))) {
                EMLog.m113210d("HWHMSPush", "huawei hms push is unavailable!");
            } else {
                EMLog.m113210d("HWHMSPush", "huawei hms push is available!");
                new a(context).start();
            }
        } catch (Exception unused) {
            EMLog.m113210d("HWHMSPush", "no huawei hms push sdk or mobile is not a huawei phone");
        }
    }
}
