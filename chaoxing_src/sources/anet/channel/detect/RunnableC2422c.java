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
class RunnableC2422c implements Runnable {

    /* renamed from: a */
    final /* synthetic */ RequestStatistic f1329a;

    /* renamed from: b */
    final /* synthetic */ ExceptionDetector f1330b;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public RunnableC2422c(ExceptionDetector exceptionDetector, RequestStatistic requestStatistic) {
        this.f1330b = exceptionDetector;
        this.f1329a = requestStatistic;
    }

    @Override // java.lang.Runnable
    public void run() {
        RequestStatistic requestStatistic;
        NBSRunnableInstrumentation.preRunMethod(this);
        try {
            requestStatistic = this.f1329a;
        } catch (Throwable th) {
            ALog.m1717e("anet.ExceptionDetector", "network detect fail.", null, th, new Object[0]);
        }
        if (requestStatistic == null) {
            NBSRunnableInstrumentation.sufRunMethod(this);
            return;
        }
        if (!TextUtils.isEmpty(requestStatistic.f1542ip) && this.f1329a.ret == 0) {
            if ("guide-acs.m.taobao.com".equalsIgnoreCase(this.f1329a.host)) {
                this.f1330b.f1314b = this.f1329a.f1542ip;
            } else if ("msgacs.m.taobao.com".equalsIgnoreCase(this.f1329a.host)) {
                this.f1330b.f1315c = this.f1329a.f1542ip;
            } else if ("gw.alicdn.com".equalsIgnoreCase(this.f1329a.host)) {
                this.f1330b.f1316d = this.f1329a.f1542ip;
            }
        }
        if (!TextUtils.isEmpty(this.f1329a.url)) {
            this.f1330b.f1317e.add(Pair.create(this.f1329a.url, Integer.valueOf(this.f1329a.statusCode)));
        }
        if (!this.f1330b.m1472c()) {
            NBSRunnableInstrumentation.sufRunMethod(this);
        } else {
            this.f1330b.m1471b();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }
}
