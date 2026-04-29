package com.xiaomi.push;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.xiaomi.channel.commonutils.logger.AbstractC31818b;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.xiaomi.push.af */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C31874af {

    /* renamed from: a */
    private int f121911a;

    /* renamed from: a */
    private Handler f121912a;

    /* renamed from: a */
    private a f121913a;

    /* renamed from: a */
    private volatile b f121914a;

    /* renamed from: a */
    private volatile boolean f121915a;

    /* renamed from: b */
    private final boolean f121916b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.xiaomi.push.af$a */
    public class a extends Thread {

        /* renamed from: a */
        private final LinkedBlockingQueue<b> f121921a;

        /* renamed from: a */
        public void m128603a(b bVar) {
            try {
                this.f121921a.add(bVar);
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }

        public a() {
            super("PackageProcessor");
            this.f121921a = new LinkedBlockingQueue<>();
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() throws InterruptedException {
            long j11 = C31874af.this.f121911a > 0 ? C31874af.this.f121911a : Long.MAX_VALUE;
            while (!C31874af.this.f121915a) {
                try {
                    b bVarPoll = this.f121921a.poll(j11, TimeUnit.SECONDS);
                    C31874af.this.f121914a = bVarPoll;
                    if (bVarPoll != null) {
                        m128602a(0, bVarPoll);
                        bVarPoll.mo128605b();
                        m128602a(1, bVarPoll);
                    } else if (C31874af.this.f121911a > 0) {
                        C31874af.this.m128597a();
                    }
                } catch (InterruptedException e11) {
                    AbstractC31818b.m128231a(e11);
                }
            }
        }

        /* renamed from: a */
        private void m128602a(int i11, b bVar) {
            try {
                C31874af.this.f121912a.sendMessage(C31874af.this.f121912a.obtainMessage(i11, bVar));
            } catch (Exception e11) {
                AbstractC31818b.m128231a(e11);
            }
        }
    }

    public C31874af() {
        this(false);
    }

    public C31874af(boolean z11) {
        this(z11, 0);
    }

    public C31874af(boolean z11, int i11) {
        this.f121912a = null;
        this.f121915a = false;
        this.f121911a = 0;
        this.f121912a = new Handler(Looper.getMainLooper()) { // from class: com.xiaomi.push.af.1
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // android.os.Handler
            public void handleMessage(Message message) {
                NBSRunnableInstrumentation.preRunMethod(this);
                b bVar = (b) message.obj;
                int i12 = message.what;
                if (i12 == 0) {
                    bVar.m128604a();
                } else if (i12 == 1) {
                    bVar.mo128606c();
                }
                super.handleMessage(message);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        };
        this.f121916b = z11;
        this.f121911a = i11;
    }

    /* renamed from: a */
    public synchronized void m128600a(b bVar) {
        try {
            if (this.f121913a == null) {
                a aVar = new a();
                this.f121913a = aVar;
                aVar.setDaemon(this.f121916b);
                this.f121915a = false;
                this.f121913a.start();
            }
            this.f121913a.m128603a(bVar);
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public synchronized void m128597a() {
        this.f121913a = null;
        this.f121915a = true;
    }

    /* renamed from: a */
    public void m128601a(final b bVar, long j11) {
        this.f121912a.postDelayed(new Runnable() { // from class: com.xiaomi.push.af.2
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                C31874af.this.m128600a(bVar);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }, j11);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.xiaomi.push.af$b */
    public static abstract class b {
        /* renamed from: b */
        public abstract void mo128605b();

        /* renamed from: a */
        public void m128604a() {
        }

        /* renamed from: c */
        public void mo128606c() {
        }
    }
}
