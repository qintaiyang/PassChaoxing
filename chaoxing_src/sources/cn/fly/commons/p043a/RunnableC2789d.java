package cn.fly.commons.p043a;

import cn.fly.commons.C2803ab;
import cn.fly.commons.C2804ac;
import cn.fly.commons.C2811c;
import cn.fly.commons.C2858e;
import cn.fly.commons.C2871n;
import cn.fly.tools.utils.ResHelper;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;

@NBSInstrumented
/* renamed from: cn.fly.commons.a.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class RunnableC2789d implements Runnable {

    /* renamed from: a */
    private static volatile RunnableC2789d f3002a;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    /* renamed from: b */
    private final AtomicBoolean f3003b = new AtomicBoolean(false);

    /* renamed from: c */
    private final ArrayList<AbstractRunnableC2788c> f3004c = new ArrayList<>();

    /* renamed from: a */
    public static RunnableC2789d m3002a() {
        if (f3002a == null) {
            synchronized (C2803ab.class) {
                try {
                    if (f3002a == null) {
                        f3002a = new RunnableC2789d();
                    }
                } finally {
                }
            }
        }
        return f3002a;
    }

    /* renamed from: b */
    public void m3006b() {
        if (this.f3003b.compareAndSet(false, true)) {
            m3004a(new C2786a());
            m3004a(new C2787b());
            m3004a(new C2790e());
            m3004a(new C2791f());
            m3004a(new C2796k());
            C2792g c2792g = new C2792g();
            c2792g.m2978a(true);
            m3004a(c2792g);
            m3004a(new C2793h());
            m3004a(new C2795j());
            m3004a(new C2794i());
            m3004a(new C2798m());
            m3004a(new C2799n());
            m3004a(new C2800o());
            C2804ac.f3080a.execute(this);
        }
    }

    private RunnableC2789d() {
    }

    /* renamed from: c */
    private long m3003c() {
        return ((Integer) ResHelper.forceCast(C2811c.m3241a(C2871n.m3606a("0035bhYhg"), 300), 300)).intValue() * 1000;
    }

    @Override // java.lang.Runnable
    public void run() {
        NBSRunnableInstrumentation.preRunMethod(this);
        if (this.f3004c.size() > 0) {
            if (C2811c.m3274e() && C2858e.m3512j()) {
                try {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    Iterator<AbstractRunnableC2788c> it = this.f3004c.iterator();
                    while (it.hasNext()) {
                        AbstractRunnableC2788c next = it.next();
                        if (next.m2995h() || (!next.m2990c() && jCurrentTimeMillis >= next.m2998k())) {
                            next.m2996i();
                        }
                    }
                } catch (Throwable unused) {
                }
                C2797l.m3049a().m3060b(m3003c(), this);
            } else {
                C2797l.m3049a().m3060b(60000L, this);
            }
        } else {
            C2797l.m3049a().m3060b(m3003c(), this);
        }
        NBSRunnableInstrumentation.sufRunMethod(this);
    }

    /* renamed from: a */
    public <T extends AbstractRunnableC2788c> void m3004a(T t9) {
        this.f3004c.add(t9);
    }

    /* renamed from: a */
    public void m3005a(AbstractRunnableC2788c abstractRunnableC2788c, long j9, int i9) {
        C2797l.m3049a().m3056a(j9, (long) abstractRunnableC2788c, i9);
    }

    /* renamed from: b */
    public void m3007b(AbstractRunnableC2788c abstractRunnableC2788c, long j9, int i9) {
        C2797l.m3049a().m3057a(j9, abstractRunnableC2788c, i9, false);
    }
}
