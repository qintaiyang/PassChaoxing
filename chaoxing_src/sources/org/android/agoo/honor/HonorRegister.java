package org.android.agoo.honor;

import android.content.Context;
import android.text.TextUtils;
import com.hihonor.push.sdk.HonorPushCallback;
import com.hihonor.push.sdk.HonorPushClient;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.taobao.accs.common.ThreadPoolExecutorFactory;
import com.taobao.accs.utl.ALog;
import com.taobao.accs.utl.UtilityImpl;
import com.taobao.agoo.BaseNotifyClickActivity;
import com.xiaomi.mipush.sdk.MiPushClient;
import java.util.concurrent.TimeUnit;
import org.android.agoo.control.NotifManager;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class HonorRegister {
    public static final String TAG = "HonorRegister";
    public static final String VERSION = "2.1.0";

    public static void getToken(Context context, HonorPushCallback<String> honorPushCallback) {
        try {
            HonorPushClient.getInstance().init(context, false);
            HonorPushClient.getInstance().getPushToken(honorPushCallback);
        } catch (Throwable th2) {
            ALog.m122466e(TAG, "getToken failed.", th2, new Object[0]);
        }
    }

    public static void register(Context context) {
        try {
            if (!UtilityImpl.isMainProcess(context)) {
                ALog.m122468i(TAG, "not in main process, skipped.", new Object[0]);
                return;
            }
            final Context applicationContext = context.getApplicationContext();
            if (!HonorPushClient.getInstance().checkSupportHonorPush(applicationContext)) {
                ALog.m122468i(TAG, "device check, skipped.", new Object[0]);
                return;
            }
            ALog.m122468i(TAG, "ver:", "2.1.0");
            BaseNotifyClickActivity.addNotifyListener(new HonorMsgParseImpl());
            ThreadPoolExecutorFactory.schedule(new Runnable() { // from class: org.android.agoo.honor.HonorRegister.1
                public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                @Override // java.lang.Runnable
                public void run() {
                    NBSRunnableInstrumentation.preRunMethod(this);
                    ALog.m122468i(HonorRegister.TAG, "register begin", new Object[0]);
                    HonorRegister.getToken(applicationContext, new HonorPushCallback<String>() { // from class: org.android.agoo.honor.HonorRegister.1.1
                        @Override // com.hihonor.push.sdk.HonorPushCallback
                        public void onSuccess(String str) {
                            ALog.m122468i(HonorRegister.TAG, "onToken", "token", str);
                            try {
                                if (TextUtils.isEmpty(str)) {
                                    return;
                                }
                                NotifManager notifManager = new NotifManager();
                                notifManager.init(applicationContext);
                                notifManager.reportThirdPushToken(str, HonorMsgService.HONOR_TOKEN);
                            } catch (Throwable th2) {
                                ALog.m122466e(HonorRegister.TAG, "token report failed!", th2, new Object[0]);
                            }
                        }

                        @Override // com.hihonor.push.sdk.HonorPushCallback
                        public void onFailure(int i11, String str) {
                            ALog.m122467e(HonorRegister.TAG, "onToken failed!", "code", Integer.valueOf(i11), "msg", str);
                        }
                    });
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            }, 5L, TimeUnit.SECONDS);
        } catch (Throwable th2) {
            ALog.m122466e(TAG, "register failed:", th2, new Object[0]);
        }
    }

    public static void unregister(HonorPushCallback<Void> honorPushCallback) {
        try {
            ALog.m122468i(TAG, MiPushClient.COMMAND_UNREGISTER, new Object[0]);
            HonorPushClient.getInstance().deletePushToken(honorPushCallback);
        } catch (Throwable th2) {
            ALog.m122466e(TAG, MiPushClient.COMMAND_UNREGISTER, th2, new Object[0]);
        }
    }
}
