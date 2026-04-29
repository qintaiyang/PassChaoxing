package com.bumptech.glide.request;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.Log;
import androidx.annotation.DrawableRes;
import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.C5404d;
import com.bumptech.glide.C5409e;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.AbstractC5467h;
import com.bumptech.glide.load.engine.C5468i;
import com.bumptech.glide.load.engine.GlideException;
import com.bumptech.glide.load.engine.InterfaceC5482s;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import p005a4.InterfaceC0071g;
import p058c4.C3110h;
import p058c4.C3116n;
import p1144z3.InterfaceC41862o;
import p1144z3.InterfaceC41863p;
import p504d4.AbstractC32388c;
import p504d4.C32387b;
import p758m3.C37615e;
import p758m3.InterfaceC37612b;
import p758m3.InterfaceC37618h;
import p955t3.C40150h;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class SingleRequest<R> implements InterfaceC5573e, InterfaceC41862o, InterfaceC5577i {

    /* renamed from: F */
    public static final String f16433F = "Glide";

    /* renamed from: A */
    @GuardedBy("requestLock")
    public int f16435A;

    /* renamed from: B */
    @GuardedBy("requestLock")
    public int f16436B;

    /* renamed from: C */
    @GuardedBy("requestLock")
    public boolean f16437C;

    /* renamed from: D */
    @Nullable
    public RuntimeException f16438D;

    /* renamed from: a */
    public int f16439a;

    /* renamed from: b */
    @Nullable
    public final String f16440b;

    /* renamed from: c */
    public final AbstractC32388c f16441c;

    /* renamed from: d */
    public final Object f16442d;

    /* renamed from: e */
    @Nullable
    public final InterfaceC5575g<R> f16443e;

    /* renamed from: f */
    public final RequestCoordinator f16444f;

    /* renamed from: g */
    public final Context f16445g;

    /* renamed from: h */
    public final C5409e f16446h;

    /* renamed from: i */
    @Nullable
    public final Object f16447i;

    /* renamed from: j */
    public final Class<R> f16448j;

    /* renamed from: k */
    public final AbstractC5569a<?> f16449k;

    /* renamed from: l */
    public final int f16450l;

    /* renamed from: m */
    public final int f16451m;

    /* renamed from: n */
    public final Priority f16452n;

    /* renamed from: o */
    public final InterfaceC41863p<R> f16453o;

    /* renamed from: p */
    @Nullable
    public final List<InterfaceC5575g<R>> f16454p;

    /* renamed from: q */
    public final InterfaceC0071g<? super R> f16455q;

    /* renamed from: r */
    public final Executor f16456r;

    /* renamed from: s */
    @GuardedBy("requestLock")
    public InterfaceC5482s<R> f16457s;

    /* renamed from: t */
    @GuardedBy("requestLock")
    public C5468i.d f16458t;

    /* renamed from: u */
    @GuardedBy("requestLock")
    public long f16459u;

    /* renamed from: v */
    public volatile C5468i f16460v;

    /* renamed from: w */
    @GuardedBy("requestLock")
    public Status f16461w;

    /* renamed from: x */
    @Nullable
    @GuardedBy("requestLock")
    public Drawable f16462x;

    /* renamed from: y */
    @Nullable
    @GuardedBy("requestLock")
    public Drawable f16463y;

    /* renamed from: z */
    @Nullable
    @GuardedBy("requestLock")
    public Drawable f16464z;

    /* renamed from: E */
    public static final String f16432E = "GlideRequest";

    /* renamed from: G */
    public static final boolean f16434G = Log.isLoggable(f16432E, 2);

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum Status {
        PENDING,
        RUNNING,
        WAITING_FOR_SIZE,
        COMPLETE,
        FAILED,
        CLEARED
    }

    @Override // com.bumptech.glide.request.InterfaceC5577i
    /* renamed from: b */
    public void mo18234b(GlideException glideException) {
        m18254y(glideException, 5);
    }

    /* renamed from: u */
    public static int m18231u(int i11, float f11) {
        return i11 == Integer.MIN_VALUE ? i11 : Math.round(f11 * i11);
    }

    /* renamed from: x */
    public static <R> SingleRequest<R> m18232x(Context context, C5409e c5409e, Object obj, Object obj2, Class<R> cls, AbstractC5569a<?> abstractC5569a, int i11, int i12, Priority priority, InterfaceC41863p<R> interfaceC41863p, InterfaceC5575g<R> interfaceC5575g, @Nullable List<InterfaceC5575g<R>> list, RequestCoordinator requestCoordinator, C5468i c5468i, InterfaceC0071g<? super R> interfaceC0071g, Executor executor) {
        return new SingleRequest<>(context, c5409e, obj, obj2, cls, abstractC5569a, i11, i12, priority, interfaceC41863p, interfaceC5575g, list, requestCoordinator, c5468i, interfaceC0071g, executor);
    }

    @Override // com.bumptech.glide.request.InterfaceC5573e
    /* renamed from: a */
    public boolean mo18225a() {
        boolean z11;
        synchronized (this.f16442d) {
            z11 = this.f16461w == Status.COMPLETE;
        }
        return z11;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bumptech.glide.request.InterfaceC5577i
    /* renamed from: c */
    public void mo18235c(InterfaceC5482s<?> interfaceC5482s, DataSource dataSource, boolean z11) {
        this.f16441c.mo131959c();
        InterfaceC5482s<?> interfaceC5482s2 = null;
        try {
            synchronized (this.f16442d) {
                try {
                    this.f16458t = null;
                    if (interfaceC5482s == null) {
                        mo18234b(new GlideException("Expected to receive a Resource<R> with an object of " + this.f16448j + " inside, but instead got null."));
                        return;
                    }
                    Object obj = interfaceC5482s.get();
                    try {
                        if (obj == null || !this.f16448j.isAssignableFrom(obj.getClass())) {
                            this.f16457s = null;
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append("Expected to receive an object of ");
                            sb2.append(this.f16448j);
                            sb2.append(" but instead got ");
                            sb2.append(obj != null ? obj.getClass() : "");
                            sb2.append("{");
                            sb2.append(obj);
                            sb2.append("} inside Resource{");
                            sb2.append(interfaceC5482s);
                            sb2.append("}.");
                            sb2.append(obj != null ? "" : " To indicate failure return a null Resource object, rather than a Resource object containing null data.");
                            mo18234b(new GlideException(sb2.toString()));
                        } else if (m18243l()) {
                            m18255z(interfaceC5482s, obj, dataSource, z11);
                            return;
                        } else {
                            this.f16457s = null;
                            this.f16461w = Status.COMPLETE;
                            C32387b.m131955g(f16432E, this.f16439a);
                        }
                        this.f16460v.m17847l(interfaceC5482s);
                    } catch (Throwable th2) {
                        interfaceC5482s2 = interfaceC5482s;
                        th = th2;
                        throw th;
                    }
                } catch (Throwable th3) {
                    th = th3;
                }
            }
        } catch (Throwable th4) {
            if (interfaceC5482s2 != null) {
                this.f16460v.m17847l(interfaceC5482s2);
            }
            throw th4;
        }
    }

    @Override // com.bumptech.glide.request.InterfaceC5573e
    public void clear() {
        synchronized (this.f16442d) {
            try {
                m18240i();
                this.f16441c.mo131959c();
                Status status = this.f16461w;
                Status status2 = Status.CLEARED;
                if (status == status2) {
                    return;
                }
                m18244m();
                InterfaceC5482s<R> interfaceC5482s = this.f16457s;
                if (interfaceC5482s != null) {
                    this.f16457s = null;
                } else {
                    interfaceC5482s = null;
                }
                if (m18241j()) {
                    this.f16453o.mo17499f(m18248q());
                }
                C32387b.m131955g(f16432E, this.f16439a);
                this.f16461w = status2;
                if (interfaceC5482s != null) {
                    this.f16460v.m17847l(interfaceC5482s);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p1144z3.InterfaceC41862o
    /* renamed from: d */
    public void mo5111d(int i11, int i12) throws Throwable {
        Object obj;
        InterfaceC37612b interfaceC37612bM18293S;
        int i13;
        int i14;
        Class<?> clsM18291R;
        Class<R> cls;
        Priority priority;
        AbstractC5467h abstractC5467hM18267F;
        Map<Class<?>, InterfaceC37618h<?>> mapM18297V;
        boolean zM18312i0;
        boolean zM18305d0;
        C37615e c37615eM18279L;
        boolean zM18303b0;
        boolean zM18299X;
        boolean zM18298W;
        boolean zM18277K;
        Executor executor;
        SingleRequest<R> singleRequest = this;
        singleRequest.f16441c.mo131959c();
        Object obj2 = singleRequest.f16442d;
        synchronized (obj2) {
            try {
                try {
                    boolean z11 = f16434G;
                    if (z11) {
                        singleRequest.m18251t("Got onSizeReady in " + C3110h.m5061a(singleRequest.f16459u));
                    }
                    if (singleRequest.f16461w == Status.WAITING_FOR_SIZE) {
                        Status status = Status.RUNNING;
                        singleRequest.f16461w = status;
                        float fM18295T = singleRequest.f16449k.m18295T();
                        singleRequest.f16435A = m18231u(i11, fM18295T);
                        singleRequest.f16436B = m18231u(i12, fM18295T);
                        if (z11) {
                            singleRequest.m18251t("finished setup for calling load in " + C3110h.m5061a(singleRequest.f16459u));
                        }
                        try {
                            C5468i c5468i = singleRequest.f16460v;
                            C5409e c5409e = singleRequest.f16446h;
                            try {
                                obj = singleRequest.f16447i;
                                interfaceC37612bM18293S = singleRequest.f16449k.m18293S();
                                try {
                                    i13 = singleRequest.f16435A;
                                    i14 = singleRequest.f16436B;
                                    clsM18291R = singleRequest.f16449k.m18291R();
                                    cls = singleRequest.f16448j;
                                    try {
                                        priority = singleRequest.f16452n;
                                        abstractC5467hM18267F = singleRequest.f16449k.m18267F();
                                        mapM18297V = singleRequest.f16449k.m18297V();
                                        zM18312i0 = singleRequest.f16449k.m18312i0();
                                        zM18305d0 = singleRequest.f16449k.m18305d0();
                                        c37615eM18279L = singleRequest.f16449k.m18279L();
                                        zM18303b0 = singleRequest.f16449k.m18303b0();
                                        zM18299X = singleRequest.f16449k.m18299X();
                                        zM18298W = singleRequest.f16449k.m18298W();
                                        zM18277K = singleRequest.f16449k.m18277K();
                                        executor = singleRequest.f16456r;
                                        singleRequest = obj2;
                                    } catch (Throwable th2) {
                                        th = th2;
                                        singleRequest = obj2;
                                    }
                                } catch (Throwable th3) {
                                    th = th3;
                                    singleRequest = obj2;
                                }
                            } catch (Throwable th4) {
                                th = th4;
                                singleRequest = obj2;
                            }
                            try {
                                singleRequest.f16458t = c5468i.m17843g(c5409e, obj, interfaceC37612bM18293S, i13, i14, clsM18291R, cls, priority, abstractC5467hM18267F, mapM18297V, zM18312i0, zM18305d0, c37615eM18279L, zM18303b0, zM18299X, zM18298W, zM18277K, singleRequest, executor);
                                if (singleRequest.f16461w != status) {
                                    singleRequest.f16458t = null;
                                }
                                if (z11) {
                                    singleRequest.m18251t("finished onSizeReady in " + C3110h.m5061a(singleRequest.f16459u));
                                }
                            } catch (Throwable th5) {
                                th = th5;
                                throw th;
                            }
                        } catch (Throwable th6) {
                            th = th6;
                            singleRequest = obj2;
                        }
                    }
                } catch (Throwable th7) {
                    th = th7;
                    singleRequest = obj2;
                }
            } catch (Throwable th8) {
                th = th8;
            }
        }
    }

    @Override // com.bumptech.glide.request.InterfaceC5573e
    /* renamed from: e */
    public boolean mo18236e() {
        boolean z11;
        synchronized (this.f16442d) {
            z11 = this.f16461w == Status.CLEARED;
        }
        return z11;
    }

    @Override // com.bumptech.glide.request.InterfaceC5573e
    /* renamed from: f */
    public boolean mo18237f(InterfaceC5573e interfaceC5573e) {
        int i11;
        int i12;
        Object obj;
        Class<R> cls;
        AbstractC5569a<?> abstractC5569a;
        Priority priority;
        int size;
        int i13;
        int i14;
        Object obj2;
        Class<R> cls2;
        AbstractC5569a<?> abstractC5569a2;
        Priority priority2;
        int size2;
        if (!(interfaceC5573e instanceof SingleRequest)) {
            return false;
        }
        synchronized (this.f16442d) {
            try {
                i11 = this.f16450l;
                i12 = this.f16451m;
                obj = this.f16447i;
                cls = this.f16448j;
                abstractC5569a = this.f16449k;
                priority = this.f16452n;
                List<InterfaceC5575g<R>> list = this.f16454p;
                size = list != null ? list.size() : 0;
            } finally {
            }
        }
        SingleRequest singleRequest = (SingleRequest) interfaceC5573e;
        synchronized (singleRequest.f16442d) {
            try {
                i13 = singleRequest.f16450l;
                i14 = singleRequest.f16451m;
                obj2 = singleRequest.f16447i;
                cls2 = singleRequest.f16448j;
                abstractC5569a2 = singleRequest.f16449k;
                priority2 = singleRequest.f16452n;
                List<InterfaceC5575g<R>> list2 = singleRequest.f16454p;
                size2 = list2 != null ? list2.size() : 0;
            } finally {
            }
        }
        return i11 == i13 && i12 == i14 && C3116n.m5086c(obj, obj2) && cls.equals(cls2) && abstractC5569a.equals(abstractC5569a2) && priority == priority2 && size == size2;
    }

    @Override // com.bumptech.glide.request.InterfaceC5577i
    /* renamed from: g */
    public Object mo18238g() {
        this.f16441c.mo131959c();
        return this.f16442d;
    }

    @Override // com.bumptech.glide.request.InterfaceC5573e
    /* renamed from: h */
    public void mo18239h() {
        synchronized (this.f16442d) {
            try {
                m18240i();
                this.f16441c.mo131959c();
                this.f16459u = C3110h.m5062b();
                Object obj = this.f16447i;
                if (obj == null) {
                    if (C3116n.m5106w(this.f16450l, this.f16451m)) {
                        this.f16435A = this.f16450l;
                        this.f16436B = this.f16451m;
                    }
                    m18254y(new GlideException("Received null model"), m18247p() == null ? 5 : 3);
                    return;
                }
                Status status = this.f16461w;
                Status status2 = Status.RUNNING;
                if (status == status2) {
                    throw new IllegalArgumentException("Cannot restart a running request");
                }
                if (status == Status.COMPLETE) {
                    mo18235c(this.f16457s, DataSource.MEMORY_CACHE, false);
                    return;
                }
                m18245n(obj);
                this.f16439a = C32387b.m131950b(f16432E);
                Status status3 = Status.WAITING_FOR_SIZE;
                this.f16461w = status3;
                if (C3116n.m5106w(this.f16450l, this.f16451m)) {
                    mo5111d(this.f16450l, this.f16451m);
                } else {
                    this.f16453o.mo17500g(this);
                }
                Status status4 = this.f16461w;
                if ((status4 == status2 || status4 == status3) && m18242k()) {
                    this.f16453o.mo17502i(m18248q());
                }
                if (f16434G) {
                    m18251t("finished run method in " + C3110h.m5061a(this.f16459u));
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @GuardedBy("requestLock")
    /* renamed from: i */
    public final void m18240i() {
        if (this.f16437C) {
            throw new IllegalStateException("You can't start or clear loads in RequestListener or Target callbacks. If you're trying to start a fallback request when a load fails, use RequestBuilder#error(RequestBuilder). Otherwise consider posting your into() or clear() calls to the main thread using a Handler instead.");
        }
    }

    @Override // com.bumptech.glide.request.InterfaceC5573e
    public boolean isComplete() {
        boolean z11;
        synchronized (this.f16442d) {
            z11 = this.f16461w == Status.COMPLETE;
        }
        return z11;
    }

    @Override // com.bumptech.glide.request.InterfaceC5573e
    public boolean isRunning() {
        boolean z11;
        synchronized (this.f16442d) {
            try {
                Status status = this.f16461w;
                z11 = status == Status.RUNNING || status == Status.WAITING_FOR_SIZE;
            } finally {
            }
        }
        return z11;
    }

    @GuardedBy("requestLock")
    /* renamed from: j */
    public final boolean m18241j() {
        RequestCoordinator requestCoordinator = this.f16444f;
        return requestCoordinator == null || requestCoordinator.mo18230i(this);
    }

    @GuardedBy("requestLock")
    /* renamed from: k */
    public final boolean m18242k() {
        RequestCoordinator requestCoordinator = this.f16444f;
        return requestCoordinator == null || requestCoordinator.mo18227c(this);
    }

    @GuardedBy("requestLock")
    /* renamed from: l */
    public final boolean m18243l() {
        RequestCoordinator requestCoordinator = this.f16444f;
        return requestCoordinator == null || requestCoordinator.mo18228d(this);
    }

    /* renamed from: n */
    public final void m18245n(Object obj) {
        List<InterfaceC5575g<R>> list = this.f16454p;
        if (list == null) {
            return;
        }
        for (InterfaceC5575g<R> interfaceC5575g : list) {
            if (interfaceC5575g instanceof AbstractC5571c) {
                ((AbstractC5571c) interfaceC5575g).m18346b(obj);
            }
        }
    }

    @GuardedBy("requestLock")
    /* renamed from: o */
    public final Drawable m18246o() {
        if (this.f16462x == null) {
            Drawable drawableM18271H = this.f16449k.m18271H();
            this.f16462x = drawableM18271H;
            if (drawableM18271H == null && this.f16449k.m18269G() > 0) {
                this.f16462x = m18250s(this.f16449k.m18269G());
            }
        }
        return this.f16462x;
    }

    @GuardedBy("requestLock")
    /* renamed from: p */
    public final Drawable m18247p() {
        if (this.f16464z == null) {
            Drawable drawableM18273I = this.f16449k.m18273I();
            this.f16464z = drawableM18273I;
            if (drawableM18273I == null && this.f16449k.m18275J() > 0) {
                this.f16464z = m18250s(this.f16449k.m18275J());
            }
        }
        return this.f16464z;
    }

    @Override // com.bumptech.glide.request.InterfaceC5573e
    public void pause() {
        synchronized (this.f16442d) {
            try {
                if (isRunning()) {
                    clear();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @GuardedBy("requestLock")
    /* renamed from: q */
    public final Drawable m18248q() {
        if (this.f16463y == null) {
            Drawable drawableM18285O = this.f16449k.m18285O();
            this.f16463y = drawableM18285O;
            if (drawableM18285O == null && this.f16449k.m18287P() > 0) {
                this.f16463y = m18250s(this.f16449k.m18287P());
            }
        }
        return this.f16463y;
    }

    @GuardedBy("requestLock")
    /* renamed from: r */
    public final boolean m18249r() {
        RequestCoordinator requestCoordinator = this.f16444f;
        return requestCoordinator == null || !requestCoordinator.getRoot().mo18225a();
    }

    @GuardedBy("requestLock")
    /* renamed from: s */
    public final Drawable m18250s(@DrawableRes int i11) {
        return C40150h.m163143a(this.f16446h, i11, this.f16449k.m18296U() != null ? this.f16449k.m18296U() : this.f16445g.getTheme());
    }

    /* renamed from: t */
    public final void m18251t(String str) {
        Log.v(f16432E, str + " this: " + this.f16440b);
    }

    public String toString() {
        Object obj;
        Class<R> cls;
        synchronized (this.f16442d) {
            obj = this.f16447i;
            cls = this.f16448j;
        }
        return super.toString() + "[model=" + obj + ", transcodeClass=" + cls + "]";
    }

    @GuardedBy("requestLock")
    /* renamed from: v */
    public final void m18252v() {
        RequestCoordinator requestCoordinator = this.f16444f;
        if (requestCoordinator != null) {
            requestCoordinator.mo18229g(this);
        }
    }

    @GuardedBy("requestLock")
    /* renamed from: w */
    public final void m18253w() {
        RequestCoordinator requestCoordinator = this.f16444f;
        if (requestCoordinator != null) {
            requestCoordinator.mo18226b(this);
        }
    }

    /* renamed from: y */
    public final void m18254y(GlideException glideException, int i11) {
        boolean zMo18349c;
        this.f16441c.mo131959c();
        synchronized (this.f16442d) {
            try {
                glideException.setOrigin(this.f16438D);
                int iM17483h = this.f16446h.m17483h();
                if (iM17483h <= i11) {
                    Log.w("Glide", "Load failed for [" + this.f16447i + "] with dimensions [" + this.f16435A + "x" + this.f16436B + "]", glideException);
                    if (iM17483h <= 4) {
                        glideException.logRootCauses("Glide");
                    }
                }
                this.f16458t = null;
                this.f16461w = Status.FAILED;
                m18252v();
                boolean z11 = true;
                this.f16437C = true;
                try {
                    List<InterfaceC5575g<R>> list = this.f16454p;
                    if (list != null) {
                        Iterator<InterfaceC5575g<R>> it = list.iterator();
                        zMo18349c = false;
                        while (it.hasNext()) {
                            zMo18349c |= it.next().mo18349c(glideException, this.f16447i, this.f16453o, m18249r());
                        }
                    } else {
                        zMo18349c = false;
                    }
                    InterfaceC5575g<R> interfaceC5575g = this.f16443e;
                    if (interfaceC5575g == null || !interfaceC5575g.mo18349c(glideException, this.f16447i, this.f16453o, m18249r())) {
                        z11 = false;
                    }
                    if (!(zMo18349c | z11)) {
                        m18233A();
                    }
                    this.f16437C = false;
                    C32387b.m131955g(f16432E, this.f16439a);
                } catch (Throwable th2) {
                    this.f16437C = false;
                    throw th2;
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    public SingleRequest(Context context, C5409e c5409e, @NonNull Object obj, @Nullable Object obj2, Class<R> cls, AbstractC5569a<?> abstractC5569a, int i11, int i12, Priority priority, InterfaceC41863p<R> interfaceC41863p, @Nullable InterfaceC5575g<R> interfaceC5575g, @Nullable List<InterfaceC5575g<R>> list, RequestCoordinator requestCoordinator, C5468i c5468i, InterfaceC0071g<? super R> interfaceC0071g, Executor executor) {
        String strValueOf;
        if (f16434G) {
            strValueOf = String.valueOf(super.hashCode());
        } else {
            strValueOf = null;
        }
        this.f16440b = strValueOf;
        this.f16441c = AbstractC32388c.m131957a();
        this.f16442d = obj;
        this.f16445g = context;
        this.f16446h = c5409e;
        this.f16447i = obj2;
        this.f16448j = cls;
        this.f16449k = abstractC5569a;
        this.f16450l = i11;
        this.f16451m = i12;
        this.f16452n = priority;
        this.f16453o = interfaceC41863p;
        this.f16443e = interfaceC5575g;
        this.f16454p = list;
        this.f16444f = requestCoordinator;
        this.f16460v = c5468i;
        this.f16455q = interfaceC0071g;
        this.f16456r = executor;
        this.f16461w = Status.PENDING;
        if (this.f16438D == null && c5409e.m17482g().m17486b(C5404d.e.class)) {
            this.f16438D = new RuntimeException("Glide request origin trace");
        }
    }

    @GuardedBy("requestLock")
    /* renamed from: A */
    public final void m18233A() {
        Drawable drawableM18248q;
        if (!m18242k()) {
            return;
        }
        if (this.f16447i == null) {
            drawableM18248q = m18247p();
        } else {
            drawableM18248q = null;
        }
        if (drawableM18248q == null) {
            drawableM18248q = m18246o();
        }
        if (drawableM18248q == null) {
            drawableM18248q = m18248q();
        }
        this.f16453o.mo5114o(drawableM18248q);
    }

    @GuardedBy("requestLock")
    /* renamed from: m */
    public final void m18244m() {
        m18240i();
        this.f16441c.mo131959c();
        this.f16453o.mo17501h(this);
        C5468i.d dVar = this.f16458t;
        if (dVar != null) {
            dVar.m17856a();
            this.f16458t = null;
        }
    }

    @GuardedBy("requestLock")
    /* renamed from: z */
    public final void m18255z(InterfaceC5482s<R> interfaceC5482s, R r11, DataSource dataSource, boolean z11) {
        boolean zMo18348a;
        boolean zM18249r = m18249r();
        this.f16461w = Status.COMPLETE;
        this.f16457s = interfaceC5482s;
        if (this.f16446h.m17483h() <= 3) {
            Log.d("Glide", "Finished loading " + r11.getClass().getSimpleName() + " from " + dataSource + " for " + this.f16447i + " with size [" + this.f16435A + "x" + this.f16436B + "] in " + C3110h.m5061a(this.f16459u) + " ms");
        }
        m18253w();
        boolean z12 = true;
        this.f16437C = true;
        try {
            List<InterfaceC5575g<R>> list = this.f16454p;
            if (list != null) {
                Iterator<InterfaceC5575g<R>> it = list.iterator();
                zMo18348a = false;
                while (it.hasNext()) {
                    R r12 = r11;
                    DataSource dataSource2 = dataSource;
                    zMo18348a |= it.next().mo18348a(r12, this.f16447i, this.f16453o, dataSource2, zM18249r);
                    r11 = r12;
                    dataSource = dataSource2;
                }
            } else {
                zMo18348a = false;
            }
            R r13 = r11;
            DataSource dataSource3 = dataSource;
            InterfaceC5575g<R> interfaceC5575g = this.f16443e;
            if (interfaceC5575g == null || !interfaceC5575g.mo18348a(r13, this.f16447i, this.f16453o, dataSource3, zM18249r)) {
                z12 = false;
            }
            if (!(z12 | zMo18348a)) {
                this.f16453o.mo5112b(r13, this.f16455q.mo255a(dataSource3, zM18249r));
            }
            this.f16437C = false;
            C32387b.m131955g(f16432E, this.f16439a);
        } catch (Throwable th2) {
            this.f16437C = false;
            throw th2;
        }
    }
}
