package p370v2;

import com.alipay.tscenter.biz.rpc.report.general.model.DataReportRequest;
import com.alipay.tscenter.biz.rpc.report.general.model.DataReportResult;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import p319q2.C6671a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: v2.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class RunnableC7419b implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ DataReportRequest f23085a;

    /* renamed from: b */
    public final /* synthetic */ C7420c f23086b;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public RunnableC7419b(C7420c c7420c, DataReportRequest dataReportRequest) {
        this.f23086b = c7420c;
        this.f23085a = dataReportRequest;
    }

    @Override // java.lang.Runnable
    public void run() {
        NBSRunnableInstrumentation.preRunMethod(this);
        try {
            DataReportResult unused = C7420c.f23088e = this.f23086b.f23091c.reportData(this.f23085a);
            NBSRunnableInstrumentation.sufRunMethod(this);
        } catch (Throwable th) {
            DataReportResult unused2 = C7420c.f23088e = new DataReportResult();
            C7420c.f23088e.success = false;
            C7420c.f23088e.resultCode = "static data rpc upload error, " + C6671a.m22031b(th);
            C6671a.m22031b(th);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }
}
