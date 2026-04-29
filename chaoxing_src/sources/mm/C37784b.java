package mm;

import android.content.Context;
import androidx.annotation.NonNull;
import java.util.UUID;
import p540e9.SharedPreferencesC32779b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: mm.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C37784b {

    /* renamed from: a */
    public static final String f139484a = "appProfile";

    /* renamed from: b */
    public static final String f139485b = "uniqueId";

    /* renamed from: c */
    public static final String f139486c = "SP_KEY_UNIQUE_INTEGER_ID";

    /* renamed from: d */
    public static volatile String f139487d;

    /* renamed from: e */
    public static volatile int f139488e;

    /* renamed from: a */
    public static void m155435a(Context context) {
        if (f139487d == null) {
            synchronized (C37784b.class) {
                try {
                    if (f139487d == null) {
                        String string = SharedPreferencesC32779b.m133260k(context, f139484a).m133264h().getString("uniqueId", null);
                        if (string == null) {
                            string = SharedPreferencesC32779b.m133260k(context, f139484a).getString("uniqueId", null);
                        }
                        if (string == null || string.trim().length() < 8) {
                            string = UUID.randomUUID().toString().replaceAll("\\-", "");
                            SharedPreferencesC32779b.m133260k(context, f139484a).m133264h().edit().putString("uniqueId", string).apply();
                        }
                        f139487d = string;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    /* renamed from: b */
    public static void m155436b(Context context) {
        if (f139488e == 0) {
            synchronized (C37784b.class) {
                try {
                    if (f139488e == 0) {
                        int iHashCode = SharedPreferencesC32779b.m133260k(context, f139484a).m133264h().getInt(f139486c, 0);
                        if (iHashCode == 0) {
                            iHashCode = SharedPreferencesC32779b.m133260k(context, f139484a).getInt(f139486c, 0);
                        }
                        if (iHashCode == 0) {
                            iHashCode = UUID.randomUUID().toString().replaceAll("\\-", "").hashCode() & Integer.MAX_VALUE;
                            SharedPreferencesC32779b.m133260k(context, f139484a).m133264h().edit().putInt(f139486c, iHashCode).apply();
                        }
                        f139488e = iHashCode;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    /* renamed from: d */
    public static String m155438d() {
        return f139487d;
    }

    /* renamed from: e */
    public static String m155439e() {
        return f139488e + "";
    }

    /* renamed from: f */
    public static int m155440f() {
        return f139488e;
    }

    /* renamed from: c */
    public static void m155437c(@NonNull Context context) {
        m155435a(context);
        m155436b(context);
    }
}
