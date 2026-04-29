package cn.fly.commons;

import android.text.TextUtils;
import anet.channel.request.Request;
import cn.fly.FlySDK;
import cn.fly.tools.FlyLog;
import cn.fly.tools.utils.DH;
import cn.fly.tools.utils.FileLocker;
import cn.fly.tools.utils.ResHelper;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* renamed from: cn.fly.commons.z */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2800z {

    /* renamed from: a */
    private static volatile C2800z f3248a;

    /* renamed from: b */
    private a f3249b = new a();

    /* renamed from: cn.fly.commons.z$a */
    public static class a {

        /* renamed from: a */
        private final File f3250a;

        /* renamed from: b */
        private volatile byte[] f3251b;

        /* renamed from: c */
        private final ReentrantReadWriteLock f3252c;

        /* renamed from: d */
        private Map<String, Object> f3253d;

        /* renamed from: e */
        private volatile boolean f3254e;

        /* renamed from: c */
        private Map<String, Object> m3449c() {
            final Map<String, Object>[] mapArr = {null};
            C2796v.m3386a(C2796v.m3385a(C2796v.f3197k), new InterfaceC2795u() { // from class: cn.fly.commons.z.a.2
                @Override // cn.fly.commons.InterfaceC2795u
                /* renamed from: a */
                public boolean mo2641a(FileLocker fileLocker) {
                    try {
                        mapArr[0] = (Map) C2792r.m3351a(a.this.f3250a, a.this.m3447b());
                    } catch (Throwable th) {
                        FlyLog.getInstance().d(th);
                    }
                    return false;
                }
            });
            return mapArr[0];
        }

        private a() {
            Map<String, Object> mapM3449c;
            this.f3252c = new ReentrantReadWriteLock();
            this.f3253d = new HashMap();
            this.f3254e = false;
            File dataCacheFile = ResHelper.getDataCacheFile(FlySDK.getContext(), C2789o.m3336a("0054dl!jj<dchf"));
            this.f3250a = dataCacheFile;
            if (!dataCacheFile.exists() || dataCacheFile.length() <= 0 || (mapM3449c = m3449c()) == null || mapM3449c.isEmpty()) {
                return;
            }
            this.f3253d.putAll(mapM3449c);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: b */
        public byte[] m3447b() {
            if (this.f3251b == null) {
                try {
                    this.f3251b = C2789o.m3336a("016MdjWdeMdcdk%d=dcff3d6dcejhfhejfhlhi").getBytes(Request.DEFAULT_CHARSET);
                } catch (Throwable unused) {
                }
            }
            return this.f3251b;
        }

        /* renamed from: a */
        public a m3450a(String str, Object obj) {
            this.f3252c.writeLock().lock();
            try {
                this.f3253d.put(str, obj);
                this.f3254e = true;
                return this;
            } finally {
                this.f3252c.writeLock().unlock();
            }
        }

        /* renamed from: b */
        public <T> T m3452b(String str, T t2) {
            this.f3252c.readLock().lock();
            try {
                return (T) ResHelper.forceCast(this.f3253d.get(str), t2);
            } finally {
                this.f3252c.readLock().unlock();
            }
        }

        /* renamed from: a */
        public boolean m3451a() {
            this.f3252c.writeLock().lock();
            try {
                if (this.f3254e) {
                    m3445a(this.f3253d);
                }
                this.f3252c.writeLock().unlock();
                return true;
            } catch (Throwable unused) {
                this.f3252c.writeLock().unlock();
                return false;
            }
        }

        /* renamed from: a */
        private void m3445a(final Map<String, Object> map) throws IOException {
            C2796v.m3386a(C2796v.m3385a(C2796v.f3197k), new InterfaceC2795u() { // from class: cn.fly.commons.z.a.1
                @Override // cn.fly.commons.InterfaceC2795u
                /* renamed from: a */
                public boolean mo2641a(FileLocker fileLocker) {
                    C2792r.m3360a(a.this.f3250a, a.this.m3447b(), map);
                    a.this.f3254e = false;
                    return false;
                }
            });
        }
    }

    /* renamed from: a */
    public static C2800z m3427a() {
        if (f3248a == null) {
            synchronized (C2800z.class) {
                try {
                    if (f3248a == null) {
                        f3248a = new C2800z();
                    }
                } finally {
                }
            }
        }
        return f3248a;
    }

    /* renamed from: b */
    public int m3432b() {
        a aVar = this.f3249b;
        String str = C2723ae.f2861e;
        int iIntValue = ((Integer) aVar.m3452b(str, -1)).intValue();
        if (iIntValue == -1 && (iIntValue = C2723ae.m2847b().m2864b(str, -1)) != -1) {
            m3431a(iIntValue);
        }
        return iIntValue;
    }

    /* renamed from: c */
    public int m3435c(int i2) {
        int iIntValue = ((Integer) this.f3249b.m3452b("key_wt_tms", Integer.valueOf(i2))).intValue();
        if (iIntValue != i2) {
            return iIntValue;
        }
        int iM2871c = C2723ae.m2847b().m2871c(i2);
        if (iM2871c != i2) {
            this.f3249b.m3450a("key_wt_tms", Integer.valueOf(iM2871c)).m3451a();
        }
        return iM2871c;
    }

    /* renamed from: d */
    public C2800z m3438d(int i2) {
        this.f3249b.m3450a("key_wt_dys", Integer.valueOf(Math.min(10000, i2)));
        return this;
    }

    /* renamed from: e */
    public C2800z m3440e(int i2) {
        this.f3249b.m3450a("key_lch_tms", Integer.valueOf(Math.min(10000, i2)));
        return this;
    }

    /* renamed from: d */
    public long m3437d() {
        if (!DH.SyncMtd.isAut()) {
            return System.currentTimeMillis();
        }
        long jLongValue = ((Long) this.f3249b.m3452b("key_fst_lnch_tm", 0L)).longValue();
        if (jLongValue > 0) {
            return jLongValue;
        }
        long jM2898u = C2723ae.m2847b().m2898u();
        if (jM2898u > 0) {
            m3428a(jM2898u).m3443h();
        } else {
            jM2898u = C2723ae.m2847b().m2889l();
            if (jM2898u > 0) {
                m3428a(jM2898u).m3443h();
            }
        }
        if (jM2898u == 0) {
            m3428a(System.currentTimeMillis()).m3443h();
        }
        return jM2898u;
    }

    /* renamed from: e */
    public int m3439e() {
        int iIntValue = ((Integer) this.f3249b.m3452b("key_lch_tms", Integer.MIN_VALUE)).intValue();
        if (iIntValue != Integer.MIN_VALUE) {
            return iIntValue;
        }
        int iM2890m = C2723ae.m2847b().m2890m();
        m3440e(iM2890m);
        return iM2890m;
    }

    /* renamed from: g */
    public boolean m3442g() {
        if (((Boolean) this.f3249b.m3452b("keyR_drt_lch", Boolean.FALSE)).booleanValue()) {
            return true;
        }
        boolean zM2891n = C2723ae.m2847b().m2891n();
        if (zM2891n) {
            this.f3249b.m3450a("keyR_drt_lch", Boolean.TRUE).m3451a();
        }
        return zM2891n;
    }

    /* renamed from: h */
    public boolean m3443h() {
        return this.f3249b.m3451a();
    }

    private C2800z() {
    }

    /* renamed from: f */
    public long m3441f() {
        long jCurrentTimeMillis = System.currentTimeMillis() - ((Long) m3434b("key_cvi", Long.valueOf(System.currentTimeMillis()))).longValue();
        if (jCurrentTimeMillis > 1000) {
            return jCurrentTimeMillis / 1000;
        }
        return 0L;
    }

    /* renamed from: b */
    public int m3433b(int i2) {
        int iIntValue = ((Integer) this.f3249b.m3452b("key_wt_dys", Integer.valueOf(i2))).intValue();
        if (iIntValue != i2) {
            return iIntValue;
        }
        int iM2863b = C2723ae.m2847b().m2863b(i2);
        if (iM2863b != i2) {
            this.f3249b.m3450a("key_wt_dys", Integer.valueOf(iM2863b)).m3451a();
        }
        return iM2863b;
    }

    /* renamed from: c */
    public void m3436c() {
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (!TextUtils.equals((String) this.f3249b.m3452b("key_acv", FlySDK.SDK_VERSION_NAME), DH.SyncMtd.getAppVersionName())) {
                m3429a("key_acv", DH.SyncMtd.getAppVersionName()).m3429a("key_cvi", Long.valueOf(System.currentTimeMillis())).m3443h();
            } else if (jCurrentTimeMillis == ((Long) this.f3249b.m3452b("key_cvi", Long.valueOf(jCurrentTimeMillis))).longValue()) {
                m3429a("key_cvi", Long.valueOf(System.currentTimeMillis())).m3443h();
            }
        } catch (Throwable th) {
            FlyLog.getInstance().d(th);
        }
    }

    /* renamed from: a */
    public void m3431a(int i2) {
        this.f3249b.m3450a(C2723ae.f2861e, Integer.valueOf(i2)).m3451a();
    }

    /* renamed from: b */
    public <T> T m3434b(String str, T t2) {
        return (T) this.f3249b.m3452b(str, t2);
    }

    /* renamed from: a */
    public C2800z m3428a(long j2) {
        if (DH.SyncMtd.isAut()) {
            this.f3249b.m3450a("key_fst_lnch_tm", Long.valueOf(j2));
        }
        return this;
    }

    /* renamed from: a */
    public C2800z m3430a(boolean z) {
        this.f3249b.m3450a("keyR_drt_lch", Boolean.valueOf(z));
        return this;
    }

    /* renamed from: a */
    public C2800z m3429a(String str, Object obj) {
        this.f3249b.m3450a(str, obj);
        return this;
    }
}
