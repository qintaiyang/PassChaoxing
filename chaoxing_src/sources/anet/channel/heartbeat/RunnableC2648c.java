package anet.channel.heartbeat;

import anet.channel.Session;
import anet.channel.thread.ThreadPoolExecutorFactory;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: anet.channel.heartbeat.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class RunnableC2648c implements IHeartbeat, Runnable {
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    /* renamed from: a */
    private Session f2140a = null;

    /* renamed from: b */
    private volatile boolean f2141b = false;

    /* renamed from: c */
    private volatile long f2142c = System.currentTimeMillis();

    @Override // anet.channel.heartbeat.IHeartbeat
    public void stop() {
        this.f2141b = true;
    }

    @Override // anet.channel.heartbeat.IHeartbeat
    public void start(Session session) {
        if (session == null) {
            throw new NullPointerException("session is null");
        }
        this.f2140a = session;
        this.f2142c = System.currentTimeMillis() + 45000;
        ThreadPoolExecutorFactory.submitScheduledTask(this, 45000L, TimeUnit.MILLISECONDS);
    }

    @Override // anet.channel.heartbeat.IHeartbeat
    public void reSchedule() {
        this.f2142c = System.currentTimeMillis() + 45000;
    }

    @Override // java.lang.Runnable
    public void run() {
        NBSRunnableInstrumentation.preRunMethod(this);
        if (this.f2141b) {
            NBSRunnableInstrumentation.sufRunMethod(this);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis < this.f2142c - 1000) {
            ThreadPoolExecutorFactory.submitScheduledTask(this, this.f2142c - jCurrentTimeMillis, TimeUnit.MILLISECONDS);
            NBSRunnableInstrumentation.sufRunMethod(this);
        } else {
            this.f2140a.close(false);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }
}
