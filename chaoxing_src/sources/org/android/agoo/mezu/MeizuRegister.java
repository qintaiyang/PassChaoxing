package org.android.agoo.mezu;

import android.content.Context;
import android.text.TextUtils;
import com.meizu.cloud.pushsdk.PushManager;
import com.meizu.cloud.pushsdk.util.MzSystemUtils;
import com.taobao.accs.utl.ALog;
import com.taobao.accs.utl.UtilityImpl;
import com.taobao.agoo.BaseNotifyClickActivity;
import com.xiaomi.mipush.sdk.MiPushClient;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class MeizuRegister {
    public static final String TAG = "MeizuPush";
    public static final String VERSION = "2.1.0";

    public static void register(Context context, String str, String str2) {
        if (context == null || TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            ALog.m122468i(TAG, "register args empty, skipped.", new Object[0]);
            return;
        }
        try {
            Context applicationContext = context.getApplicationContext();
            if (!UtilityImpl.isMainProcess(applicationContext)) {
                ALog.m122468i(TAG, "not in main process, skipped.", new Object[0]);
            } else {
                if (!MzSystemUtils.isMeizu()) {
                    ALog.m122468i(TAG, "device check, skipped.", new Object[0]);
                    return;
                }
                ALog.m122468i(TAG, "ver:", "2.1.0");
                BaseNotifyClickActivity.addNotifyListener(new MeizuMsgParseImpl());
                PushManager.register(applicationContext, str, str2);
            }
        } catch (Throwable th2) {
            ALog.m122466e(TAG, "register", th2, new Object[0]);
        }
    }

    public static void unregister(Context context, String str, String str2) {
        try {
            ALog.m122468i(TAG, MiPushClient.COMMAND_UNREGISTER, new Object[0]);
            PushManager.unRegister(context, str, str2);
        } catch (Throwable th2) {
            ALog.m122466e(TAG, MiPushClient.COMMAND_UNREGISTER, th2, new Object[0]);
        }
    }

    public static String getToken(Context context) {
        try {
            return PushManager.getPushId(context);
        } catch (Throwable th2) {
            ALog.m122466e(TAG, "getToken", th2, new Object[0]);
            return null;
        }
    }
}
