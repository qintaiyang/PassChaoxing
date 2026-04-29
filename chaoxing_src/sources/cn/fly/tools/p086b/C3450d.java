package cn.fly.tools.p086b;

import android.content.Context;
import android.text.TextUtils;
import cn.fly.FlySDK;
import cn.fly.commons.C3320ac;
import cn.fly.commons.C3322ae;
import cn.fly.commons.C3327c;
import cn.fly.commons.C3381h;
import cn.fly.commons.C3387n;
import cn.fly.commons.C3391r;
import cn.fly.commons.p079cc.C3347a;
import cn.fly.tools.FlyLog;
import cn.fly.tools.log.NLog;
import cn.fly.tools.network.NetworkHelper;
import cn.fly.tools.p087c.C3464a;
import cn.fly.tools.utils.C3479DH;
import cn.fly.tools.utils.Data;
import cn.fly.tools.utils.HashonHelper;
import cn.fly.tools.utils.ResHelper;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import java.io.FileOutputStream;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: cn.fly.tools.b.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3450d {

    /* renamed from: a */
    private static C3450d f5659a;

    /* renamed from: d */
    private static volatile boolean f5660d;

    /* renamed from: b */
    private Context f5661b;

    /* renamed from: c */
    private HashMap<String, Object> f5662c;

    /* renamed from: g */
    private volatile File f5665g;

    /* renamed from: k */
    private long f5669k;

    /* renamed from: l */
    private long f5670l;

    /* renamed from: m */
    private long f5671m;

    /* renamed from: e */
    private final byte[] f5663e = new byte[0];

    /* renamed from: f */
    private AtomicBoolean f5664f = new AtomicBoolean(false);

    /* renamed from: h */
    private ConcurrentLinkedQueue<CountDownLatch> f5666h = new ConcurrentLinkedQueue<>();

    /* renamed from: i */
    private volatile String f5667i = null;

    /* renamed from: j */
    private volatile int f5668j = -1;

    /* renamed from: e */
    private String m7734e() {
        try {
            String str = (String) C3327c.m6547b(C3387n.m6897a("002+dgdg"), null);
            return str == null ? (String) C3327c.m6547b(C3387n.m6897a("009LdgddbhcjdebgNgaf"), null) : str;
        } catch (Throwable th2) {
            FlyLog.getInstance().m7920d(th2);
            return null;
        }
    }

    private C3450d(Context context) {
        this.f5661b = context;
    }

    /* renamed from: c */
    public static boolean m7730c() {
        return f5660d;
    }

    /* renamed from: d */
    public CountDownLatch m7744d() {
        ConcurrentLinkedQueue<CountDownLatch> concurrentLinkedQueue = this.f5666h;
        if (concurrentLinkedQueue == null || concurrentLinkedQueue.isEmpty()) {
            return null;
        }
        return this.f5666h.peek();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public String m7729c(String str) {
        String[] strArrSplit;
        if (TextUtils.isEmpty(str) || (strArrSplit = str.split("#")) == null || strArrSplit.length != 2) {
            return null;
        }
        return strArrSplit[1];
    }

    /* renamed from: b */
    public int m7743b() {
        return this.f5668j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public String m7724b(String str) {
        String[] strArrSplit;
        if (TextUtils.isEmpty(str) || (strArrSplit = str.split("#")) == null || strArrSplit.length != 2) {
            return null;
        }
        return strArrSplit[0];
    }

    /* renamed from: d */
    private void m7733d(String str) {
        File dataCacheFile = ResHelper.getDataCacheFile(this.f5661b, str);
        if (!dataCacheFile.exists() || dataCacheFile.length() <= 0) {
            return;
        }
        dataCacheFile.delete();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public boolean m7736e(String str) {
        return (TextUtils.isEmpty(m7724b(str)) || TextUtils.isEmpty(m7729c(str))) ? false : true;
    }

    /* renamed from: a */
    public static C3450d m7712a(Context context) {
        if (f5659a == null) {
            synchronized (C3450d.class) {
                try {
                    if (f5659a == null) {
                        f5659a = new C3450d(context);
                    }
                } finally {
                }
            }
        }
        return f5659a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public File m7722b(File file, String str) {
        if (!file.exists()) {
            file.mkdirs();
        }
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        m7733d(str);
        return new File(file, str);
    }

    /* renamed from: a */
    public final CountDownLatch m7740a() {
        return m7741a(m7734e());
    }

    /* renamed from: a */
    public void m7742a(int i11) {
        this.f5668j = i11;
    }

    /* renamed from: a */
    public final CountDownLatch m7741a(final String str) {
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        FlyLog.getInstance().m7919d("dhs ofr: " + countDownLatch, new Object[0]);
        this.f5666h.offer(countDownLatch);
        C3320ac.f4790d.execute(new Runnable() { // from class: cn.fly.tools.b.d.1
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                long j11;
                C3381h c3381hM6818a;
                Throwable th2;
                StringBuilder sb2;
                File file;
                String str2;
                NBSRunnableInstrumentation.preRunMethod(this);
                synchronized (C3450d.this.f5663e) {
                    try {
                        C3464a.f5793c.set(Boolean.TRUE);
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        try {
                            FlyLog.getInstance().m7919d("dhs stch: " + C3450d.this.m7736e(str), new Object[0]);
                            file = new File(FlySDK.getContext().getFilesDir(), C3387n.m6897a("003(baba2f"));
                        } catch (Throwable th3) {
                            th = th3;
                            j11 = 3500;
                        }
                        if (!C3450d.this.m7736e(str)) {
                            boolean unused = C3450d.f5660d = false;
                            ResHelper.deleteFileAndFolder(file);
                            C3450d.this.f5671m = System.currentTimeMillis() - jCurrentTimeMillis;
                            FlyLog.getInstance().m7919d("dhs ctd: " + countDownLatch, new Object[0]);
                            countDownLatch.countDown();
                            C3450d.this.f5666h.remove(countDownLatch);
                            FlyLog.getInstance().m7919d("dhs tt " + C3450d.this.f5671m, new Object[0]);
                            if (C3450d.this.f5671m > 3500 && C3450d.this.m7743b() == 16) {
                                C3381h c3381hM6818a2 = C3381h.m6818a();
                                Throwable th4 = new Throwable(("-t-" + C3450d.this.f5671m) + "-d-" + C3450d.this.f5670l + "-l-" + C3450d.this.f5669k + " ");
                                StringBuilder sb3 = new StringBuilder();
                                sb3.append("");
                                sb3.append(C3450d.this.f5667i);
                                c3381hM6818a2.m6831a(3, 11, th4, sb3.toString());
                            }
                            NBSRunnableInstrumentation.sufRunMethod(this);
                            return;
                        }
                        C3450d.this.m7742a(0);
                        String strM7724b = C3450d.this.m7724b(str);
                        if (TextUtils.isEmpty(strM7724b)) {
                            boolean unused2 = C3450d.f5660d = false;
                            C3381h.m6818a().m6830a(-1, 4, "", "");
                            C3450d.this.f5671m = System.currentTimeMillis() - jCurrentTimeMillis;
                            FlyLog.getInstance().m7919d("dhs ctd: " + countDownLatch, new Object[0]);
                            countDownLatch.countDown();
                            C3450d.this.f5666h.remove(countDownLatch);
                            FlyLog.getInstance().m7919d("dhs tt " + C3450d.this.f5671m, new Object[0]);
                            if (C3450d.this.f5671m > 3500 && C3450d.this.m7743b() == 16) {
                                C3381h c3381hM6818a3 = C3381h.m6818a();
                                Throwable th5 = new Throwable(("-t-" + C3450d.this.f5671m) + "-d-" + C3450d.this.f5670l + "-l-" + C3450d.this.f5669k + " ");
                                StringBuilder sb4 = new StringBuilder();
                                sb4.append("");
                                sb4.append(C3450d.this.f5667i);
                                c3381hM6818a3.m6831a(3, 11, th5, sb4.toString());
                            }
                            NBSRunnableInstrumentation.sufRunMethod(this);
                            return;
                        }
                        if (C3479DH.SyncMtd.isInMainProcess()) {
                            str2 = strM7724b;
                        } else {
                            String strReplace = C3479DH.SyncMtd.getCurrentProcessName() + "";
                            String packageName = C3479DH.SyncMtd.getPackageName();
                            if (strReplace.contains(packageName)) {
                                strReplace = strReplace.replace(packageName, "");
                            }
                            str2 = strM7724b + "_" + strReplace.replace(Constants.COLON_SEPARATOR, "");
                            try {
                                FlyLog.getInstance().m7919d("dhs cld nm " + str2, new Object[0]);
                            } catch (Throwable unused3) {
                            }
                        }
                        File fileM7722b = C3450d.this.m7722b(file, str2);
                        boolean z11 = fileM7722b != null && fileM7722b.exists() && fileM7722b.isFile();
                        NLog flyLog = FlyLog.getInstance();
                        StringBuilder sb5 = new StringBuilder();
                        j11 = 3500;
                        try {
                            sb5.append("dhs cac: ");
                            sb5.append(z11);
                            flyLog.m7919d(sb5.toString(), new Object[0]);
                            String strMD5 = Data.MD5(fileM7722b);
                            if (z11) {
                                C3450d.this.m7742a(5);
                                boolean zEquals = strM7724b.equals(strMD5);
                                FlyLog.getInstance().m7919d("dhs m5: " + zEquals, new Object[0]);
                                if (zEquals) {
                                    FlyLog.getInstance().m7919d("dhs tbm: " + C3450d.this.f5664f.get(), new Object[0]);
                                    if (!C3450d.this.f5664f.compareAndSet(false, true)) {
                                        strMD5 = "";
                                    }
                                } else {
                                    C3450d.this.m7742a(6);
                                    C3450d c3450d = C3450d.this;
                                    strMD5 = c3450d.m7715a(c3450d.m7729c(str), fileM7722b, strM7724b);
                                }
                            } else {
                                C3450d.this.m7742a(8);
                                C3450d c3450d2 = C3450d.this;
                                strMD5 = c3450d2.m7715a(c3450d2.m7729c(str), fileM7722b, strM7724b);
                            }
                            FlyLog.getInstance().m7919d("dhs cl:  tm5: " + strMD5 + ", cm5: " + C3450d.this.f5667i, new Object[0]);
                            if (!TextUtils.isEmpty(strMD5) && !strMD5.equals(C3450d.this.f5667i)) {
                                C3450d.this.m7718a(fileM7722b);
                                HashMap mapM7716a = C3450d.this.m7716a(fileM7722b, strMD5);
                                if (mapM7716a == null || mapM7716a.isEmpty()) {
                                    try {
                                        if (fileM7722b.exists()) {
                                            fileM7722b.delete();
                                        }
                                    } catch (Throwable unused4) {
                                    }
                                    FlyLog.getInstance().m7919d("dhs l fail", new Object[0]);
                                } else {
                                    FlyLog.getInstance().m7919d("dhs l succ", new Object[0]);
                                    C3452f c3452f = new C3452f(mapM7716a);
                                    C3450d.this.f5667i = Data.MD5(fileM7722b);
                                    boolean unused5 = C3450d.f5660d = C3449c.m7704a(C3450d.this.f5661b).m7706a(c3452f);
                                    C3450d.this.m7742a(16);
                                    FlyLog.getInstance().m7919d("dhs fin", new Object[0]);
                                }
                            }
                            C3450d.this.f5671m = System.currentTimeMillis() - jCurrentTimeMillis;
                            FlyLog.getInstance().m7919d("dhs ctd: " + countDownLatch, new Object[0]);
                            countDownLatch.countDown();
                            C3450d.this.f5666h.remove(countDownLatch);
                            FlyLog.getInstance().m7919d("dhs tt " + C3450d.this.f5671m, new Object[0]);
                        } catch (Throwable th6) {
                            th = th6;
                            try {
                                FlyLog.getInstance().m7919d("dhs oops: " + th.getMessage(), new Object[0]);
                                FlyLog.getInstance().m7920d(th);
                                C3450d.this.f5671m = System.currentTimeMillis() - jCurrentTimeMillis;
                                FlyLog.getInstance().m7919d("dhs ctd: " + countDownLatch, new Object[0]);
                                countDownLatch.countDown();
                                C3450d.this.f5666h.remove(countDownLatch);
                                FlyLog.getInstance().m7919d("dhs tt " + C3450d.this.f5671m, new Object[0]);
                                if (C3450d.this.f5671m > j11 && C3450d.this.m7743b() == 16) {
                                    c3381hM6818a = C3381h.m6818a();
                                    th2 = new Throwable(("-t-" + C3450d.this.f5671m) + "-d-" + C3450d.this.f5670l + "-l-" + C3450d.this.f5669k + " ");
                                    sb2 = new StringBuilder();
                                    sb2.append("");
                                    sb2.append(C3450d.this.f5667i);
                                    c3381hM6818a.m6831a(3, 11, th2, sb2.toString());
                                }
                                C3464a.f5793c.set(Boolean.FALSE);
                                NBSRunnableInstrumentation.sufRunMethod(this);
                            } catch (Throwable th7) {
                                C3450d.this.f5671m = System.currentTimeMillis() - jCurrentTimeMillis;
                                FlyLog.getInstance().m7919d("dhs ctd: " + countDownLatch, new Object[0]);
                                countDownLatch.countDown();
                                C3450d.this.f5666h.remove(countDownLatch);
                                FlyLog.getInstance().m7919d("dhs tt " + C3450d.this.f5671m, new Object[0]);
                                if (C3450d.this.f5671m > j11 && C3450d.this.m7743b() == 16) {
                                    C3381h c3381hM6818a4 = C3381h.m6818a();
                                    Throwable th8 = new Throwable(("-t-" + C3450d.this.f5671m) + "-d-" + C3450d.this.f5670l + "-l-" + C3450d.this.f5669k + " ");
                                    StringBuilder sb6 = new StringBuilder();
                                    sb6.append("");
                                    sb6.append(C3450d.this.f5667i);
                                    c3381hM6818a4.m6831a(3, 11, th8, sb6.toString());
                                }
                                NBSRunnableInstrumentation.sufRunMethod(this);
                                throw th7;
                            }
                        }
                        if (C3450d.this.f5671m > 3500 && C3450d.this.m7743b() == 16) {
                            c3381hM6818a = C3381h.m6818a();
                            th2 = new Throwable(("-t-" + C3450d.this.f5671m) + "-d-" + C3450d.this.f5670l + "-l-" + C3450d.this.f5669k + " ");
                            sb2 = new StringBuilder();
                            sb2.append("");
                            sb2.append(C3450d.this.f5667i);
                            c3381hM6818a.m6831a(3, 11, th2, sb2.toString());
                        }
                        C3464a.f5793c.set(Boolean.FALSE);
                        NBSRunnableInstrumentation.sufRunMethod(this);
                    } catch (Throwable th9) {
                        NBSRunnableInstrumentation.sufRunMethod(this);
                        throw th9;
                    }
                }
            }
        });
        return countDownLatch;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m7718a(File file) {
        if (this.f5665g != null && this.f5665g.exists()) {
            if (this.f5665g.delete()) {
                FlyLog.getInstance().m7919d("dhs dof succ", new Object[0]);
            } else {
                FlyLog.getInstance().m7919d("dhs dof fail", new Object[0]);
            }
        }
        this.f5665g = file;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public HashMap<String, Object> m7716a(File file, String str) {
        HashMap map = new HashMap();
        String strM6460d = C3322ae.m6432b().m6460d();
        if (TextUtils.isEmpty(strM6460d)) {
            strM6460d = HashonHelper.fromHashMap(map);
        }
        HashMap<String, Object> map2 = new HashMap<>();
        if (this.f5662c == null) {
            HashMap<String, Object> map3 = new HashMap<>();
            this.f5662c = map3;
            map3.put("cacheMap", new ConcurrentHashMap());
            this.f5662c.put("invokeTimesMap", new ConcurrentHashMap());
            this.f5662c.put("expireTimeMap", new ConcurrentHashMap());
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            C3347a.m6643a(FlySDK.getContext(), file.getAbsolutePath(), strM6460d, map2, this.f5662c);
            this.f5669k = System.currentTimeMillis() - jCurrentTimeMillis;
            FlyLog.getInstance().m7919d(TextUtils.isEmpty(null) ? String.format("dhs l %d", Long.valueOf(this.f5669k)) : null, new Object[0]);
            return map2;
        } catch (Throwable th2) {
            try {
                str = "dhs l e: " + th2.getMessage();
                map2.clear();
                C3381h.m6818a().m6831a(5, m7743b(), th2, "" + str);
                FlyLog.getInstance().m7920d(th2);
            } catch (Throwable unused) {
            }
            this.f5669k = System.currentTimeMillis() - jCurrentTimeMillis;
            if (TextUtils.isEmpty(str)) {
                str = String.format("dhs l %d", Long.valueOf(this.f5669k));
            }
            FlyLog.getInstance().m7919d(str, new Object[0]);
            return map2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public String m7715a(String str, File file, String str2) {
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
                    FlyLog.getInstance().m7919d("dhs d...", new Object[0]);
                    new NetworkHelper().download(str, fileOutputStream, null);
                    String strMD5 = Data.MD5(file);
                    if (!TextUtils.equals(str2, strMD5)) {
                        C3381h.m6818a().m6830a(-1, 20, "", str2);
                        if (file.exists()) {
                            file.delete();
                        }
                        C3391r.m6924a(fileOutputStream);
                        if (TextUtils.isEmpty(null)) {
                            long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                            this.f5670l = jCurrentTimeMillis2;
                            str3 = String.format("dhs d %d", Long.valueOf(jCurrentTimeMillis2));
                        }
                        FlyLog.getInstance().m7919d(str3, new Object[0]);
                        return "";
                    }
                    C3391r.m6924a(fileOutputStream);
                    if (TextUtils.isEmpty(null)) {
                        long jCurrentTimeMillis3 = System.currentTimeMillis() - jCurrentTimeMillis;
                        this.f5670l = jCurrentTimeMillis3;
                        str3 = String.format("dhs d %d", Long.valueOf(jCurrentTimeMillis3));
                    }
                    FlyLog.getInstance().m7919d(str3, new Object[0]);
                    return strMD5;
                } catch (Throwable th2) {
                    th = th2;
                    try {
                        if (file.exists()) {
                            file.delete();
                        }
                        str3 = "dhs d e: " + th.getMessage();
                        FlyLog.getInstance().m7920d(th);
                        C3381h.m6818a().m6831a(2, m7743b(), th, "" + str2);
                        C3391r.m6924a(fileOutputStream);
                        if (TextUtils.isEmpty(str3)) {
                            long jCurrentTimeMillis4 = System.currentTimeMillis() - jCurrentTimeMillis;
                            this.f5670l = jCurrentTimeMillis4;
                            str3 = String.format("dhs d %d", Long.valueOf(jCurrentTimeMillis4));
                        }
                        FlyLog.getInstance().m7919d(str3, new Object[0]);
                        return "";
                    } catch (Throwable th3) {
                        C3391r.m6924a(fileOutputStream);
                        if (TextUtils.isEmpty(str3)) {
                            long jCurrentTimeMillis5 = System.currentTimeMillis() - jCurrentTimeMillis;
                            this.f5670l = jCurrentTimeMillis5;
                            str3 = String.format("dhs d %d", Long.valueOf(jCurrentTimeMillis5));
                        }
                        FlyLog.getInstance().m7919d(str3, new Object[0]);
                        throw th3;
                    }
                }
            } catch (Throwable th4) {
                th = th4;
                fileOutputStream = null;
            }
        }
        return "";
    }
}
