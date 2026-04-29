package cn.fly.commons;

import android.content.Intent;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Pair;
import cn.fly.FlySDK;
import cn.fly.tools.C2918a;
import cn.fly.tools.FlyLog;
import cn.fly.tools.network.NetworkHelper;
import cn.fly.tools.utils.AbstractRunnableC3008i;
import cn.fly.tools.utils.C2963DH;
import cn.fly.tools.utils.Data;
import cn.fly.tools.utils.FileLocker;
import cn.fly.tools.utils.FlyRSA;
import cn.fly.tools.utils.HashonHelper;
import cn.fly.tools.utils.ReflectHelper;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.math.BigInteger;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.zip.GZIPOutputStream;

/* renamed from: cn.fly.commons.w */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2880w {

    /* renamed from: a */
    public static volatile boolean f3442a;

    /* renamed from: b */
    private static C2880w f3443b;

    /* renamed from: c */
    private File f3444c;

    /* renamed from: f */
    private final AtomicBoolean f3447f = new AtomicBoolean(false);

    /* renamed from: g */
    private volatile List<Pair<Integer, String>> f3448g = new ArrayList();

    /* renamed from: h */
    private AtomicInteger f3449h = new AtomicInteger(100);

    /* renamed from: d */
    private BigInteger f3445d = new BigInteger("f53c224aefb38daa0825c1b8ea691b16d2e16db10880548afddd780c6670a091a11dafa954ea4a9483797fda1045d2693a08daa48cf9cedce1e8733b857304cb", 16);

    /* renamed from: e */
    private BigInteger f3446e = new BigInteger("27749621e6ca022469645faed16e8261acf6af822467382d55c24bb9bc02356ab16e76ddc799dc8ba6b4f110411996eeb63505c9dcf969d3fc085d712f0f1a9713b67aa1128d7cc41bda363afb0ec7ade60e542a4e22869395331cc0096de412034551e98bb2629ae1b7168b8bc82006d064ab335d8567283e70beb6a49e9423", 16);

    @NBSInstrumented
    /* renamed from: cn.fly.commons.w$a */
    public static class a implements Runnable {

        /* renamed from: a */
        private int f3452a;

        /* renamed from: b */
        private int f3453b;

        /* renamed from: c */
        private String f3454c;

        /* renamed from: d */
        private String f3455d;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        private a() {
        }

        /* renamed from: a */
        public a m3672a(int i9, int i10, String str, String str2) {
            this.f3452a = i9;
            this.f3453b = i10;
            this.f3454c = str;
            this.f3455d = str2;
            return this;
        }

        /* renamed from: b */
        private void m3671b(final int i9, final int i10, final String str, final String str2) {
            FlyLog.getInstance().m4628d("[LGSM] SLR: onL", new Object[0]);
            if (C2880w.m3661a().m3665a(new AbstractRunnableC3008i() { // from class: cn.fly.commons.w.a.1
                @Override // cn.fly.tools.utils.AbstractRunnableC3008i
                /* renamed from: a */
                public void mo2871a() throws Throwable {
                    FlyLog.getInstance().m4628d("[LGSM] SLR: Ins", new Object[0]);
                    HashMap map = new HashMap();
                    map.put(C2881x.m3681b("0103ehcbdgfjEe9ciehchcj$d"), Integer.valueOf(i9));
                    map.put(C2881x.m3681b("006Eehcbdgeb@c3di"), str);
                    map.put(C2881x.m3681b("004hOdb-ie"), Integer.valueOf(i10));
                    map.put(C2881x.m3681b("005e@ciciJch"), Long.valueOf(System.currentTimeMillis()));
                    String strEncode = URLEncoder.encode(str2);
                    if (TextUtils.isEmpty(strEncode)) {
                        strEncode = str2;
                    }
                    map.put(C2881x.m3681b("003!ceehdi"), Base64.encodeToString(strEncode.getBytes("utf-8"), 2));
                    map.put(C2881x.m3681b("005hTchceXeVeh"), 1);
                    FlyLog.getInstance().m4628d("[LGSM] W l " + map, new Object[0]);
                    C2880w.m3666b(i10).m3997a(HashonHelper.fromHashMap(map));
                }
            }) && C2802aa.m3087b()) {
                FlyLog.getInstance().m4628d("[LGSM] SLR: U", new Object[0]);
                C2804ac.f3081b.execute(new c());
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                m3671b(this.f3452a, this.f3453b, this.f3454c, this.f3455d);
            } catch (Throwable th) {
                FlyLog.getInstance().m4645w(th);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* renamed from: b */
    public void m3670b() {
        if (this.f3447f.compareAndSet(false, true)) {
            FlyLog.getInstance().m4628d("[LGSM] Sd last", new Object[0]);
            C2804ac.f3081b.execute(new c());
        }
    }

    @NBSInstrumented
    /* renamed from: cn.fly.commons.w$c */
    public static class c implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        private c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
            } catch (Throwable th) {
                FlyLog.getInstance().m4629d(th);
            }
            if (!C2811c.m3271d()) {
                FlyLog.getInstance().m4628d("[LGSM] ULR Ck nt: FBDN", new Object[0]);
                NBSRunnableInstrumentation.sufRunMethod(this);
            } else {
                C2963DH.requester(FlySDK.getContext()).getDetailNetworkTypeForStatic().request(new C2963DH.DHResponder() { // from class: cn.fly.commons.w.c.1
                    @Override // cn.fly.tools.utils.C2963DH.DHResponder
                    public void onResponse(C2963DH.DHResponse dHResponse) {
                        if (!C2881x.m3681b("004dJcj_de").equals(dHResponse.getDetailNetworkTypeForStatic())) {
                            C2880w.m3661a().m3665a(new AbstractRunnableC3008i() { // from class: cn.fly.commons.w.c.1.1
                                @Override // cn.fly.tools.utils.AbstractRunnableC3008i
                                /* renamed from: a */
                                public void mo2871a() throws Throwable {
                                    FlyLog.getInstance().m4628d("[LGSM] UCLR", new Object[0]);
                                    C2880w.m3666b(1).m3996a(new b());
                                    C2880w.m3666b(4).m3996a(new b());
                                }
                            });
                        }
                    }
                });
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }
    }

    private C2880w() {
    }

    /* renamed from: a */
    public static synchronized C2880w m3661a() {
        try {
            if (f3443b == null) {
                f3443b = new C2880w();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f3443b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static C2918a m3666b(int i9) {
        return new C2918a(C2881x.m3681b("0056ckce7bf-di"), C2881x.m3681b("0056ckce7bf-di") + "-" + i9, 50);
    }

    /* renamed from: cn.fly.commons.w$b */
    public static class b implements C2918a.a {

        /* renamed from: a */
        ArrayList<HashMap<String, Object>> f3461a;

        /* renamed from: b */
        int f3462b;

        /* renamed from: c */
        String f3463c;

        private b() {
            this.f3461a = new ArrayList<>();
            this.f3462b = -1;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: b */
        private String m3674b(String str) throws Throwable {
            ByteArrayInputStream byteArrayInputStream;
            Throwable th;
            byte[] bytes;
            GZIPOutputStream gZIPOutputStream;
            Throwable th2;
            try {
                bytes = str.getBytes();
                byteArrayInputStream = new ByteArrayInputStream(bytes);
                try {
                    try {
                        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                        try {
                            gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
                            try {
                                byte[] bArr = new byte[1024];
                                while (true) {
                                    int i9 = byteArrayInputStream.read(bArr, 0, 1024);
                                    if (i9 == -1) {
                                        gZIPOutputStream.flush();
                                        C2875r.m3633a(gZIPOutputStream);
                                        byte[] byteArray = byteArrayOutputStream.toByteArray();
                                        byteArrayOutputStream.flush();
                                        String strEncodeToString = Base64.encodeToString(byteArray, 2);
                                        C2875r.m3633a(byteArrayOutputStream, byteArrayInputStream);
                                        return strEncodeToString;
                                    }
                                    gZIPOutputStream.write(bArr, 0, i9);
                                }
                            } catch (Throwable th3) {
                                th2 = th3;
                                C2875r.m3633a(gZIPOutputStream);
                                throw th2;
                            }
                        } catch (Throwable th4) {
                            gZIPOutputStream = null;
                            th2 = th4;
                        }
                    } catch (Throwable th5) {
                        th = th5;
                        bytes = null;
                        C2875r.m3633a(bytes, byteArrayInputStream);
                        throw th;
                    }
                } catch (Throwable th6) {
                    th = th6;
                    C2875r.m3633a(bytes, byteArrayInputStream);
                    throw th;
                }
            } catch (Throwable th7) {
                byteArrayInputStream = null;
                th = th7;
                bytes = null;
            }
        }

        @Override // cn.fly.tools.C2918a.a
        /* renamed from: a */
        public void mo3675a(String str) {
            FlyLog.getInstance().m4628d("[LGSM] ULL onRd " + str, new Object[0]);
            HashMap<String, Object> mapFromJson = HashonHelper.fromJson(str);
            try {
                this.f3462b = Integer.parseInt(String.valueOf(mapFromJson.get(C2881x.m3681b("010Jehcbdgfj3e?ciehchcj.d"))));
            } catch (Throwable unused) {
            }
            this.f3463c = (String) mapFromJson.get(C2881x.m3681b("0068ehcbdgebIcYdi"));
            this.f3461a.add(mapFromJson);
        }

        @Override // cn.fly.tools.C2918a.a
        /* renamed from: a */
        public boolean mo3676a(C2963DH.DHResponse dHResponse) {
            Object obj;
            FlyLog.getInstance().m4628d("[LGSM] ULL onUd", new Object[0]);
            HashMap<String, Object> mapM3673a = m3673a(dHResponse, this.f3462b, this.f3463c);
            mapM3673a.put(C2881x.m3681b("006ePciciceehdi"), this.f3461a);
            try {
                String strM3674b = m3674b(HashonHelper.fromHashMap(mapM3673a));
                this.f3461a.clear();
                HashMap<String, Object> map = new HashMap<>();
                map.put("m", strM3674b);
                NetworkHelper.NetworkTimeOut networkTimeOut = new NetworkHelper.NetworkTimeOut();
                networkTimeOut.readTimout = 10000;
                networkTimeOut.connectionTimeout = 10000;
                HashMap<String, String> map2 = new HashMap<>();
                map2.put(C2881x.m3681b("013*djeh]eGcigjddcbAedhIchBhFdb"), C2805ad.m3133e());
                map2.put(C2881x.m3681b("004Rcecjchcb"), dHResponse.getODH());
                String str = C2867j.m3556a().m3564a("el") + "/errlog";
                FlyLog.getInstance().m4628d("[LGSM] ULL onUd: Req", new Object[0]);
                String strHttpPostNew = new NetworkHelper().httpPostNew(str, map, map2, networkTimeOut);
                FlyLog.getInstance().m4628d("[LGSM] ULL onUd: " + String.format("Resp(%s): %s", str, strHttpPostNew), new Object[0]);
                obj = HashonHelper.fromJson(strHttpPostNew).get(C2881x.m3681b("006FehEhch(cfeh"));
            } catch (Throwable th) {
                FlyLog.getInstance().m4628d("[LGSM] ULL onUd: E", new Object[0]);
                FlyLog.getInstance().m4629d(th);
            }
            return (obj != null ? ((Integer) obj).intValue() : 0) == 200;
        }

        /* renamed from: a */
        private HashMap<String, Object> m3673a(C2963DH.DHResponse dHResponse, int i9, String str) {
            HashMap<String, Object> map = new HashMap<>();
            map.put(C2881x.m3681b("003%dgHeTdb"), C2874q.m3613a());
            map.put(C2881x.m3681b("0049cbcfchcb"), C2863f.m3520a((FlyProduct) null));
            map.put(C2881x.m3681b("004ifch"), Integer.valueOf(C2963DH.SyncMtd.getPlatformCode()));
            map.put(C2881x.m3681b("003=ehcbdg"), str);
            map.put(C2881x.m3681b("006'ehcbdgcc?e!ci"), Integer.valueOf(i9));
            map.put(C2881x.m3681b("007ciidc8ce2e"), dHResponse.getAppName());
            map.put(C2881x.m3681b("006ciii;dgdi"), C2963DH.SyncMtd.getPackageName());
            map.put(C2881x.m3681b("006ciiDccCeTci"), String.valueOf(C2963DH.SyncMtd.getAppVersion()));
            map.put(C2881x.m3681b("005$cecjcbDef"), C2963DH.SyncMtd.getModelForFly());
            if (C2811c.m3268c()) {
                map.put(C2881x.m3681b("0088cb5eTccch[be$chcb"), dHResponse.getDeviceKey());
            }
            map.put(C2881x.m3681b("006$ehdbehccZe^ci"), String.valueOf(C2963DH.SyncMtd.getOSVersionIntForFly()));
            map.put(C2881x.m3681b("011deh@efcjcidg;hTdbCie"), dHResponse.getDetailNetworkTypeForStatic());
            return map;
        }
    }

    /* renamed from: b */
    private void m3667b(int i9, String str) {
        Intent intent = new Intent();
        intent.setPackage(C2881x.m3681b("015bd4ckehEgc)ciFe3ehcbdgck0f2cjdi"));
        intent.putExtra(C2881x.m3681b("007icbCdg=cYdiXe"), FlySDK.getContext().getPackageName());
        intent.putExtra(C2881x.m3681b("008i7cichcjcich<hWdb"), i9);
        intent.putExtra("ver", FlySDK.SDK_VERSION_CODE);
        intent.putExtra(C2881x.m3681b("003^ceehdi"), m3663a(str));
        ReflectHelper.invokeInstanceMethod(FlySDK.getContextSafely(), C2881x.m3681b("0130eh)ed.cbeicicjKc4cbFbcNeh^h"), new Object[]{intent}, new Class[]{Intent.class}, 0);
    }

    /* renamed from: a */
    public void m3669a(int i9, String str, int i10, String str2) {
        FlyLog.getInstance().m4628d("[LGSM] Sd curr", new Object[0]);
        new a().m3672a(i10, i9, str, str2).run();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public boolean m3665a(final Runnable runnable) {
        if (this.f3444c == null) {
            File file = new File(FlySDK.getContext().getFilesDir(), C2881x.m3681b("0050ck=f-cj[bIdg"));
            this.f3444c = file;
            if (!file.exists()) {
                try {
                    this.f3444c.createNewFile();
                } catch (Throwable unused) {
                }
            }
        }
        return C2879v.m3657a(this.f3444c, new InterfaceC2878u() { // from class: cn.fly.commons.w.1
            @Override // cn.fly.commons.InterfaceC2878u
            /* renamed from: a */
            public boolean mo2946a(FileLocker fileLocker) {
                runnable.run();
                return false;
            }
        });
    }

    /* renamed from: a */
    public int m3668a(int i9, String str) {
        if (FlySDK.getContextSafely() == null) {
            return 0;
        }
        if (!f3442a) {
            if (this.f3449h.get() < 0) {
                return 0;
            }
            if (this.f3449h.getAndDecrement() > 0) {
                this.f3448g.add(new Pair<>(Integer.valueOf(i9), str));
                return 0;
            }
            this.f3448g.clear();
            return 0;
        }
        if (!this.f3448g.isEmpty()) {
            synchronized (this.f3448g) {
                try {
                    if (!this.f3448g.isEmpty()) {
                        for (Pair<Integer, String> pair : this.f3448g) {
                            m3667b(((Integer) pair.first).intValue(), (String) pair.second);
                        }
                        this.f3448g.clear();
                    }
                } finally {
                }
            }
        }
        m3667b(i9, str);
        return 0;
    }

    /* renamed from: a */
    private String m3663a(String str) {
        DataOutputStream dataOutputStream;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            byte[] bArrM3642c = C2875r.m3642c();
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                dataOutputStream = new DataOutputStream(byteArrayOutputStream);
                try {
                    byte[] bArrEncode = new FlyRSA(1024).encode(bArrM3642c, this.f3445d, this.f3446e);
                    dataOutputStream.writeInt(bArrEncode.length);
                    dataOutputStream.write(bArrEncode);
                    byte[] bArrAES128Encode = Data.AES128Encode(bArrM3642c, str.getBytes("utf-8"));
                    dataOutputStream.writeInt(bArrAES128Encode.length);
                    dataOutputStream.write(bArrAES128Encode);
                    dataOutputStream.flush();
                    C2875r.m3633a(dataOutputStream, byteArrayOutputStream);
                    return Base64.encodeToString(byteArrayOutputStream.toByteArray(), 2);
                } catch (Throwable th) {
                    th = th;
                    C2875r.m3633a(dataOutputStream, byteArrayOutputStream);
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                dataOutputStream = null;
            }
        } catch (Throwable th3) {
            FlyLog.getInstance().m4629d(th3);
            return null;
        }
    }
}
