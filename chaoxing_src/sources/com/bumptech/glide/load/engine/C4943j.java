package com.bumptech.glide.load.engine;

import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import androidx.core.util.Pools;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.C4947n;
import com.bumptech.glide.load.engine.DecodeJob;
import com.bumptech.glide.load.engine.executor.ExecutorServiceC4937a;
import com.bumptech.glide.request.InterfaceC5051i;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;
import p028c4.C2662e;
import p028c4.C2669l;
import p182d4.AbstractC5699c;
import p182d4.C5697a;
import p275m3.InterfaceC6223b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.bumptech.glide.load.engine.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4943j<R> implements DecodeJob.InterfaceC4909b<R>, C5697a.f {

    /* renamed from: z */
    public static final c f14307z = new c();

    /* renamed from: a */
    public final e f14308a;

    /* renamed from: b */
    public final AbstractC5699c f14309b;

    /* renamed from: c */
    public final C4947n.a f14310c;

    /* renamed from: d */
    public final Pools.Pool<C4943j<?>> f14311d;

    /* renamed from: e */
    public final c f14312e;

    /* renamed from: f */
    public final InterfaceC4944k f14313f;

    /* renamed from: g */
    public final ExecutorServiceC4937a f14314g;

    /* renamed from: h */
    public final ExecutorServiceC4937a f14315h;

    /* renamed from: i */
    public final ExecutorServiceC4937a f14316i;

    /* renamed from: j */
    public final ExecutorServiceC4937a f14317j;

    /* renamed from: k */
    public final AtomicInteger f14318k;

    /* renamed from: l */
    public InterfaceC6223b f14319l;

    /* renamed from: m */
    public boolean f14320m;

    /* renamed from: n */
    public boolean f14321n;

    /* renamed from: o */
    public boolean f14322o;

    /* renamed from: p */
    public boolean f14323p;

    /* renamed from: q */
    public InterfaceC4956s<?> f14324q;

    /* renamed from: r */
    public DataSource f14325r;

    /* renamed from: s */
    public boolean f14326s;

    /* renamed from: t */
    public GlideException f14327t;

    /* renamed from: u */
    public boolean f14328u;

    /* renamed from: v */
    public C4947n<?> f14329v;

    /* renamed from: w */
    public DecodeJob<R> f14330w;

    /* renamed from: x */
    public volatile boolean f14331x;

    /* renamed from: y */
    public boolean f14332y;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.bumptech.glide.load.engine.j$a */
    public class a implements Runnable {

        /* renamed from: cb */
        private final InterfaceC5051i f14333cb;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public a(InterfaceC5051i interfaceC5051i) {
            this.f14333cb = interfaceC5051i;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            synchronized (this.f14333cb.mo14968g()) {
                try {
                    synchronized (C4943j.this) {
                        try {
                            if (C4943j.this.f14308a.m14606c(this.f14333cb)) {
                                C4943j.this.m14589e(this.f14333cb);
                            }
                            C4943j.this.m14592h();
                        } catch (Throwable th) {
                            NBSRunnableInstrumentation.sufRunMethod(this);
                            throw th;
                        }
                    }
                } catch (Throwable th2) {
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    throw th2;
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
        private final InterfaceC5051i f14334cb;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public b(InterfaceC5051i interfaceC5051i) {
            this.f14334cb = interfaceC5051i;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            synchronized (this.f14334cb.mo14968g()) {
                try {
                    synchronized (C4943j.this) {
                        try {
                            if (C4943j.this.f14308a.m14606c(this.f14334cb)) {
                                C4943j.this.f14329v.m14611b();
                                C4943j.this.m14590f(this.f14334cb);
                                C4943j.this.m14601r(this.f14334cb);
                            }
                            C4943j.this.m14592h();
                        } catch (Throwable th) {
                            NBSRunnableInstrumentation.sufRunMethod(this);
                            throw th;
                        }
                    }
                } catch (Throwable th2) {
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    throw th2;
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
        public <R> C4947n<R> m14603a(InterfaceC4956s<R> interfaceC4956s, boolean z9, InterfaceC6223b interfaceC6223b, C4947n.a aVar) {
            return new C4947n<>(interfaceC4956s, z9, true, interfaceC6223b, aVar);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.bumptech.glide.load.engine.j$d */
    public static final class d {

        /* renamed from: a */
        public final InterfaceC5051i f14335a;

        /* renamed from: b */
        public final Executor f14336b;

        public boolean equals(Object obj) {
            if (obj instanceof d) {
                return this.f14335a.equals(((d) obj).f14335a);
            }
            return false;
        }

        public int hashCode() {
            return this.f14335a.hashCode();
        }

        public d(InterfaceC5051i interfaceC5051i, Executor executor) {
            this.f14335a = interfaceC5051i;
            this.f14336b = executor;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.bumptech.glide.load.engine.j$e */
    public static final class e implements Iterable<d> {

        /* renamed from: a */
        public final List<d> f14337a;

        public e() {
            this(new ArrayList(2));
        }

        public e(List<d> list) {
            this.f14337a = list;
        }

        /* renamed from: e */
        public static d m14604e(InterfaceC5051i interfaceC5051i) {
            return new d(interfaceC5051i, C2662e.m2125a());
        }

        /* renamed from: a */
        public void m14605a(InterfaceC5051i interfaceC5051i, Executor executor) {
            this.f14337a.add(new d(interfaceC5051i, executor));
        }

        /* renamed from: c */
        public boolean m14606c(InterfaceC5051i interfaceC5051i) {
            return this.f14337a.contains(m14604e(interfaceC5051i));
        }

        public void clear() {
            this.f14337a.clear();
        }

        /* renamed from: d */
        public e m14607d() {
            return new e(new ArrayList(this.f14337a));
        }

        /* renamed from: f */
        public void m14608f(InterfaceC5051i interfaceC5051i) {
            this.f14337a.remove(m14604e(interfaceC5051i));
        }

        public boolean isEmpty() {
            return this.f14337a.isEmpty();
        }

        @Override // java.lang.Iterable
        @NonNull
        public Iterator<d> iterator() {
            return this.f14337a.iterator();
        }

        public int size() {
            return this.f14337a.size();
        }
    }

    public C4943j(ExecutorServiceC4937a executorServiceC4937a, ExecutorServiceC4937a executorServiceC4937a2, ExecutorServiceC4937a executorServiceC4937a3, ExecutorServiceC4937a executorServiceC4937a4, InterfaceC4944k interfaceC4944k, C4947n.a aVar, Pools.Pool<C4943j<?>> pool) {
        this(executorServiceC4937a, executorServiceC4937a2, executorServiceC4937a3, executorServiceC4937a4, interfaceC4944k, aVar, pool, f14307z);
    }

    /* renamed from: q */
    private synchronized void m14587q() {
        if (this.f14319l == null) {
            throw new IllegalArgumentException();
        }
        this.f14308a.clear();
        this.f14319l = null;
        this.f14329v = null;
        this.f14324q = null;
        this.f14328u = false;
        this.f14331x = false;
        this.f14326s = false;
        this.f14332y = false;
        this.f14330w.release(false);
        this.f14330w = null;
        this.f14327t = null;
        this.f14325r = null;
        this.f14311d.release(this);
    }

    /* renamed from: a */
    public synchronized void m14588a(InterfaceC5051i interfaceC5051i, Executor executor) {
        try {
            this.f14309b.mo19204c();
            this.f14308a.m14605a(interfaceC5051i, executor);
            if (this.f14326s) {
                m14594j(1);
                executor.execute(new b(interfaceC5051i));
            } else if (this.f14328u) {
                m14594j(1);
                executor.execute(new a(interfaceC5051i));
            } else {
                C2669l.m2148a(!this.f14331x, "Cannot add callbacks to a cancelled EngineJob");
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.bumptech.glide.load.engine.DecodeJob.InterfaceC4909b
    /* renamed from: b */
    public void mo14394b(GlideException glideException) {
        synchronized (this) {
            this.f14327t = glideException;
        }
        m14598n();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bumptech.glide.load.engine.DecodeJob.InterfaceC4909b
    /* renamed from: c */
    public void mo14395c(InterfaceC4956s<R> interfaceC4956s, DataSource dataSource, boolean z9) {
        synchronized (this) {
            this.f14324q = interfaceC4956s;
            this.f14325r = dataSource;
            this.f14332y = z9;
        }
        m14599o();
    }

    /* renamed from: h */
    public void m14592h() {
        C4947n<?> c4947n;
        synchronized (this) {
            try {
                this.f14309b.mo19204c();
                C2669l.m2148a(m14597m(), "Not yet complete!");
                int iDecrementAndGet = this.f14318k.decrementAndGet();
                C2669l.m2148a(iDecrementAndGet >= 0, "Can't decrement below 0");
                if (iDecrementAndGet == 0) {
                    c4947n = this.f14329v;
                    m14587q();
                } else {
                    c4947n = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (c4947n != null) {
            c4947n.m14614e();
        }
    }

    /* renamed from: j */
    public synchronized void m14594j(int i9) {
        C4947n<?> c4947n;
        C2669l.m2148a(m14597m(), "Not yet complete!");
        if (this.f14318k.getAndAdd(i9) == 0 && (c4947n = this.f14329v) != null) {
            c4947n.m14611b();
        }
    }

    @VisibleForTesting
    /* renamed from: k */
    public synchronized C4943j<R> m14595k(InterfaceC6223b interfaceC6223b, boolean z9, boolean z10, boolean z11, boolean z12) {
        this.f14319l = interfaceC6223b;
        this.f14320m = z9;
        this.f14321n = z10;
        this.f14322o = z11;
        this.f14323p = z12;
        return this;
    }

    /* renamed from: l */
    public synchronized boolean m14596l() {
        return this.f14331x;
    }

    /* renamed from: n */
    public void m14598n() {
        synchronized (this) {
            try {
                this.f14309b.mo19204c();
                if (this.f14331x) {
                    m14587q();
                    return;
                }
                if (this.f14308a.isEmpty()) {
                    throw new IllegalStateException("Received an exception without any callbacks to notify");
                }
                if (this.f14328u) {
                    throw new IllegalStateException("Already failed once");
                }
                this.f14328u = true;
                InterfaceC6223b interfaceC6223b = this.f14319l;
                e eVarM14607d = this.f14308a.m14607d();
                m14594j(eVarM14607d.size() + 1);
                this.f14313f.mo14570d(this, interfaceC6223b, null);
                Iterator<d> it = eVarM14607d.iterator();
                while (it.hasNext()) {
                    d next = it.next();
                    next.f14336b.execute(new a(next.f14335a));
                }
                m14592h();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: o */
    public void m14599o() {
        synchronized (this) {
            try {
                this.f14309b.mo19204c();
                if (this.f14331x) {
                    this.f14324q.recycle();
                    m14587q();
                    return;
                }
                if (this.f14308a.isEmpty()) {
                    throw new IllegalStateException("Received a resource without any callbacks to notify");
                }
                if (this.f14326s) {
                    throw new IllegalStateException("Already have resource");
                }
                this.f14329v = this.f14312e.m14603a(this.f14324q, this.f14320m, this.f14319l, this.f14310c);
                this.f14326s = true;
                e eVarM14607d = this.f14308a.m14607d();
                m14594j(eVarM14607d.size() + 1);
                this.f14313f.mo14570d(this, this.f14319l, this.f14329v);
                Iterator<d> it = eVarM14607d.iterator();
                while (it.hasNext()) {
                    d next = it.next();
                    next.f14336b.execute(new b(next.f14335a));
                }
                m14592h();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: r */
    public synchronized void m14601r(InterfaceC5051i interfaceC5051i) {
        try {
            this.f14309b.mo19204c();
            this.f14308a.m14608f(interfaceC5051i);
            if (this.f14308a.isEmpty()) {
                m14591g();
                if (this.f14326s || this.f14328u) {
                    if (this.f14318k.get() == 0) {
                        m14587q();
                    }
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* renamed from: s */
    public synchronized void m14602s(DecodeJob<R> decodeJob) {
        try {
            this.f14330w = decodeJob;
            (decodeJob.willDecodeFromCache() ? this.f14314g : m14593i()).execute(decodeJob);
        } catch (Throwable th) {
            throw th;
        }
    }

    @VisibleForTesting
    public C4943j(ExecutorServiceC4937a executorServiceC4937a, ExecutorServiceC4937a executorServiceC4937a2, ExecutorServiceC4937a executorServiceC4937a3, ExecutorServiceC4937a executorServiceC4937a4, InterfaceC4944k interfaceC4944k, C4947n.a aVar, Pools.Pool<C4943j<?>> pool, c cVar) {
        this.f14308a = new e();
        this.f14309b = AbstractC5699c.m19202a();
        this.f14318k = new AtomicInteger();
        this.f14314g = executorServiceC4937a;
        this.f14315h = executorServiceC4937a2;
        this.f14316i = executorServiceC4937a3;
        this.f14317j = executorServiceC4937a4;
        this.f14313f = interfaceC4944k;
        this.f14310c = aVar;
        this.f14311d = pool;
        this.f14312e = cVar;
    }

    @GuardedBy("this")
    /* renamed from: e */
    public void m14589e(InterfaceC5051i interfaceC5051i) {
        try {
            interfaceC5051i.mo14964b(this.f14327t);
        } catch (Throwable th) {
            throw new CallbackException(th);
        }
    }

    @GuardedBy("this")
    /* renamed from: f */
    public void m14590f(InterfaceC5051i interfaceC5051i) {
        try {
            interfaceC5051i.mo14965c(this.f14329v, this.f14325r, this.f14332y);
        } catch (Throwable th) {
            throw new CallbackException(th);
        }
    }

    @Override // p182d4.C5697a.f
    @NonNull
    public AbstractC5699c getVerifier() {
        return this.f14309b;
    }

    /* renamed from: i */
    public final ExecutorServiceC4937a m14593i() {
        return this.f14321n ? this.f14316i : this.f14322o ? this.f14317j : this.f14315h;
    }

    /* renamed from: m */
    public final boolean m14597m() {
        return this.f14328u || this.f14326s || this.f14331x;
    }

    /* renamed from: p */
    public boolean m14600p() {
        return this.f14323p;
    }

    @Override // com.bumptech.glide.load.engine.DecodeJob.InterfaceC4909b
    /* renamed from: d */
    public void mo14396d(DecodeJob<?> decodeJob) {
        m14593i().execute(decodeJob);
    }

    /* renamed from: g */
    public void m14591g() {
        if (m14597m()) {
            return;
        }
        this.f14331x = true;
        this.f14330w.cancel();
        this.f14313f.mo14567a(this, this.f14319l);
    }
}
