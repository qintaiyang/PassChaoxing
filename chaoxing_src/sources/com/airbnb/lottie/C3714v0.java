package com.airbnb.lottie;

import android.os.Handler;
import android.os.Looper;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.FutureTask;
import p641i0.C33735f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.airbnb.lottie.v0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3714v0<T> {

    /* renamed from: e */
    public static Executor f7318e = Executors.newCachedThreadPool();

    /* renamed from: a */
    public final Set<InterfaceC3692p0<T>> f7319a;

    /* renamed from: b */
    public final Set<InterfaceC3692p0<Throwable>> f7320b;

    /* renamed from: c */
    public final Handler f7321c;

    /* renamed from: d */
    @Nullable
    public volatile C3710t0<T> f7322d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.airbnb.lottie.v0$a */
    public class a extends FutureTask<C3710t0<T>> {
        public a(Callable<C3710t0<T>> callable) {
            super(callable);
        }

        @Override // java.util.concurrent.FutureTask
        public void done() {
            if (!isCancelled()) {
                try {
                    C3714v0.this.m9585j(get());
                } catch (InterruptedException | ExecutionException e11) {
                    C3714v0.this.m9585j(new C3710t0(e11));
                }
            }
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public C3714v0(Callable<C3710t0<T>> callable) {
        this(callable, false);
    }

    /* renamed from: c */
    public synchronized C3714v0<T> m9578c(InterfaceC3692p0<Throwable> interfaceC3692p0) {
        try {
            C3710t0<T> c3710t0 = this.f7322d;
            if (c3710t0 != null && c3710t0.m9574a() != null) {
                interfaceC3692p0.onResult(c3710t0.m9574a());
            }
            this.f7320b.add(interfaceC3692p0);
        } catch (Throwable th2) {
            throw th2;
        }
        return this;
    }

    /* renamed from: d */
    public synchronized C3714v0<T> m9579d(InterfaceC3692p0<T> interfaceC3692p0) {
        try {
            C3710t0<T> c3710t0 = this.f7322d;
            if (c3710t0 != null && c3710t0.m9575b() != null) {
                interfaceC3692p0.onResult(c3710t0.m9575b());
            }
            this.f7319a.add(interfaceC3692p0);
        } catch (Throwable th2) {
            throw th2;
        }
        return this;
    }

    /* renamed from: e */
    public final synchronized void m9580e(Throwable th2) {
        ArrayList arrayList = new ArrayList(this.f7320b);
        if (arrayList.isEmpty()) {
            C33735f.m136629f("Lottie encountered an error but no failure listener was added:", th2);
            return;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((InterfaceC3692p0) it.next()).onResult(th2);
        }
    }

    /* renamed from: g */
    public final synchronized void m9582g(T t11) {
        Iterator it = new ArrayList(this.f7319a).iterator();
        while (it.hasNext()) {
            ((InterfaceC3692p0) it.next()).onResult(t11);
        }
    }

    /* renamed from: h */
    public synchronized C3714v0<T> m9583h(InterfaceC3692p0<Throwable> interfaceC3692p0) {
        this.f7320b.remove(interfaceC3692p0);
        return this;
    }

    /* renamed from: i */
    public synchronized C3714v0<T> m9584i(InterfaceC3692p0<T> interfaceC3692p0) {
        this.f7319a.remove(interfaceC3692p0);
        return this;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public C3714v0(Callable<C3710t0<T>> callable, boolean z11) {
        this.f7319a = new LinkedHashSet(1);
        this.f7320b = new LinkedHashSet(1);
        this.f7321c = new Handler(Looper.getMainLooper());
        this.f7322d = null;
        if (!z11) {
            f7318e.execute(new a(callable));
            return;
        }
        try {
            m9585j(callable.call());
        } catch (Throwable th2) {
            m9585j(new C3710t0<>(th2));
        }
    }

    /* renamed from: a */
    public static /* synthetic */ void m9576a(C3714v0 c3714v0) {
        C3710t0<T> c3710t0 = c3714v0.f7322d;
        if (c3710t0 == null) {
            return;
        }
        if (c3710t0.m9575b() != null) {
            c3714v0.m9582g(c3710t0.m9575b());
        } else {
            c3714v0.m9580e(c3710t0.m9574a());
        }
    }

    /* renamed from: f */
    public final void m9581f() {
        this.f7321c.post(new Runnable() { // from class: com.airbnb.lottie.u0
            @Override // java.lang.Runnable
            public final void run() {
                C3714v0.m9576a(this.f7315a);
            }
        });
    }

    /* renamed from: j */
    public final void m9585j(@Nullable C3710t0<T> c3710t0) {
        if (this.f7322d != null) {
            throw new IllegalStateException("A task may only be set once.");
        }
        this.f7322d = c3710t0;
        m9581f();
    }
}
