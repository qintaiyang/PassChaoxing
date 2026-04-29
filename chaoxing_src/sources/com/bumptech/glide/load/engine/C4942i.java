package com.bumptech.glide.load.engine;

import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.core.util.Pools;
import com.bumptech.glide.C4883e;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.C4947n;
import com.bumptech.glide.load.engine.DecodeJob;
import com.bumptech.glide.load.engine.executor.ExecutorServiceC4937a;
import com.bumptech.glide.request.InterfaceC5051i;
import java.util.Map;
import java.util.concurrent.Executor;
import p028c4.C2662e;
import p028c4.C2665h;
import p028c4.C2669l;
import p182d4.C5697a;
import p275m3.C6226e;
import p275m3.InterfaceC6223b;
import p275m3.InterfaceC6229h;
import p295o3.C6316b;
import p295o3.InterfaceC6315a;
import p295o3.InterfaceC6324j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.bumptech.glide.load.engine.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4942i implements InterfaceC4944k, InterfaceC6324j.a, C4947n.a {

    /* renamed from: j */
    public static final int f14280j = 150;

    /* renamed from: a */
    public final C4949p f14282a;

    /* renamed from: b */
    public final C4946m f14283b;

    /* renamed from: c */
    public final InterfaceC6324j f14284c;

    /* renamed from: d */
    public final b f14285d;

    /* renamed from: e */
    public final C4959v f14286e;

    /* renamed from: f */
    public final c f14287f;

    /* renamed from: g */
    public final a f14288g;

    /* renamed from: h */
    public final C4915a f14289h;

    /* renamed from: i */
    public static final String f14279i = "Engine";

    /* renamed from: k */
    public static final boolean f14281k = Log.isLoggable(f14279i, 2);

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @VisibleForTesting
    /* renamed from: com.bumptech.glide.load.engine.i$a */
    public static class a {

        /* renamed from: a */
        public final DecodeJob.InterfaceC4912e f14290a;

        /* renamed from: b */
        public final Pools.Pool<DecodeJob<?>> f14291b = C5697a.m19189e(150, new C7983a());

        /* renamed from: c */
        public int f14292c;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.bumptech.glide.load.engine.i$a$a, reason: collision with other inner class name */
        public class C7983a implements C5697a.d<DecodeJob<?>> {
            public C7983a() {
            }

            @Override // p182d4.C5697a.d
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public DecodeJob<?> create() {
                a aVar = a.this;
                return new DecodeJob<>(aVar.f14290a, aVar.f14291b);
            }
        }

        /* renamed from: a */
        public <R> DecodeJob<R> m14580a(C4883e c4883e, Object obj, C4945l c4945l, InterfaceC6223b interfaceC6223b, int i9, int i10, Class<?> cls, Class<R> cls2, Priority priority, AbstractC4941h abstractC4941h, Map<Class<?>, InterfaceC6229h<?>> map, boolean z9, boolean z10, boolean z11, C6226e c6226e, DecodeJob.InterfaceC4909b<R> interfaceC4909b) {
            DecodeJob decodeJob = (DecodeJob) C2669l.m2151d(this.f14291b.acquire());
            int i11 = this.f14292c;
            this.f14292c = i11 + 1;
            return decodeJob.init(c4883e, obj, c4945l, interfaceC6223b, i9, i10, cls, cls2, priority, abstractC4941h, map, z9, z10, z11, c6226e, interfaceC4909b, i11);
        }

        public a(DecodeJob.InterfaceC4912e interfaceC4912e) {
            this.f14290a = interfaceC4912e;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @VisibleForTesting
    /* renamed from: com.bumptech.glide.load.engine.i$b */
    public static class b {

        /* renamed from: a */
        public final ExecutorServiceC4937a f14294a;

        /* renamed from: b */
        public final ExecutorServiceC4937a f14295b;

        /* renamed from: c */
        public final ExecutorServiceC4937a f14296c;

        /* renamed from: d */
        public final ExecutorServiceC4937a f14297d;

        /* renamed from: e */
        public final InterfaceC4944k f14298e;

        /* renamed from: f */
        public final C4947n.a f14299f;

        /* renamed from: g */
        public final Pools.Pool<C4943j<?>> f14300g = C5697a.m19189e(150, new a());

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.bumptech.glide.load.engine.i$b$a */
        public class a implements C5697a.d<C4943j<?>> {
            public a() {
            }

            @Override // p182d4.C5697a.d
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public C4943j<?> create() {
                b bVar = b.this;
                return new C4943j<>(bVar.f14294a, bVar.f14295b, bVar.f14296c, bVar.f14297d, bVar.f14298e, bVar.f14299f, bVar.f14300g);
            }
        }

        /* renamed from: a */
        public <R> C4943j<R> m14582a(InterfaceC6223b interfaceC6223b, boolean z9, boolean z10, boolean z11, boolean z12) {
            return ((C4943j) C2669l.m2151d(this.f14300g.acquire())).m14595k(interfaceC6223b, z9, z10, z11, z12);
        }

        @VisibleForTesting
        /* renamed from: b */
        public void m14583b() {
            C2662e.m2127c(this.f14294a);
            C2662e.m2127c(this.f14295b);
            C2662e.m2127c(this.f14296c);
            C2662e.m2127c(this.f14297d);
        }

        public b(ExecutorServiceC4937a executorServiceC4937a, ExecutorServiceC4937a executorServiceC4937a2, ExecutorServiceC4937a executorServiceC4937a3, ExecutorServiceC4937a executorServiceC4937a4, InterfaceC4944k interfaceC4944k, C4947n.a aVar) {
            this.f14294a = executorServiceC4937a;
            this.f14295b = executorServiceC4937a2;
            this.f14296c = executorServiceC4937a3;
            this.f14297d = executorServiceC4937a4;
            this.f14298e = interfaceC4944k;
            this.f14299f = aVar;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.bumptech.glide.load.engine.i$c */
    public static class c implements DecodeJob.InterfaceC4912e {

        /* renamed from: a */
        public final InterfaceC6315a.a f14302a;

        /* renamed from: b */
        public volatile InterfaceC6315a f14303b;

        @VisibleForTesting
        /* renamed from: b */
        public synchronized void m14585b() {
            if (this.f14303b == null) {
                return;
            }
            this.f14303b.clear();
        }

        @Override // com.bumptech.glide.load.engine.DecodeJob.InterfaceC4912e
        /* renamed from: a */
        public InterfaceC6315a mo14402a() {
            if (this.f14303b == null) {
                synchronized (this) {
                    try {
                        if (this.f14303b == null) {
                            this.f14303b = this.f14302a.build();
                        }
                        if (this.f14303b == null) {
                            this.f14303b = new C6316b();
                        }
                    } finally {
                    }
                }
            }
            return this.f14303b;
        }

        public c(InterfaceC6315a.a aVar) {
            this.f14302a = aVar;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.bumptech.glide.load.engine.i$d */
    public class d {

        /* renamed from: a */
        public final C4943j<?> f14304a;

        /* renamed from: b */
        public final InterfaceC5051i f14305b;

        public d(InterfaceC5051i interfaceC5051i, C4943j<?> c4943j) {
            this.f14305b = interfaceC5051i;
            this.f14304a = c4943j;
        }

        /* renamed from: a */
        public void m14586a() {
            synchronized (C4942i.this) {
                this.f14304a.m14601r(this.f14305b);
            }
        }
    }

    public C4942i(InterfaceC6324j interfaceC6324j, InterfaceC6315a.a aVar, ExecutorServiceC4937a executorServiceC4937a, ExecutorServiceC4937a executorServiceC4937a2, ExecutorServiceC4937a executorServiceC4937a3, ExecutorServiceC4937a executorServiceC4937a4, boolean z9) {
        this(interfaceC6324j, aVar, executorServiceC4937a, executorServiceC4937a2, executorServiceC4937a3, executorServiceC4937a4, null, null, null, null, null, null, z9);
    }

    @Override // com.bumptech.glide.load.engine.InterfaceC4944k
    /* renamed from: a */
    public synchronized void mo14567a(C4943j<?> c4943j, InterfaceC6223b interfaceC6223b) {
        this.f14282a.m14619e(interfaceC6223b, c4943j);
    }

    @Override // com.bumptech.glide.load.engine.InterfaceC4944k
    /* renamed from: d */
    public synchronized void mo14570d(C4943j<?> c4943j, InterfaceC6223b interfaceC6223b, C4947n<?> c4947n) {
        if (c4947n != null) {
            try {
                if (c4947n.m14613d()) {
                    this.f14289h.m14409a(interfaceC6223b, c4947n);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f14282a.m14619e(interfaceC6223b, c4943j);
    }

    /* renamed from: g */
    public <R> d m14573g(C4883e c4883e, Object obj, InterfaceC6223b interfaceC6223b, int i9, int i10, Class<?> cls, Class<R> cls2, Priority priority, AbstractC4941h abstractC4941h, Map<Class<?>, InterfaceC6229h<?>> map, boolean z9, boolean z10, C6226e c6226e, boolean z11, boolean z12, boolean z13, boolean z14, InterfaceC5051i interfaceC5051i, Executor executor) {
        long jM2131b = f14281k ? C2665h.m2131b() : 0L;
        C4945l c4945lM14609a = this.f14283b.m14609a(obj, interfaceC6223b, i9, i10, map, cls, cls2, c6226e);
        synchronized (this) {
            try {
                C4947n<?> c4947nM14576j = m14576j(c4945lM14609a, z11, jM2131b);
                if (c4947nM14576j == null) {
                    return m14579n(c4883e, obj, interfaceC6223b, i9, i10, cls, cls2, priority, abstractC4941h, map, z9, z10, c6226e, z11, z12, z13, z14, interfaceC5051i, executor, c4945lM14609a, jM2131b);
                }
                interfaceC5051i.mo14965c(c4947nM14576j, DataSource.MEMORY_CACHE, false);
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Nullable
    /* renamed from: j */
    public final C4947n<?> m14576j(C4945l c4945l, boolean z9, long j9) {
        if (!z9) {
            return null;
        }
        C4947n<?> c4947nM14574h = m14574h(c4945l);
        if (c4947nM14574h != null) {
            if (f14281k) {
                m14566k("Loaded resource from active resources", j9, c4945l);
            }
            return c4947nM14574h;
        }
        C4947n<?> c4947nM14575i = m14575i(c4945l);
        if (c4947nM14575i == null) {
            return null;
        }
        if (f14281k) {
            m14566k("Loaded resource from cache", j9, c4945l);
        }
        return c4947nM14575i;
    }

    /* renamed from: n */
    public final <R> d m14579n(C4883e c4883e, Object obj, InterfaceC6223b interfaceC6223b, int i9, int i10, Class<?> cls, Class<R> cls2, Priority priority, AbstractC4941h abstractC4941h, Map<Class<?>, InterfaceC6229h<?>> map, boolean z9, boolean z10, C6226e c6226e, boolean z11, boolean z12, boolean z13, boolean z14, InterfaceC5051i interfaceC5051i, Executor executor, C4945l c4945l, long j9) {
        C4943j<?> c4943jM14615a = this.f14282a.m14615a(c4945l, z14);
        if (c4943jM14615a != null) {
            c4943jM14615a.m14588a(interfaceC5051i, executor);
            if (f14281k) {
                m14566k("Added to existing load", j9, c4945l);
            }
            return new d(interfaceC5051i, c4943jM14615a);
        }
        C4943j<R> c4943jM14582a = this.f14285d.m14582a(c4945l, z11, z12, z13, z14);
        DecodeJob<R> decodeJobM14580a = this.f14288g.m14580a(c4883e, obj, c4945l, interfaceC6223b, i9, i10, cls, cls2, priority, abstractC4941h, map, z9, z10, z14, c6226e, c4943jM14582a);
        this.f14282a.m14618d(c4945l, c4943jM14582a);
        c4943jM14582a.m14588a(interfaceC5051i, executor);
        c4943jM14582a.m14602s(decodeJobM14580a);
        if (f14281k) {
            m14566k("Started new load", j9, c4945l);
        }
        return new d(interfaceC5051i, c4943jM14582a);
    }

    @VisibleForTesting
    public C4942i(InterfaceC6324j interfaceC6324j, InterfaceC6315a.a aVar, ExecutorServiceC4937a executorServiceC4937a, ExecutorServiceC4937a executorServiceC4937a2, ExecutorServiceC4937a executorServiceC4937a3, ExecutorServiceC4937a executorServiceC4937a4, C4949p c4949p, C4946m c4946m, C4915a c4915a, b bVar, a aVar2, C4959v c4959v, boolean z9) {
        this.f14284c = interfaceC6324j;
        c cVar = new c(aVar);
        this.f14287f = cVar;
        C4915a c4915a2 = c4915a == null ? new C4915a(z9) : c4915a;
        this.f14289h = c4915a2;
        c4915a2.m14415g(this);
        this.f14283b = c4946m == null ? new C4946m() : c4946m;
        this.f14282a = c4949p == null ? new C4949p() : c4949p;
        this.f14285d = bVar == null ? new b(executorServiceC4937a, executorServiceC4937a2, executorServiceC4937a3, executorServiceC4937a4, this, this) : bVar;
        this.f14288g = aVar2 == null ? new a(cVar) : aVar2;
        this.f14286e = c4959v == null ? new C4959v() : c4959v;
        interfaceC6324j.mo21087g(this);
    }

    /* renamed from: k */
    public static void m14566k(String str, long j9, InterfaceC6223b interfaceC6223b) {
        Log.v(f14279i, str + " in " + C2665h.m2130a(j9) + "ms, key: " + interfaceC6223b);
    }

    @Override // com.bumptech.glide.load.engine.C4947n.a
    /* renamed from: b */
    public void mo14568b(InterfaceC6223b interfaceC6223b, C4947n<?> c4947n) {
        this.f14289h.m14412d(interfaceC6223b);
        if (c4947n.m14613d()) {
            this.f14284c.mo21086f(interfaceC6223b, c4947n);
        } else {
            this.f14286e.m14645a(c4947n, false);
        }
    }

    @Override // p295o3.InterfaceC6324j.a
    /* renamed from: c */
    public void mo14569c(@NonNull InterfaceC4956s<?> interfaceC4956s) {
        this.f14286e.m14645a(interfaceC4956s, true);
    }

    /* renamed from: e */
    public void m14571e() {
        this.f14287f.mo14402a().clear();
    }

    /* renamed from: f */
    public final C4947n<?> m14572f(InterfaceC6223b interfaceC6223b) {
        InterfaceC4956s<?> interfaceC4956sMo21085d = this.f14284c.mo21085d(interfaceC6223b);
        if (interfaceC4956sMo21085d == null) {
            return null;
        }
        return interfaceC4956sMo21085d instanceof C4947n ? (C4947n) interfaceC4956sMo21085d : new C4947n<>(interfaceC4956sMo21085d, true, true, interfaceC6223b, this);
    }

    @Nullable
    /* renamed from: h */
    public final C4947n<?> m14574h(InterfaceC6223b interfaceC6223b) {
        C4947n<?> c4947nM14413e = this.f14289h.m14413e(interfaceC6223b);
        if (c4947nM14413e != null) {
            c4947nM14413e.m14611b();
        }
        return c4947nM14413e;
    }

    /* renamed from: l */
    public void m14577l(InterfaceC4956s<?> interfaceC4956s) {
        if (!(interfaceC4956s instanceof C4947n)) {
            throw new IllegalArgumentException("Cannot release anything but an EngineResource");
        }
        ((C4947n) interfaceC4956s).m14614e();
    }

    @VisibleForTesting
    /* renamed from: m */
    public void m14578m() {
        this.f14285d.m14583b();
        this.f14287f.m14585b();
        this.f14289h.m14416h();
    }

    /* renamed from: i */
    public final C4947n<?> m14575i(InterfaceC6223b interfaceC6223b) {
        C4947n<?> c4947nM14572f = m14572f(interfaceC6223b);
        if (c4947nM14572f != null) {
            c4947nM14572f.m14611b();
            this.f14289h.m14409a(interfaceC6223b, c4947nM14572f);
        }
        return c4947nM14572f;
    }
}
