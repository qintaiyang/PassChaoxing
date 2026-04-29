package cn.fly.commons.p028a;

import cn.fly.commons.C2720ab;
import cn.fly.commons.C2721ac;
import cn.fly.commons.C2728c;
import cn.fly.commons.C2775e;
import cn.fly.commons.C2788n;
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
public class RunnableC2706d implements Runnable {

    /* renamed from: a */
    private static volatile RunnableC2706d f2760a;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    /* renamed from: b */
    private final AtomicBoolean f2761b = new AtomicBoolean(false);

    /* renamed from: c */
    private final ArrayList<AbstractRunnableC2705c> f2762c = new ArrayList<>();

    /* renamed from: a */
    public static RunnableC2706d m2700a() {
        if (f2760a == null) {
            synchronized (C2720ab.class) {
                try {
                    if (f2760a == null) {
                        f2760a = new RunnableC2706d();
                    }
                } finally {
                }
            }
        }
        return f2760a;
    }

    /* renamed from: b */
    public void m2704b() {
        if (this.f2761b.compareAndSet(false, true)) {
            m2702a(new C2703a());
            m2702a(new C2704b());
            m2702a(new C2707e());
            m2702a(new C2708f());
            m2702a(new C2713k());
            C2709g c2709g = new C2709g();
            c2709g.m2673a(true);
            m2702a(c2709g);
            m2702a(new C2710h());
            m2702a(new C2712j());
            m2702a(new C2711i());
            m2702a(new C2715m());
            m2702a(new C2716n());
            m2702a(new C2717o());
            C2721ac.f2838a.execute(this);
        }
    }

    private RunnableC2706d() {
    }

    /* renamed from: c */
    private long m2701c() {
        return ((Integer) ResHelper.forceCast(C2728c.m2953a(C2788n.m3334a("0035bhYhg"), 300), 300)).intValue() * 1000;
    }

    @Override // java.lang.Runnable
    public void run() {
        NBSRunnableInstrumentation.preRunMethod(this);
        if (this.f2762c.size() > 0) {
            if (C2728c.m2986e() && C2775e.m3233j()) {
                try {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    Iterator<AbstractRunnableC2705c> it = this.f2762c.iterator();
                    while (it.hasNext()) {
                        AbstractRunnableC2705c next = it.next();
                        if (next.m2690h() || (!next.m2685c() && jCurrentTimeMillis >= next.m2693k())) {
                            next.m2691i();
                        }
                    }
                } catch (Throwable unused) {
                }
                C2714l.m2749a().m2760b(m2701c(), this);
            } else {
                C2714l.m2749a().m2760b(60000L, this);
            }
        } else {
            C2714l.m2749a().m2760b(m2701c(), this);
        }
        NBSRunnableInstrumentation.sufRunMethod(this);
    }

    /* renamed from: a */
    public <T extends AbstractRunnableC2705c> void m2702a(T t2) {
        this.f2762c.add(t2);
    }

    /* renamed from: a */
    public void m2703a(AbstractRunnableC2705c abstractRunnableC2705c, long j2, int i2) {
        C2714l.m2749a().m2756a(j2, (long) abstractRunnableC2705c, i2);
    }

    /* renamed from: b */
    public void m2705b(AbstractRunnableC2705c abstractRunnableC2705c, long j2, int i2) {
        C2714l.m2749a().m2757a(j2, abstractRunnableC2705c, i2, false);
    }
}
