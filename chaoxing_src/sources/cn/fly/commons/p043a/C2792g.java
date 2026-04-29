package cn.fly.commons.p043a;

import cn.fly.commons.C2806ae;
import cn.fly.commons.C2870m;
import cn.fly.commons.C2872o;
import cn.fly.commons.InterfaceC2869l;
import cn.fly.tools.FlyLog;
import java.util.HashMap;
import java.util.Map;

/* renamed from: cn.fly.commons.a.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2792g extends AbstractRunnableC2788c {

    /* renamed from: c */
    private static InterfaceC2869l f3017c;

    /* renamed from: d */
    private static final String f3018d = C2872o.m3608a("014OehHfPecdhXdci]didd.f.dh=gQdkej");

    /* renamed from: o */
    private synchronized boolean m3023o() {
        if (f3017c != null) {
            return false;
        }
        f3017c = new InterfaceC2869l() { // from class: cn.fly.commons.a.g.1

            /* renamed from: b */
            private volatile long f3020b = 0;

            @Override // cn.fly.commons.InterfaceC2869l
            /* renamed from: a */
            public void mo3024a(boolean z9, boolean z10, long j9) {
                if (z10) {
                    this.f3020b = System.currentTimeMillis();
                    C2792g.this.m2977a(new Long[]{0L, Long.valueOf(this.f3020b), Long.valueOf(this.f3020b)});
                    RunnableC2789d.m3002a().m3007b(C2792g.this, 0L, 1);
                }
                if (!z9) {
                    if (j9 > 0) {
                        C2792g.this.m2977a(new Long[]{2L, Long.valueOf(this.f3020b), Long.valueOf(System.currentTimeMillis())});
                        RunnableC2789d.m3002a().m3007b(C2792g.this, 0L, 1);
                        return;
                    }
                    return;
                }
                if (z10) {
                    return;
                }
                this.f3020b = System.currentTimeMillis();
                C2792g.this.m2977a(new Long[]{1L, Long.valueOf(this.f3020b), Long.valueOf(this.f3020b)});
                RunnableC2789d.m3002a().m3007b(C2792g.this, 0L, 0);
            }
        };
        C2870m.m3588a().m3603a(f3017c);
        return true;
    }

    @Override // cn.fly.commons.p043a.AbstractRunnableC2788c
    /* renamed from: a */
    public void mo2957a() {
        if (m2995h()) {
            return;
        }
        Long[] lArr = (Long[]) this.f2980b;
        long jLongValue = lArr[0].longValue();
        long jLongValue2 = lArr[1].longValue();
        long jLongValue3 = (jLongValue != 3 || lArr.length >= 3) ? lArr[2].longValue() : System.currentTimeMillis();
        if (jLongValue == 0) {
            m3022n();
            m3020a(jLongValue2, jLongValue3);
            m3021b(jLongValue2);
        } else if (jLongValue != 1 && jLongValue != 3) {
            if (jLongValue == 2) {
                m3020a(jLongValue2, jLongValue3);
            }
        } else {
            if (jLongValue == 1) {
                m3022n();
            }
            m3020a(jLongValue2, jLongValue3);
            m3021b(jLongValue2);
        }
    }

    public C2792g() {
        super(C2872o.m3608a("002+ffdi"), 0L, C2872o.m3608a("0058ffdiejJdj"), 30L, 0L);
    }

    /* renamed from: b */
    private void m3021b(long j9) {
        if (!C2870m.m3588a().m3604b()) {
            m2977a(new Long[]{3L, Long.valueOf(j9)});
            RunnableC2789d.m3002a().m3007b(this, mo3000m(), 0);
        }
    }

    /* renamed from: n */
    private void m3022n() {
        try {
            HashMap map = (HashMap) C2806ae.m3141b().m3166c(f3018d, null);
            if (map != null && !map.isEmpty()) {
                for (Map.Entry entry : map.entrySet()) {
                    long jLongValue = ((Long) entry.getKey()).longValue();
                    Long l9 = (Long) entry.getValue();
                    long jLongValue2 = l9.longValue() - jLongValue;
                    if (jLongValue2 > 0) {
                        HashMap<String, Object> map2 = new HashMap<>();
                        map2.put(C2872o.m3608a("005Gdg$ei$diLg"), l9);
                        map2.put(C2872o.m3608a("008'djdg6ei<didfXf6fi"), Long.valueOf(jLongValue2));
                        m2986a("BKIOMT", map2);
                    }
                }
                C2806ae.m3141b().m3161b(f3018d);
            }
        } catch (Throwable th) {
            FlyLog.getInstance().m4645w(th);
        }
    }

    @Override // cn.fly.commons.p043a.AbstractRunnableC2788c
    /* renamed from: d */
    public void mo2991d() {
        m3023o();
    }

    /* renamed from: a */
    private void m3020a(long j9, long j10) {
        try {
            C2806ae c2806aeM3141b = C2806ae.m3141b();
            String str = f3018d;
            HashMap map = (HashMap) c2806aeM3141b.m3166c(str, null);
            if (map == null) {
                map = new HashMap();
            }
            map.put(Long.valueOf(j9), Long.valueOf(j10));
            C2806ae.m3141b().m3162b(str, map);
        } catch (Throwable th) {
            FlyLog.getInstance().m4645w(th);
        }
    }
}
