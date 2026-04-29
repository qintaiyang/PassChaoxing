package anet.channel.monitor;

import anet.channel.util.ALog;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: anet.channel.monitor.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
class RunnableC2459d implements Runnable {

    /* renamed from: a */
    final /* synthetic */ long f1437a;

    /* renamed from: b */
    final /* synthetic */ long f1438b;

    /* renamed from: c */
    final /* synthetic */ long f1439c;

    /* renamed from: d */
    final /* synthetic */ C2457b f1440d;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public RunnableC2459d(C2457b c2457b, long j2, long j3, long j4) {
        this.f1440d = c2457b;
        this.f1437a = j2;
        this.f1438b = j3;
        this.f1439c = j4;
    }

    @Override // java.lang.Runnable
    public void run() {
        NBSRunnableInstrumentation.preRunMethod(this);
        C2457b.f1421a++;
        C2457b.f1425e += this.f1437a;
        if (C2457b.f1421a == 1) {
            C2457b.f1424d = this.f1438b - this.f1439c;
        }
        int i2 = C2457b.f1421a;
        if (i2 >= 2 && i2 <= 3) {
            long j2 = this.f1439c;
            long j3 = C2457b.f1423c;
            if (j2 >= j3) {
                C2457b.f1424d += this.f1438b - j2;
            } else if (j2 < j3) {
                long j4 = this.f1438b;
                if (j4 >= j3) {
                    long j5 = C2457b.f1424d + (j4 - j2);
                    C2457b.f1424d = j5;
                    C2457b.f1424d = j5 - (C2457b.f1423c - j2);
                }
            }
        }
        C2457b.f1422b = this.f1439c;
        C2457b.f1423c = this.f1438b;
        if (C2457b.f1421a == 3) {
            C2457b.f1429i = (long) this.f1440d.f1434n.m1539a(C2457b.f1425e, C2457b.f1424d);
            C2457b.f1426f++;
            C2457b.m1531b(this.f1440d);
            if (C2457b.f1426f > 30) {
                this.f1440d.f1434n.m1540a();
                C2457b.f1426f = 3L;
            }
            double d2 = (C2457b.f1429i * 0.68d) + (C2457b.f1428h * 0.27d) + (C2457b.f1427g * 0.05d);
            C2457b.f1427g = C2457b.f1428h;
            C2457b.f1428h = C2457b.f1429i;
            if (C2457b.f1429i < C2457b.f1427g * 0.65d || C2457b.f1429i > C2457b.f1427g * 2.0d) {
                C2457b.f1429i = d2;
            }
            int i3 = 5;
            if (ALog.isPrintLog(1)) {
                ALog.m1716d("awcn.BandWidthSampler", "NetworkSpeed", null, "mKalmanDataSize", Long.valueOf(C2457b.f1425e), "mKalmanTimeUsed", Long.valueOf(C2457b.f1424d), "speed", Double.valueOf(C2457b.f1429i), "mSpeedKalmanCount", Long.valueOf(C2457b.f1426f));
            }
            if (this.f1440d.f1433m > 5 || C2457b.f1426f == 2) {
                C2456a.m1524a().m1525a(C2457b.f1429i);
                this.f1440d.f1433m = 0;
                C2457b c2457b = this.f1440d;
                if (C2457b.f1429i < C2457b.f1430j) {
                    i3 = 1;
                }
                c2457b.f1432l = i3;
                ALog.m1719i("awcn.BandWidthSampler", "NetworkSpeed notification!", null, "Send Network quality notification.");
            }
            C2457b.f1424d = 0L;
            C2457b.f1425e = 0L;
            C2457b.f1421a = 0;
        }
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
