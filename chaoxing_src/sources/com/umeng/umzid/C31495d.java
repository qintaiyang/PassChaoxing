package com.umeng.umzid;

import android.content.Context;
import android.content.SharedPreferences;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.text.TextUtils;
import android.util.Base64;
import java.io.UnsupportedEncodingException;
import java.lang.reflect.Method;
import p1096xr.C41468i;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.umzid.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C31495d {

    /* renamed from: a */
    public static String[] f120922a = {"com.bly.dkplat", "com.by.chaos", "com.lbe.parallel", "com.excelliance.dualaid", "com.excelliance.multiaccounts", "com.lody.virtual", "com.qihoo.magic"};

    /* renamed from: a */
    public static String m127217a(Context context) {
        try {
            Class<?> cls = Class.forName("com.umeng.commonsdk.statistics.common.DeviceConfig");
            Method declaredMethod = cls.getDeclaredMethod("getAndroidId", Context.class);
            if (declaredMethod == null) {
                return "";
            }
            declaredMethod.setAccessible(true);
            Object objInvoke = declaredMethod.invoke(cls, context);
            return (objInvoke == null || !(objInvoke instanceof String)) ? "" : (String) objInvoke;
        } catch (Throwable unused) {
            return "";
        }
    }

    /* renamed from: b */
    public static String m127220b(Context context) {
        SharedPreferences sharedPreferencesM127212a;
        if (context == null || (sharedPreferencesM127212a = C31492a.m127212a(context)) == null) {
            return "";
        }
        String string = sharedPreferencesM127212a.getString("inputDomain", "");
        return m127225c(string) ? m127218a(string) : string;
    }

    /* renamed from: c */
    public static String m127223c(Context context) {
        SharedPreferences sharedPreferencesM127212a;
        return (context == null || (sharedPreferencesM127212a = C31492a.m127212a(context)) == null) ? "" : sharedPreferencesM127212a.getString("uabc", "");
    }

    /* renamed from: d */
    public static String m127226d(Context context) {
        SharedPreferences sharedPreferencesM127212a;
        if (context == null || (sharedPreferencesM127212a = C31492a.m127212a(context)) == null) {
            return null;
        }
        return sharedPreferencesM127212a.getString("aaid", null);
    }

    /* renamed from: e */
    public static String m127228e(Context context) {
        try {
            Class<?> cls = Class.forName("com.umeng.commonsdk.statistics.common.DeviceConfig");
            Method declaredMethod = cls.getDeclaredMethod("getMac", Context.class);
            if (declaredMethod == null) {
                return "";
            }
            declaredMethod.setAccessible(true);
            Object objInvoke = declaredMethod.invoke(cls, context);
            return (objInvoke == null || !(objInvoke instanceof String)) ? "" : (String) objInvoke;
        } catch (Throwable unused) {
            return "";
        }
    }

    /* renamed from: f */
    public static String m127230f(Context context) {
        try {
            Class<?> cls = Class.forName("com.umeng.commonsdk.statistics.common.DeviceConfig");
            Method declaredMethod = cls.getDeclaredMethod("getOaid", Context.class);
            if (declaredMethod == null) {
                return "";
            }
            declaredMethod.setAccessible(true);
            Object objInvoke = declaredMethod.invoke(cls, context);
            return (objInvoke == null || !(objInvoke instanceof String)) ? "" : (String) objInvoke;
        } catch (Throwable unused) {
            return "";
        }
    }

    /* renamed from: g */
    public static boolean m127232g(Context context) {
        try {
            String path = context.getFilesDir().getPath();
            for (String str : f120922a) {
                if (path.contains(str)) {
                    return true;
                }
            }
        } catch (Throwable th2) {
            try {
                th2.printStackTrace();
            } catch (Throwable th3) {
                th3.printStackTrace();
                return false;
            }
        }
        return false;
    }

    /* renamed from: j */
    public static boolean m127235j(Context context) {
        try {
            String property = System.getProperty("http.proxyHost");
            String property2 = System.getProperty("http.proxyPort");
            if (property2 == null) {
                property2 = "-1";
            }
            return (TextUtils.isEmpty(property) || Integer.parseInt(property2) == -1) ? false : true;
        } catch (Throwable th2) {
            th2.printStackTrace();
            return false;
        }
    }

    /* renamed from: a */
    public static String m127218a(String str) {
        try {
            return new String(Base64.decode(str.getBytes("UTF-8"), 2));
        } catch (UnsupportedEncodingException unused) {
            return "";
        }
    }

    /* renamed from: b */
    public static String m127221b(String str) {
        try {
            return Base64.encodeToString(str.getBytes("UTF-8"), 2);
        } catch (UnsupportedEncodingException unused) {
            return "";
        }
    }

    /* renamed from: c */
    public static void m127224c(Context context, String str) {
        SharedPreferences sharedPreferencesM127212a;
        SharedPreferences.Editor editorEdit;
        if (context == null || TextUtils.isEmpty(str) || (sharedPreferencesM127212a = C31492a.m127212a(context)) == null || (editorEdit = sharedPreferencesM127212a.edit()) == null) {
            return;
        }
        editorEdit.putString("resetToken", str).commit();
    }

    /* renamed from: d */
    public static void m127227d(Context context, String str) {
        SharedPreferences sharedPreferencesM127212a;
        SharedPreferences.Editor editorEdit;
        if (context == null || TextUtils.isEmpty(str) || (sharedPreferencesM127212a = C31492a.m127212a(context)) == null || (editorEdit = sharedPreferencesM127212a.edit()) == null) {
            return;
        }
        editorEdit.putString("uabc", str).commit();
    }

    /* renamed from: e */
    public static void m127229e(Context context, String str) {
        SharedPreferences sharedPreferencesM127212a;
        SharedPreferences.Editor editorEdit;
        if (context == null || str == null || TextUtils.isEmpty(str) || (sharedPreferencesM127212a = C31492a.m127212a(context)) == null || (editorEdit = sharedPreferencesM127212a.edit()) == null) {
            return;
        }
        editorEdit.putString("aaid", str).commit();
    }

    /* renamed from: f */
    public static void m127231f(Context context, String str) {
        SharedPreferences sharedPreferencesM127212a;
        SharedPreferences.Editor editorEdit;
        if (context == null || str == null || TextUtils.isEmpty(str) || (sharedPreferencesM127212a = C31492a.m127212a(context)) == null || (editorEdit = sharedPreferencesM127212a.edit()) == null) {
            return;
        }
        editorEdit.putString("zdata", str).commit();
    }

    /* renamed from: h */
    public static boolean m127233h(Context context) {
        try {
            Class<?> cls = Class.forName("com.umeng.commonsdk.utils.UMUtils");
            Method declaredMethod = cls.getDeclaredMethod("isMainProgress", Context.class);
            if (declaredMethod != null) {
                declaredMethod.setAccessible(true);
                return ((Boolean) declaredMethod.invoke(cls, context)).booleanValue();
            }
        } catch (Throwable unused) {
        }
        return true;
    }

    /* renamed from: i */
    public static boolean m127234i(Context context) {
        NetworkInfo networkInfo;
        if (context == null) {
            return false;
        }
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            if (connectivityManager == null || (networkInfo = connectivityManager.getNetworkInfo(17)) == null) {
                return false;
            }
            return networkInfo.isConnected();
        } catch (Throwable th2) {
            th2.printStackTrace();
            return false;
        }
    }

    /* renamed from: a */
    public static void m127219a(Context context, String str) {
        SharedPreferences sharedPreferencesM127212a;
        SharedPreferences.Editor editorEdit;
        String strM127221b = m127221b(str);
        if (context == null || strM127221b == null || TextUtils.isEmpty(strM127221b) || (sharedPreferencesM127212a = C31492a.m127212a(context)) == null || (editorEdit = sharedPreferencesM127212a.edit()) == null) {
            return;
        }
        editorEdit.putString("mac", strM127221b).commit();
    }

    /* renamed from: b */
    public static void m127222b(Context context, String str) {
        SharedPreferences sharedPreferencesM127212a;
        SharedPreferences.Editor editorEdit;
        String strM127221b = m127221b(str);
        if (context == null || strM127221b == null || TextUtils.isEmpty(strM127221b) || (sharedPreferencesM127212a = C31492a.m127212a(context)) == null || (editorEdit = sharedPreferencesM127212a.edit()) == null) {
            return;
        }
        editorEdit.putString(C41468i.f150785a, strM127221b).commit();
    }

    /* renamed from: c */
    public static boolean m127225c(String str) {
        return !TextUtils.isEmpty(str) && str.equals(m127221b(m127218a(str)));
    }
}
