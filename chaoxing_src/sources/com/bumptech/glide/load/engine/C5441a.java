package com.bumptech.glide.load.engine;

import android.os.Process;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.bumptech.glide.load.engine.C5473n;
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
import p058c4.C3107e;
import p058c4.C3114l;
import p758m3.InterfaceC37612b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.bumptech.glide.load.engine.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C5441a {

    /* renamed from: a */
    public final boolean f15860a;

    /* renamed from: b */
    public final Executor f15861b;

    /* renamed from: c */
    @VisibleForTesting
    public final Map<InterfaceC37612b, d> f15862c;

    /* renamed from: d */
    public final ReferenceQueue<C5473n<?>> f15863d;

    /* renamed from: e */
    public C5473n.a f15864e;

    /* renamed from: f */
    public volatile boolean f15865f;

    /* renamed from: g */
    @Nullable
    public volatile c f15866g;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.bumptech.glide.load.engine.a$a */
    public class a implements ThreadFactory {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.bumptech.glide.load.engine.a$a$a, reason: collision with other inner class name */
        public class RunnableC42049a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ Runnable val$r;

            public RunnableC42049a(Runnable runnable) {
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
            return new Thread(new RunnableC42049a(runnable), "glide-active-resources");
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
            C5441a.this.m17680b();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @VisibleForTesting
    /* renamed from: com.bumptech.glide.load.engine.a$c */
    public interface c {
        /* renamed from: a */
        void m17687a();
    }

    public C5441a(boolean z11) {
        this(z11, Executors.newSingleThreadExecutor(new a()));
    }

    /* renamed from: a */
    public synchronized void m17679a(InterfaceC37612b interfaceC37612b, C5473n<?> c5473n) {
        d dVarPut = this.f15862c.put(interfaceC37612b, new d(interfaceC37612b, c5473n, this.f15863d, this.f15860a));
        if (dVarPut != null) {
            dVarPut.m17688a();
        }
    }

    /* renamed from: c */
    public void m17681c(@NonNull d dVar) {
        InterfaceC5482s<?> interfaceC5482s;
        synchronized (this) {
            this.f15862c.remove(dVar.f15867a);
            if (dVar.f15868b && (interfaceC5482s = dVar.f15869c) != null) {
                this.f15864e.mo17838b(dVar.f15867a, new C5473n<>(interfaceC5482s, true, false, dVar.f15867a, this.f15864e));
            }
        }
    }

    /* renamed from: d */
    public synchronized void m17682d(InterfaceC37612b interfaceC37612b) {
        d dVarRemove = this.f15862c.remove(interfaceC37612b);
        if (dVarRemove != null) {
            dVarRemove.m17688a();
        }
    }

    @Nullable
    /* renamed from: e */
    public synchronized C5473n<?> m17683e(InterfaceC37612b interfaceC37612b) {
        d dVar = this.f15862c.get(interfaceC37612b);
        if (dVar == null) {
            return null;
        }
        C5473n<?> c5473n = dVar.get();
        if (c5473n == null) {
            m17681c(dVar);
        }
        return c5473n;
    }

    /* renamed from: g */
    public void m17685g(C5473n.a aVar) {
        synchronized (aVar) {
            synchronized (this) {
                this.f15864e = aVar;
            }
        }
    }

    @VisibleForTesting
    /* renamed from: h */
    public void m17686h() {
        this.f15865f = true;
        Executor executor = this.f15861b;
        if (executor instanceof ExecutorService) {
            C3107e.m5058c((ExecutorService) executor);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @VisibleForTesting
    /* renamed from: com.bumptech.glide.load.engine.a$d */
    public static final class d extends WeakReference<C5473n<?>> {

        /* renamed from: a */
        public final InterfaceC37612b f15867a;

        /* renamed from: b */
        public final boolean f15868b;

        /* renamed from: c */
        @Nullable
        public InterfaceC5482s<?> f15869c;

        /* renamed from: a */
        public void m17688a() {
            this.f15869c = null;
            clear();
        }

        public d(@NonNull InterfaceC37612b interfaceC37612b, @NonNull C5473n<?> c5473n, @NonNull ReferenceQueue<? super C5473n<?>> referenceQueue, boolean z11) {
            InterfaceC5482s<?> interfaceC5482s;
            super(c5473n, referenceQueue);
            this.f15867a = (InterfaceC37612b) C3114l.m5082d(interfaceC37612b);
            if (c5473n.m17883d() && z11) {
                interfaceC5482s = (InterfaceC5482s) C3114l.m5082d(c5473n.m17882c());
            } else {
                interfaceC5482s = null;
            }
            this.f15869c = interfaceC5482s;
            this.f15868b = c5473n.m17883d();
        }
    }

    /* renamed from: b */
    public void m17680b() {
        while (!this.f15865f) {
            try {
                m17681c((d) this.f15863d.remove());
                c cVar = this.f15866g;
                if (cVar != null) {
                    cVar.m17687a();
                }
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            }
        }
    }

    @VisibleForTesting
    /* renamed from: f */
    public void m17684f(c cVar) {
        this.f15866g = cVar;
    }

    @VisibleForTesting
    public C5441a(boolean z11, Executor executor) {
        this.f15862c = new HashMap();
        this.f15863d = new ReferenceQueue<>();
        this.f15860a = z11;
        this.f15861b = executor;
        executor.execute(new b());
    }
}
