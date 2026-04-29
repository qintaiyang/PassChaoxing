package p1003v;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import com.xiaomi.mipush.sdk.Constants;
import java.util.UUID;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: v.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C40593a {
    /* renamed from: b */
    public static boolean m165173b(Context context) {
        ConnectivityManager connectivityManager;
        NetworkInfo activeNetworkInfo;
        return m165174c(context, "android.permission.INTERNET") && (connectivityManager = (ConnectivityManager) context.getSystemService("connectivity")) != null && (activeNetworkInfo = connectivityManager.getActiveNetworkInfo()) != null && activeNetworkInfo.isAvailable();
    }

    /* renamed from: d */
    public static SharedPreferences m165175d(Context context) {
        return context.getSharedPreferences("iflytek_collect_state", 0);
    }

    /* renamed from: a */
    public static String m165172a() {
        return UUID.randomUUID().toString().replace(Constants.ACCEPT_TIME_SEPARATOR_SERVER, "");
    }

    /* renamed from: c */
    public static boolean m165174c(Context context, String str) {
        PackageManager packageManager = context.getPackageManager();
        if (packageManager != null && packageManager.checkPermission(str, context.getPackageName()) == 0) {
            return true;
        }
        return false;
    }
}
