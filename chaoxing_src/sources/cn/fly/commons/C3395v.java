package cn.fly.commons;

import android.os.Process;
import android.text.TextUtils;
import cn.fly.FlySDK;
import cn.fly.commons.p076a.C3313l;
import cn.fly.tools.FlyLog;
import cn.fly.tools.utils.FileLocker;
import cn.fly.tools.utils.ResHelper;
import java.io.File;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: cn.fly.commons.v */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C3395v {

    /* renamed from: a */
    public static final String f5136a;

    /* renamed from: b */
    public static final String f5137b;

    /* renamed from: c */
    public static final String f5138c;

    /* renamed from: d */
    public static final String f5139d;

    /* renamed from: e */
    public static final String f5140e;

    /* renamed from: f */
    public static final String f5141f;

    /* renamed from: g */
    public static final String f5142g;

    /* renamed from: h */
    public static final String f5143h;

    /* renamed from: i */
    public static final Object f5144i;

    /* renamed from: j */
    public static final Object f5145j;

    /* renamed from: k */
    public static final String f5146k;

    /* renamed from: l */
    private static final Map<String, FileLocker> f5147l = new ConcurrentHashMap();

    /* renamed from: m */
    private static final String f5148m;

    /* renamed from: a */
    public static synchronized File m6947a(String str) {
        return ResHelper.getDataCacheFile(FlySDK.getContext(), str, true);
    }

    static {
        String strM6341a = C3313l.m6341a("011dWelegegJmhZel*dGfigj0m");
        f5148m = strM6341a;
        f5136a = strM6341a + ".mrlock";
        f5137b = strM6341a + C3313l.m6341a("007,emed'ihLel0d1fi");
        f5138c = strM6341a + C3313l.m6341a("011$emfk;h3elgg=eh4gfel_dBfi");
        f5139d = strM6341a + C3313l.m6341a("0087emedfdei'hKel5d^fi");
        f5140e = strM6341a + C3313l.m6341a("0083emedgjei2hTel^d:fi");
        f5141f = strM6341a + ".cl_lock";
        f5142g = strM6341a + ".gcf_lock";
        f5143h = strM6341a + ".mp_lock";
        f5144i = new Object();
        f5145j = new Object();
        f5146k = strM6341a + ".pv_lock";
    }

    /* renamed from: a */
    public static boolean m6948a(File file, InterfaceC3394u interfaceC3394u) {
        return m6949a(file, true, interfaceC3394u);
    }

    /* renamed from: a */
    public static boolean m6949a(File file, boolean z11, InterfaceC3394u interfaceC3394u) {
        try {
            if (!file.getParentFile().exists()) {
                file.getParentFile().mkdirs();
            }
            if (!file.exists()) {
                file.createNewFile();
            }
            String absolutePath = file.getAbsolutePath();
            synchronized (m6951b(absolutePath)) {
                try {
                    FileLocker fileLocker = new FileLocker();
                    fileLocker.setLockFile(absolutePath);
                    if (!fileLocker.lock(z11)) {
                        return false;
                    }
                    try {
                        if (!interfaceC3394u.mo6237a(fileLocker)) {
                            fileLocker.release();
                        } else {
                            FlyLog.getInstance().m7919d("lked & hold: " + Process.myPid(), new Object[0]);
                            f5147l.put(absolutePath, fileLocker);
                        }
                    } catch (Throwable unused) {
                        fileLocker.release();
                    }
                    return true;
                } finally {
                }
            }
        } catch (Throwable th2) {
            FlyLog.getInstance().m7936w(th2);
            return true;
        }
    }

    /* renamed from: b */
    private static String m6951b(String str) {
        if (!TextUtils.isEmpty(str)) {
            String str2 = f5138c;
            if (str.endsWith(str2)) {
                return str2;
            }
            String str3 = f5137b;
            if (str.endsWith(str3)) {
                return str3;
            }
            String str4 = f5139d;
            if (str.endsWith(str4)) {
                return str4;
            }
            String str5 = f5140e;
            if (str.endsWith(str5)) {
                return str5;
            }
            String str6 = f5141f;
            if (str.endsWith(str6)) {
                return str6;
            }
            String str7 = f5142g;
            if (str.endsWith(str7)) {
                return str7;
            }
        }
        return str;
    }

    /* renamed from: a */
    public static boolean m6950a(String str, boolean z11, long j11, long j12, InterfaceC3394u interfaceC3394u) {
        FileLocker fileLocker = new FileLocker();
        try {
            fileLocker.setLockFile(str);
            if (!fileLocker.lock(z11, j11, j12)) {
                return false;
            }
            try {
                if (!interfaceC3394u.mo6237a(fileLocker)) {
                    fileLocker.release();
                } else {
                    FlyLog.getInstance().m7919d("lked & hold: " + Process.myPid(), new Object[0]);
                    f5147l.put(str, fileLocker);
                }
                return true;
            } catch (Throwable unused) {
                fileLocker.release();
                return true;
            }
        } catch (Throwable th2) {
            FlyLog.getInstance().m7936w(th2);
            fileLocker.release();
            return true;
        }
    }
}
