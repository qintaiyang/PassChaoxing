package com.bumptech.glide.load.engine.prefill;

import android.graphics.Bitmap;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC4921e;
import com.bumptech.glide.load.resource.bitmap.C4991h;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.security.MessageDigest;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import p028c4.C2671n;
import p275m3.InterfaceC6223b;
import p295o3.InterfaceC6324j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.bumptech.glide.load.engine.prefill.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class RunnableC4950a implements Runnable {
    static final int BACKOFF_RATIO = 4;
    static final long INITIAL_BACKOFF_MS = 40;
    static final long MAX_DURATION_MS = 32;

    @VisibleForTesting
    static final String TAG = "PreFillRunner";
    private final InterfaceC4921e bitmapPool;
    private final a clock;
    private long currentDelay;
    private final Handler handler;
    private boolean isCancelled;
    private final InterfaceC6324j memoryCache;
    public transient NBSRunnableInspect nbsHandler;
    private final Set<C4953d> seenTypes;
    private final C4952c toPrefill;
    private static final a DEFAULT_CLOCK = new a();
    static final long MAX_BACKOFF_MS = TimeUnit.SECONDS.toMillis(1);

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.bumptech.glide.load.engine.prefill.a$b */
    public static final class b implements InterfaceC6223b {
        @Override // p275m3.InterfaceC6223b
        /* renamed from: b */
        public void mo1932b(@NonNull MessageDigest messageDigest) {
            throw new UnsupportedOperationException();
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RunnableC4950a(InterfaceC4921e interfaceC4921e, InterfaceC6324j interfaceC6324j, C4952c c4952c) {
        this(interfaceC4921e, interfaceC6324j, c4952c, DEFAULT_CLOCK, new Handler(Looper.getMainLooper()));
        this.nbsHandler = new NBSRunnableInspect();
    }

    public void cancel() {
        this.isCancelled = true;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @VisibleForTesting
    /* renamed from: com.bumptech.glide.load.engine.prefill.a$a */
    public static class a {
        /* renamed from: a */
        public long m14620a() {
            return SystemClock.currentThreadTimeMillis();
        }
    }

    private long getFreeMemoryCacheBytes() {
        return this.memoryCache.mo21092e() - this.memoryCache.getCurrentSize();
    }

    private long getNextDelay() {
        long j9 = this.currentDelay;
        this.currentDelay = Math.min(4 * j9, MAX_BACKOFF_MS);
        return j9;
    }

    private boolean isGcDetected(long j9) {
        return this.clock.m14620a() - j9 >= 32;
    }

    @VisibleForTesting
    public boolean allocate() {
        Bitmap bitmapCreateBitmap;
        long jM14620a = this.clock.m14620a();
        while (!this.toPrefill.m14625b() && !isGcDetected(jM14620a)) {
            C4953d c4953dM14626c = this.toPrefill.m14626c();
            if (this.seenTypes.contains(c4953dM14626c)) {
                bitmapCreateBitmap = Bitmap.createBitmap(c4953dM14626c.m14630d(), c4953dM14626c.m14628b(), c4953dM14626c.m14627a());
            } else {
                this.seenTypes.add(c4953dM14626c);
                bitmapCreateBitmap = this.bitmapPool.mo14448g(c4953dM14626c.m14630d(), c4953dM14626c.m14628b(), c4953dM14626c.m14627a());
            }
            int iM2160h = C2671n.m2160h(bitmapCreateBitmap);
            if (getFreeMemoryCacheBytes() >= iM2160h) {
                this.memoryCache.mo21086f(new b(), C4991h.m14734c(bitmapCreateBitmap, this.bitmapPool));
            } else {
                this.bitmapPool.mo14445d(bitmapCreateBitmap);
            }
            if (Log.isLoggable(TAG, 3)) {
                Log.d(TAG, "allocated [" + c4953dM14626c.m14630d() + "x" + c4953dM14626c.m14628b() + "] " + c4953dM14626c.m14627a() + " size: " + iM2160h);
            }
        }
        return (this.isCancelled || this.toPrefill.m14625b()) ? false : true;
    }

    @Override // java.lang.Runnable
    public void run() {
        NBSRunnableInstrumentation.preRunMethod(this);
        if (allocate()) {
            this.handler.postDelayed(this, getNextDelay());
        }
        NBSRunnableInstrumentation.sufRunMethod(this);
    }

    @VisibleForTesting
    public RunnableC4950a(InterfaceC4921e interfaceC4921e, InterfaceC6324j interfaceC6324j, C4952c c4952c, a aVar, Handler handler) {
        this.nbsHandler = new NBSRunnableInspect();
        this.seenTypes = new HashSet();
        this.currentDelay = INITIAL_BACKOFF_MS;
        this.bitmapPool = interfaceC4921e;
        this.memoryCache = interfaceC6324j;
        this.toPrefill = c4952c;
        this.clock = aVar;
        this.handler = handler;
    }
}
