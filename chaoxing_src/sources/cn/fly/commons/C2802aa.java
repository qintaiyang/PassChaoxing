package cn.fly.commons;

import android.text.TextUtils;
import cn.fly.FlySDK;
import cn.fly.tools.FlyLog;
import cn.fly.tools.log.NLog;
import cn.fly.tools.network.NetworkHelper;
import cn.fly.tools.p053b.C2933c;
import cn.fly.tools.p054c.C2948a;
import cn.fly.tools.utils.AbstractC3009j;
import cn.fly.tools.utils.AbstractRunnableC3008i;
import cn.fly.tools.utils.C2963DH;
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
public class C2802aa {

    /* renamed from: a */
    private static volatile boolean f3047a = true;

    /* renamed from: b */
    private static AtomicInteger f3048b = new AtomicInteger(-1);

    /* renamed from: c */
    private static AtomicBoolean f3049c = new AtomicBoolean(false);

    /* renamed from: d */
    private static AtomicBoolean f3050d = new AtomicBoolean(false);

    /* renamed from: e */
    private static C2882y f3051e = new C2882y();

    /* renamed from: f */
    private static volatile String f3052f;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static void m3086b(boolean z9, boolean z10) {
        if (!z10) {
            f3051e.m3693a();
        }
        if (!z9) {
            if (z10) {
                return;
            }
            f3051e.m3694b();
            return;
        }
        if (TextUtils.isEmpty(C2881x.f3466a)) {
            String strM3186o = C2806ae.m3141b().m3186o();
            if (TextUtils.isEmpty(strM3186o)) {
                strM3186o = m3095i();
            }
            if (!TextUtils.isEmpty(strM3186o)) {
                C2881x.f3468c = strM3186o;
                C2806ae.m3141b().m3173e(strM3186o);
            }
        } else {
            C2881x.f3468c = C2881x.f3466a;
            C2806ae.m3141b().m3173e(C2881x.f3466a);
        }
        if (TextUtils.isEmpty(C2881x.f3467b)) {
            String strM3187p = C2806ae.m3141b().m3187p();
            if (!TextUtils.isEmpty(strM3187p)) {
                C2881x.f3469d = strM3187p;
            }
        } else {
            C2881x.f3469d = C2881x.f3467b;
            C2806ae.m3141b().m3176f(C2881x.f3467b);
        }
        CountDownLatch countDownLatchM3093g = m3093g();
        FlyLog.getInstance().m4628d(C2963DH.SyncMtd.isInMainProcess() ? "main" : "sub", new Object[0]);
        if (!z10) {
            m3079a(countDownLatchM3093g);
        } else {
            C2805ad.m3128a();
            C2811c.m3282i();
        }
    }

    /* renamed from: c */
    public static int m3088c() {
        FlyLog.getInstance().m4628d("get py grtd status mem: " + f3048b.get(), new Object[0]);
        return f3048b.get();
    }

    /* renamed from: f */
    public static String m3092f() {
        return "ecpgnjvr<1fxsowaktq0{EKhPmziWUVCNdy2uDJFH|LYZQGTXRO:43l87;/6MI>\"@A?\\9[)_]5=.(S'~盺朼-";
    }

    /* renamed from: g */
    public static CountDownLatch m3093g() {
        return !f3050d.getAndSet(true) ? C2933c.m4413a(FlySDK.getContext()).m4414a() : new CountDownLatch(0);
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x003b  */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String m3095i() {
        if (f3052f == null) {
            try {
                String absolutePath = FlySDK.getContext().getFilesDir().getAbsolutePath();
                if (!TextUtils.isEmpty(absolutePath)) {
                    String strSubstring = absolutePath.substring(0, absolutePath.lastIndexOf(C2870m.m3590a("001n")));
                    String strSubstring2 = !TextUtils.isEmpty(strSubstring) ? strSubstring.substring(strSubstring.lastIndexOf(C2870m.m3590a("001n")) + 1) : null;
                    if (!TextUtils.isEmpty(strSubstring2)) {
                        String strCRC32 = Data.CRC32(strSubstring2.getBytes("utf-8"));
                        if (!TextUtils.isEmpty(strCRC32)) {
                            String strByteToHex = Data.byteToHex(strCRC32.getBytes());
                            if (!TextUtils.isEmpty(strByteToHex)) {
                                f3052f = "s" + strByteToHex;
                            }
                        }
                    }
                }
            } catch (Throwable th) {
                FlyLog.getInstance().m4629d(th);
            }
        }
        return f3052f;
    }

    /* renamed from: a */
    public static void m3080a(final boolean z9) {
        C2804ac.f3080a.execute(new AbstractRunnableC3008i() { // from class: cn.fly.commons.aa.1
            @Override // cn.fly.tools.utils.AbstractRunnableC3008i
            /* renamed from: a */
            public void mo2871a() {
                C2948a.f4085b.set(Boolean.TRUE);
                if (!TextUtils.isEmpty("M-")) {
                    Thread.currentThread().setName("M-" + C2870m.m3590a("004Dinknjmjh"));
                }
                int iM3700b = C2806ae.m3142c() ? C2883z.m3695a().m3700b() : -1;
                if (C2802aa.f3048b.get() == -1) {
                    C2802aa.f3048b.set(iM3700b);
                }
                if (C2802aa.f3048b.get() == 1) {
                    C2802aa.m3086b(true, z9);
                } else {
                    C2802aa.m3086b(false, z9);
                }
                NLog flyLog = FlyLog.getInstance();
                StringBuilder sb = new StringBuilder();
                sb.append(z9 ? C2870m.m3590a("002[fl!h") : "");
                sb.append("init cfg over. py ");
                sb.append(C2802aa.f3048b.get());
                flyLog.m4628d(sb.toString(), new Object[0]);
                C2948a.f4085b.set(Boolean.FALSE);
            }
        });
    }

    /* renamed from: d */
    public static int m3090d() {
        int iM3088c = m3088c();
        if (iM3088c != -1) {
            return iM3088c;
        }
        return m3091e();
    }

    /* renamed from: e */
    public static int m3091e() {
        int iM3700b;
        if (C2806ae.m3142c()) {
            iM3700b = C2883z.m3695a().m3700b();
        } else {
            iM3700b = -1;
        }
        FlyLog.getInstance().m4628d("get py grtd status cac: " + iM3700b, new Object[0]);
        return iM3700b;
    }

    /* renamed from: h */
    public static boolean m3094h() {
        String strM3613a = C2874q.m3613a();
        if (!TextUtils.isEmpty(strM3613a) && !TextUtils.isEmpty(strM3613a.trim()) && !TextUtils.equals(strM3613a, m3095i())) {
            return true;
        }
        return false;
    }

    /* renamed from: k */
    private static void m3097k() {
        try {
            ServerSocketChannel serverSocketChannelOpen = ServerSocketChannel.open();
            serverSocketChannelOpen.configureBlocking(false);
            try {
                serverSocketChannelOpen.socket().bind(new InetSocketAddress(37926));
                C2880w.f3442a = false;
                serverSocketChannelOpen.close();
            } catch (Throwable unused) {
                C2880w.f3442a = true;
            }
        } catch (Throwable unused2) {
        }
    }

    /* renamed from: l */
    private static void m3098l() {
        C2870m.m3588a().m3603a(new InterfaceC2869l() { // from class: cn.fly.commons.aa.2
            @Override // cn.fly.commons.InterfaceC2869l
            /* renamed from: a */
            public void mo3024a(boolean z9, boolean z10, long j9) {
                if (z9) {
                    FlyLog.getInstance().m4628d("fg.", new Object[0]);
                    boolean unused = C2802aa.f3047a = true;
                } else {
                    FlyLog.getInstance().m4628d("bg.", new Object[0]);
                    boolean unused2 = C2802aa.f3047a = false;
                }
            }
        });
    }

    /* renamed from: a */
    public static void m3079a(CountDownLatch countDownLatch) {
        if (f3049c.compareAndSet(false, true)) {
            if (C2883z.m3695a().m3705d() == 0) {
                C2883z.m3695a().m3696a(System.currentTimeMillis()).m3711h();
            }
            C2883z.m3695a().m3704c();
            C2881x.m3680a(FlySDK.getContext());
            m3097k();
            m3098l();
            C2805ad.m3128a();
            C2811c.m3251a(countDownLatch);
        }
    }

    /* renamed from: a */
    public static boolean m3083a() {
        return f3047a;
    }

    /* renamed from: b */
    public static boolean m3087b() {
        return f3048b.get() == 1;
    }

    /* renamed from: b */
    public static void m3084b(final boolean z9) {
        f3048b.set(z9 ? 1 : 0);
        FlyLog.getInstance().m4628d("submit py: " + z9, new Object[0]);
        new AbstractC3009j(C2870m.m3590a("004,inknjmjg")) { // from class: cn.fly.commons.aa.3
            @Override // cn.fly.tools.utils.AbstractC3009j
            /* renamed from: a */
            public void mo3099a() {
                String str;
                int iM3091e = C2802aa.m3091e();
                C2883z.m3695a().m3699a(z9 ? 1 : 0);
                if (z9 && iM3091e != 1) {
                    CountDownLatch countDownLatchM3093g = C2802aa.m3093g();
                    boolean zIsInMainProcess = C2963DH.SyncMtd.isInMainProcess();
                    NLog flyLog = FlyLog.getInstance();
                    if (zIsInMainProcess) {
                        str = "main";
                    } else {
                        str = "sub";
                    }
                    flyLog.m4628d(str, new Object[0]);
                    C2802aa.m3079a(countDownLatchM3093g);
                    C2963DH.requester(FlySDK.getContext()).getDetailNetworkTypeForStatic().request(new C2963DH.DHResponder() { // from class: cn.fly.commons.aa.3.1
                        @Override // cn.fly.tools.utils.C2963DH.DHResponder
                        public void onResponse(C2963DH.DHResponse dHResponse) {
                            try {
                                C2802aa.m3085b(z9, dHResponse.getDetailNetworkTypeForStatic());
                            } catch (Throwable th) {
                                FlyLog.getInstance().m4629d(th);
                                try {
                                    C2802aa.m3085b(z9, dHResponse.getDetailNetworkTypeForStatic());
                                } catch (Throwable th2) {
                                    FlyLog.getInstance().m4629d(th2);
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
    public static void m3085b(boolean z9, String str) throws Throwable {
        HashMap<String, Object> mapM3615a = C2874q.m3615a(str);
        mapM3615a.put(C2870m.m3590a("009!fkhkhfglfl8hhNinJl"), String.valueOf(z9));
        String str2 = C2867j.m3556a().m3564a("gclg") + C2870m.m3590a("036nlHflfkff8feVgeJnl:fmNi_fkFe*ge^nf6fi2kjAfmflfkif(fk=fkfmNgn6hkYkfk,fihk");
        HashMap<String, String> map = new HashMap<>();
        map.put(C2870m.m3590a("003'gj'hOge"), C2874q.m3613a());
        map.put(C2870m.m3590a("013ZgmhkTh0fljmggfeEhgk9fkTk5ge"), C2805ad.m3136h());
        String strHttpGet = new NetworkHelper().httpGet(str2, mapM3615a, map);
        FlyLog.getInstance().m4628d("RS sp: " + strHttpGet, new Object[0]);
        HashMap mapFromJson = HashonHelper.fromJson(strHttpGet);
        if (mapFromJson != null) {
            if ("200".equals(String.valueOf(mapFromJson.get(C2870m.m3590a("004e[fmfeIh"))))) {
                return;
            }
            throw new Throwable("RS code is not 200: " + strHttpGet);
        }
        throw new Throwable("RS is illegal: " + strHttpGet);
    }
}
