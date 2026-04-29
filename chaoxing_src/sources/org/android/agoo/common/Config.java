package org.android.agoo.common;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.taobao.accs.ACCSManager;
import com.taobao.accs.utl.ALog;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class Config {
    public static final String AGOO_CLEAR_TIME = "agoo_clear_time";
    public static final String AGOO_UNREPORT_TIMES = "agoo_UnReport_times";
    public static final String KEY_DEVICE_TOKEN = "deviceId";
    public static final String PREFERENCES = "Agoo_AppStore";
    public static final String PROPERTY_APP_KEY = "agoo_app_key";
    public static final String PROPERTY_APP_VERSION = "app_version";
    public static final String PROPERTY_DEVICE_TOKEN = "app_device_token";
    public static final String PROPERTY_PUSH_USER_TOKEN = "app_push_user_token";
    public static final String PROPERTY_SECRET_KEY = "agoo_secret";
    public static final String PROPERTY_TT_ID = "app_tt_id";
    public static final String TAG = "Config";

    /* renamed from: a */
    public static String f141215a;

    /* renamed from: b */
    private static String f141216b;

    /* renamed from: c */
    private static boolean f141217c;

    /* renamed from: d */
    private static String f141218d;

    /* renamed from: e */
    private static String f141219e;

    /* renamed from: a */
    public static String m158019a(Context context) {
        String string = f141216b;
        if (!TextUtils.isEmpty(string)) {
            return string;
        }
        try {
            string = context.getSharedPreferences(PREFERENCES, 4).getString(PROPERTY_APP_KEY, null);
        } catch (Throwable th2) {
            ALog.m122466e(TAG, "getAgooAppKey", th2, new Object[0]);
        }
        if (TextUtils.isEmpty(string)) {
            ALog.m122467e(TAG, "getAgooAppKey null!!", new Object[0]);
        } else {
            ALog.m122465d(TAG, "getAgooAppKey", "appkey", string);
        }
        return string;
    }

    /* renamed from: b */
    public static String m158024b(Context context) {
        String string = f141218d;
        if (!TextUtils.isEmpty(string)) {
            return string;
        }
        try {
            string = context.getSharedPreferences(PREFERENCES, 4).getString(PROPERTY_SECRET_KEY, "");
        } catch (Throwable th2) {
            ALog.m122466e(TAG, "getAgooMessageSecret", th2, new Object[0]);
        }
        if (TextUtils.isEmpty(string)) {
            ALog.m122467e(TAG, "getAgooMessageSecret null!!", new Object[0]);
        } else {
            ALog.m122465d(TAG, "getAgooMessageSecret", "secret", string);
        }
        return string;
    }

    /* renamed from: c */
    public static String m158027c(Context context) {
        return TextUtils.isEmpty(f141215a) ? ACCSManager.getDefaultConfig(context) : f141215a;
    }

    /* renamed from: d */
    public static boolean m158029d(Context context) {
        return context.getSharedPreferences(PREFERENCES, 4).getInt(AGOO_UNREPORT_TIMES, 0) > 0;
    }

    /* renamed from: f */
    public static int m158031f(Context context) {
        try {
            return context.getSharedPreferences(PREFERENCES, 4).getInt(AGOO_UNREPORT_TIMES, 0);
        } catch (Throwable unused) {
            return 0;
        }
    }

    /* renamed from: e */
    public static void m158030e(Context context) {
        try {
            SharedPreferences.Editor editorEdit = context.getSharedPreferences(PREFERENCES, 4).edit();
            editorEdit.putInt(AGOO_UNREPORT_TIMES, 0);
            editorEdit.apply();
        } catch (Throwable unused) {
        }
    }

    /* renamed from: g */
    public static String m158032g(Context context) {
        String string;
        try {
            string = context.getSharedPreferences(PREFERENCES, 4).getString("deviceId", f141219e);
        } catch (Throwable th2) {
            ALog.m122466e(TAG, "getDeviceToken", th2, new Object[0]);
            string = null;
        }
        ALog.m122468i(TAG, "getDeviceToken", "token", string);
        return string;
    }

    /* renamed from: h */
    public static String m158033h(Context context) {
        try {
            return context.getSharedPreferences(PREFERENCES, 4).getString(PROPERTY_PUSH_USER_TOKEN, "");
        } catch (Throwable unused) {
            return null;
        }
    }

    public static void setAgooAppKey(Context context, String str) {
        try {
        } catch (Throwable th2) {
            ALog.m122466e(TAG, "setAgooAppKey", th2, new Object[0]);
        }
        if (TextUtils.isEmpty(str)) {
            ALog.m122467e(TAG, "setAgooAppKey appkey null", new Object[0]);
            return;
        }
        if (!TextUtils.isEmpty(f141216b)) {
            if (TextUtils.equals(str, f141216b)) {
                return;
            }
            ALog.m122467e(TAG, "setAgooAppKey error!", "new", str, "old", f141216b);
            return;
        }
        String strM158019a = m158019a(context);
        f141216b = str;
        if (TextUtils.equals(strM158019a, str)) {
            return;
        }
        f141217c = true;
        SharedPreferences.Editor editorEdit = context.getSharedPreferences(PREFERENCES, 4).edit();
        editorEdit.putString(PROPERTY_APP_KEY, str);
        editorEdit.apply();
        ALog.m122465d(TAG, "setAgooAppKey", "appkey", str);
    }

    /* renamed from: c */
    public static void m158028c(Context context, String str) {
        try {
            SharedPreferences.Editor editorEdit = context.getSharedPreferences(PREFERENCES, 4).edit();
            if (!TextUtils.isEmpty(str)) {
                editorEdit.putString(PROPERTY_PUSH_USER_TOKEN, str);
            }
            editorEdit.apply();
        } catch (Throwable unused) {
        }
    }

    /* renamed from: a */
    public static void m158022a(Context context, String str) {
        try {
        } catch (Throwable th2) {
            ALog.m122466e(TAG, "setAgooMessageSecret", th2, new Object[0]);
        }
        if (TextUtils.isEmpty(str)) {
            ALog.m122467e(TAG, "setAgooMessageSecret secret null", new Object[0]);
            return;
        }
        if (!TextUtils.isEmpty(f141218d)) {
            if (TextUtils.equals(str, f141218d)) {
                return;
            }
            ALog.m122467e(TAG, "setAgooMessageSecret error!", "new", str, "old", f141218d);
        } else {
            f141218d = str;
            SharedPreferences.Editor editorEdit = context.getSharedPreferences(PREFERENCES, 4).edit();
            editorEdit.putString(PROPERTY_SECRET_KEY, f141218d);
            editorEdit.apply();
            ALog.m122465d(TAG, "setAgooMessageSecret", "secret", str);
        }
    }

    /* renamed from: b */
    public static void m158025b(Context context, String str) {
        ALog.m122468i(TAG, "setDeviceToken", "token", str);
        if (TextUtils.isEmpty(str)) {
            return;
        }
        f141219e = str;
        try {
            SharedPreferences.Editor editorEdit = context.getSharedPreferences(PREFERENCES, 4).edit();
            editorEdit.putString("deviceId", str);
            editorEdit.apply();
        } catch (Throwable th2) {
            ALog.m122466e(TAG, "setDeviceToken", th2, new Object[0]);
        }
    }

    /* renamed from: b */
    public static boolean m158026b(Context context, long j11) {
        long j12;
        try {
            long j13 = context.getSharedPreferences(PREFERENCES, 4).getLong(AGOO_CLEAR_TIME, 0L);
            StringBuilder sb2 = new StringBuilder();
            sb2.append("now=");
            sb2.append(j11);
            sb2.append(",now - lastTime=");
            j12 = j11 - j13;
            sb2.append(j12);
            sb2.append(",istrue=");
            sb2.append(j12 > 86400000);
            ALog.m122465d("isClearTime", sb2.toString(), new Object[0]);
        } catch (Throwable unused) {
        }
        return j11 != 0 && j12 > 86400000;
    }

    /* renamed from: a */
    public static void m158020a(Context context, int i11) {
        try {
            SharedPreferences sharedPreferences = context.getSharedPreferences(PREFERENCES, 4);
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
            editorEdit.putInt(AGOO_UNREPORT_TIMES, sharedPreferences.getInt(AGOO_UNREPORT_TIMES, 0) + i11);
            editorEdit.apply();
        } catch (Throwable unused) {
        }
    }

    /* renamed from: a */
    public static boolean m158023a() {
        return f141217c;
    }

    /* renamed from: a */
    public static void m158021a(Context context, long j11) {
        try {
            SharedPreferences.Editor editorEdit = context.getSharedPreferences(PREFERENCES, 4).edit();
            editorEdit.putLong(AGOO_CLEAR_TIME, j11);
            editorEdit.apply();
        } catch (Throwable unused) {
        }
    }
}
