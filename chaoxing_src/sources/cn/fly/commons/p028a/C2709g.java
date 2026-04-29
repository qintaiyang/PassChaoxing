package cn.fly.commons.p028a;

import cn.fly.commons.C2723ae;
import cn.fly.commons.C2787m;
import cn.fly.commons.C2789o;
import cn.fly.commons.InterfaceC2786l;
import cn.fly.tools.FlyLog;
import java.util.HashMap;
import java.util.Map;

/* renamed from: cn.fly.commons.a.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2709g extends AbstractRunnableC2705c {

    /* renamed from: c */
    private static InterfaceC2786l f2775c;

    /* renamed from: d */
    private static final String f2776d = C2789o.m3336a("014OehHfPecdhXdci]didd.f.dh=gQdkej");

    /* renamed from: o */
    private synchronized boolean m2723o() {
        if (f2775c != null) {
            return false;
        }
        f2775c = new InterfaceC2786l() { // from class: cn.fly.commons.a.g.1

            /* renamed from: b */
            private volatile long f2778b = 0;

            @Override // cn.fly.commons.InterfaceC2786l
            /* renamed from: a */
            public void mo2724a(boolean z, boolean z2, long j2) {
                if (z2) {
                    this.f2778b = System.currentTimeMillis();
                    C2709g.this.m2672a(new Long[]{0L, Long.valueOf(this.f2778b), Long.valueOf(this.f2778b)});
                    RunnableC2706d.m2700a().m2705b(C2709g.this, 0L, 1);
                }
                if (!z) {
                    if (j2 > 0) {
                        C2709g.this.m2672a(new Long[]{2L, Long.valueOf(this.f2778b), Long.valueOf(System.currentTimeMillis())});
                        RunnableC2706d.m2700a().m2705b(C2709g.this, 0L, 1);
                        return;
                    }
                    return;
                }
                if (z2) {
                    return;
                }
                this.f2778b = System.currentTimeMillis();
                C2709g.this.m2672a(new Long[]{1L, Long.valueOf(this.f2778b), Long.valueOf(this.f2778b)});
                RunnableC2706d.m2700a().m2705b(C2709g.this, 0L, 0);
            }
        };
        C2787m.m3316a().m3331a(f2775c);
        return true;
    }

    @Override // cn.fly.commons.p028a.AbstractRunnableC2705c
    /* renamed from: a */
    public void mo2652a() {
        if (m2690h()) {
            return;
        }
        Long[] lArr = (Long[]) this.f2738b;
        long jLongValue = lArr[0].longValue();
        long jLongValue2 = lArr[1].longValue();
        long jLongValue3 = (jLongValue != 3 || lArr.length >= 3) ? lArr[2].longValue() : System.currentTimeMillis();
        if (jLongValue == 0) {
            m2722n();
            m2720a(jLongValue2, jLongValue3);
            m2721b(jLongValue2);
        } else if (jLongValue != 1 && jLongValue != 3) {
            if (jLongValue == 2) {
                m2720a(jLongValue2, jLongValue3);
            }
        } else {
            if (jLongValue == 1) {
                m2722n();
            }
            m2720a(jLongValue2, jLongValue3);
            m2721b(jLongValue2);
        }
    }

    public C2709g() {
        super(C2789o.m3336a("002+ffdi"), 0L, C2789o.m3336a("0058ffdiejJdj"), 30L, 0L);
    }

    /* renamed from: b */
    private void m2721b(long j2) {
        if (!C2787m.m3316a().m3332b()) {
            m2672a(new Long[]{3L, Long.valueOf(j2)});
            RunnableC2706d.m2700a().m2705b(this, mo2695m(), 0);
        }
    }

    /* renamed from: n */
    private void m2722n() {
        try {
            HashMap map = (HashMap) C2723ae.m2847b().m2872c(f2776d, null);
            if (map != null && !map.isEmpty()) {
                for (Map.Entry entry : map.entrySet()) {
                    long jLongValue = ((Long) entry.getKey()).longValue();
                    Long l2 = (Long) entry.getValue();
                    long jLongValue2 = l2.longValue() - jLongValue;
                    if (jLongValue2 > 0) {
                        HashMap<String, Object> map2 = new HashMap<>();
                        map2.put(C2789o.m3336a("005Gdg$ei$diLg"), l2);
                        map2.put(C2789o.m3336a("008'djdg6ei<didfXf6fi"), Long.valueOf(jLongValue2));
                        m2681a("BKIOMT", map2);
                    }
                }
                C2723ae.m2847b().m2867b(f2776d);
            }
        } catch (Throwable th) {
            FlyLog.getInstance().w(th);
        }
    }

    @Override // cn.fly.commons.p028a.AbstractRunnableC2705c
    /* renamed from: d */
    public void mo2686d() {
        m2723o();
    }

    /* renamed from: a */
    private void m2720a(long j2, long j3) {
        try {
            C2723ae c2723aeM2847b = C2723ae.m2847b();
            String str = f2776d;
            HashMap map = (HashMap) c2723aeM2847b.m2872c(str, null);
            if (map == null) {
                map = new HashMap();
            }
            map.put(Long.valueOf(j2), Long.valueOf(j3));
            C2723ae.m2847b().m2868b(str, map);
        } catch (Throwable th) {
            FlyLog.getInstance().w(th);
        }
    }
}
