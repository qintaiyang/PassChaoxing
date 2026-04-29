package cn.fly.commons;

import android.content.Intent;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Pair;
import cn.fly.FlySDK;
import cn.fly.tools.C3434a;
import cn.fly.tools.FlyLog;
import cn.fly.tools.network.NetworkHelper;
import cn.fly.tools.utils.AbstractRunnableC3524i;
import cn.fly.tools.utils.C3479DH;
import cn.fly.tools.utils.Data;
import cn.fly.tools.utils.FileLocker;
import cn.fly.tools.utils.FlyRSA;
import cn.fly.tools.utils.HashonHelper;
import cn.fly.tools.utils.ReflectHelper;
import com.networkbench.agent.impl.NBSSpanMetricUnit;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.xiaomi.mipush.sdk.Constants;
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
public class C3396w {

    /* renamed from: a */
    public static volatile boolean f5149a;

    /* renamed from: b */
    private static C3396w f5150b;

    /* renamed from: c */
    private File f5151c;

    /* renamed from: f */
    private final AtomicBoolean f5154f = new AtomicBoolean(false);

    /* renamed from: g */
    private volatile List<Pair<Integer, String>> f5155g = new ArrayList();

    /* renamed from: h */
    private AtomicInteger f5156h = new AtomicInteger(100);

    /* renamed from: d */
    private BigInteger f5152d = new BigInteger("f53c224aefb38daa0825c1b8ea691b16d2e16db10880548afddd780c6670a091a11dafa954ea4a9483797fda1045d2693a08daa48cf9cedce1e8733b857304cb", 16);

    /* renamed from: e */
    private BigInteger f5153e = new BigInteger("27749621e6ca022469645faed16e8261acf6af822467382d55c24bb9bc02356ab16e76ddc799dc8ba6b4f110411996eeb63505c9dcf969d3fc085d712f0f1a9713b67aa1128d7cc41bda363afb0ec7ade60e542a4e22869395331cc0096de412034551e98bb2629ae1b7168b8bc82006d064ab335d8567283e70beb6a49e9423", 16);

    @NBSInstrumented
    /* renamed from: cn.fly.commons.w$a */
    public static class a implements Runnable {

        /* renamed from: a */
        private int f5159a;

        /* renamed from: b */
        private int f5160b;

        /* renamed from: c */
        private String f5161c;

        /* renamed from: d */
        private String f5162d;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        private a() {
        }

        /* renamed from: a */
        public a m6963a(int i11, int i12, String str, String str2) {
            this.f5159a = i11;
            this.f5160b = i12;
            this.f5161c = str;
            this.f5162d = str2;
            return this;
        }

        /* renamed from: b */
        private void m6962b(final int i11, final int i12, final String str, final String str2) {
            FlyLog.getInstance().m7919d("[LGSM] SLR: onL", new Object[0]);
            if (C3396w.m6952a().m6956a(new AbstractRunnableC3524i() { // from class: cn.fly.commons.w.a.1
                @Override // cn.fly.tools.utils.AbstractRunnableC3524i
                /* renamed from: a */
                public void mo6162a() throws Throwable {
                    FlyLog.getInstance().m7919d("[LGSM] SLR: Ins", new Object[0]);
                    HashMap map = new HashMap();
                    map.put(C3397x.m6972b("0103ehcbdgfjEe9ciehchcj$d"), Integer.valueOf(i11));
                    map.put(C3397x.m6972b("006Eehcbdgeb@c3di"), str);
                    map.put(C3397x.m6972b("004hOdb-ie"), Integer.valueOf(i12));
                    map.put(C3397x.m6972b("005e@ciciJch"), Long.valueOf(System.currentTimeMillis()));
                    String strEncode = URLEncoder.encode(str2);
                    if (TextUtils.isEmpty(strEncode)) {
                        strEncode = str2;
                    }
                    map.put(C3397x.m6972b("003!ceehdi"), Base64.encodeToString(strEncode.getBytes("utf-8"), 2));
                    map.put(C3397x.m6972b("005hTchceXeVeh"), 1);
                    FlyLog.getInstance().m7919d("[LGSM] W l " + map, new Object[0]);
                    C3396w.m6957b(i12).m7288a(HashonHelper.fromHashMap(map));
                }
            }) && C3318aa.m6378b()) {
                FlyLog.getInstance().m7919d("[LGSM] SLR: U", new Object[0]);
                C3320ac.f4788b.execute(new c());
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                m6962b(this.f5159a, this.f5160b, this.f5161c, this.f5162d);
            } catch (Throwable th2) {
                FlyLog.getInstance().m7936w(th2);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* renamed from: b */
    public void m6961b() {
        if (this.f5154f.compareAndSet(false, true)) {
            FlyLog.getInstance().m7919d("[LGSM] Sd last", new Object[0]);
            C3320ac.f4788b.execute(new c());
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
            } catch (Throwable th2) {
                FlyLog.getInstance().m7920d(th2);
            }
            if (!C3327c.m6562d()) {
                FlyLog.getInstance().m7919d("[LGSM] ULR Ck nt: FBDN", new Object[0]);
                NBSRunnableInstrumentation.sufRunMethod(this);
            } else {
                C3479DH.requester(FlySDK.getContext()).getDetailNetworkTypeForStatic().request(new C3479DH.DHResponder() { // from class: cn.fly.commons.w.c.1
                    @Override // cn.fly.tools.utils.C3479DH.DHResponder
                    public void onResponse(C3479DH.DHResponse dHResponse) {
                        if (!C3397x.m6972b("004dJcj_de").equals(dHResponse.getDetailNetworkTypeForStatic())) {
                            C3396w.m6952a().m6956a(new AbstractRunnableC3524i() { // from class: cn.fly.commons.w.c.1.1
                                @Override // cn.fly.tools.utils.AbstractRunnableC3524i
                                /* renamed from: a */
                                public void mo6162a() throws Throwable {
                                    FlyLog.getInstance().m7919d("[LGSM] UCLR", new Object[0]);
                                    C3396w.m6957b(1).m7287a(new b());
                                    C3396w.m6957b(4).m7287a(new b());
                                }
                            });
                        }
                    }
                });
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }
    }

    private C3396w() {
    }

    /* renamed from: a */
    public static synchronized C3396w m6952a() {
        try {
            if (f5150b == null) {
                f5150b = new C3396w();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f5150b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static C3434a m6957b(int i11) {
        return new C3434a(C3397x.m6972b("0056ckce7bf-di"), C3397x.m6972b("0056ckce7bf-di") + Constants.ACCEPT_TIME_SEPARATOR_SERVER + i11, 50);
    }

    /* renamed from: cn.fly.commons.w$b */
    public static class b implements C3434a.a {

        /* renamed from: a */
        ArrayList<HashMap<String, Object>> f5168a;

        /* renamed from: b */
        int f5169b;

        /* renamed from: c */
        String f5170c;

        private b() {
            this.f5168a = new ArrayList<>();
            this.f5169b = -1;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: b */
        private String m6965b(String str) throws Throwable {
            ByteArrayInputStream byteArrayInputStream;
            Throwable th2;
            byte[] bytes;
            GZIPOutputStream gZIPOutputStream;
            Throwable th3;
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
                                    int i11 = byteArrayInputStream.read(bArr, 0, 1024);
                                    if (i11 == -1) {
                                        gZIPOutputStream.flush();
                                        C3391r.m6924a(gZIPOutputStream);
                                        byte[] byteArray = byteArrayOutputStream.toByteArray();
                                        byteArrayOutputStream.flush();
                                        String strEncodeToString = Base64.encodeToString(byteArray, 2);
                                        C3391r.m6924a(byteArrayOutputStream, byteArrayInputStream);
                                        return strEncodeToString;
                                    }
                                    gZIPOutputStream.write(bArr, 0, i11);
                                }
                            } catch (Throwable th4) {
                                th3 = th4;
                                C3391r.m6924a(gZIPOutputStream);
                                throw th3;
                            }
                        } catch (Throwable th5) {
                            gZIPOutputStream = null;
                            th3 = th5;
                        }
                    } catch (Throwable th6) {
                        th2 = th6;
                        bytes = null;
                        C3391r.m6924a(bytes, byteArrayInputStream);
                        throw th2;
                    }
                } catch (Throwable th7) {
                    th2 = th7;
                    C3391r.m6924a(bytes, byteArrayInputStream);
                    throw th2;
                }
            } catch (Throwable th8) {
                byteArrayInputStream = null;
                th2 = th8;
                bytes = null;
            }
        }

        @Override // cn.fly.tools.C3434a.a
        /* renamed from: a */
        public void mo6966a(String str) {
            FlyLog.getInstance().m7919d("[LGSM] ULL onRd " + str, new Object[0]);
            HashMap<String, Object> mapFromJson = HashonHelper.fromJson(str);
            try {
                this.f5169b = Integer.parseInt(String.valueOf(mapFromJson.get(C3397x.m6972b("010Jehcbdgfj3e?ciehchcj.d"))));
            } catch (Throwable unused) {
            }
            this.f5170c = (String) mapFromJson.get(C3397x.m6972b("0068ehcbdgebIcYdi"));
            this.f5168a.add(mapFromJson);
        }

        @Override // cn.fly.tools.C3434a.a
        /* renamed from: a */
        public boolean mo6967a(C3479DH.DHResponse dHResponse) {
            Object obj;
            FlyLog.getInstance().m7919d("[LGSM] ULL onUd", new Object[0]);
            HashMap<String, Object> mapM6964a = m6964a(dHResponse, this.f5169b, this.f5170c);
            mapM6964a.put(C3397x.m6972b("006ePciciceehdi"), this.f5168a);
            try {
                String strM6965b = m6965b(HashonHelper.fromHashMap(mapM6964a));
                this.f5168a.clear();
                HashMap<String, Object> map = new HashMap<>();
                map.put(NBSSpanMetricUnit.Minute, strM6965b);
                NetworkHelper.NetworkTimeOut networkTimeOut = new NetworkHelper.NetworkTimeOut();
                networkTimeOut.readTimout = 10000;
                networkTimeOut.connectionTimeout = 10000;
                HashMap<String, String> map2 = new HashMap<>();
                map2.put(C3397x.m6972b("013*djeh]eGcigjddcbAedhIchBhFdb"), C3321ad.m6424e());
                map2.put(C3397x.m6972b("004Rcecjchcb"), dHResponse.getODH());
                String str = C3383j.m6847a().m6855a("el") + "/errlog";
                FlyLog.getInstance().m7919d("[LGSM] ULL onUd: Req", new Object[0]);
                String strHttpPostNew = new NetworkHelper().httpPostNew(str, map, map2, networkTimeOut);
                FlyLog.getInstance().m7919d("[LGSM] ULL onUd: " + String.format("Resp(%s): %s", str, strHttpPostNew), new Object[0]);
                obj = HashonHelper.fromJson(strHttpPostNew).get(C3397x.m6972b("006FehEhch(cfeh"));
            } catch (Throwable th2) {
                FlyLog.getInstance().m7919d("[LGSM] ULL onUd: E", new Object[0]);
                FlyLog.getInstance().m7920d(th2);
            }
            return (obj != null ? ((Integer) obj).intValue() : 0) == 200;
        }

        /* renamed from: a */
        private HashMap<String, Object> m6964a(C3479DH.DHResponse dHResponse, int i11, String str) {
            HashMap<String, Object> map = new HashMap<>();
            map.put(C3397x.m6972b("003%dgHeTdb"), C3390q.m6904a());
            map.put(C3397x.m6972b("0049cbcfchcb"), C3379f.m6811a((FlyProduct) null));
            map.put(C3397x.m6972b("004ifch"), Integer.valueOf(C3479DH.SyncMtd.getPlatformCode()));
            map.put(C3397x.m6972b("003=ehcbdg"), str);
            map.put(C3397x.m6972b("006'ehcbdgcc?e!ci"), Integer.valueOf(i11));
            map.put(C3397x.m6972b("007ciidc8ce2e"), dHResponse.getAppName());
            map.put(C3397x.m6972b("006ciii;dgdi"), C3479DH.SyncMtd.getPackageName());
            map.put(C3397x.m6972b("006ciiDccCeTci"), String.valueOf(C3479DH.SyncMtd.getAppVersion()));
            map.put(C3397x.m6972b("005$cecjcbDef"), C3479DH.SyncMtd.getModelForFly());
            if (C3327c.m6559c()) {
                map.put(C3397x.m6972b("0088cb5eTccch[be$chcb"), dHResponse.getDeviceKey());
            }
            map.put(C3397x.m6972b("006$ehdbehccZe^ci"), String.valueOf(C3479DH.SyncMtd.getOSVersionIntForFly()));
            map.put(C3397x.m6972b("011deh@efcjcidg;hTdbCie"), dHResponse.getDetailNetworkTypeForStatic());
            return map;
        }
    }

    /* renamed from: b */
    private void m6958b(int i11, String str) {
        Intent intent = new Intent();
        intent.setPackage(C3397x.m6972b("015bd4ckehEgc)ciFe3ehcbdgck0f2cjdi"));
        intent.putExtra(C3397x.m6972b("007icbCdg=cYdiXe"), FlySDK.getContext().getPackageName());
        intent.putExtra(C3397x.m6972b("008i7cichcjcich<hWdb"), i11);
        intent.putExtra("ver", FlySDK.SDK_VERSION_CODE);
        intent.putExtra(C3397x.m6972b("003^ceehdi"), m6954a(str));
        ReflectHelper.invokeInstanceMethod(FlySDK.getContextSafely(), C3397x.m6972b("0130eh)ed.cbeicicjKc4cbFbcNeh^h"), new Object[]{intent}, new Class[]{Intent.class}, 0);
    }

    /* renamed from: a */
    public void m6960a(int i11, String str, int i12, String str2) {
        FlyLog.getInstance().m7919d("[LGSM] Sd curr", new Object[0]);
        new a().m6963a(i12, i11, str, str2).run();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public boolean m6956a(final Runnable runnable) {
        if (this.f5151c == null) {
            File file = new File(FlySDK.getContext().getFilesDir(), C3397x.m6972b("0050ck=f-cj[bIdg"));
            this.f5151c = file;
            if (!file.exists()) {
                try {
                    this.f5151c.createNewFile();
                } catch (Throwable unused) {
                }
            }
        }
        return C3395v.m6948a(this.f5151c, new InterfaceC3394u() { // from class: cn.fly.commons.w.1
            @Override // cn.fly.commons.InterfaceC3394u
            /* renamed from: a */
            public boolean mo6237a(FileLocker fileLocker) {
                runnable.run();
                return false;
            }
        });
    }

    /* renamed from: a */
    public int m6959a(int i11, String str) {
        if (FlySDK.getContextSafely() == null) {
            return 0;
        }
        if (!f5149a) {
            if (this.f5156h.get() < 0) {
                return 0;
            }
            if (this.f5156h.getAndDecrement() > 0) {
                this.f5155g.add(new Pair<>(Integer.valueOf(i11), str));
                return 0;
            }
            this.f5155g.clear();
            return 0;
        }
        if (!this.f5155g.isEmpty()) {
            synchronized (this.f5155g) {
                try {
                    if (!this.f5155g.isEmpty()) {
                        for (Pair<Integer, String> pair : this.f5155g) {
                            m6958b(((Integer) pair.first).intValue(), (String) pair.second);
                        }
                        this.f5155g.clear();
                    }
                } finally {
                }
            }
        }
        m6958b(i11, str);
        return 0;
    }

    /* renamed from: a */
    private String m6954a(String str) {
        DataOutputStream dataOutputStream;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            byte[] bArrM6933c = C3391r.m6933c();
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                dataOutputStream = new DataOutputStream(byteArrayOutputStream);
                try {
                    byte[] bArrEncode = new FlyRSA(1024).encode(bArrM6933c, this.f5152d, this.f5153e);
                    dataOutputStream.writeInt(bArrEncode.length);
                    dataOutputStream.write(bArrEncode);
                    byte[] bArrAES128Encode = Data.AES128Encode(bArrM6933c, str.getBytes("utf-8"));
                    dataOutputStream.writeInt(bArrAES128Encode.length);
                    dataOutputStream.write(bArrAES128Encode);
                    dataOutputStream.flush();
                    C3391r.m6924a(dataOutputStream, byteArrayOutputStream);
                    return Base64.encodeToString(byteArrayOutputStream.toByteArray(), 2);
                } catch (Throwable th2) {
                    th = th2;
                    C3391r.m6924a(dataOutputStream, byteArrayOutputStream);
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                dataOutputStream = null;
            }
        } catch (Throwable th4) {
            FlyLog.getInstance().m7920d(th4);
            return null;
        }
    }
}
