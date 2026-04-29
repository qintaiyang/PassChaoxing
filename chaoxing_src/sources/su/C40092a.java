package su;

import android.text.TextUtils;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: su.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C40092a {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: su.a$a */
    public static class a {

        /* renamed from: a */
        public String f146119a;

        /* renamed from: b */
        public int f146120b;

        /* renamed from: c */
        public int f146121c;

        /* renamed from: d */
        public int f146122d;
    }

    /* renamed from: a */
    public static a m162988a() {
        try {
            String strM162989b = m162989b();
            if (TextUtils.isEmpty(strM162989b)) {
                strM162989b = m162990c();
                if (TextUtils.isEmpty(strM162989b)) {
                    strM162989b = m162991d();
                }
            }
            if (TextUtils.isEmpty(strM162989b)) {
                return null;
            }
            a aVar = new a();
            try {
                aVar.f146119a = strM162989b;
                String[] strArrSplit = strM162989b.split("/")[1].split("\\.");
                aVar.f146120b = Integer.parseInt(strArrSplit[0]);
                aVar.f146121c = Integer.parseInt(strArrSplit[1]);
                aVar.f146122d = Integer.parseInt(strArrSplit[2]);
                return aVar;
            } catch (Throwable unused) {
                return aVar;
            }
        } catch (Throwable unused2) {
            return null;
        }
    }

    /* renamed from: b */
    public static String m162989b() {
        try {
            Class<?> cls = Class.forName("okhttp3.internal.Version");
            return (String) cls.getMethod("userAgent", null).invoke(cls, null);
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: c */
    public static String m162990c() {
        try {
            Class<?> cls = Class.forName("okhttp3.internal.Version");
            return (String) cls.getField("userAgent").get(cls);
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: d */
    public static String m162991d() {
        try {
            Class<?> cls = Class.forName("okhttp3.internal.Util");
            return (String) cls.getField("userAgent").get(cls);
        } catch (Throwable unused) {
            return null;
        }
    }
}
