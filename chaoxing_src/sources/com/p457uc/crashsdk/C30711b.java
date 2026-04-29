package com.p457uc.crashsdk;

import android.app.Activity;
import android.app.AlarmManager;
import android.app.Application;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Process;
import android.util.Log;
import androidx.core.app.NotificationCompat;
import com.alibaba.android.arouter.utils.C3734b;
import com.landicorp.android.band.openmobileapi.SecureStorageProvider;
import com.p457uc.crashsdk.p458a.C30703a;
import com.p457uc.crashsdk.p458a.C30708f;
import com.p457uc.crashsdk.p458a.C30709g;
import com.p457uc.crashsdk.p458a.C30710h;
import com.p457uc.crashsdk.p458a.RunnableC30707e;
import java.io.File;
import java.io.RandomAccessFile;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.WeakHashMap;
import p501d1.InterfaceC32369r;
import p929rq.C39598f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.uc.crashsdk.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C30711b {

    /* renamed from: A */
    private static boolean f117466A = false;

    /* renamed from: B */
    private static boolean f117467B = false;

    /* renamed from: C */
    private static boolean f117468C = false;

    /* renamed from: D */
    private static boolean f117469D = false;

    /* renamed from: E */
    private static boolean f117470E = false;

    /* renamed from: F */
    private static boolean f117471F = false;

    /* renamed from: H */
    private static String f117473H = null;

    /* renamed from: I */
    private static int f117474I = 0;

    /* renamed from: J */
    private static boolean f117475J = false;

    /* renamed from: K */
    private static boolean f117476K = false;

    /* renamed from: L */
    private static boolean f117477L = true;

    /* renamed from: M */
    private static RandomAccessFile f117478M = null;

    /* renamed from: N */
    private static boolean f117479N = false;

    /* renamed from: P */
    private static String f117481P = null;

    /* renamed from: Q */
    private static boolean f117482Q = false;

    /* renamed from: R */
    private static volatile Object[] f117483R = null;

    /* renamed from: a */
    public static boolean f117492a = false;

    /* renamed from: b */
    public static boolean f117504b = false;

    /* renamed from: c */
    public static boolean f117505c = false;

    /* renamed from: d */
    public static boolean f117506d = false;

    /* renamed from: f */
    public static boolean f117508f = false;

    /* renamed from: g */
    public static boolean f117509g = true;

    /* renamed from: h */
    public static boolean f117510h = false;

    /* renamed from: i */
    static final /* synthetic */ boolean f117511i = true;

    /* renamed from: j */
    private static String f117512j;

    /* renamed from: k */
    private static String f117513k;

    /* renamed from: l */
    private static String f117514l;

    /* renamed from: m */
    private static String f117515m;

    /* renamed from: n */
    private static String f117516n;

    /* renamed from: o */
    private static String f117517o;

    /* renamed from: p */
    private static String f117518p;

    /* renamed from: q */
    private static String f117519q;

    /* renamed from: r */
    private static String f117520r;

    /* renamed from: s */
    private static String f117521s;

    /* renamed from: t */
    private static String f117522t;

    /* renamed from: u */
    private static String f117523u;

    /* renamed from: v */
    private static String f117524v;

    /* renamed from: w */
    private static String f117525w;

    /* renamed from: x */
    private static boolean f117526x;

    /* renamed from: y */
    private static boolean f117527y;

    /* renamed from: z */
    private static volatile boolean f117528z;

    /* renamed from: e */
    public static final Object f117507e = new Object();

    /* renamed from: G */
    private static final Object f117472G = new Object();

    /* renamed from: O */
    private static final Object f117480O = new Object();

    /* renamed from: S */
    private static Runnable f117484S = new RunnableC30707e(101);

    /* renamed from: T */
    private static boolean f117485T = false;

    /* renamed from: U */
    private static long f117486U = 0;

    /* renamed from: V */
    private static final Object f117487V = new Object();

    /* renamed from: W */
    private static long f117488W = 0;

    /* renamed from: X */
    private static boolean f117489X = false;

    /* renamed from: Y */
    private static boolean f117490Y = false;

    /* renamed from: Z */
    private static boolean f117491Z = false;

    /* renamed from: aa */
    private static long f117493aa = 0;

    /* renamed from: ab */
    private static final WeakHashMap<Activity, Integer> f117494ab = new WeakHashMap<>();

    /* renamed from: ac */
    private static boolean f117495ac = false;

    /* renamed from: ad */
    private static String f117496ad = null;

    /* renamed from: ae */
    private static boolean f117497ae = false;

    /* renamed from: af */
    private static boolean f117498af = false;

    /* renamed from: ag */
    private static boolean f117499ag = false;

    /* renamed from: ah */
    private static boolean f117500ah = false;

    /* renamed from: ai */
    private static boolean f117501ai = false;

    /* renamed from: aj */
    private static final Object f117502aj = new Object();

    /* renamed from: ak */
    private static PendingIntent f117503ak = null;

    /* renamed from: G */
    public static void m124679G() {
        f117499ag = true;
        if (f117506d) {
            JNIBridge.set(34, true);
        }
    }

    /* renamed from: O */
    public static /* synthetic */ boolean m124687O() {
        f117495ac = true;
        return true;
    }

    /* renamed from: a */
    public static String m124700a() {
        String str = f117473H;
        if (str != null) {
            return str;
        }
        String strM124858h = C30714e.m124858h();
        if (C30709g.m124602a(strM124858h)) {
            f117473H = "LLUN";
        } else {
            int i11 = 0;
            if (strM124858h.length() > 48) {
                int length = strM124858h.length() - 48;
                strM124858h = strM124858h.substring(0, 48);
                i11 = length;
            }
            StringBuilder sb2 = new StringBuilder();
            byte[] bytes = strM124858h.getBytes();
            for (int length2 = bytes.length - 1; length2 >= 0; length2--) {
                byte b11 = bytes[length2];
                if (b11 == 46) {
                    sb2.append('0');
                } else if (b11 == 58) {
                    sb2.append('1');
                } else if (b11 >= 97 && b11 <= 122) {
                    sb2.append((char) (b11 + SecureStorageProvider.INS_CREATE_SS_ENTRY));
                } else if (b11 >= 65 && b11 <= 90) {
                    sb2.append((char) b11);
                } else if (b11 < 48 || b11 > 57) {
                    sb2.append('2');
                } else {
                    sb2.append((char) b11);
                }
            }
            if (i11 > 0) {
                sb2.append(String.valueOf(i11));
            }
            f117473H = sb2.toString();
        }
        return f117473H;
    }

    /* renamed from: ae */
    private static boolean m124711ae() {
        try {
            Method declaredMethod = Process.class.getDeclaredMethod("isIsolated", null);
            if (declaredMethod != null) {
                declaredMethod.setAccessible(true);
                Object objInvoke = declaredMethod.invoke(null, null);
                if (objInvoke != null && (objInvoke instanceof Boolean)) {
                    return ((Boolean) objInvoke).booleanValue();
                }
            }
        } catch (Throwable th2) {
            C30709g.m124597a(th2);
        }
        int iMyUid = Process.myUid() % 100000;
        return iMyUid >= 99000 && iMyUid <= 99999;
    }

    /* renamed from: b */
    public static String m124712b() {
        if (f117513k == null) {
            f117513k = m124720d("ctj");
        }
        return f117513k;
    }

    /* renamed from: d */
    private static String m124720d(String str) {
        return C30716g.m124955X() + m124700a() + C3734b.f7400h + str;
    }

    /* renamed from: e */
    private static File[] m124723e(String str) {
        if (!f117511i && str.length() <= 0) {
            throw new AssertionError();
        }
        File[] fileArrListFiles = new File(C30716g.m124955X()).listFiles();
        if (fileArrListFiles == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (File file : fileArrListFiles) {
            if (file.getPath().endsWith(str)) {
                arrayList.add(file);
            }
        }
        return (File[]) arrayList.toArray(new File[arrayList.size()]);
    }

    /* renamed from: f */
    public static File[] m124725f() {
        return m124723e(".stcb");
    }

    /* renamed from: A */
    public static boolean m124673A() {
        return f117490Y || !m124710ad();
    }

    /* renamed from: B */
    public static boolean m124674B() {
        return f117490Y && !f117526x;
    }

    /* renamed from: C */
    public static void m124675C() {
        C30708f.m124583a(2, new RunnableC30707e(100));
    }

    /* renamed from: D */
    public static void m124676D() {
        String str;
        if (!f117506d || (str = f117496ad) == null) {
            return;
        }
        JNIBridge.set(InterfaceC32369r.f125233q0, str);
    }

    /* renamed from: E */
    public static String m124677E() {
        String str = f117496ad;
        return str == null ? "" : str;
    }

    /* renamed from: F */
    public static boolean m124678F() {
        if (!f117497ae) {
            if (!C30709g.m124602a(C30702a.f117386a) && C30702a.f117386a.equals(C30714e.m124858h())) {
                f117498af = true;
                if (f117506d) {
                    JNIBridge.set(2, true);
                }
            }
            f117497ae = true;
        }
        return f117498af;
    }

    /* renamed from: H */
    public static boolean m124680H() {
        return f117499ag;
    }

    /* renamed from: K */
    public static void m124683K() {
        if (f117506d) {
            JNIBridge.nativeSet(27, f117474I, "12", null);
            JNIBridge.set(30, f117477L);
        }
    }

    /* renamed from: L */
    public static boolean m124684L() {
        if (!f117501ai) {
            synchronized (f117502aj) {
                try {
                    if (!f117501ai) {
                        f117500ah = m124711ae();
                        f117501ai = true;
                    }
                } finally {
                }
            }
        }
        return f117500ah;
    }

    /* renamed from: N */
    public static boolean m124686N() {
        if (f117503ak == null) {
            C30703a.m124547b("Restart intent is null!");
            return false;
        }
        try {
            C30703a.m124545a("crashsdk", "restarting ...");
            ((AlarmManager) C30709g.m124588a().getSystemService(NotificationCompat.CATEGORY_ALARM)).set(1, System.currentTimeMillis() + 200, f117503ak);
            return true;
        } catch (Throwable th2) {
            C30709g.m124597a(th2);
            return false;
        }
    }

    /* renamed from: Q */
    private static String m124689Q() {
        if (f117512j == null) {
            f117512j = m124720d("ss");
        }
        return f117512j;
    }

    /* renamed from: R */
    private static String m124690R() {
        if (f117514l == null) {
            f117514l = m124720d("ctn");
        }
        return f117514l;
    }

    /* renamed from: S */
    private static String m124691S() {
        if (f117515m == null) {
            f117515m = m124720d("cta");
        }
        return f117515m;
    }

    /* renamed from: T */
    private static void m124692T() {
        if (f117528z || f117527y) {
            return;
        }
        synchronized (f117472G) {
            try {
                if (f117528z) {
                    return;
                }
                m124724f(C30716g.m124955X());
                String strM124735p = m124735p();
                File file = new File(m124712b());
                File file2 = new File(m124690R());
                f117466A = C39598f.f143720f.equals(strM124735p);
                f117467B = "b".equals(strM124735p);
                f117469D = file.exists();
                boolean zExists = file2.exists();
                f117470E = zExists;
                boolean z11 = f117469D || zExists;
                f117468C = z11;
                if (!z11 && (f117466A || f117467B)) {
                    boolean zM124737r = m124737r();
                    f117471F = zM124737r;
                    f117468C = zM124737r;
                }
                try {
                    if (m124745z()) {
                        m124698Z();
                    }
                } catch (Throwable th2) {
                    C30709g.m124597a(th2);
                }
                f117528z = true;
            } finally {
            }
        }
    }

    /* renamed from: Y */
    private static void m124697Y() {
        if (f117506d) {
            JNIBridge.set(26, f117526x);
        }
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x0042 -> B:30:0x0045). Please report as a decompilation issue!!! */
    /* renamed from: Z */
    private static void m124698Z() {
        if (!f117485T) {
            f117485T = true;
            try {
                new File(m124712b()).delete();
            } catch (Throwable th2) {
                C30709g.m124597a(th2);
            }
            try {
                new File(m124690R()).delete();
            } catch (Throwable th3) {
                C30709g.m124597a(th3);
            }
            try {
                if (f117506d) {
                    JNIBridge.cmd(16);
                } else {
                    new File(m124691S()).delete();
                }
            } catch (Throwable th4) {
                C30709g.m124597a(th4);
            }
        }
        Object[] objArrM124708ab = m124708ab();
        if (!objArrM124708ab[0].equals(f117481P) && f117483R == null) {
            m124704a(objArrM124708ab);
        } else {
            f117482Q = true;
            m124707aa();
        }
    }

    /* renamed from: aa */
    private static void m124707aa() {
        if (!C30708f.m124586b(f117484S)) {
            C30708f.m124583a(1, f117484S);
            return;
        }
        Object[] objArr = f117483R;
        if (objArr == null || !m124708ab()[0].equals(objArr[0])) {
            C30708f.m124582a(f117484S);
            C30708f.m124583a(1, f117484S);
        }
    }

    /* renamed from: ab */
    private static Object[] m124708ab() {
        synchronized (f117487V) {
            try {
                long j11 = f117488W + 1;
                f117488W = j11;
                if (f117526x) {
                    return new Object[]{"e", Long.valueOf(j11)};
                }
                if (m124674B()) {
                    return new Object[]{C39598f.f143720f, Long.valueOf(f117488W)};
                }
                return new Object[]{"b", Long.valueOf(f117488W)};
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: ad */
    private static boolean m124710ad() {
        String strM124589a = C30709g.m124589a(new File("/proc/self/cgroup"), 512, false);
        if (C30709g.m124602a(strM124589a)) {
            return false;
        }
        return strM124589a.contains("/bg_non_interactive") || strM124589a.contains("/background");
    }

    /* renamed from: c */
    public static String m124717c() {
        if (f117516n == null) {
            f117516n = m124720d("st");
        }
        return f117516n;
    }

    /* renamed from: d */
    public static File[] m124721d() {
        return m124723e(".st");
    }

    /* renamed from: f */
    private static boolean m124724f(String str) {
        File file = new File(str);
        if (!file.exists()) {
            file.mkdirs();
        }
        if (file.isDirectory()) {
            return true;
        }
        C30703a.m124546a("crashsdk", "Crash log directory was placed by a file!", null);
        if (!file.delete()) {
            return false;
        }
        file.mkdirs();
        return true;
    }

    /* renamed from: g */
    public static String m124726g() {
        if (f117524v == null) {
            f117524v = m124720d("bati");
        }
        return f117524v;
    }

    /* renamed from: h */
    public static String m124727h() {
        if (f117525w == null) {
            f117525w = m124720d("hdr");
        }
        return f117525w;
    }

    /* renamed from: i */
    public static String m124728i() {
        if (f117519q == null) {
            f117519q = C30716g.m124955X() + "up";
        }
        return f117519q;
    }

    /* renamed from: j */
    public static String m124729j() {
        if (f117520r == null) {
            f117520r = C30716g.m124955X() + "authu";
        }
        return f117520r;
    }

    /* renamed from: k */
    public static String m124730k() {
        if (f117521s == null) {
            f117521s = C30716g.m124955X() + "statu";
        }
        return f117521s;
    }

    /* renamed from: l */
    public static String m124731l() {
        if (f117522t == null) {
            f117522t = C30716g.m124955X() + "poli";
        }
        return f117522t;
    }

    /* renamed from: m */
    public static String m124732m() {
        if (f117523u == null) {
            f117523u = C30716g.m124955X() + "ver";
        }
        return f117523u;
    }

    /* renamed from: n */
    public static String m124733n() {
        return C30716g.m124955X() + "bvu";
    }

    /* renamed from: o */
    public static String m124734o() {
        return C30716g.m124955X() + "fds";
    }

    /* renamed from: q */
    public static boolean m124736q() {
        return f117527y;
    }

    /* renamed from: r */
    public static boolean m124737r() {
        if (!f117475J) {
            if (f117506d) {
                f117476K = JNIBridge.cmd(15) == 1;
            } else {
                f117476K = new File(m124691S()).exists();
            }
            f117475J = true;
        }
        return f117476K;
    }

    /* renamed from: u */
    public static boolean m124740u() {
        return f117526x;
    }

    /* renamed from: w */
    public static void m124742w() {
        if (f117526x) {
            return;
        }
        f117526x = true;
        if (m124684L() || C30714e.m124883u()) {
            return;
        }
        m124724f(C30716g.m124955X());
        m124697Y();
        m124698Z();
    }

    /* renamed from: z */
    public static boolean m124745z() {
        return f117489X || !m124710ad();
    }

    /* renamed from: I */
    public static int m124681I() {
        boolean zM124693U = m124693U();
        if (m124739t()) {
            if (zM124693U) {
                return 3;
            }
            return 6;
        }
        if (m124738s()) {
            if (zM124693U) {
                return 2;
            }
            return 5;
        }
        if (zM124693U) {
            return 4;
        }
        return 1;
    }

    /* renamed from: J */
    public static int m124682J() {
        boolean zM124694V = m124694V();
        boolean zM124695W = m124695W();
        boolean zM124696X = m124696X();
        if (m124739t()) {
            if (zM124694V) {
                return 12;
            }
            if (zM124695W) {
                return 14;
            }
            if (zM124696X) {
                return 16;
            }
            return 98;
        }
        if (m124738s()) {
            if (zM124694V) {
                return 11;
            }
            if (zM124695W) {
                return 13;
            }
            if (zM124696X) {
                return 15;
            }
            return 97;
        }
        return 1;
    }

    /* renamed from: M */
    public static void m124685M() {
        if (!C30714e.m124763F() && !m124684L() && f117503ak == null && C30716g.m124980h() >= 0) {
            try {
                Context contextM124588a = C30709g.m124588a();
                Intent launchIntentForPackage = contextM124588a.getPackageManager().getLaunchIntentForPackage(contextM124588a.getPackageName());
                launchIntentForPackage.addFlags(335544320);
                f117503ak = PendingIntent.getActivity(contextM124588a, 0, launchIntentForPackage, 0);
            } catch (Throwable th2) {
                C30709g.m124597a(th2);
            }
        }
    }

    /* renamed from: U */
    private static boolean m124693U() {
        m124692T();
        return f117468C;
    }

    /* renamed from: V */
    private static boolean m124694V() {
        m124692T();
        return f117469D;
    }

    /* renamed from: W */
    private static boolean m124695W() {
        m124692T();
        return f117470E;
    }

    /* renamed from: X */
    private static boolean m124696X() {
        m124692T();
        return f117471F;
    }

    /* renamed from: ac */
    private static Object m124709ac() {
        Object objM124699a;
        Object objM124699a2 = m124699a((Application) C30709g.m124588a(), (Class<?>) Application.class, "mLoadedApk");
        if (objM124699a2 != null && (objM124699a = m124699a(objM124699a2, (Class<?>) null, "mActivityThread")) != null) {
            return objM124699a;
        }
        try {
            Method declaredMethod = Class.forName("android.app.ActivityThread").getDeclaredMethod("currentActivityThread", null);
            if (declaredMethod != null) {
                declaredMethod.setAccessible(true);
                return declaredMethod.invoke(null, null);
            }
        } catch (Throwable th2) {
            C30709g.m124597a(th2);
        }
        return null;
    }

    /* renamed from: p */
    public static String m124735p() {
        return C30709g.m124589a(new File(m124689Q()), 8, false);
    }

    /* renamed from: s */
    public static boolean m124738s() {
        m124692T();
        return f117466A;
    }

    /* renamed from: t */
    public static boolean m124739t() {
        m124692T();
        return f117467B;
    }

    /* renamed from: v */
    public static void m124741v() {
        boolean z11;
        m124724f(C30716g.m124955X());
        f117527y = true;
        f117466A = false;
        f117467B = false;
        f117468C = false;
        f117469D = false;
        f117470E = false;
        f117471F = false;
        String[] strArr = {".st", ".wa", ".callback", ".ctn", ".ctj", ".cta", ".signal"};
        String[] strArr2 = {"up", "authu", "statu", "poli"};
        File[] fileArrListFiles = new File(C30716g.m124955X()).listFiles();
        if (fileArrListFiles != null) {
            for (File file : fileArrListFiles) {
                String name = file.getName();
                int i11 = 0;
                while (true) {
                    if (i11 < 7) {
                        if (name.endsWith(strArr[i11])) {
                            z11 = true;
                            break;
                        }
                        i11++;
                    } else {
                        z11 = false;
                        break;
                    }
                }
                if (!z11) {
                    int i12 = 0;
                    while (true) {
                        if (i12 >= 4) {
                            break;
                        }
                        if (name.equals(strArr2[i12])) {
                            z11 = true;
                            break;
                        }
                        i12++;
                    }
                }
                if (z11) {
                    C30703a.m124545a("crashsdk", "delete file: " + file.getPath());
                    C30709g.m124599a(file);
                }
            }
        }
        m124698Z();
    }

    /* renamed from: x */
    public static boolean m124743x() {
        return m124724f(C30716g.m124955X());
    }

    /* renamed from: y */
    public static boolean m124744y() {
        return m124724f(C30716g.m124956Y());
    }

    /* renamed from: b */
    public static String m124713b(String str) {
        return "debug.crs." + str;
    }

    /* renamed from: b */
    public static void m124716b(boolean z11) {
        if (C30714e.m124883u()) {
            return;
        }
        if (z11 && f117526x) {
            if (C30716g.m124947P()) {
                Log.v("crashsdk", "setForeground, reset sExited to false!!!");
            }
            f117526x = false;
            m124697Y();
        }
        boolean z12 = C30714e.m124763F() || m124684L();
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (f117489X && !f117490Y && z11) {
            long j11 = f117493aa;
            if (j11 != 0 && !z12 && jCurrentTimeMillis - j11 > 1800000) {
                C30708f.m124584a(1, new RunnableC30707e(104), 1000L);
            }
        }
        f117493aa = jCurrentTimeMillis;
        f117490Y = z11;
        if (z11) {
            f117489X = true;
        }
        if (f117506d) {
            JNIBridge.nativeSetForeground(z11);
        }
        if (f117526x || z12) {
            return;
        }
        m124692T();
        m124698Z();
        if (z11) {
            C30702a.m124523a(false);
            if (!f117491Z) {
                C30714e.m124759B();
                f117491Z = true;
            }
        }
        if (!f117479N) {
            m124707aa();
        }
        C30714e.m124834c(z11);
    }

    /* renamed from: c */
    public static boolean m124719c(int i11) {
        return (i11 & f117474I) != 0;
    }

    /* renamed from: e */
    public static String m124722e() {
        if (f117517o == null) {
            f117517o = m124720d("stcb");
        }
        return f117517o;
    }

    /* renamed from: a */
    public static String m124701a(String str) {
        if (str == null || str.length() <= 0 || !str.endsWith(".st")) {
            return null;
        }
        int iLastIndexOf = str.lastIndexOf(".st");
        if (!f117511i && iLastIndexOf < 0) {
            throw new AssertionError();
        }
        String strSubstring = str.substring(0, iLastIndexOf);
        if (strSubstring.length() <= 0) {
            return null;
        }
        return strSubstring + ".stcb";
    }

    /* renamed from: a */
    public static void m124703a(boolean z11) {
        f117477L = z11;
        if (f117506d) {
            JNIBridge.set(30, z11);
        }
    }

    /* renamed from: b */
    public static void m124714b(int i11) {
        f117474I = i11;
        m124683K();
    }

    /* renamed from: a */
    private static void m124704a(Object[] objArr) {
        f117483R = objArr;
        synchronized (f117480O) {
            try {
                String str = (String) objArr[0];
                Long l11 = (Long) objArr[1];
                long jLongValue = l11.longValue();
                if (jLongValue < f117486U) {
                    C30703a.m124549c("crashsdk", String.format(Locale.US, "Update state generation %d, last is: %d", l11, Long.valueOf(f117486U)));
                    return;
                }
                f117486U = jLongValue;
                String strM124689Q = m124689Q();
                if (f117506d) {
                    RandomAccessFile randomAccessFile = f117478M;
                    if (randomAccessFile != null) {
                        C30709g.m124595a(randomAccessFile);
                        f117478M = null;
                    }
                    boolean zNativeChangeState = JNIBridge.nativeChangeState(strM124689Q, str, f117479N);
                    f117479N = false;
                    if (!zNativeChangeState) {
                        C30703a.m124547b("write state failed: " + str);
                    }
                } else {
                    RandomAccessFile randomAccessFile2 = f117478M;
                    if (randomAccessFile2 == null || f117479N) {
                        if (randomAccessFile2 != null) {
                            C30709g.m124595a(randomAccessFile2);
                            f117478M = null;
                        }
                        try {
                            RandomAccessFile randomAccessFile3 = new RandomAccessFile(strM124689Q, "rw");
                            f117478M = randomAccessFile3;
                            randomAccessFile3.seek(0L);
                            f117479N = false;
                        } catch (Exception e11) {
                            C30709g.m124597a(e11);
                        }
                    }
                    try {
                        f117478M.write(str.getBytes());
                        f117478M.seek(0L);
                    } catch (Exception e12) {
                        C30709g.m124597a(e12);
                    }
                }
                f117481P = str;
                f117483R = null;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: b */
    public static void m124715b(Context context) {
        long j11;
        boolean z11;
        C30703a.m124544a("Restart APP");
        if (context == null) {
            return;
        }
        if (f117518p == null) {
            f117518p = m124720d("rt");
        }
        File file = new File(f117518p);
        try {
            j11 = Long.parseLong(C30709g.m124612d(file));
        } catch (Throwable th2) {
            C30709g.m124597a(th2);
            j11 = -1;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
        if (C30716g.m124980h() < 0 || (j11 > 0 && jCurrentTimeMillis - j11 <= C30716g.m124980h())) {
            z11 = false;
        } else {
            m124724f(C30716g.m124955X());
            C30709g.m124600a(file, String.valueOf(jCurrentTimeMillis));
            z11 = true;
        }
        C30703a.m124544a("lastTime: " + j11 + ", currentTime: " + jCurrentTimeMillis + ", needRestart: " + z11);
        if (z11) {
            try {
                C30713d.m124753a(true);
            } catch (Throwable th3) {
                C30709g.m124597a(th3);
            }
            m124686N();
        }
    }

    /* renamed from: a */
    public static boolean m124705a(Context context) {
        try {
            ((Application) context).registerActivityLifecycleCallbacks(new C30712c());
            if (!C30716g.m124944M()) {
                return true;
            }
            m124675C();
            return true;
        } catch (Throwable th2) {
            C30709g.m124597a(th2);
            return false;
        }
    }

    /* renamed from: a */
    public static void m124702a(int i11) {
        Object objM124699a;
        Activity activity;
        int i12;
        boolean z11 = false;
        switch (i11) {
            case 100:
                Object objM124709ac = m124709ac();
                if (objM124709ac == null || (objM124699a = m124699a(objM124709ac, (Class<?>) null, "mActivities")) == null) {
                    return;
                }
                try {
                    Iterator it = ((Map) objM124699a).entrySet().iterator();
                    boolean z12 = false;
                    while (it.hasNext()) {
                        Object value = ((Map.Entry) it.next()).getValue();
                        if (value != null && (activity = (Activity) m124699a(value, (Class<?>) null, "activity")) != null) {
                            boolean zBooleanValue = ((Boolean) m124699a(value, (Class<?>) null, "paused")).booleanValue();
                            boolean zBooleanValue2 = ((Boolean) m124699a(value, (Class<?>) null, "stopped")).booleanValue();
                            WeakHashMap<Activity, Integer> weakHashMap = f117494ab;
                            synchronized (weakHashMap) {
                                if (zBooleanValue || zBooleanValue2) {
                                    i12 = 2;
                                } else {
                                    i12 = 1;
                                    z12 = true;
                                }
                                weakHashMap.put(activity, Integer.valueOf(i12));
                            }
                        }
                        z11 = true;
                    }
                    if (z11) {
                        m124716b(z12);
                        return;
                    }
                    return;
                } catch (Throwable th2) {
                    C30709g.m124597a(th2);
                    return;
                }
            case 101:
                try {
                    boolean zExists = new File(m124689Q()).exists();
                    f117479N = !zExists;
                    if (!zExists || f117482Q) {
                        m124704a(m124708ab());
                        f117482Q = false;
                        return;
                    }
                    return;
                } catch (Throwable th3) {
                    C30709g.m124597a(th3);
                    return;
                }
            case 102:
                C30708f.m124583a(1, new RunnableC30707e(103));
                return;
            case 103:
                try {
                    C30709g.m124599a(new File(m124691S()));
                    return;
                } catch (Throwable th4) {
                    C30709g.m124597a(th4);
                    return;
                }
            case 104:
                C30710h.m124652d();
                C30715f.m124907a(102);
                if (m124678F()) {
                    C30714e.m124760C();
                    return;
                }
                return;
            default:
                if (!f117511i) {
                    throw new AssertionError();
                }
                return;
        }
    }

    /* renamed from: a */
    private static Object m124699a(Object obj, Class<?> cls, String str) {
        if (obj == null) {
            return null;
        }
        if (cls == null) {
            cls = obj.getClass();
        }
        try {
            Field declaredField = cls.getDeclaredField(str);
            declaredField.setAccessible(true);
            return declaredField.get(obj);
        } catch (Throwable th2) {
            C30709g.m124597a(th2);
            return null;
        }
    }

    /* renamed from: a */
    public static boolean m124706a(Object obj, String str, RunnableC30707e runnableC30707e) {
        FileChannel channel;
        boolean zM124578a;
        synchronized (obj) {
            FileChannel fileChannel = null;
            fileLockLock = null;
            FileLock fileLockLock = null;
            FileChannel fileChannel2 = null;
            boolean zM124578a2 = false;
            if (f117506d) {
                int iNativeOpenFile = JNIBridge.nativeOpenFile(str);
                if (iNativeOpenFile < 0) {
                    C30703a.m124546a("crashsdk", "Can not open file: " + str, null);
                    return false;
                }
                try {
                    boolean zNativeLockFile = JNIBridge.nativeLockFile(iNativeOpenFile, true);
                    try {
                        zM124578a = runnableC30707e.m124578a();
                        return zM124578a;
                    } finally {
                        if (zNativeLockFile) {
                            JNIBridge.nativeLockFile(iNativeOpenFile, false);
                        }
                    }
                } finally {
                    JNIBridge.nativeCloseFile(iNativeOpenFile);
                }
            }
            File file = new File(str);
            if (!file.exists()) {
                try {
                    file.createNewFile();
                } catch (Exception e11) {
                    C30709g.m124597a(e11);
                }
            }
            try {
                try {
                    channel = new RandomAccessFile(file, "rw").getChannel();
                } catch (Exception e12) {
                    try {
                        C30709g.m124597a(e12);
                        channel = null;
                    } catch (Exception e13) {
                        e = e13;
                        C30709g.m124597a(e);
                        C30709g.m124595a(fileChannel2);
                        zM124578a = zM124578a2;
                        return zM124578a;
                    }
                }
                if (channel != null) {
                    try {
                        try {
                            fileLockLock = channel.lock();
                        } catch (Exception e14) {
                            try {
                                C30709g.m124597a(e14);
                            } catch (Exception e15) {
                                e = e15;
                                fileChannel2 = channel;
                                C30709g.m124597a(e);
                                C30709g.m124595a(fileChannel2);
                                zM124578a = zM124578a2;
                                return zM124578a;
                            }
                        }
                    } catch (Throwable th2) {
                        fileChannel = channel;
                        th = th2;
                        C30709g.m124595a(fileChannel);
                        throw th;
                    }
                }
                try {
                    zM124578a2 = runnableC30707e.m124578a();
                    C30709g.m124595a(channel);
                    zM124578a = zM124578a2;
                    return zM124578a;
                } finally {
                    if (fileLockLock != null) {
                        try {
                            fileLockLock.release();
                        } catch (Exception e16) {
                            C30709g.m124597a(e16);
                        }
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                C30709g.m124595a(fileChannel);
                throw th;
            }
        }
    }
}
