package com.bumptech.glide.load.engine;

import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.core.util.Pools;
import com.bumptech.glide.C5409e;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.C5473n;
import com.bumptech.glide.load.engine.DecodeJob;
import com.bumptech.glide.load.engine.executor.ExecutorServiceC5463a;
import com.bumptech.glide.request.InterfaceC5577i;
import java.util.Map;
import java.util.concurrent.Executor;
import p058c4.C3107e;
import p058c4.C3110h;
import p058c4.C3114l;
import p504d4.C32386a;
import p758m3.C37615e;
import p758m3.InterfaceC37612b;
import p758m3.InterfaceC37618h;
import p800o3.C38073b;
import p800o3.InterfaceC38072a;
import p800o3.InterfaceC38081j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.bumptech.glide.load.engine.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5468i implements InterfaceC5470k, InterfaceC38081j.a, C5473n.a {

    /* renamed from: j */
    public static final int f16007j = 150;

    /* renamed from: a */
    public final C5475p f16009a;

    /* renamed from: b */
    public final C5472m f16010b;

    /* renamed from: c */
    public final InterfaceC38081j f16011c;

    /* renamed from: d */
    public final b f16012d;

    /* renamed from: e */
    public final C5485v f16013e;

    /* renamed from: f */
    public final c f16014f;

    /* renamed from: g */
    public final a f16015g;

    /* renamed from: h */
    public final C5441a f16016h;

    /* renamed from: i */
    public static final String f16006i = "Engine";

    /* renamed from: k */
    public static final boolean f16008k = Log.isLoggable(f16006i, 2);

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @VisibleForTesting
    /* renamed from: com.bumptech.glide.load.engine.i$a */
    public static class a {

        /* renamed from: a */
        public final DecodeJob.InterfaceC5438e f16017a;

        /* renamed from: b */
        public final Pools.Pool<DecodeJob<?>> f16018b = C32386a.m131944e(150, new C42050a());

        /* renamed from: c */
        public int f16019c;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.bumptech.glide.load.engine.i$a$a, reason: collision with other inner class name */
        public class C42050a implements C32386a.d<DecodeJob<?>> {
            public C42050a() {
            }

            @Override // p504d4.C32386a.d
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public DecodeJob<?> create() {
                a aVar = a.this;
                return new DecodeJob<>(aVar.f16017a, aVar.f16018b);
            }
        }

        /* renamed from: a */
        public <R> DecodeJob<R> m17850a(C5409e c5409e, Object obj, C5471l c5471l, InterfaceC37612b interfaceC37612b, int i11, int i12, Class<?> cls, Class<R> cls2, Priority priority, AbstractC5467h abstractC5467h, Map<Class<?>, InterfaceC37618h<?>> map, boolean z11, boolean z12, boolean z13, C37615e c37615e, DecodeJob.InterfaceC5435b<R> interfaceC5435b) {
            DecodeJob decodeJob = (DecodeJob) C3114l.m5082d(this.f16018b.acquire());
            int i13 = this.f16019c;
            this.f16019c = i13 + 1;
            return decodeJob.init(c5409e, obj, c5471l, interfaceC37612b, i11, i12, cls, cls2, priority, abstractC5467h, map, z11, z12, z13, c37615e, interfaceC5435b, i13);
        }

        public a(DecodeJob.InterfaceC5438e interfaceC5438e) {
            this.f16017a = interfaceC5438e;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @VisibleForTesting
    /* renamed from: com.bumptech.glide.load.engine.i$b */
    public static class b {

        /* renamed from: a */
        public final ExecutorServiceC5463a f16021a;

        /* renamed from: b */
        public final ExecutorServiceC5463a f16022b;

        /* renamed from: c */
        public final ExecutorServiceC5463a f16023c;

        /* renamed from: d */
        public final ExecutorServiceC5463a f16024d;

        /* renamed from: e */
        public final InterfaceC5470k f16025e;

        /* renamed from: f */
        public final C5473n.a f16026f;

        /* renamed from: g */
        public final Pools.Pool<C5469j<?>> f16027g = C32386a.m131944e(150, new a());

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.bumptech.glide.load.engine.i$b$a */
        public class a implements C32386a.d<C5469j<?>> {
            public a() {
            }

            @Override // p504d4.C32386a.d
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public C5469j<?> create() {
                b bVar = b.this;
                return new C5469j<>(bVar.f16021a, bVar.f16022b, bVar.f16023c, bVar.f16024d, bVar.f16025e, bVar.f16026f, bVar.f16027g);
            }
        }

        /* renamed from: a */
        public <R> C5469j<R> m17852a(InterfaceC37612b interfaceC37612b, boolean z11, boolean z12, boolean z13, boolean z14) {
            return ((C5469j) C3114l.m5082d(this.f16027g.acquire())).m17865k(interfaceC37612b, z11, z12, z13, z14);
        }

        @VisibleForTesting
        /* renamed from: b */
        public void m17853b() {
            C3107e.m5058c(this.f16021a);
            C3107e.m5058c(this.f16022b);
            C3107e.m5058c(this.f16023c);
            C3107e.m5058c(this.f16024d);
        }

        public b(ExecutorServiceC5463a executorServiceC5463a, ExecutorServiceC5463a executorServiceC5463a2, ExecutorServiceC5463a executorServiceC5463a3, ExecutorServiceC5463a executorServiceC5463a4, InterfaceC5470k interfaceC5470k, C5473n.a aVar) {
            this.f16021a = executorServiceC5463a;
            this.f16022b = executorServiceC5463a2;
            this.f16023c = executorServiceC5463a3;
            this.f16024d = executorServiceC5463a4;
            this.f16025e = interfaceC5470k;
            this.f16026f = aVar;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.bumptech.glide.load.engine.i$c */
    public static class c implements DecodeJob.InterfaceC5438e {

        /* renamed from: a */
        public final InterfaceC38072a.a f16029a;

        /* renamed from: b */
        public volatile InterfaceC38072a f16030b;

        @VisibleForTesting
        /* renamed from: b */
        public synchronized void m17855b() {
            if (this.f16030b == null) {
                return;
            }
            this.f16030b.clear();
        }

        @Override // com.bumptech.glide.load.engine.DecodeJob.InterfaceC5438e
        /* renamed from: a */
        public InterfaceC38072a mo17672a() {
            if (this.f16030b == null) {
                synchronized (this) {
                    try {
                        if (this.f16030b == null) {
                            this.f16030b = this.f16029a.build();
                        }
                        if (this.f16030b == null) {
                            this.f16030b = new C38073b();
                        }
                    } finally {
                    }
                }
            }
            return this.f16030b;
        }

        public c(InterfaceC38072a.a aVar) {
            this.f16029a = aVar;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.bumptech.glide.load.engine.i$d */
    public class d {

        /* renamed from: a */
        public final C5469j<?> f16031a;

        /* renamed from: b */
        public final InterfaceC5577i f16032b;

        public d(InterfaceC5577i interfaceC5577i, C5469j<?> c5469j) {
            this.f16032b = interfaceC5577i;
            this.f16031a = c5469j;
        }

        /* renamed from: a */
        public void m17856a() {
            synchronized (C5468i.this) {
                this.f16031a.m17871r(this.f16032b);
            }
        }
    }

    public C5468i(InterfaceC38081j interfaceC38081j, InterfaceC38072a.a aVar, ExecutorServiceC5463a executorServiceC5463a, ExecutorServiceC5463a executorServiceC5463a2, ExecutorServiceC5463a executorServiceC5463a3, ExecutorServiceC5463a executorServiceC5463a4, boolean z11) {
        this(interfaceC38081j, aVar, executorServiceC5463a, executorServiceC5463a2, executorServiceC5463a3, executorServiceC5463a4, null, null, null, null, null, null, z11);
    }

    @Override // com.bumptech.glide.load.engine.InterfaceC5470k
    /* renamed from: a */
    public synchronized void mo17837a(C5469j<?> c5469j, InterfaceC37612b interfaceC37612b) {
        this.f16009a.m17889e(interfaceC37612b, c5469j);
    }

    @Override // com.bumptech.glide.load.engine.InterfaceC5470k
    /* renamed from: d */
    public synchronized void mo17840d(C5469j<?> c5469j, InterfaceC37612b interfaceC37612b, C5473n<?> c5473n) {
        if (c5473n != null) {
            try {
                if (c5473n.m17883d()) {
                    this.f16016h.m17679a(interfaceC37612b, c5473n);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        this.f16009a.m17889e(interfaceC37612b, c5469j);
    }

    /* renamed from: g */
    public <R> d m17843g(C5409e c5409e, Object obj, InterfaceC37612b interfaceC37612b, int i11, int i12, Class<?> cls, Class<R> cls2, Priority priority, AbstractC5467h abstractC5467h, Map<Class<?>, InterfaceC37618h<?>> map, boolean z11, boolean z12, C37615e c37615e, boolean z13, boolean z14, boolean z15, boolean z16, InterfaceC5577i interfaceC5577i, Executor executor) {
        long jM5062b = f16008k ? C3110h.m5062b() : 0L;
        C5471l c5471lM17879a = this.f16010b.m17879a(obj, interfaceC37612b, i11, i12, map, cls, cls2, c37615e);
        synchronized (this) {
            try {
                C5473n<?> c5473nM17846j = m17846j(c5471lM17879a, z13, jM5062b);
                if (c5473nM17846j == null) {
                    return m17849n(c5409e, obj, interfaceC37612b, i11, i12, cls, cls2, priority, abstractC5467h, map, z11, z12, c37615e, z13, z14, z15, z16, interfaceC5577i, executor, c5471lM17879a, jM5062b);
                }
                interfaceC5577i.mo18235c(c5473nM17846j, DataSource.MEMORY_CACHE, false);
                return null;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Nullable
    /* renamed from: j */
    public final C5473n<?> m17846j(C5471l c5471l, boolean z11, long j11) {
        if (!z11) {
            return null;
        }
        C5473n<?> c5473nM17844h = m17844h(c5471l);
        if (c5473nM17844h != null) {
            if (f16008k) {
                m17836k("Loaded resource from active resources", j11, c5471l);
            }
            return c5473nM17844h;
        }
        C5473n<?> c5473nM17845i = m17845i(c5471l);
        if (c5473nM17845i == null) {
            return null;
        }
        if (f16008k) {
            m17836k("Loaded resource from cache", j11, c5471l);
        }
        return c5473nM17845i;
    }

    /* renamed from: n */
    public final <R> d m17849n(C5409e c5409e, Object obj, InterfaceC37612b interfaceC37612b, int i11, int i12, Class<?> cls, Class<R> cls2, Priority priority, AbstractC5467h abstractC5467h, Map<Class<?>, InterfaceC37618h<?>> map, boolean z11, boolean z12, C37615e c37615e, boolean z13, boolean z14, boolean z15, boolean z16, InterfaceC5577i interfaceC5577i, Executor executor, C5471l c5471l, long j11) {
        C5469j<?> c5469jM17885a = this.f16009a.m17885a(c5471l, z16);
        if (c5469jM17885a != null) {
            c5469jM17885a.m17858a(interfaceC5577i, executor);
            if (f16008k) {
                m17836k("Added to existing load", j11, c5471l);
            }
            return new d(interfaceC5577i, c5469jM17885a);
        }
        C5469j<R> c5469jM17852a = this.f16012d.m17852a(c5471l, z13, z14, z15, z16);
        DecodeJob<R> decodeJobM17850a = this.f16015g.m17850a(c5409e, obj, c5471l, interfaceC37612b, i11, i12, cls, cls2, priority, abstractC5467h, map, z11, z12, z16, c37615e, c5469jM17852a);
        this.f16009a.m17888d(c5471l, c5469jM17852a);
        c5469jM17852a.m17858a(interfaceC5577i, executor);
        c5469jM17852a.m17872s(decodeJobM17850a);
        if (f16008k) {
            m17836k("Started new load", j11, c5471l);
        }
        return new d(interfaceC5577i, c5469jM17852a);
    }

    @VisibleForTesting
    public C5468i(InterfaceC38081j interfaceC38081j, InterfaceC38072a.a aVar, ExecutorServiceC5463a executorServiceC5463a, ExecutorServiceC5463a executorServiceC5463a2, ExecutorServiceC5463a executorServiceC5463a3, ExecutorServiceC5463a executorServiceC5463a4, C5475p c5475p, C5472m c5472m, C5441a c5441a, b bVar, a aVar2, C5485v c5485v, boolean z11) {
        this.f16011c = interfaceC38081j;
        c cVar = new c(aVar);
        this.f16014f = cVar;
        C5441a c5441a2 = c5441a == null ? new C5441a(z11) : c5441a;
        this.f16016h = c5441a2;
        c5441a2.m17685g(this);
        this.f16010b = c5472m == null ? new C5472m() : c5472m;
        this.f16009a = c5475p == null ? new C5475p() : c5475p;
        this.f16012d = bVar == null ? new b(executorServiceC5463a, executorServiceC5463a2, executorServiceC5463a3, executorServiceC5463a4, this, this) : bVar;
        this.f16015g = aVar2 == null ? new a(cVar) : aVar2;
        this.f16013e = c5485v == null ? new C5485v() : c5485v;
        interfaceC38081j.mo156790g(this);
    }

    /* renamed from: k */
    public static void m17836k(String str, long j11, InterfaceC37612b interfaceC37612b) {
        Log.v(f16006i, str + " in " + C3110h.m5061a(j11) + "ms, key: " + interfaceC37612b);
    }

    @Override // com.bumptech.glide.load.engine.C5473n.a
    /* renamed from: b */
    public void mo17838b(InterfaceC37612b interfaceC37612b, C5473n<?> c5473n) {
        this.f16016h.m17682d(interfaceC37612b);
        if (c5473n.m17883d()) {
            this.f16011c.mo156789f(interfaceC37612b, c5473n);
        } else {
            this.f16013e.m17915a(c5473n, false);
        }
    }

    @Override // p800o3.InterfaceC38081j.a
    /* renamed from: c */
    public void mo17839c(@NonNull InterfaceC5482s<?> interfaceC5482s) {
        this.f16013e.m17915a(interfaceC5482s, true);
    }

    /* renamed from: e */
    public void m17841e() {
        this.f16014f.mo17672a().clear();
    }

    /* renamed from: f */
    public final C5473n<?> m17842f(InterfaceC37612b interfaceC37612b) {
        InterfaceC5482s<?> interfaceC5482sMo156788d = this.f16011c.mo156788d(interfaceC37612b);
        if (interfaceC5482sMo156788d == null) {
            return null;
        }
        return interfaceC5482sMo156788d instanceof C5473n ? (C5473n) interfaceC5482sMo156788d : new C5473n<>(interfaceC5482sMo156788d, true, true, interfaceC37612b, this);
    }

    @Nullable
    /* renamed from: h */
    public final C5473n<?> m17844h(InterfaceC37612b interfaceC37612b) {
        C5473n<?> c5473nM17683e = this.f16016h.m17683e(interfaceC37612b);
        if (c5473nM17683e != null) {
            c5473nM17683e.m17881b();
        }
        return c5473nM17683e;
    }

    /* renamed from: l */
    public void m17847l(InterfaceC5482s<?> interfaceC5482s) {
        if (!(interfaceC5482s instanceof C5473n)) {
            throw new IllegalArgumentException("Cannot release anything but an EngineResource");
        }
        ((C5473n) interfaceC5482s).m17884e();
    }

    @VisibleForTesting
    /* renamed from: m */
    public void m17848m() {
        this.f16012d.m17853b();
        this.f16014f.m17855b();
        this.f16016h.m17686h();
    }

    /* renamed from: i */
    public final C5473n<?> m17845i(InterfaceC37612b interfaceC37612b) {
        C5473n<?> c5473nM17842f = m17842f(interfaceC37612b);
        if (c5473nM17842f != null) {
            c5473nM17842f.m17881b();
            this.f16016h.m17679a(interfaceC37612b, c5473nM17842f);
        }
        return c5473nM17842f;
    }
}
