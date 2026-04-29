package com.danikula.videocache;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.lang.Thread;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.danikula.videocache.o */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C25473o {

    /* renamed from: i */
    public static final int f97068i = 1;

    /* renamed from: a */
    public final InterfaceC25476r f97069a;

    /* renamed from: b */
    public final InterfaceC25452c f97070b;

    /* renamed from: f */
    public volatile Thread f97074f;

    /* renamed from: g */
    public volatile boolean f97075g;

    /* renamed from: c */
    public final Object f97071c = new Object();

    /* renamed from: d */
    public final Object f97072d = new Object();

    /* renamed from: h */
    public volatile int f97076h = -1;

    /* renamed from: e */
    public final AtomicInteger f97073e = new AtomicInteger();

    /* renamed from: l */
    public final synchronized void m104220l() throws ProxyCacheException {
        try {
            boolean z11 = (this.f97074f == null || this.f97074f.getState() == Thread.State.TERMINATED) ? false : true;
            if (!this.f97075g && !this.f97070b.isCompleted() && !z11) {
                this.f97074f = new Thread(new b(), "Source reader for " + this.f97069a);
                this.f97074f.start();
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.danikula.videocache.o$b */
    public class b implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        private b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C25473o.this.m104219k();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* renamed from: b */
    public final void m104211b() throws ProxyCacheException {
        int i11 = this.f97073e.get();
        if (i11 < 1) {
            return;
        }
        this.f97073e.set(0);
        throw new ProxyCacheException("Error reading source " + i11 + " times");
    }

    /* renamed from: c */
    public final void m104212c() {
        try {
            this.f97069a.close();
        } catch (ProxyCacheException e11) {
            m104216h(new ProxyCacheException("Error closing source " + this.f97069a, e11));
        }
    }

    /* renamed from: f */
    public void m104215f(long j11, long j12) {
        int i11 = j12 == 0 ? 100 : (int) ((j11 / j12) * 100.0f);
        boolean z11 = i11 != this.f97076h;
        if (j12 >= 0 && z11) {
            mo104130g(i11);
        }
        this.f97076h = i11;
    }

    /* renamed from: h */
    public final void m104216h(Throwable th2) {
        if (th2 instanceof InterruptedProxyCacheException) {
            C25466h.m104144g("ProxyCache is interrupted");
        } else {
            C25466h.m104143f("ProxyCache error", th2.getMessage());
        }
    }

    /* renamed from: i */
    public final void m104217i() {
        this.f97076h = 100;
        mo104130g(this.f97076h);
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x003b, code lost:
    
        r2 = r2 + r5;
     */
    /* renamed from: k */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m104219k() {
        long length = -1;
        long jAvailable = 0;
        try {
            jAvailable = this.f97070b.available();
            this.f97069a.mo104109a(jAvailable);
            length = this.f97069a.length();
            byte[] bArr = new byte[8192];
            while (true) {
                int i11 = this.f97069a.read(bArr);
                if (i11 == -1) {
                    m104222n();
                    m104217i();
                    break;
                } else {
                    synchronized (this.f97072d) {
                        if (m104213d()) {
                            break;
                        } else {
                            this.f97070b.mo104107a(bArr, i11);
                        }
                    }
                }
                m104214e(jAvailable, length);
            }
        } finally {
            try {
            } finally {
            }
        }
    }

    /* renamed from: m */
    public void m104221m() {
        synchronized (this.f97072d) {
            try {
                try {
                    this.f97075g = true;
                    if (this.f97074f != null) {
                        this.f97074f.interrupt();
                    }
                    this.f97070b.close();
                } catch (ProxyCacheException e11) {
                    m104216h(e11);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: n */
    public final void m104222n() throws ProxyCacheException {
        synchronized (this.f97072d) {
            try {
                if (!m104213d() && this.f97070b.available() == this.f97069a.length()) {
                    this.f97070b.complete();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: o */
    public final void m104223o() throws ProxyCacheException {
        synchronized (this.f97071c) {
            try {
                try {
                    this.f97071c.wait(1000L);
                } catch (InterruptedException e11) {
                    throw new ProxyCacheException("Waiting source data is interrupted!", e11);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public C25473o(InterfaceC25476r interfaceC25476r, InterfaceC25452c interfaceC25452c) {
        this.f97069a = (InterfaceC25476r) C25472n.m104208d(interfaceC25476r);
        this.f97070b = (InterfaceC25452c) C25472n.m104208d(interfaceC25452c);
    }

    /* renamed from: d */
    public final boolean m104213d() {
        if (!Thread.currentThread().isInterrupted() && !this.f97075g) {
            return false;
        }
        return true;
    }

    /* renamed from: e */
    public final void m104214e(long j11, long j12) {
        m104215f(j11, j12);
        synchronized (this.f97071c) {
            this.f97071c.notifyAll();
        }
    }

    /* renamed from: j */
    public int m104218j(byte[] bArr, long j11, int i11) throws ProxyCacheException {
        C25474p.m104224a(bArr, j11, i11);
        while (!this.f97070b.isCompleted() && this.f97070b.available() < i11 + j11 && !this.f97075g) {
            m104220l();
            m104223o();
            m104211b();
        }
        int iMo104108b = this.f97070b.mo104108b(bArr, j11, i11);
        if (this.f97070b.isCompleted() && this.f97076h != 100) {
            this.f97076h = 100;
            mo104130g(100);
        }
        return iMo104108b;
    }

    /* renamed from: g */
    public void mo104130g(int i11) {
    }
}
