package z102z;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import anet.channel.strategy.dispatch.DispatchConstants;
import com.iflytek.cloud.msc.util.log.DebugLog;
import java.lang.reflect.Field;
import m90.C6252a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: z102z.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class C7876i {

    /* renamed from: a */
    public static String[][] f24580a = {new String[]{"=", ":"}, new String[]{",", "_"}};

    /* renamed from: b */
    public static String[][] f24581b = {new String[]{"os.manufact", Build.MANUFACTURER}, new String[]{"os.model", Build.MODEL}, new String[]{"os.product", Build.PRODUCT}, new String[]{"os.display", Build.DISPLAY}, new String[]{"os.host", Build.HOST}, new String[]{"os.id", Build.ID}, new String[]{"os.device", Build.DEVICE}, new String[]{"os.board", Build.BOARD}, new String[]{"os.brand", Build.BRAND}, new String[]{"os.user", Build.USER}, new String[]{"os.type", Build.TYPE}};

    /* renamed from: c */
    public static String[][] f24582c = {new String[]{"os.cpu", "CPU_ABI"}, new String[]{"os.cpu2", "CPU_ABI2"}, new String[]{"os.serial", "SERIAL"}, new String[]{"os.hardware", "HARDWARE"}, new String[]{"os.bootloader", "BOOTLOADER"}, new String[]{"os.radio", "RADIO"}};

    /* renamed from: d */
    public static C6252a f24583d = new C6252a();

    /* renamed from: e */
    public static boolean f24584e = false;

    /* renamed from: f */
    public static String f24585f = null;

    /* renamed from: a */
    public static String m26010a(Context context) {
        return "";
    }

    /* renamed from: b */
    public static String m26011b(String str) throws NoSuchFieldException {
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
    public static synchronized C6252a m26013d(Context context) {
        if (f24584e) {
            return f24583d;
        }
        m26016g(context);
        return f24583d;
    }

    /* renamed from: e */
    public static String m26014e(Context context) {
        if (TextUtils.isEmpty(f24585f)) {
            try {
                int i9 = context.getResources().getConfiguration().screenLayout & 15;
                if (i9 >= 3) {
                    f24585f = "tablet";
                } else if (i9 >= 1) {
                    f24585f = "handset";
                } else {
                    f24585f = "unknow";
                }
            } catch (Throwable th) {
                DebugLog.LogE(th);
            }
        }
        DebugLog.LogS("get device type: " + f24585f);
        return f24585f;
    }

    /* renamed from: g */
    public static void m26016g(Context context) {
        try {
            f24583d.m20751e();
            f24583d.m20758n("os.system", "Android");
            m26012c(f24583d, context);
            DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
            f24583d.m20758n("os.resolution", displayMetrics.widthPixels + "*" + displayMetrics.heightPixels);
            f24583d.m20758n("os.density", "" + displayMetrics.density);
            f24583d.m20758n("os.version", Build.VERSION.SDK);
            f24583d.m20758n("os.release", Build.VERSION.RELEASE);
            f24583d.m20758n("os.incremental", Build.VERSION.INCREMENTAL);
            int i9 = 0;
            while (true) {
                String[][] strArr = f24581b;
                if (i9 >= strArr.length) {
                    break;
                }
                C6252a c6252a = f24583d;
                String[] strArr2 = strArr[i9];
                c6252a.m20758n(strArr2[0], strArr2[1]);
                i9++;
            }
            int i10 = 0;
            while (true) {
                String[][] strArr3 = f24582c;
                if (i10 >= strArr3.length) {
                    f24583d.m20758n(DispatchConstants.CARRIER, "");
                    f24583d.m20762s();
                    f24584e = true;
                    return;
                } else {
                    f24583d.m20758n(f24582c[i10][0], m26011b(strArr3[i10][1]));
                    i10++;
                }
            }
        } catch (Exception unused) {
            DebugLog.LogD("Failed to get prop Info");
            f24584e = false;
        } catch (Throwable unused2) {
            DebugLog.LogD("Failed to get property Info");
            f24584e = false;
        }
    }

    /* renamed from: c */
    public static void m26012c(C6252a c6252a, Context context) throws PackageManager.NameNotFoundException {
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
            ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(context.getPackageName(), 0);
            c6252a.m20758n("app.ver.name", packageInfo.versionName);
            c6252a.m20758n("app.ver.code", "" + packageInfo.versionCode);
            c6252a.m20758n("app.pkg", applicationInfo.packageName);
            c6252a.m20758n("app.path", applicationInfo.dataDir);
            c6252a.m20758n("app.name", applicationInfo.loadLabel(context.getPackageManager()).toString());
        } catch (Exception unused) {
        }
    }

    /* renamed from: f */
    public static C6252a m26015f(Context context) {
        C6252a c6252aM26013d = m26013d(context);
        C6252a c6252a = new C6252a();
        c6252a.m20754h(c6252aM26013d, "app.name");
        c6252a.m20754h(c6252aM26013d, "app.path");
        c6252a.m20754h(c6252aM26013d, "app.pkg");
        c6252a.m20754h(c6252aM26013d, "app.ver.name");
        c6252a.m20754h(c6252aM26013d, "app.ver.code");
        c6252a.m20754h(c6252aM26013d, "os.system");
        c6252a.m20754h(c6252aM26013d, "os.resolution");
        c6252a.m20754h(c6252aM26013d, "os.density");
        c6252a.m20754h(c6252aM26013d, "net.mac");
        c6252a.m20754h(c6252aM26013d, "os.imei");
        c6252a.m20754h(c6252aM26013d, "os.imsi");
        c6252a.m20754h(c6252aM26013d, "os.version");
        c6252a.m20754h(c6252aM26013d, "os.release");
        c6252a.m20754h(c6252aM26013d, "os.incremental");
        c6252a.m20754h(c6252aM26013d, "os.android_id");
        c6252a.m20754h(c6252aM26013d, DispatchConstants.CARRIER);
        c6252a.m20754h(c6252aM26013d, f24581b[0][0]);
        c6252a.m20754h(c6252aM26013d, f24581b[1][0]);
        c6252a.m20754h(c6252aM26013d, f24581b[2][0]);
        c6252a.m20754h(c6252aM26013d, f24581b[3][0]);
        return c6252a;
    }
}
