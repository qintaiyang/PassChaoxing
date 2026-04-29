package cn.fly.commons;

import android.content.Intent;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Pair;
import cn.fly.FlySDK;
import cn.fly.tools.C2835a;
import cn.fly.tools.FlyLog;
import cn.fly.tools.network.NetworkHelper;
import cn.fly.tools.utils.DH;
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
public class C2797w {

    /* renamed from: a */
    public static volatile boolean f3200a;

    /* renamed from: b */
    private static C2797w f3201b;

    /* renamed from: c */
    private File f3202c;

    /* renamed from: f */
    private final AtomicBoolean f3205f = new AtomicBoolean(false);

    /* renamed from: g */
    private volatile List<Pair<Integer, String>> f3206g = new ArrayList();

    /* renamed from: h */
    private AtomicInteger f3207h = new AtomicInteger(100);

    /* renamed from: d */
    private BigInteger f3203d = new BigInteger("f53c224aefb38daa0825c1b8ea691b16d2e16db10880548afddd780c6670a091a11dafa954ea4a9483797fda1045d2693a08daa48cf9cedce1e8733b857304cb", 16);

    /* renamed from: e */
    private BigInteger f3204e = new BigInteger("27749621e6ca022469645faed16e8261acf6af822467382d55c24bb9bc02356ab16e76ddc799dc8ba6b4f110411996eeb63505c9dcf969d3fc085d712f0f1a9713b67aa1128d7cc41bda363afb0ec7ade60e542a4e22869395331cc0096de412034551e98bb2629ae1b7168b8bc82006d064ab335d8567283e70beb6a49e9423", 16);

    @NBSInstrumented
    /* renamed from: cn.fly.commons.w$a */
    public static class a implements Runnable {

        /* renamed from: a */
        private int f3210a;

        /* renamed from: b */
        private int f3211b;

        /* renamed from: c */
        private String f3212c;

        /* renamed from: d */
        private String f3213d;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        private a() {
        }

        /* renamed from: a */
        public a m3401a(int i2, int i3, String str, String str2) {
            this.f3210a = i2;
            this.f3211b = i3;
            this.f3212c = str;
            this.f3213d = str2;
            return this;
        }

        /* renamed from: b */
        private void m3400b(final int i2, final int i3, final String str, final String str2) {
            FlyLog.getInstance().d("[LGSM] SLR: onL", new Object[0]);
            if (C2797w.m3390a().m3394a((Runnable) new cn.fly.tools.utils.i() { // from class: cn.fly.commons.w.a.1
                /* renamed from: a */
                public void m3402a() throws Throwable {
                    FlyLog.getInstance().d("[LGSM] SLR: Ins", new Object[0]);
                    HashMap map = new HashMap();
                    map.put(C2798x.m3412b("0103ehcbdgfjEe9ciehchcj$d"), Integer.valueOf(i2));
                    map.put(C2798x.m3412b("006Eehcbdgeb@c3di"), str);
                    map.put(C2798x.m3412b("004hOdb-ie"), Integer.valueOf(i3));
                    map.put(C2798x.m3412b("005e@ciciJch"), Long.valueOf(System.currentTimeMillis()));
                    String strEncode = URLEncoder.encode(str2);
                    if (TextUtils.isEmpty(strEncode)) {
                        strEncode = str2;
                    }
                    map.put(C2798x.m3412b("003!ceehdi"), Base64.encodeToString(strEncode.getBytes("utf-8"), 2));
                    map.put(C2798x.m3412b("005hTchceXeVeh"), 1);
                    FlyLog.getInstance().d("[LGSM] W l " + map, new Object[0]);
                    C2797w.m3395b(i3).m3812a(HashonHelper.fromHashMap(map));
                }
            }) && C2719aa.m2790b()) {
                FlyLog.getInstance().d("[LGSM] SLR: U", new Object[0]);
                C2721ac.f2839b.execute(new c());
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                m3400b(this.f3210a, this.f3211b, this.f3212c, this.f3213d);
            } catch (Throwable th) {
                FlyLog.getInstance().w(th);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* renamed from: b */
    public void m3399b() {
        if (this.f3205f.compareAndSet(false, true)) {
            FlyLog.getInstance().d("[LGSM] Sd last", new Object[0]);
            C2721ac.f2839b.execute(new c());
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
                FlyLog.getInstance().d(th);
            }
            if (!C2728c.m2983d()) {
                FlyLog.getInstance().d("[LGSM] ULR Ck nt: FBDN", new Object[0]);
                NBSRunnableInstrumentation.sufRunMethod(this);
            } else {
                DH.requester(FlySDK.getContext()).getDetailNetworkTypeForStatic().request(new DH.DHResponder() { // from class: cn.fly.commons.w.c.1
                    public void onResponse(DH.DHResponse dHResponse) {
                        if (!C2798x.m3412b("004dJcj_de").equals(dHResponse.getDetailNetworkTypeForStatic())) {
                            C2797w.m3390a().m3394a((Runnable) new cn.fly.tools.utils.i() { // from class: cn.fly.commons.w.c.1.1
                                /* renamed from: a */
                                public void m3407a() throws Throwable {
                                    FlyLog.getInstance().d("[LGSM] UCLR", new Object[0]);
                                    C2797w.m3395b(1).m3811a(new b());
                                    C2797w.m3395b(4).m3811a(new b());
                                }
                            });
                        }
                    }
                });
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }
    }

    private C2797w() {
    }

    /* renamed from: a */
    public static synchronized C2797w m3390a() {
        try {
            if (f3201b == null) {
                f3201b = new C2797w();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f3201b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static C2835a m3395b(int i2) {
        return new C2835a(C2798x.m3412b("0056ckce7bf-di"), C2798x.m3412b("0056ckce7bf-di") + "-" + i2, 50);
    }

    /* renamed from: cn.fly.commons.w$b */
    public static class b implements C2835a.a {

        /* renamed from: a */
        ArrayList<HashMap<String, Object>> f3219a;

        /* renamed from: b */
        int f3220b;

        /* renamed from: c */
        String f3221c;

        private b() {
            this.f3219a = new ArrayList<>();
            this.f3220b = -1;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: b */
        private String m3404b(String str) throws Throwable {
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
                                    int i2 = byteArrayInputStream.read(bArr, 0, 1024);
                                    if (i2 == -1) {
                                        gZIPOutputStream.flush();
                                        C2792r.m3361a(gZIPOutputStream);
                                        byte[] byteArray = byteArrayOutputStream.toByteArray();
                                        byteArrayOutputStream.flush();
                                        String strEncodeToString = Base64.encodeToString(byteArray, 2);
                                        C2792r.m3361a(byteArrayOutputStream, byteArrayInputStream);
                                        return strEncodeToString;
                                    }
                                    gZIPOutputStream.write(bArr, 0, i2);
                                }
                            } catch (Throwable th3) {
                                th2 = th3;
                                C2792r.m3361a(gZIPOutputStream);
                                throw th2;
                            }
                        } catch (Throwable th4) {
                            gZIPOutputStream = null;
                            th2 = th4;
                        }
                    } catch (Throwable th5) {
                        th = th5;
                        bytes = null;
                        C2792r.m3361a(bytes, byteArrayInputStream);
                        throw th;
                    }
                } catch (Throwable th6) {
                    th = th6;
                    C2792r.m3361a(bytes, byteArrayInputStream);
                    throw th;
                }
            } catch (Throwable th7) {
                byteArrayInputStream = null;
                th = th7;
                bytes = null;
            }
        }

        @Override // cn.fly.tools.C2835a.a
        /* renamed from: a */
        public void mo3405a(String str) {
            FlyLog.getInstance().d("[LGSM] ULL onRd " + str, new Object[0]);
            HashMap<String, Object> mapFromJson = HashonHelper.fromJson(str);
            try {
                this.f3220b = Integer.parseInt(String.valueOf(mapFromJson.get(C2798x.m3412b("010Jehcbdgfj3e?ciehchcj.d"))));
            } catch (Throwable unused) {
            }
            this.f3221c = (String) mapFromJson.get(C2798x.m3412b("0068ehcbdgebIcYdi"));
            this.f3219a.add(mapFromJson);
        }

        @Override // cn.fly.tools.C2835a.a
        /* renamed from: a */
        public boolean mo3406a(DH.DHResponse dHResponse) {
            Object obj;
            FlyLog.getInstance().d("[LGSM] ULL onUd", new Object[0]);
            HashMap<String, Object> mapM3403a = m3403a(dHResponse, this.f3220b, this.f3221c);
            mapM3403a.put(C2798x.m3412b("006ePciciceehdi"), this.f3219a);
            try {
                String strM3404b = m3404b(HashonHelper.fromHashMap(mapM3403a));
                this.f3219a.clear();
                HashMap map = new HashMap();
                map.put("m", strM3404b);
                NetworkHelper.NetworkTimeOut networkTimeOut = new NetworkHelper.NetworkTimeOut();
                networkTimeOut.readTimout = 10000;
                networkTimeOut.connectionTimeout = 10000;
                HashMap map2 = new HashMap();
                map2.put(C2798x.m3412b("013*djeh]eGcigjddcbAedhIchBhFdb"), C2722ad.m2838e());
                map2.put(C2798x.m3412b("004Rcecjchcb"), dHResponse.getODH());
                String str = C2784j.m3284a().m3292a("el") + "/errlog";
                FlyLog.getInstance().d("[LGSM] ULL onUd: Req", new Object[0]);
                String strHttpPostNew = new NetworkHelper().httpPostNew(str, map, map2, networkTimeOut);
                FlyLog.getInstance().d("[LGSM] ULL onUd: " + String.format("Resp(%s): %s", str, strHttpPostNew), new Object[0]);
                obj = HashonHelper.fromJson(strHttpPostNew).get(C2798x.m3412b("006FehEhch(cfeh"));
            } catch (Throwable th) {
                FlyLog.getInstance().d("[LGSM] ULL onUd: E", new Object[0]);
                FlyLog.getInstance().d(th);
            }
            return (obj != null ? ((Integer) obj).intValue() : 0) == 200;
        }

        /* renamed from: a */
        private HashMap<String, Object> m3403a(DH.DHResponse dHResponse, int i2, String str) {
            HashMap<String, Object> map = new HashMap<>();
            map.put(C2798x.m3412b("003%dgHeTdb"), C2791q.m3341a());
            map.put(C2798x.m3412b("0049cbcfchcb"), C2780f.m3241a((FlyProduct) null));
            map.put(C2798x.m3412b("004ifch"), Integer.valueOf(DH.SyncMtd.getPlatformCode()));
            map.put(C2798x.m3412b("003=ehcbdg"), str);
            map.put(C2798x.m3412b("006'ehcbdgcc?e!ci"), Integer.valueOf(i2));
            map.put(C2798x.m3412b("007ciidc8ce2e"), dHResponse.getAppName());
            map.put(C2798x.m3412b("006ciii;dgdi"), DH.SyncMtd.getPackageName());
            map.put(C2798x.m3412b("006ciiDccCeTci"), String.valueOf(DH.SyncMtd.getAppVersion()));
            map.put(C2798x.m3412b("005$cecjcbDef"), DH.SyncMtd.getModelForFly());
            if (C2728c.m2980c()) {
                map.put(C2798x.m3412b("0088cb5eTccch[be$chcb"), dHResponse.getDeviceKey());
            }
            map.put(C2798x.m3412b("006$ehdbehccZe^ci"), String.valueOf(DH.SyncMtd.getOSVersionIntForFly()));
            map.put(C2798x.m3412b("011deh@efcjcidg;hTdbCie"), dHResponse.getDetailNetworkTypeForStatic());
            return map;
        }
    }

    /* renamed from: b */
    private void m3396b(int i2, String str) {
        Intent intent = new Intent();
        intent.setPackage(C2798x.m3412b("015bd4ckehEgc)ciFe3ehcbdgck0f2cjdi"));
        intent.putExtra(C2798x.m3412b("007icbCdg=cYdiXe"), FlySDK.getContext().getPackageName());
        intent.putExtra(C2798x.m3412b("008i7cichcjcich<hWdb"), i2);
        intent.putExtra("ver", FlySDK.SDK_VERSION_CODE);
        intent.putExtra(C2798x.m3412b("003^ceehdi"), m3392a(str));
        ReflectHelper.invokeInstanceMethod(FlySDK.getContextSafely(), C2798x.m3412b("0130eh)ed.cbeicicjKc4cbFbcNeh^h"), new Object[]{intent}, new Class[]{Intent.class}, 0);
    }

    /* renamed from: a */
    public void m3398a(int i2, String str, int i3, String str2) {
        FlyLog.getInstance().d("[LGSM] Sd curr", new Object[0]);
        new a().m3401a(i3, i2, str, str2).run();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public boolean m3394a(final Runnable runnable) {
        if (this.f3202c == null) {
            File file = new File(FlySDK.getContext().getFilesDir(), C2798x.m3412b("0050ck=f-cj[bIdg"));
            this.f3202c = file;
            if (!file.exists()) {
                try {
                    this.f3202c.createNewFile();
                } catch (Throwable unused) {
                }
            }
        }
        return C2796v.m3386a(this.f3202c, new InterfaceC2795u() { // from class: cn.fly.commons.w.1
            @Override // cn.fly.commons.InterfaceC2795u
            /* renamed from: a */
            public boolean mo2641a(FileLocker fileLocker) {
                runnable.run();
                return false;
            }
        });
    }

    /* renamed from: a */
    public int m3397a(int i2, String str) {
        if (FlySDK.getContextSafely() == null) {
            return 0;
        }
        if (!f3200a) {
            if (this.f3207h.get() < 0) {
                return 0;
            }
            if (this.f3207h.getAndDecrement() > 0) {
                this.f3206g.add(new Pair<>(Integer.valueOf(i2), str));
                return 0;
            }
            this.f3206g.clear();
            return 0;
        }
        if (!this.f3206g.isEmpty()) {
            synchronized (this.f3206g) {
                try {
                    if (!this.f3206g.isEmpty()) {
                        for (Pair<Integer, String> pair : this.f3206g) {
                            m3396b(((Integer) pair.first).intValue(), (String) pair.second);
                        }
                        this.f3206g.clear();
                    }
                } finally {
                }
            }
        }
        m3396b(i2, str);
        return 0;
    }

    /* renamed from: a */
    private String m3392a(String str) {
        DataOutputStream dataOutputStream;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            byte[] bArrM3370c = C2792r.m3370c();
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                dataOutputStream = new DataOutputStream(byteArrayOutputStream);
                try {
                    byte[] bArrEncode = new FlyRSA(1024).encode(bArrM3370c, this.f3203d, this.f3204e);
                    dataOutputStream.writeInt(bArrEncode.length);
                    dataOutputStream.write(bArrEncode);
                    byte[] bArrAES128Encode = Data.AES128Encode(bArrM3370c, str.getBytes("utf-8"));
                    dataOutputStream.writeInt(bArrAES128Encode.length);
                    dataOutputStream.write(bArrAES128Encode);
                    dataOutputStream.flush();
                    C2792r.m3361a(dataOutputStream, byteArrayOutputStream);
                    return Base64.encodeToString(byteArrayOutputStream.toByteArray(), 2);
                } catch (Throwable th) {
                    th = th;
                    C2792r.m3361a(dataOutputStream, byteArrayOutputStream);
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                dataOutputStream = null;
            }
        } catch (Throwable th3) {
            FlyLog.getInstance().d(th3);
            return null;
        }
    }
}
