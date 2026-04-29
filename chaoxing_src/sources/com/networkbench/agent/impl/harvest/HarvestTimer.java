package com.networkbench.agent.impl.harvest;

import com.networkbench.agent.impl.harvest.p408b.C29430b;
import com.networkbench.agent.impl.p391d.C29243f;
import com.networkbench.agent.impl.p391d.C29245h;
import com.networkbench.agent.impl.p391d.InterfaceC29242e;
import com.networkbench.agent.impl.p413k.C29472a;
import com.networkbench.agent.impl.p415m.C29535c;
import com.networkbench.agent.impl.p415m.C29538f;
import com.networkbench.agent.impl.util.AbstractRunnableC29711v;
import com.networkbench.agent.impl.util.C29705p;
import com.networkbench.agent.impl.util.p430b.ThreadFactoryC29689d;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class HarvestTimer implements Runnable {
    private static final long DEFAULT_HARVEST_PERIOD = 60000;
    private static final long HARVEST_PERIOD_LEEWAY = 1000;
    private static final long NEVER_TICKED = -1;

    /* renamed from: a */
    ThreadPoolExecutor f111058a;

    /* renamed from: b */
    protected final Harvester f111059b;

    /* renamed from: c */
    protected long f111060c;
    private long startTimeMs;
    private ScheduledFuture<?> tickFuture;
    private ScheduledExecutorService scheduler = Executors.newSingleThreadScheduledExecutor(new ThreadFactoryC29689d("Tingyun-Harvest"));
    private final InterfaceC29242e log = C29243f.m117462a();
    private long period = 60000;
    private C29535c userActions = new C29535c(C29705p.m119822v().m119833K());

    @Override // java.lang.Runnable
    public void run() {
        synchronized (this) {
            try {
                tickIfReady();
            } finally {
            }
            if (C29430b.m118455a().m118469i()) {
                C29245h.m117485l("useraction  HarvestTimer gather  begin !!");
                this.userActions.mo118784b();
                C29538f.m118798a().mo118784b();
            }
        }
    }

    private void initScheduler() {
        this.scheduler = Executors.newSingleThreadScheduledExecutor(new ThreadFactoryC29689d("Tingyun-Harvest"));
    }

    /* renamed from: a */
    public void m118330a() {
        C29472a c29472a = new C29472a();
        c29472a.m118651a();
        try {
            this.f111059b.m118341f();
        } catch (Throwable th2) {
            this.log.mo117460d("HarvestTimer: Exception in harvest execute: " + th2.getMessage());
        }
        if (this.f111059b.isDisabled()) {
            stop();
        }
        c29472a.m118652b();
    }

    public long getPeriod() {
        return this.period;
    }

    public long getStartTimeMs() {
        return this.startTimeMs;
    }

    public C29535c getUserActions() {
        return this.userActions;
    }

    public boolean isRunning() {
        return this.tickFuture != null;
    }

    public void setPeriod(long j11) {
        this.period = j11;
    }

    public long timeSinceLastTick() {
        if (this.f111060c == 0) {
            return -1L;
        }
        return now() - this.f111060c;
    }

    public long timeSinceStart() {
        if (this.startTimeMs == 0) {
            return 0L;
        }
        return now() - this.startTimeMs;
    }

    public HarvestTimer(Harvester harvester) {
        this.f111059b = harvester;
    }

    private long now() {
        return System.currentTimeMillis();
    }

    private void tickIfReady() {
        long jTimeSinceLastTick = timeSinceLastTick();
        if (1000 + jTimeSinceLastTick < this.period && jTimeSinceLastTick != -1) {
            return;
        }
        long jNow = now();
        try {
            m118330a();
        } catch (Throwable th2) {
            this.log.mo117460d("HarvestTimer: Exception in timer tick: " + th2.getMessage());
            th2.printStackTrace();
        }
        this.f111060c = jNow;
    }

    public void start() {
        try {
            if (isRunning()) {
                this.log.mo117461e("HarvestTimer: Attempting to start while already running");
                return;
            }
            if (this.period <= 0) {
                this.log.mo117460d("HarvestTimer: Refusing to start with a period of 0 ms");
                return;
            }
            this.startTimeMs = System.currentTimeMillis();
            ScheduledExecutorService scheduledExecutorService = this.scheduler;
            if (scheduledExecutorService == null || scheduledExecutorService.isShutdown()) {
                initScheduler();
            }
            try {
                this.tickFuture = this.scheduler.scheduleAtFixedRate(this, 0L, this.period, TimeUnit.MILLISECONDS);
                this.f111059b.start();
            } catch (Throwable th2) {
                th = th2;
                C29245h.m117484k("HarvestTimer start has an error : " + th.getMessage());
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public void stop() {
        if (!isRunning()) {
            this.log.mo117461e("HarvestTimer: Attempting to stop when not running");
            return;
        }
        Harvest.isUser_action_enabled();
        this.startTimeMs = 0L;
        this.f111059b.stop();
        this.tickFuture.cancel(true);
        this.tickFuture = null;
        try {
            ScheduledExecutorService scheduledExecutorService = this.scheduler;
            if (scheduledExecutorService != null && !scheduledExecutorService.isShutdown()) {
                this.scheduler.shutdown();
            }
        } catch (Throwable th2) {
            C29245h.m117490q("HarvestTimer stop  has an error : " + th2.getMessage());
        }
    }

    public void tickNow() {
        try {
            ScheduledExecutorService scheduledExecutorService = this.scheduler;
            if (scheduledExecutorService != null) {
                scheduledExecutorService.schedule(new AbstractRunnableC29711v() { // from class: com.networkbench.agent.impl.harvest.HarvestTimer.1
                    @Override // com.networkbench.agent.impl.util.AbstractRunnableC29711v
                    public void tryCatchRun() {
                        this.m118330a();
                    }
                }, 0L, TimeUnit.SECONDS);
            } else {
                C29245h.m117490q("HarvestTimer tickNow  scheduler  == null  ");
            }
        } catch (Throwable th2) {
            try {
                this.log.mo117460d("tickNow has an  error : " + th2.toString());
            } catch (Throwable th3) {
                this.log.mo117460d("tickNow has an  error : " + th3.toString());
            }
        }
    }
}
