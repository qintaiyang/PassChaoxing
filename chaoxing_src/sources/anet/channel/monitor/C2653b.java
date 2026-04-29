package anet.channel.monitor;

import anet.channel.status.NetworkStatusHelper;
import anet.channel.thread.ThreadPoolExecutorFactory;
import anet.channel.util.ALog;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: anet.channel.monitor.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2653b {

    /* renamed from: a */
    static int f2151a = 0;

    /* renamed from: b */
    static long f2152b = 0;

    /* renamed from: c */
    static long f2153c = 0;

    /* renamed from: d */
    static long f2154d = 0;

    /* renamed from: e */
    static long f2155e = 0;

    /* renamed from: f */
    static long f2156f = 0;

    /* renamed from: g */
    static double f2157g = 0.0d;

    /* renamed from: h */
    static double f2158h = 0.0d;

    /* renamed from: i */
    static double f2159i = 0.0d;

    /* renamed from: j */
    static double f2160j = 40.0d;

    /* renamed from: k */
    private static volatile boolean f2161k;

    /* renamed from: l */
    private int f2162l;

    /* renamed from: m */
    private int f2163m;

    /* renamed from: n */
    private C2656e f2164n;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: anet.channel.monitor.b$a */
    public static class a {

        /* renamed from: a */
        static C2653b f2165a = new C2653b(null);
    }

    public /* synthetic */ C2653b(C2654c c2654c) {
        this();
    }

    /* renamed from: b */
    public static /* synthetic */ int m2467b(C2653b c2653b) {
        int i11 = c2653b.f2163m;
        c2653b.f2163m = i11 + 1;
        return i11;
    }

    /* renamed from: d */
    public synchronized void m2473d() {
        try {
            ALog.m2655i("awcn.BandWidthSampler", "[startNetworkMeter]", null, "NetworkStatus", NetworkStatusHelper.getStatus());
        } catch (Exception e11) {
            ALog.m2656w("awcn.BandWidthSampler", "startNetworkMeter fail.", null, e11, new Object[0]);
        }
        if (NetworkStatusHelper.getStatus() == NetworkStatusHelper.NetworkStatus.G2) {
            f2161k = false;
        } else {
            f2161k = true;
        }
    }

    /* renamed from: e */
    public void m2474e() {
        f2161k = false;
    }

    private C2653b() {
        this.f2162l = 5;
        this.f2163m = 0;
        this.f2164n = new C2656e();
        NetworkStatusHelper.addStatusChangeListener(new C2654c(this));
    }

    /* renamed from: c */
    public double m2472c() {
        return f2159i;
    }

    /* renamed from: a */
    public static C2653b m2465a() {
        return a.f2165a;
    }

    /* renamed from: b */
    public int m2471b() {
        if (NetworkStatusHelper.getStatus() == NetworkStatusHelper.NetworkStatus.G2) {
            return 1;
        }
        return this.f2162l;
    }

    /* renamed from: a */
    public void m2470a(long j11, long j12, long j13) {
        if (f2161k) {
            if (ALog.isPrintLog(1)) {
                ALog.m2652d("awcn.BandWidthSampler", "onDataReceived", null, "mRequestStartTime", Long.valueOf(j11), "mRequestFinishedTime", Long.valueOf(j12), "mRequestDataSize", Long.valueOf(j13));
            }
            if (j13 <= 3000 || j11 >= j12) {
                return;
            }
            ThreadPoolExecutorFactory.submitScheduledTask(new RunnableC2655d(this, j13, j12, j11));
        }
    }
}
