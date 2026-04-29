package anetwork.channel.unified;

import anet.channel.appmonitor.AppMonitor;
import anet.channel.statist.ExceptionStatistic;
import anet.channel.statist.RequestStatistic;
import anet.channel.util.ALog;
import anet.channel.util.ErrorConstant;
import anetwork.channel.aidl.DefaultFinishEvent;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: anetwork.channel.unified.p */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class RunnableC2586p implements Runnable {

    /* renamed from: a */
    final /* synthetic */ C2583m f1984a;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public RunnableC2586p(C2583m c2583m) {
        this.f1984a = c2583m;
    }

    @Override // java.lang.Runnable
    public void run() {
        NBSRunnableInstrumentation.preRunMethod(this);
        if (this.f1984a.f1977a.f1974d.compareAndSet(false, true)) {
            RequestStatistic requestStatistic = this.f1984a.f1977a.f1971a.f1912f;
            if (requestStatistic.isDone.compareAndSet(false, true)) {
                requestStatistic.statusCode = ErrorConstant.ERROR_REQUEST_TIME_OUT;
                requestStatistic.msg = ErrorConstant.getErrMsg(ErrorConstant.ERROR_REQUEST_TIME_OUT);
                requestStatistic.rspEnd = System.currentTimeMillis();
                ALog.m1718e("anet.UnifiedRequestTask", "task time out", this.f1984a.f1977a.f1973c, "rs", requestStatistic);
                AppMonitor.getInstance().commitStat(new ExceptionStatistic(ErrorConstant.ERROR_REQUEST_TIME_OUT, null, requestStatistic, null));
            }
            this.f1984a.f1977a.m1913b();
            this.f1984a.f1977a.f1972b.mo1867b(new DefaultFinishEvent(ErrorConstant.ERROR_REQUEST_TIME_OUT, (String) null, this.f1984a.f1977a.f1971a.m1870a()));
        }
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
