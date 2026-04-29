package cn.fly.commons.p076a;

import cn.fly.commons.C3322ae;
import cn.fly.commons.C3386m;
import cn.fly.commons.C3388o;
import cn.fly.commons.InterfaceC3385l;
import cn.fly.tools.FlyLog;
import java.util.HashMap;
import java.util.Map;

/* renamed from: cn.fly.commons.a.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C3308g extends AbstractRunnableC3304c {

    /* renamed from: c */
    private static InterfaceC3385l f4724c;

    /* renamed from: d */
    private static final String f4725d = C3388o.m6899a("014OehHfPecdhXdci]didd.f.dh=gQdkej");

    /* renamed from: o */
    private synchronized boolean m6314o() {
        if (f4724c != null) {
            return false;
        }
        f4724c = new InterfaceC3385l() { // from class: cn.fly.commons.a.g.1

            /* renamed from: b */
            private volatile long f4727b = 0;

            @Override // cn.fly.commons.InterfaceC3385l
            /* renamed from: a */
            public void mo6315a(boolean z11, boolean z12, long j11) {
                if (z12) {
                    this.f4727b = System.currentTimeMillis();
                    C3308g.this.m6268a(new Long[]{0L, Long.valueOf(this.f4727b), Long.valueOf(this.f4727b)});
                    RunnableC3305d.m6293a().m6298b(C3308g.this, 0L, 1);
                }
                if (!z11) {
                    if (j11 > 0) {
                        C3308g.this.m6268a(new Long[]{2L, Long.valueOf(this.f4727b), Long.valueOf(System.currentTimeMillis())});
                        RunnableC3305d.m6293a().m6298b(C3308g.this, 0L, 1);
                        return;
                    }
                    return;
                }
                if (z12) {
                    return;
                }
                this.f4727b = System.currentTimeMillis();
                C3308g.this.m6268a(new Long[]{1L, Long.valueOf(this.f4727b), Long.valueOf(this.f4727b)});
                RunnableC3305d.m6293a().m6298b(C3308g.this, 0L, 0);
            }
        };
        C3386m.m6879a().m6894a(f4724c);
        return true;
    }

    @Override // cn.fly.commons.p076a.AbstractRunnableC3304c
    /* renamed from: a */
    public void mo6248a() {
        if (m6286h()) {
            return;
        }
        Long[] lArr = (Long[]) this.f4687b;
        long jLongValue = lArr[0].longValue();
        long jLongValue2 = lArr[1].longValue();
        long jLongValue3 = (jLongValue != 3 || lArr.length >= 3) ? lArr[2].longValue() : System.currentTimeMillis();
        if (jLongValue == 0) {
            m6313n();
            m6311a(jLongValue2, jLongValue3);
            m6312b(jLongValue2);
        } else if (jLongValue != 1 && jLongValue != 3) {
            if (jLongValue == 2) {
                m6311a(jLongValue2, jLongValue3);
            }
        } else {
            if (jLongValue == 1) {
                m6313n();
            }
            m6311a(jLongValue2, jLongValue3);
            m6312b(jLongValue2);
        }
    }

    public C3308g() {
        super(C3388o.m6899a("002+ffdi"), 0L, C3388o.m6899a("0058ffdiejJdj"), 30L, 0L);
    }

    /* renamed from: b */
    private void m6312b(long j11) {
        if (!C3386m.m6879a().m6895b()) {
            m6268a(new Long[]{3L, Long.valueOf(j11)});
            RunnableC3305d.m6293a().m6298b(this, mo6291m(), 0);
        }
    }

    /* renamed from: n */
    private void m6313n() {
        try {
            HashMap map = (HashMap) C3322ae.m6432b().m6457c(f4725d, null);
            if (map != null && !map.isEmpty()) {
                for (Map.Entry entry : map.entrySet()) {
                    long jLongValue = ((Long) entry.getKey()).longValue();
                    Long l11 = (Long) entry.getValue();
                    long jLongValue2 = l11.longValue() - jLongValue;
                    if (jLongValue2 > 0) {
                        HashMap<String, Object> map2 = new HashMap<>();
                        map2.put(C3388o.m6899a("005Gdg$ei$diLg"), l11);
                        map2.put(C3388o.m6899a("008'djdg6ei<didfXf6fi"), Long.valueOf(jLongValue2));
                        m6277a("BKIOMT", map2);
                    }
                }
                C3322ae.m6432b().m6452b(f4725d);
            }
        } catch (Throwable th2) {
            FlyLog.getInstance().m7936w(th2);
        }
    }

    @Override // cn.fly.commons.p076a.AbstractRunnableC3304c
    /* renamed from: d */
    public void mo6282d() {
        m6314o();
    }

    /* renamed from: a */
    private void m6311a(long j11, long j12) {
        try {
            C3322ae c3322aeM6432b = C3322ae.m6432b();
            String str = f4725d;
            HashMap map = (HashMap) c3322aeM6432b.m6457c(str, null);
            if (map == null) {
                map = new HashMap();
            }
            map.put(Long.valueOf(j11), Long.valueOf(j12));
            C3322ae.m6432b().m6453b(str, map);
        } catch (Throwable th2) {
            FlyLog.getInstance().m7936w(th2);
        }
    }
}
