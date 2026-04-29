package com.bumptech.glide.load.engine;

import android.os.Process;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.bumptech.glide.load.engine.C4947n;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import p028c4.C2662e;
import p028c4.C2669l;
import p275m3.InterfaceC6223b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.bumptech.glide.load.engine.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C4915a {

    /* renamed from: a */
    public final boolean f14133a;

    /* renamed from: b */
    public final Executor f14134b;

    /* renamed from: c */
    @VisibleForTesting
    public final Map<InterfaceC6223b, d> f14135c;

    /* renamed from: d */
    public final ReferenceQueue<C4947n<?>> f14136d;

    /* renamed from: e */
    public C4947n.a f14137e;

    /* renamed from: f */
    public volatile boolean f14138f;

    /* renamed from: g */
    @Nullable
    public volatile c f14139g;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.bumptech.glide.load.engine.a$a */
    public class a implements ThreadFactory {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.bumptech.glide.load.engine.a$a$a, reason: collision with other inner class name */
        public class RunnableC7982a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ Runnable val$r;

            public RunnableC7982a(Runnable runnable) {
                this.val$r = runnable;
            }

            @Override // java.lang.Runnable
            public void run() throws SecurityException, IllegalArgumentException {
                NBSRunnableInstrumentation.preRunMethod(this);
                Process.setThreadPriority(10);
                this.val$r.run();
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(@NonNull Runnable runnable) {
            return new Thread(new RunnableC7982a(runnable), "glide-active-resources");
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.bumptech.glide.load.engine.a$b */
    public class b implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C4915a.this.m14410b();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @VisibleForTesting
    /* renamed from: com.bumptech.glide.load.engine.a$c */
    public interface c {
        /* renamed from: a */
        void m14417a();
    }

    public C4915a(boolean z9) {
        this(z9, Executors.newSingleThreadExecutor(new a()));
    }

    /* renamed from: a */
    public synchronized void m14409a(InterfaceC6223b interfaceC6223b, C4947n<?> c4947n) {
        d dVarPut = this.f14135c.put(interfaceC6223b, new d(interfaceC6223b, c4947n, this.f14136d, this.f14133a));
        if (dVarPut != null) {
            dVarPut.m14418a();
        }
    }

    /* renamed from: c */
    public void m14411c(@NonNull d dVar) {
        InterfaceC4956s<?> interfaceC4956s;
        synchronized (this) {
            this.f14135c.remove(dVar.f14140a);
            if (dVar.f14141b && (interfaceC4956s = dVar.f14142c) != null) {
                this.f14137e.mo14568b(dVar.f14140a, new C4947n<>(interfaceC4956s, true, false, dVar.f14140a, this.f14137e));
            }
        }
    }

    /* renamed from: d */
    public synchronized void m14412d(InterfaceC6223b interfaceC6223b) {
        d dVarRemove = this.f14135c.remove(interfaceC6223b);
        if (dVarRemove != null) {
            dVarRemove.m14418a();
        }
    }

    @Nullable
    /* renamed from: e */
    public synchronized C4947n<?> m14413e(InterfaceC6223b interfaceC6223b) {
        d dVar = this.f14135c.get(interfaceC6223b);
        if (dVar == null) {
            return null;
        }
        C4947n<?> c4947n = dVar.get();
        if (c4947n == null) {
            m14411c(dVar);
        }
        return c4947n;
    }

    /* renamed from: g */
    public void m14415g(C4947n.a aVar) {
        synchronized (aVar) {
            synchronized (this) {
                this.f14137e = aVar;
            }
        }
    }

    @VisibleForTesting
    /* renamed from: h */
    public void m14416h() {
        this.f14138f = true;
        Executor executor = this.f14134b;
        if (executor instanceof ExecutorService) {
            C2662e.m2127c((ExecutorService) executor);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @VisibleForTesting
    /* renamed from: com.bumptech.glide.load.engine.a$d */
    public static final class d extends WeakReference<C4947n<?>> {

        /* renamed from: a */
        public final InterfaceC6223b f14140a;

        /* renamed from: b */
        public final boolean f14141b;

        /* renamed from: c */
        @Nullable
        public InterfaceC4956s<?> f14142c;

        /* renamed from: a */
        public void m14418a() {
            this.f14142c = null;
            clear();
        }

        public d(@NonNull InterfaceC6223b interfaceC6223b, @NonNull C4947n<?> c4947n, @NonNull ReferenceQueue<? super C4947n<?>> referenceQueue, boolean z9) {
            InterfaceC4956s<?> interfaceC4956s;
            super(c4947n, referenceQueue);
            this.f14140a = (InterfaceC6223b) C2669l.m2151d(interfaceC6223b);
            if (c4947n.m14613d() && z9) {
                interfaceC4956s = (InterfaceC4956s) C2669l.m2151d(c4947n.m14612c());
            } else {
                interfaceC4956s = null;
            }
            this.f14142c = interfaceC4956s;
            this.f14141b = c4947n.m14613d();
        }
    }

    /* renamed from: b */
    public void m14410b() {
        while (!this.f14138f) {
            try {
                m14411c((d) this.f14136d.remove());
                c cVar = this.f14139g;
                if (cVar != null) {
                    cVar.m14417a();
                }
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            }
        }
    }

    @VisibleForTesting
    /* renamed from: f */
    public void m14414f(c cVar) {
        this.f14139g = cVar;
    }

    @VisibleForTesting
    public C4915a(boolean z9, Executor executor) {
        this.f14135c = new HashMap();
        this.f14136d = new ReferenceQueue<>();
        this.f14133a = z9;
        this.f14134b = executor;
        executor.execute(new b());
    }
}
