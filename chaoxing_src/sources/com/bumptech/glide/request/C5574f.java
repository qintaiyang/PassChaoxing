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
import p005a4.InterfaceC0070f;
import p058c4.C3116n;
import p1144z3.InterfaceC41862o;
import p1144z3.InterfaceC41863p;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.bumptech.glide.request.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5574f<R> implements InterfaceFutureC5572d<R>, InterfaceC5575g<R> {

    /* renamed from: k */
    public static final a f16518k = new a();

    /* renamed from: a */
    public final int f16519a;

    /* renamed from: b */
    public final int f16520b;

    /* renamed from: c */
    public final boolean f16521c;

    /* renamed from: d */
    public final a f16522d;

    /* renamed from: e */
    @Nullable
    @GuardedBy("this")
    public R f16523e;

    /* renamed from: f */
    @Nullable
    @GuardedBy("this")
    public InterfaceC5573e f16524f;

    /* renamed from: g */
    @GuardedBy("this")
    public boolean f16525g;

    /* renamed from: h */
    @GuardedBy("this")
    public boolean f16526h;

    /* renamed from: i */
    @GuardedBy("this")
    public boolean f16527i;

    /* renamed from: j */
    @Nullable
    @GuardedBy("this")
    public GlideException f16528j;

    public C5574f(int i11, int i12) {
        this(i11, i12, true, f16518k);
    }

    @Override // com.bumptech.glide.request.InterfaceC5575g
    /* renamed from: a */
    public synchronized boolean mo18348a(R r11, Object obj, InterfaceC41863p<R> interfaceC41863p, DataSource dataSource, boolean z11) {
        this.f16526h = true;
        this.f16523e = r11;
        this.f16522d.m18351a(this);
        return false;
    }

    @Override // p1144z3.InterfaceC41863p
    /* renamed from: b */
    public synchronized void mo5112b(@NonNull R r11, @Nullable InterfaceC0070f<? super R> interfaceC0070f) {
    }

    @Override // com.bumptech.glide.request.InterfaceC5575g
    /* renamed from: c */
    public synchronized boolean mo18349c(@Nullable GlideException glideException, Object obj, InterfaceC41863p<R> interfaceC41863p, boolean z11) {
        this.f16527i = true;
        this.f16528j = glideException;
        this.f16522d.m18351a(this);
        return false;
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z11) {
        synchronized (this) {
            try {
                if (isDone()) {
                    return false;
                }
                this.f16525g = true;
                this.f16522d.m18351a(this);
                InterfaceC5573e interfaceC5573e = null;
                if (z11) {
                    InterfaceC5573e interfaceC5573e2 = this.f16524f;
                    this.f16524f = null;
                    interfaceC5573e = interfaceC5573e2;
                }
                if (interfaceC5573e != null) {
                    interfaceC5573e.clear();
                }
                return true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: d */
    public final synchronized R m18350d(Long l11) throws ExecutionException, InterruptedException, TimeoutException {
        try {
            if (this.f16521c && !isDone()) {
                C3116n.m5084a();
            }
            if (this.f16525g) {
                throw new CancellationException();
            }
            if (this.f16527i) {
                throw new ExecutionException(this.f16528j);
            }
            if (this.f16526h) {
                return this.f16523e;
            }
            if (l11 == null) {
                this.f16522d.m18352b(this, 0L);
            } else if (l11.longValue() > 0) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                long jLongValue = l11.longValue() + jCurrentTimeMillis;
                while (!isDone() && jCurrentTimeMillis < jLongValue) {
                    this.f16522d.m18352b(this, jLongValue - jCurrentTimeMillis);
                    jCurrentTimeMillis = System.currentTimeMillis();
                }
            }
            if (Thread.interrupted()) {
                throw new InterruptedException();
            }
            if (this.f16527i) {
                throw new ExecutionException(this.f16528j);
            }
            if (this.f16525g) {
                throw new CancellationException();
            }
            if (!this.f16526h) {
                throw new TimeoutException();
            }
            return this.f16523e;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // p1144z3.InterfaceC41863p
    @Nullable
    /* renamed from: e */
    public synchronized InterfaceC5573e mo17498e() {
        return this.f16524f;
    }

    @Override // java.util.concurrent.Future
    public R get() throws ExecutionException, InterruptedException {
        try {
            return m18350d(null);
        } catch (TimeoutException e11) {
            throw new AssertionError(e11);
        }
    }

    @Override // java.util.concurrent.Future
    public synchronized boolean isCancelled() {
        return this.f16525g;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0012  */
    @Override // java.util.concurrent.Future
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized boolean isDone() {
        boolean z11;
        if (this.f16525g || this.f16526h) {
            z11 = true;
        } else if (!this.f16527i) {
            z11 = false;
        }
        return z11;
    }

    @Override // p1144z3.InterfaceC41863p
    /* renamed from: n */
    public synchronized void mo17503n(@Nullable InterfaceC5573e interfaceC5573e) {
        this.f16524f = interfaceC5573e;
    }

    @Override // p1144z3.InterfaceC41863p
    /* renamed from: o */
    public synchronized void mo5114o(@Nullable Drawable drawable) {
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @VisibleForTesting
    /* renamed from: com.bumptech.glide.request.f$a */
    public static class a {
        /* renamed from: a */
        public void m18351a(Object obj) {
            obj.notifyAll();
        }

        /* renamed from: b */
        public void m18352b(Object obj, long j11) throws InterruptedException {
            obj.wait(j11);
        }
    }

    public C5574f(int i11, int i12, boolean z11, a aVar) {
        this.f16519a = i11;
        this.f16520b = i12;
        this.f16521c = z11;
        this.f16522d = aVar;
    }

    @Override // p1144z3.InterfaceC41863p
    /* renamed from: g */
    public void mo17500g(@NonNull InterfaceC41862o interfaceC41862o) {
        interfaceC41862o.mo5111d(this.f16519a, this.f16520b);
    }

    public String toString() {
        InterfaceC5573e interfaceC5573e;
        String str;
        String str2 = super.toString() + "[status=";
        synchronized (this) {
            try {
                interfaceC5573e = null;
                if (this.f16525g) {
                    str = "CANCELLED";
                } else if (this.f16527i) {
                    str = "FAILURE";
                } else if (this.f16526h) {
                    str = "SUCCESS";
                } else {
                    str = "PENDING";
                    interfaceC5573e = this.f16524f;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (interfaceC5573e == null) {
            return str2 + str + "]";
        }
        return str2 + str + ", request=[" + interfaceC5573e + "]]";
    }

    @Override // java.util.concurrent.Future
    public R get(long j11, @NonNull TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
        return m18350d(Long.valueOf(timeUnit.toMillis(j11)));
    }

    @Override // com.bumptech.glide.manager.InterfaceC5559m
    public void onDestroy() {
    }

    @Override // com.bumptech.glide.manager.InterfaceC5559m
    public void onStart() {
    }

    @Override // com.bumptech.glide.manager.InterfaceC5559m
    public void onStop() {
    }

    @Override // p1144z3.InterfaceC41863p
    /* renamed from: f */
    public void mo17499f(@Nullable Drawable drawable) {
    }

    @Override // p1144z3.InterfaceC41863p
    /* renamed from: h */
    public void mo17501h(@NonNull InterfaceC41862o interfaceC41862o) {
    }

    @Override // p1144z3.InterfaceC41863p
    /* renamed from: i */
    public void mo17502i(@Nullable Drawable drawable) {
    }
}
