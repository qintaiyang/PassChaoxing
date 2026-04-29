package cn.fly.commons;

import android.text.TextUtils;
import cn.fly.FlySDK;
import cn.fly.tools.FlyLog;
import cn.fly.tools.utils.C3479DH;
import cn.fly.tools.utils.FileLocker;
import cn.fly.tools.utils.ResHelper;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* renamed from: cn.fly.commons.z */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C3399z {

    /* renamed from: a */
    private static volatile C3399z f5197a;

    /* renamed from: b */
    private a f5198b = new a();

    /* renamed from: cn.fly.commons.z$a */
    public static class a {

        /* renamed from: a */
        private final File f5199a;

        /* renamed from: b */
        private volatile byte[] f5200b;

        /* renamed from: c */
        private final ReentrantReadWriteLock f5201c;

        /* renamed from: d */
        private Map<String, Object> f5202d;

        /* renamed from: e */
        private volatile boolean f5203e;

        /* renamed from: c */
        private Map<String, Object> m7008c() {
            final Map<String, Object>[] mapArr = {null};
            C3395v.m6948a(C3395v.m6947a(C3395v.f5146k), new InterfaceC3394u() { // from class: cn.fly.commons.z.a.2
                @Override // cn.fly.commons.InterfaceC3394u
                /* renamed from: a */
                public boolean mo6237a(FileLocker fileLocker) {
                    try {
                        mapArr[0] = (Map) C3391r.m6914a(a.this.f5199a, a.this.m7006b());
                    } catch (Throwable th2) {
                        FlyLog.getInstance().m7920d(th2);
                    }
                    return false;
                }
            });
            return mapArr[0];
        }

        private a() {
            Map<String, Object> mapM7008c;
            this.f5201c = new ReentrantReadWriteLock();
            this.f5202d = new HashMap();
            this.f5203e = false;
            File dataCacheFile = ResHelper.getDataCacheFile(FlySDK.getContext(), C3388o.m6899a("0054dl!jj<dchf"));
            this.f5199a = dataCacheFile;
            if (!dataCacheFile.exists() || dataCacheFile.length() <= 0 || (mapM7008c = m7008c()) == null || mapM7008c.isEmpty()) {
                return;
            }
            this.f5202d.putAll(mapM7008c);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: b */
        public byte[] m7006b() {
            if (this.f5200b == null) {
                try {
                    this.f5200b = C3388o.m6899a("016MdjWdeMdcdk%d=dcff3d6dcejhfhejfhlhi").getBytes("UTF-8");
                } catch (Throwable unused) {
                }
            }
            return this.f5200b;
        }

        /* renamed from: a */
        public a m7009a(String str, Object obj) {
            this.f5201c.writeLock().lock();
            try {
                this.f5202d.put(str, obj);
                this.f5203e = true;
                return this;
            } finally {
                this.f5201c.writeLock().unlock();
            }
        }

        /* renamed from: b */
        public <T> T m7011b(String str, T t11) {
            this.f5201c.readLock().lock();
            try {
                return (T) ResHelper.forceCast(this.f5202d.get(str), t11);
            } finally {
                this.f5201c.readLock().unlock();
            }
        }

        /* renamed from: a */
        public boolean m7010a() {
            this.f5201c.writeLock().lock();
            try {
                if (this.f5203e) {
                    m7004a(this.f5202d);
                }
                this.f5201c.writeLock().unlock();
                return true;
            } catch (Throwable unused) {
                this.f5201c.writeLock().unlock();
                return false;
            }
        }

        /* renamed from: a */
        private void m7004a(final Map<String, Object> map) throws IOException {
            C3395v.m6948a(C3395v.m6947a(C3395v.f5146k), new InterfaceC3394u() { // from class: cn.fly.commons.z.a.1
                @Override // cn.fly.commons.InterfaceC3394u
                /* renamed from: a */
                public boolean mo6237a(FileLocker fileLocker) {
                    C3391r.m6923a(a.this.f5199a, a.this.m7006b(), map);
                    a.this.f5203e = false;
                    return false;
                }
            });
        }
    }

    /* renamed from: a */
    public static C3399z m6986a() {
        if (f5197a == null) {
            synchronized (C3399z.class) {
                try {
                    if (f5197a == null) {
                        f5197a = new C3399z();
                    }
                } finally {
                }
            }
        }
        return f5197a;
    }

    /* renamed from: b */
    public int m6991b() {
        a aVar = this.f5198b;
        String str = C3322ae.f4810e;
        int iIntValue = ((Integer) aVar.m7011b(str, -1)).intValue();
        if (iIntValue == -1 && (iIntValue = C3322ae.m6432b().m6449b(str, -1)) != -1) {
            m6990a(iIntValue);
        }
        return iIntValue;
    }

    /* renamed from: c */
    public int m6994c(int i11) {
        int iIntValue = ((Integer) this.f5198b.m7011b("key_wt_tms", Integer.valueOf(i11))).intValue();
        if (iIntValue != i11) {
            return iIntValue;
        }
        int iM6456c = C3322ae.m6432b().m6456c(i11);
        if (iM6456c != i11) {
            this.f5198b.m7009a("key_wt_tms", Integer.valueOf(iM6456c)).m7010a();
        }
        return iM6456c;
    }

    /* renamed from: d */
    public C3399z m6997d(int i11) {
        this.f5198b.m7009a("key_wt_dys", Integer.valueOf(Math.min(10000, i11)));
        return this;
    }

    /* renamed from: e */
    public C3399z m6999e(int i11) {
        this.f5198b.m7009a("key_lch_tms", Integer.valueOf(Math.min(10000, i11)));
        return this;
    }

    /* renamed from: d */
    public long m6996d() {
        if (!C3479DH.SyncMtd.isAut()) {
            return System.currentTimeMillis();
        }
        long jLongValue = ((Long) this.f5198b.m7011b("key_fst_lnch_tm", 0L)).longValue();
        if (jLongValue > 0) {
            return jLongValue;
        }
        long jM6483u = C3322ae.m6432b().m6483u();
        if (jM6483u > 0) {
            m6987a(jM6483u).m7002h();
        } else {
            jM6483u = C3322ae.m6432b().m6474l();
            if (jM6483u > 0) {
                m6987a(jM6483u).m7002h();
            }
        }
        if (jM6483u == 0) {
            m6987a(System.currentTimeMillis()).m7002h();
        }
        return jM6483u;
    }

    /* renamed from: e */
    public int m6998e() {
        int iIntValue = ((Integer) this.f5198b.m7011b("key_lch_tms", Integer.MIN_VALUE)).intValue();
        if (iIntValue != Integer.MIN_VALUE) {
            return iIntValue;
        }
        int iM6475m = C3322ae.m6432b().m6475m();
        m6999e(iM6475m);
        return iM6475m;
    }

    /* renamed from: g */
    public boolean m7001g() {
        if (((Boolean) this.f5198b.m7011b("keyR_drt_lch", Boolean.FALSE)).booleanValue()) {
            return true;
        }
        boolean zM6476n = C3322ae.m6432b().m6476n();
        if (zM6476n) {
            this.f5198b.m7009a("keyR_drt_lch", Boolean.TRUE).m7010a();
        }
        return zM6476n;
    }

    /* renamed from: h */
    public boolean m7002h() {
        return this.f5198b.m7010a();
    }

    private C3399z() {
    }

    /* renamed from: f */
    public long m7000f() {
        long jCurrentTimeMillis = System.currentTimeMillis() - ((Long) m6993b("key_cvi", Long.valueOf(System.currentTimeMillis()))).longValue();
        if (jCurrentTimeMillis > 1000) {
            return jCurrentTimeMillis / 1000;
        }
        return 0L;
    }

    /* renamed from: b */
    public int m6992b(int i11) {
        int iIntValue = ((Integer) this.f5198b.m7011b("key_wt_dys", Integer.valueOf(i11))).intValue();
        if (iIntValue != i11) {
            return iIntValue;
        }
        int iM6448b = C3322ae.m6432b().m6448b(i11);
        if (iM6448b != i11) {
            this.f5198b.m7009a("key_wt_dys", Integer.valueOf(iM6448b)).m7010a();
        }
        return iM6448b;
    }

    /* renamed from: c */
    public void m6995c() {
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (!TextUtils.equals((String) this.f5198b.m7011b("key_acv", FlySDK.SDK_VERSION_NAME), C3479DH.SyncMtd.getAppVersionName())) {
                m6988a("key_acv", C3479DH.SyncMtd.getAppVersionName()).m6988a("key_cvi", Long.valueOf(System.currentTimeMillis())).m7002h();
            } else if (jCurrentTimeMillis == ((Long) this.f5198b.m7011b("key_cvi", Long.valueOf(jCurrentTimeMillis))).longValue()) {
                m6988a("key_cvi", Long.valueOf(System.currentTimeMillis())).m7002h();
            }
        } catch (Throwable th2) {
            FlyLog.getInstance().m7920d(th2);
        }
    }

    /* renamed from: a */
    public void m6990a(int i11) {
        this.f5198b.m7009a(C3322ae.f4810e, Integer.valueOf(i11)).m7010a();
    }

    /* renamed from: b */
    public <T> T m6993b(String str, T t11) {
        return (T) this.f5198b.m7011b(str, t11);
    }

    /* renamed from: a */
    public C3399z m6987a(long j11) {
        if (C3479DH.SyncMtd.isAut()) {
            this.f5198b.m7009a("key_fst_lnch_tm", Long.valueOf(j11));
        }
        return this;
    }

    /* renamed from: a */
    public C3399z m6989a(boolean z11) {
        this.f5198b.m7009a("keyR_drt_lch", Boolean.valueOf(z11));
        return this;
    }

    /* renamed from: a */
    public C3399z m6988a(String str, Object obj) {
        this.f5198b.m7009a(str, obj);
        return this;
    }
}
