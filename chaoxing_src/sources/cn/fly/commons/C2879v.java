package cn.fly.commons;

import android.os.Process;
import android.text.TextUtils;
import cn.fly.FlySDK;
import cn.fly.commons.p043a.C2797l;
import cn.fly.tools.FlyLog;
import cn.fly.tools.utils.FileLocker;
import cn.fly.tools.utils.ResHelper;
import java.io.File;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: cn.fly.commons.v */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2879v {

    /* renamed from: a */
    public static final String f3429a;

    /* renamed from: b */
    public static final String f3430b;

    /* renamed from: c */
    public static final String f3431c;

    /* renamed from: d */
    public static final String f3432d;

    /* renamed from: e */
    public static final String f3433e;

    /* renamed from: f */
    public static final String f3434f;

    /* renamed from: g */
    public static final String f3435g;

    /* renamed from: h */
    public static final String f3436h;

    /* renamed from: i */
    public static final Object f3437i;

    /* renamed from: j */
    public static final Object f3438j;

    /* renamed from: k */
    public static final String f3439k;

    /* renamed from: l */
    private static final Map<String, FileLocker> f3440l = new ConcurrentHashMap();

    /* renamed from: m */
    private static final String f3441m;

    /* renamed from: a */
    public static synchronized File m3656a(String str) {
        return ResHelper.getDataCacheFile(FlySDK.getContext(), str, true);
    }

    static {
        String strM3050a = C2797l.m3050a("011dWelegegJmhZel*dGfigj0m");
        f3441m = strM3050a;
        f3429a = strM3050a + ".mrlock";
        f3430b = strM3050a + C2797l.m3050a("007,emed'ihLel0d1fi");
        f3431c = strM3050a + C2797l.m3050a("011$emfk;h3elgg=eh4gfel_dBfi");
        f3432d = strM3050a + C2797l.m3050a("0087emedfdei'hKel5d^fi");
        f3433e = strM3050a + C2797l.m3050a("0083emedgjei2hTel^d:fi");
        f3434f = strM3050a + ".cl_lock";
        f3435g = strM3050a + ".gcf_lock";
        f3436h = strM3050a + ".mp_lock";
        f3437i = new Object();
        f3438j = new Object();
        f3439k = strM3050a + ".pv_lock";
    }

    /* renamed from: a */
    public static boolean m3657a(File file, InterfaceC2878u interfaceC2878u) {
        return m3658a(file, true, interfaceC2878u);
    }

    /* renamed from: a */
    public static boolean m3658a(File file, boolean z9, InterfaceC2878u interfaceC2878u) {
        try {
            if (!file.getParentFile().exists()) {
                file.getParentFile().mkdirs();
            }
            if (!file.exists()) {
                file.createNewFile();
            }
            String absolutePath = file.getAbsolutePath();
            synchronized (m3660b(absolutePath)) {
                try {
                    FileLocker fileLocker = new FileLocker();
                    fileLocker.setLockFile(absolutePath);
                    if (!fileLocker.lock(z9)) {
                        return false;
                    }
                    try {
                        if (!interfaceC2878u.mo2946a(fileLocker)) {
                            fileLocker.release();
                        } else {
                            FlyLog.getInstance().m4628d("lked & hold: " + Process.myPid(), new Object[0]);
                            f3440l.put(absolutePath, fileLocker);
                        }
                    } catch (Throwable unused) {
                        fileLocker.release();
                    }
                    return true;
                } finally {
                }
            }
        } catch (Throwable th) {
            FlyLog.getInstance().m4645w(th);
            return true;
        }
    }

    /* renamed from: b */
    private static String m3660b(String str) {
        if (!TextUtils.isEmpty(str)) {
            String str2 = f3431c;
            if (str.endsWith(str2)) {
                return str2;
            }
            String str3 = f3430b;
            if (str.endsWith(str3)) {
                return str3;
            }
            String str4 = f3432d;
            if (str.endsWith(str4)) {
                return str4;
            }
            String str5 = f3433e;
            if (str.endsWith(str5)) {
                return str5;
            }
            String str6 = f3434f;
            if (str.endsWith(str6)) {
                return str6;
            }
            String str7 = f3435g;
            if (str.endsWith(str7)) {
                return str7;
            }
        }
        return str;
    }

    /* renamed from: a */
    public static boolean m3659a(String str, boolean z9, long j9, long j10, InterfaceC2878u interfaceC2878u) {
        FileLocker fileLocker = new FileLocker();
        try {
            fileLocker.setLockFile(str);
            if (!fileLocker.lock(z9, j9, j10)) {
                return false;
            }
            try {
                if (!interfaceC2878u.mo2946a(fileLocker)) {
                    fileLocker.release();
                } else {
                    FlyLog.getInstance().m4628d("lked & hold: " + Process.myPid(), new Object[0]);
                    f3440l.put(str, fileLocker);
                }
                return true;
            } catch (Throwable unused) {
                fileLocker.release();
                return true;
            }
        } catch (Throwable th) {
            FlyLog.getInstance().m4645w(th);
            fileLocker.release();
            return true;
        }
    }
}
