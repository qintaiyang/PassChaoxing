package p284n2;

import android.content.Context;
import android.preference.PreferenceManager;
import android.text.TextUtils;
import p026c2.C2655a;
import p026c2.C2656b;
import p203f2.C5837e;
import p264l2.C6120a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: n2.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C6274g {

    /* renamed from: a */
    public static String f19314a;

    /* renamed from: a */
    public static String m20903a(Context context) {
        String packageName;
        if (TextUtils.isEmpty(f19314a)) {
            try {
                packageName = context.getApplicationContext().getPackageName();
            } catch (Throwable th) {
                C6271d.m20878e(th);
                packageName = "";
            }
            f19314a = (packageName + "0000000000000000000000000000").substring(0, 24);
        }
        return f19314a;
    }

    /* renamed from: b */
    public static synchronized String m20904b(C6120a c6120a, Context context, String str, String str2) {
        String strM19674a;
        try {
            try {
                String string = PreferenceManager.getDefaultSharedPreferences(context).getString(str, str2);
                strM19674a = TextUtils.isEmpty(string) ? null : C5837e.m19674a(m20903a(context), string, str);
                if (!TextUtils.isEmpty(string) && TextUtils.isEmpty(strM19674a)) {
                    C2655a.m2069i(c6120a, C2656b.f2127m, C2656b.f2094J, String.format("%s,%s", str, string));
                }
            } catch (Exception e10) {
                C6271d.m20878e(e10);
            }
        } catch (Throwable th) {
            throw th;
        }
        return strM19674a;
    }

    /* renamed from: c */
    public static synchronized boolean m20905c(Context context, String str) {
        boolean zContains;
        try {
            zContains = PreferenceManager.getDefaultSharedPreferences(context).contains(str);
        } catch (Throwable th) {
            C6271d.m20878e(th);
            zContains = false;
        }
        return zContains;
    }

    /* renamed from: d */
    public static synchronized void m20906d(Context context, String str) {
        try {
            PreferenceManager.getDefaultSharedPreferences(context).edit().remove(str).apply();
        } finally {
        }
    }

    /* renamed from: e */
    public static synchronized void m20907e(C6120a c6120a, Context context, String str, String str2) {
        try {
            String strM19676c = C5837e.m19676c(m20903a(context), str2, str);
            if (!TextUtils.isEmpty(str2) && TextUtils.isEmpty(strM19676c)) {
                C2655a.m2069i(c6120a, C2656b.f2127m, C2656b.f2096K, String.format("%s,%s", str, str2));
            }
            PreferenceManager.getDefaultSharedPreferences(context).edit().putString(str, strM19676c).apply();
        } catch (Throwable th) {
            try {
                C6271d.m20878e(th);
            } finally {
            }
        }
    }
}
