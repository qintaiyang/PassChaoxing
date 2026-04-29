package com.umeng.pagesdk;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import com.efs.sdk.base.EfsReporter;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class PageManger {
    public static final String TAG = "PageManger";

    /* renamed from: a */
    private static Context f120413a = null;

    /* renamed from: b */
    private static boolean f120414b = false;

    /* renamed from: c */
    private static EfsReporter f120415c = null;

    /* renamed from: d */
    private static PageConfigManger f120416d = null;

    /* renamed from: e */
    private static boolean f120417e = true;

    /* renamed from: f */
    private static float f120418f = 0.0f;
    public static boolean isDebug = true;

    public static void onTracePageBegin(Activity activity, String str) {
        try {
            onTracePageBegin(activity, str, false);
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    public static void onTracePageEnd(Activity activity, String str) {
        try {
            onTracePageEnd(activity, str, false);
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    public static Context getApplicationContext() {
        return f120413a;
    }

    public static PageConfigManger getPageConfigManger() {
        return f120416d;
    }

    public static float getRefreshRate() {
        return f120418f;
    }

    public static EfsReporter getReporter() {
        return f120415c;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x000f A[Catch: all -> 0x0033, TryCatch #0 {all -> 0x0033, blocks: (B:8:0x000f, B:10:0x0015, B:13:0x001c, B:15:0x0020, B:5:0x0007), top: B:20:0x0007 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void init(Context context, EfsReporter efsReporter) {
        String str;
        if (context == null || efsReporter == null) {
            try {
                if (isDebug) {
                    str = "init page manager error! parameter is null!";
                } else {
                    if (!isInit()) {
                        f120413a = context.getApplicationContext();
                        f120415c = efsReporter;
                        f120416d = new PageConfigManger(context, efsReporter);
                        f120414b = true;
                        return;
                    }
                    if (!isDebug) {
                        return;
                    } else {
                        str = "invalid init ！";
                    }
                }
            } catch (Throwable th2) {
                th2.printStackTrace();
                return;
            }
        }
        Log.e(TAG, str);
    }

    public static boolean isControlMainThread() {
        return f120417e;
    }

    public static boolean isInit() {
        return f120414b;
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:51:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void onTracePageBegin(Activity activity, String str, boolean z11) {
        String str2;
        if (activity != null) {
            try {
                if (TextUtils.isEmpty(str)) {
                    if (isDebug) {
                        return;
                    } else {
                        str2 = "tracePageBegin. parameter null!";
                    }
                } else if (z11 || !(str.equals("onCreate") || str.equals("onStart") || str.equals("onResume") || str.equals("onPause"))) {
                    if (str.length() <= 10) {
                        if (f120417e && !C31324e.m126940a(activity.getApplicationContext()) && isDebug) {
                            Log.e(TAG, "tracePageBegin. Non main process !");
                        }
                        String name = activity.getClass().getName();
                        if (f120418f <= 0.0f) {
                            f120418f = (Build.VERSION.SDK_INT >= 30 ? activity.getDisplay() : activity.getWindowManager().getDefaultDisplay()).getRefreshRate();
                        }
                        C31323d.m126938a(name, str, z11);
                        return;
                    }
                    if (!isDebug) {
                        return;
                    }
                    str2 = "tracePageBegin. method name is " + str + "method name over length !";
                } else if (!isDebug) {
                    return;
                } else {
                    str2 = "tracePageBegin. parameter illegality!";
                }
            } catch (Throwable th2) {
                th2.printStackTrace();
                return;
            }
        } else if (isDebug) {
        }
        Log.e(TAG, str2);
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:44:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void onTracePageEnd(Activity activity, String str, boolean z11) {
        String str2;
        if (activity != null) {
            try {
                if (TextUtils.isEmpty(str)) {
                    if (isDebug) {
                        return;
                    } else {
                        str2 = "tracePageEnd. parameter null!";
                    }
                } else if (z11 || !(str.equals("onCreate") || str.equals("onStart") || str.equals("onResume") || str.equals("onPause"))) {
                    if (str.length() <= 10) {
                        if (f120417e && !C31324e.m126940a(activity.getApplicationContext()) && isDebug) {
                            Log.e(TAG, "tracePageBegin. Non main process !");
                        }
                        C31323d.m126939b(activity.getClass().getName(), str, z11);
                        return;
                    }
                    if (!isDebug) {
                        return;
                    }
                    str2 = "tracePageEnd. method name is " + str + "method name over length !";
                } else if (!isDebug) {
                    return;
                } else {
                    str2 = "tracePageEnd. parameter illegality!";
                }
            } catch (Throwable th2) {
                th2.printStackTrace();
                return;
            }
        } else if (isDebug) {
        }
        Log.e(TAG, str2);
    }

    public static void setControlMainThread(boolean z11) {
        f120417e = z11;
    }
}
