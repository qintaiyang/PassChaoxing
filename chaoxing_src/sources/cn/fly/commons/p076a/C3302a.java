package cn.fly.commons.p076a;

import cn.fly.commons.C3322ae;
import cn.fly.commons.C3387n;
import cn.fly.tools.FlyLog;
import java.util.HashMap;
import java.util.Map;

/* renamed from: cn.fly.commons.a.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C3302a extends AbstractRunnableC3304c {

    /* renamed from: c */
    private static volatile long f4677c;

    /* renamed from: d */
    private static volatile HashMap<Long, Long> f4678d;

    public C3302a() {
        super(C3387n.m6897a("002bg"), 0L, C3387n.m6897a("005bg6chDbh"), 900L, 0L);
        if (f4678d == null) {
            f4677c = System.currentTimeMillis();
            f4678d = C3322ae.m6432b().m6468g();
        }
    }

    /* renamed from: n */
    private void m6247n() {
        try {
            HashMap<String, Object> map = new HashMap<>();
            for (Map.Entry<Long, Long> entry : f4678d.entrySet()) {
                if (entry != null) {
                    map.put(C3387n.m6897a("008ebZbe%caf.db'g"), entry.getKey());
                    map.put(C3387n.m6897a("008[babebh'bgGbgbiSc"), entry.getValue());
                }
            }
            m6277a("ARSTAMT", map);
            C3322ae.m6432b().m6442a(C3322ae.f4811f, System.currentTimeMillis());
            if (f4678d != null) {
                f4678d.clear();
            }
            C3322ae.m6432b().m6447a((HashMap<Long, Long>) null);
        } catch (Throwable th2) {
            FlyLog.getInstance().m7936w(th2);
        }
    }

    @Override // cn.fly.commons.p076a.AbstractRunnableC3304c
    /* renamed from: a */
    public void mo6248a() {
        if (f4678d == null) {
            f4678d = new HashMap<>();
        }
        for (Map.Entry<Long, Long> entry : f4678d.entrySet()) {
            if (entry != null && entry.getKey().longValue() != f4677c) {
                m6247n();
            }
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - f4677c;
        f4678d.put(Long.valueOf(f4677c), Long.valueOf(jCurrentTimeMillis));
        C3322ae.m6432b().m6447a(f4678d);
        long jM6450b = C3322ae.m6432b().m6450b(C3322ae.f4811f, 0L);
        long jMo6291m = mo6291m() * 1000;
        if (jCurrentTimeMillis < jMo6291m || System.currentTimeMillis() - jM6450b <= jMo6291m) {
            return;
        }
        m6247n();
    }

    @Override // cn.fly.commons.p076a.AbstractRunnableC3304c
    /* renamed from: b */
    public void mo6249b() {
        long jLongValue = ((Long) m6270a(m6283e(), (String) 0L)).longValue();
        if (jLongValue > 0 && jLongValue < 604800) {
            m6267a(jLongValue);
        }
    }
}
