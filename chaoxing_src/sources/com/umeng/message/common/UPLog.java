package com.umeng.message.common;

import android.text.TextUtils;
import android.util.Log;
import com.umeng.message.proguard.AbstractC31173m8;
import com.umeng.message.proguard.AbstractC31273v9;
import com.umeng.message.proguard.C31292x6;
import com.umeng.message.proguard.C31294x8;
import com.umeng.message.proguard.C31295x9;
import com.umeng.message.proguard.RunnableC31290x4;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class UPLog {
    /* renamed from: a */
    public static String m126622a(String str) {
        if (TextUtils.isEmpty(str)) {
            return "UPush";
        }
        return "UPush." + str;
    }

    /* renamed from: e */
    public static void m126625e(String str, Throwable th2) {
        C31295x9.f120368d.mo2396e(m126622a(str), getStackTrace(th2));
    }

    /* renamed from: w */
    public static void m126628w(String str, Throwable th2) {
        C31295x9.f120368d.mo2399w(m126622a(str), getStackTrace(th2));
    }

    /* renamed from: d */
    public static void m126624d(String str, Object... objArr) {
        C31295x9.f120368d.mo2395d(m126622a(str), m126623a(objArr));
    }

    /* renamed from: i */
    public static void m126627i(String str, Object... objArr) {
        C31295x9.f120368d.mo2398i(m126622a(str), m126623a(objArr));
    }

    public static boolean isEnable() {
        return C31295x9.f120368d.f120369a;
    }

    public static void setEnable(boolean z11) {
        C31295x9.f120368d.f120369a = z11;
    }

    public static void upload() {
        C31295x9 c31295x9 = C31295x9.f120368d;
        c31295x9.getClass();
        if (AbstractC31273v9.f120311f) {
            C31294x8 c31294x8 = c31295x9.f120371c;
            if (c31294x8.f120366b) {
                return;
            }
            AbstractC31173m8.m126781b(new RunnableC31290x4(new C31292x6(), c31294x8));
            c31294x8.f120366b = true;
        }
    }

    /* renamed from: e */
    public static void m126626e(String str, Object... objArr) {
        C31295x9.f120368d.mo2396e(m126622a(str), m126623a(objArr));
    }

    public static String getStackTrace(Throwable th2) {
        return Log.getStackTraceString(th2);
    }

    /* renamed from: w */
    public static void m126629w(String str, Object... objArr) {
        C31295x9.f120368d.mo2399w(m126622a(str), m126623a(objArr));
    }

    /* renamed from: a */
    public static String m126623a(Object... objArr) {
        if (objArr != null && objArr.length != 0) {
            if (objArr.length == 1) {
                return String.valueOf(objArr[0]);
            }
            StringBuilder sb2 = new StringBuilder();
            sb2.append(objArr[0]);
            for (int i11 = 1; i11 < objArr.length; i11++) {
                Object obj = objArr[i11];
                if (obj != null) {
                    sb2.append(" ");
                    sb2.append(obj);
                }
            }
            return sb2.toString();
        }
        return "";
    }
}
