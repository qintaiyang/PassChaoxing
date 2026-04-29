package anet.channel.monitor;

import anet.channel.status.NetworkStatusHelper;
import anet.channel.thread.ThreadPoolExecutorFactory;
import anet.channel.util.ALog;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: anet.channel.monitor.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2457b {

    /* renamed from: a */
    static int f1421a = 0;

    /* renamed from: b */
    static long f1422b = 0;

    /* renamed from: c */
    static long f1423c = 0;

    /* renamed from: d */
    static long f1424d = 0;

    /* renamed from: e */
    static long f1425e = 0;

    /* renamed from: f */
    static long f1426f = 0;

    /* renamed from: g */
    static double f1427g = 0.0d;

    /* renamed from: h */
    static double f1428h = 0.0d;

    /* renamed from: i */
    static double f1429i = 0.0d;

    /* renamed from: j */
    static double f1430j = 40.0d;

    /* renamed from: k */
    private static volatile boolean f1431k;

    /* renamed from: l */
    private int f1432l;

    /* renamed from: m */
    private int f1433m;

    /* renamed from: n */
    private C2460e f1434n;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: anet.channel.monitor.b$a */
    public static class a {

        /* renamed from: a */
        static C2457b f1435a = new C2457b(null);
    }

    public /* synthetic */ C2457b(C2458c c2458c) {
        this();
    }

    /* renamed from: b */
    public static /* synthetic */ int m1531b(C2457b c2457b) {
        int i2 = c2457b.f1433m;
        c2457b.f1433m = i2 + 1;
        return i2;
    }

    /* renamed from: d */
    public synchronized void m1537d() {
        try {
            ALog.m1719i("awcn.BandWidthSampler", "[startNetworkMeter]", null, "NetworkStatus", NetworkStatusHelper.getStatus());
        } catch (Exception e2) {
            ALog.m1720w("awcn.BandWidthSampler", "startNetworkMeter fail.", null, e2, new Object[0]);
        }
        if (NetworkStatusHelper.getStatus() == NetworkStatusHelper.NetworkStatus.G2) {
            f1431k = false;
        } else {
            f1431k = true;
        }
    }

    /* renamed from: e */
    public void m1538e() {
        f1431k = false;
    }

    private C2457b() {
        this.f1432l = 5;
        this.f1433m = 0;
        this.f1434n = new C2460e();
        NetworkStatusHelper.addStatusChangeListener(new C2458c(this));
    }

    /* renamed from: c */
    public double m1536c() {
        return f1429i;
    }

    /* renamed from: a */
    public static C2457b m1529a() {
        return a.f1435a;
    }

    /* renamed from: b */
    public int m1535b() {
        if (NetworkStatusHelper.getStatus() == NetworkStatusHelper.NetworkStatus.G2) {
            return 1;
        }
        return this.f1432l;
    }

    /* renamed from: a */
    public void m1534a(long j2, long j3, long j4) {
        if (f1431k) {
            if (ALog.isPrintLog(1)) {
                ALog.m1716d("awcn.BandWidthSampler", "onDataReceived", null, "mRequestStartTime", Long.valueOf(j2), "mRequestFinishedTime", Long.valueOf(j3), "mRequestDataSize", Long.valueOf(j4));
            }
            if (j4 <= 3000 || j2 >= j3) {
                return;
            }
            ThreadPoolExecutorFactory.submitScheduledTask(new RunnableC2459d(this, j4, j3, j2));
        }
    }
}
