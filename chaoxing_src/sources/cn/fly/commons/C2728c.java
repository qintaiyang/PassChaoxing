package cn.fly.commons;

import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Base64;
import androidx.exifinterface.media.ExifInterface;
import cn.fly.FlySDK;
import cn.fly.commons.p028a.C2714l;
import cn.fly.commons.p028a.RunnableC2706d;
import cn.fly.commons.p029b.C2726a;
import cn.fly.commons.p031cc.C2748a;
import cn.fly.mgs.p036a.C2821b;
import cn.fly.tools.C2847b;
import cn.fly.tools.FlyLog;
import cn.fly.tools.network.NetCommunicator;
import cn.fly.tools.network.NetworkHelper;
import cn.fly.tools.utils.DH;
import cn.fly.tools.utils.Data;
import cn.fly.tools.utils.FileLocker;
import cn.fly.tools.utils.HashonHelper;
import cn.fly.tools.utils.ResHelper;
import cn.fly.tools.xcrash.ICrashCallback;
import cn.fly.tools.xcrash.TombstoneManager;
import cn.fly.tools.xcrash.TombstoneParser;
import cn.fly.tools.xcrash.XCrash;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: cn.fly.commons.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2728c {

    /* renamed from: c */
    public static long f2899c;

    /* renamed from: e */
    private static AtomicBoolean f2901e = new AtomicBoolean(false);

    /* renamed from: f */
    private static AtomicBoolean f2902f = new AtomicBoolean(false);

    /* renamed from: g */
    private static AtomicBoolean f2903g = new AtomicBoolean(false);

    /* renamed from: h */
    private static volatile HashMap<String, Object> f2904h = null;

    /* renamed from: i */
    private static ConcurrentHashMap<String, Object> f2905i = new ConcurrentHashMap<>();

    /* renamed from: j */
    private static ConcurrentHashMap<String, Object> f2906j = new ConcurrentHashMap<>();

    /* renamed from: k */
    private static CountDownLatch f2907k = new CountDownLatch(1);

    /* renamed from: l */
    private static CountDownLatch f2908l = new CountDownLatch(1);

    /* renamed from: a */
    public static volatile boolean f2897a = false;

    /* renamed from: m */
    private static volatile boolean f2909m = false;

    /* renamed from: n */
    private static final AtomicBoolean f2910n = new AtomicBoolean(false);

    /* renamed from: o */
    private static volatile boolean f2911o = false;

    /* renamed from: p */
    private static AtomicInteger f2912p = new AtomicInteger(2);

    /* renamed from: q */
    private static volatile int f2913q = -1;

    /* renamed from: r */
    private static AtomicBoolean f2914r = new AtomicBoolean(false);

    /* renamed from: b */
    public static long f2898b = 0;

    /* renamed from: d */
    public static AtomicBoolean f2900d = new AtomicBoolean(false);

    /* renamed from: s */
    private static ConcurrentHashMap<b, Boolean> f2915s = new ConcurrentHashMap<>();

    /* renamed from: t */
    private static volatile boolean f2916t = false;

    /* renamed from: cn.fly.commons.c$a */
    public static class a {

        /* renamed from: a */
        private static volatile AtomicBoolean f2930a = new AtomicBoolean(false);

        private a() {
        }

        /* renamed from: a */
        public void m3023a() {
            if (((Integer) C2728c.m2953a("dm", 1)).intValue() != 1) {
                C2784j.m3284a().m3294b();
            } else if (f2930a.compareAndSet(false, true)) {
                C2784j.m3284a().m3295c();
            }
            if (!C2728c.f2911o) {
                C2728c.m2951A();
            }
            CountDownLatch countDownLatchD = cn.fly.tools.b.d.a(FlySDK.getContext()).d();
            if (countDownLatchD == null) {
                countDownLatchD = cn.fly.tools.b.d.a(FlySDK.getContext()).a();
            }
            try {
                long jCurrentTimeMillis = System.currentTimeMillis();
                FlyLog.getInstance().d("ge dhs_w cdl: " + countDownLatchD, new Object[0]);
                countDownLatchD.await(3500L, TimeUnit.MILLISECONDS);
                FlyLog.getInstance().d("ge dhs_w end, dur: " + (System.currentTimeMillis() - jCurrentTimeMillis), new Object[0]);
            } catch (Throwable th) {
                FlyLog.getInstance().d(th);
            }
            m3021c();
        }

        /* renamed from: c */
        private static void m3021c() {
            new cn.fly.tools.utils.j("PY-CB") { // from class: cn.fly.commons.c.a.1
                /* renamed from: a */
                public void m3026a() throws Throwable {
                    FlyLog.getInstance().d("b enter:" + Process.myPid() + ", lbms: " + C2728c.f2909m, new Object[0]);
                    if (!C2728c.f2909m) {
                        FlyLog.getInstance().d("b lk st: " + Process.myPid(), new Object[0]);
                        C2796v.m3386a(C2796v.m3385a(C2796v.f3192f), new InterfaceC2795u() { // from class: cn.fly.commons.c.a.1.1
                            @Override // cn.fly.commons.InterfaceC2795u
                            /* renamed from: a */
                            public boolean mo2641a(FileLocker fileLocker) {
                                boolean unused = C2728c.f2909m = true;
                                FlyLog.getInstance().d("b lk: " + Process.myPid() + ", proc st", new Object[0]);
                                a.m3022d();
                                C2728c.m3005t();
                                FlyLog.getInstance().d("b lk: " + Process.myPid() + ", proc ed", new Object[0]);
                                return true;
                            }
                        });
                        return;
                    }
                    FlyLog.getInstance().d("b lked already: " + Process.myPid(), new Object[0]);
                    a.m3022d();
                    C2728c.m3005t();
                }
            }.start();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: d */
        public static void m3022d() {
            C2797w.m3390a().m3399b();
            if (C2728c.m2980c()) {
                FlyLog.getInstance().d("b db st", new Object[0]);
                C2780f.m3241a((FlyProduct) null);
                RunnableC2706d.m2700a().m2704b();
                new C2726a(FlySDK.getContext()).m2948a();
            }
        }
    }

    /* renamed from: e */
    public static boolean m2986e() {
        return m2983d();
    }

    /* renamed from: f */
    public static ConcurrentHashMap<String, Object> m2989f() {
        return f2905i;
    }

    /* renamed from: g */
    public static ConcurrentHashMap<String, Object> m2990g() {
        return f2906j;
    }

    /* renamed from: h */
    public static ArrayList<String> m2992h() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(C2787m.m3318a("0045gngngghn"));
        arrayList.add(C2787m.m3318a("005Bhlgngngghn"));
        arrayList.add(C2787m.m3318a("005ihWff8hi"));
        arrayList.add(C2787m.m3318a("0091ghfl'hXfgfiThgeXge"));
        arrayList.add(C2787m.m3318a("010CfjfjfjSeNfiflgffmTgg"));
        return (ArrayList) m2953a(C2787m.m3318a("004=hifkhkVe"), arrayList);
    }

    /* renamed from: j */
    public static void m2995j() {
        f2911o = true;
    }

    /* renamed from: B */
    private static void m2952B() {
        if (f2914r.compareAndSet(false, true)) {
            try {
                int iIntValue = ((Integer) m2953a("xerr", 1)).intValue();
                FlyLog.getInstance().d("[NCRASH] meta " + C2798x.f3234k + " nsw " + iIntValue, new Object[0]);
                if (C2798x.f3234k && iIntValue == 1) {
                    String str = FlySDK.getContext().getFilesDir() + C2787m.m3318a("001n") + "fvv/fly_tombstones";
                    ResHelper.checkAndCreateDir(str);
                    String strD = cn.fly.tools.b.c.a(FlySDK.getContext()).d().D();
                    if (TextUtils.isEmpty(strD) || !strD.contains("arm64-v8a")) {
                        return;
                    }
                    int iInit = XCrash.init(FlySDK.getContext(), new XCrash.InitParameters().setAppVersion(FlySDK.SDK_VERSION_NAME).setJavaRethrow(true).setJavaLogCountMax(10).setJavaDumpAllThreadsCountMax(4).setNativeRethrow(true).setNativeLogCountMax(1).setNativeDumpAllThreadsCountMax(10).setNativeCallback(new ICrashCallback() { // from class: cn.fly.commons.c.2
                        public void onCrash(String str2, String str3) throws Exception {
                            FlyLog.getInstance().d("[ncrash] onCra " + str2 + " emergency " + str3, new Object[0]);
                            String strFromHashMap = HashonHelper.fromHashMap(new HashMap(TombstoneParser.parse(str2, str3)));
                            cn.fly.tools.utils.h.a(FlySDK.getContext()).a("ncat", System.currentTimeMillis());
                            cn.fly.tools.utils.h.a(FlySDK.getContext()).a();
                            FlyLog.getInstance().crash(4, strFromHashMap);
                            TombstoneManager.deleteTombstone(str2);
                        }
                    }).setJavaLogcatEventsLines(1).setJavaLogcatSystemLines(1).setJavaLogcatMainLines(5).setLogDir(str).setNativeDumpFds(false).setPlaceholderCountMax(1).setPlaceholderSizeKb(128).setLogFileMaintainDelayMs(1000));
                    FlyLog.getInstance().d("[ncrash] init " + iInit, new Object[0]);
                }
            } catch (Throwable th) {
                FlyLog.getInstance().d("[NCRASH] init error " + th, new Object[0]);
            }
        }
    }

    /* renamed from: c */
    public static <T> T m2976c(String str, T t2) {
        return (T) m2955a(f2904h, str, t2);
    }

    /* renamed from: d */
    public static <T> T m2982d(String str, T t2) {
        return (T) m2955a((HashMap<String, Object>) HashonHelper.fromJson(C2723ae.m2847b().m2875d()), str, t2);
    }

    /* renamed from: e */
    private static boolean m2987e(String str) {
        List list = (List) m2953a(C2787m.m3318a("002ei"), (Object) null);
        return (list == null || list.size() == 0 || !list.contains(str)) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public static cn.fly.tools.utils.i m2988f(final String str) {
        return new cn.fly.tools.utils.i() { // from class: cn.fly.commons.c.8
            /* renamed from: a */
            public void m3017a() {
                cn.fly.tools.c.a.b.set(Boolean.TRUE);
                if (!TextUtils.isEmpty("M-")) {
                    Thread.currentThread().setName("M-" + str);
                }
                C2728c.m2970b(new cn.fly.tools.utils.d<HashMap<String, Object>>() { // from class: cn.fly.commons.c.8.1
                    /* renamed from: a, reason: merged with bridge method [inline-methods] */
                    public void m3018a(HashMap<String, Object> map) {
                        try {
                            C2728c.m2978c(map);
                            if (map == null) {
                                C2714l.m2749a().m2762c(300000L, C2728c.m2988f(str));
                            }
                        } finally {
                            C2728c.f2903g.set(false);
                        }
                    }
                });
                cn.fly.tools.c.a.b.set(Boolean.FALSE);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v17, types: [java.io.Closeable[]] */
    /* JADX WARN: Type inference failed for: r13v24, types: [java.io.Closeable[]] */
    /* JADX WARN: Type inference failed for: r4v15, types: [java.io.Closeable[]] */
    /* JADX WARN: Type inference failed for: r4v19, types: [java.io.Closeable[]] */
    /* JADX WARN: Type inference failed for: r6v8, types: [java.io.FileOutputStream, java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r7v7, types: [cn.fly.commons.c$10, java.io.OutputStream] */
    /* renamed from: g */
    public static void m2991g(String str) {
        String strM3365b;
        File file;
        ?? fileOutputStream;
        File file2 = null;
        try {
            C2783i.m3267a().m3280a(0);
            strM3365b = C2792r.m3365b(str);
            file = new File(FlySDK.getContext().getFilesDir(), C2787m.m3318a("0033hkVee"));
        } catch (Throwable th) {
            th = th;
        }
        try {
            if (!C2785k.m3296a().m3313b()) {
                C2783i.m3267a().m3280a(18);
                m3008w();
                return;
            }
            if (TextUtils.isEmpty(strM3365b)) {
                C2783i.m3267a().m3280a(1);
                return;
            }
            try {
                if (m2983d()) {
                    C2783i.m3267a().m3280a(2);
                    HashMap map = (HashMap) new NetCommunicator(1024, "9e87e8d4b8f52f2916d0fb4342aa6b54a81a05666d0bdb23cc5ebf3a07440bc3976adff1ce11c64ddcdbfc017920648217196d51e3165e780e58b5460c525ee9", "13bda4b87eb42ab9e64e6b4f3d17cf8005a4ae94af37bc9fd76ebd91a828f017c81bd63cbe2924e361e20003b9e5f47cdac1f5fba5fca05730a32c5c65869590287207e79a604a2aac429e55f0d35c211367bd226dd5e57df7810f036071854aa1061a0f34b418b9178895a531107c652a428cfa6ecfa65333580ae7e0edf0e1").requestSynchronized(C2791q.m3348e(), strM3365b, false);
                    C2783i.m3267a().m3280a(3);
                    String str2 = (String) map.get(C2787m.m3318a("002ZghGi"));
                    String str3 = (String) map.get("m");
                    Boolean bool = (Boolean) map.get(C2787m.m3318a("002fQhk"));
                    boolean zBooleanValue = bool != null ? bool.booleanValue() : false;
                    String str4 = (String) map.get(C2787m.m3318a("002f-gj"));
                    String str5 = (String) map.get("cn");
                    String str6 = (String) map.get("fn");
                    if (TextUtils.isEmpty(str3) || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str4)) {
                        C2783i.m3267a().m3280a(4);
                        ResHelper.deleteFileAndFolder(file);
                    } else {
                        synchronized (C2796v.f3195i) {
                            try {
                                f2905i.clear();
                                f2905i.put("h", str3);
                                f2905i.put("k", str4);
                                f2905i.put("cn", str5);
                                f2905i.put("fn", str6);
                                String strCheckHttpRequestUrl = NetCommunicator.checkHttpRequestUrl(str2);
                                if (zBooleanValue) {
                                    C2783i.m3267a().m3280a(5);
                                    File file3 = new File(file, C2787m.m3318a("008e.fm?g3ghfnhk ee"));
                                    if (!file3.exists() || !str3.equals(Data.MD5(file3))) {
                                        C2783i.m3267a().m3280a(6);
                                        ResHelper.deleteFileAndFolder(file);
                                        file.mkdirs();
                                        try {
                                            fileOutputStream = new FileOutputStream(file3);
                                        } catch (Throwable th2) {
                                            th = th2;
                                        }
                                        try {
                                            new NetworkHelper().download(strCheckHttpRequestUrl, (OutputStream) fileOutputStream, (NetworkHelper.NetworkTimeOut) null);
                                            C2783i.m3267a().m3280a(7);
                                            C2792r.m3361a((Closeable[]) new Closeable[]{fileOutputStream});
                                        } catch (Throwable th3) {
                                            th = th3;
                                            file2 = fileOutputStream;
                                            C2792r.m3361a((Closeable[]) new Closeable[]{file2});
                                            throw th;
                                        }
                                    }
                                } else {
                                    C2783i.m3267a().m3280a(8);
                                    ResHelper.deleteFileAndFolder(file);
                                    final byte[][] bArr = new byte[1][];
                                    final int[] iArr = new int[1];
                                    try {
                                        ?? r7 = new ByteArrayOutputStream() { // from class: cn.fly.commons.c.10
                                            @Override // java.io.ByteArrayOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
                                            public void close() throws IOException {
                                                super.close();
                                                bArr[0] = ((ByteArrayOutputStream) this).buf;
                                                iArr[0] = ((ByteArrayOutputStream) this).count;
                                            }
                                        };
                                        try {
                                            new NetworkHelper().download(strCheckHttpRequestUrl, (OutputStream) r7, (NetworkHelper.NetworkTimeOut) null);
                                            C2783i.m3267a().m3280a(9);
                                            C2792r.m3361a((Closeable[]) new Closeable[]{r7});
                                            f2905i.put("b", bArr[0]);
                                            f2905i.put("s", Integer.valueOf(iArr[0]));
                                        } catch (Throwable th4) {
                                            th = th4;
                                            file2 = r7;
                                            C2792r.m3361a((Closeable[]) new Closeable[]{file2});
                                            throw th;
                                        }
                                    } catch (Throwable th5) {
                                        th = th5;
                                    }
                                }
                            } finally {
                            }
                        }
                    }
                }
            } finally {
                m3009x();
            }
        } catch (Throwable th6) {
            th = th6;
            file2 = file;
            ResHelper.deleteFileAndFolder(file2);
            C2783i.m3267a().m3281a(2, th);
        }
    }

    /* renamed from: s */
    private static void m3004s() {
        if (f2913q == -1) {
            HashMap mapFromJson = HashonHelper.fromJson(C2723ae.m2847b().m2875d());
            if (m2984d((HashMap<String, Object>) mapFromJson)) {
                C2723ae.m2847b().m2881f();
                mapFromJson = null;
            }
            if (mapFromJson == null || mapFromJson.isEmpty()) {
                f2913q = 1;
                return;
            }
            f2913q = 0;
            if (m2975b((HashMap<String, Object>) mapFromJson)) {
                m2962a((HashMap<String, Object>) mapFromJson, false);
            }
        }
    }

    /* renamed from: u */
    private static void m3006u() {
        m2964a(C2787m.m3318a("003(hkhh]i"), C2787m.m3318a("0071fnflhkFi>hhflIe"));
    }

    /* renamed from: v */
    private static void m3007v() {
        new cn.fly.tools.utils.j("PY-NBNG") { // from class: cn.fly.commons.c.7
            /* renamed from: a */
            public void m3016a() throws Throwable {
                FlyLog.getInstance().d("b enter:" + Process.myPid() + ", lbms: " + C2728c.f2909m, new Object[0]);
                if (!C2728c.f2909m) {
                    FlyLog.getInstance().d("b lk st: " + Process.myPid(), new Object[0]);
                    C2796v.m3386a(C2796v.m3385a(C2796v.f3192f), new InterfaceC2795u() { // from class: cn.fly.commons.c.7.1
                        @Override // cn.fly.commons.InterfaceC2795u
                        /* renamed from: a */
                        public boolean mo2641a(FileLocker fileLocker) {
                            boolean unused = C2728c.f2909m = true;
                            FlyLog.getInstance().d("b lk: " + Process.myPid() + ", proc st", new Object[0]);
                            C2728c.m3005t();
                            FlyLog.getInstance().d("b lk: " + Process.myPid() + ", proc ed", new Object[0]);
                            return true;
                        }
                    });
                    return;
                }
                FlyLog.getInstance().d("b lked already: " + Process.myPid(), new Object[0]);
                C2728c.m3005t();
            }
        }.start();
    }

    /* renamed from: w */
    private static void m3008w() {
        m2964a(C2787m.m3318a("0036hk?ee"), C2787m.m3318a("009)jefmhhXnRfnfhfhLee"), C2787m.m3318a("016-jefmhh0ne?fmfhfh-n%fehhhk;nMfhfe4e"), C2787m.m3318a("005Ujefihn5i@ff"), C2787m.m3318a("0124fngj^kQjhjjjfkmjgjkkmhjjf"));
    }

    /* renamed from: x */
    private static void m3009x() {
        Object obj = C2796v.f3195i;
        synchronized (obj) {
            C2783i.m3267a().m3280a(10);
            obj.notifyAll();
        }
    }

    /* renamed from: y */
    private static void m3010y() {
        Object obj = C2796v.f3196j;
        synchronized (obj) {
            obj.notifyAll();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: A */
    public static void m2951A() {
        if (C2719aa.m2797h() && f2910n.compareAndSet(false, true)) {
            try {
                C2821b.m3682a();
            } catch (Throwable unused) {
            }
        }
    }

    /* renamed from: b */
    public static <T> T m2968b(String str, T t2) {
        if (TextUtils.isEmpty(str)) {
            return t2;
        }
        if (f2904h != null) {
            return (T) m2976c(str, t2);
        }
        return (T) m2982d(str, t2);
    }

    /* renamed from: c */
    public static boolean m2980c() {
        return ((Integer) m2953a(C2787m.m3318a("004ePfm2gg"), 0)).intValue() == 1;
    }

    /* renamed from: i */
    public static void m2994i() {
        if (m2974b()) {
            f2916t = true;
            m2973b(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: t */
    public static void m3005t() {
        FlyLog.getInstance().d("b ob st", new Object[0]);
        if (m2974b() && m2980c()) {
            final String str = (String) m2953a(C2787m.m3318a("003,ghIge"), (Object) null);
            if (TextUtils.isEmpty(str)) {
                if (f2916t || C2719aa.m2790b()) {
                    m3009x();
                }
                m3008w();
            } else if (f2916t || f2901e.compareAndSet(false, true)) {
                new cn.fly.tools.utils.j("DY") { // from class: cn.fly.commons.c.5
                    /* renamed from: a */
                    public void m3014a() {
                        C2796v.m3387a(C2796v.m3385a(C2796v.f3190d), false, new InterfaceC2795u() { // from class: cn.fly.commons.c.5.1
                            @Override // cn.fly.commons.InterfaceC2795u
                            /* renamed from: a */
                            public boolean mo2641a(FileLocker fileLocker) {
                                synchronized (C2728c.f2905i) {
                                    C2728c.m2991g(str);
                                }
                                return false;
                            }
                        });
                    }
                }.start();
            }
            if (m2974b() && m2980c()) {
                final String str2 = (String) m2953a("sbr", (Object) null);
                if (TextUtils.isEmpty(str2)) {
                    m3006u();
                    m3010y();
                    return;
                } else {
                    if (!f2916t && !f2902f.compareAndSet(false, true)) {
                        return;
                    }
                    new cn.fly.tools.utils.j("DS") { // from class: cn.fly.commons.c.6
                        /* renamed from: a */
                        public void m3015a() {
                            C2796v.m3387a(C2796v.m3385a(C2796v.f3191e), false, new InterfaceC2795u() { // from class: cn.fly.commons.c.6.1
                                @Override // cn.fly.commons.InterfaceC2795u
                                /* renamed from: a */
                                public boolean mo2641a(FileLocker fileLocker) {
                                    synchronized (C2728c.f2906j) {
                                        C2728c.m2993h(str2);
                                    }
                                    return false;
                                }
                            });
                        }
                    }.start();
                    return;
                }
            }
            m3010y();
            m3006u();
            return;
        }
        if (f2916t || C2719aa.m2790b()) {
            m3009x();
        }
        m3008w();
    }

    /* renamed from: z */
    private static void m3011z() {
        cn.fly.tools.utils.g.a().a(C2787m.m3318a("004Jfm3f6fkfe"), 1);
        cn.fly.tools.utils.g.a().a(C2787m.m3318a("003fii"), 1);
        cn.fly.tools.utils.g.a().a(C2787m.m3318a("003i?fm]e"), 1);
        cn.fly.tools.utils.g.a().a(C2787m.m3318a("002Ghifk"), 1);
        cn.fly.tools.utils.g.a().a(C2787m.m3318a("002?hhhk"), 1);
    }

    /* renamed from: d */
    public static boolean m2983d() {
        return ((Integer) m2953a(C2787m.m3318a("002gZfl"), 0)).intValue() == 1 || C2719aa.m2786a();
    }

    /* renamed from: e */
    private static CountDownLatch m2985e(HashMap<String, Object> map) {
        HashMap<String, Object> map2;
        CountDownLatch countDownLatchA = cn.fly.tools.b.d.a(FlySDK.getContext()).a((String) ResHelper.forceCast(map.get(C2787m.m3318a("002:hkhk")), (Object) null));
        try {
            HashMap<String, Object> map3 = (HashMap) map.get(C2787m.m3318a("002h9fh"));
            String str = (String) ResHelper.forceCast((String) map.get(C2787m.m3318a("002e%fe")), C2787m.m3318a("006Ojgjgjhjhjhjh"));
            HashMap<String, Object> map4 = (HashMap) map.get(C2787m.m3318a("002$gl)l"));
            HashMap map5 = (HashMap) map.get(C2787m.m3318a("004'gl4leZfe"));
            Integer num = (Integer) map.get(C2787m.m3318a("004Tgl[hXfm[k"));
            if (map3 == null || map3.size() <= 0 || TextUtils.isEmpty(str)) {
                if (map4 == null || map4.size() <= 0 || map5 == null || map5.size() <= 0) {
                    map2 = map;
                } else {
                    map2 = map;
                    m2961a(map2, map3, map4, map5, num, countDownLatchA);
                    C2785k.m3296a().m3310a(map2, map3, map4);
                }
            } else {
                map2 = map;
                m2961a(map2, map3, map4, map5, num, countDownLatchA);
                C2785k.m3296a().m3310a(map2, map3, map4);
            }
            map2.put(C2787m.m3318a("010Cfe5hFfffkNeh8hefkfhZh"), Long.valueOf(System.currentTimeMillis()));
            C2723ae.m2847b().m2873c(HashonHelper.fromHashMap(map2));
            m3011z();
            return countDownLatchA;
        } catch (Throwable th) {
            FlyLog.getInstance().d(th);
            return countDownLatchA;
        }
    }

    /* renamed from: a */
    public static void m2963a(final CountDownLatch countDownLatch) {
        m3004s();
        m2952B();
        new cn.fly.tools.utils.j("PY-C") { // from class: cn.fly.commons.c.1
            /* renamed from: a */
            public void m3012a() {
                cn.fly.tools.c.a.b.set(Boolean.TRUE);
                FlyLog.getInstance().d("g lk st: " + Process.myPid(), new Object[0]);
                boolean zM3386a = C2796v.m3386a(C2796v.m3385a(C2796v.f3193g), new InterfaceC2795u() { // from class: cn.fly.commons.c.1.1
                    @Override // cn.fly.commons.InterfaceC2795u
                    /* renamed from: a */
                    public boolean mo2641a(FileLocker fileLocker) {
                        FlyLog.getInstance().d("g lk pd: " + Process.myPid() + ", proc st", new Object[0]);
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        C2723ae.m2849w();
                        C2728c.m2979c(countDownLatch);
                        FlyLog.getInstance().d("g lk pd: " + Process.myPid() + ", proc ed, dur: " + (System.currentTimeMillis() - jCurrentTimeMillis) + ", release: y", new Object[0]);
                        return false;
                    }
                });
                FlyLog.getInstance().d("g lk res: " + zM3386a + Process.myPid(), new Object[0]);
                cn.fly.tools.c.a.b.set(Boolean.FALSE);
            }
        }.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public static void m2979c(CountDownLatch countDownLatch) {
        if (m2974b()) {
            m2958a(new b() { // from class: cn.fly.commons.c.3
                @Override // cn.fly.commons.C2728c.b
                /* renamed from: a */
                public void mo2828a() {
                    new a().m3023a();
                }
            }, true);
            if (f2913q == 1) {
                FlyLog.getInstance().d("g ch: n", new Object[0]);
                m2973b(false);
                return;
            }
            FlyLog.getInstance().d("g ch: y", new Object[0]);
            boolean z = System.currentTimeMillis() - C2723ae.m2847b().m2865b(C2723ae.f2869m, 0L) < 2000;
            FlyLog.getInstance().d("g ch fre: " + z, new Object[0]);
            if (z) {
                if (countDownLatch != null) {
                    try {
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        FlyLog.getInstance().d("g dhs_w cdl: " + countDownLatch, new Object[0]);
                        countDownLatch.await(3500L, TimeUnit.MILLISECONDS);
                        FlyLog.getInstance().d("g dhs_w end, dur: " + (System.currentTimeMillis() - jCurrentTimeMillis), new Object[0]);
                    } catch (Throwable th) {
                        FlyLog.getInstance().d(th);
                    }
                }
                m3007v();
                return;
            }
            m2973b(true);
        }
    }

    /* renamed from: d */
    private static boolean m2984d(HashMap<String, Object> map) {
        if (map != null) {
            long jLongValue = ((Long) ResHelper.forceCast(map.get(C2787m.m3318a("010Pfe*hAfffk!ehChefkfhJh")), 0L)).longValue();
            long jIntValue = ((Integer) ResHelper.forceCast(map.get(C2787m.m3318a("004Qflgl2e!gh")), 86400)).intValue() * 1000;
            if (jLongValue != 0) {
                if (jIntValue > 0) {
                    return System.currentTimeMillis() - jLongValue >= jIntValue;
                }
                if (jIntValue == 0) {
                    return System.currentTimeMillis() - jLongValue >= 86400000;
                }
                return true ^ C2792r.m3362a(System.currentTimeMillis(), jLongValue);
            }
        }
        return false;
    }

    /* renamed from: b */
    private static boolean m2975b(HashMap<String, Object> map) {
        return map == null || ((Integer) ResHelper.forceCast(map.get(C2787m.m3318a("002k:fm")), 0)).intValue() == 0;
    }

    /* renamed from: b */
    public static boolean m2974b() {
        return ((Integer) m2953a(C2787m.m3318a("002k6fm"), 0)).intValue() == 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: h */
    public static void m2993h(String str) {
        String strM3365b;
        File file;
        File file2 = null;
        try {
            strM3365b = C2792r.m3365b(str);
            file = new File(FlySDK.getContext().getFilesDir(), C2787m.m3318a("003FhkhhYi"));
        } catch (Throwable th) {
            th = th;
        }
        try {
            File file3 = new File(FlySDK.getContext().getFilesDir(), C2787m.m3318a("007Wfnflhk=iThhflZe"));
            if (!C2785k.m3296a().m3313b()) {
                ResHelper.deleteFileAndFolder(file);
                ResHelper.deleteFileAndFolder(file3);
            } else if (TextUtils.isEmpty(strM3365b)) {
                ResHelper.deleteFileAndFolder(file);
            } else if (m2983d()) {
                HashMap<String, Object> mapM3348e = C2791q.m3348e();
                mapM3348e.put(C2787m.m3318a("007<ff.h6flhkfkfm*g"), String.valueOf(C2748a.m3070a()));
                ArrayList arrayList = (ArrayList) ((HashMap) new NetCommunicator(1024, "9e87e8d4b8f52f2916d0fb4342aa6b54a81a05666d0bdb23cc5ebf3a07440bc3976adff1ce11c64ddcdbfc017920648217196d51e3165e780e58b5460c525ee9", "13bda4b87eb42ab9e64e6b4f3d17cf8005a4ae94af37bc9fd76ebd91a828f017c81bd63cbe2924e361e20003b9e5f47cdac1f5fba5fca05730a32c5c65869590287207e79a604a2aac429e55f0d35c211367bd226dd5e57df7810f036071854aa1061a0f34b418b9178895a531107c652a428cfa6ecfa65333580ae7e0edf0e1").requestWithoutEncode(false, NetCommunicator.getCommonDefaultHeaders(), mapM3348e, strM3365b, true)).get(C2787m.m3318a("004iMfkhkFk"));
                if (arrayList != null && !arrayList.isEmpty()) {
                    synchronized (C2796v.f3196j) {
                        f2906j.clear();
                        f2906j.put(C2787m.m3318a("002ik"), arrayList);
                    }
                }
                ResHelper.deleteFileAndFolder(file);
                ResHelper.deleteFileAndFolder(file3);
            }
        } catch (Throwable th2) {
            th = th2;
            file2 = file;
            try {
                C2782h.m3251a().m3264a(9, -1, th, "-1");
                ResHelper.deleteFileAndFolder(file2);
            } finally {
                m3010y();
            }
        }
    }

    /* renamed from: a */
    public static boolean m2965a() {
        return f2900d.get();
    }

    /* renamed from: a */
    public static <T> T m2953a(String str, T t2) {
        if (TextUtils.isEmpty(str) || f2904h == null || !CSCenter.getInstance().isConfigEnable()) {
            return t2;
        }
        if (m2984d(f2904h)) {
            f2904h.clear();
            f2904h = new HashMap<>();
            m2973b(true);
        }
        return (T) ResHelper.forceCast(f2904h.get(str), t2);
    }

    /* renamed from: b */
    private static void m2973b(boolean z) {
        if (f2903g.compareAndSet(false, true)) {
            String str = String.format(C2787m.m3318a("005!gfiejmlmhk"), z ? ExifInterface.GPS_MEASUREMENT_IN_PROGRESS : ExifInterface.LATITUDE_SOUTH);
            if (z) {
                C2721ac.f2838a.execute(m2988f(str));
            } else {
                m2988f(str).run();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static void m2970b(final cn.fly.tools.utils.d<HashMap<String, Object>> dVar) {
        cn.fly.tools.c.a.b.set(Boolean.TRUE);
        DH.requester(FlySDK.getContext()).getDetailNetworkTypeForStatic().getODH().request(new DH.DHResponder() { // from class: cn.fly.commons.c.9
            public void onResponse(DH.DHResponse dHResponse) {
                cn.fly.tools.c.a.b.set(Boolean.TRUE);
                try {
                    HashMap mapM2969b = C2728c.m2969b(dHResponse);
                    while (C2728c.f2912p.get() > 0 && (mapM2969b == null || mapM2969b.isEmpty())) {
                        try {
                            Thread.sleep(30000L);
                        } catch (Throwable th) {
                            FlyLog.getInstance().d(th);
                        }
                        mapM2969b = C2728c.m2969b(dHResponse);
                        if (mapM2969b == null || mapM2969b.isEmpty()) {
                            C2728c.f2912p.getAndDecrement();
                        }
                    }
                    dVar.a(mapM2969b);
                } catch (Throwable th2) {
                    FlyLog.getInstance().d(th2);
                    dVar.a((Object) null);
                }
            }
        });
    }

    /* renamed from: a */
    private static <T> T m2955a(HashMap<String, Object> map, String str, T t2) {
        return (map == null || TextUtils.isEmpty(str) || m2984d(map) || !m2975b(map)) ? t2 : (T) ResHelper.forceCast(map.get(str), t2);
    }

    /* renamed from: cn.fly.commons.c$b */
    public static abstract class b {
        /* renamed from: a */
        public void mo2828a() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static HashMap<String, Object> m2969b(DH.DHResponse dHResponse) {
        try {
            String packageName = DH.SyncMtd.getPackageName();
            String strM3341a = C2791q.m3341a();
            HashMap map = new HashMap();
            map.put(C2787m.m3318a("003DgjYh ge"), strM3341a);
            map.put(C2787m.m3318a("013Ggmhk<h(fljmggfe+hgkZfkIk6ge"), C2722ad.m2841h());
            map.put(C2787m.m3318a("0046fhfmfkfe"), dHResponse.getODH());
            HashMap<String, Object> mapM3343a = C2791q.m3343a(dHResponse.getDetailNetworkTypeForStatic());
            mapM3343a.put(C2787m.m3318a("002k8hk"), String.valueOf(System.currentTimeMillis()));
            int i2 = 1;
            mapM3343a.put("nbs", 1);
            int privacyGrantedStatus = FlySDK.getPrivacyGrantedStatus();
            if (privacyGrantedStatus != -1) {
                mapM3343a.put(C2787m.m3318a("009Vfkhkhfglfl8hh@in(l"), String.valueOf(privacyGrantedStatus == 1));
            }
            String strM3318a = C2787m.m3318a("0029ffjj");
            if (!FlySDK.checkV6()) {
                i2 = -1;
            }
            mapM3343a.put(strM3318a, String.valueOf(i2));
            mapM3343a.put("ait", Long.valueOf(C2800z.m3427a().m3437d()));
            if (C2722ad.m2837d() == 2) {
                FlyLog.getInstance().d("g*f chk PU5H: Nw, psrd", new Object[0]);
                String strM2899v = C2723ae.m2847b().m2899v();
                if (!TextUtils.isEmpty(strM2899v)) {
                    mapM3343a.put("psid", strM2899v);
                }
            } else {
                FlyLog.getInstance().d("g*f chk PU5H: No/Od, psid", new Object[0]);
                String strM3244b = C2780f.m3244b();
                if (!TextUtils.isEmpty(strM3244b)) {
                    mapM3343a.put("psid", strM3244b + packageName);
                }
            }
            String strHttpGet = new NetworkHelper().httpGet(C2784j.m3284a().m3292a("gcfg") + "/v6/gcf", mapM3343a, map);
            HashMap mapFromJson = HashonHelper.fromJson(strHttpGet);
            if (mapFromJson.isEmpty()) {
                return null;
            }
            if ("200".equals(String.valueOf(mapFromJson.get(C2787m.m3318a("006_hk kfk2fihk"))))) {
                f2898b = ((Long) mapFromJson.get(C2787m.m3318a("009k2fkfh@hDhk kf%fh0l"))).longValue();
                f2899c = SystemClock.elapsedRealtime();
                byte[] bArrRawMD5 = Data.rawMD5((strM3341a + ":" + packageName + ":" + f2898b).getBytes("utf-8"));
                String str = (String) ResHelper.forceCast(mapFromJson.get(C2787m.m3318a("0021hk1e")));
                if (str != null) {
                    String str2 = new String(Data.AES128Decode(bArrRawMD5, Base64.decode(str, 2)), "utf-8");
                    FlyLog.getInstance().d("sw: " + str2, new Object[0]);
                    HashMap<String, Object> mapFromJson2 = HashonHelper.fromJson(str2);
                    if (!mapFromJson2.isEmpty()) {
                        mapFromJson2.put(C2787m.m3318a("010]fe!h2fffk=ehRhefkfhUh"), Long.valueOf(System.currentTimeMillis()));
                        C2723ae.m2847b().m2876d(HashonHelper.fromHashMap(mapFromJson2));
                        return mapFromJson2;
                    }
                    throw new Throwable("RS is illegal: " + strHttpGet);
                }
                throw new Throwable("RS is illegal: " + strHttpGet);
            }
            throw new Throwable("RS is illegal: " + strHttpGet);
        } catch (Throwable th) {
            FlyLog.getInstance().w(th);
            return null;
        }
    }

    /* renamed from: a */
    public static <T> T m2954a(String str, T t2, long j2) {
        try {
            if (f2904h == null || f2904h.isEmpty()) {
                if (f2907k.getCount() > 0) {
                    if (j2 > 0) {
                        f2907k.await(j2, TimeUnit.MILLISECONDS);
                    } else {
                        f2907k.await();
                    }
                }
            }
            if (!m2987e(str) && f2908l.getCount() > 0) {
                if (j2 > 0) {
                    f2908l.await(j2, TimeUnit.MILLISECONDS);
                } else {
                    f2908l.await();
                }
            }
        } catch (Throwable th) {
            FlyLog.getInstance().d(th);
        }
        return (T) m2953a(str, t2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public static void m2978c(HashMap<String, Object> map) {
        if (map == null) {
            HashMap<String, Object> mapFromJson = HashonHelper.fromJson(C2723ae.m2847b().m2878e());
            if (!m2984d(mapFromJson)) {
                map = mapFromJson;
            }
            C2723ae.m2847b().m2881f();
        }
        if (map != null && !map.isEmpty()) {
            m2985e(map);
            FlyLog.getInstance().d("sw fin: " + HashonHelper.fromHashMap(map), new Object[0]);
        }
        m2962a(map, true);
        cn.fly.tools.c.a.b.set(Boolean.FALSE);
    }

    /* renamed from: a */
    public static boolean m2966a(String str) {
        return !TextUtils.isEmpty(str) && m2974b() && m2980c() && ((Integer) m2953a(str, 0)).intValue() != 0;
    }

    /* renamed from: a */
    private static void m2962a(HashMap<String, Object> map, boolean z) {
        f2904h = new HashMap<>();
        if (map != null) {
            f2904h.putAll(map);
            C2847b.m4005a();
            if (z) {
                f2900d.set(true);
                ConcurrentHashMap<b, Boolean> concurrentHashMap = f2915s;
                if (concurrentHashMap != null && !concurrentHashMap.isEmpty()) {
                    for (Map.Entry<b, Boolean> entry : f2915s.entrySet()) {
                        final b key = entry.getKey();
                        if (entry.getValue().booleanValue()) {
                            try {
                                key.mo2828a();
                            } catch (Throwable th) {
                                FlyLog.getInstance().d(th);
                            }
                        } else {
                            C2721ac.f2838a.execute(new cn.fly.tools.utils.i() { // from class: cn.fly.commons.c.4
                                /* renamed from: a */
                                public void m3013a() throws Throwable {
                                    key.mo2828a();
                                }
                            });
                        }
                    }
                }
                FlyLog.getInstance().d("olCfLd done", new Object[0]);
            }
        }
        try {
            if (z) {
                f2907k.countDown();
                f2908l.countDown();
            } else {
                f2907k.countDown();
            }
        } catch (Throwable unused) {
        }
    }

    /* renamed from: a */
    private static void m2961a(HashMap<String, Object> map, HashMap<String, Object> map2, HashMap<String, Object> map3, HashMap<String, Object> map4, Integer num, CountDownLatch countDownLatch) {
        if (num != null && num.intValue() == 2) {
            cn.fly.tools.c.a.b.set(Boolean.FALSE);
            try {
                countDownLatch.await(3500L, TimeUnit.MILLISECONDS);
                FlyLog.getInstance().d("dhs wt geot.2 ovr", new Object[0]);
            } catch (Throwable th) {
                FlyLog.getInstance().d(th);
            }
        }
        boolean zM3312a = C2785k.m3296a().m3312a(true);
        C2785k.m3296a().m3314c().put(C2787m.m3318a("006hZfhfjfl<hVhk"), Boolean.valueOf(zM3312a));
        if (map2 != null && map2.size() > 0 && !zM3312a) {
            FlyLog.getInstance().d("dhs em dg", new Object[0]);
            map.putAll(map2);
        } else if (map3 != null && map3.size() > 0 && !C2785k.m3296a().m3311a(map4)) {
            FlyLog.getInstance().d("dhs gpe dg", new Object[0]);
            map.putAll(map3);
        }
        map.remove(C2787m.m3318a("0028glGl"));
        map.remove(C2787m.m3318a("002h;fh"));
    }

    /* renamed from: a */
    private static void m2964a(String... strArr) {
        File filesDir = FlySDK.getContext().getFilesDir();
        for (String str : strArr) {
            try {
                C2792r.m3359a(new File(filesDir, str));
            } catch (Throwable th) {
                FlyLog.getInstance().d(th);
            }
        }
    }

    /* renamed from: a */
    public static void m2958a(b bVar, boolean... zArr) {
        if (bVar != null) {
            synchronized (f2915s) {
                boolean z = false;
                if (zArr != null) {
                    try {
                        if (zArr.length > 0 && zArr[0]) {
                            z = true;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                f2915s.put(bVar, Boolean.valueOf(z));
            }
        }
    }

    /* renamed from: a */
    public static void m2957a(b bVar) {
        if (bVar != null) {
            synchronized (f2915s) {
                f2915s.remove(bVar);
            }
        }
    }
}
