package com.efs.sdk.launch;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import com.efs.sdk.base.EfsReporter;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class LaunchManager {
    public static final String APP_ATTACH_BASE_CONTEXT = "app_attachBaseContext";
    public static final String APP_CONSTRUCT = "app_<init>";
    public static final String APP_ON_CREATE = "app_onCreate";
    public static final String PAGE_ON_CREATE = "page_onCreate";
    public static final String PAGE_ON_RESUME = "page_onResume";
    public static final String PAGE_ON_RE_START = "page_onReStart";
    public static final String PAGE_ON_START = "page_onStart";
    public static final String PAGE_ON_STOP = "page_onStop";
    public static final String PAGE_ON_WINDOW = "page_on_window";

    /* renamed from: a */
    private static LaunchConfigManager f97322a = null;

    /* renamed from: b */
    private static Context f97323b = null;

    /* renamed from: c */
    private static EfsReporter f97324c = null;

    /* renamed from: d */
    private static boolean f97325d = false;
    public static boolean isDebug = true;

    /* renamed from: a */
    public static /* synthetic */ boolean m104423a() {
        f97325d = true;
        return true;
    }

    public static LaunchConfigManager getLaunchConfigManager() {
        return f97322a;
    }

    public static EfsReporter getReporter() {
        return f97324c;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x000f A[Catch: all -> 0x0043, TryCatch #0 {all -> 0x0043, blocks: (B:8:0x000f, B:10:0x0019, B:18:0x002e, B:13:0x0021, B:15:0x0027, B:20:0x0032, B:5:0x0007), top: B:25:0x0007 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void init(Context context, final EfsReporter efsReporter) {
        String str;
        if (context == null || efsReporter == null) {
            try {
                if (isDebug) {
                    str = "init launch manager error! parameter is null!";
                } else {
                    final Context applicationContext = context.getApplicationContext();
                    if (C25562c.m104438e(applicationContext)) {
                        if (!isInit()) {
                            f97323b = context.getApplicationContext();
                            f97324c = efsReporter;
                            C25560a.m104425a(new Runnable() { // from class: com.efs.sdk.launch.LaunchManager.1
                                public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                                @Override // java.lang.Runnable
                                public final void run() {
                                    NBSRunnableInstrumentation.preRunMethod(this);
                                    try {
                                        LaunchConfigManager unused = LaunchManager.f97322a = new LaunchConfigManager(applicationContext, efsReporter);
                                        LaunchManager.m104423a();
                                        C25561b.m104428a(applicationContext, (String) null);
                                        NBSRunnableInstrumentation.sufRunMethod(this);
                                    } catch (Throwable th2) {
                                        th2.printStackTrace();
                                        NBSRunnableInstrumentation.sufRunMethod(this);
                                    }
                                }
                            });
                            return;
                        } else if (!isDebug) {
                            return;
                        } else {
                            str = "invalid init ！";
                        }
                    } else if (!isDebug) {
                        return;
                    } else {
                        str = "Non main process !";
                    }
                }
            } catch (Throwable th2) {
                th2.printStackTrace();
                return;
            }
        }
        Log.e("LaunchManager", str);
    }

    public static boolean isInit() {
        return f97325d;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:26:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void onTraceApp(Application application, String str, boolean z11) {
        String str2;
        if (application != null) {
            try {
                if (TextUtils.isEmpty(str)) {
                    if (isDebug) {
                        return;
                    } else {
                        str2 = "--->>> onTrace parameter is Illegal !";
                    }
                } else if (str.equals(APP_ATTACH_BASE_CONTEXT) || Looper.getMainLooper() == Looper.myLooper()) {
                    C25561b.m104430a(str, z11);
                    return;
                } else if (!isDebug) {
                    return;
                } else {
                    str2 = "Non main thread ！";
                }
            } catch (Throwable th2) {
                th2.printStackTrace();
                return;
            }
        } else if (isDebug) {
        }
        Log.e("LaunchManager", str2);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:30:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void onTraceBegin(Context context, String str, long j11) {
        String str2;
        if (context != null) {
            try {
                if (!TextUtils.isEmpty(str)) {
                    context.getApplicationContext();
                    if (Looper.getMainLooper() != Looper.myLooper()) {
                        if (!isDebug) {
                            return;
                        } else {
                            str2 = "Non main thread ！";
                        }
                    } else if (str.length() <= 10) {
                        C25561b.m104429a(str, j11);
                        return;
                    } else if (!isDebug) {
                        return;
                    } else {
                        str2 = "--->>> method name over length !";
                    }
                } else if (isDebug) {
                    return;
                } else {
                    str2 = "--->>> onTraceBegin parameter is Illegal !";
                }
            } catch (Throwable th2) {
                th2.printStackTrace();
                return;
            }
        } else if (isDebug) {
        }
        Log.e("LaunchManager", str2);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:30:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void onTraceEnd(Context context, String str, long j11) {
        String str2;
        if (context != null) {
            try {
                if (!TextUtils.isEmpty(str)) {
                    context.getApplicationContext();
                    if (Looper.getMainLooper() != Looper.myLooper()) {
                        if (!isDebug) {
                            return;
                        } else {
                            str2 = "Non main thread ！";
                        }
                    } else if (str.length() <= 10) {
                        C25561b.m104432b(str, j11);
                        return;
                    } else if (!isDebug) {
                        return;
                    } else {
                        str2 = "--->>> method name over length !";
                    }
                } else if (isDebug) {
                    return;
                } else {
                    str2 = "--->>> onTraceBegin parameter is Illegal !";
                }
            } catch (Throwable th2) {
                th2.printStackTrace();
                return;
            }
        } else if (isDebug) {
        }
        Log.e("LaunchManager", str2);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0029  */
    /* JADX WARN: Removed duplicated region for block: B:24:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void onTracePage(Activity activity, String str, boolean z11) {
        String str2;
        if (activity != null) {
            try {
                if (!TextUtils.isEmpty(str)) {
                    activity.getApplicationContext();
                    if (Looper.getMainLooper() == Looper.myLooper()) {
                        C25561b.m104426a(activity, str, z11);
                        return;
                    } else if (!isDebug) {
                        return;
                    } else {
                        str2 = "Non main thread ！";
                    }
                } else if (isDebug) {
                    return;
                } else {
                    str2 = "--->>> onTrace parameter is Illegal !";
                }
            } catch (Throwable th2) {
                th2.printStackTrace();
                return;
            }
        } else if (isDebug) {
        }
        Log.e("LaunchManager", str2);
    }

    public static void sendLaunchCache(Context context, String str) {
        if (context == null || str == null) {
            return;
        }
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            C25561b.m104428a(context, str);
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }
}
