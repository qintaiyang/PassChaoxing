package com.bumptech.glide.load.engine.prefill;

import android.graphics.Bitmap;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC5447e;
import com.bumptech.glide.load.resource.bitmap.C5517h;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.security.MessageDigest;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import p058c4.C3116n;
import p758m3.InterfaceC37612b;
import p800o3.InterfaceC38081j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.bumptech.glide.load.engine.prefill.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class RunnableC5476a implements Runnable {
    static final int BACKOFF_RATIO = 4;
    static final long INITIAL_BACKOFF_MS = 40;
    static final long MAX_DURATION_MS = 32;

    @VisibleForTesting
    static final String TAG = "PreFillRunner";
    private final InterfaceC5447e bitmapPool;
    private final a clock;
    private long currentDelay;
    private final Handler handler;
    private boolean isCancelled;
    private final InterfaceC38081j memoryCache;
    public transient NBSRunnableInspect nbsHandler;
    private final Set<C5479d> seenTypes;
    private final C5478c toPrefill;
    private static final a DEFAULT_CLOCK = new a();
    static final long MAX_BACKOFF_MS = TimeUnit.SECONDS.toMillis(1);

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.bumptech.glide.load.engine.prefill.a$b */
    public static final class b implements InterfaceC37612b {
        @Override // p758m3.InterfaceC37612b
        /* renamed from: b */
        public void mo3184b(@NonNull MessageDigest messageDigest) {
            throw new UnsupportedOperationException();
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RunnableC5476a(InterfaceC5447e interfaceC5447e, InterfaceC38081j interfaceC38081j, C5478c c5478c) {
        this(interfaceC5447e, interfaceC38081j, c5478c, DEFAULT_CLOCK, new Handler(Looper.getMainLooper()));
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
        public long m17890a() {
            return SystemClock.currentThreadTimeMillis();
        }
    }

    private long getFreeMemoryCacheBytes() {
        return this.memoryCache.mo156795e() - this.memoryCache.getCurrentSize();
    }

    private long getNextDelay() {
        long j11 = this.currentDelay;
        this.currentDelay = Math.min(4 * j11, MAX_BACKOFF_MS);
        return j11;
    }

    private boolean isGcDetected(long j11) {
        return this.clock.m17890a() - j11 >= 32;
    }

    @VisibleForTesting
    public boolean allocate() {
        Bitmap bitmapCreateBitmap;
        long jM17890a = this.clock.m17890a();
        while (!this.toPrefill.m17895b() && !isGcDetected(jM17890a)) {
            C5479d c5479dM17896c = this.toPrefill.m17896c();
            if (this.seenTypes.contains(c5479dM17896c)) {
                bitmapCreateBitmap = Bitmap.createBitmap(c5479dM17896c.m17900d(), c5479dM17896c.m17898b(), c5479dM17896c.m17897a());
            } else {
                this.seenTypes.add(c5479dM17896c);
                bitmapCreateBitmap = this.bitmapPool.mo17718g(c5479dM17896c.m17900d(), c5479dM17896c.m17898b(), c5479dM17896c.m17897a());
            }
            int iM5091h = C3116n.m5091h(bitmapCreateBitmap);
            if (getFreeMemoryCacheBytes() >= iM5091h) {
                this.memoryCache.mo156789f(new b(), C5517h.m18004c(bitmapCreateBitmap, this.bitmapPool));
            } else {
                this.bitmapPool.mo17715d(bitmapCreateBitmap);
            }
            if (Log.isLoggable(TAG, 3)) {
                Log.d(TAG, "allocated [" + c5479dM17896c.m17900d() + "x" + c5479dM17896c.m17898b() + "] " + c5479dM17896c.m17897a() + " size: " + iM5091h);
            }
        }
        return (this.isCancelled || this.toPrefill.m17895b()) ? false : true;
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
    public RunnableC5476a(InterfaceC5447e interfaceC5447e, InterfaceC38081j interfaceC38081j, C5478c c5478c, a aVar, Handler handler) {
        this.nbsHandler = new NBSRunnableInspect();
        this.seenTypes = new HashSet();
        this.currentDelay = 40L;
        this.bitmapPool = interfaceC5447e;
        this.memoryCache = interfaceC38081j;
        this.toPrefill = c5478c;
        this.clock = aVar;
        this.handler = handler;
    }
}
