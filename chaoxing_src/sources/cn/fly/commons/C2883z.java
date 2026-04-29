package cn.fly.commons;

import android.text.TextUtils;
import cn.fly.FlySDK;
import cn.fly.tools.FlyLog;
import cn.fly.tools.utils.C2963DH;
import cn.fly.tools.utils.FileLocker;
import cn.fly.tools.utils.ResHelper;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* renamed from: cn.fly.commons.z */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2883z {

    /* renamed from: a */
    private static volatile C2883z f3490a;

    /* renamed from: b */
    private a f3491b = new a();

    /* renamed from: cn.fly.commons.z$a */
    public static class a {

        /* renamed from: a */
        private final File f3492a;

        /* renamed from: b */
        private volatile byte[] f3493b;

        /* renamed from: c */
        private final ReentrantReadWriteLock f3494c;

        /* renamed from: d */
        private Map<String, Object> f3495d;

        /* renamed from: e */
        private volatile boolean f3496e;

        /* renamed from: c */
        private Map<String, Object> m3717c() {
            final Map<String, Object>[] mapArr = {null};
            C2879v.m3657a(C2879v.m3656a(C2879v.f3439k), new InterfaceC2878u() { // from class: cn.fly.commons.z.a.2
                @Override // cn.fly.commons.InterfaceC2878u
                /* renamed from: a */
                public boolean mo2946a(FileLocker fileLocker) {
                    try {
                        mapArr[0] = (Map) C2875r.m3623a(a.this.f3492a, a.this.m3715b());
                    } catch (Throwable th) {
                        FlyLog.getInstance().m4629d(th);
                    }
                    return false;
                }
            });
            return mapArr[0];
        }

        private a() {
            Map<String, Object> mapM3717c;
            this.f3494c = new ReentrantReadWriteLock();
            this.f3495d = new HashMap();
            this.f3496e = false;
            File dataCacheFile = ResHelper.getDataCacheFile(FlySDK.getContext(), C2872o.m3608a("0054dl!jj<dchf"));
            this.f3492a = dataCacheFile;
            if (!dataCacheFile.exists() || dataCacheFile.length() <= 0 || (mapM3717c = m3717c()) == null || mapM3717c.isEmpty()) {
                return;
            }
            this.f3495d.putAll(mapM3717c);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: b */
        public byte[] m3715b() {
            if (this.f3493b == null) {
                try {
                    this.f3493b = C2872o.m3608a("016MdjWdeMdcdk%d=dcff3d6dcejhfhejfhlhi").getBytes("UTF-8");
                } catch (Throwable unused) {
                }
            }
            return this.f3493b;
        }

        /* renamed from: a */
        public a m3718a(String str, Object obj) {
            this.f3494c.writeLock().lock();
            try {
                this.f3495d.put(str, obj);
                this.f3496e = true;
                return this;
            } finally {
                this.f3494c.writeLock().unlock();
            }
        }

        /* renamed from: b */
        public <T> T m3720b(String str, T t9) {
            this.f3494c.readLock().lock();
            try {
                return (T) ResHelper.forceCast(this.f3495d.get(str), t9);
            } finally {
                this.f3494c.readLock().unlock();
            }
        }

        /* renamed from: a */
        public boolean m3719a() {
            this.f3494c.writeLock().lock();
            try {
                if (this.f3496e) {
                    m3713a(this.f3495d);
                }
                this.f3494c.writeLock().unlock();
                return true;
            } catch (Throwable unused) {
                this.f3494c.writeLock().unlock();
                return false;
            }
        }

        /* renamed from: a */
        private void m3713a(final Map<String, Object> map) throws IOException {
            C2879v.m3657a(C2879v.m3656a(C2879v.f3439k), new InterfaceC2878u() { // from class: cn.fly.commons.z.a.1
                @Override // cn.fly.commons.InterfaceC2878u
                /* renamed from: a */
                public boolean mo2946a(FileLocker fileLocker) {
                    C2875r.m3632a(a.this.f3492a, a.this.m3715b(), map);
                    a.this.f3496e = false;
                    return false;
                }
            });
        }
    }

    /* renamed from: a */
    public static C2883z m3695a() {
        if (f3490a == null) {
            synchronized (C2883z.class) {
                try {
                    if (f3490a == null) {
                        f3490a = new C2883z();
                    }
                } finally {
                }
            }
        }
        return f3490a;
    }

    /* renamed from: b */
    public int m3700b() {
        a aVar = this.f3491b;
        String str = C2806ae.f3103e;
        int iIntValue = ((Integer) aVar.m3720b(str, -1)).intValue();
        if (iIntValue == -1 && (iIntValue = C2806ae.m3141b().m3158b(str, -1)) != -1) {
            m3699a(iIntValue);
        }
        return iIntValue;
    }

    /* renamed from: c */
    public int m3703c(int i9) {
        int iIntValue = ((Integer) this.f3491b.m3720b("key_wt_tms", Integer.valueOf(i9))).intValue();
        if (iIntValue != i9) {
            return iIntValue;
        }
        int iM3165c = C2806ae.m3141b().m3165c(i9);
        if (iM3165c != i9) {
            this.f3491b.m3718a("key_wt_tms", Integer.valueOf(iM3165c)).m3719a();
        }
        return iM3165c;
    }

    /* renamed from: d */
    public C2883z m3706d(int i9) {
        this.f3491b.m3718a("key_wt_dys", Integer.valueOf(Math.min(10000, i9)));
        return this;
    }

    /* renamed from: e */
    public C2883z m3708e(int i9) {
        this.f3491b.m3718a("key_lch_tms", Integer.valueOf(Math.min(10000, i9)));
        return this;
    }

    /* renamed from: d */
    public long m3705d() {
        if (!C2963DH.SyncMtd.isAut()) {
            return System.currentTimeMillis();
        }
        long jLongValue = ((Long) this.f3491b.m3720b("key_fst_lnch_tm", 0L)).longValue();
        if (jLongValue > 0) {
            return jLongValue;
        }
        long jM3192u = C2806ae.m3141b().m3192u();
        if (jM3192u > 0) {
            m3696a(jM3192u).m3711h();
        } else {
            jM3192u = C2806ae.m3141b().m3183l();
            if (jM3192u > 0) {
                m3696a(jM3192u).m3711h();
            }
        }
        if (jM3192u == 0) {
            m3696a(System.currentTimeMillis()).m3711h();
        }
        return jM3192u;
    }

    /* renamed from: e */
    public int m3707e() {
        int iIntValue = ((Integer) this.f3491b.m3720b("key_lch_tms", Integer.MIN_VALUE)).intValue();
        if (iIntValue != Integer.MIN_VALUE) {
            return iIntValue;
        }
        int iM3184m = C2806ae.m3141b().m3184m();
        m3708e(iM3184m);
        return iM3184m;
    }

    /* renamed from: g */
    public boolean m3710g() {
        if (((Boolean) this.f3491b.m3720b("keyR_drt_lch", Boolean.FALSE)).booleanValue()) {
            return true;
        }
        boolean zM3185n = C2806ae.m3141b().m3185n();
        if (zM3185n) {
            this.f3491b.m3718a("keyR_drt_lch", Boolean.TRUE).m3719a();
        }
        return zM3185n;
    }

    /* renamed from: h */
    public boolean m3711h() {
        return this.f3491b.m3719a();
    }

    private C2883z() {
    }

    /* renamed from: f */
    public long m3709f() {
        long jCurrentTimeMillis = System.currentTimeMillis() - ((Long) m3702b("key_cvi", Long.valueOf(System.currentTimeMillis()))).longValue();
        if (jCurrentTimeMillis > 1000) {
            return jCurrentTimeMillis / 1000;
        }
        return 0L;
    }

    /* renamed from: b */
    public int m3701b(int i9) {
        int iIntValue = ((Integer) this.f3491b.m3720b("key_wt_dys", Integer.valueOf(i9))).intValue();
        if (iIntValue != i9) {
            return iIntValue;
        }
        int iM3157b = C2806ae.m3141b().m3157b(i9);
        if (iM3157b != i9) {
            this.f3491b.m3718a("key_wt_dys", Integer.valueOf(iM3157b)).m3719a();
        }
        return iM3157b;
    }

    /* renamed from: c */
    public void m3704c() {
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (!TextUtils.equals((String) this.f3491b.m3720b("key_acv", FlySDK.SDK_VERSION_NAME), C2963DH.SyncMtd.getAppVersionName())) {
                m3697a("key_acv", C2963DH.SyncMtd.getAppVersionName()).m3697a("key_cvi", Long.valueOf(System.currentTimeMillis())).m3711h();
            } else if (jCurrentTimeMillis == ((Long) this.f3491b.m3720b("key_cvi", Long.valueOf(jCurrentTimeMillis))).longValue()) {
                m3697a("key_cvi", Long.valueOf(System.currentTimeMillis())).m3711h();
            }
        } catch (Throwable th) {
            FlyLog.getInstance().m4629d(th);
        }
    }

    /* renamed from: a */
    public void m3699a(int i9) {
        this.f3491b.m3718a(C2806ae.f3103e, Integer.valueOf(i9)).m3719a();
    }

    /* renamed from: b */
    public <T> T m3702b(String str, T t9) {
        return (T) this.f3491b.m3720b(str, t9);
    }

    /* renamed from: a */
    public C2883z m3696a(long j9) {
        if (C2963DH.SyncMtd.isAut()) {
            this.f3491b.m3718a("key_fst_lnch_tm", Long.valueOf(j9));
        }
        return this;
    }

    /* renamed from: a */
    public C2883z m3698a(boolean z9) {
        this.f3491b.m3718a("keyR_drt_lch", Boolean.valueOf(z9));
        return this;
    }

    /* renamed from: a */
    public C2883z m3697a(String str, Object obj) {
        this.f3491b.m3718a(str, obj);
        return this;
    }
}
