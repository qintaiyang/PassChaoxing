package com.rongkecloud.sdkbase.thirdpush;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import java.util.Locale;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class ThirdPartPushManager {
    private static String huaweiAppId;
    private static String xiaomiAppId;
    private static String xiaomiAppKey;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface ThirdPush {
        void clearNotification(Context context);

        void pause();

        void requestToken();

        void resume();

        void startPush();

        void stopPush(String str);
    }

    public static ThirdPush getPush() {
        String strTrim = Build.MANUFACTURER.toLowerCase(Locale.US).trim();
        SimplePush simplePush = new SimplePush();
        if ("xiaomi".equals(strTrim)) {
            if (!TextUtils.isEmpty(xiaomiAppId)) {
                TextUtils.isEmpty(xiaomiAppKey);
                return simplePush;
            }
        } else if ("huawei".equals(strTrim)) {
            TextUtils.isEmpty(huaweiAppId);
        }
        return simplePush;
    }

    public static void setHuaweiAppId(String str) {
        huaweiAppId = str;
    }

    public static void setMiPushAppIdAndAppKey(String str, String str2) {
        xiaomiAppId = str;
        xiaomiAppKey = str2;
    }
}
