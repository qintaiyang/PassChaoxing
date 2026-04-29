package org.android.agoo.oppo;

import android.content.Context;
import android.text.TextUtils;
import com.heytap.mcssdk.utils.C27124d;
import com.heytap.msp.push.HeytapPushManager;
import com.heytap.msp.push.callback.ICallBackResultService;
import com.taobao.accs.utl.ALog;
import com.taobao.accs.utl.UtilityImpl;
import com.taobao.agoo.BaseNotifyClickActivity;
import com.xiaomi.mipush.sdk.MiPushClient;
import org.android.agoo.control.NotifManager;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class OppoRegister {
    public static final String OPPO_TOKEN = "OPPO_TOKEN";
    public static final String TAG = "OppoPush";
    public static final String VERSION = "2.1.0";

    public static void register(Context context, String str, String str2) {
        try {
            final Context applicationContext = context.getApplicationContext();
            if (!UtilityImpl.isMainProcess(applicationContext)) {
                ALog.m122468i("OppoPush", "not in main process, skipped.", new Object[0]);
                return;
            }
            boolean zIsPrintLog = ALog.isPrintLog();
            try {
                C27124d.m109196f(zIsPrintLog);
            } catch (Throwable unused) {
            }
            if (!HeytapPushManager.isSupportPush(context)) {
                ALog.m122468i("OppoPush", "device check, skipped.", new Object[0]);
                return;
            }
            ALog.m122468i("OppoPush", "ver:", "2.1.0");
            HeytapPushManager.init(applicationContext, zIsPrintLog);
            BaseNotifyClickActivity.addNotifyListener(new OppoMsgParseImpl());
            ALog.m122468i("OppoPush", "register oppo begin", new Object[0]);
            HeytapPushManager.register(applicationContext, str, str2, new ICallBackResultService() { // from class: org.android.agoo.oppo.OppoRegister.1
                @Override // com.heytap.msp.push.callback.ICallBackResultService
                public void onError(int i11, String str3, String str4, String str5) {
                    ALog.m122468i("OppoPush", "onError", "code", Integer.valueOf(i11), "msg", str3, "pkg", str4, "miniPkg", str5);
                }

                @Override // com.heytap.msp.push.callback.ICallBackResultService
                public void onGetNotificationStatus(int i11, int i12) {
                    ALog.m122468i("OppoPush", "onGetNotificationStatus", "code", Integer.valueOf(i11), "status", Integer.valueOf(i12));
                }

                @Override // com.heytap.msp.push.callback.ICallBackResultService
                public void onGetPushStatus(int i11, int i12) {
                    ALog.m122468i("OppoPush", "onGetPushStatus", "code", Integer.valueOf(i11), "status", Integer.valueOf(i12));
                }

                @Override // com.heytap.msp.push.callback.ICallBackResultService
                public void onRegister(int i11, String str3, String str4, String str5) {
                    ALog.m122468i("OppoPush", "onRegister", "regid", str3, "code", Integer.valueOf(i11), "pkg", str4, "miniPkg", str5);
                    if (!TextUtils.isEmpty(str3)) {
                        NotifManager notifManager = new NotifManager();
                        notifManager.init(applicationContext);
                        notifManager.reportThirdPushToken(str3, "OPPO_TOKEN");
                    }
                }

                @Override // com.heytap.msp.push.callback.ICallBackResultService
                public void onSetPushTime(int i11, String str3) {
                    ALog.m122468i("OppoPush", "onSetPushTime", "code", Integer.valueOf(i11), "pushTime", str3);
                }

                @Override // com.heytap.msp.push.callback.ICallBackResultService
                public void onUnRegister(int i11, String str3, String str4) {
                    ALog.m122467e("OppoPush", "onUnRegister", "code", Integer.valueOf(i11), "pkg", str3, "miniPkg", str4);
                }
            });
        } catch (Throwable th2) {
            ALog.m122466e("OppoPush", "register failed:", th2, new Object[0]);
        }
    }

    public static void unregister() {
        try {
            ALog.m122468i("OppoPush", MiPushClient.COMMAND_UNREGISTER, new Object[0]);
            HeytapPushManager.unRegister();
        } catch (Throwable th2) {
            ALog.m122466e("OppoPush", "unregister failed:", th2, new Object[0]);
        }
    }

    public static String getToken(Context context) {
        try {
            return HeytapPushManager.getRegisterID();
        } catch (Throwable th2) {
            ALog.m122466e("OppoPush", "getToken failed:", th2, new Object[0]);
            return "";
        }
    }
}
