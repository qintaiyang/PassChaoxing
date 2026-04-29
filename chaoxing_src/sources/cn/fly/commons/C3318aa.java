package cn.fly.commons;

import android.text.TextUtils;
import cn.fly.FlySDK;
import cn.fly.tools.FlyLog;
import cn.fly.tools.log.NLog;
import cn.fly.tools.network.NetworkHelper;
import cn.fly.tools.p086b.C3449c;
import cn.fly.tools.p087c.C3464a;
import cn.fly.tools.utils.AbstractC3525j;
import cn.fly.tools.utils.AbstractRunnableC3524i;
import cn.fly.tools.utils.C3479DH;
import cn.fly.tools.utils.Data;
import cn.fly.tools.utils.HashonHelper;
import com.meizu.cloud.pushsdk.platform.message.BasicPushStatus;
import java.net.InetSocketAddress;
import java.nio.channels.ServerSocketChannel;
import java.util.HashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: cn.fly.commons.aa */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C3318aa {

    /* renamed from: a */
    private static volatile boolean f4754a = true;

    /* renamed from: b */
    private static AtomicInteger f4755b = new AtomicInteger(-1);

    /* renamed from: c */
    private static AtomicBoolean f4756c = new AtomicBoolean(false);

    /* renamed from: d */
    private static AtomicBoolean f4757d = new AtomicBoolean(false);

    /* renamed from: e */
    private static C3398y f4758e = new C3398y();

    /* renamed from: f */
    private static volatile String f4759f;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static void m6377b(boolean z11, boolean z12) {
        if (!z12) {
            f4758e.m6984a();
        }
        if (!z11) {
            if (z12) {
                return;
            }
            f4758e.m6985b();
            return;
        }
        if (TextUtils.isEmpty(C3397x.f5173a)) {
            String strM6477o = C3322ae.m6432b().m6477o();
            if (TextUtils.isEmpty(strM6477o)) {
                strM6477o = m6386i();
            }
            if (!TextUtils.isEmpty(strM6477o)) {
                C3397x.f5175c = strM6477o;
                C3322ae.m6432b().m6464e(strM6477o);
            }
        } else {
            C3397x.f5175c = C3397x.f5173a;
            C3322ae.m6432b().m6464e(C3397x.f5173a);
        }
        if (TextUtils.isEmpty(C3397x.f5174b)) {
            String strM6478p = C3322ae.m6432b().m6478p();
            if (!TextUtils.isEmpty(strM6478p)) {
                C3397x.f5176d = strM6478p;
            }
        } else {
            C3397x.f5176d = C3397x.f5174b;
            C3322ae.m6432b().m6467f(C3397x.f5174b);
        }
        CountDownLatch countDownLatchM6384g = m6384g();
        FlyLog.getInstance().m7919d(C3479DH.SyncMtd.isInMainProcess() ? "main" : "sub", new Object[0]);
        if (!z12) {
            m6370a(countDownLatchM6384g);
        } else {
            C3321ad.m6419a();
            C3327c.m6573i();
        }
    }

    /* renamed from: c */
    public static int m6379c() {
        FlyLog.getInstance().m7919d("get py grtd status mem: " + f4755b.get(), new Object[0]);
        return f4755b.get();
    }

    /* renamed from: f */
    public static String m6383f() {
        return "ecpgnjvr<1fxsowaktq0{EKhPmziWUVCNdy2uDJFH|LYZQGTXRO:43l87;/6MI>\"@A?\\9[)_]5=.(S'~盺朼-";
    }

    /* renamed from: g */
    public static CountDownLatch m6384g() {
        return !f4757d.getAndSet(true) ? C3449c.m7704a(FlySDK.getContext()).m7705a() : new CountDownLatch(0);
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x003b  */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String m6386i() {
        if (f4759f == null) {
            try {
                String absolutePath = FlySDK.getContext().getFilesDir().getAbsolutePath();
                if (!TextUtils.isEmpty(absolutePath)) {
                    String strSubstring = absolutePath.substring(0, absolutePath.lastIndexOf(C3386m.m6881a("001n")));
                    String strSubstring2 = !TextUtils.isEmpty(strSubstring) ? strSubstring.substring(strSubstring.lastIndexOf(C3386m.m6881a("001n")) + 1) : null;
                    if (!TextUtils.isEmpty(strSubstring2)) {
                        String strCRC32 = Data.CRC32(strSubstring2.getBytes("utf-8"));
                        if (!TextUtils.isEmpty(strCRC32)) {
                            String strByteToHex = Data.byteToHex(strCRC32.getBytes());
                            if (!TextUtils.isEmpty(strByteToHex)) {
                                f4759f = "s" + strByteToHex;
                            }
                        }
                    }
                }
            } catch (Throwable th2) {
                FlyLog.getInstance().m7920d(th2);
            }
        }
        return f4759f;
    }

    /* renamed from: a */
    public static void m6371a(final boolean z11) {
        C3320ac.f4787a.execute(new AbstractRunnableC3524i() { // from class: cn.fly.commons.aa.1
            @Override // cn.fly.tools.utils.AbstractRunnableC3524i
            /* renamed from: a */
            public void mo6162a() {
                C3464a.f5792b.set(Boolean.TRUE);
                if (!TextUtils.isEmpty("M-")) {
                    Thread.currentThread().setName("M-" + C3386m.m6881a("004Dinknjmjh"));
                }
                int iM6991b = C3322ae.m6433c() ? C3399z.m6986a().m6991b() : -1;
                if (C3318aa.f4755b.get() == -1) {
                    C3318aa.f4755b.set(iM6991b);
                }
                if (C3318aa.f4755b.get() == 1) {
                    C3318aa.m6377b(true, z11);
                } else {
                    C3318aa.m6377b(false, z11);
                }
                NLog flyLog = FlyLog.getInstance();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(z11 ? C3386m.m6881a("002[fl!h") : "");
                sb2.append("init cfg over. py ");
                sb2.append(C3318aa.f4755b.get());
                flyLog.m7919d(sb2.toString(), new Object[0]);
                C3464a.f5792b.set(Boolean.FALSE);
            }
        });
    }

    /* renamed from: d */
    public static int m6381d() {
        int iM6379c = m6379c();
        if (iM6379c != -1) {
            return iM6379c;
        }
        return m6382e();
    }

    /* renamed from: e */
    public static int m6382e() {
        int iM6991b;
        if (C3322ae.m6433c()) {
            iM6991b = C3399z.m6986a().m6991b();
        } else {
            iM6991b = -1;
        }
        FlyLog.getInstance().m7919d("get py grtd status cac: " + iM6991b, new Object[0]);
        return iM6991b;
    }

    /* renamed from: h */
    public static boolean m6385h() {
        String strM6904a = C3390q.m6904a();
        if (!TextUtils.isEmpty(strM6904a) && !TextUtils.isEmpty(strM6904a.trim()) && !TextUtils.equals(strM6904a, m6386i())) {
            return true;
        }
        return false;
    }

    /* renamed from: k */
    private static void m6388k() {
        try {
            ServerSocketChannel serverSocketChannelOpen = ServerSocketChannel.open();
            serverSocketChannelOpen.configureBlocking(false);
            try {
                serverSocketChannelOpen.socket().bind(new InetSocketAddress(37926));
                C3396w.f5149a = false;
                serverSocketChannelOpen.close();
            } catch (Throwable unused) {
                C3396w.f5149a = true;
            }
        } catch (Throwable unused2) {
        }
    }

    /* renamed from: l */
    private static void m6389l() {
        C3386m.m6879a().m6894a(new InterfaceC3385l() { // from class: cn.fly.commons.aa.2
            @Override // cn.fly.commons.InterfaceC3385l
            /* renamed from: a */
            public void mo6315a(boolean z11, boolean z12, long j11) {
                if (z11) {
                    FlyLog.getInstance().m7919d("fg.", new Object[0]);
                    boolean unused = C3318aa.f4754a = true;
                } else {
                    FlyLog.getInstance().m7919d("bg.", new Object[0]);
                    boolean unused2 = C3318aa.f4754a = false;
                }
            }
        });
    }

    /* renamed from: a */
    public static void m6370a(CountDownLatch countDownLatch) {
        if (f4756c.compareAndSet(false, true)) {
            if (C3399z.m6986a().m6996d() == 0) {
                C3399z.m6986a().m6987a(System.currentTimeMillis()).m7002h();
            }
            C3399z.m6986a().m6995c();
            C3397x.m6971a(FlySDK.getContext());
            m6388k();
            m6389l();
            C3321ad.m6419a();
            C3327c.m6542a(countDownLatch);
        }
    }

    /* renamed from: a */
    public static boolean m6374a() {
        return f4754a;
    }

    /* renamed from: b */
    public static boolean m6378b() {
        return f4755b.get() == 1;
    }

    /* renamed from: b */
    public static void m6375b(final boolean z11) {
        f4755b.set(z11 ? 1 : 0);
        FlyLog.getInstance().m7919d("submit py: " + z11, new Object[0]);
        new AbstractC3525j(C3386m.m6881a("004,inknjmjg")) { // from class: cn.fly.commons.aa.3
            @Override // cn.fly.tools.utils.AbstractC3525j
            /* renamed from: a */
            public void mo6390a() {
                String str;
                int iM6382e = C3318aa.m6382e();
                C3399z.m6986a().m6990a(z11 ? 1 : 0);
                if (z11 && iM6382e != 1) {
                    CountDownLatch countDownLatchM6384g = C3318aa.m6384g();
                    boolean zIsInMainProcess = C3479DH.SyncMtd.isInMainProcess();
                    NLog flyLog = FlyLog.getInstance();
                    if (zIsInMainProcess) {
                        str = "main";
                    } else {
                        str = "sub";
                    }
                    flyLog.m7919d(str, new Object[0]);
                    C3318aa.m6370a(countDownLatchM6384g);
                    C3479DH.requester(FlySDK.getContext()).getDetailNetworkTypeForStatic().request(new C3479DH.DHResponder() { // from class: cn.fly.commons.aa.3.1
                        @Override // cn.fly.tools.utils.C3479DH.DHResponder
                        public void onResponse(C3479DH.DHResponse dHResponse) {
                            try {
                                C3318aa.m6376b(z11, dHResponse.getDetailNetworkTypeForStatic());
                            } catch (Throwable th2) {
                                FlyLog.getInstance().m7920d(th2);
                                try {
                                    C3318aa.m6376b(z11, dHResponse.getDetailNetworkTypeForStatic());
                                } catch (Throwable th3) {
                                    FlyLog.getInstance().m7920d(th3);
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
    public static void m6376b(boolean z11, String str) throws Throwable {
        HashMap<String, Object> mapM6906a = C3390q.m6906a(str);
        mapM6906a.put(C3386m.m6881a("009!fkhkhfglfl8hhNinJl"), String.valueOf(z11));
        String str2 = C3383j.m6847a().m6855a("gclg") + C3386m.m6881a("036nlHflfkff8feVgeJnl:fmNi_fkFe*ge^nf6fi2kjAfmflfkif(fk=fkfmNgn6hkYkfk,fihk");
        HashMap<String, String> map = new HashMap<>();
        map.put(C3386m.m6881a("003'gj'hOge"), C3390q.m6904a());
        map.put(C3386m.m6881a("013ZgmhkTh0fljmggfeEhgk9fkTk5ge"), C3321ad.m6427h());
        String strHttpGet = new NetworkHelper().httpGet(str2, mapM6906a, map);
        FlyLog.getInstance().m7919d("RS sp: " + strHttpGet, new Object[0]);
        HashMap mapFromJson = HashonHelper.fromJson(strHttpGet);
        if (mapFromJson != null) {
            if (BasicPushStatus.SUCCESS_CODE.equals(String.valueOf(mapFromJson.get(C3386m.m6881a("004e[fmfeIh"))))) {
                return;
            }
            throw new Throwable("RS code is not 200: " + strHttpGet);
        }
        throw new Throwable("RS is illegal: " + strHttpGet);
    }
}
