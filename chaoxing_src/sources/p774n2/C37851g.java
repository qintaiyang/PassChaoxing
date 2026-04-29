package p774n2;

import android.content.Context;
import android.preference.PreferenceManager;
import android.text.TextUtils;
import p056c2.C3086a;
import p056c2.C3087b;
import p563f2.C32951e;
import p731l2.C37307a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: n2.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C37851g {

    /* renamed from: a */
    public static String f139773a;

    /* renamed from: a */
    public static String m155715a(Context context) {
        String packageName;
        if (TextUtils.isEmpty(f139773a)) {
            try {
                packageName = context.getApplicationContext().getPackageName();
            } catch (Throwable th2) {
                C37848d.m155690e(th2);
                packageName = "";
            }
            f139773a = (packageName + "0000000000000000000000000000").substring(0, 24);
        }
        return f139773a;
    }

    /* renamed from: b */
    public static synchronized String m155716b(C37307a c37307a, Context context, String str, String str2) {
        String strM133991a;
        try {
            try {
                String string = PreferenceManager.getDefaultSharedPreferences(context).getString(str, str2);
                strM133991a = TextUtils.isEmpty(string) ? null : C32951e.m133991a(m155715a(context), string, str);
                if (!TextUtils.isEmpty(string) && TextUtils.isEmpty(strM133991a)) {
                    C3086a.m4975i(c37307a, C3087b.f3584m, C3087b.f3551J, String.format("%s,%s", str, string));
                }
            } catch (Exception e11) {
                C37848d.m155690e(e11);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return strM133991a;
    }

    /* renamed from: c */
    public static synchronized boolean m155717c(Context context, String str) {
        boolean zContains;
        try {
            zContains = PreferenceManager.getDefaultSharedPreferences(context).contains(str);
        } catch (Throwable th2) {
            C37848d.m155690e(th2);
            zContains = false;
        }
        return zContains;
    }

    /* renamed from: d */
    public static synchronized void m155718d(Context context, String str) {
        try {
            PreferenceManager.getDefaultSharedPreferences(context).edit().remove(str).apply();
        } finally {
        }
    }

    /* renamed from: e */
    public static synchronized void m155719e(C37307a c37307a, Context context, String str, String str2) {
        try {
            String strM133993c = C32951e.m133993c(m155715a(context), str2, str);
            if (!TextUtils.isEmpty(str2) && TextUtils.isEmpty(strM133993c)) {
                C3086a.m4975i(c37307a, C3087b.f3584m, C3087b.f3553K, String.format("%s,%s", str, str2));
            }
            PreferenceManager.getDefaultSharedPreferences(context).edit().putString(str, strM133993c).apply();
        } catch (Throwable th2) {
            try {
                C37848d.m155690e(th2);
            } finally {
            }
        }
    }
}
