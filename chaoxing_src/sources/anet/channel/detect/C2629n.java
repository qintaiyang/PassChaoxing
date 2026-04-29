package anet.channel.detect;

import anet.channel.statist.RequestStatistic;
import anet.channel.util.ALog;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: anet.channel.detect.n */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2629n {

    /* renamed from: a */
    private static C2619d f2079a = new C2619d();

    /* renamed from: b */
    private static ExceptionDetector f2080b = new ExceptionDetector();

    /* renamed from: c */
    private static C2626k f2081c = new C2626k();

    /* renamed from: d */
    private static AtomicBoolean f2082d = new AtomicBoolean(false);

    /* renamed from: a */
    public static void m2421a() {
        try {
            if (f2082d.compareAndSet(false, true)) {
                ALog.m2655i("awcn.NetworkDetector", "registerListener", null, new Object[0]);
                f2079a.m2416b();
                f2080b.m2405a();
                f2081c.m2420a();
            }
        } catch (Exception e11) {
            ALog.m2653e("awcn.NetworkDetector", "[registerListener]error", null, e11, new Object[0]);
        }
    }

    /* renamed from: a */
    public static void m2422a(RequestStatistic requestStatistic) {
        if (f2082d.get()) {
            f2080b.m2406a(requestStatistic);
        }
    }
}
