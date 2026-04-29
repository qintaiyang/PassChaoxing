package pl.droidsonroids.gif;

import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadPoolExecutor;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: pl.droidsonroids.gif.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C39097i extends ScheduledThreadPoolExecutor {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: pl.droidsonroids.gif.i$b */
    public static final class b {

        /* renamed from: a */
        public static final C39097i f142188a = new C39097i();
    }

    public C39097i() {
        super(1, new ThreadPoolExecutor.DiscardPolicy());
    }

    /* renamed from: a */
    public static C39097i m159203a() {
        return b.f142188a;
    }
}
