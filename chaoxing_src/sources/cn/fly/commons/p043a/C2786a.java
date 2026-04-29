package cn.fly.commons.p043a;

import cn.fly.commons.C2806ae;
import cn.fly.commons.C2871n;
import cn.fly.tools.FlyLog;
import java.util.HashMap;
import java.util.Map;

/* renamed from: cn.fly.commons.a.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2786a extends AbstractRunnableC2788c {

    /* renamed from: c */
    private static volatile long f2970c;

    /* renamed from: d */
    private static volatile HashMap<Long, Long> f2971d;

    public C2786a() {
        super(C2871n.m3606a("002bg"), 0L, C2871n.m3606a("005bg6chDbh"), 900L, 0L);
        if (f2971d == null) {
            f2970c = System.currentTimeMillis();
            f2971d = C2806ae.m3141b().m3177g();
        }
    }

    /* renamed from: n */
    private void m2956n() {
        try {
            HashMap<String, Object> map = new HashMap<>();
            for (Map.Entry<Long, Long> entry : f2971d.entrySet()) {
                if (entry != null) {
                    map.put(C2871n.m3606a("008ebZbe%caf.db'g"), entry.getKey());
                    map.put(C2871n.m3606a("008[babebh'bgGbgbiSc"), entry.getValue());
                }
            }
            m2986a("ARSTAMT", map);
            C2806ae.m3141b().m3151a(C2806ae.f3104f, System.currentTimeMillis());
            if (f2971d != null) {
                f2971d.clear();
            }
            C2806ae.m3141b().m3156a((HashMap<Long, Long>) null);
        } catch (Throwable th) {
            FlyLog.getInstance().m4645w(th);
        }
    }

    @Override // cn.fly.commons.p043a.AbstractRunnableC2788c
    /* renamed from: a */
    public void mo2957a() {
        if (f2971d == null) {
            f2971d = new HashMap<>();
        }
        for (Map.Entry<Long, Long> entry : f2971d.entrySet()) {
            if (entry != null && entry.getKey().longValue() != f2970c) {
                m2956n();
            }
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - f2970c;
        f2971d.put(Long.valueOf(f2970c), Long.valueOf(jCurrentTimeMillis));
        C2806ae.m3141b().m3156a(f2971d);
        long jM3159b = C2806ae.m3141b().m3159b(C2806ae.f3104f, 0L);
        long jMo3000m = mo3000m() * 1000;
        if (jCurrentTimeMillis < jMo3000m || System.currentTimeMillis() - jM3159b <= jMo3000m) {
            return;
        }
        m2956n();
    }

    @Override // cn.fly.commons.p043a.AbstractRunnableC2788c
    /* renamed from: b */
    public void mo2958b() {
        long jLongValue = ((Long) m2979a(m2992e(), (String) 0L)).longValue();
        if (jLongValue > 0 && jLongValue < 604800) {
            m2976a(jLongValue);
        }
    }
}
