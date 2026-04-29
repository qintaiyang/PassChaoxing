package anet.channel.monitor;

import anet.channel.util.ALog;
import com.iflytek.cloud.SpeechConstant;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: anet.channel.monitor.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
class RunnableC2655d implements Runnable {

    /* renamed from: a */
    final /* synthetic */ long f2167a;

    /* renamed from: b */
    final /* synthetic */ long f2168b;

    /* renamed from: c */
    final /* synthetic */ long f2169c;

    /* renamed from: d */
    final /* synthetic */ C2653b f2170d;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public RunnableC2655d(C2653b c2653b, long j11, long j12, long j13) {
        this.f2170d = c2653b;
        this.f2167a = j11;
        this.f2168b = j12;
        this.f2169c = j13;
    }

    @Override // java.lang.Runnable
    public void run() {
        NBSRunnableInstrumentation.preRunMethod(this);
        C2653b.f2151a++;
        C2653b.f2155e += this.f2167a;
        if (C2653b.f2151a == 1) {
            C2653b.f2154d = this.f2168b - this.f2169c;
        }
        int i11 = C2653b.f2151a;
        if (i11 >= 2 && i11 <= 3) {
            long j11 = this.f2169c;
            long j12 = C2653b.f2153c;
            if (j11 >= j12) {
                C2653b.f2154d += this.f2168b - j11;
            } else if (j11 < j12) {
                long j13 = this.f2168b;
                if (j13 >= j12) {
                    long j14 = C2653b.f2154d + (j13 - j11);
                    C2653b.f2154d = j14;
                    C2653b.f2154d = j14 - (C2653b.f2153c - j11);
                }
            }
        }
        C2653b.f2152b = this.f2169c;
        C2653b.f2153c = this.f2168b;
        if (C2653b.f2151a == 3) {
            C2653b.f2159i = (long) this.f2170d.f2164n.m2475a(C2653b.f2155e, C2653b.f2154d);
            C2653b.f2156f++;
            C2653b.m2467b(this.f2170d);
            if (C2653b.f2156f > 30) {
                this.f2170d.f2164n.m2476a();
                C2653b.f2156f = 3L;
            }
            double d11 = (C2653b.f2159i * 0.68d) + (C2653b.f2158h * 0.27d) + (C2653b.f2157g * 0.05d);
            C2653b.f2157g = C2653b.f2158h;
            C2653b.f2158h = C2653b.f2159i;
            if (C2653b.f2159i < C2653b.f2157g * 0.65d || C2653b.f2159i > C2653b.f2157g * 2.0d) {
                C2653b.f2159i = d11;
            }
            int i12 = 5;
            if (ALog.isPrintLog(1)) {
                ALog.m2652d("awcn.BandWidthSampler", "NetworkSpeed", null, "mKalmanDataSize", Long.valueOf(C2653b.f2155e), "mKalmanTimeUsed", Long.valueOf(C2653b.f2154d), SpeechConstant.SPEED, Double.valueOf(C2653b.f2159i), "mSpeedKalmanCount", Long.valueOf(C2653b.f2156f));
            }
            if (this.f2170d.f2163m > 5 || C2653b.f2156f == 2) {
                C2652a.m2460a().m2461a(C2653b.f2159i);
                this.f2170d.f2163m = 0;
                C2653b c2653b = this.f2170d;
                if (C2653b.f2159i < C2653b.f2160j) {
                    i12 = 1;
                }
                c2653b.f2162l = i12;
                ALog.m2655i("awcn.BandWidthSampler", "NetworkSpeed notification!", null, "Send Network quality notification.");
            }
            C2653b.f2154d = 0L;
            C2653b.f2155e = 0L;
            C2653b.f2151a = 0;
        }
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
