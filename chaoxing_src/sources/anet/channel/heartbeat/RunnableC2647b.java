package anet.channel.heartbeat;

import anet.channel.GlobalAppRuntimeInfo;
import anet.channel.Session;
import anet.channel.thread.ThreadPoolExecutorFactory;
import anet.channel.util.ALog;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.umeng.analytics.pro.C30836f;
import io.socket.engineio.client.Socket;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: anet.channel.heartbeat.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
class RunnableC2647b implements IHeartbeat, Runnable {

    /* renamed from: a */
    private Session f2136a;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    /* renamed from: b */
    private volatile long f2137b = 0;

    /* renamed from: c */
    private volatile boolean f2138c = false;

    /* renamed from: d */
    private long f2139d = 0;

    @Override // anet.channel.heartbeat.IHeartbeat
    public void start(Session session) {
        if (session == null) {
            throw new NullPointerException("session is null");
        }
        this.f2136a = session;
        long heartbeat = session.getConnStrategy().getHeartbeat();
        this.f2139d = heartbeat;
        if (heartbeat <= 0) {
            this.f2139d = 45000L;
        }
        ALog.m2655i("awcn.DefaultHeartbeatImpl", "heartbeat start", session.f1968p, C30836f.f118337aC, session, "interval", Long.valueOf(this.f2139d));
        m2459a(this.f2139d);
    }

    @Override // anet.channel.heartbeat.IHeartbeat
    public void stop() {
        Session session = this.f2136a;
        if (session == null) {
            return;
        }
        ALog.m2655i("awcn.DefaultHeartbeatImpl", "heartbeat stop", session.f1968p, C30836f.f118337aC, session);
        this.f2138c = true;
    }

    /* renamed from: a */
    private void m2459a(long j11) {
        try {
            this.f2137b = System.currentTimeMillis() + j11;
            ThreadPoolExecutorFactory.submitScheduledTask(this, j11 + 50, TimeUnit.MILLISECONDS);
        } catch (Exception e11) {
            ALog.m2653e("awcn.DefaultHeartbeatImpl", "Submit heartbeat task failed.", this.f2136a.f1968p, e11, new Object[0]);
        }
    }

    @Override // anet.channel.heartbeat.IHeartbeat
    public void reSchedule() {
        this.f2137b = System.currentTimeMillis() + this.f2139d;
    }

    @Override // java.lang.Runnable
    public void run() {
        NBSRunnableInstrumentation.preRunMethod(this);
        if (this.f2138c) {
            NBSRunnableInstrumentation.sufRunMethod(this);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis < this.f2137b - 1000) {
            m2459a(this.f2137b - jCurrentTimeMillis);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return;
        }
        if (!GlobalAppRuntimeInfo.isAppBackground()) {
            if (ALog.isPrintLog(1)) {
                Session session = this.f2136a;
                ALog.m2652d("awcn.DefaultHeartbeatImpl", Socket.EVENT_HEARTBEAT, session.f1968p, C30836f.f118337aC, session);
            }
            this.f2136a.ping(true);
            m2459a(this.f2139d);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return;
        }
        Session session2 = this.f2136a;
        ALog.m2654e("awcn.DefaultHeartbeatImpl", "close session in background", session2.f1968p, C30836f.f118337aC, session2);
        this.f2136a.close(false);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
