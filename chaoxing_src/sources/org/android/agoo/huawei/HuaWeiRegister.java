package org.android.agoo.huawei;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.huawei.hms.aaid.HmsInstanceId;
import com.huawei.hms.push.HmsMessaging;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.taobao.accs.common.ThreadPoolExecutorFactory;
import com.taobao.accs.utl.ALog;
import com.taobao.accs.utl.UtilityImpl;
import com.taobao.agoo.BaseNotifyClickActivity;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushClient;
import java.util.concurrent.TimeUnit;
import me.C37737b;
import org.android.agoo.control.NotifManager;
import uz.C40592d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class HuaWeiRegister {
    public static final String TAG = "HuaWeiRegister";
    public static final String VERSION = "2.1.0";

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: org.android.agoo.huawei.HuaWeiRegister$a */
    public class RunnableC38300a implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ Context f141257a;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC38300a(Context context) {
            this.f141257a = context;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            ALog.m122468i(HuaWeiRegister.TAG, "register begin", new Object[0]);
            try {
                String token = HuaWeiRegister.getToken(this.f141257a);
                if (!TextUtils.isEmpty(token)) {
                    ALog.m122468i(HuaWeiRegister.TAG, "onToken", "token", token);
                    NotifManager notifManager = new NotifManager();
                    notifManager.init(this.f141257a);
                    notifManager.reportThirdPushToken(token, HuaweiRcvService.HUAWEI_TOKEN);
                }
            } catch (Throwable th2) {
                ALog.m122466e(HuaWeiRegister.TAG, "getToken failed.", th2, new Object[0]);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: org.android.agoo.huawei.HuaWeiRegister$b */
    public class RunnableC38301b implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ Context f141258a;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC38301b(Context context) {
            this.f141258a = context;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                String string = this.f141258a.getPackageManager().getApplicationInfo(this.f141258a.getPackageName(), 128).metaData.getString(Constants.HUAWEI_HMS_CLIENT_APPID);
                String strReplace = "";
                if (string != null && string.length() > 0) {
                    strReplace = string.replace("appid=", "");
                }
                ALog.m122468i(HuaWeiRegister.TAG, MiPushClient.COMMAND_UNREGISTER, C37737b.f139172f, strReplace);
                HmsInstanceId.getInstance(this.f141258a).deleteToken(strReplace, HmsMessaging.DEFAULT_TOKEN_SCOPE);
            } catch (Throwable th2) {
                ALog.m122466e(HuaWeiRegister.TAG, MiPushClient.COMMAND_UNREGISTER, th2, new Object[0]);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    public static boolean checkDevice(Context context) {
        String str;
        if ("huawei".equalsIgnoreCase(Build.BRAND) || "huawei".equalsIgnoreCase(Build.MANUFACTURER)) {
            return true;
        }
        try {
            str = get("ro.build.version.emui");
        } catch (Throwable unused) {
        }
        if (!TextUtils.isEmpty(str) && !isNewHonorDevice(str)) {
            return true;
        }
        if (!TextUtils.isEmpty(get("hw_sc.build.platform.version"))) {
            return true;
        }
        try {
            return context.getPackageManager().getPackageInfo("com.huawei.hwid", 0) != null;
        } catch (Throwable unused2) {
            return false;
        }
    }

    @SuppressLint({"PrivateApi"})
    public static String get(String str) {
        try {
            return (String) Class.forName("android.os.SystemProperties").getMethod(C40592d.f148095f, String.class).invoke(null, str);
        } catch (Throwable unused) {
            return "";
        }
    }

    public static String getToken(Context context) {
        try {
            String string = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData.getString(Constants.HUAWEI_HMS_CLIENT_APPID);
            String strReplace = "";
            if (string != null && string.length() > 0) {
                strReplace = string.replace("appid=", "");
            }
            ALog.m122468i(TAG, "getToken", C37737b.f139172f, strReplace);
            return TextUtils.isEmpty(strReplace) ? HmsInstanceId.getInstance(context).getToken() : HmsInstanceId.getInstance(context).getToken(strReplace, HmsMessaging.DEFAULT_TOKEN_SCOPE);
        } catch (Throwable th2) {
            ALog.m122466e(TAG, "getToken failed.", th2, new Object[0]);
            return null;
        }
    }

    public static boolean isNewHonorDevice(String str) {
        return (!"honor".equalsIgnoreCase(Build.MANUFACTURER) || str.contains("MagicUI") || str.contains("MagicOS")) ? false : true;
    }

    public static void register(Context context) {
        try {
            Context applicationContext = context.getApplicationContext();
            if (!UtilityImpl.isMainProcess(applicationContext)) {
                ALog.m122468i(TAG, "not in main process, skipped.", new Object[0]);
            } else {
                if (!checkDevice(applicationContext)) {
                    ALog.m122468i(TAG, "device check, skipped.", new Object[0]);
                    return;
                }
                ALog.m122468i(TAG, "ver:", "2.1.0");
                BaseNotifyClickActivity.addNotifyListener(new HuaweiMsgParseImpl());
                ThreadPoolExecutorFactory.schedule(new RunnableC38300a(applicationContext), 5L, TimeUnit.SECONDS);
            }
        } catch (Throwable th2) {
            ALog.m122466e(TAG, "register", th2, new Object[0]);
        }
    }

    public static void unregister(Context context) {
        try {
            ALog.m122468i(TAG, MiPushClient.COMMAND_UNREGISTER, new Object[0]);
            ThreadPoolExecutorFactory.execute(new RunnableC38301b(context.getApplicationContext()));
        } catch (Throwable th2) {
            ALog.m122466e(TAG, "unregister failed:", th2, new Object[0]);
        }
    }
}
