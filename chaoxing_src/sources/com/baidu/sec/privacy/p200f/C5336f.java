package com.baidu.sec.privacy.p200f;

import android.content.Context;
import android.text.TextUtils;
import android.util.Base64;
import com.baidu.sec.privacy.p197d.C5325a;
import com.baidu.sec.privacy.p198e.p199d.InterfaceC5330a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.sec.privacy.f.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5336f {
    /* renamed from: a */
    public static boolean m16915a(Context context, int i11) {
        if (C5325a.m16803b(i11)) {
            return m16917b(context, i11);
        }
        return false;
    }

    /* renamed from: a */
    public static int m16910a(Context context, int i11, String str, int i12, boolean z11, InterfaceC5330a<Integer> interfaceC5330a, Object... objArr) {
        int iM16793a;
        try {
            if (C5325a.m16803b(i11)) {
                String str2 = i11 + "";
                if (!TextUtils.isEmpty(str)) {
                    str2 = str2 + Base64.encodeToString(str.getBytes(), 0);
                }
                if (!m16916a(str2)) {
                    if (C5325a.m16798a(str2) && (iM16793a = C5325a.m16793a(str2, i12)) != i12) {
                        return iM16793a;
                    }
                    if (m16917b(context, i11)) {
                        int iIntValue = interfaceC5330a.mo16840a(str, objArr).intValue();
                        if (iIntValue != i12) {
                            C5325a.m16800b(str2, iIntValue);
                        }
                        return iIntValue;
                    }
                    return m16911a(context, i12, z11);
                }
                if (m16917b(context, i11)) {
                    int iIntValue2 = interfaceC5330a.mo16840a(str, objArr).intValue();
                    if (iIntValue2 == i12) {
                        if (C5325a.m16798a(str2)) {
                            return C5325a.m16793a(str2, i12);
                        }
                    } else {
                        C5325a.m16800b(str2, iIntValue2);
                        return iIntValue2;
                    }
                } else {
                    if (C5325a.m16798a(str2)) {
                        int iM16793a2 = C5325a.m16793a(str2, i12);
                        return iM16793a2 == i12 ? m16911a(context, i12, z11) : iM16793a2;
                    }
                    return m16911a(context, i12, z11);
                }
            }
            return i12;
        } catch (Throwable th2) {
            C5333c.m16870a(th2);
            return i12;
        }
    }

    /* renamed from: b */
    public static boolean m16917b(Context context, int i11) {
        if (C5325a.m16797a(i11)) {
            return true;
        }
        return C5333c.m16875d(context);
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0014  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String m16912a(Context context, int i11, String str, boolean z11, InterfaceC5330a<String> interfaceC5330a, Object... objArr) {
        boolean z12;
        if (i11 == 64) {
            try {
                z12 = !C5325a.m16802b();
            } catch (Throwable th2) {
                C5333c.m16870a(th2);
                return "";
            }
        }
        if (z12 && !C5325a.m16803b(i11)) {
            return "";
        }
        String str2 = i11 + "";
        if (!TextUtils.isEmpty(str)) {
            str2 = str2 + Base64.encodeToString(str.getBytes(), 0);
        }
        if (!m16916a(str2)) {
            if (C5325a.m16798a(str2)) {
                String strM16795a = C5325a.m16795a(str2, "");
                if (!TextUtils.isEmpty(strM16795a)) {
                    return strM16795a;
                }
            }
            if (z12 ? m16917b(context, i11) : true) {
                String strMo16840a = interfaceC5330a.mo16840a(str, objArr);
                if (!TextUtils.isEmpty(strMo16840a)) {
                    C5325a.m16801b(str2, strMo16840a);
                }
                return strMo16840a;
            }
            return m16914a(context, z11);
        }
        if (z12 ? m16917b(context, i11) : true) {
            String strMo16840a2 = interfaceC5330a.mo16840a(str, objArr);
            if (TextUtils.isEmpty(strMo16840a2)) {
                return C5325a.m16798a(str2) ? C5325a.m16795a(str2, "") : "";
            }
            C5325a.m16801b(str2, strMo16840a2);
            return strMo16840a2;
        }
        if (C5325a.m16798a(str2)) {
            String strM16795a2 = C5325a.m16795a(str2, "");
            return TextUtils.isEmpty(strM16795a2) ? m16914a(context, z11) : strM16795a2;
        }
        return m16914a(context, z11);
    }

    /* renamed from: a */
    public static String m16913a(Context context, int i11, boolean z11, InterfaceC5330a<String> interfaceC5330a, Object... objArr) {
        return m16912a(context, i11, null, z11, interfaceC5330a, objArr);
    }

    /* renamed from: a */
    public static boolean m16916a(String str) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(str);
        sb2.append("la_in");
        return System.currentTimeMillis() - C5325a.m16794a(sb2.toString(), 0L) >= 86400000;
    }

    /* renamed from: a */
    public static String m16914a(Context context, boolean z11) {
        return !z11 ? "" : !C5333c.m16874c(context) ? "-1000" : "-1001";
    }

    /* renamed from: a */
    public static int m16911a(Context context, int i11, boolean z11) {
        return !z11 ? i11 : !C5333c.m16874c(context) ? -1000 : -1001;
    }
}
