package pl.droidsonroids.gif;

import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadPoolExecutor;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: pl.droidsonroids.gif.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C6647i extends ScheduledThreadPoolExecutor {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: pl.droidsonroids.gif.i$b */
    public static final class b {

        /* renamed from: a */
        public static final C6647i f20060a = new C6647i();
    }

    public C6647i() {
        super(1, new ThreadPoolExecutor.DiscardPolicy());
    }

    /* renamed from: a */
    public static C6647i m21939a() {
        return b.f20060a;
    }
}
