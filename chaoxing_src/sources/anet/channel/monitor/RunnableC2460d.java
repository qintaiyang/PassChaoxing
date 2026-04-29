package anet.channel.monitor;

import anet.channel.util.ALog;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: anet.channel.monitor.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
class RunnableC2460d implements Runnable {

    /* renamed from: a */
    final /* synthetic */ long f1437a;

    /* renamed from: b */
    final /* synthetic */ long f1438b;

    /* renamed from: c */
    final /* synthetic */ long f1439c;

    /* renamed from: d */
    final /* synthetic */ C2458b f1440d;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public RunnableC2460d(C2458b c2458b, long j9, long j10, long j11) {
        this.f1440d = c2458b;
        this.f1437a = j9;
        this.f1438b = j10;
        this.f1439c = j11;
    }

    @Override // java.lang.Runnable
    public void run() {
        NBSRunnableInstrumentation.preRunMethod(this);
        C2458b.f1421a++;
        C2458b.f1425e += this.f1437a;
        if (C2458b.f1421a == 1) {
            C2458b.f1424d = this.f1438b - this.f1439c;
        }
        int i9 = C2458b.f1421a;
        if (i9 >= 2 && i9 <= 3) {
            long j9 = this.f1439c;
            long j10 = C2458b.f1423c;
            if (j9 >= j10) {
                C2458b.f1424d += this.f1438b - j9;
            } else if (j9 < j10) {
                long j11 = this.f1438b;
                if (j11 >= j10) {
                    long j12 = C2458b.f1424d + (j11 - j9);
                    C2458b.f1424d = j12;
                    C2458b.f1424d = j12 - (C2458b.f1423c - j9);
                }
            }
        }
        C2458b.f1422b = this.f1439c;
        C2458b.f1423c = this.f1438b;
        if (C2458b.f1421a == 3) {
            C2458b.f1429i = (long) this.f1440d.f1434n.m1539a(C2458b.f1425e, C2458b.f1424d);
            C2458b.f1426f++;
            C2458b.m1531b(this.f1440d);
            if (C2458b.f1426f > 30) {
                this.f1440d.f1434n.m1540a();
                C2458b.f1426f = 3L;
            }
            double d10 = (C2458b.f1429i * 0.68d) + (C2458b.f1428h * 0.27d) + (C2458b.f1427g * 0.05d);
            C2458b.f1427g = C2458b.f1428h;
            C2458b.f1428h = C2458b.f1429i;
            if (C2458b.f1429i < C2458b.f1427g * 0.65d || C2458b.f1429i > C2458b.f1427g * 2.0d) {
                C2458b.f1429i = d10;
            }
            int i10 = 5;
            if (ALog.isPrintLog(1)) {
                ALog.m1716d("awcn.BandWidthSampler", "NetworkSpeed", null, "mKalmanDataSize", Long.valueOf(C2458b.f1425e), "mKalmanTimeUsed", Long.valueOf(C2458b.f1424d), "speed", Double.valueOf(C2458b.f1429i), "mSpeedKalmanCount", Long.valueOf(C2458b.f1426f));
            }
            if (this.f1440d.f1433m > 5 || C2458b.f1426f == 2) {
                C2457a.m1524a().m1525a(C2458b.f1429i);
                this.f1440d.f1433m = 0;
                C2458b c2458b = this.f1440d;
                if (C2458b.f1429i < C2458b.f1430j) {
                    i10 = 1;
                }
                c2458b.f1432l = i10;
                ALog.m1719i("awcn.BandWidthSampler", "NetworkSpeed notification!", null, "Send Network quality notification.");
            }
            C2458b.f1424d = 0L;
            C2458b.f1425e = 0L;
            C2458b.f1421a = 0;
        }
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
