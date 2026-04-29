package com.baidu.sec.privacy.p167f;

import android.content.Context;
import android.text.TextUtils;
import android.util.Base64;
import androidx.core.app.NotificationManagerCompat;
import com.baidu.sec.privacy.p164d.C4799a;
import com.baidu.sec.privacy.p165e.p166d.InterfaceC4804a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.sec.privacy.f.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4810f {
    /* renamed from: a */
    public static boolean m13634a(Context context, int i9) {
        if (C4799a.m13522b(i9)) {
            return m13636b(context, i9);
        }
        return false;
    }

    /* renamed from: a */
    public static int m13629a(Context context, int i9, String str, int i10, boolean z9, InterfaceC4804a<Integer> interfaceC4804a, Object... objArr) {
        int iM13512a;
        try {
            if (C4799a.m13522b(i9)) {
                String str2 = i9 + "";
                if (!TextUtils.isEmpty(str)) {
                    str2 = str2 + Base64.encodeToString(str.getBytes(), 0);
                }
                if (!m13635a(str2)) {
                    if (C4799a.m13517a(str2) && (iM13512a = C4799a.m13512a(str2, i10)) != i10) {
                        return iM13512a;
                    }
                    if (m13636b(context, i9)) {
                        int iIntValue = interfaceC4804a.mo13559a(str, objArr).intValue();
                        if (iIntValue != i10) {
                            C4799a.m13519b(str2, iIntValue);
                        }
                        return iIntValue;
                    }
                    return m13630a(context, i10, z9);
                }
                if (m13636b(context, i9)) {
                    int iIntValue2 = interfaceC4804a.mo13559a(str, objArr).intValue();
                    if (iIntValue2 == i10) {
                        if (C4799a.m13517a(str2)) {
                            return C4799a.m13512a(str2, i10);
                        }
                    } else {
                        C4799a.m13519b(str2, iIntValue2);
                        return iIntValue2;
                    }
                } else {
                    if (C4799a.m13517a(str2)) {
                        int iM13512a2 = C4799a.m13512a(str2, i10);
                        return iM13512a2 == i10 ? m13630a(context, i10, z9) : iM13512a2;
                    }
                    return m13630a(context, i10, z9);
                }
            }
            return i10;
        } catch (Throwable th) {
            C4807c.m13589a(th);
            return i10;
        }
    }

    /* renamed from: b */
    public static boolean m13636b(Context context, int i9) {
        if (C4799a.m13516a(i9)) {
            return true;
        }
        return C4807c.m13594d(context);
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0014  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String m13631a(Context context, int i9, String str, boolean z9, InterfaceC4804a<String> interfaceC4804a, Object... objArr) {
        boolean z10;
        if (i9 == 64) {
            try {
                z10 = !C4799a.m13521b();
            } catch (Throwable th) {
                C4807c.m13589a(th);
                return "";
            }
        }
        if (z10 && !C4799a.m13522b(i9)) {
            return "";
        }
        String str2 = i9 + "";
        if (!TextUtils.isEmpty(str)) {
            str2 = str2 + Base64.encodeToString(str.getBytes(), 0);
        }
        if (!m13635a(str2)) {
            if (C4799a.m13517a(str2)) {
                String strM13514a = C4799a.m13514a(str2, "");
                if (!TextUtils.isEmpty(strM13514a)) {
                    return strM13514a;
                }
            }
            if (z10 ? m13636b(context, i9) : true) {
                String strMo13559a = interfaceC4804a.mo13559a(str, objArr);
                if (!TextUtils.isEmpty(strMo13559a)) {
                    C4799a.m13520b(str2, strMo13559a);
                }
                return strMo13559a;
            }
            return m13633a(context, z9);
        }
        if (z10 ? m13636b(context, i9) : true) {
            String strMo13559a2 = interfaceC4804a.mo13559a(str, objArr);
            if (TextUtils.isEmpty(strMo13559a2)) {
                return C4799a.m13517a(str2) ? C4799a.m13514a(str2, "") : "";
            }
            C4799a.m13520b(str2, strMo13559a2);
            return strMo13559a2;
        }
        if (C4799a.m13517a(str2)) {
            String strM13514a2 = C4799a.m13514a(str2, "");
            return TextUtils.isEmpty(strM13514a2) ? m13633a(context, z9) : strM13514a2;
        }
        return m13633a(context, z9);
    }

    /* renamed from: a */
    public static String m13632a(Context context, int i9, boolean z9, InterfaceC4804a<String> interfaceC4804a, Object... objArr) {
        return m13631a(context, i9, null, z9, interfaceC4804a, objArr);
    }

    /* renamed from: a */
    public static boolean m13635a(String str) {
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append("la_in");
        return System.currentTimeMillis() - C4799a.m13513a(sb.toString(), 0L) >= 86400000;
    }

    /* renamed from: a */
    public static String m13633a(Context context, boolean z9) {
        return !z9 ? "" : !C4807c.m13593c(context) ? "-1000" : "-1001";
    }

    /* renamed from: a */
    public static int m13630a(Context context, int i9, boolean z9) {
        if (!z9) {
            return i9;
        }
        if (C4807c.m13593c(context)) {
            return -1001;
        }
        return NotificationManagerCompat.IMPORTANCE_UNSPECIFIED;
    }
}
