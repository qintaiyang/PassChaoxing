package p367v;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import java.util.UUID;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: v.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C7409a {
    /* renamed from: b */
    public static boolean m24795b(Context context) {
        ConnectivityManager connectivityManager;
        NetworkInfo activeNetworkInfo;
        return m24796c(context, "android.permission.INTERNET") && (connectivityManager = (ConnectivityManager) context.getSystemService("connectivity")) != null && (activeNetworkInfo = connectivityManager.getActiveNetworkInfo()) != null && activeNetworkInfo.isAvailable();
    }

    /* renamed from: d */
    public static SharedPreferences m24797d(Context context) {
        return context.getSharedPreferences("iflytek_collect_state", 0);
    }

    /* renamed from: a */
    public static String m24794a() {
        return UUID.randomUUID().toString().replace("-", "");
    }

    /* renamed from: c */
    public static boolean m24796c(Context context, String str) {
        PackageManager packageManager = context.getPackageManager();
        if (packageManager != null && packageManager.checkPermission(str, context.getPackageName()) == 0) {
            return true;
        }
        return false;
    }
}
