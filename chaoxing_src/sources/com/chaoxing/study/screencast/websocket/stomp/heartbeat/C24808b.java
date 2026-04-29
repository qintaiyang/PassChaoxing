package com.chaoxing.study.screencast.websocket.stomp.heartbeat;

import android.text.TextUtils;
import com.chaoxing.android.log.AbstractC6346o;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.study.screencast.websocket.core.InterfaceC24801a;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import p1133ys.C41760a;
import p1133ys.C41762c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.study.screencast.websocket.stomp.heartbeat.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C24808b {

    /* renamed from: i */
    public static final String f94363i = "b";

    /* renamed from: c */
    public InterfaceC24801a f94366c;

    /* renamed from: d */
    public InterfaceC24807a f94367d;

    /* renamed from: e */
    public ScheduledThreadPoolExecutor f94368e;

    /* renamed from: f */
    public volatile boolean f94369f;

    /* renamed from: h */
    public boolean f94371h;

    /* renamed from: a */
    public long f94364a = 10000;

    /* renamed from: b */
    public long f94365b = 10000;

    /* renamed from: g */
    public volatile int f94370g = 0;

    /* renamed from: b */
    public boolean m101459b(C41762c c41762c) {
        synchronized (this) {
            this.f94369f = false;
        }
        if (!C41760a.f151453n.m168868b().equals(c41762c.m168872b().m168868b())) {
            return true;
        }
        C6335d.m22919d().mo22905d(f94363i, "receive pong msg success");
        return false;
    }

    /* renamed from: d */
    public final void m101461d() {
        synchronized (this) {
            try {
                if (this.f94369f) {
                    C6335d.m22919d().mo22905d(f94363i, "receive pong timeout");
                    this.f94370g++;
                    if (this.f94370g >= 2) {
                        m101465h();
                        this.f94367d.onTimeout();
                        return;
                    }
                }
                this.f94369f = true;
                AbstractC6346o abstractC6346oM22919d = C6335d.m22919d();
                String str = f94363i;
                abstractC6346oM22919d.mo22905d(str, "send ping");
                if (this.f94366c.mo101429a("\n")) {
                    return;
                }
                C6335d.m22919d().mo22905d(str, "send ping fail");
                m101465h();
                this.f94367d.onTimeout();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: g */
    public void m101464g() {
        this.f94371h = true;
        this.f94369f = false;
        this.f94370g = 0;
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(1);
        this.f94368e = scheduledThreadPoolExecutor;
        b bVar = new b();
        long j11 = this.f94364a;
        scheduledThreadPoolExecutor.scheduleAtFixedRate(bVar, j11, j11, TimeUnit.MILLISECONDS);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.study.screencast.websocket.stomp.heartbeat.b$b */
    public class b implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        private b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C24808b.this.m101461d();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* renamed from: c */
    public boolean m101460c() {
        return this.f94371h;
    }

    /* renamed from: f */
    public void m101463f(InterfaceC24807a interfaceC24807a) {
        this.f94367d = interfaceC24807a;
    }

    /* renamed from: h */
    public void m101465h() {
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = this.f94368e;
        if (scheduledThreadPoolExecutor != null && !scheduledThreadPoolExecutor.isShutdown()) {
            this.f94368e.shutdown();
        }
        this.f94368e = null;
        this.f94371h = false;
    }

    public C24808b(InterfaceC24801a interfaceC24801a) {
        this.f94366c = interfaceC24801a;
    }

    /* renamed from: e */
    public void m101462e(String str) {
        if (!TextUtils.isEmpty(str)) {
            String[] strArrSplit = str.split(",");
            if (strArrSplit.length == 2) {
                try {
                    long j11 = Long.parseLong(strArrSplit[0]);
                    long j12 = Long.parseLong(strArrSplit[1]);
                    this.f94364a = j11;
                    this.f94365b = j12;
                } catch (Exception e11) {
                    e11.printStackTrace();
                }
            }
        }
    }
}
