package com.umeng.logsdk;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;
import com.efs.sdk.base.Constants;
import com.efs.sdk.base.EfsReporter;
import com.efs.sdk.base.core.util.ProcessUtil;
import com.efs.sdk.base.protocol.record.EfsJSONLog;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.umeng.commonsdk.framework.UMModuleRegister;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class ULogManager {
    public static final String TAG = "CodeLogManager";

    /* renamed from: a */
    private static Context f119568a = null;

    /* renamed from: b */
    private static ULogConfigManager f119569b = null;

    /* renamed from: c */
    private static EfsReporter f119570c = null;

    /* renamed from: d */
    private static boolean f119571d = false;

    /* renamed from: e */
    private static String f119572e = "";

    /* renamed from: f */
    private static String f119573f = "";

    /* renamed from: h */
    private static long f119575h = 0;

    /* renamed from: i */
    private static long f119576i = 0;
    public static boolean isDebug = true;

    /* renamed from: g */
    private static JSONArray f119574g = new JSONArray();

    /* renamed from: j */
    private static long f119577j = 18432;

    /* renamed from: k */
    private static Handler f119578k = new Handler(Looper.getMainLooper()) { // from class: com.umeng.logsdk.ULogManager.1
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            NBSRunnableInstrumentation.preRunMethod(this);
            super.handleMessage(message);
            int i11 = message.what;
            if (i11 != 0) {
                if (i11 == 1) {
                    ULogManager.m126601e();
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            } else {
                ULogManager.m126596a(message);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }
    };

    /* renamed from: l */
    private static int f119579l = 0;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:26:? A[RETURN, SYNTHETIC] */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void m126601e() {
        JSONObject jSONObject;
        Throwable th2;
        if (f119574g.length() > 0) {
            f119576i = System.currentTimeMillis();
            try {
                jSONObject = new JSONObject();
                try {
                    jSONObject.put("taskid", "");
                    jSONObject.put("status", 0);
                    jSONObject.put("time_start", f119575h);
                    jSONObject.put("time_end", f119576i);
                    jSONObject.put("uid", C30990c.m126608b(getUserID().getBytes()));
                    jSONObject.put("did", getDeviceID());
                    jSONObject.put("body", f119574g);
                } catch (Throwable th3) {
                    th2 = th3;
                    th2.printStackTrace();
                    if (jSONObject == null) {
                    }
                }
            } catch (Throwable th4) {
                jSONObject = null;
                th2 = th4;
            }
            if (jSONObject == null) {
                EfsJSONLog efsJSONLog = new EfsJSONLog(Constants.LOG_TYPE_CODELOGPERF);
                efsJSONLog.setLogBeginTime(f119575h);
                efsJSONLog.setLogEndTime(f119576i);
                efsJSONLog.put("codelog", jSONObject);
                EfsReporter reporter = getReporter();
                if (reporter != null) {
                    if (isDebug) {
                        Log.i(TAG, "upload and send.");
                    }
                    reporter.send(efsJSONLog);
                    f119574g = new JSONArray();
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:79:? A[RETURN, SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static /* synthetic */ void m126596a(Message message) {
        String str;
        JSONObject jSONObject;
        if (message != null && message.getData() != null) {
            Bundle data = message.getData();
            if (data != null) {
                String string = data.getString("tag");
                String string2 = data.getString("message");
                if (TextUtils.isEmpty(string) || TextUtils.isEmpty(string2)) {
                    if (isDebug) {
                        Log.e(TAG, "ULog parameter null!");
                        return;
                    }
                    return;
                }
                if (string.length() > C30988a.f119588a || string2.length() > C30988a.f119589b) {
                    if (isDebug) {
                        Log.e(TAG, "ULog tag or message over length!");
                        return;
                    }
                    return;
                }
                if (!isInit()) {
                    if (isDebug) {
                        Log.e(TAG, "ULog not init!");
                        return;
                    }
                    return;
                }
                if (TextUtils.isEmpty(getDeviceID()) && TextUtils.isEmpty(getUserID())) {
                    if (isDebug) {
                        Log.e(TAG, "ULog not set device id or user id!");
                        return;
                    }
                    return;
                }
                JSONObject jSONObject2 = null;
                try {
                    jSONObject = new JSONObject();
                    try {
                        jSONObject.put("tag", string);
                        jSONObject.put("msg", string2);
                        jSONObject.put("level", message.arg1);
                        jSONObject.put("time", System.currentTimeMillis());
                        jSONObject.put(UMModuleRegister.PROCESS, ProcessUtil.getCurrentProcessName());
                        jSONObject.put("thread", Thread.currentThread().getName());
                    } catch (Throwable th2) {
                        th = th2;
                        jSONObject2 = jSONObject;
                        th.printStackTrace();
                        jSONObject = jSONObject2;
                        if (jSONObject != null) {
                        }
                        if (f119574g.toString().getBytes().length < f119577j) {
                        }
                    }
                } catch (Throwable th3) {
                    th = th3;
                }
                if (jSONObject != null) {
                    if (f119574g.length() == 0) {
                        f119575h = System.currentTimeMillis();
                    }
                    f119574g.put(jSONObject);
                    if (isDebug) {
                        Log.i(TAG, "add mem is " + jSONObject.toString());
                    }
                }
                if (f119574g.toString().getBytes().length < f119577j) {
                    if (isDebug) {
                        Log.i(TAG, "over max size upload. size is " + f119574g.toString().getBytes().length);
                    }
                    m126601e();
                    return;
                }
                return;
            }
            if (!isDebug) {
                return;
            } else {
                str = "writeMemory bundle is null!";
            }
        } else if (!isDebug) {
            return;
        } else {
            str = "writeMemory msg or msg data is null!";
        }
        Log.e(TAG, str);
    }

    /* renamed from: b */
    public static /* synthetic */ int m126597b() {
        int i11 = f119579l;
        f119579l = i11 + 1;
        return i11;
    }

    /* renamed from: c */
    public static /* synthetic */ int m126598c() {
        int i11 = f119579l;
        f119579l = i11 - 1;
        return i11;
    }

    /* renamed from: d */
    public static void m126600d(String str, String str2) {
        Message message = new Message();
        message.what = 0;
        message.arg1 = 1;
        Bundle bundle = new Bundle();
        bundle.putString("tag", str);
        bundle.putString("message", str2);
        message.setData(bundle);
        f119578k.sendMessage(message);
    }

    /* renamed from: e */
    public static void m126602e(String str, String str2) {
        Message message = new Message();
        message.what = 0;
        message.arg1 = 4;
        Bundle bundle = new Bundle();
        bundle.putString("tag", str);
        bundle.putString("message", str2);
        message.setData(bundle);
        f119578k.sendMessage(message);
    }

    public static String getDeviceID() {
        return f119572e;
    }

    public static EfsReporter getReporter() {
        return f119570c;
    }

    public static ULogConfigManager getULogConfigManager() {
        return f119569b;
    }

    public static String getUserID() {
        return f119573f;
    }

    /* renamed from: i */
    public static void m126603i(String str, String str2) {
        Message message = new Message();
        message.what = 0;
        message.arg1 = 2;
        Bundle bundle = new Bundle();
        bundle.putString("tag", str);
        bundle.putString("message", str2);
        message.setData(bundle);
        f119578k.sendMessage(message);
    }

    public static void init(Context context, EfsReporter efsReporter) {
        String str;
        try {
            if (isDebug) {
                Log.i(TAG, "begin init code log.");
            }
            if (context == null || efsReporter == null) {
                if (!isDebug) {
                    return;
                } else {
                    str = "init code log manager error! parameter is null!";
                }
            } else {
                if (!isInit()) {
                    Context applicationContext = context.getApplicationContext();
                    f119568a = applicationContext;
                    f119570c = efsReporter;
                    f119569b = new ULogConfigManager(applicationContext, efsReporter);
                    registerActivityCallback(context);
                    f119571d = true;
                    if (isDebug) {
                        Log.i(TAG, "finish init code log.");
                        return;
                    }
                    return;
                }
                if (!isDebug) {
                    return;
                } else {
                    str = "invalid init ！";
                }
            }
            Log.e(TAG, str);
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    public static boolean isInit() {
        return f119571d;
    }

    public static void registerActivityCallback(Context context) {
        if (context instanceof Application) {
            ((Application) context).registerActivityLifecycleCallbacks(new Application.ActivityLifecycleCallbacks() { // from class: com.umeng.logsdk.ULogManager.2
                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivityStarted(Activity activity) {
                    ULogManager.m126597b();
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivityStopped(Activity activity) {
                    ULogManager.m126598c();
                    if (ULogManager.f119579l == 0) {
                        ULogManager.m126601e();
                    }
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivityDestroyed(Activity activity) {
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivityPaused(Activity activity) {
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivityResumed(Activity activity) {
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivityCreated(Activity activity, Bundle bundle) {
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
                }
            });
        }
    }

    public static void setsLogMaxCache(long j11) {
        if (j11 <= 0 || j11 >= 18432) {
            Log.e(TAG, "日志回捞size需要大于0且小于20*1024");
        } else {
            f119577j = j11;
        }
    }

    /* renamed from: v */
    public static void m126604v(String str, String str2) {
        Message message = new Message();
        message.what = 0;
        message.arg1 = 0;
        Bundle bundle = new Bundle();
        bundle.putString("tag", str);
        bundle.putString("message", str2);
        message.setData(bundle);
        f119578k.sendMessage(message);
    }

    /* renamed from: w */
    public static void m126605w(String str, String str2) {
        Message message = new Message();
        message.what = 0;
        message.arg1 = 3;
        Bundle bundle = new Bundle();
        bundle.putString("tag", str);
        bundle.putString("message", str2);
        message.setData(bundle);
        f119578k.sendMessage(message);
    }

    public static void setDeviceID(String str) {
        if (!TextUtils.isEmpty(str) && str.length() > 128) {
            if (isDebug) {
                Log.e(TAG, "device id over length!");
                return;
            }
            return;
        }
        f119572e = str;
    }

    public static void setUserID(String str) {
        if (!TextUtils.isEmpty(str) && str.length() > 128) {
            if (isDebug) {
                Log.e(TAG, "user id over length!");
                return;
            }
            return;
        }
        f119573f = C30990c.m126607a(str.getBytes());
    }
}
