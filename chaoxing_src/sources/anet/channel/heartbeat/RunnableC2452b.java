package anet.channel.heartbeat;

import anet.channel.GlobalAppRuntimeInfo;
import anet.channel.Session;
import anet.channel.thread.ThreadPoolExecutorFactory;
import anet.channel.util.ALog;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: anet.channel.heartbeat.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
class RunnableC2452b implements IHeartbeat, Runnable {

    /* renamed from: a */
    private Session f1406a;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    /* renamed from: b */
    private volatile long f1407b = 0;

    /* renamed from: c */
    private volatile boolean f1408c = false;

    /* renamed from: d */
    private long f1409d = 0;

    @Override // anet.channel.heartbeat.IHeartbeat
    public void start(Session session) {
        if (session == null) {
            throw new NullPointerException("session is null");
        }
        this.f1406a = session;
        long heartbeat = session.getConnStrategy().getHeartbeat();
        this.f1409d = heartbeat;
        if (heartbeat <= 0) {
            this.f1409d = 45000L;
        }
        ALog.m1719i("awcn.DefaultHeartbeatImpl", "heartbeat start", session.f1238p, "session", session, "interval", Long.valueOf(this.f1409d));
        m1523a(this.f1409d);
    }

    @Override // anet.channel.heartbeat.IHeartbeat
    public void stop() {
        Session session = this.f1406a;
        if (session == null) {
            return;
        }
        ALog.m1719i("awcn.DefaultHeartbeatImpl", "heartbeat stop", session.f1238p, "session", session);
        this.f1408c = true;
    }

    /* renamed from: a */
    private void m1523a(long j9) {
        try {
            this.f1407b = System.currentTimeMillis() + j9;
            ThreadPoolExecutorFactory.submitScheduledTask(this, j9 + 50, TimeUnit.MILLISECONDS);
        } catch (Exception e10) {
            ALog.m1717e("awcn.DefaultHeartbeatImpl", "Submit heartbeat task failed.", this.f1406a.f1238p, e10, new Object[0]);
        }
    }

    @Override // anet.channel.heartbeat.IHeartbeat
    public void reSchedule() {
        this.f1407b = System.currentTimeMillis() + this.f1409d;
    }

    @Override // java.lang.Runnable
    public void run() {
        NBSRunnableInstrumentation.preRunMethod(this);
        if (this.f1408c) {
            NBSRunnableInstrumentation.sufRunMethod(this);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis < this.f1407b - 1000) {
            m1523a(this.f1407b - jCurrentTimeMillis);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return;
        }
        if (!GlobalAppRuntimeInfo.isAppBackground()) {
            if (ALog.isPrintLog(1)) {
                Session session = this.f1406a;
                ALog.m1716d("awcn.DefaultHeartbeatImpl", "heartbeat", session.f1238p, "session", session);
            }
            this.f1406a.ping(true);
            m1523a(this.f1409d);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return;
        }
        Session session2 = this.f1406a;
        ALog.m1718e("awcn.DefaultHeartbeatImpl", "close session in background", session2.f1238p, "session", session2);
        this.f1406a.close(false);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
