package cn.fly.commons;

import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Base64;
import androidx.exifinterface.media.ExifInterface;
import cn.fly.FlySDK;
import cn.fly.commons.p043a.C2797l;
import cn.fly.commons.p043a.RunnableC2789d;
import cn.fly.commons.p044b.C2809a;
import cn.fly.commons.p046cc.C2831a;
import cn.fly.mgs.p051a.C2904b;
import cn.fly.tools.C2930b;
import cn.fly.tools.FlyLog;
import cn.fly.tools.network.NetCommunicator;
import cn.fly.tools.network.NetworkHelper;
import cn.fly.tools.p053b.C2933c;
import cn.fly.tools.p053b.C2934d;
import cn.fly.tools.p054c.C2948a;
import cn.fly.tools.utils.AbstractC3003d;
import cn.fly.tools.utils.AbstractC3009j;
import cn.fly.tools.utils.AbstractRunnableC3008i;
import cn.fly.tools.utils.C2963DH;
import cn.fly.tools.utils.C3006g;
import cn.fly.tools.utils.C3007h;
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
public class C2811c {

    /* renamed from: c */
    public static long f3141c;

    /* renamed from: e */
    private static AtomicBoolean f3143e = new AtomicBoolean(false);

    /* renamed from: f */
    private static AtomicBoolean f3144f = new AtomicBoolean(false);

    /* renamed from: g */
    private static AtomicBoolean f3145g = new AtomicBoolean(false);

    /* renamed from: h */
    private static volatile HashMap<String, Object> f3146h = null;

    /* renamed from: i */
    private static ConcurrentHashMap<String, Object> f3147i = new ConcurrentHashMap<>();

    /* renamed from: j */
    private static ConcurrentHashMap<String, Object> f3148j = new ConcurrentHashMap<>();

    /* renamed from: k */
    private static CountDownLatch f3149k = new CountDownLatch(1);

    /* renamed from: l */
    private static CountDownLatch f3150l = new CountDownLatch(1);

    /* renamed from: a */
    public static volatile boolean f3139a = false;

    /* renamed from: m */
    private static volatile boolean f3151m = false;

    /* renamed from: n */
    private static final AtomicBoolean f3152n = new AtomicBoolean(false);

    /* renamed from: o */
    private static volatile boolean f3153o = false;

    /* renamed from: p */
    private static AtomicInteger f3154p = new AtomicInteger(2);

    /* renamed from: q */
    private static volatile int f3155q = -1;

    /* renamed from: r */
    private static AtomicBoolean f3156r = new AtomicBoolean(false);

    /* renamed from: b */
    public static long f3140b = 0;

    /* renamed from: d */
    public static AtomicBoolean f3142d = new AtomicBoolean(false);

    /* renamed from: s */
    private static ConcurrentHashMap<b, Boolean> f3157s = new ConcurrentHashMap<>();

    /* renamed from: t */
    private static volatile boolean f3158t = false;

    /* renamed from: cn.fly.commons.c$a */
    public static class a {

        /* renamed from: a */
        private static volatile AtomicBoolean f3172a = new AtomicBoolean(false);

        private a() {
        }

        /* renamed from: a */
        public void m3303a() {
            if (((Integer) C2811c.m3241a("dm", 1)).intValue() != 1) {
                C2867j.m3556a().m3566b();
            } else if (f3172a.compareAndSet(false, true)) {
                C2867j.m3556a().m3567c();
            }
            if (!C2811c.f3153o) {
                C2811c.m3239A();
            }
            CountDownLatch countDownLatchM4453d = C2934d.m4421a(FlySDK.getContext()).m4453d();
            if (countDownLatchM4453d == null) {
                countDownLatchM4453d = C2934d.m4421a(FlySDK.getContext()).m4449a();
            }
            try {
                long jCurrentTimeMillis = System.currentTimeMillis();
                FlyLog.getInstance().m4628d("ge dhs_w cdl: " + countDownLatchM4453d, new Object[0]);
                countDownLatchM4453d.await(3500L, TimeUnit.MILLISECONDS);
                FlyLog.getInstance().m4628d("ge dhs_w end, dur: " + (System.currentTimeMillis() - jCurrentTimeMillis), new Object[0]);
            } catch (Throwable th) {
                FlyLog.getInstance().m4629d(th);
            }
            m3301c();
        }

        /* renamed from: c */
        private static void m3301c() {
            new AbstractC3009j("PY-CB") { // from class: cn.fly.commons.c.a.1
                @Override // cn.fly.tools.utils.AbstractC3009j
                /* renamed from: a */
                public void mo3099a() throws Throwable {
                    FlyLog.getInstance().m4628d("b enter:" + Process.myPid() + ", lbms: " + C2811c.f3151m, new Object[0]);
                    if (!C2811c.f3151m) {
                        FlyLog.getInstance().m4628d("b lk st: " + Process.myPid(), new Object[0]);
                        C2879v.m3657a(C2879v.m3656a(C2879v.f3434f), new InterfaceC2878u() { // from class: cn.fly.commons.c.a.1.1
                            @Override // cn.fly.commons.InterfaceC2878u
                            /* renamed from: a */
                            public boolean mo2946a(FileLocker fileLocker) {
                                boolean unused = C2811c.f3151m = true;
                                FlyLog.getInstance().m4628d("b lk: " + Process.myPid() + ", proc st", new Object[0]);
                                a.m3302d();
                                C2811c.m3293t();
                                FlyLog.getInstance().m4628d("b lk: " + Process.myPid() + ", proc ed", new Object[0]);
                                return true;
                            }
                        });
                        return;
                    }
                    FlyLog.getInstance().m4628d("b lked already: " + Process.myPid(), new Object[0]);
                    a.m3302d();
                    C2811c.m3293t();
                }
            }.start();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: d */
        public static void m3302d() {
            C2880w.m3661a().m3670b();
            if (C2811c.m3268c()) {
                FlyLog.getInstance().m4628d("b db st", new Object[0]);
                C2863f.m3520a((FlyProduct) null);
                RunnableC2789d.m3002a().m3006b();
                new C2809a(FlySDK.getContext()).m3237a();
            }
        }
    }

    /* renamed from: e */
    public static boolean m3274e() {
        return m3271d();
    }

    /* renamed from: f */
    public static ConcurrentHashMap<String, Object> m3277f() {
        return f3147i;
    }

    /* renamed from: g */
    public static ConcurrentHashMap<String, Object> m3278g() {
        return f3148j;
    }

    /* renamed from: h */
    public static ArrayList<String> m3280h() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(C2870m.m3590a("0045gngngghn"));
        arrayList.add(C2870m.m3590a("005Bhlgngngghn"));
        arrayList.add(C2870m.m3590a("005ihWff8hi"));
        arrayList.add(C2870m.m3590a("0091ghfl'hXfgfiThgeXge"));
        arrayList.add(C2870m.m3590a("010CfjfjfjSeNfiflgffmTgg"));
        return (ArrayList) m3241a(C2870m.m3590a("004=hifkhkVe"), arrayList);
    }

    /* renamed from: j */
    public static void m3283j() {
        f3153o = true;
    }

    /* renamed from: B */
    private static void m3240B() {
        if (f3156r.compareAndSet(false, true)) {
            try {
                int iIntValue = ((Integer) m3241a("xerr", 1)).intValue();
                FlyLog.getInstance().m4628d("[NCRASH] meta " + C2881x.f3476k + " nsw " + iIntValue, new Object[0]);
                if (C2881x.f3476k && iIntValue == 1) {
                    String str = FlySDK.getContext().getFilesDir() + C2870m.m3590a("001n") + "fvv/fly_tombstones";
                    ResHelper.checkAndCreateDir(str);
                    String strMo4194D = C2933c.m4413a(FlySDK.getContext()).m4418d().mo4194D();
                    if (TextUtils.isEmpty(strMo4194D) || !strMo4194D.contains("arm64-v8a")) {
                        return;
                    }
                    int iInit = XCrash.init(FlySDK.getContext(), new XCrash.InitParameters().setAppVersion(FlySDK.SDK_VERSION_NAME).setJavaRethrow(true).setJavaLogCountMax(10).setJavaDumpAllThreadsCountMax(4).setNativeRethrow(true).setNativeLogCountMax(1).setNativeDumpAllThreadsCountMax(10).setNativeCallback(new ICrashCallback() { // from class: cn.fly.commons.c.2
                        @Override // cn.fly.tools.xcrash.ICrashCallback
                        public void onCrash(String str2, String str3) throws Exception {
                            FlyLog.getInstance().m4628d("[ncrash] onCra " + str2 + " emergency " + str3, new Object[0]);
                            String strFromHashMap = HashonHelper.fromHashMap(new HashMap(TombstoneParser.parse(str2, str3)));
                            C3007h.m5029a(FlySDK.getContext()).m5032a("ncat", System.currentTimeMillis());
                            C3007h.m5029a(FlySDK.getContext()).m5034a();
                            FlyLog.getInstance().crash(4, strFromHashMap);
                            TombstoneManager.deleteTombstone(str2);
                        }
                    }).setJavaLogcatEventsLines(1).setJavaLogcatSystemLines(1).setJavaLogcatMainLines(5).setLogDir(str).setNativeDumpFds(false).setPlaceholderCountMax(1).setPlaceholderSizeKb(128).setLogFileMaintainDelayMs(1000));
                    FlyLog.getInstance().m4628d("[ncrash] init " + iInit, new Object[0]);
                }
            } catch (Throwable th) {
                FlyLog.getInstance().m4628d("[NCRASH] init error " + th, new Object[0]);
            }
        }
    }

    /* renamed from: c */
    public static <T> T m3264c(String str, T t9) {
        return (T) m3243a(f3146h, str, t9);
    }

    /* renamed from: d */
    public static <T> T m3270d(String str, T t9) {
        return (T) m3243a((HashMap<String, Object>) HashonHelper.fromJson(C2806ae.m3141b().m3169d()), str, t9);
    }

    /* renamed from: e */
    private static boolean m3275e(String str) {
        List list = (List) m3241a(C2870m.m3590a("002ei"), (Object) null);
        return (list == null || list.size() == 0 || !list.contains(str)) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public static AbstractRunnableC3008i m3276f(final String str) {
        return new AbstractRunnableC3008i() { // from class: cn.fly.commons.c.8
            @Override // cn.fly.tools.utils.AbstractRunnableC3008i
            /* renamed from: a */
            public void mo2871a() {
                C2948a.f4085b.set(Boolean.TRUE);
                if (!TextUtils.isEmpty("M-")) {
                    Thread.currentThread().setName("M-" + str);
                }
                C2811c.m3258b(new AbstractC3003d<HashMap<String, Object>>() { // from class: cn.fly.commons.c.8.1
                    @Override // cn.fly.tools.utils.AbstractC3003d
                    /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
                    public void mo3001a(HashMap<String, Object> map) {
                        try {
                            C2811c.m3266c(map);
                            if (map == null) {
                                C2797l.m3049a().m3062c(300000L, C2811c.m3276f(str));
                            }
                        } finally {
                            C2811c.f3145g.set(false);
                        }
                    }
                });
                C2948a.f4085b.set(Boolean.FALSE);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v17, types: [java.io.Closeable[]] */
    /* JADX WARN: Type inference failed for: r13v24, types: [java.io.Closeable[]] */
    /* JADX WARN: Type inference failed for: r4v15, types: [java.io.Closeable[]] */
    /* JADX WARN: Type inference failed for: r4v19, types: [java.io.Closeable[]] */
    /* JADX WARN: Type inference failed for: r4v20, types: [cn.fly.tools.network.NetworkHelper] */
    /* JADX WARN: Type inference failed for: r6v8, types: [java.io.FileOutputStream, java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r7v7, types: [cn.fly.commons.c$10, java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r8v7, types: [cn.fly.tools.network.NetworkHelper] */
    /* renamed from: g */
    public static void m3279g(String str) {
        String strM3637b;
        File file;
        ?? fileOutputStream;
        File file2 = null;
        try {
            C2866i.m3541a().m3554a(0);
            strM3637b = C2875r.m3637b(str);
            file = new File(FlySDK.getContext().getFilesDir(), C2870m.m3590a("0033hkVee"));
        } catch (Throwable th) {
            th = th;
        }
        try {
            if (!C2868k.m3568a().m3585b()) {
                C2866i.m3541a().m3554a(18);
                m3296w();
                return;
            }
            if (TextUtils.isEmpty(strM3637b)) {
                C2866i.m3541a().m3554a(1);
                return;
            }
            try {
                if (m3271d()) {
                    C2866i.m3541a().m3554a(2);
                    HashMap map = (HashMap) new NetCommunicator(1024, "9e87e8d4b8f52f2916d0fb4342aa6b54a81a05666d0bdb23cc5ebf3a07440bc3976adff1ce11c64ddcdbfc017920648217196d51e3165e780e58b5460c525ee9", "13bda4b87eb42ab9e64e6b4f3d17cf8005a4ae94af37bc9fd76ebd91a828f017c81bd63cbe2924e361e20003b9e5f47cdac1f5fba5fca05730a32c5c65869590287207e79a604a2aac429e55f0d35c211367bd226dd5e57df7810f036071854aa1061a0f34b418b9178895a531107c652a428cfa6ecfa65333580ae7e0edf0e1").requestSynchronized(C2874q.m3620e(), strM3637b, false);
                    C2866i.m3541a().m3554a(3);
                    String str2 = (String) map.get(C2870m.m3590a("002ZghGi"));
                    String str3 = (String) map.get("m");
                    Boolean bool = (Boolean) map.get(C2870m.m3590a("002fQhk"));
                    boolean zBooleanValue = bool != null ? bool.booleanValue() : false;
                    String str4 = (String) map.get(C2870m.m3590a("002f-gj"));
                    String str5 = (String) map.get("cn");
                    String str6 = (String) map.get("fn");
                    if (TextUtils.isEmpty(str3) || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str4)) {
                        C2866i.m3541a().m3554a(4);
                        ResHelper.deleteFileAndFolder(file);
                    } else {
                        synchronized (C2879v.f3437i) {
                            try {
                                f3147i.clear();
                                f3147i.put("h", str3);
                                f3147i.put("k", str4);
                                f3147i.put("cn", str5);
                                f3147i.put("fn", str6);
                                String strCheckHttpRequestUrl = NetCommunicator.checkHttpRequestUrl(str2);
                                if (zBooleanValue) {
                                    C2866i.m3541a().m3554a(5);
                                    File file3 = new File(file, C2870m.m3590a("008e.fm?g3ghfnhk ee"));
                                    if (!file3.exists() || !str3.equals(Data.MD5(file3))) {
                                        C2866i.m3541a().m3554a(6);
                                        ResHelper.deleteFileAndFolder(file);
                                        file.mkdirs();
                                        try {
                                            fileOutputStream = new FileOutputStream(file3);
                                        } catch (Throwable th2) {
                                            th = th2;
                                        }
                                        try {
                                            new NetworkHelper().download(strCheckHttpRequestUrl, fileOutputStream, null);
                                            C2866i.m3541a().m3554a(7);
                                            C2875r.m3633a((Closeable[]) new Closeable[]{fileOutputStream});
                                        } catch (Throwable th3) {
                                            th = th3;
                                            file2 = fileOutputStream;
                                            C2875r.m3633a((Closeable[]) new Closeable[]{file2});
                                            throw th;
                                        }
                                    }
                                } else {
                                    C2866i.m3541a().m3554a(8);
                                    ResHelper.deleteFileAndFolder(file);
                                    final byte[][] bArr = new byte[1][];
                                    final int[] iArr = new int[1];
                                    try {
                                        ?? r72 = new ByteArrayOutputStream() { // from class: cn.fly.commons.c.10
                                            @Override // java.io.ByteArrayOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
                                            public void close() throws IOException {
                                                super.close();
                                                bArr[0] = ((ByteArrayOutputStream) this).buf;
                                                iArr[0] = ((ByteArrayOutputStream) this).count;
                                            }
                                        };
                                        try {
                                            new NetworkHelper().download(strCheckHttpRequestUrl, r72, null);
                                            C2866i.m3541a().m3554a(9);
                                            C2875r.m3633a((Closeable[]) new Closeable[]{r72});
                                            f3147i.put("b", bArr[0]);
                                            f3147i.put("s", Integer.valueOf(iArr[0]));
                                        } catch (Throwable th4) {
                                            th = th4;
                                            file2 = r72;
                                            C2875r.m3633a((Closeable[]) new Closeable[]{file2});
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
                m3297x();
            }
        } catch (Throwable th6) {
            th = th6;
            file2 = file;
            ResHelper.deleteFileAndFolder(file2);
            C2866i.m3541a().m3555a(2, th);
        }
    }

    /* renamed from: s */
    private static void m3292s() {
        if (f3155q == -1) {
            HashMap mapFromJson = HashonHelper.fromJson(C2806ae.m3141b().m3169d());
            if (m3272d((HashMap<String, Object>) mapFromJson)) {
                C2806ae.m3141b().m3175f();
                mapFromJson = null;
            }
            if (mapFromJson == null || mapFromJson.isEmpty()) {
                f3155q = 1;
                return;
            }
            f3155q = 0;
            if (m3263b((HashMap<String, Object>) mapFromJson)) {
                m3250a((HashMap<String, Object>) mapFromJson, false);
            }
        }
    }

    /* renamed from: u */
    private static void m3294u() {
        m3252a(C2870m.m3590a("003(hkhh]i"), C2870m.m3590a("0071fnflhkFi>hhflIe"));
    }

    /* renamed from: v */
    private static void m3295v() {
        new AbstractC3009j("PY-NBNG") { // from class: cn.fly.commons.c.7
            @Override // cn.fly.tools.utils.AbstractC3009j
            /* renamed from: a */
            public void mo3099a() throws Throwable {
                FlyLog.getInstance().m4628d("b enter:" + Process.myPid() + ", lbms: " + C2811c.f3151m, new Object[0]);
                if (!C2811c.f3151m) {
                    FlyLog.getInstance().m4628d("b lk st: " + Process.myPid(), new Object[0]);
                    C2879v.m3657a(C2879v.m3656a(C2879v.f3434f), new InterfaceC2878u() { // from class: cn.fly.commons.c.7.1
                        @Override // cn.fly.commons.InterfaceC2878u
                        /* renamed from: a */
                        public boolean mo2946a(FileLocker fileLocker) {
                            boolean unused = C2811c.f3151m = true;
                            FlyLog.getInstance().m4628d("b lk: " + Process.myPid() + ", proc st", new Object[0]);
                            C2811c.m3293t();
                            FlyLog.getInstance().m4628d("b lk: " + Process.myPid() + ", proc ed", new Object[0]);
                            return true;
                        }
                    });
                    return;
                }
                FlyLog.getInstance().m4628d("b lked already: " + Process.myPid(), new Object[0]);
                C2811c.m3293t();
            }
        }.start();
    }

    /* renamed from: w */
    private static void m3296w() {
        m3252a(C2870m.m3590a("0036hk?ee"), C2870m.m3590a("009)jefmhhXnRfnfhfhLee"), C2870m.m3590a("016-jefmhh0ne?fmfhfh-n%fehhhk;nMfhfe4e"), C2870m.m3590a("005Ujefihn5i@ff"), C2870m.m3590a("0124fngj^kQjhjjjfkmjgjkkmhjjf"));
    }

    /* renamed from: x */
    private static void m3297x() {
        Object obj = C2879v.f3437i;
        synchronized (obj) {
            C2866i.m3541a().m3554a(10);
            obj.notifyAll();
        }
    }

    /* renamed from: y */
    private static void m3298y() {
        Object obj = C2879v.f3438j;
        synchronized (obj) {
            obj.notifyAll();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: A */
    public static void m3239A() {
        if (C2802aa.m3094h() && f3152n.compareAndSet(false, true)) {
            try {
                C2904b.m3903a();
            } catch (Throwable unused) {
            }
        }
    }

    /* renamed from: b */
    public static <T> T m3256b(String str, T t9) {
        if (TextUtils.isEmpty(str)) {
            return t9;
        }
        if (f3146h != null) {
            return (T) m3264c(str, t9);
        }
        return (T) m3270d(str, t9);
    }

    /* renamed from: c */
    public static boolean m3268c() {
        return ((Integer) m3241a(C2870m.m3590a("004ePfm2gg"), 0)).intValue() == 1;
    }

    /* renamed from: i */
    public static void m3282i() {
        if (m3262b()) {
            f3158t = true;
            m3261b(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: t */
    public static void m3293t() {
        FlyLog.getInstance().m4628d("b ob st", new Object[0]);
        if (m3262b() && m3268c()) {
            final String str = (String) m3241a(C2870m.m3590a("003,ghIge"), (Object) null);
            if (TextUtils.isEmpty(str)) {
                if (f3158t || C2802aa.m3087b()) {
                    m3297x();
                }
                m3296w();
            } else if (f3158t || f3143e.compareAndSet(false, true)) {
                new AbstractC3009j("DY") { // from class: cn.fly.commons.c.5
                    @Override // cn.fly.tools.utils.AbstractC3009j
                    /* renamed from: a */
                    public void mo3099a() {
                        C2879v.m3658a(C2879v.m3656a(C2879v.f3432d), false, new InterfaceC2878u() { // from class: cn.fly.commons.c.5.1
                            @Override // cn.fly.commons.InterfaceC2878u
                            /* renamed from: a */
                            public boolean mo2946a(FileLocker fileLocker) {
                                synchronized (C2811c.f3147i) {
                                    C2811c.m3279g(str);
                                }
                                return false;
                            }
                        });
                    }
                }.start();
            }
            if (m3262b() && m3268c()) {
                final String str2 = (String) m3241a("sbr", (Object) null);
                if (TextUtils.isEmpty(str2)) {
                    m3294u();
                    m3298y();
                    return;
                } else {
                    if (!f3158t && !f3144f.compareAndSet(false, true)) {
                        return;
                    }
                    new AbstractC3009j("DS") { // from class: cn.fly.commons.c.6
                        @Override // cn.fly.tools.utils.AbstractC3009j
                        /* renamed from: a */
                        public void mo3099a() {
                            C2879v.m3658a(C2879v.m3656a(C2879v.f3433e), false, new InterfaceC2878u() { // from class: cn.fly.commons.c.6.1
                                @Override // cn.fly.commons.InterfaceC2878u
                                /* renamed from: a */
                                public boolean mo2946a(FileLocker fileLocker) {
                                    synchronized (C2811c.f3148j) {
                                        C2811c.m3281h(str2);
                                    }
                                    return false;
                                }
                            });
                        }
                    }.start();
                    return;
                }
            }
            m3298y();
            m3294u();
            return;
        }
        if (f3158t || C2802aa.m3087b()) {
            m3297x();
        }
        m3296w();
    }

    /* renamed from: z */
    private static void m3299z() {
        C3006g.m4981a().m4998a(C2870m.m3590a("004Jfm3f6fkfe"), (Integer) 1);
        C3006g.m4981a().m4998a(C2870m.m3590a("003fii"), (Integer) 1);
        C3006g.m4981a().m4998a(C2870m.m3590a("003i?fm]e"), (Integer) 1);
        C3006g.m4981a().m4998a(C2870m.m3590a("002Ghifk"), (Integer) 1);
        C3006g.m4981a().m4998a(C2870m.m3590a("002?hhhk"), (Integer) 1);
    }

    /* renamed from: d */
    public static boolean m3271d() {
        return ((Integer) m3241a(C2870m.m3590a("002gZfl"), 0)).intValue() == 1 || C2802aa.m3083a();
    }

    /* renamed from: e */
    private static CountDownLatch m3273e(HashMap<String, Object> map) {
        HashMap<String, Object> map2;
        CountDownLatch countDownLatchM4450a = C2934d.m4421a(FlySDK.getContext()).m4450a((String) ResHelper.forceCast(map.get(C2870m.m3590a("002:hkhk")), null));
        try {
            HashMap<String, Object> map3 = (HashMap) map.get(C2870m.m3590a("002h9fh"));
            String str = (String) ResHelper.forceCast((String) map.get(C2870m.m3590a("002e%fe")), C2870m.m3590a("006Ojgjgjhjhjhjh"));
            HashMap<String, Object> map4 = (HashMap) map.get(C2870m.m3590a("002$gl)l"));
            HashMap map5 = (HashMap) map.get(C2870m.m3590a("004'gl4leZfe"));
            Integer num = (Integer) map.get(C2870m.m3590a("004Tgl[hXfm[k"));
            if (map3 == null || map3.size() <= 0 || TextUtils.isEmpty(str)) {
                if (map4 == null || map4.size() <= 0 || map5 == null || map5.size() <= 0) {
                    map2 = map;
                } else {
                    map2 = map;
                    m3249a(map2, map3, map4, map5, num, countDownLatchM4450a);
                    C2868k.m3568a().m3582a(map2, map3, map4);
                }
            } else {
                map2 = map;
                m3249a(map2, map3, map4, map5, num, countDownLatchM4450a);
                C2868k.m3568a().m3582a(map2, map3, map4);
            }
            map2.put(C2870m.m3590a("010Cfe5hFfffkNeh8hefkfhZh"), Long.valueOf(System.currentTimeMillis()));
            C2806ae.m3141b().m3167c(HashonHelper.fromHashMap(map2));
            m3299z();
            return countDownLatchM4450a;
        } catch (Throwable th) {
            FlyLog.getInstance().m4629d(th);
            return countDownLatchM4450a;
        }
    }

    /* renamed from: a */
    public static void m3251a(final CountDownLatch countDownLatch) {
        m3292s();
        m3240B();
        new AbstractC3009j("PY-C") { // from class: cn.fly.commons.c.1
            @Override // cn.fly.tools.utils.AbstractC3009j
            /* renamed from: a */
            public void mo3099a() {
                C2948a.f4085b.set(Boolean.TRUE);
                FlyLog.getInstance().m4628d("g lk st: " + Process.myPid(), new Object[0]);
                boolean zM3657a = C2879v.m3657a(C2879v.m3656a(C2879v.f3435g), new InterfaceC2878u() { // from class: cn.fly.commons.c.1.1
                    @Override // cn.fly.commons.InterfaceC2878u
                    /* renamed from: a */
                    public boolean mo2946a(FileLocker fileLocker) {
                        FlyLog.getInstance().m4628d("g lk pd: " + Process.myPid() + ", proc st", new Object[0]);
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        C2806ae.m3143w();
                        C2811c.m3267c(countDownLatch);
                        FlyLog.getInstance().m4628d("g lk pd: " + Process.myPid() + ", proc ed, dur: " + (System.currentTimeMillis() - jCurrentTimeMillis) + ", release: y", new Object[0]);
                        return false;
                    }
                });
                FlyLog.getInstance().m4628d("g lk res: " + zM3657a + Process.myPid(), new Object[0]);
                C2948a.f4085b.set(Boolean.FALSE);
            }
        }.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public static void m3267c(CountDownLatch countDownLatch) {
        if (m3262b()) {
            m3246a(new b() { // from class: cn.fly.commons.c.3
                @Override // cn.fly.commons.C2811c.b
                /* renamed from: a */
                public void mo3124a() {
                    new a().m3303a();
                }
            }, true);
            if (f3155q == 1) {
                FlyLog.getInstance().m4628d("g ch: n", new Object[0]);
                m3261b(false);
                return;
            }
            FlyLog.getInstance().m4628d("g ch: y", new Object[0]);
            boolean z9 = System.currentTimeMillis() - C2806ae.m3141b().m3159b(C2806ae.f3111m, 0L) < 2000;
            FlyLog.getInstance().m4628d("g ch fre: " + z9, new Object[0]);
            if (z9) {
                if (countDownLatch != null) {
                    try {
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        FlyLog.getInstance().m4628d("g dhs_w cdl: " + countDownLatch, new Object[0]);
                        countDownLatch.await(3500L, TimeUnit.MILLISECONDS);
                        FlyLog.getInstance().m4628d("g dhs_w end, dur: " + (System.currentTimeMillis() - jCurrentTimeMillis), new Object[0]);
                    } catch (Throwable th) {
                        FlyLog.getInstance().m4629d(th);
                    }
                }
                m3295v();
                return;
            }
            m3261b(true);
        }
    }

    /* renamed from: d */
    private static boolean m3272d(HashMap<String, Object> map) {
        if (map != null) {
            long jLongValue = ((Long) ResHelper.forceCast(map.get(C2870m.m3590a("010Pfe*hAfffk!ehChefkfhJh")), 0L)).longValue();
            long jIntValue = ((Integer) ResHelper.forceCast(map.get(C2870m.m3590a("004Qflgl2e!gh")), 86400)).intValue() * 1000;
            if (jLongValue != 0) {
                if (jIntValue > 0) {
                    return System.currentTimeMillis() - jLongValue >= jIntValue;
                }
                if (jIntValue == 0) {
                    return System.currentTimeMillis() - jLongValue >= 86400000;
                }
                return true ^ C2875r.m3634a(System.currentTimeMillis(), jLongValue);
            }
        }
        return false;
    }

    /* renamed from: b */
    private static boolean m3263b(HashMap<String, Object> map) {
        return map == null || ((Integer) ResHelper.forceCast(map.get(C2870m.m3590a("002k:fm")), 0)).intValue() == 0;
    }

    /* renamed from: b */
    public static boolean m3262b() {
        return ((Integer) m3241a(C2870m.m3590a("002k6fm"), 0)).intValue() == 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: h */
    public static void m3281h(String str) {
        String strM3637b;
        File file;
        File file2 = null;
        try {
            strM3637b = C2875r.m3637b(str);
            file = new File(FlySDK.getContext().getFilesDir(), C2870m.m3590a("003FhkhhYi"));
        } catch (Throwable th) {
            th = th;
        }
        try {
            File file3 = new File(FlySDK.getContext().getFilesDir(), C2870m.m3590a("007Wfnflhk=iThhflZe"));
            if (!C2868k.m3568a().m3585b()) {
                ResHelper.deleteFileAndFolder(file);
                ResHelper.deleteFileAndFolder(file3);
            } else if (TextUtils.isEmpty(strM3637b)) {
                ResHelper.deleteFileAndFolder(file);
            } else if (m3271d()) {
                HashMap<String, Object> mapM3620e = C2874q.m3620e();
                mapM3620e.put(C2870m.m3590a("007<ff.h6flhkfkfm*g"), String.valueOf(C2831a.m3349a()));
                ArrayList arrayList = (ArrayList) ((HashMap) new NetCommunicator(1024, "9e87e8d4b8f52f2916d0fb4342aa6b54a81a05666d0bdb23cc5ebf3a07440bc3976adff1ce11c64ddcdbfc017920648217196d51e3165e780e58b5460c525ee9", "13bda4b87eb42ab9e64e6b4f3d17cf8005a4ae94af37bc9fd76ebd91a828f017c81bd63cbe2924e361e20003b9e5f47cdac1f5fba5fca05730a32c5c65869590287207e79a604a2aac429e55f0d35c211367bd226dd5e57df7810f036071854aa1061a0f34b418b9178895a531107c652a428cfa6ecfa65333580ae7e0edf0e1").requestWithoutEncode(false, NetCommunicator.getCommonDefaultHeaders(), mapM3620e, strM3637b, true)).get(C2870m.m3590a("004iMfkhkFk"));
                if (arrayList != null && !arrayList.isEmpty()) {
                    synchronized (C2879v.f3438j) {
                        f3148j.clear();
                        f3148j.put(C2870m.m3590a("002ik"), arrayList);
                    }
                }
                ResHelper.deleteFileAndFolder(file);
                ResHelper.deleteFileAndFolder(file3);
            }
        } catch (Throwable th2) {
            th = th2;
            file2 = file;
            try {
                C2865h.m3527a().m3540a(9, -1, th, "-1");
                ResHelper.deleteFileAndFolder(file2);
            } finally {
                m3298y();
            }
        }
    }

    /* renamed from: a */
    public static boolean m3253a() {
        return f3142d.get();
    }

    /* renamed from: a */
    public static <T> T m3241a(String str, T t9) {
        if (TextUtils.isEmpty(str) || f3146h == null || !CSCenter.getInstance().isConfigEnable()) {
            return t9;
        }
        if (m3272d(f3146h)) {
            f3146h.clear();
            f3146h = new HashMap<>();
            m3261b(true);
        }
        return (T) ResHelper.forceCast(f3146h.get(str), t9);
    }

    /* renamed from: b */
    private static void m3261b(boolean z9) {
        if (f3145g.compareAndSet(false, true)) {
            String str = String.format(C2870m.m3590a("005!gfiejmlmhk"), z9 ? ExifInterface.GPS_MEASUREMENT_IN_PROGRESS : ExifInterface.LATITUDE_SOUTH);
            if (z9) {
                C2804ac.f3080a.execute(m3276f(str));
            } else {
                m3276f(str).run();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static void m3258b(final AbstractC3003d<HashMap<String, Object>> abstractC3003d) {
        C2948a.f4085b.set(Boolean.TRUE);
        C2963DH.requester(FlySDK.getContext()).getDetailNetworkTypeForStatic().getODH().request(new C2963DH.DHResponder() { // from class: cn.fly.commons.c.9
            @Override // cn.fly.tools.utils.C2963DH.DHResponder
            public void onResponse(C2963DH.DHResponse dHResponse) {
                C2948a.f4085b.set(Boolean.TRUE);
                try {
                    HashMap mapM3257b = C2811c.m3257b(dHResponse);
                    while (C2811c.f3154p.get() > 0 && (mapM3257b == null || mapM3257b.isEmpty())) {
                        try {
                            Thread.sleep(30000L);
                        } catch (Throwable th) {
                            FlyLog.getInstance().m4629d(th);
                        }
                        mapM3257b = C2811c.m3257b(dHResponse);
                        if (mapM3257b == null || mapM3257b.isEmpty()) {
                            C2811c.f3154p.getAndDecrement();
                        }
                    }
                    abstractC3003d.mo3001a(mapM3257b);
                } catch (Throwable th2) {
                    FlyLog.getInstance().m4629d(th2);
                    abstractC3003d.mo3001a(null);
                }
            }
        });
    }

    /* renamed from: a */
    private static <T> T m3243a(HashMap<String, Object> map, String str, T t9) {
        return (map == null || TextUtils.isEmpty(str) || m3272d(map) || !m3263b(map)) ? t9 : (T) ResHelper.forceCast(map.get(str), t9);
    }

    /* renamed from: cn.fly.commons.c$b */
    public static abstract class b {
        /* renamed from: a */
        public void mo3124a() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static HashMap<String, Object> m3257b(C2963DH.DHResponse dHResponse) {
        try {
            String packageName = C2963DH.SyncMtd.getPackageName();
            String strM3613a = C2874q.m3613a();
            HashMap<String, String> map = new HashMap<>();
            map.put(C2870m.m3590a("003DgjYh ge"), strM3613a);
            map.put(C2870m.m3590a("013Ggmhk<h(fljmggfe+hgkZfkIk6ge"), C2805ad.m3136h());
            map.put(C2870m.m3590a("0046fhfmfkfe"), dHResponse.getODH());
            HashMap<String, Object> mapM3615a = C2874q.m3615a(dHResponse.getDetailNetworkTypeForStatic());
            mapM3615a.put(C2870m.m3590a("002k8hk"), String.valueOf(System.currentTimeMillis()));
            int i9 = 1;
            mapM3615a.put("nbs", 1);
            int privacyGrantedStatus = FlySDK.getPrivacyGrantedStatus();
            if (privacyGrantedStatus != -1) {
                mapM3615a.put(C2870m.m3590a("009Vfkhkhfglfl8hh@in(l"), String.valueOf(privacyGrantedStatus == 1));
            }
            String strM3590a = C2870m.m3590a("0029ffjj");
            if (!FlySDK.checkV6()) {
                i9 = -1;
            }
            mapM3615a.put(strM3590a, String.valueOf(i9));
            mapM3615a.put("ait", Long.valueOf(C2883z.m3695a().m3705d()));
            if (C2805ad.m3132d() == 2) {
                FlyLog.getInstance().m4628d("g*f chk PU5H: Nw, psrd", new Object[0]);
                String strM3193v = C2806ae.m3141b().m3193v();
                if (!TextUtils.isEmpty(strM3193v)) {
                    mapM3615a.put("psid", strM3193v);
                }
            } else {
                FlyLog.getInstance().m4628d("g*f chk PU5H: No/Od, psid", new Object[0]);
                String strM3523b = C2863f.m3523b();
                if (!TextUtils.isEmpty(strM3523b)) {
                    mapM3615a.put("psid", strM3523b + packageName);
                }
            }
            String strHttpGet = new NetworkHelper().httpGet(C2867j.m3556a().m3564a("gcfg") + "/v6/gcf", mapM3615a, map);
            HashMap mapFromJson = HashonHelper.fromJson(strHttpGet);
            if (mapFromJson.isEmpty()) {
                return null;
            }
            if ("200".equals(String.valueOf(mapFromJson.get(C2870m.m3590a("006_hk kfk2fihk"))))) {
                f3140b = ((Long) mapFromJson.get(C2870m.m3590a("009k2fkfh@hDhk kf%fh0l"))).longValue();
                f3141c = SystemClock.elapsedRealtime();
                byte[] bArrRawMD5 = Data.rawMD5((strM3613a + ":" + packageName + ":" + f3140b).getBytes("utf-8"));
                String str = (String) ResHelper.forceCast(mapFromJson.get(C2870m.m3590a("0021hk1e")));
                if (str != null) {
                    String str2 = new String(Data.AES128Decode(bArrRawMD5, Base64.decode(str, 2)), "utf-8");
                    FlyLog.getInstance().m4628d("sw: " + str2, new Object[0]);
                    HashMap<String, Object> mapFromJson2 = HashonHelper.fromJson(str2);
                    if (!mapFromJson2.isEmpty()) {
                        mapFromJson2.put(C2870m.m3590a("010]fe!h2fffk=ehRhefkfhUh"), Long.valueOf(System.currentTimeMillis()));
                        C2806ae.m3141b().m3170d(HashonHelper.fromHashMap(mapFromJson2));
                        return mapFromJson2;
                    }
                    throw new Throwable("RS is illegal: " + strHttpGet);
                }
                throw new Throwable("RS is illegal: " + strHttpGet);
            }
            throw new Throwable("RS is illegal: " + strHttpGet);
        } catch (Throwable th) {
            FlyLog.getInstance().m4645w(th);
            return null;
        }
    }

    /* renamed from: a */
    public static <T> T m3242a(String str, T t9, long j9) {
        try {
            if (f3146h == null || f3146h.isEmpty()) {
                if (f3149k.getCount() > 0) {
                    if (j9 > 0) {
                        f3149k.await(j9, TimeUnit.MILLISECONDS);
                    } else {
                        f3149k.await();
                    }
                }
            }
            if (!m3275e(str) && f3150l.getCount() > 0) {
                if (j9 > 0) {
                    f3150l.await(j9, TimeUnit.MILLISECONDS);
                } else {
                    f3150l.await();
                }
            }
        } catch (Throwable th) {
            FlyLog.getInstance().m4629d(th);
        }
        return (T) m3241a(str, t9);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public static void m3266c(HashMap<String, Object> map) {
        if (map == null) {
            HashMap<String, Object> mapFromJson = HashonHelper.fromJson(C2806ae.m3141b().m3172e());
            if (!m3272d(mapFromJson)) {
                map = mapFromJson;
            }
            C2806ae.m3141b().m3175f();
        }
        if (map != null && !map.isEmpty()) {
            m3273e(map);
            FlyLog.getInstance().m4628d("sw fin: " + HashonHelper.fromHashMap(map), new Object[0]);
        }
        m3250a(map, true);
        C2948a.f4085b.set(Boolean.FALSE);
    }

    /* renamed from: a */
    public static boolean m3254a(String str) {
        return !TextUtils.isEmpty(str) && m3262b() && m3268c() && ((Integer) m3241a(str, 0)).intValue() != 0;
    }

    /* renamed from: a */
    private static void m3250a(HashMap<String, Object> map, boolean z9) {
        f3146h = new HashMap<>();
        if (map != null) {
            f3146h.putAll(map);
            C2930b.m4190a();
            if (z9) {
                f3142d.set(true);
                ConcurrentHashMap<b, Boolean> concurrentHashMap = f3157s;
                if (concurrentHashMap != null && !concurrentHashMap.isEmpty()) {
                    for (Map.Entry<b, Boolean> entry : f3157s.entrySet()) {
                        final b key = entry.getKey();
                        if (entry.getValue().booleanValue()) {
                            try {
                                key.mo3124a();
                            } catch (Throwable th) {
                                FlyLog.getInstance().m4629d(th);
                            }
                        } else {
                            C2804ac.f3080a.execute(new AbstractRunnableC3008i() { // from class: cn.fly.commons.c.4
                                @Override // cn.fly.tools.utils.AbstractRunnableC3008i
                                /* renamed from: a */
                                public void mo2871a() throws Throwable {
                                    key.mo3124a();
                                }
                            });
                        }
                    }
                }
                FlyLog.getInstance().m4628d("olCfLd done", new Object[0]);
            }
        }
        try {
            if (z9) {
                f3149k.countDown();
                f3150l.countDown();
            } else {
                f3149k.countDown();
            }
        } catch (Throwable unused) {
        }
    }

    /* renamed from: a */
    private static void m3249a(HashMap<String, Object> map, HashMap<String, Object> map2, HashMap<String, Object> map3, HashMap<String, Object> map4, Integer num, CountDownLatch countDownLatch) {
        if (num != null && num.intValue() == 2) {
            C2948a.f4085b.set(Boolean.FALSE);
            try {
                countDownLatch.await(3500L, TimeUnit.MILLISECONDS);
                FlyLog.getInstance().m4628d("dhs wt geot.2 ovr", new Object[0]);
            } catch (Throwable th) {
                FlyLog.getInstance().m4629d(th);
            }
        }
        boolean zM3584a = C2868k.m3568a().m3584a(true);
        C2868k.m3568a().m3586c().put(C2870m.m3590a("006hZfhfjfl<hVhk"), Boolean.valueOf(zM3584a));
        if (map2 != null && map2.size() > 0 && !zM3584a) {
            FlyLog.getInstance().m4628d("dhs em dg", new Object[0]);
            map.putAll(map2);
        } else if (map3 != null && map3.size() > 0 && !C2868k.m3568a().m3583a(map4)) {
            FlyLog.getInstance().m4628d("dhs gpe dg", new Object[0]);
            map.putAll(map3);
        }
        map.remove(C2870m.m3590a("0028glGl"));
        map.remove(C2870m.m3590a("002h;fh"));
    }

    /* renamed from: a */
    private static void m3252a(String... strArr) {
        File filesDir = FlySDK.getContext().getFilesDir();
        for (String str : strArr) {
            try {
                C2875r.m3631a(new File(filesDir, str));
            } catch (Throwable th) {
                FlyLog.getInstance().m4629d(th);
            }
        }
    }

    /* renamed from: a */
    public static void m3246a(b bVar, boolean... zArr) {
        if (bVar != null) {
            synchronized (f3157s) {
                boolean z9 = false;
                if (zArr != null) {
                    try {
                        if (zArr.length > 0 && zArr[0]) {
                            z9 = true;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                f3157s.put(bVar, Boolean.valueOf(z9));
            }
        }
    }

    /* renamed from: a */
    public static void m3245a(b bVar) {
        if (bVar != null) {
            synchronized (f3157s) {
                f3157s.remove(bVar);
            }
        }
    }
}
