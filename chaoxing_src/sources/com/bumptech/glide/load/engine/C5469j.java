package com.bumptech.glide.load.engine;

import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import androidx.core.util.Pools;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.C5473n;
import com.bumptech.glide.load.engine.DecodeJob;
import com.bumptech.glide.load.engine.executor.ExecutorServiceC5463a;
import com.bumptech.glide.request.InterfaceC5577i;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;
import p058c4.C3107e;
import p058c4.C3114l;
import p504d4.AbstractC32388c;
import p504d4.C32386a;
import p758m3.InterfaceC37612b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.bumptech.glide.load.engine.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5469j<R> implements DecodeJob.InterfaceC5435b<R>, C32386a.f {

    /* renamed from: z */
    public static final c f16034z = new c();

    /* renamed from: a */
    public final e f16035a;

    /* renamed from: b */
    public final AbstractC32388c f16036b;

    /* renamed from: c */
    public final C5473n.a f16037c;

    /* renamed from: d */
    public final Pools.Pool<C5469j<?>> f16038d;

    /* renamed from: e */
    public final c f16039e;

    /* renamed from: f */
    public final InterfaceC5470k f16040f;

    /* renamed from: g */
    public final ExecutorServiceC5463a f16041g;

    /* renamed from: h */
    public final ExecutorServiceC5463a f16042h;

    /* renamed from: i */
    public final ExecutorServiceC5463a f16043i;

    /* renamed from: j */
    public final ExecutorServiceC5463a f16044j;

    /* renamed from: k */
    public final AtomicInteger f16045k;

    /* renamed from: l */
    public InterfaceC37612b f16046l;

    /* renamed from: m */
    public boolean f16047m;

    /* renamed from: n */
    public boolean f16048n;

    /* renamed from: o */
    public boolean f16049o;

    /* renamed from: p */
    public boolean f16050p;

    /* renamed from: q */
    public InterfaceC5482s<?> f16051q;

    /* renamed from: r */
    public DataSource f16052r;

    /* renamed from: s */
    public boolean f16053s;

    /* renamed from: t */
    public GlideException f16054t;

    /* renamed from: u */
    public boolean f16055u;

    /* renamed from: v */
    public C5473n<?> f16056v;

    /* renamed from: w */
    public DecodeJob<R> f16057w;

    /* renamed from: x */
    public volatile boolean f16058x;

    /* renamed from: y */
    public boolean f16059y;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.bumptech.glide.load.engine.j$a */
    public class a implements Runnable {

        /* renamed from: cb */
        private final InterfaceC5577i f16060cb;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public a(InterfaceC5577i interfaceC5577i) {
            this.f16060cb = interfaceC5577i;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            synchronized (this.f16060cb.mo18238g()) {
                try {
                    synchronized (C5469j.this) {
                        try {
                            if (C5469j.this.f16035a.m17876c(this.f16060cb)) {
                                C5469j.this.m17859e(this.f16060cb);
                            }
                            C5469j.this.m17862h();
                        } catch (Throwable th2) {
                            NBSRunnableInstrumentation.sufRunMethod(this);
                            throw th2;
                        }
                    }
                } catch (Throwable th3) {
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    throw th3;
                }
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.bumptech.glide.load.engine.j$b */
    public class b implements Runnable {

        /* renamed from: cb */
        private final InterfaceC5577i f16061cb;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public b(InterfaceC5577i interfaceC5577i) {
            this.f16061cb = interfaceC5577i;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            synchronized (this.f16061cb.mo18238g()) {
                try {
                    synchronized (C5469j.this) {
                        try {
                            if (C5469j.this.f16035a.m17876c(this.f16061cb)) {
                                C5469j.this.f16056v.m17881b();
                                C5469j.this.m17860f(this.f16061cb);
                                C5469j.this.m17871r(this.f16061cb);
                            }
                            C5469j.this.m17862h();
                        } catch (Throwable th2) {
                            NBSRunnableInstrumentation.sufRunMethod(this);
                            throw th2;
                        }
                    }
                } catch (Throwable th3) {
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    throw th3;
                }
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @VisibleForTesting
    /* renamed from: com.bumptech.glide.load.engine.j$c */
    public static class c {
        /* renamed from: a */
        public <R> C5473n<R> m17873a(InterfaceC5482s<R> interfaceC5482s, boolean z11, InterfaceC37612b interfaceC37612b, C5473n.a aVar) {
            return new C5473n<>(interfaceC5482s, z11, true, interfaceC37612b, aVar);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.bumptech.glide.load.engine.j$d */
    public static final class d {

        /* renamed from: a */
        public final InterfaceC5577i f16062a;

        /* renamed from: b */
        public final Executor f16063b;

        public boolean equals(Object obj) {
            if (obj instanceof d) {
                return this.f16062a.equals(((d) obj).f16062a);
            }
            return false;
        }

        public int hashCode() {
            return this.f16062a.hashCode();
        }

        public d(InterfaceC5577i interfaceC5577i, Executor executor) {
            this.f16062a = interfaceC5577i;
            this.f16063b = executor;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.bumptech.glide.load.engine.j$e */
    public static final class e implements Iterable<d> {

        /* renamed from: a */
        public final List<d> f16064a;

        public e() {
            this(new ArrayList(2));
        }

        public e(List<d> list) {
            this.f16064a = list;
        }

        /* renamed from: e */
        public static d m17874e(InterfaceC5577i interfaceC5577i) {
            return new d(interfaceC5577i, C3107e.m5056a());
        }

        /* renamed from: a */
        public void m17875a(InterfaceC5577i interfaceC5577i, Executor executor) {
            this.f16064a.add(new d(interfaceC5577i, executor));
        }

        /* renamed from: c */
        public boolean m17876c(InterfaceC5577i interfaceC5577i) {
            return this.f16064a.contains(m17874e(interfaceC5577i));
        }

        public void clear() {
            this.f16064a.clear();
        }

        /* renamed from: d */
        public e m17877d() {
            return new e(new ArrayList(this.f16064a));
        }

        /* renamed from: f */
        public void m17878f(InterfaceC5577i interfaceC5577i) {
            this.f16064a.remove(m17874e(interfaceC5577i));
        }

        public boolean isEmpty() {
            return this.f16064a.isEmpty();
        }

        @Override // java.lang.Iterable
        @NonNull
        public Iterator<d> iterator() {
            return this.f16064a.iterator();
        }

        public int size() {
            return this.f16064a.size();
        }
    }

    public C5469j(ExecutorServiceC5463a executorServiceC5463a, ExecutorServiceC5463a executorServiceC5463a2, ExecutorServiceC5463a executorServiceC5463a3, ExecutorServiceC5463a executorServiceC5463a4, InterfaceC5470k interfaceC5470k, C5473n.a aVar, Pools.Pool<C5469j<?>> pool) {
        this(executorServiceC5463a, executorServiceC5463a2, executorServiceC5463a3, executorServiceC5463a4, interfaceC5470k, aVar, pool, f16034z);
    }

    /* renamed from: q */
    private synchronized void m17857q() {
        if (this.f16046l == null) {
            throw new IllegalArgumentException();
        }
        this.f16035a.clear();
        this.f16046l = null;
        this.f16056v = null;
        this.f16051q = null;
        this.f16055u = false;
        this.f16058x = false;
        this.f16053s = false;
        this.f16059y = false;
        this.f16057w.release(false);
        this.f16057w = null;
        this.f16054t = null;
        this.f16052r = null;
        this.f16038d.release(this);
    }

    /* renamed from: a */
    public synchronized void m17858a(InterfaceC5577i interfaceC5577i, Executor executor) {
        try {
            this.f16036b.mo131959c();
            this.f16035a.m17875a(interfaceC5577i, executor);
            if (this.f16053s) {
                m17864j(1);
                executor.execute(new b(interfaceC5577i));
            } else if (this.f16055u) {
                m17864j(1);
                executor.execute(new a(interfaceC5577i));
            } else {
                C3114l.m5079a(!this.f16058x, "Cannot add callbacks to a cancelled EngineJob");
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // com.bumptech.glide.load.engine.DecodeJob.InterfaceC5435b
    /* renamed from: b */
    public void mo17664b(GlideException glideException) {
        synchronized (this) {
            this.f16054t = glideException;
        }
        m17868n();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bumptech.glide.load.engine.DecodeJob.InterfaceC5435b
    /* renamed from: c */
    public void mo17665c(InterfaceC5482s<R> interfaceC5482s, DataSource dataSource, boolean z11) {
        synchronized (this) {
            this.f16051q = interfaceC5482s;
            this.f16052r = dataSource;
            this.f16059y = z11;
        }
        m17869o();
    }

    /* renamed from: h */
    public void m17862h() {
        C5473n<?> c5473n;
        synchronized (this) {
            try {
                this.f16036b.mo131959c();
                C3114l.m5079a(m17867m(), "Not yet complete!");
                int iDecrementAndGet = this.f16045k.decrementAndGet();
                C3114l.m5079a(iDecrementAndGet >= 0, "Can't decrement below 0");
                if (iDecrementAndGet == 0) {
                    c5473n = this.f16056v;
                    m17857q();
                } else {
                    c5473n = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (c5473n != null) {
            c5473n.m17884e();
        }
    }

    /* renamed from: j */
    public synchronized void m17864j(int i11) {
        C5473n<?> c5473n;
        C3114l.m5079a(m17867m(), "Not yet complete!");
        if (this.f16045k.getAndAdd(i11) == 0 && (c5473n = this.f16056v) != null) {
            c5473n.m17881b();
        }
    }

    @VisibleForTesting
    /* renamed from: k */
    public synchronized C5469j<R> m17865k(InterfaceC37612b interfaceC37612b, boolean z11, boolean z12, boolean z13, boolean z14) {
        this.f16046l = interfaceC37612b;
        this.f16047m = z11;
        this.f16048n = z12;
        this.f16049o = z13;
        this.f16050p = z14;
        return this;
    }

    /* renamed from: l */
    public synchronized boolean m17866l() {
        return this.f16058x;
    }

    /* renamed from: n */
    public void m17868n() {
        synchronized (this) {
            try {
                this.f16036b.mo131959c();
                if (this.f16058x) {
                    m17857q();
                    return;
                }
                if (this.f16035a.isEmpty()) {
                    throw new IllegalStateException("Received an exception without any callbacks to notify");
                }
                if (this.f16055u) {
                    throw new IllegalStateException("Already failed once");
                }
                this.f16055u = true;
                InterfaceC37612b interfaceC37612b = this.f16046l;
                e eVarM17877d = this.f16035a.m17877d();
                m17864j(eVarM17877d.size() + 1);
                this.f16040f.mo17840d(this, interfaceC37612b, null);
                Iterator<d> it = eVarM17877d.iterator();
                while (it.hasNext()) {
                    d next = it.next();
                    next.f16063b.execute(new a(next.f16062a));
                }
                m17862h();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: o */
    public void m17869o() {
        synchronized (this) {
            try {
                this.f16036b.mo131959c();
                if (this.f16058x) {
                    this.f16051q.recycle();
                    m17857q();
                    return;
                }
                if (this.f16035a.isEmpty()) {
                    throw new IllegalStateException("Received a resource without any callbacks to notify");
                }
                if (this.f16053s) {
                    throw new IllegalStateException("Already have resource");
                }
                this.f16056v = this.f16039e.m17873a(this.f16051q, this.f16047m, this.f16046l, this.f16037c);
                this.f16053s = true;
                e eVarM17877d = this.f16035a.m17877d();
                m17864j(eVarM17877d.size() + 1);
                this.f16040f.mo17840d(this, this.f16046l, this.f16056v);
                Iterator<d> it = eVarM17877d.iterator();
                while (it.hasNext()) {
                    d next = it.next();
                    next.f16063b.execute(new b(next.f16062a));
                }
                m17862h();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: r */
    public synchronized void m17871r(InterfaceC5577i interfaceC5577i) {
        try {
            this.f16036b.mo131959c();
            this.f16035a.m17878f(interfaceC5577i);
            if (this.f16035a.isEmpty()) {
                m17861g();
                if (this.f16053s || this.f16055u) {
                    if (this.f16045k.get() == 0) {
                        m17857q();
                    }
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: s */
    public synchronized void m17872s(DecodeJob<R> decodeJob) {
        try {
            this.f16057w = decodeJob;
            (decodeJob.willDecodeFromCache() ? this.f16041g : m17863i()).execute(decodeJob);
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @VisibleForTesting
    public C5469j(ExecutorServiceC5463a executorServiceC5463a, ExecutorServiceC5463a executorServiceC5463a2, ExecutorServiceC5463a executorServiceC5463a3, ExecutorServiceC5463a executorServiceC5463a4, InterfaceC5470k interfaceC5470k, C5473n.a aVar, Pools.Pool<C5469j<?>> pool, c cVar) {
        this.f16035a = new e();
        this.f16036b = AbstractC32388c.m131957a();
        this.f16045k = new AtomicInteger();
        this.f16041g = executorServiceC5463a;
        this.f16042h = executorServiceC5463a2;
        this.f16043i = executorServiceC5463a3;
        this.f16044j = executorServiceC5463a4;
        this.f16040f = interfaceC5470k;
        this.f16037c = aVar;
        this.f16038d = pool;
        this.f16039e = cVar;
    }

    @GuardedBy("this")
    /* renamed from: e */
    public void m17859e(InterfaceC5577i interfaceC5577i) {
        try {
            interfaceC5577i.mo18234b(this.f16054t);
        } catch (Throwable th2) {
            throw new CallbackException(th2);
        }
    }

    @GuardedBy("this")
    /* renamed from: f */
    public void m17860f(InterfaceC5577i interfaceC5577i) {
        try {
            interfaceC5577i.mo18235c(this.f16056v, this.f16052r, this.f16059y);
        } catch (Throwable th2) {
            throw new CallbackException(th2);
        }
    }

    @Override // p504d4.C32386a.f
    @NonNull
    public AbstractC32388c getVerifier() {
        return this.f16036b;
    }

    /* renamed from: i */
    public final ExecutorServiceC5463a m17863i() {
        return this.f16048n ? this.f16043i : this.f16049o ? this.f16044j : this.f16042h;
    }

    /* renamed from: m */
    public final boolean m17867m() {
        return this.f16055u || this.f16053s || this.f16058x;
    }

    /* renamed from: p */
    public boolean m17870p() {
        return this.f16050p;
    }

    @Override // com.bumptech.glide.load.engine.DecodeJob.InterfaceC5435b
    /* renamed from: d */
    public void mo17666d(DecodeJob<?> decodeJob) {
        m17863i().execute(decodeJob);
    }

    /* renamed from: g */
    public void m17861g() {
        if (m17867m()) {
            return;
        }
        this.f16058x = true;
        this.f16057w.cancel();
        this.f16040f.mo17837a(this, this.f16046l);
    }
}
