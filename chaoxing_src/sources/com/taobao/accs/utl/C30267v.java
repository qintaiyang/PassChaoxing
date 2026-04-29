package com.taobao.accs.utl;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.text.TextUtils;
import com.taobao.accs.client.AccsConfig;
import com.taobao.accs.common.Constants;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.taobao.accs.utl.v */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C30267v {
    public static final String SP_AGOO_BIND_FILE_NAME = "AGOO_BIND";

    /* renamed from: a */
    static int f115187a = -1;

    /* renamed from: b */
    private static final byte[] f115188b = new byte[0];

    /* renamed from: c */
    private static int f115189c = -1;

    /* renamed from: a */
    public static boolean m122571a(Context context) {
        if (context == null) {
            return false;
        }
        if (f115189c == -1) {
            f115189c = context.getApplicationInfo().targetSdkVersion;
        }
        return f115189c >= 26 && Build.VERSION.SDK_INT >= 26;
    }

    /* renamed from: c */
    public static void m122574c(Context context) {
        try {
            synchronized (f115188b) {
                SharedPreferences.Editor editorEdit = context.getSharedPreferences(Constants.SP_FILE_NAME, 0).edit();
                editorEdit.clear();
                editorEdit.apply();
            }
        } catch (Throwable th2) {
            ALog.m122466e("Utils", "clearAllSharePreferences", th2, new Object[0]);
        }
    }

    /* renamed from: f */
    public static void m122577f(Context context) {
        try {
            SharedPreferences.Editor editorEdit = context.getSharedPreferences("AGOO_BIND", 0).edit();
            editorEdit.clear();
            editorEdit.apply();
        } catch (Exception e11) {
            ALog.m122466e("Utils", "clearAgooBindCache", e11, new Object[0]);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v2, types: [int] */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* renamed from: b */
    public static int m122573b(Context context) {
        ?? r42;
        int i11 = f115187a;
        if (i11 != -1) {
            return i11;
        }
        try {
            try {
                synchronized (f115188b) {
                    try {
                        return context.getSharedPreferences(Constants.SP_FILE_NAME, 0).getInt(Constants.SP_KEY_DEBUG_MODE, 0);
                    } catch (Throwable th2) {
                        th = th2;
                        r42 = 0;
                        try {
                            throw th;
                        } catch (Throwable th3) {
                            th = th3;
                            ALog.m122466e("Utils", "getMode", th, new Object[0]);
                            return r42;
                        }
                    }
                }
            } catch (Throwable th4) {
                th = th4;
                r42 = context;
            }
        } catch (Throwable th5) {
            th = th5;
            r42 = 0;
        }
    }

    /* renamed from: e */
    public static boolean m122576e(Context context) {
        boolean zIsMainProcess;
        try {
            zIsMainProcess = UtilityImpl.isMainProcess(context);
        } catch (Throwable th2) {
            ALog.m122466e("Utils", "killservice", th2, new Object[0]);
            th2.printStackTrace();
            zIsMainProcess = true;
        }
        ALog.m122468i("Utils", "isMainProcess", "result", Boolean.valueOf(zIsMainProcess));
        return zIsMainProcess;
    }

    /* renamed from: d */
    public static void m122575d(Context context) {
        try {
            UtilityImpl.killService(context);
        } catch (Throwable th2) {
            ALog.m122466e("Utils", "killService", th2, new Object[0]);
        }
    }

    /* renamed from: a */
    public static void m122570a(Context context, int i11) {
        try {
            synchronized (f115188b) {
                f115187a = i11;
                SharedPreferences.Editor editorEdit = context.getSharedPreferences(Constants.SP_FILE_NAME, 0).edit();
                editorEdit.putInt(Constants.SP_KEY_DEBUG_MODE, i11);
                editorEdit.apply();
            }
        } catch (Throwable th2) {
            ALog.m122466e("Utils", "setMode", th2, new Object[0]);
        }
    }

    @Deprecated
    /* renamed from: a */
    public static void m122569a() {
        try {
            AccsConfig.build();
        } catch (Throwable th2) {
            ALog.m122466e("Utils", "initConfig", th2, new Object[0]);
            th2.printStackTrace();
        }
    }

    /* renamed from: a */
    public static String m122568a(Context context, String str, String str2) {
        String string = null;
        try {
            synchronized (f115188b) {
                string = context.getSharedPreferences(Constants.SP_FILE_NAME, 0).getString(str, null);
            }
            ALog.m122468i("Utils", "getSpValue", "value", string);
            if (!TextUtils.isEmpty(string)) {
                return string;
            }
            ALog.m122467e("Utils", "getSpValue use default!", new Object[0]);
            return str2;
        } catch (Throwable th2) {
            ALog.m122466e("Utils", "getSpValue fail", th2, new Object[0]);
            return string;
        }
    }

    /* renamed from: a */
    public static boolean m122572a(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }
}
