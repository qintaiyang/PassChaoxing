package anet.channel.detect;

import anet.channel.statist.RequestStatistic;
import anet.channel.util.ALog;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: anet.channel.detect.n */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2434n {

    /* renamed from: a */
    private static C2424d f1349a = new C2424d();

    /* renamed from: b */
    private static ExceptionDetector f1350b = new ExceptionDetector();

    /* renamed from: c */
    private static C2431k f1351c = new C2431k();

    /* renamed from: d */
    private static AtomicBoolean f1352d = new AtomicBoolean(false);

    /* renamed from: a */
    public static void m1485a() {
        try {
            if (f1352d.compareAndSet(false, true)) {
                ALog.m1719i("awcn.NetworkDetector", "registerListener", null, new Object[0]);
                f1349a.m1480b();
                f1350b.m1469a();
                f1351c.m1484a();
            }
        } catch (Exception e10) {
            ALog.m1717e("awcn.NetworkDetector", "[registerListener]error", null, e10, new Object[0]);
        }
    }

    /* renamed from: a */
    public static void m1486a(RequestStatistic requestStatistic) {
        if (f1352d.get()) {
            f1350b.m1470a(requestStatistic);
        }
    }
}
