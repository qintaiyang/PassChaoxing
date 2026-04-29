package com.umeng.analytics.pro;

import android.util.Log;
import com.xiaomi.mipush.sdk.Constants;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.analytics.pro.bs */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C30776bs {

    /* renamed from: a */
    private static final String f117922a = "OpenId";

    /* renamed from: b */
    private static boolean f117923b;

    /* renamed from: a */
    public static void m125281a(boolean z11) {
        Log.d(f117922a, "setDebug:" + z11);
        f117923b = z11;
    }

    /* renamed from: b */
    public static void m125282b(String str, Object... objArr) {
        if (f117923b) {
            Log.i(f117922a, m125285e(str, objArr));
        }
    }

    /* renamed from: c */
    public static void m125283c(String str, Object... objArr) {
        if (f117923b) {
            Log.w(f117922a, m125285e(str, objArr));
        }
    }

    /* renamed from: d */
    public static void m125284d(String str, Object... objArr) {
        if (f117923b) {
            Log.e(f117922a, m125285e(str, objArr));
        }
    }

    /* renamed from: e */
    private static String m125285e(String str, Object... objArr) {
        if (str == null && objArr == null) {
            return "";
        }
        StringBuilder sb2 = new StringBuilder();
        if (str == null) {
            str = Constants.ACCEPT_TIME_SEPARATOR_SERVER;
        }
        int i11 = 0;
        sb2.append(String.format("[%s] ", str));
        if (objArr != null) {
            int length = objArr.length;
            while (true) {
                int i12 = i11 + 1;
                if (i12 >= objArr.length) {
                    break;
                }
                sb2.append(m125279a(objArr[i11], objArr[i12]));
                if (i12 < length - 1) {
                    sb2.append(",");
                }
                i11 += 2;
            }
            if (i11 == objArr.length - 1) {
                sb2.append(objArr[i11]);
            }
        }
        return sb2.toString();
    }

    /* renamed from: a */
    public static void m125280a(String str, Object... objArr) {
        if (f117923b) {
            Log.d(f117922a, m125285e(str, objArr));
        }
    }

    /* renamed from: a */
    private static String m125279a(Object obj, Object obj2) {
        if (obj == null) {
            obj = "";
        }
        if (obj2 == null) {
            obj2 = "";
        }
        return String.format("%s:%s", obj, obj2);
    }
}
