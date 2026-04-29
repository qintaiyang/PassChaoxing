package com.networkbench.agent.impl.p377b.p378a;

import com.networkbench.agent.impl.util.AbstractRunnableC29711v;
import com.networkbench.agent.impl.util.C29682ag;
import com.networkbench.agent.impl.util.Logger;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.b.a.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29130a {

    /* renamed from: b */
    private static final String f109863b = "NBSAgent.ANR.NBSStackService";

    /* renamed from: a */
    ScheduledFuture<?> f109864a;

    /* renamed from: d */
    private int f109866d;

    /* renamed from: e */
    private int f109867e;

    /* renamed from: f */
    private Thread f109868f;

    /* renamed from: g */
    private ScheduledExecutorService f109869g;

    /* renamed from: c */
    private final int f109865c = 10000;

    /* renamed from: h */
    private final ConcurrentLinkedQueue<C29131b> f109870h = new ConcurrentLinkedQueue<>();

    /* renamed from: i */
    private final Object f109871i = new Object();

    /* renamed from: a */
    private void m116937a(int i11, int i12) {
        if (i11 % i12 == 0) {
            this.f109867e = (i11 / i12) + 1;
        } else {
            this.f109867e = ((int) Math.ceil(new Double(i11).doubleValue() / new Double(i12).doubleValue())) + 1;
        }
    }

    /* renamed from: c */
    private void m116940c() {
        this.f109869g = Executors.newSingleThreadScheduledExecutor();
    }

    /* renamed from: b */
    public synchronized void m116944b() {
        try {
            ScheduledFuture<?> scheduledFuture = this.f109864a;
            if (scheduledFuture != null) {
                scheduledFuture.cancel(true);
                this.f109864a = null;
            }
            ScheduledExecutorService scheduledExecutorService = this.f109869g;
            if (scheduledExecutorService != null && !scheduledExecutorService.isShutdown()) {
                this.f109869g.shutdown();
            }
            this.f109870h.clear();
        } catch (Throwable unused) {
        }
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("NBSStackService{MAX_TIME=10000, isRunning=");
        sb2.append(this.f109864a != null);
        sb2.append(", interval=");
        sb2.append(this.f109866d);
        sb2.append(", maxCount=");
        sb2.append(this.f109867e);
        sb2.append(", mainThread=");
        sb2.append(this.f109868f);
        sb2.append(", scheduler=");
        sb2.append(this.f109869g);
        sb2.append(", stackTraceQueue=");
        sb2.append(this.f109870h);
        sb2.append(", queueLock=");
        sb2.append(this.f109871i);
        sb2.append('}');
        return sb2.toString();
    }

    public C29130a(int i11, Thread thread) throws Exception {
        this.f109866d = 100;
        if (i11 != 0) {
            if (i11 == -1) {
                this.f109866d = C29682ag.m119660h() / 5;
                this.f109867e = 6;
            } else {
                this.f109866d = i11;
                m116937a(C29682ag.m119660h(), i11);
            }
            m116940c();
            this.f109868f = thread;
            return;
        }
        throw new Exception("interval ==0 , stop running!!!");
    }

    /* renamed from: a */
    public synchronized void m116943a() {
        try {
            if (this.f109864a != null) {
                return;
            }
            ScheduledExecutorService scheduledExecutorService = this.f109869g;
            if (scheduledExecutorService == null || scheduledExecutorService.isShutdown()) {
                m116940c();
            }
            this.f109864a = this.f109869g.scheduleAtFixedRate(new AbstractRunnableC29711v() { // from class: com.networkbench.agent.impl.b.a.a.1
                @Override // com.networkbench.agent.impl.util.AbstractRunnableC29711v
                public void tryCatchRun() {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    StackTraceElement[] stackTrace = C29130a.this.f109868f.getStackTrace();
                    if (stackTrace == null) {
                        Logger.debug(C29130a.f109863b, "stackTraceElements : " + ((Object) null));
                    }
                    C29131b c29131b = new C29131b(jCurrentTimeMillis, stackTrace);
                    synchronized (C29130a.this.f109871i) {
                        try {
                            if (C29130a.this.f109870h.size() >= C29130a.this.f109867e) {
                                C29130a.this.f109870h.poll();
                            }
                            C29130a.this.f109870h.offer(c29131b);
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                }
            }, 0L, this.f109866d, TimeUnit.MILLISECONDS);
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: a */
    public List<C29131b> m116942a(long j11, long j12) {
        ArrayList arrayList;
        synchronized (this.f109871i) {
            arrayList = new ArrayList(this.f109870h);
        }
        ArrayList arrayList2 = new ArrayList();
        for (int i11 = 0; i11 < arrayList.size(); i11++) {
            C29131b c29131b = (C29131b) arrayList.get(i11);
            if (i11 < this.f109867e - 1) {
                arrayList2.add(c29131b);
            }
        }
        return arrayList2;
    }
}
