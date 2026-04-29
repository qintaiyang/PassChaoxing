package cn.fly.commons.p076a;

import cn.fly.commons.C3319ab;
import cn.fly.commons.C3320ac;
import cn.fly.commons.C3327c;
import cn.fly.commons.C3374e;
import cn.fly.commons.C3387n;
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
public class RunnableC3305d implements Runnable {

    /* renamed from: a */
    private static volatile RunnableC3305d f4709a;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    /* renamed from: b */
    private final AtomicBoolean f4710b = new AtomicBoolean(false);

    /* renamed from: c */
    private final ArrayList<AbstractRunnableC3304c> f4711c = new ArrayList<>();

    /* renamed from: a */
    public static RunnableC3305d m6293a() {
        if (f4709a == null) {
            synchronized (C3319ab.class) {
                try {
                    if (f4709a == null) {
                        f4709a = new RunnableC3305d();
                    }
                } finally {
                }
            }
        }
        return f4709a;
    }

    /* renamed from: b */
    public void m6297b() {
        if (this.f4710b.compareAndSet(false, true)) {
            m6295a(new C3302a());
            m6295a(new C3303b());
            m6295a(new C3306e());
            m6295a(new C3307f());
            m6295a(new C3312k());
            C3308g c3308g = new C3308g();
            c3308g.m6269a(true);
            m6295a(c3308g);
            m6295a(new C3309h());
            m6295a(new C3311j());
            m6295a(new C3310i());
            m6295a(new C3314m());
            m6295a(new C3315n());
            m6295a(new C3316o());
            C3320ac.f4787a.execute(this);
        }
    }

    private RunnableC3305d() {
    }

    /* renamed from: c */
    private long m6294c() {
        return ((Integer) ResHelper.forceCast(C3327c.m6532a(C3387n.m6897a("0035bhYhg"), 300), 300)).intValue() * 1000;
    }

    @Override // java.lang.Runnable
    public void run() {
        NBSRunnableInstrumentation.preRunMethod(this);
        if (this.f4711c.size() > 0) {
            if (C3327c.m6565e() && C3374e.m6803j()) {
                try {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    Iterator<AbstractRunnableC3304c> it = this.f4711c.iterator();
                    while (it.hasNext()) {
                        AbstractRunnableC3304c next = it.next();
                        if (next.m6286h() || (!next.m6281c() && jCurrentTimeMillis >= next.m6289k())) {
                            next.m6287i();
                        }
                    }
                } catch (Throwable unused) {
                }
                C3313l.m6340a().m6351b(m6294c(), this);
            } else {
                C3313l.m6340a().m6351b(60000L, this);
            }
        } else {
            C3313l.m6340a().m6351b(m6294c(), this);
        }
        NBSRunnableInstrumentation.sufRunMethod(this);
    }

    /* renamed from: a */
    public <T extends AbstractRunnableC3304c> void m6295a(T t11) {
        this.f4711c.add(t11);
    }

    /* renamed from: a */
    public void m6296a(AbstractRunnableC3304c abstractRunnableC3304c, long j11, int i11) {
        C3313l.m6340a().m6347a(j11, (long) abstractRunnableC3304c, i11);
    }

    /* renamed from: b */
    public void m6298b(AbstractRunnableC3304c abstractRunnableC3304c, long j11, int i11) {
        C3313l.m6340a().m6348a(j11, abstractRunnableC3304c, i11, false);
    }
}
