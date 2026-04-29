package cn.fly.commons;

import android.os.Process;
import android.text.TextUtils;
import cn.fly.FlySDK;
import cn.fly.commons.p028a.C2714l;
import cn.fly.tools.FlyLog;
import cn.fly.tools.utils.FileLocker;
import cn.fly.tools.utils.ResHelper;
import java.io.File;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: cn.fly.commons.v */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2796v {

    /* renamed from: a */
    public static final String f3187a;

    /* renamed from: b */
    public static final String f3188b;

    /* renamed from: c */
    public static final String f3189c;

    /* renamed from: d */
    public static final String f3190d;

    /* renamed from: e */
    public static final String f3191e;

    /* renamed from: f */
    public static final String f3192f;

    /* renamed from: g */
    public static final String f3193g;

    /* renamed from: h */
    public static final String f3194h;

    /* renamed from: i */
    public static final Object f3195i;

    /* renamed from: j */
    public static final Object f3196j;

    /* renamed from: k */
    public static final String f3197k;

    /* renamed from: l */
    private static final Map<String, FileLocker> f3198l = new ConcurrentHashMap();

    /* renamed from: m */
    private static final String f3199m;

    /* renamed from: a */
    public static synchronized File m3385a(String str) {
        return ResHelper.getDataCacheFile(FlySDK.getContext(), str, true);
    }

    static {
        String strM2750a = C2714l.m2750a("011dWelegegJmhZel*dGfigj0m");
        f3199m = strM2750a;
        f3187a = strM2750a + ".mrlock";
        f3188b = strM2750a + C2714l.m2750a("007,emed'ihLel0d1fi");
        f3189c = strM2750a + C2714l.m2750a("011$emfk;h3elgg=eh4gfel_dBfi");
        f3190d = strM2750a + C2714l.m2750a("0087emedfdei'hKel5d^fi");
        f3191e = strM2750a + C2714l.m2750a("0083emedgjei2hTel^d:fi");
        f3192f = strM2750a + ".cl_lock";
        f3193g = strM2750a + ".gcf_lock";
        f3194h = strM2750a + ".mp_lock";
        f3195i = new Object();
        f3196j = new Object();
        f3197k = strM2750a + ".pv_lock";
    }

    /* renamed from: a */
    public static boolean m3386a(File file, InterfaceC2795u interfaceC2795u) {
        return m3387a(file, true, interfaceC2795u);
    }

    /* renamed from: a */
    public static boolean m3387a(File file, boolean z, InterfaceC2795u interfaceC2795u) {
        try {
            if (!file.getParentFile().exists()) {
                file.getParentFile().mkdirs();
            }
            if (!file.exists()) {
                file.createNewFile();
            }
            String absolutePath = file.getAbsolutePath();
            synchronized (m3389b(absolutePath)) {
                try {
                    FileLocker fileLocker = new FileLocker();
                    fileLocker.setLockFile(absolutePath);
                    if (!fileLocker.lock(z)) {
                        return false;
                    }
                    try {
                        if (!interfaceC2795u.mo2641a(fileLocker)) {
                            fileLocker.release();
                        } else {
                            FlyLog.getInstance().d("lked & hold: " + Process.myPid(), new Object[0]);
                            f3198l.put(absolutePath, fileLocker);
                        }
                    } catch (Throwable unused) {
                        fileLocker.release();
                    }
                    return true;
                } finally {
                }
            }
        } catch (Throwable th) {
            FlyLog.getInstance().w(th);
            return true;
        }
    }

    /* renamed from: b */
    private static String m3389b(String str) {
        if (!TextUtils.isEmpty(str)) {
            String str2 = f3189c;
            if (str.endsWith(str2)) {
                return str2;
            }
            String str3 = f3188b;
            if (str.endsWith(str3)) {
                return str3;
            }
            String str4 = f3190d;
            if (str.endsWith(str4)) {
                return str4;
            }
            String str5 = f3191e;
            if (str.endsWith(str5)) {
                return str5;
            }
            String str6 = f3192f;
            if (str.endsWith(str6)) {
                return str6;
            }
            String str7 = f3193g;
            if (str.endsWith(str7)) {
                return str7;
            }
        }
        return str;
    }

    /* renamed from: a */
    public static boolean m3388a(String str, boolean z, long j2, long j3, InterfaceC2795u interfaceC2795u) {
        FileLocker fileLocker = new FileLocker();
        try {
            fileLocker.setLockFile(str);
            if (!fileLocker.lock(z, j2, j3)) {
                return false;
            }
            try {
                if (!interfaceC2795u.mo2641a(fileLocker)) {
                    fileLocker.release();
                } else {
                    FlyLog.getInstance().d("lked & hold: " + Process.myPid(), new Object[0]);
                    f3198l.put(str, fileLocker);
                }
                return true;
            } catch (Throwable unused) {
                fileLocker.release();
                return true;
            }
        } catch (Throwable th) {
            FlyLog.getInstance().w(th);
            fileLocker.release();
            return true;
        }
    }
}
