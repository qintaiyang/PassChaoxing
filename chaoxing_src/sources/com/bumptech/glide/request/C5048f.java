package com.bumptech.glide.request;

import android.graphics.drawable.Drawable;
import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.GlideException;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import p028c4.C2671n;
import p411z3.InterfaceC7901o;
import p411z3.InterfaceC7902p;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.bumptech.glide.request.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5048f<R> implements InterfaceFutureC5046d<R>, InterfaceC5049g<R> {

    /* renamed from: k */
    public static final a f14791k = new a();

    /* renamed from: a */
    public final int f14792a;

    /* renamed from: b */
    public final int f14793b;

    /* renamed from: c */
    public final boolean f14794c;

    /* renamed from: d */
    public final a f14795d;

    /* renamed from: e */
    @Nullable
    @GuardedBy("this")
    public R f14796e;

    /* renamed from: f */
    @Nullable
    @GuardedBy("this")
    public InterfaceC5047e f14797f;

    /* renamed from: g */
    @GuardedBy("this")
    public boolean f14798g;

    /* renamed from: h */
    @GuardedBy("this")
    public boolean f14799h;

    /* renamed from: i */
    @GuardedBy("this")
    public boolean f14800i;

    /* renamed from: j */
    @Nullable
    @GuardedBy("this")
    public GlideException f14801j;

    public C5048f(int i9, int i10) {
        this(i9, i10, true, f14791k);
    }

    @Override // com.bumptech.glide.request.InterfaceC5049g
    /* renamed from: a */
    public synchronized boolean mo15078a(R r9, Object obj, InterfaceC7902p<R> interfaceC7902p, DataSource dataSource, boolean z9) {
        this.f14799h = true;
        this.f14796e = r9;
        this.f14795d.m15081a(this);
        return false;
    }

    @Override // p411z3.InterfaceC7902p
    /* renamed from: b */
    public synchronized void mo2181b(@NonNull R r9, @Nullable a4.f<? super R> fVar) {
    }

    @Override // com.bumptech.glide.request.InterfaceC5049g
    /* renamed from: c */
    public synchronized boolean mo15079c(@Nullable GlideException glideException, Object obj, InterfaceC7902p<R> interfaceC7902p, boolean z9) {
        this.f14800i = true;
        this.f14801j = glideException;
        this.f14795d.m15081a(this);
        return false;
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z9) {
        synchronized (this) {
            try {
                if (isDone()) {
                    return false;
                }
                this.f14798g = true;
                this.f14795d.m15081a(this);
                InterfaceC5047e interfaceC5047e = null;
                if (z9) {
                    InterfaceC5047e interfaceC5047e2 = this.f14797f;
                    this.f14797f = null;
                    interfaceC5047e = interfaceC5047e2;
                }
                if (interfaceC5047e != null) {
                    interfaceC5047e.clear();
                }
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: d */
    public final synchronized R m15080d(Long l9) throws ExecutionException, InterruptedException, TimeoutException {
        try {
            if (this.f14794c && !isDone()) {
                C2671n.m2153a();
            }
            if (this.f14798g) {
                throw new CancellationException();
            }
            if (this.f14800i) {
                throw new ExecutionException(this.f14801j);
            }
            if (this.f14799h) {
                return this.f14796e;
            }
            if (l9 == null) {
                this.f14795d.m15082b(this, 0L);
            } else if (l9.longValue() > 0) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                long jLongValue = l9.longValue() + jCurrentTimeMillis;
                while (!isDone() && jCurrentTimeMillis < jLongValue) {
                    this.f14795d.m15082b(this, jLongValue - jCurrentTimeMillis);
                    jCurrentTimeMillis = System.currentTimeMillis();
                }
            }
            if (Thread.interrupted()) {
                throw new InterruptedException();
            }
            if (this.f14800i) {
                throw new ExecutionException(this.f14801j);
            }
            if (this.f14798g) {
                throw new CancellationException();
            }
            if (!this.f14799h) {
                throw new TimeoutException();
            }
            return this.f14796e;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // p411z3.InterfaceC7902p
    @Nullable
    /* renamed from: e */
    public synchronized InterfaceC5047e mo14228e() {
        return this.f14797f;
    }

    @Override // java.util.concurrent.Future
    public R get() throws ExecutionException, InterruptedException {
        try {
            return m15080d(null);
        } catch (TimeoutException e10) {
            throw new AssertionError(e10);
        }
    }

    @Override // java.util.concurrent.Future
    public synchronized boolean isCancelled() {
        return this.f14798g;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0012  */
    @Override // java.util.concurrent.Future
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized boolean isDone() {
        boolean z9;
        if (this.f14798g || this.f14799h) {
            z9 = true;
        } else if (!this.f14800i) {
            z9 = false;
        }
        return z9;
    }

    @Override // p411z3.InterfaceC7902p
    /* renamed from: n */
    public synchronized void mo14233n(@Nullable InterfaceC5047e interfaceC5047e) {
        this.f14797f = interfaceC5047e;
    }

    @Override // p411z3.InterfaceC7902p
    /* renamed from: o */
    public synchronized void mo2183o(@Nullable Drawable drawable) {
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @VisibleForTesting
    /* renamed from: com.bumptech.glide.request.f$a */
    public static class a {
        /* renamed from: a */
        public void m15081a(Object obj) {
            obj.notifyAll();
        }

        /* renamed from: b */
        public void m15082b(Object obj, long j9) throws InterruptedException {
            obj.wait(j9);
        }
    }

    public C5048f(int i9, int i10, boolean z9, a aVar) {
        this.f14792a = i9;
        this.f14793b = i10;
        this.f14794c = z9;
        this.f14795d = aVar;
    }

    @Override // p411z3.InterfaceC7902p
    /* renamed from: g */
    public void mo14230g(@NonNull InterfaceC7901o interfaceC7901o) {
        interfaceC7901o.mo2180d(this.f14792a, this.f14793b);
    }

    public String toString() {
        InterfaceC5047e interfaceC5047e;
        String str;
        String str2 = super.toString() + "[status=";
        synchronized (this) {
            try {
                interfaceC5047e = null;
                if (this.f14798g) {
                    str = "CANCELLED";
                } else if (this.f14800i) {
                    str = "FAILURE";
                } else if (this.f14799h) {
                    str = "SUCCESS";
                } else {
                    str = "PENDING";
                    interfaceC5047e = this.f14797f;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (interfaceC5047e == null) {
            return str2 + str + "]";
        }
        return str2 + str + ", request=[" + interfaceC5047e + "]]";
    }

    @Override // java.util.concurrent.Future
    public R get(long j9, @NonNull TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
        return m15080d(Long.valueOf(timeUnit.toMillis(j9)));
    }

    @Override // com.bumptech.glide.manager.InterfaceC5033m
    public void onDestroy() {
    }

    @Override // com.bumptech.glide.manager.InterfaceC5033m
    public void onStart() {
    }

    @Override // com.bumptech.glide.manager.InterfaceC5033m
    public void onStop() {
    }

    @Override // p411z3.InterfaceC7902p
    /* renamed from: f */
    public void mo14229f(@Nullable Drawable drawable) {
    }

    @Override // p411z3.InterfaceC7902p
    /* renamed from: h */
    public void mo14231h(@NonNull InterfaceC7901o interfaceC7901o) {
    }

    @Override // p411z3.InterfaceC7902p
    /* renamed from: i */
    public void mo14232i(@Nullable Drawable drawable) {
    }
}
