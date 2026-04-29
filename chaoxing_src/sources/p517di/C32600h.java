package p517di;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import com.chaoxing.mobile.chat.manager.C8719g2;
import com.chaoxing.securitylib.napi.SecurityLib;
import com.fanzhou.util.C26108n;
import de.C32522f;
import ie.C33960f;
import mm.C37784b;
import p010a9.C0112b;
import p740le.C37446k;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: di.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C32600h {

    /* renamed from: a */
    public static String f125966a = System.getProperty("http.agent", "");

    /* renamed from: b */
    public static String f125967b = "";

    /* renamed from: a */
    public static String m132534a(String userAgent) {
        StringBuilder sb2 = new StringBuilder();
        int length = userAgent.length();
        for (int i11 = 0; i11 < length; i11++) {
            char cCharAt = userAgent.charAt(i11);
            if (cCharAt <= 31 || cCharAt >= 127) {
                sb2.append(String.format("\\u%04x", Integer.valueOf(cCharAt)));
            } else {
                sb2.append(cCharAt);
            }
        }
        return sb2.toString();
    }

    /* renamed from: b */
    public static String m132535b() {
        return f125966a;
    }

    /* renamed from: c */
    public static String m132536c(Context context) throws PackageManager.NameNotFoundException {
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
            String string = C37446k.m153820g(context).toString();
            if (C33960f.m137127c(string)) {
                string = C32522f.m132397d();
            }
            return String.format(" (device:%s) %s %s/%s_%s_%s_android_phone_%s_%s (%s)_%s", Build.MODEL, "Language/" + string, "" + packageInfo.packageName, C8719g2.f28830l, "" + C26108n.f100227a, "" + packageInfo.versionName, "" + packageInfo.versionCode, "" + C0112b.m566g(), (C0112b.m563d() || C0112b.m561b()) ? "@Azeroth" : "@Kalimdor", "" + C37784b.m155438d());
        } catch (Exception e11) {
            e11.printStackTrace();
            return "";
        }
    }

    /* renamed from: d */
    public static String m132537d() {
        return " " + f125967b;
    }

    /* renamed from: e */
    public static void m132538e(Context context) {
        String strCryptUserAgent = SecurityLib.cryptUserAgent(m132536c(context), false);
        f125966a = m132534a(System.getProperty("http.agent", "") + " " + strCryptUserAgent);
        f125967b = strCryptUserAgent;
    }
}
