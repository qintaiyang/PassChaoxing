package cn.fly.commons.p028a;

import cn.fly.commons.C2723ae;
import cn.fly.commons.C2788n;
import cn.fly.tools.FlyLog;
import java.util.HashMap;
import java.util.Map;

/* renamed from: cn.fly.commons.a.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2703a extends AbstractRunnableC2705c {

    /* renamed from: c */
    private static volatile long f2728c;

    /* renamed from: d */
    private static volatile HashMap<Long, Long> f2729d;

    public C2703a() {
        super(C2788n.m3334a("002bg"), 0L, C2788n.m3334a("005bg6chDbh"), 900L, 0L);
        if (f2729d == null) {
            f2728c = System.currentTimeMillis();
            f2729d = C2723ae.m2847b().m2883g();
        }
    }

    /* renamed from: n */
    private void m2651n() {
        try {
            HashMap<String, Object> map = new HashMap<>();
            for (Map.Entry<Long, Long> entry : f2729d.entrySet()) {
                if (entry != null) {
                    map.put(C2788n.m3334a("008ebZbe%caf.db'g"), entry.getKey());
                    map.put(C2788n.m3334a("008[babebh'bgGbgbiSc"), entry.getValue());
                }
            }
            m2681a("ARSTAMT", map);
            C2723ae.m2847b().m2857a(C2723ae.f2862f, System.currentTimeMillis());
            if (f2729d != null) {
                f2729d.clear();
            }
            C2723ae.m2847b().m2862a((HashMap<Long, Long>) null);
        } catch (Throwable th) {
            FlyLog.getInstance().w(th);
        }
    }

    @Override // cn.fly.commons.p028a.AbstractRunnableC2705c
    /* renamed from: a */
    public void mo2652a() {
        if (f2729d == null) {
            f2729d = new HashMap<>();
        }
        for (Map.Entry<Long, Long> entry : f2729d.entrySet()) {
            if (entry != null && entry.getKey().longValue() != f2728c) {
                m2651n();
            }
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - f2728c;
        f2729d.put(Long.valueOf(f2728c), Long.valueOf(jCurrentTimeMillis));
        C2723ae.m2847b().m2862a(f2729d);
        long jM2865b = C2723ae.m2847b().m2865b(C2723ae.f2862f, 0L);
        long jMo2695m = mo2695m() * 1000;
        if (jCurrentTimeMillis < jMo2695m || System.currentTimeMillis() - jM2865b <= jMo2695m) {
            return;
        }
        m2651n();
    }

    @Override // cn.fly.commons.p028a.AbstractRunnableC2705c
    /* renamed from: b */
    public void mo2653b() {
        long jLongValue = ((Long) m2674a(m2687e(), (String) 0L)).longValue();
        if (jLongValue > 0 && jLongValue < 604800) {
            m2671a(jLongValue);
        }
    }
}
