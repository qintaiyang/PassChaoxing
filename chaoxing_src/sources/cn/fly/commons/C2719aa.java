package cn.fly.commons;

import android.text.TextUtils;
import cn.fly.FlySDK;
import cn.fly.tools.FlyLog;
import cn.fly.tools.log.NLog;
import cn.fly.tools.network.NetworkHelper;
import cn.fly.tools.utils.DH;
import cn.fly.tools.utils.Data;
import cn.fly.tools.utils.HashonHelper;
import java.net.InetSocketAddress;
import java.nio.channels.ServerSocketChannel;
import java.util.HashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: cn.fly.commons.aa */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2719aa {

    /* renamed from: a */
    private static volatile boolean f2805a = true;

    /* renamed from: b */
    private static AtomicInteger f2806b = new AtomicInteger(-1);

    /* renamed from: c */
    private static AtomicBoolean f2807c = new AtomicBoolean(false);

    /* renamed from: d */
    private static AtomicBoolean f2808d = new AtomicBoolean(false);

    /* renamed from: e */
    private static C2799y f2809e = new C2799y();

    /* renamed from: f */
    private static volatile String f2810f;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static void m2789b(boolean z, boolean z2) {
        if (!z2) {
            f2809e.m3424a();
        }
        if (!z) {
            if (z2) {
                return;
            }
            f2809e.m3425b();
            return;
        }
        if (TextUtils.isEmpty(C2798x.f3224a)) {
            String strM2892o = C2723ae.m2847b().m2892o();
            if (TextUtils.isEmpty(strM2892o)) {
                strM2892o = m2798i();
            }
            if (!TextUtils.isEmpty(strM2892o)) {
                C2798x.f3226c = strM2892o;
                C2723ae.m2847b().m2879e(strM2892o);
            }
        } else {
            C2798x.f3226c = C2798x.f3224a;
            C2723ae.m2847b().m2879e(C2798x.f3224a);
        }
        if (TextUtils.isEmpty(C2798x.f3225b)) {
            String strM2893p = C2723ae.m2847b().m2893p();
            if (!TextUtils.isEmpty(strM2893p)) {
                C2798x.f3227d = strM2893p;
            }
        } else {
            C2798x.f3227d = C2798x.f3225b;
            C2723ae.m2847b().m2882f(C2798x.f3225b);
        }
        CountDownLatch countDownLatchM2796g = m2796g();
        FlyLog.getInstance().d(DH.SyncMtd.isInMainProcess() ? "main" : "sub", new Object[0]);
        if (!z2) {
            m2782a(countDownLatchM2796g);
        } else {
            C2722ad.m2833a();
            C2728c.m2994i();
        }
    }

    /* renamed from: c */
    public static int m2791c() {
        FlyLog.getInstance().d("get py grtd status mem: " + f2806b.get(), new Object[0]);
        return f2806b.get();
    }

    /* renamed from: f */
    public static String m2795f() {
        return "ecpgnjvr<1fxsowaktq0{EKhPmziWUVCNdy2uDJFH|LYZQGTXRO:43l87;/6MI>\"@A?\\9[)_]5=.(S'~盺朼-";
    }

    /* renamed from: g */
    public static CountDownLatch m2796g() {
        return !f2808d.getAndSet(true) ? cn.fly.tools.b.c.a(FlySDK.getContext()).a() : new CountDownLatch(0);
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x003b  */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String m2798i() {
        if (f2810f == null) {
            try {
                String absolutePath = FlySDK.getContext().getFilesDir().getAbsolutePath();
                if (!TextUtils.isEmpty(absolutePath)) {
                    String strSubstring = absolutePath.substring(0, absolutePath.lastIndexOf(C2787m.m3318a("001n")));
                    String strSubstring2 = !TextUtils.isEmpty(strSubstring) ? strSubstring.substring(strSubstring.lastIndexOf(C2787m.m3318a("001n")) + 1) : null;
                    if (!TextUtils.isEmpty(strSubstring2)) {
                        String strCRC32 = Data.CRC32(strSubstring2.getBytes("utf-8"));
                        if (!TextUtils.isEmpty(strCRC32)) {
                            String strByteToHex = Data.byteToHex(strCRC32.getBytes());
                            if (!TextUtils.isEmpty(strByteToHex)) {
                                f2810f = "s" + strByteToHex;
                            }
                        }
                    }
                }
            } catch (Throwable th) {
                FlyLog.getInstance().d(th);
            }
        }
        return f2810f;
    }

    /* renamed from: a */
    public static void m2783a(final boolean z) {
        C2721ac.f2838a.execute(new cn.fly.tools.utils.i() { // from class: cn.fly.commons.aa.1
            /* renamed from: a */
            public void m2802a() {
                cn.fly.tools.c.a.b.set(Boolean.TRUE);
                if (!TextUtils.isEmpty("M-")) {
                    Thread.currentThread().setName("M-" + C2787m.m3318a("004Dinknjmjh"));
                }
                int iM3432b = C2723ae.m2848c() ? C2800z.m3427a().m3432b() : -1;
                if (C2719aa.f2806b.get() == -1) {
                    C2719aa.f2806b.set(iM3432b);
                }
                if (C2719aa.f2806b.get() == 1) {
                    C2719aa.m2789b(true, z);
                } else {
                    C2719aa.m2789b(false, z);
                }
                NLog flyLog = FlyLog.getInstance();
                StringBuilder sb = new StringBuilder();
                sb.append(z ? C2787m.m3318a("002[fl!h") : "");
                sb.append("init cfg over. py ");
                sb.append(C2719aa.f2806b.get());
                flyLog.d(sb.toString(), new Object[0]);
                cn.fly.tools.c.a.b.set(Boolean.FALSE);
            }
        });
    }

    /* renamed from: d */
    public static int m2793d() {
        int iM2791c = m2791c();
        if (iM2791c != -1) {
            return iM2791c;
        }
        return m2794e();
    }

    /* renamed from: e */
    public static int m2794e() {
        int iM3432b;
        if (C2723ae.m2848c()) {
            iM3432b = C2800z.m3427a().m3432b();
        } else {
            iM3432b = -1;
        }
        FlyLog.getInstance().d("get py grtd status cac: " + iM3432b, new Object[0]);
        return iM3432b;
    }

    /* renamed from: h */
    public static boolean m2797h() {
        String strM3341a = C2791q.m3341a();
        if (!TextUtils.isEmpty(strM3341a) && !TextUtils.isEmpty(strM3341a.trim()) && !TextUtils.equals(strM3341a, m2798i())) {
            return true;
        }
        return false;
    }

    /* renamed from: k */
    private static void m2800k() {
        try {
            ServerSocketChannel serverSocketChannelOpen = ServerSocketChannel.open();
            serverSocketChannelOpen.configureBlocking(false);
            try {
                serverSocketChannelOpen.socket().bind(new InetSocketAddress(37926));
                C2797w.f3200a = false;
                serverSocketChannelOpen.close();
            } catch (Throwable unused) {
                C2797w.f3200a = true;
            }
        } catch (Throwable unused2) {
        }
    }

    /* renamed from: l */
    private static void m2801l() {
        C2787m.m3316a().m3331a(new InterfaceC2786l() { // from class: cn.fly.commons.aa.2
            @Override // cn.fly.commons.InterfaceC2786l
            /* renamed from: a */
            public void mo2724a(boolean z, boolean z2, long j2) {
                if (z) {
                    FlyLog.getInstance().d("fg.", new Object[0]);
                    boolean unused = C2719aa.f2805a = true;
                } else {
                    FlyLog.getInstance().d("bg.", new Object[0]);
                    boolean unused2 = C2719aa.f2805a = false;
                }
            }
        });
    }

    /* renamed from: a */
    public static void m2782a(CountDownLatch countDownLatch) {
        if (f2807c.compareAndSet(false, true)) {
            if (C2800z.m3427a().m3437d() == 0) {
                C2800z.m3427a().m3428a(System.currentTimeMillis()).m3443h();
            }
            C2800z.m3427a().m3436c();
            C2798x.m3411a(FlySDK.getContext());
            m2800k();
            m2801l();
            C2722ad.m2833a();
            C2728c.m2963a(countDownLatch);
        }
    }

    /* renamed from: a */
    public static boolean m2786a() {
        return f2805a;
    }

    /* renamed from: b */
    public static boolean m2790b() {
        return f2806b.get() == 1;
    }

    /* renamed from: b */
    public static void m2787b(final boolean z) {
        f2806b.set(z ? 1 : 0);
        FlyLog.getInstance().d("submit py: " + z, new Object[0]);
        new cn.fly.tools.utils.j(C2787m.m3318a("004,inknjmjg")) { // from class: cn.fly.commons.aa.3
            /* renamed from: a */
            public void m2803a() {
                String str;
                int iM2794e = C2719aa.m2794e();
                C2800z.m3427a().m3431a(z ? 1 : 0);
                if (z && iM2794e != 1) {
                    CountDownLatch countDownLatchM2796g = C2719aa.m2796g();
                    boolean zIsInMainProcess = DH.SyncMtd.isInMainProcess();
                    NLog flyLog = FlyLog.getInstance();
                    if (zIsInMainProcess) {
                        str = "main";
                    } else {
                        str = "sub";
                    }
                    flyLog.d(str, new Object[0]);
                    C2719aa.m2782a(countDownLatchM2796g);
                    DH.requester(FlySDK.getContext()).getDetailNetworkTypeForStatic().request(new DH.DHResponder() { // from class: cn.fly.commons.aa.3.1
                        public void onResponse(DH.DHResponse dHResponse) {
                            try {
                                C2719aa.m2788b(z, dHResponse.getDetailNetworkTypeForStatic());
                            } catch (Throwable th) {
                                FlyLog.getInstance().d(th);
                                try {
                                    C2719aa.m2788b(z, dHResponse.getDetailNetworkTypeForStatic());
                                } catch (Throwable th2) {
                                    FlyLog.getInstance().d(th2);
                                }
                            }
                        }
                    });
                }
            }
        }.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static void m2788b(boolean z, String str) throws Throwable {
        HashMap<String, Object> mapM3343a = C2791q.m3343a(str);
        mapM3343a.put(C2787m.m3318a("009!fkhkhfglfl8hhNinJl"), String.valueOf(z));
        String str2 = C2784j.m3284a().m3292a("gclg") + C2787m.m3318a("036nlHflfkff8feVgeJnl:fmNi_fkFe*ge^nf6fi2kjAfmflfkif(fk=fkfmNgn6hkYkfk,fihk");
        HashMap map = new HashMap();
        map.put(C2787m.m3318a("003'gj'hOge"), C2791q.m3341a());
        map.put(C2787m.m3318a("013ZgmhkTh0fljmggfeEhgk9fkTk5ge"), C2722ad.m2841h());
        String strHttpGet = new NetworkHelper().httpGet(str2, mapM3343a, map);
        FlyLog.getInstance().d("RS sp: " + strHttpGet, new Object[0]);
        HashMap mapFromJson = HashonHelper.fromJson(strHttpGet);
        if (mapFromJson != null) {
            if ("200".equals(String.valueOf(mapFromJson.get(C2787m.m3318a("004e[fmfeIh"))))) {
                return;
            }
            throw new Throwable("RS code is not 200: " + strHttpGet);
        }
        throw new Throwable("RS is illegal: " + strHttpGet);
    }
}
