package org.android.agoo.xiaomi;

import android.content.Context;
import android.os.Build;
import com.taobao.accs.utl.ALog;
import com.taobao.accs.utl.UtilityImpl;
import com.taobao.agoo.BaseNotifyClickActivity;
import com.xiaomi.mipush.sdk.MiPushClient;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class MiPushRegistar {
    public static final String BLACKSHARK = "blackshark";
    public static final String REDMI = "Redmi";
    public static final String TAG = "MiPushRegistar";
    public static final String VERSION = "2.1.0";
    public static final String XIAOMI = "Xiaomi";

    public static void register(Context context, String str, String str2) {
        register(context, str, str2, false);
    }

    public static boolean checkDevice() {
        String str = Build.BRAND;
        return XIAOMI.equalsIgnoreCase(str) || REDMI.equalsIgnoreCase(str) || BLACKSHARK.equalsIgnoreCase(str);
    }

    public static void register(Context context, String str, String str2, boolean z11) {
        try {
            if (!UtilityImpl.isMainProcess(context)) {
                ALog.m122468i(TAG, "not in main process, skipped.", new Object[0]);
                return;
            }
            if (!z11 && !checkDevice()) {
                ALog.m122468i(TAG, "device check, skipped.", new Object[0]);
                return;
            }
            ALog.m122468i(TAG, "ver:", "2.1.0");
            ALog.m122468i(TAG, "register begin", new Object[0]);
            BaseNotifyClickActivity.addNotifyListener(new MiMsgParseImpl());
            MiPushClient.registerPush(context, str, str2);
        } catch (Throwable th2) {
            ALog.m122466e(TAG, "register failed:", th2, new Object[0]);
        }
    }

    public static void unregister(Context context) {
        try {
            ALog.m122468i(TAG, MiPushClient.COMMAND_UNREGISTER, new Object[0]);
            MiPushClient.unregisterPush(context);
        } catch (Throwable th2) {
            ALog.m122466e(TAG, "unregister failed:", th2, new Object[0]);
        }
    }

    public static String getToken(Context context) {
        try {
            return MiPushClient.getRegId(context);
        } catch (Throwable th2) {
            ALog.m122466e(TAG, "getToken failed:", th2, new Object[0]);
            return null;
        }
    }
}
