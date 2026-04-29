package com.huawei.hms.scankit.p319p;

import android.text.TextUtils;
import android.util.Log;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.scankit.p.o4 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C27718o4 {

    /* renamed from: a */
    private static final Pattern f104560a = Pattern.compile("[0-9]*[a-z|A-Z]*[一-龥]*");

    /* renamed from: a */
    private static Throwable m111788a(Throwable th2) {
        return th2;
    }

    /* renamed from: a */
    private static String m111787a(String str, boolean z11) {
        StringBuilder sb2 = new StringBuilder(512);
        if (!TextUtils.isEmpty(str)) {
            if (z11) {
                sb2.append(m111786a(str));
            } else {
                sb2.append(str);
            }
        }
        return sb2.toString();
    }

    /* renamed from: c */
    private static String m111793c(String str, String str2) {
        StringBuilder sb2 = new StringBuilder(512);
        if (!TextUtils.isEmpty(str)) {
            sb2.append(str);
        }
        if (!TextUtils.isEmpty(str2)) {
            sb2.append(m111786a(str2));
        }
        return sb2.toString();
    }

    /* renamed from: b */
    public static void m111792b(String str, String str2) {
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        Log.e(str, m111787a(str2, false));
    }

    /* renamed from: d */
    public static void m111794d(String str, String str2) {
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        Log.i(str, m111787a(str2, false));
    }

    /* renamed from: e */
    public static void m111795e(String str, String str2) {
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        Log.w(str, m111787a(str2, false));
    }

    /* renamed from: a */
    public static void m111789a(String str, String str2) {
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        Log.d(str, m111787a(str2, false));
    }

    /* renamed from: a */
    public static void m111790a(String str, String str2, String str3) {
        if (TextUtils.isEmpty(str2) && TextUtils.isEmpty(str3)) {
            return;
        }
        Log.i(str, m111793c(str2, str3));
    }

    /* renamed from: a */
    public static void m111791a(String str, String str2, Throwable th2) {
        if (TextUtils.isEmpty(str2) && th2 == null) {
            return;
        }
        Log.w(str, m111787a(str2, false), m111788a(th2));
    }

    /* renamed from: a */
    private static String m111786a(String str) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        int length = str.length();
        int i11 = 1;
        if (1 == length) {
            return String.valueOf('*');
        }
        StringBuilder sb2 = new StringBuilder(length);
        for (int i12 = 0; i12 < length; i12++) {
            char cCharAt = str.charAt(i12);
            if (f104560a.matcher(String.valueOf(cCharAt)).matches()) {
                if (i11 % 2 == 0) {
                    cCharAt = '*';
                }
                i11++;
            }
            sb2.append(cCharAt);
        }
        return sb2.toString();
    }
}
