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
import p232i0.C6002f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.airbnb.lottie.v0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3189v0<T> {

    /* renamed from: e */
    public static Executor f5591e = Executors.newCachedThreadPool();

    /* renamed from: a */
    public final Set<InterfaceC3167p0<T>> f5592a;

    /* renamed from: b */
    public final Set<InterfaceC3167p0<Throwable>> f5593b;

    /* renamed from: c */
    public final Handler f5594c;

    /* renamed from: d */
    @Nullable
    public volatile C3185t0<T> f5595d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.airbnb.lottie.v0$a */
    public class a extends FutureTask<C3185t0<T>> {
        public a(Callable<C3185t0<T>> callable) {
            super(callable);
        }

        @Override // java.util.concurrent.FutureTask
        public void done() {
            if (!isCancelled()) {
                try {
                    C3189v0.this.m6297j(get());
                } catch (InterruptedException | ExecutionException e10) {
                    C3189v0.this.m6297j(new C3185t0(e10));
                }
            }
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public C3189v0(Callable<C3185t0<T>> callable) {
        this(callable, false);
    }

    /* renamed from: c */
    public synchronized C3189v0<T> m6290c(InterfaceC3167p0<Throwable> interfaceC3167p0) {
        try {
            C3185t0<T> c3185t0 = this.f5595d;
            if (c3185t0 != null && c3185t0.m6286a() != null) {
                interfaceC3167p0.onResult(c3185t0.m6286a());
            }
            this.f5593b.add(interfaceC3167p0);
        } catch (Throwable th) {
            throw th;
        }
        return this;
    }

    /* renamed from: d */
    public synchronized C3189v0<T> m6291d(InterfaceC3167p0<T> interfaceC3167p0) {
        try {
            C3185t0<T> c3185t0 = this.f5595d;
            if (c3185t0 != null && c3185t0.m6287b() != null) {
                interfaceC3167p0.onResult(c3185t0.m6287b());
            }
            this.f5592a.add(interfaceC3167p0);
        } catch (Throwable th) {
            throw th;
        }
        return this;
    }

    /* renamed from: e */
    public final synchronized void m6292e(Throwable th) {
        ArrayList arrayList = new ArrayList(this.f5593b);
        if (arrayList.isEmpty()) {
            C6002f.m20200f("Lottie encountered an error but no failure listener was added:", th);
            return;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((InterfaceC3167p0) it.next()).onResult(th);
        }
    }

    /* renamed from: g */
    public final synchronized void m6294g(T t9) {
        Iterator it = new ArrayList(this.f5592a).iterator();
        while (it.hasNext()) {
            ((InterfaceC3167p0) it.next()).onResult(t9);
        }
    }

    /* renamed from: h */
    public synchronized C3189v0<T> m6295h(InterfaceC3167p0<Throwable> interfaceC3167p0) {
        this.f5593b.remove(interfaceC3167p0);
        return this;
    }

    /* renamed from: i */
    public synchronized C3189v0<T> m6296i(InterfaceC3167p0<T> interfaceC3167p0) {
        this.f5592a.remove(interfaceC3167p0);
        return this;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public C3189v0(Callable<C3185t0<T>> callable, boolean z9) {
        this.f5592a = new LinkedHashSet(1);
        this.f5593b = new LinkedHashSet(1);
        this.f5594c = new Handler(Looper.getMainLooper());
        this.f5595d = null;
        if (!z9) {
            f5591e.execute(new a(callable));
            return;
        }
        try {
            m6297j(callable.call());
        } catch (Throwable th) {
            m6297j(new C3185t0<>(th));
        }
    }

    /* renamed from: a */
    public static /* synthetic */ void m6288a(C3189v0 c3189v0) {
        C3185t0<T> c3185t0 = c3189v0.f5595d;
        if (c3185t0 == null) {
            return;
        }
        if (c3185t0.m6287b() != null) {
            c3189v0.m6294g(c3185t0.m6287b());
        } else {
            c3189v0.m6292e(c3185t0.m6286a());
        }
    }

    /* renamed from: f */
    public final void m6293f() {
        this.f5594c.post(new Runnable() { // from class: com.airbnb.lottie.u0
            @Override // java.lang.Runnable
            public final void run() {
                C3189v0.m6288a(this.f5588a);
            }
        });
    }

    /* renamed from: j */
    public final void m6297j(@Nullable C3185t0<T> c3185t0) {
        if (this.f5595d != null) {
            throw new IllegalStateException("A task may only be set once.");
        }
        this.f5595d = c3185t0;
        m6293f();
    }
}
