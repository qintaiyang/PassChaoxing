package anet.channel.detect;

import android.text.TextUtils;
import android.util.Pair;
import anet.channel.statist.RequestStatistic;
import anet.channel.util.ALog;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: anet.channel.detect.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
class RunnableC2618c implements Runnable {

    /* renamed from: a */
    final /* synthetic */ RequestStatistic f2059a;

    /* renamed from: b */
    final /* synthetic */ ExceptionDetector f2060b;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public RunnableC2618c(ExceptionDetector exceptionDetector, RequestStatistic requestStatistic) {
        this.f2060b = exceptionDetector;
        this.f2059a = requestStatistic;
    }

    @Override // java.lang.Runnable
    public void run() {
        RequestStatistic requestStatistic;
        NBSRunnableInstrumentation.preRunMethod(this);
        try {
            requestStatistic = this.f2059a;
        } catch (Throwable th2) {
            ALog.m2653e("anet.ExceptionDetector", "network detect fail.", null, th2, new Object[0]);
        }
        if (requestStatistic == null) {
            NBSRunnableInstrumentation.sufRunMethod(this);
            return;
        }
        if (!TextUtils.isEmpty(requestStatistic.f2272ip) && this.f2059a.ret == 0) {
            if ("guide-acs.m.taobao.com".equalsIgnoreCase(this.f2059a.host)) {
                this.f2060b.f2044b = this.f2059a.f2272ip;
            } else if ("msgacs.m.taobao.com".equalsIgnoreCase(this.f2059a.host)) {
                this.f2060b.f2045c = this.f2059a.f2272ip;
            } else if ("gw.alicdn.com".equalsIgnoreCase(this.f2059a.host)) {
                this.f2060b.f2046d = this.f2059a.f2272ip;
            }
        }
        if (!TextUtils.isEmpty(this.f2059a.url)) {
            this.f2060b.f2047e.add(Pair.create(this.f2059a.url, Integer.valueOf(this.f2059a.statusCode)));
        }
        if (!this.f2060b.m2408c()) {
            NBSRunnableInstrumentation.sufRunMethod(this);
        } else {
            this.f2060b.m2407b();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }
}
