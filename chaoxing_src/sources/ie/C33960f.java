package ie;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.os.Build;
import java.util.Collection;
import java.util.Objects;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: ie.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C33960f {

    /* renamed from: a */
    public static final String f129428a = "PUBLIC_TAG_CLICK";

    /* renamed from: b */
    public static final long f129429b = 300;

    /* renamed from: d */
    public static boolean m137128d(CharSequence... charSequences) {
        if (charSequences == null || charSequences.length == 0) {
            return true;
        }
        for (CharSequence charSequence : charSequences) {
            if (charSequence == null || charSequence.toString().trim().length() == 0) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: f */
    public static boolean m137130f(CharSequence... charSequences) {
        if (charSequences == null || charSequences.length == 0) {
            return true;
        }
        for (CharSequence charSequence : charSequences) {
            if (charSequence == null || charSequence.length() == 0) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: g */
    public static boolean m137131g(Collection... collections) {
        if (collections == null || collections.length == 0) {
            return true;
        }
        for (Collection collection : collections) {
            if (collection == null || collection.isEmpty()) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: b */
    public static boolean m137126b(String a11, String b11) {
        return a11 != null ? a11.equalsIgnoreCase(b11) : b11 == null;
    }

    @Deprecated
    /* renamed from: c */
    public static boolean m137127c(CharSequence charSequences) {
        return charSequences == null || charSequences.toString().trim().length() == 0;
    }

    @Deprecated
    /* renamed from: e */
    public static boolean m137129e(CharSequence charSequences) {
        return charSequences == null || charSequences.length() == 0;
    }

    /* renamed from: i */
    public static boolean m137133i() {
        return m137132h(f129428a, 300L);
    }

    /* renamed from: j */
    public static boolean m137134j(long time) {
        return m137132h(f129428a, time);
    }

    /* renamed from: m */
    public static boolean m137137m(CharSequence charSequences) {
        return charSequences != null && charSequences.toString().trim().length() > 0;
    }

    /* renamed from: o */
    public static boolean m137139o(CharSequence charSequences) {
        return charSequences != null && charSequences.toString().trim().length() > 0;
    }

    /* renamed from: a */
    public static boolean m137125a(Object a11, Object b11) {
        return Objects.equals(a11, b11);
    }

    /* renamed from: h */
    public static boolean m137132h(String tag, long time) {
        return C33957c.m137119a(tag, time);
    }

    @Deprecated
    /* renamed from: k */
    public static boolean m137135k(Context context) {
        NetworkInfo activeNetworkInfo;
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getApplicationContext().getSystemService("connectivity");
        if (connectivityManager == null) {
            return false;
        }
        if (Build.VERSION.SDK_INT >= 23) {
            NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(connectivityManager.getActiveNetwork());
            if (networkCapabilities == null || !networkCapabilities.hasTransport(0)) {
                return false;
            }
            return true;
        }
        try {
            activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
        } catch (Throwable th2) {
            th2.printStackTrace();
            activeNetworkInfo = null;
        }
        if (activeNetworkInfo == null || activeNetworkInfo.getType() != 0) {
            return false;
        }
        return true;
    }

    /* renamed from: l */
    public static boolean m137136l(Context context) {
        NetworkInfo activeNetworkInfo;
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getApplicationContext().getSystemService("connectivity");
        if (connectivityManager == null) {
            return false;
        }
        try {
            activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
        } catch (Throwable th2) {
            th2.printStackTrace();
            activeNetworkInfo = null;
        }
        if (activeNetworkInfo == null || !activeNetworkInfo.isConnected()) {
            return false;
        }
        return true;
    }

    /* renamed from: n */
    public static boolean m137138n(CharSequence... charSequences) {
        return !m137128d(charSequences);
    }

    /* renamed from: p */
    public static boolean m137140p(CharSequence... charSequences) {
        return !m137130f(charSequences);
    }

    /* renamed from: q */
    public static boolean m137141q(Collection... collections) {
        return !m137131g(collections);
    }

    /* renamed from: r */
    public static boolean m137142r(Context context) {
        NetworkInfo activeNetworkInfo;
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getApplicationContext().getSystemService("connectivity");
        if (connectivityManager == null) {
            return false;
        }
        if (Build.VERSION.SDK_INT >= 23) {
            NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(connectivityManager.getActiveNetwork());
            if (networkCapabilities == null || !networkCapabilities.hasTransport(1)) {
                return false;
            }
            return true;
        }
        try {
            activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
        } catch (Throwable th2) {
            th2.printStackTrace();
            activeNetworkInfo = null;
        }
        if (activeNetworkInfo == null || activeNetworkInfo.getType() != 1) {
            return false;
        }
        return true;
    }
}
