package z102z;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import com.iflytek.cloud.msc.util.log.DebugLog;
import com.xiaomi.mipush.sdk.Constants;
import java.lang.reflect.Field;
import m90.C37700a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: z102z.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class C41836i {

    /* renamed from: a */
    public static String[][] f151854a = {new String[]{"=", Constants.COLON_SEPARATOR}, new String[]{",", "_"}};

    /* renamed from: b */
    public static String[][] f151855b = {new String[]{"os.manufact", Build.MANUFACTURER}, new String[]{"os.model", Build.MODEL}, new String[]{"os.product", Build.PRODUCT}, new String[]{"os.display", Build.DISPLAY}, new String[]{"os.host", Build.HOST}, new String[]{"os.id", Build.ID}, new String[]{"os.device", Build.DEVICE}, new String[]{"os.board", Build.BOARD}, new String[]{"os.brand", Build.BRAND}, new String[]{"os.user", Build.USER}, new String[]{"os.type", Build.TYPE}};

    /* renamed from: c */
    public static String[][] f151856c = {new String[]{"os.cpu", "CPU_ABI"}, new String[]{"os.cpu2", "CPU_ABI2"}, new String[]{"os.serial", "SERIAL"}, new String[]{"os.hardware", "HARDWARE"}, new String[]{"os.bootloader", "BOOTLOADER"}, new String[]{"os.radio", "RADIO"}};

    /* renamed from: d */
    public static C37700a f151857d = new C37700a();

    /* renamed from: e */
    public static boolean f151858e = false;

    /* renamed from: f */
    public static String f151859f = null;

    /* renamed from: a */
    public static String m169198a(Context context) {
        return "";
    }

    /* renamed from: b */
    public static String m169199b(String str) throws NoSuchFieldException {
        try {
            Field field = Build.class.getField(str);
            if (field != null) {
                return field.get(new Build()).toString();
            }
        } catch (Exception unused) {
        }
        return "unknown";
    }

    /* renamed from: d */
    public static synchronized C37700a m169201d(Context context) {
        if (f151858e) {
            return f151857d;
        }
        m169204g(context);
        return f151857d;
    }

    /* renamed from: e */
    public static String m169202e(Context context) {
        if (TextUtils.isEmpty(f151859f)) {
            try {
                int i11 = context.getResources().getConfiguration().screenLayout & 15;
                if (i11 >= 3) {
                    f151859f = "tablet";
                } else if (i11 >= 1) {
                    f151859f = "handset";
                } else {
                    f151859f = "unknow";
                }
            } catch (Throwable th2) {
                DebugLog.LogE(th2);
            }
        }
        DebugLog.LogS("get device type: " + f151859f);
        return f151859f;
    }

    /* renamed from: g */
    public static void m169204g(Context context) {
        try {
            f151857d.m154842e();
            f151857d.m154849n("os.system", "Android");
            m169200c(f151857d, context);
            DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
            f151857d.m154849n("os.resolution", displayMetrics.widthPixels + "*" + displayMetrics.heightPixels);
            f151857d.m154849n("os.density", "" + displayMetrics.density);
            f151857d.m154849n("os.version", Build.VERSION.SDK);
            f151857d.m154849n("os.release", Build.VERSION.RELEASE);
            f151857d.m154849n("os.incremental", Build.VERSION.INCREMENTAL);
            int i11 = 0;
            while (true) {
                String[][] strArr = f151855b;
                if (i11 >= strArr.length) {
                    break;
                }
                C37700a c37700a = f151857d;
                String[] strArr2 = strArr[i11];
                c37700a.m154849n(strArr2[0], strArr2[1]);
                i11++;
            }
            int i12 = 0;
            while (true) {
                String[][] strArr3 = f151856c;
                if (i12 >= strArr3.length) {
                    f151857d.m154849n("carrier", "");
                    f151857d.m154853s();
                    f151858e = true;
                    return;
                } else {
                    f151857d.m154849n(f151856c[i12][0], m169199b(strArr3[i12][1]));
                    i12++;
                }
            }
        } catch (Exception unused) {
            DebugLog.LogD("Failed to get prop Info");
            f151858e = false;
        } catch (Throwable unused2) {
            DebugLog.LogD("Failed to get property Info");
            f151858e = false;
        }
    }

    /* renamed from: c */
    public static void m169200c(C37700a c37700a, Context context) throws PackageManager.NameNotFoundException {
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
            ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(context.getPackageName(), 0);
            c37700a.m154849n("app.ver.name", packageInfo.versionName);
            c37700a.m154849n("app.ver.code", "" + packageInfo.versionCode);
            c37700a.m154849n("app.pkg", applicationInfo.packageName);
            c37700a.m154849n("app.path", applicationInfo.dataDir);
            c37700a.m154849n("app.name", applicationInfo.loadLabel(context.getPackageManager()).toString());
        } catch (Exception unused) {
        }
    }

    /* renamed from: f */
    public static C37700a m169203f(Context context) {
        C37700a c37700aM169201d = m169201d(context);
        C37700a c37700a = new C37700a();
        c37700a.m154845h(c37700aM169201d, "app.name");
        c37700a.m154845h(c37700aM169201d, "app.path");
        c37700a.m154845h(c37700aM169201d, "app.pkg");
        c37700a.m154845h(c37700aM169201d, "app.ver.name");
        c37700a.m154845h(c37700aM169201d, "app.ver.code");
        c37700a.m154845h(c37700aM169201d, "os.system");
        c37700a.m154845h(c37700aM169201d, "os.resolution");
        c37700a.m154845h(c37700aM169201d, "os.density");
        c37700a.m154845h(c37700aM169201d, "net.mac");
        c37700a.m154845h(c37700aM169201d, "os.imei");
        c37700a.m154845h(c37700aM169201d, "os.imsi");
        c37700a.m154845h(c37700aM169201d, "os.version");
        c37700a.m154845h(c37700aM169201d, "os.release");
        c37700a.m154845h(c37700aM169201d, "os.incremental");
        c37700a.m154845h(c37700aM169201d, "os.android_id");
        c37700a.m154845h(c37700aM169201d, "carrier");
        c37700a.m154845h(c37700aM169201d, f151855b[0][0]);
        c37700a.m154845h(c37700aM169201d, f151855b[1][0]);
        c37700a.m154845h(c37700aM169201d, f151855b[2][0]);
        c37700a.m154845h(c37700aM169201d, f151855b[3][0]);
        return c37700a;
    }
}
