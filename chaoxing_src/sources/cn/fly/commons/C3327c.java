package cn.fly.commons;

import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Base64;
import androidx.exifinterface.media.ExifInterface;
import cn.fly.FlySDK;
import cn.fly.commons.p076a.C3313l;
import cn.fly.commons.p076a.RunnableC3305d;
import cn.fly.commons.p077b.C3325a;
import cn.fly.commons.p079cc.C3347a;
import cn.fly.mgs.p084a.C3420b;
import cn.fly.tools.C3446b;
import cn.fly.tools.FlyLog;
import cn.fly.tools.network.NetCommunicator;
import cn.fly.tools.network.NetworkHelper;
import cn.fly.tools.p086b.C3449c;
import cn.fly.tools.p086b.C3450d;
import cn.fly.tools.p087c.C3464a;
import cn.fly.tools.utils.AbstractC3519d;
import cn.fly.tools.utils.AbstractC3525j;
import cn.fly.tools.utils.AbstractRunnableC3524i;
import cn.fly.tools.utils.C3479DH;
import cn.fly.tools.utils.C3522g;
import cn.fly.tools.utils.C3523h;
import cn.fly.tools.utils.Data;
import cn.fly.tools.utils.FileLocker;
import cn.fly.tools.utils.HashonHelper;
import cn.fly.tools.utils.ResHelper;
import cn.fly.tools.xcrash.ICrashCallback;
import cn.fly.tools.xcrash.TombstoneManager;
import cn.fly.tools.xcrash.TombstoneParser;
import cn.fly.tools.xcrash.XCrash;
import com.chaoxing.ocr.p261ui.camera.C23470c;
import com.meizu.cloud.pushsdk.notification.model.AdvanceSetting;
import com.meizu.cloud.pushsdk.platform.message.BasicPushStatus;
import com.networkbench.agent.impl.NBSSpanMetricUnit;
import com.xiaomi.mipush.sdk.Constants;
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
public class C3327c {

    /* renamed from: c */
    public static long f4848c;

    /* renamed from: e */
    private static AtomicBoolean f4850e = new AtomicBoolean(false);

    /* renamed from: f */
    private static AtomicBoolean f4851f = new AtomicBoolean(false);

    /* renamed from: g */
    private static AtomicBoolean f4852g = new AtomicBoolean(false);

    /* renamed from: h */
    private static volatile HashMap<String, Object> f4853h = null;

    /* renamed from: i */
    private static ConcurrentHashMap<String, Object> f4854i = new ConcurrentHashMap<>();

    /* renamed from: j */
    private static ConcurrentHashMap<String, Object> f4855j = new ConcurrentHashMap<>();

    /* renamed from: k */
    private static CountDownLatch f4856k = new CountDownLatch(1);

    /* renamed from: l */
    private static CountDownLatch f4857l = new CountDownLatch(1);

    /* renamed from: a */
    public static volatile boolean f4846a = false;

    /* renamed from: m */
    private static volatile boolean f4858m = false;

    /* renamed from: n */
    private static final AtomicBoolean f4859n = new AtomicBoolean(false);

    /* renamed from: o */
    private static volatile boolean f4860o = false;

    /* renamed from: p */
    private static AtomicInteger f4861p = new AtomicInteger(2);

    /* renamed from: q */
    private static volatile int f4862q = -1;

    /* renamed from: r */
    private static AtomicBoolean f4863r = new AtomicBoolean(false);

    /* renamed from: b */
    public static long f4847b = 0;

    /* renamed from: d */
    public static AtomicBoolean f4849d = new AtomicBoolean(false);

    /* renamed from: s */
    private static ConcurrentHashMap<b, Boolean> f4864s = new ConcurrentHashMap<>();

    /* renamed from: t */
    private static volatile boolean f4865t = false;

    /* renamed from: cn.fly.commons.c$a */
    public static class a {

        /* renamed from: a */
        private static volatile AtomicBoolean f4879a = new AtomicBoolean(false);

        private a() {
        }

        /* renamed from: a */
        public void m6594a() {
            if (((Integer) C3327c.m6532a("dm", 1)).intValue() != 1) {
                C3383j.m6847a().m6857b();
            } else if (f4879a.compareAndSet(false, true)) {
                C3383j.m6847a().m6858c();
            }
            if (!C3327c.f4860o) {
                C3327c.m6530A();
            }
            CountDownLatch countDownLatchM7744d = C3450d.m7712a(FlySDK.getContext()).m7744d();
            if (countDownLatchM7744d == null) {
                countDownLatchM7744d = C3450d.m7712a(FlySDK.getContext()).m7740a();
            }
            try {
                long jCurrentTimeMillis = System.currentTimeMillis();
                FlyLog.getInstance().m7919d("ge dhs_w cdl: " + countDownLatchM7744d, new Object[0]);
                countDownLatchM7744d.await(3500L, TimeUnit.MILLISECONDS);
                FlyLog.getInstance().m7919d("ge dhs_w end, dur: " + (System.currentTimeMillis() - jCurrentTimeMillis), new Object[0]);
            } catch (Throwable th2) {
                FlyLog.getInstance().m7920d(th2);
            }
            m6592c();
        }

        /* renamed from: c */
        private static void m6592c() {
            new AbstractC3525j("PY-CB") { // from class: cn.fly.commons.c.a.1
                @Override // cn.fly.tools.utils.AbstractC3525j
                /* renamed from: a */
                public void mo6390a() throws Throwable {
                    FlyLog.getInstance().m7919d("b enter:" + Process.myPid() + ", lbms: " + C3327c.f4858m, new Object[0]);
                    if (!C3327c.f4858m) {
                        FlyLog.getInstance().m7919d("b lk st: " + Process.myPid(), new Object[0]);
                        C3395v.m6948a(C3395v.m6947a(C3395v.f5141f), new InterfaceC3394u() { // from class: cn.fly.commons.c.a.1.1
                            @Override // cn.fly.commons.InterfaceC3394u
                            /* renamed from: a */
                            public boolean mo6237a(FileLocker fileLocker) {
                                boolean unused = C3327c.f4858m = true;
                                FlyLog.getInstance().m7919d("b lk: " + Process.myPid() + ", proc st", new Object[0]);
                                a.m6593d();
                                C3327c.m6584t();
                                FlyLog.getInstance().m7919d("b lk: " + Process.myPid() + ", proc ed", new Object[0]);
                                return true;
                            }
                        });
                        return;
                    }
                    FlyLog.getInstance().m7919d("b lked already: " + Process.myPid(), new Object[0]);
                    a.m6593d();
                    C3327c.m6584t();
                }
            }.start();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: d */
        public static void m6593d() {
            C3396w.m6952a().m6961b();
            if (C3327c.m6559c()) {
                FlyLog.getInstance().m7919d("b db st", new Object[0]);
                C3379f.m6811a((FlyProduct) null);
                RunnableC3305d.m6293a().m6297b();
                new C3325a(FlySDK.getContext()).m6528a();
            }
        }
    }

    /* renamed from: e */
    public static boolean m6565e() {
        return m6562d();
    }

    /* renamed from: f */
    public static ConcurrentHashMap<String, Object> m6568f() {
        return f4854i;
    }

    /* renamed from: g */
    public static ConcurrentHashMap<String, Object> m6569g() {
        return f4855j;
    }

    /* renamed from: h */
    public static ArrayList<String> m6571h() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(C3386m.m6881a("0045gngngghn"));
        arrayList.add(C3386m.m6881a("005Bhlgngngghn"));
        arrayList.add(C3386m.m6881a("005ihWff8hi"));
        arrayList.add(C3386m.m6881a("0091ghfl'hXfgfiThgeXge"));
        arrayList.add(C3386m.m6881a("010CfjfjfjSeNfiflgffmTgg"));
        return (ArrayList) m6532a(C3386m.m6881a("004=hifkhkVe"), arrayList);
    }

    /* renamed from: j */
    public static void m6574j() {
        f4860o = true;
    }

    /* renamed from: B */
    private static void m6531B() {
        if (f4863r.compareAndSet(false, true)) {
            try {
                int iIntValue = ((Integer) m6532a("xerr", 1)).intValue();
                FlyLog.getInstance().m7919d("[NCRASH] meta " + C3397x.f5183k + " nsw " + iIntValue, new Object[0]);
                if (C3397x.f5183k && iIntValue == 1) {
                    String str = FlySDK.getContext().getFilesDir() + C3386m.m6881a("001n") + "fvv/fly_tombstones";
                    ResHelper.checkAndCreateDir(str);
                    String strMo7485D = C3449c.m7704a(FlySDK.getContext()).m7709d().mo7485D();
                    if (TextUtils.isEmpty(strMo7485D) || !strMo7485D.contains("arm64-v8a")) {
                        return;
                    }
                    int iInit = XCrash.init(FlySDK.getContext(), new XCrash.InitParameters().setAppVersion(FlySDK.SDK_VERSION_NAME).setJavaRethrow(true).setJavaLogCountMax(10).setJavaDumpAllThreadsCountMax(4).setNativeRethrow(true).setNativeLogCountMax(1).setNativeDumpAllThreadsCountMax(10).setNativeCallback(new ICrashCallback() { // from class: cn.fly.commons.c.2
                        @Override // cn.fly.tools.xcrash.ICrashCallback
                        public void onCrash(String str2, String str3) throws Exception {
                            FlyLog.getInstance().m7919d("[ncrash] onCra " + str2 + " emergency " + str3, new Object[0]);
                            String strFromHashMap = HashonHelper.fromHashMap(new HashMap(TombstoneParser.parse(str2, str3)));
                            C3523h.m8320a(FlySDK.getContext()).m8323a("ncat", System.currentTimeMillis());
                            C3523h.m8320a(FlySDK.getContext()).m8325a();
                            FlyLog.getInstance().crash(4, strFromHashMap);
                            TombstoneManager.deleteTombstone(str2);
                        }
                    }).setJavaLogcatEventsLines(1).setJavaLogcatSystemLines(1).setJavaLogcatMainLines(5).setLogDir(str).setNativeDumpFds(false).setPlaceholderCountMax(1).setPlaceholderSizeKb(128).setLogFileMaintainDelayMs(1000));
                    FlyLog.getInstance().m7919d("[ncrash] init " + iInit, new Object[0]);
                }
            } catch (Throwable th2) {
                FlyLog.getInstance().m7919d("[NCRASH] init error " + th2, new Object[0]);
            }
        }
    }

    /* renamed from: c */
    public static <T> T m6555c(String str, T t11) {
        return (T) m6534a(f4853h, str, t11);
    }

    /* renamed from: d */
    public static <T> T m6561d(String str, T t11) {
        return (T) m6534a((HashMap<String, Object>) HashonHelper.fromJson(C3322ae.m6432b().m6460d()), str, t11);
    }

    /* renamed from: e */
    private static boolean m6566e(String str) {
        List list = (List) m6532a(C3386m.m6881a("002ei"), (Object) null);
        return (list == null || list.size() == 0 || !list.contains(str)) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public static AbstractRunnableC3524i m6567f(final String str) {
        return new AbstractRunnableC3524i() { // from class: cn.fly.commons.c.8
            @Override // cn.fly.tools.utils.AbstractRunnableC3524i
            /* renamed from: a */
            public void mo6162a() {
                C3464a.f5792b.set(Boolean.TRUE);
                if (!TextUtils.isEmpty("M-")) {
                    Thread.currentThread().setName("M-" + str);
                }
                C3327c.m6549b(new AbstractC3519d<HashMap<String, Object>>() { // from class: cn.fly.commons.c.8.1
                    @Override // cn.fly.tools.utils.AbstractC3519d
                    /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
                    public void mo6292a(HashMap<String, Object> map) {
                        try {
                            C3327c.m6557c(map);
                            if (map == null) {
                                C3313l.m6340a().m6353c(300000L, C3327c.m6567f(str));
                            }
                        } finally {
                            C3327c.f4852g.set(false);
                        }
                    }
                });
                C3464a.f5792b.set(Boolean.FALSE);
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
    public static void m6570g(String str) {
        String strM6928b;
        File file;
        ?? fileOutputStream;
        File file2 = null;
        try {
            C3382i.m6832a().m6845a(0);
            strM6928b = C3391r.m6928b(str);
            file = new File(FlySDK.getContext().getFilesDir(), C3386m.m6881a("0033hkVee"));
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            if (!C3384k.m6859a().m6876b()) {
                C3382i.m6832a().m6845a(18);
                m6587w();
                return;
            }
            if (TextUtils.isEmpty(strM6928b)) {
                C3382i.m6832a().m6845a(1);
                return;
            }
            try {
                if (m6562d()) {
                    C3382i.m6832a().m6845a(2);
                    HashMap map = (HashMap) new NetCommunicator(1024, "9e87e8d4b8f52f2916d0fb4342aa6b54a81a05666d0bdb23cc5ebf3a07440bc3976adff1ce11c64ddcdbfc017920648217196d51e3165e780e58b5460c525ee9", "13bda4b87eb42ab9e64e6b4f3d17cf8005a4ae94af37bc9fd76ebd91a828f017c81bd63cbe2924e361e20003b9e5f47cdac1f5fba5fca05730a32c5c65869590287207e79a604a2aac429e55f0d35c211367bd226dd5e57df7810f036071854aa1061a0f34b418b9178895a531107c652a428cfa6ecfa65333580ae7e0edf0e1").requestSynchronized(C3390q.m6911e(), strM6928b, false);
                    C3382i.m6832a().m6845a(3);
                    String str2 = (String) map.get(C3386m.m6881a("002ZghGi"));
                    String str3 = (String) map.get(NBSSpanMetricUnit.Minute);
                    Boolean bool = (Boolean) map.get(C3386m.m6881a("002fQhk"));
                    boolean zBooleanValue = bool != null ? bool.booleanValue() : false;
                    String str4 = (String) map.get(C3386m.m6881a("002f-gj"));
                    String str5 = (String) map.get(AdvanceSetting.CLEAR_NOTIFICATION);
                    String str6 = (String) map.get("fn");
                    if (TextUtils.isEmpty(str3) || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str4)) {
                        C3382i.m6832a().m6845a(4);
                        ResHelper.deleteFileAndFolder(file);
                    } else {
                        synchronized (C3395v.f5144i) {
                            try {
                                f4854i.clear();
                                f4854i.put("h", str3);
                                f4854i.put("k", str4);
                                f4854i.put(AdvanceSetting.CLEAR_NOTIFICATION, str5);
                                f4854i.put("fn", str6);
                                String strCheckHttpRequestUrl = NetCommunicator.checkHttpRequestUrl(str2);
                                if (zBooleanValue) {
                                    C3382i.m6832a().m6845a(5);
                                    File file3 = new File(file, C3386m.m6881a("008e.fm?g3ghfnhk ee"));
                                    if (!file3.exists() || !str3.equals(Data.MD5(file3))) {
                                        C3382i.m6832a().m6845a(6);
                                        ResHelper.deleteFileAndFolder(file);
                                        file.mkdirs();
                                        try {
                                            fileOutputStream = new FileOutputStream(file3);
                                        } catch (Throwable th3) {
                                            th = th3;
                                        }
                                        try {
                                            new NetworkHelper().download(strCheckHttpRequestUrl, fileOutputStream, null);
                                            C3382i.m6832a().m6845a(7);
                                            C3391r.m6924a((Closeable[]) new Closeable[]{fileOutputStream});
                                        } catch (Throwable th4) {
                                            th = th4;
                                            file2 = fileOutputStream;
                                            C3391r.m6924a((Closeable[]) new Closeable[]{file2});
                                            throw th;
                                        }
                                    }
                                } else {
                                    C3382i.m6832a().m6845a(8);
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
                                            C3382i.m6832a().m6845a(9);
                                            C3391r.m6924a((Closeable[]) new Closeable[]{r72});
                                            f4854i.put("b", bArr[0]);
                                            f4854i.put("s", Integer.valueOf(iArr[0]));
                                        } catch (Throwable th5) {
                                            th = th5;
                                            file2 = r72;
                                            C3391r.m6924a((Closeable[]) new Closeable[]{file2});
                                            throw th;
                                        }
                                    } catch (Throwable th6) {
                                        th = th6;
                                    }
                                }
                            } finally {
                            }
                        }
                    }
                }
            } finally {
                m6588x();
            }
        } catch (Throwable th7) {
            th = th7;
            file2 = file;
            ResHelper.deleteFileAndFolder(file2);
            C3382i.m6832a().m6846a(2, th);
        }
    }

    /* renamed from: s */
    private static void m6583s() {
        if (f4862q == -1) {
            HashMap mapFromJson = HashonHelper.fromJson(C3322ae.m6432b().m6460d());
            if (m6563d((HashMap<String, Object>) mapFromJson)) {
                C3322ae.m6432b().m6466f();
                mapFromJson = null;
            }
            if (mapFromJson == null || mapFromJson.isEmpty()) {
                f4862q = 1;
                return;
            }
            f4862q = 0;
            if (m6554b((HashMap<String, Object>) mapFromJson)) {
                m6541a((HashMap<String, Object>) mapFromJson, false);
            }
        }
    }

    /* renamed from: u */
    private static void m6585u() {
        m6543a(C3386m.m6881a("003(hkhh]i"), C3386m.m6881a("0071fnflhkFi>hhflIe"));
    }

    /* renamed from: v */
    private static void m6586v() {
        new AbstractC3525j("PY-NBNG") { // from class: cn.fly.commons.c.7
            @Override // cn.fly.tools.utils.AbstractC3525j
            /* renamed from: a */
            public void mo6390a() throws Throwable {
                FlyLog.getInstance().m7919d("b enter:" + Process.myPid() + ", lbms: " + C3327c.f4858m, new Object[0]);
                if (!C3327c.f4858m) {
                    FlyLog.getInstance().m7919d("b lk st: " + Process.myPid(), new Object[0]);
                    C3395v.m6948a(C3395v.m6947a(C3395v.f5141f), new InterfaceC3394u() { // from class: cn.fly.commons.c.7.1
                        @Override // cn.fly.commons.InterfaceC3394u
                        /* renamed from: a */
                        public boolean mo6237a(FileLocker fileLocker) {
                            boolean unused = C3327c.f4858m = true;
                            FlyLog.getInstance().m7919d("b lk: " + Process.myPid() + ", proc st", new Object[0]);
                            C3327c.m6584t();
                            FlyLog.getInstance().m7919d("b lk: " + Process.myPid() + ", proc ed", new Object[0]);
                            return true;
                        }
                    });
                    return;
                }
                FlyLog.getInstance().m7919d("b lked already: " + Process.myPid(), new Object[0]);
                C3327c.m6584t();
            }
        }.start();
    }

    /* renamed from: w */
    private static void m6587w() {
        m6543a(C3386m.m6881a("0036hk?ee"), C3386m.m6881a("009)jefmhhXnRfnfhfhLee"), C3386m.m6881a("016-jefmhh0ne?fmfhfh-n%fehhhk;nMfhfe4e"), C3386m.m6881a("005Ujefihn5i@ff"), C3386m.m6881a("0124fngj^kQjhjjjfkmjgjkkmhjjf"));
    }

    /* renamed from: x */
    private static void m6588x() {
        Object obj = C3395v.f5144i;
        synchronized (obj) {
            C3382i.m6832a().m6845a(10);
            obj.notifyAll();
        }
    }

    /* renamed from: y */
    private static void m6589y() {
        Object obj = C3395v.f5145j;
        synchronized (obj) {
            obj.notifyAll();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: A */
    public static void m6530A() {
        if (C3318aa.m6385h() && f4859n.compareAndSet(false, true)) {
            try {
                C3420b.m7194a();
            } catch (Throwable unused) {
            }
        }
    }

    /* renamed from: b */
    public static <T> T m6547b(String str, T t11) {
        if (TextUtils.isEmpty(str)) {
            return t11;
        }
        if (f4853h != null) {
            return (T) m6555c(str, t11);
        }
        return (T) m6561d(str, t11);
    }

    /* renamed from: c */
    public static boolean m6559c() {
        return ((Integer) m6532a(C3386m.m6881a("004ePfm2gg"), 0)).intValue() == 1;
    }

    /* renamed from: i */
    public static void m6573i() {
        if (m6553b()) {
            f4865t = true;
            m6552b(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: t */
    public static void m6584t() {
        FlyLog.getInstance().m7919d("b ob st", new Object[0]);
        if (m6553b() && m6559c()) {
            final String str = (String) m6532a(C3386m.m6881a("003,ghIge"), (Object) null);
            if (TextUtils.isEmpty(str)) {
                if (f4865t || C3318aa.m6378b()) {
                    m6588x();
                }
                m6587w();
            } else if (f4865t || f4850e.compareAndSet(false, true)) {
                new AbstractC3525j("DY") { // from class: cn.fly.commons.c.5
                    @Override // cn.fly.tools.utils.AbstractC3525j
                    /* renamed from: a */
                    public void mo6390a() {
                        C3395v.m6949a(C3395v.m6947a(C3395v.f5139d), false, new InterfaceC3394u() { // from class: cn.fly.commons.c.5.1
                            @Override // cn.fly.commons.InterfaceC3394u
                            /* renamed from: a */
                            public boolean mo6237a(FileLocker fileLocker) {
                                synchronized (C3327c.f4854i) {
                                    C3327c.m6570g(str);
                                }
                                return false;
                            }
                        });
                    }
                }.start();
            }
            if (m6553b() && m6559c()) {
                final String str2 = (String) m6532a("sbr", (Object) null);
                if (TextUtils.isEmpty(str2)) {
                    m6585u();
                    m6589y();
                    return;
                } else {
                    if (!f4865t && !f4851f.compareAndSet(false, true)) {
                        return;
                    }
                    new AbstractC3525j("DS") { // from class: cn.fly.commons.c.6
                        @Override // cn.fly.tools.utils.AbstractC3525j
                        /* renamed from: a */
                        public void mo6390a() {
                            C3395v.m6949a(C3395v.m6947a(C3395v.f5140e), false, new InterfaceC3394u() { // from class: cn.fly.commons.c.6.1
                                @Override // cn.fly.commons.InterfaceC3394u
                                /* renamed from: a */
                                public boolean mo6237a(FileLocker fileLocker) {
                                    synchronized (C3327c.f4855j) {
                                        C3327c.m6572h(str2);
                                    }
                                    return false;
                                }
                            });
                        }
                    }.start();
                    return;
                }
            }
            m6589y();
            m6585u();
            return;
        }
        if (f4865t || C3318aa.m6378b()) {
            m6588x();
        }
        m6587w();
    }

    /* renamed from: z */
    private static void m6590z() {
        C3522g.m8272a().m8289a(C3386m.m6881a("004Jfm3f6fkfe"), (Integer) 1);
        C3522g.m8272a().m8289a(C3386m.m6881a("003fii"), (Integer) 1);
        C3522g.m8272a().m8289a(C3386m.m6881a("003i?fm]e"), (Integer) 1);
        C3522g.m8272a().m8289a(C3386m.m6881a("002Ghifk"), (Integer) 1);
        C3522g.m8272a().m8289a(C3386m.m6881a("002?hhhk"), (Integer) 1);
    }

    /* renamed from: d */
    public static boolean m6562d() {
        return ((Integer) m6532a(C3386m.m6881a("002gZfl"), 0)).intValue() == 1 || C3318aa.m6374a();
    }

    /* renamed from: e */
    private static CountDownLatch m6564e(HashMap<String, Object> map) {
        HashMap<String, Object> map2;
        CountDownLatch countDownLatchM7741a = C3450d.m7712a(FlySDK.getContext()).m7741a((String) ResHelper.forceCast(map.get(C3386m.m6881a("002:hkhk")), null));
        try {
            HashMap<String, Object> map3 = (HashMap) map.get(C3386m.m6881a("002h9fh"));
            String str = (String) ResHelper.forceCast((String) map.get(C3386m.m6881a("002e%fe")), C3386m.m6881a("006Ojgjgjhjhjhjh"));
            HashMap<String, Object> map4 = (HashMap) map.get(C3386m.m6881a("002$gl)l"));
            HashMap map5 = (HashMap) map.get(C3386m.m6881a("004'gl4leZfe"));
            Integer num = (Integer) map.get(C3386m.m6881a("004Tgl[hXfm[k"));
            if (map3 == null || map3.size() <= 0 || TextUtils.isEmpty(str)) {
                if (map4 == null || map4.size() <= 0 || map5 == null || map5.size() <= 0) {
                    map2 = map;
                } else {
                    map2 = map;
                    m6540a(map2, map3, map4, map5, num, countDownLatchM7741a);
                    C3384k.m6859a().m6873a(map2, map3, map4);
                }
            } else {
                map2 = map;
                m6540a(map2, map3, map4, map5, num, countDownLatchM7741a);
                C3384k.m6859a().m6873a(map2, map3, map4);
            }
            map2.put(C3386m.m6881a("010Cfe5hFfffkNeh8hefkfhZh"), Long.valueOf(System.currentTimeMillis()));
            C3322ae.m6432b().m6458c(HashonHelper.fromHashMap(map2));
            m6590z();
            return countDownLatchM7741a;
        } catch (Throwable th2) {
            FlyLog.getInstance().m7920d(th2);
            return countDownLatchM7741a;
        }
    }

    /* renamed from: a */
    public static void m6542a(final CountDownLatch countDownLatch) {
        m6583s();
        m6531B();
        new AbstractC3525j("PY-C") { // from class: cn.fly.commons.c.1
            @Override // cn.fly.tools.utils.AbstractC3525j
            /* renamed from: a */
            public void mo6390a() {
                C3464a.f5792b.set(Boolean.TRUE);
                FlyLog.getInstance().m7919d("g lk st: " + Process.myPid(), new Object[0]);
                boolean zM6948a = C3395v.m6948a(C3395v.m6947a(C3395v.f5142g), new InterfaceC3394u() { // from class: cn.fly.commons.c.1.1
                    @Override // cn.fly.commons.InterfaceC3394u
                    /* renamed from: a */
                    public boolean mo6237a(FileLocker fileLocker) {
                        FlyLog.getInstance().m7919d("g lk pd: " + Process.myPid() + ", proc st", new Object[0]);
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        C3322ae.m6434w();
                        C3327c.m6558c(countDownLatch);
                        FlyLog.getInstance().m7919d("g lk pd: " + Process.myPid() + ", proc ed, dur: " + (System.currentTimeMillis() - jCurrentTimeMillis) + ", release: y", new Object[0]);
                        return false;
                    }
                });
                FlyLog.getInstance().m7919d("g lk res: " + zM6948a + Process.myPid(), new Object[0]);
                C3464a.f5792b.set(Boolean.FALSE);
            }
        }.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public static void m6558c(CountDownLatch countDownLatch) {
        if (m6553b()) {
            m6537a(new b() { // from class: cn.fly.commons.c.3
                @Override // cn.fly.commons.C3327c.b
                /* renamed from: a */
                public void mo6415a() {
                    new a().m6594a();
                }
            }, true);
            if (f4862q == 1) {
                FlyLog.getInstance().m7919d("g ch: n", new Object[0]);
                m6552b(false);
                return;
            }
            FlyLog.getInstance().m7919d("g ch: y", new Object[0]);
            boolean z11 = System.currentTimeMillis() - C3322ae.m6432b().m6450b(C3322ae.f4818m, 0L) < C23470c.f86893b;
            FlyLog.getInstance().m7919d("g ch fre: " + z11, new Object[0]);
            if (z11) {
                if (countDownLatch != null) {
                    try {
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        FlyLog.getInstance().m7919d("g dhs_w cdl: " + countDownLatch, new Object[0]);
                        countDownLatch.await(3500L, TimeUnit.MILLISECONDS);
                        FlyLog.getInstance().m7919d("g dhs_w end, dur: " + (System.currentTimeMillis() - jCurrentTimeMillis), new Object[0]);
                    } catch (Throwable th2) {
                        FlyLog.getInstance().m7920d(th2);
                    }
                }
                m6586v();
                return;
            }
            m6552b(true);
        }
    }

    /* renamed from: d */
    private static boolean m6563d(HashMap<String, Object> map) {
        if (map != null) {
            long jLongValue = ((Long) ResHelper.forceCast(map.get(C3386m.m6881a("010Pfe*hAfffk!ehChefkfhJh")), 0L)).longValue();
            long jIntValue = ((Integer) ResHelper.forceCast(map.get(C3386m.m6881a("004Qflgl2e!gh")), 86400)).intValue() * 1000;
            if (jLongValue != 0) {
                if (jIntValue > 0) {
                    return System.currentTimeMillis() - jLongValue >= jIntValue;
                }
                if (jIntValue == 0) {
                    return System.currentTimeMillis() - jLongValue >= 86400000;
                }
                return true ^ C3391r.m6925a(System.currentTimeMillis(), jLongValue);
            }
        }
        return false;
    }

    /* renamed from: b */
    private static boolean m6554b(HashMap<String, Object> map) {
        return map == null || ((Integer) ResHelper.forceCast(map.get(C3386m.m6881a("002k:fm")), 0)).intValue() == 0;
    }

    /* renamed from: b */
    public static boolean m6553b() {
        return ((Integer) m6532a(C3386m.m6881a("002k6fm"), 0)).intValue() == 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: h */
    public static void m6572h(String str) {
        String strM6928b;
        File file;
        File file2 = null;
        try {
            strM6928b = C3391r.m6928b(str);
            file = new File(FlySDK.getContext().getFilesDir(), C3386m.m6881a("003FhkhhYi"));
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            File file3 = new File(FlySDK.getContext().getFilesDir(), C3386m.m6881a("007Wfnflhk=iThhflZe"));
            if (!C3384k.m6859a().m6876b()) {
                ResHelper.deleteFileAndFolder(file);
                ResHelper.deleteFileAndFolder(file3);
            } else if (TextUtils.isEmpty(strM6928b)) {
                ResHelper.deleteFileAndFolder(file);
            } else if (m6562d()) {
                HashMap<String, Object> mapM6911e = C3390q.m6911e();
                mapM6911e.put(C3386m.m6881a("007<ff.h6flhkfkfm*g"), String.valueOf(C3347a.m6640a()));
                ArrayList arrayList = (ArrayList) ((HashMap) new NetCommunicator(1024, "9e87e8d4b8f52f2916d0fb4342aa6b54a81a05666d0bdb23cc5ebf3a07440bc3976adff1ce11c64ddcdbfc017920648217196d51e3165e780e58b5460c525ee9", "13bda4b87eb42ab9e64e6b4f3d17cf8005a4ae94af37bc9fd76ebd91a828f017c81bd63cbe2924e361e20003b9e5f47cdac1f5fba5fca05730a32c5c65869590287207e79a604a2aac429e55f0d35c211367bd226dd5e57df7810f036071854aa1061a0f34b418b9178895a531107c652a428cfa6ecfa65333580ae7e0edf0e1").requestWithoutEncode(false, NetCommunicator.getCommonDefaultHeaders(), mapM6911e, strM6928b, true)).get(C3386m.m6881a("004iMfkhkFk"));
                if (arrayList != null && !arrayList.isEmpty()) {
                    synchronized (C3395v.f5145j) {
                        f4855j.clear();
                        f4855j.put(C3386m.m6881a("002ik"), arrayList);
                    }
                }
                ResHelper.deleteFileAndFolder(file);
                ResHelper.deleteFileAndFolder(file3);
            }
        } catch (Throwable th3) {
            th = th3;
            file2 = file;
            try {
                C3381h.m6818a().m6831a(9, -1, th, "-1");
                ResHelper.deleteFileAndFolder(file2);
            } finally {
                m6589y();
            }
        }
    }

    /* renamed from: a */
    public static boolean m6544a() {
        return f4849d.get();
    }

    /* renamed from: a */
    public static <T> T m6532a(String str, T t11) {
        if (TextUtils.isEmpty(str) || f4853h == null || !CSCenter.getInstance().isConfigEnable()) {
            return t11;
        }
        if (m6563d(f4853h)) {
            f4853h.clear();
            f4853h = new HashMap<>();
            m6552b(true);
        }
        return (T) ResHelper.forceCast(f4853h.get(str), t11);
    }

    /* renamed from: b */
    private static void m6552b(boolean z11) {
        if (f4852g.compareAndSet(false, true)) {
            String str = String.format(C3386m.m6881a("005!gfiejmlmhk"), z11 ? ExifInterface.GPS_MEASUREMENT_IN_PROGRESS : ExifInterface.LATITUDE_SOUTH);
            if (z11) {
                C3320ac.f4787a.execute(m6567f(str));
            } else {
                m6567f(str).run();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static void m6549b(final AbstractC3519d<HashMap<String, Object>> abstractC3519d) {
        C3464a.f5792b.set(Boolean.TRUE);
        C3479DH.requester(FlySDK.getContext()).getDetailNetworkTypeForStatic().getODH().request(new C3479DH.DHResponder() { // from class: cn.fly.commons.c.9
            @Override // cn.fly.tools.utils.C3479DH.DHResponder
            public void onResponse(C3479DH.DHResponse dHResponse) {
                C3464a.f5792b.set(Boolean.TRUE);
                try {
                    HashMap mapM6548b = C3327c.m6548b(dHResponse);
                    while (C3327c.f4861p.get() > 0 && (mapM6548b == null || mapM6548b.isEmpty())) {
                        try {
                            Thread.sleep(30000L);
                        } catch (Throwable th2) {
                            FlyLog.getInstance().m7920d(th2);
                        }
                        mapM6548b = C3327c.m6548b(dHResponse);
                        if (mapM6548b == null || mapM6548b.isEmpty()) {
                            C3327c.f4861p.getAndDecrement();
                        }
                    }
                    abstractC3519d.mo6292a(mapM6548b);
                } catch (Throwable th3) {
                    FlyLog.getInstance().m7920d(th3);
                    abstractC3519d.mo6292a(null);
                }
            }
        });
    }

    /* renamed from: a */
    private static <T> T m6534a(HashMap<String, Object> map, String str, T t11) {
        return (map == null || TextUtils.isEmpty(str) || m6563d(map) || !m6554b(map)) ? t11 : (T) ResHelper.forceCast(map.get(str), t11);
    }

    /* renamed from: cn.fly.commons.c$b */
    public static abstract class b {
        /* renamed from: a */
        public void mo6415a() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static HashMap<String, Object> m6548b(C3479DH.DHResponse dHResponse) {
        try {
            String packageName = C3479DH.SyncMtd.getPackageName();
            String strM6904a = C3390q.m6904a();
            HashMap<String, String> map = new HashMap<>();
            map.put(C3386m.m6881a("003DgjYh ge"), strM6904a);
            map.put(C3386m.m6881a("013Ggmhk<h(fljmggfe+hgkZfkIk6ge"), C3321ad.m6427h());
            map.put(C3386m.m6881a("0046fhfmfkfe"), dHResponse.getODH());
            HashMap<String, Object> mapM6906a = C3390q.m6906a(dHResponse.getDetailNetworkTypeForStatic());
            mapM6906a.put(C3386m.m6881a("002k8hk"), String.valueOf(System.currentTimeMillis()));
            int i11 = 1;
            mapM6906a.put("nbs", 1);
            int privacyGrantedStatus = FlySDK.getPrivacyGrantedStatus();
            if (privacyGrantedStatus != -1) {
                mapM6906a.put(C3386m.m6881a("009Vfkhkhfglfl8hh@in(l"), String.valueOf(privacyGrantedStatus == 1));
            }
            String strM6881a = C3386m.m6881a("0029ffjj");
            if (!FlySDK.checkV6()) {
                i11 = -1;
            }
            mapM6906a.put(strM6881a, String.valueOf(i11));
            mapM6906a.put("ait", Long.valueOf(C3399z.m6986a().m6996d()));
            if (C3321ad.m6423d() == 2) {
                FlyLog.getInstance().m7919d("g*f chk PU5H: Nw, psrd", new Object[0]);
                String strM6484v = C3322ae.m6432b().m6484v();
                if (!TextUtils.isEmpty(strM6484v)) {
                    mapM6906a.put("psid", strM6484v);
                }
            } else {
                FlyLog.getInstance().m7919d("g*f chk PU5H: No/Od, psid", new Object[0]);
                String strM6814b = C3379f.m6814b();
                if (!TextUtils.isEmpty(strM6814b)) {
                    mapM6906a.put("psid", strM6814b + packageName);
                }
            }
            String strHttpGet = new NetworkHelper().httpGet(C3383j.m6847a().m6855a("gcfg") + "/v6/gcf", mapM6906a, map);
            HashMap mapFromJson = HashonHelper.fromJson(strHttpGet);
            if (mapFromJson.isEmpty()) {
                return null;
            }
            if (BasicPushStatus.SUCCESS_CODE.equals(String.valueOf(mapFromJson.get(C3386m.m6881a("006_hk kfk2fihk"))))) {
                f4847b = ((Long) mapFromJson.get(C3386m.m6881a("009k2fkfh@hDhk kf%fh0l"))).longValue();
                f4848c = SystemClock.elapsedRealtime();
                byte[] bArrRawMD5 = Data.rawMD5((strM6904a + Constants.COLON_SEPARATOR + packageName + Constants.COLON_SEPARATOR + f4847b).getBytes("utf-8"));
                String str = (String) ResHelper.forceCast(mapFromJson.get(C3386m.m6881a("0021hk1e")));
                if (str != null) {
                    String str2 = new String(Data.AES128Decode(bArrRawMD5, Base64.decode(str, 2)), "utf-8");
                    FlyLog.getInstance().m7919d("sw: " + str2, new Object[0]);
                    HashMap<String, Object> mapFromJson2 = HashonHelper.fromJson(str2);
                    if (!mapFromJson2.isEmpty()) {
                        mapFromJson2.put(C3386m.m6881a("010]fe!h2fffk=ehRhefkfhUh"), Long.valueOf(System.currentTimeMillis()));
                        C3322ae.m6432b().m6461d(HashonHelper.fromHashMap(mapFromJson2));
                        return mapFromJson2;
                    }
                    throw new Throwable("RS is illegal: " + strHttpGet);
                }
                throw new Throwable("RS is illegal: " + strHttpGet);
            }
            throw new Throwable("RS is illegal: " + strHttpGet);
        } catch (Throwable th2) {
            FlyLog.getInstance().m7936w(th2);
            return null;
        }
    }

    /* renamed from: a */
    public static <T> T m6533a(String str, T t11, long j11) {
        try {
            if (f4853h == null || f4853h.isEmpty()) {
                if (f4856k.getCount() > 0) {
                    if (j11 > 0) {
                        f4856k.await(j11, TimeUnit.MILLISECONDS);
                    } else {
                        f4856k.await();
                    }
                }
            }
            if (!m6566e(str) && f4857l.getCount() > 0) {
                if (j11 > 0) {
                    f4857l.await(j11, TimeUnit.MILLISECONDS);
                } else {
                    f4857l.await();
                }
            }
        } catch (Throwable th2) {
            FlyLog.getInstance().m7920d(th2);
        }
        return (T) m6532a(str, t11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public static void m6557c(HashMap<String, Object> map) {
        if (map == null) {
            HashMap<String, Object> mapFromJson = HashonHelper.fromJson(C3322ae.m6432b().m6463e());
            if (!m6563d(mapFromJson)) {
                map = mapFromJson;
            }
            C3322ae.m6432b().m6466f();
        }
        if (map != null && !map.isEmpty()) {
            m6564e(map);
            FlyLog.getInstance().m7919d("sw fin: " + HashonHelper.fromHashMap(map), new Object[0]);
        }
        m6541a(map, true);
        C3464a.f5792b.set(Boolean.FALSE);
    }

    /* renamed from: a */
    public static boolean m6545a(String str) {
        return !TextUtils.isEmpty(str) && m6553b() && m6559c() && ((Integer) m6532a(str, 0)).intValue() != 0;
    }

    /* renamed from: a */
    private static void m6541a(HashMap<String, Object> map, boolean z11) {
        f4853h = new HashMap<>();
        if (map != null) {
            f4853h.putAll(map);
            C3446b.m7481a();
            if (z11) {
                f4849d.set(true);
                ConcurrentHashMap<b, Boolean> concurrentHashMap = f4864s;
                if (concurrentHashMap != null && !concurrentHashMap.isEmpty()) {
                    for (Map.Entry<b, Boolean> entry : f4864s.entrySet()) {
                        final b key = entry.getKey();
                        if (entry.getValue().booleanValue()) {
                            try {
                                key.mo6415a();
                            } catch (Throwable th2) {
                                FlyLog.getInstance().m7920d(th2);
                            }
                        } else {
                            C3320ac.f4787a.execute(new AbstractRunnableC3524i() { // from class: cn.fly.commons.c.4
                                @Override // cn.fly.tools.utils.AbstractRunnableC3524i
                                /* renamed from: a */
                                public void mo6162a() throws Throwable {
                                    key.mo6415a();
                                }
                            });
                        }
                    }
                }
                FlyLog.getInstance().m7919d("olCfLd done", new Object[0]);
            }
        }
        try {
            if (z11) {
                f4856k.countDown();
                f4857l.countDown();
            } else {
                f4856k.countDown();
            }
        } catch (Throwable unused) {
        }
    }

    /* renamed from: a */
    private static void m6540a(HashMap<String, Object> map, HashMap<String, Object> map2, HashMap<String, Object> map3, HashMap<String, Object> map4, Integer num, CountDownLatch countDownLatch) {
        if (num != null && num.intValue() == 2) {
            C3464a.f5792b.set(Boolean.FALSE);
            try {
                countDownLatch.await(3500L, TimeUnit.MILLISECONDS);
                FlyLog.getInstance().m7919d("dhs wt geot.2 ovr", new Object[0]);
            } catch (Throwable th2) {
                FlyLog.getInstance().m7920d(th2);
            }
        }
        boolean zM6875a = C3384k.m6859a().m6875a(true);
        C3384k.m6859a().m6877c().put(C3386m.m6881a("006hZfhfjfl<hVhk"), Boolean.valueOf(zM6875a));
        if (map2 != null && map2.size() > 0 && !zM6875a) {
            FlyLog.getInstance().m7919d("dhs em dg", new Object[0]);
            map.putAll(map2);
        } else if (map3 != null && map3.size() > 0 && !C3384k.m6859a().m6874a(map4)) {
            FlyLog.getInstance().m7919d("dhs gpe dg", new Object[0]);
            map.putAll(map3);
        }
        map.remove(C3386m.m6881a("0028glGl"));
        map.remove(C3386m.m6881a("002h;fh"));
    }

    /* renamed from: a */
    private static void m6543a(String... strArr) {
        File filesDir = FlySDK.getContext().getFilesDir();
        for (String str : strArr) {
            try {
                C3391r.m6922a(new File(filesDir, str));
            } catch (Throwable th2) {
                FlyLog.getInstance().m7920d(th2);
            }
        }
    }

    /* renamed from: a */
    public static void m6537a(b bVar, boolean... zArr) {
        if (bVar != null) {
            synchronized (f4864s) {
                boolean z11 = false;
                if (zArr != null) {
                    try {
                        if (zArr.length > 0 && zArr[0]) {
                            z11 = true;
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                f4864s.put(bVar, Boolean.valueOf(z11));
            }
        }
    }

    /* renamed from: a */
    public static void m6536a(b bVar) {
        if (bVar != null) {
            synchronized (f4864s) {
                f4864s.remove(bVar);
            }
        }
    }
}
