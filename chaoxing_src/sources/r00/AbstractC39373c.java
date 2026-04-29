package r00;

import android.text.TextUtils;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: r00.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public abstract class AbstractC39373c {
    /* renamed from: a */
    public static boolean m160142a(String str) {
        if (TextUtils.isEmpty(str) || str.length() <= 500) {
            return true;
        }
        return false;
    }

    /* renamed from: b */
    public static boolean m160143b(String str) {
        if (TextUtils.isEmpty(str) || str.length() < 6 || str.length() > 500) {
            return false;
        }
        return true;
    }

    /* renamed from: c */
    public static boolean m160144c(String str) {
        if (TextUtils.isEmpty(str) || str.length() > 32) {
            return false;
        }
        return str.matches("^[0-9a-zA-Z_]+$");
    }

    /* renamed from: d */
    public static boolean m160145d(String str) {
        if (TextUtils.isEmpty(str) || str.length() > 50) {
            return false;
        }
        return str.matches("^[0-9a-zA-Z_]+$");
    }

    /* renamed from: e */
    public static boolean m160146e(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.matches("^[0-9]+$");
    }
}
