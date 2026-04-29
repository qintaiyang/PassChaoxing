package cn.fly.tools.p053b;

import android.content.Context;
import android.text.TextUtils;
import cn.fly.FlySDK;
import cn.fly.commons.C2804ac;
import cn.fly.commons.C2806ae;
import cn.fly.commons.C2811c;
import cn.fly.commons.C2865h;
import cn.fly.commons.C2871n;
import cn.fly.commons.C2875r;
import cn.fly.commons.p046cc.C2831a;
import cn.fly.tools.FlyLog;
import cn.fly.tools.log.NLog;
import cn.fly.tools.network.NetworkHelper;
import cn.fly.tools.p054c.C2948a;
import cn.fly.tools.utils.C2963DH;
import cn.fly.tools.utils.Data;
import cn.fly.tools.utils.HashonHelper;
import cn.fly.tools.utils.ResHelper;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.io.File;
import java.io.FileOutputStream;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: cn.fly.tools.b.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C2934d {

    /* renamed from: a */
    private static C2934d f3952a;

    /* renamed from: d */
    private static volatile boolean f3953d;

    /* renamed from: b */
    private Context f3954b;

    /* renamed from: c */
    private HashMap<String, Object> f3955c;

    /* renamed from: g */
    private volatile File f3958g;

    /* renamed from: k */
    private long f3962k;

    /* renamed from: l */
    private long f3963l;

    /* renamed from: m */
    private long f3964m;

    /* renamed from: e */
    private final byte[] f3956e = new byte[0];

    /* renamed from: f */
    private AtomicBoolean f3957f = new AtomicBoolean(false);

    /* renamed from: h */
    private ConcurrentLinkedQueue<CountDownLatch> f3959h = new ConcurrentLinkedQueue<>();

    /* renamed from: i */
    private volatile String f3960i = null;

    /* renamed from: j */
    private volatile int f3961j = -1;

    /* renamed from: e */
    private String m4443e() {
        try {
            String str = (String) C2811c.m3256b(C2871n.m3606a("002+dgdg"), null);
            return str == null ? (String) C2811c.m3256b(C2871n.m3606a("009LdgddbhcjdebgNgaf"), null) : str;
        } catch (Throwable th) {
            FlyLog.getInstance().m4629d(th);
            return null;
        }
    }

    private C2934d(Context context) {
        this.f3954b = context;
    }

    /* renamed from: c */
    public static boolean m4439c() {
        return f3953d;
    }

    /* renamed from: d */
    public CountDownLatch m4453d() {
        ConcurrentLinkedQueue<CountDownLatch> concurrentLinkedQueue = this.f3959h;
        if (concurrentLinkedQueue == null || concurrentLinkedQueue.isEmpty()) {
            return null;
        }
        return this.f3959h.peek();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public String m4438c(String str) {
        String[] strArrSplit;
        if (TextUtils.isEmpty(str) || (strArrSplit = str.split("#")) == null || strArrSplit.length != 2) {
            return null;
        }
        return strArrSplit[1];
    }

    /* renamed from: b */
    public int m4452b() {
        return this.f3961j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public String m4433b(String str) {
        String[] strArrSplit;
        if (TextUtils.isEmpty(str) || (strArrSplit = str.split("#")) == null || strArrSplit.length != 2) {
            return null;
        }
        return strArrSplit[0];
    }

    /* renamed from: d */
    private void m4442d(String str) {
        File dataCacheFile = ResHelper.getDataCacheFile(this.f3954b, str);
        if (!dataCacheFile.exists() || dataCacheFile.length() <= 0) {
            return;
        }
        dataCacheFile.delete();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public boolean m4445e(String str) {
        return (TextUtils.isEmpty(m4433b(str)) || TextUtils.isEmpty(m4438c(str))) ? false : true;
    }

    /* renamed from: a */
    public static C2934d m4421a(Context context) {
        if (f3952a == null) {
            synchronized (C2934d.class) {
                try {
                    if (f3952a == null) {
                        f3952a = new C2934d(context);
                    }
                } finally {
                }
            }
        }
        return f3952a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public File m4431b(File file, String str) {
        if (!file.exists()) {
            file.mkdirs();
        }
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        m4442d(str);
        return new File(file, str);
    }

    /* renamed from: a */
    public final CountDownLatch m4449a() {
        return m4450a(m4443e());
    }

    /* renamed from: a */
    public void m4451a(int i9) {
        this.f3961j = i9;
    }

    /* renamed from: a */
    public final CountDownLatch m4450a(final String str) {
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        FlyLog.getInstance().m4628d("dhs ofr: " + countDownLatch, new Object[0]);
        this.f3959h.offer(countDownLatch);
        C2804ac.f3083d.execute(new Runnable() { // from class: cn.fly.tools.b.d.1
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                long j9;
                C2865h c2865hM3527a;
                Throwable th;
                StringBuilder sb;
                File file;
                String str2;
                NBSRunnableInstrumentation.preRunMethod(this);
                synchronized (C2934d.this.f3956e) {
                    try {
                        C2948a.f4086c.set(Boolean.TRUE);
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        try {
                            FlyLog.getInstance().m4628d("dhs stch: " + C2934d.this.m4445e(str), new Object[0]);
                            file = new File(FlySDK.getContext().getFilesDir(), C2871n.m3606a("003(baba2f"));
                        } catch (Throwable th2) {
                            th = th2;
                            j9 = 3500;
                        }
                        if (!C2934d.this.m4445e(str)) {
                            boolean unused = C2934d.f3953d = false;
                            ResHelper.deleteFileAndFolder(file);
                            C2934d.this.f3964m = System.currentTimeMillis() - jCurrentTimeMillis;
                            FlyLog.getInstance().m4628d("dhs ctd: " + countDownLatch, new Object[0]);
                            countDownLatch.countDown();
                            C2934d.this.f3959h.remove(countDownLatch);
                            FlyLog.getInstance().m4628d("dhs tt " + C2934d.this.f3964m, new Object[0]);
                            if (C2934d.this.f3964m > 3500 && C2934d.this.m4452b() == 16) {
                                C2865h c2865hM3527a2 = C2865h.m3527a();
                                Throwable th3 = new Throwable(("-t-" + C2934d.this.f3964m) + "-d-" + C2934d.this.f3963l + "-l-" + C2934d.this.f3962k + " ");
                                StringBuilder sb2 = new StringBuilder();
                                sb2.append("");
                                sb2.append(C2934d.this.f3960i);
                                c2865hM3527a2.m3540a(3, 11, th3, sb2.toString());
                            }
                            NBSRunnableInstrumentation.sufRunMethod(this);
                            return;
                        }
                        C2934d.this.m4451a(0);
                        String strM4433b = C2934d.this.m4433b(str);
                        if (TextUtils.isEmpty(strM4433b)) {
                            boolean unused2 = C2934d.f3953d = false;
                            C2865h.m3527a().m3539a(-1, 4, "", "");
                            C2934d.this.f3964m = System.currentTimeMillis() - jCurrentTimeMillis;
                            FlyLog.getInstance().m4628d("dhs ctd: " + countDownLatch, new Object[0]);
                            countDownLatch.countDown();
                            C2934d.this.f3959h.remove(countDownLatch);
                            FlyLog.getInstance().m4628d("dhs tt " + C2934d.this.f3964m, new Object[0]);
                            if (C2934d.this.f3964m > 3500 && C2934d.this.m4452b() == 16) {
                                C2865h c2865hM3527a3 = C2865h.m3527a();
                                Throwable th4 = new Throwable(("-t-" + C2934d.this.f3964m) + "-d-" + C2934d.this.f3963l + "-l-" + C2934d.this.f3962k + " ");
                                StringBuilder sb3 = new StringBuilder();
                                sb3.append("");
                                sb3.append(C2934d.this.f3960i);
                                c2865hM3527a3.m3540a(3, 11, th4, sb3.toString());
                            }
                            NBSRunnableInstrumentation.sufRunMethod(this);
                            return;
                        }
                        if (C2963DH.SyncMtd.isInMainProcess()) {
                            str2 = strM4433b;
                        } else {
                            String strReplace = C2963DH.SyncMtd.getCurrentProcessName() + "";
                            String packageName = C2963DH.SyncMtd.getPackageName();
                            if (strReplace.contains(packageName)) {
                                strReplace = strReplace.replace(packageName, "");
                            }
                            str2 = strM4433b + "_" + strReplace.replace(":", "");
                            try {
                                FlyLog.getInstance().m4628d("dhs cld nm " + str2, new Object[0]);
                            } catch (Throwable unused3) {
                            }
                        }
                        File fileM4431b = C2934d.this.m4431b(file, str2);
                        boolean z9 = fileM4431b != null && fileM4431b.exists() && fileM4431b.isFile();
                        NLog flyLog = FlyLog.getInstance();
                        StringBuilder sb4 = new StringBuilder();
                        j9 = 3500;
                        try {
                            sb4.append("dhs cac: ");
                            sb4.append(z9);
                            flyLog.m4628d(sb4.toString(), new Object[0]);
                            String strMD5 = Data.MD5(fileM4431b);
                            if (z9) {
                                C2934d.this.m4451a(5);
                                boolean zEquals = strM4433b.equals(strMD5);
                                FlyLog.getInstance().m4628d("dhs m5: " + zEquals, new Object[0]);
                                if (zEquals) {
                                    FlyLog.getInstance().m4628d("dhs tbm: " + C2934d.this.f3957f.get(), new Object[0]);
                                    if (!C2934d.this.f3957f.compareAndSet(false, true)) {
                                        strMD5 = "";
                                    }
                                } else {
                                    C2934d.this.m4451a(6);
                                    C2934d c2934d = C2934d.this;
                                    strMD5 = c2934d.m4424a(c2934d.m4438c(str), fileM4431b, strM4433b);
                                }
                            } else {
                                C2934d.this.m4451a(8);
                                C2934d c2934d2 = C2934d.this;
                                strMD5 = c2934d2.m4424a(c2934d2.m4438c(str), fileM4431b, strM4433b);
                            }
                            FlyLog.getInstance().m4628d("dhs cl:  tm5: " + strMD5 + ", cm5: " + C2934d.this.f3960i, new Object[0]);
                            if (!TextUtils.isEmpty(strMD5) && !strMD5.equals(C2934d.this.f3960i)) {
                                C2934d.this.m4427a(fileM4431b);
                                HashMap mapM4425a = C2934d.this.m4425a(fileM4431b, strMD5);
                                if (mapM4425a == null || mapM4425a.isEmpty()) {
                                    try {
                                        if (fileM4431b.exists()) {
                                            fileM4431b.delete();
                                        }
                                    } catch (Throwable unused4) {
                                    }
                                    FlyLog.getInstance().m4628d("dhs l fail", new Object[0]);
                                } else {
                                    FlyLog.getInstance().m4628d("dhs l succ", new Object[0]);
                                    C2936f c2936f = new C2936f(mapM4425a);
                                    C2934d.this.f3960i = Data.MD5(fileM4431b);
                                    boolean unused5 = C2934d.f3953d = C2933c.m4413a(C2934d.this.f3954b).m4415a(c2936f);
                                    C2934d.this.m4451a(16);
                                    FlyLog.getInstance().m4628d("dhs fin", new Object[0]);
                                }
                            }
                            C2934d.this.f3964m = System.currentTimeMillis() - jCurrentTimeMillis;
                            FlyLog.getInstance().m4628d("dhs ctd: " + countDownLatch, new Object[0]);
                            countDownLatch.countDown();
                            C2934d.this.f3959h.remove(countDownLatch);
                            FlyLog.getInstance().m4628d("dhs tt " + C2934d.this.f3964m, new Object[0]);
                        } catch (Throwable th5) {
                            th = th5;
                            try {
                                FlyLog.getInstance().m4628d("dhs oops: " + th.getMessage(), new Object[0]);
                                FlyLog.getInstance().m4629d(th);
                                C2934d.this.f3964m = System.currentTimeMillis() - jCurrentTimeMillis;
                                FlyLog.getInstance().m4628d("dhs ctd: " + countDownLatch, new Object[0]);
                                countDownLatch.countDown();
                                C2934d.this.f3959h.remove(countDownLatch);
                                FlyLog.getInstance().m4628d("dhs tt " + C2934d.this.f3964m, new Object[0]);
                                if (C2934d.this.f3964m > j9 && C2934d.this.m4452b() == 16) {
                                    c2865hM3527a = C2865h.m3527a();
                                    th = new Throwable(("-t-" + C2934d.this.f3964m) + "-d-" + C2934d.this.f3963l + "-l-" + C2934d.this.f3962k + " ");
                                    sb = new StringBuilder();
                                    sb.append("");
                                    sb.append(C2934d.this.f3960i);
                                    c2865hM3527a.m3540a(3, 11, th, sb.toString());
                                }
                                C2948a.f4086c.set(Boolean.FALSE);
                                NBSRunnableInstrumentation.sufRunMethod(this);
                            } catch (Throwable th6) {
                                C2934d.this.f3964m = System.currentTimeMillis() - jCurrentTimeMillis;
                                FlyLog.getInstance().m4628d("dhs ctd: " + countDownLatch, new Object[0]);
                                countDownLatch.countDown();
                                C2934d.this.f3959h.remove(countDownLatch);
                                FlyLog.getInstance().m4628d("dhs tt " + C2934d.this.f3964m, new Object[0]);
                                if (C2934d.this.f3964m > j9 && C2934d.this.m4452b() == 16) {
                                    C2865h c2865hM3527a4 = C2865h.m3527a();
                                    Throwable th7 = new Throwable(("-t-" + C2934d.this.f3964m) + "-d-" + C2934d.this.f3963l + "-l-" + C2934d.this.f3962k + " ");
                                    StringBuilder sb5 = new StringBuilder();
                                    sb5.append("");
                                    sb5.append(C2934d.this.f3960i);
                                    c2865hM3527a4.m3540a(3, 11, th7, sb5.toString());
                                }
                                NBSRunnableInstrumentation.sufRunMethod(this);
                                throw th6;
                            }
                        }
                        if (C2934d.this.f3964m > 3500 && C2934d.this.m4452b() == 16) {
                            c2865hM3527a = C2865h.m3527a();
                            th = new Throwable(("-t-" + C2934d.this.f3964m) + "-d-" + C2934d.this.f3963l + "-l-" + C2934d.this.f3962k + " ");
                            sb = new StringBuilder();
                            sb.append("");
                            sb.append(C2934d.this.f3960i);
                            c2865hM3527a.m3540a(3, 11, th, sb.toString());
                        }
                        C2948a.f4086c.set(Boolean.FALSE);
                        NBSRunnableInstrumentation.sufRunMethod(this);
                    } catch (Throwable th8) {
                        NBSRunnableInstrumentation.sufRunMethod(this);
                        throw th8;
                    }
                }
            }
        });
        return countDownLatch;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m4427a(File file) {
        if (this.f3958g != null && this.f3958g.exists()) {
            if (this.f3958g.delete()) {
                FlyLog.getInstance().m4628d("dhs dof succ", new Object[0]);
            } else {
                FlyLog.getInstance().m4628d("dhs dof fail", new Object[0]);
            }
        }
        this.f3958g = file;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public HashMap<String, Object> m4425a(File file, String str) {
        HashMap map = new HashMap();
        String strM3169d = C2806ae.m3141b().m3169d();
        if (TextUtils.isEmpty(strM3169d)) {
            strM3169d = HashonHelper.fromHashMap(map);
        }
        HashMap<String, Object> map2 = new HashMap<>();
        if (this.f3955c == null) {
            HashMap<String, Object> map3 = new HashMap<>();
            this.f3955c = map3;
            map3.put("cacheMap", new ConcurrentHashMap());
            this.f3955c.put("invokeTimesMap", new ConcurrentHashMap());
            this.f3955c.put("expireTimeMap", new ConcurrentHashMap());
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            C2831a.m3352a(FlySDK.getContext(), file.getAbsolutePath(), strM3169d, map2, this.f3955c);
            this.f3962k = System.currentTimeMillis() - jCurrentTimeMillis;
            FlyLog.getInstance().m4628d(TextUtils.isEmpty(null) ? String.format("dhs l %d", Long.valueOf(this.f3962k)) : null, new Object[0]);
            return map2;
        } catch (Throwable th) {
            try {
                str = "dhs l e: " + th.getMessage();
                map2.clear();
                C2865h.m3527a().m3540a(5, m4452b(), th, "" + str);
                FlyLog.getInstance().m4629d(th);
            } catch (Throwable unused) {
            }
            this.f3962k = System.currentTimeMillis() - jCurrentTimeMillis;
            if (TextUtils.isEmpty(str)) {
                str = String.format("dhs l %d", Long.valueOf(this.f3962k));
            }
            FlyLog.getInstance().m4628d(str, new Object[0]);
            return map2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public String m4424a(String str, File file, String str2) {
        FileOutputStream fileOutputStream;
        if (!TextUtils.isEmpty(str) && file != null) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            String str3 = null;
            try {
                if (file.exists()) {
                    file.delete();
                }
                fileOutputStream = new FileOutputStream(file);
                try {
                    FlyLog.getInstance().m4628d("dhs d...", new Object[0]);
                    new NetworkHelper().download(str, fileOutputStream, null);
                    String strMD5 = Data.MD5(file);
                    if (!TextUtils.equals(str2, strMD5)) {
                        C2865h.m3527a().m3539a(-1, 20, "", str2);
                        if (file.exists()) {
                            file.delete();
                        }
                        C2875r.m3633a(fileOutputStream);
                        if (TextUtils.isEmpty(null)) {
                            long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                            this.f3963l = jCurrentTimeMillis2;
                            str3 = String.format("dhs d %d", Long.valueOf(jCurrentTimeMillis2));
                        }
                        FlyLog.getInstance().m4628d(str3, new Object[0]);
                        return "";
                    }
                    C2875r.m3633a(fileOutputStream);
                    if (TextUtils.isEmpty(null)) {
                        long jCurrentTimeMillis3 = System.currentTimeMillis() - jCurrentTimeMillis;
                        this.f3963l = jCurrentTimeMillis3;
                        str3 = String.format("dhs d %d", Long.valueOf(jCurrentTimeMillis3));
                    }
                    FlyLog.getInstance().m4628d(str3, new Object[0]);
                    return strMD5;
                } catch (Throwable th) {
                    th = th;
                    try {
                        if (file.exists()) {
                            file.delete();
                        }
                        str3 = "dhs d e: " + th.getMessage();
                        FlyLog.getInstance().m4629d(th);
                        C2865h.m3527a().m3540a(2, m4452b(), th, "" + str2);
                        C2875r.m3633a(fileOutputStream);
                        if (TextUtils.isEmpty(str3)) {
                            long jCurrentTimeMillis4 = System.currentTimeMillis() - jCurrentTimeMillis;
                            this.f3963l = jCurrentTimeMillis4;
                            str3 = String.format("dhs d %d", Long.valueOf(jCurrentTimeMillis4));
                        }
                        FlyLog.getInstance().m4628d(str3, new Object[0]);
                        return "";
                    } catch (Throwable th2) {
                        C2875r.m3633a(fileOutputStream);
                        if (TextUtils.isEmpty(str3)) {
                            long jCurrentTimeMillis5 = System.currentTimeMillis() - jCurrentTimeMillis;
                            this.f3963l = jCurrentTimeMillis5;
                            str3 = String.format("dhs d %d", Long.valueOf(jCurrentTimeMillis5));
                        }
                        FlyLog.getInstance().m4628d(str3, new Object[0]);
                        throw th2;
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                fileOutputStream = null;
            }
        }
        return "";
    }
}
