package com.xiaomi.push.service;

import android.os.SystemClock;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.xiaomi.channel.commonutils.logger.AbstractC31818b;
import java.util.concurrent.RejectedExecutionException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.xiaomi.push.service.n */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C32200n {

    /* renamed from: a */
    private static long f124148a;

    /* renamed from: b */
    private static long f124149b;

    /* renamed from: c */
    private static long f124150c;

    /* renamed from: a */
    private final a f124151a;

    /* renamed from: a */
    private final c f124152a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.xiaomi.push.service.n$a */
    public static final class a {

        /* renamed from: a */
        private final c f124153a;

        public void finalize() throws Throwable {
            try {
                synchronized (this.f124153a) {
                    this.f124153a.f124160c = true;
                    this.f124153a.notify();
                }
            } finally {
                super.finalize();
            }
        }

        public a(c cVar) {
            this.f124153a = cVar;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.xiaomi.push.service.n$b */
    public static abstract class b implements Runnable {

        /* renamed from: a */
        protected int f124154a;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public b(int i11) {
            this.f124154a = i11;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.xiaomi.push.service.n$c */
    public static final class c extends Thread {

        /* renamed from: b */
        private boolean f124159b;

        /* renamed from: c */
        private boolean f124160c;

        /* renamed from: a */
        private volatile long f124155a = 0;

        /* renamed from: a */
        private volatile boolean f124157a = false;

        /* renamed from: b */
        private long f124158b = 50;

        /* renamed from: a */
        private a f124156a = new a();

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.xiaomi.push.service.n$c$a */
        public static final class a {

            /* renamed from: a */
            private int f124161a;

            /* renamed from: a */
            private d[] f124162a;

            /* renamed from: b */
            private int f124163b;

            /* renamed from: c */
            private int f124164c;

            private a() {
                this.f124161a = 256;
                this.f124162a = new d[256];
                this.f124163b = 0;
                this.f124164c = 0;
            }

            /* renamed from: c */
            private void m131074c() {
                int i11 = this.f124163b;
                int i12 = i11 - 1;
                int i13 = (i11 - 2) / 2;
                while (true) {
                    d[] dVarArr = this.f124162a;
                    d dVar = dVarArr[i12];
                    long j11 = dVar.f124166a;
                    d dVar2 = dVarArr[i13];
                    if (j11 >= dVar2.f124166a) {
                        return;
                    }
                    dVarArr[i12] = dVar2;
                    dVarArr[i13] = dVar;
                    i12 = i13;
                    i13 = (i13 - 1) / 2;
                }
            }

            /* renamed from: b */
            public void m131084b(int i11) {
                int i12;
                if (i11 < 0 || i11 >= (i12 = this.f124163b)) {
                    return;
                }
                d[] dVarArr = this.f124162a;
                int i13 = i12 - 1;
                this.f124163b = i13;
                dVarArr[i11] = dVarArr[i13];
                dVarArr[i13] = null;
                m131075c(i11);
            }

            /* renamed from: a */
            public d m131076a() {
                return this.f124162a[0];
            }

            /* renamed from: a */
            public boolean m131081a() {
                return this.f124163b == 0;
            }

            /* renamed from: a */
            public void m131080a(d dVar) {
                d[] dVarArr = this.f124162a;
                int length = dVarArr.length;
                int i11 = this.f124163b;
                if (length == i11) {
                    d[] dVarArr2 = new d[i11 * 2];
                    System.arraycopy(dVarArr, 0, dVarArr2, 0, i11);
                    this.f124162a = dVarArr2;
                }
                d[] dVarArr3 = this.f124162a;
                int i12 = this.f124163b;
                this.f124163b = i12 + 1;
                dVarArr3[i12] = dVar;
                m131074c();
            }

            /* renamed from: b */
            public void m131083b() {
                int i11 = 0;
                while (i11 < this.f124163b) {
                    if (this.f124162a[i11].f124169a) {
                        this.f124164c++;
                        m131084b(i11);
                        i11--;
                    }
                    i11++;
                }
            }

            /* renamed from: c */
            private void m131075c(int i11) {
                int i12 = (i11 * 2) + 1;
                while (true) {
                    int i13 = this.f124163b;
                    if (i12 >= i13 || i13 <= 0) {
                        return;
                    }
                    int i14 = i12 + 1;
                    if (i14 < i13) {
                        d[] dVarArr = this.f124162a;
                        if (dVarArr[i14].f124166a < dVarArr[i12].f124166a) {
                            i12 = i14;
                        }
                    }
                    d[] dVarArr2 = this.f124162a;
                    d dVar = dVarArr2[i11];
                    long j11 = dVar.f124166a;
                    d dVar2 = dVarArr2[i12];
                    if (j11 < dVar2.f124166a) {
                        return;
                    }
                    dVarArr2[i11] = dVar2;
                    dVarArr2[i12] = dVar;
                    int i15 = i12;
                    i12 = (i12 * 2) + 1;
                    i11 = i15;
                }
            }

            /* renamed from: a */
            public boolean m131082a(int i11) {
                for (int i12 = 0; i12 < this.f124163b; i12++) {
                    if (this.f124162a[i12].f124165a == i11) {
                        return true;
                    }
                }
                return false;
            }

            /* renamed from: a */
            public void m131078a(int i11) {
                for (int i12 = 0; i12 < this.f124163b; i12++) {
                    d dVar = this.f124162a[i12];
                    if (dVar.f124165a == i11) {
                        dVar.m131086a();
                    }
                }
                m131083b();
            }

            /* renamed from: a */
            public void m131079a(int i11, b bVar) {
                for (int i12 = 0; i12 < this.f124163b; i12++) {
                    d dVar = this.f124162a[i12];
                    if (dVar.f124167a == bVar) {
                        dVar.m131086a();
                    }
                }
                m131083b();
            }

            /* renamed from: a */
            public void m131077a() {
                this.f124162a = new d[this.f124161a];
                this.f124163b = 0;
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* renamed from: a */
            public int m131073a(d dVar) {
                int i11 = 0;
                while (true) {
                    d[] dVarArr = this.f124162a;
                    if (i11 >= dVarArr.length) {
                        return -1;
                    }
                    if (dVarArr[i11] == dVar) {
                        return i11;
                    }
                    i11++;
                }
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:59:0x009a, code lost:
        
            r10.f124155a = android.os.SystemClock.uptimeMillis();
            r10.f124157a = true;
            r2.f124167a.run();
            r10.f124157a = false;
         */
        /* JADX WARN: Code restructure failed: missing block: B:61:0x00ab, code lost:
        
            r1 = move-exception;
         */
        /* JADX WARN: Code restructure failed: missing block: B:62:0x00ac, code lost:
        
            monitor-enter(r10);
         */
        /* JADX WARN: Code restructure failed: missing block: B:63:0x00ad, code lost:
        
            r10.f124159b = true;
         */
        /* JADX WARN: Code restructure failed: missing block: B:65:0x00b0, code lost:
        
            throw r1;
         */
        /* JADX WARN: Code restructure failed: missing block: B:74:0x00b9, code lost:
        
            throw r0;
         */
        /* JADX WARN: Code restructure failed: missing block: B:7:0x0007, code lost:
        
            r0 = move-exception;
         */
        @Override // java.lang.Thread, java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void run() {
            while (true) {
                synchronized (this) {
                    try {
                        if (this.f124159b) {
                            return;
                        }
                        if (!this.f124156a.m131081a()) {
                            long jM131054a = C32200n.m131054a();
                            d dVarM131076a = this.f124156a.m131076a();
                            synchronized (dVarM131076a.f124168a) {
                                if (dVarM131076a.f124169a) {
                                    this.f124156a.m131084b(0);
                                } else {
                                    long j11 = dVarM131076a.f124166a - jM131054a;
                                    if (j11 > 0) {
                                        long j12 = this.f124158b;
                                        if (j11 > j12) {
                                            j11 = j12;
                                        }
                                        long j13 = j12 + 50;
                                        this.f124158b = j13;
                                        if (j13 > 500) {
                                            this.f124158b = 500L;
                                        }
                                        try {
                                            wait(j11);
                                        } catch (InterruptedException unused) {
                                        }
                                    } else {
                                        this.f124158b = 50L;
                                        synchronized (dVarM131076a.f124168a) {
                                            int iM131073a = this.f124156a.m131076a().f124166a != dVarM131076a.f124166a ? this.f124156a.m131073a(dVarM131076a) : 0;
                                            if (dVarM131076a.f124169a) {
                                                a aVar = this.f124156a;
                                                aVar.m131084b(aVar.m131073a(dVarM131076a));
                                            } else {
                                                dVarM131076a.m131085a(dVarM131076a.f124166a);
                                                this.f124156a.m131084b(iM131073a);
                                                dVarM131076a.f124166a = 0L;
                                            }
                                        }
                                    }
                                }
                            }
                        } else if (this.f124160c) {
                            return;
                        } else {
                            try {
                                wait();
                            } catch (InterruptedException unused2) {
                            }
                        }
                    } finally {
                    }
                }
            }
        }

        public c(String str, boolean z11) {
            setName(str);
            setDaemon(z11);
            start();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public void m131067a(d dVar) {
            this.f124156a.m131080a(dVar);
            notify();
        }

        /* renamed from: a */
        public synchronized void m131070a() {
            this.f124159b = true;
            this.f124156a.m131077a();
            notify();
        }

        /* renamed from: a */
        public boolean m131071a() {
            return this.f124157a && SystemClock.uptimeMillis() - this.f124155a > 600000;
        }
    }

    public C32200n(String str, boolean z11) {
        if (str == null) {
            throw new NullPointerException("name == null");
        }
        c cVar = new c(str, z11);
        this.f124152a = cVar;
        this.f124151a = new a(cVar);
    }

    /* renamed from: a */
    public static synchronized long m131054a() {
        try {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            long j11 = f124149b;
            if (jElapsedRealtime > j11) {
                f124148a += jElapsedRealtime - j11;
            }
            f124149b = jElapsedRealtime;
        } catch (Throwable th2) {
            throw th2;
        }
        return f124148a;
    }

    /* renamed from: b */
    private static synchronized long m131055b() {
        long j11;
        j11 = f124150c;
        f124150c = 1 + j11;
        return j11;
    }

    /* renamed from: b */
    public void m131064b() {
        synchronized (this.f124152a) {
            this.f124152a.f124156a.m131077a();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.xiaomi.push.service.n$d */
    public static class d {

        /* renamed from: a */
        int f124165a;

        /* renamed from: a */
        long f124166a;

        /* renamed from: a */
        b f124167a;

        /* renamed from: a */
        final Object f124168a = new Object();

        /* renamed from: a */
        boolean f124169a;

        /* renamed from: b */
        private long f124170b;

        /* renamed from: a */
        public void m131085a(long j11) {
            synchronized (this.f124168a) {
                this.f124170b = j11;
            }
        }

        /* renamed from: a */
        public boolean m131086a() {
            boolean z11;
            synchronized (this.f124168a) {
                try {
                    z11 = !this.f124169a && this.f124166a > 0;
                    this.f124169a = true;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return z11;
        }
    }

    static {
        long jElapsedRealtime = 0;
        if (SystemClock.elapsedRealtime() > 0) {
            jElapsedRealtime = SystemClock.elapsedRealtime();
        }
        f124148a = jElapsedRealtime;
        f124149b = jElapsedRealtime;
    }

    public C32200n(String str) {
        this(str, false);
    }

    /* renamed from: b */
    private void m131056b(b bVar, long j11) {
        synchronized (this.f124152a) {
            try {
                if (!this.f124152a.f124159b) {
                    long jM131054a = j11 + m131054a();
                    if (jM131054a >= 0) {
                        d dVar = new d();
                        dVar.f124165a = bVar.f124154a;
                        dVar.f124167a = bVar;
                        dVar.f124166a = jM131054a;
                        this.f124152a.m131067a(dVar);
                    } else {
                        throw new IllegalArgumentException("Illegal delay to start the TimerTask: " + jM131054a);
                    }
                } else {
                    throw new IllegalStateException("Timer was canceled");
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public C32200n(boolean z11) {
        this("Timer-" + m131055b(), z11);
    }

    /* renamed from: a */
    public void m131057a() {
        AbstractC31818b.m128227a("quit. finalizer:" + this.f124151a);
        this.f124152a.m131070a();
    }

    public C32200n() {
        this(false);
    }

    /* renamed from: a */
    public boolean m131063a(int i11) {
        boolean zM131082a;
        synchronized (this.f124152a) {
            zM131082a = this.f124152a.f124156a.m131082a(i11);
        }
        return zM131082a;
    }

    /* renamed from: a */
    public void m131058a(int i11) {
        synchronized (this.f124152a) {
            this.f124152a.f124156a.m131078a(i11);
        }
    }

    /* renamed from: a */
    public void m131059a(int i11, b bVar) {
        synchronized (this.f124152a) {
            this.f124152a.f124156a.m131079a(i11, bVar);
        }
    }

    /* renamed from: a */
    public boolean m131062a() {
        return this.f124152a.m131071a();
    }

    /* renamed from: a */
    public void m131060a(b bVar) {
        if (AbstractC31818b.m128214a() < 1 && Thread.currentThread() != this.f124152a) {
            AbstractC31818b.m128241d("run job outside job job thread");
            throw new RejectedExecutionException("Run job outside job thread");
        }
        bVar.run();
    }

    /* renamed from: a */
    public void m131061a(b bVar, long j11) {
        if (j11 >= 0) {
            m131056b(bVar, j11);
            return;
        }
        throw new IllegalArgumentException("delay < 0: " + j11);
    }
}
