package p1006v2;

import com.alipay.tscenter.biz.rpc.report.general.model.DataReportRequest;
import com.alipay.tscenter.biz.rpc.report.general.model.DataReportResult;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import p871q2.C39171a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: v2.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class RunnableC40614b implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ DataReportRequest f148127a;

    /* renamed from: b */
    public final /* synthetic */ C40615c f148128b;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public RunnableC40614b(C40615c c40615c, DataReportRequest dataReportRequest) {
        this.f148128b = c40615c;
        this.f148127a = dataReportRequest;
    }

    @Override // java.lang.Runnable
    public void run() {
        NBSRunnableInstrumentation.preRunMethod(this);
        try {
            DataReportResult unused = C40615c.f148130e = this.f148128b.f148133c.reportData(this.f148127a);
            NBSRunnableInstrumentation.sufRunMethod(this);
        } catch (Throwable th2) {
            DataReportResult unused2 = C40615c.f148130e = new DataReportResult();
            C40615c.f148130e.success = false;
            C40615c.f148130e.resultCode = "static data rpc upload error, " + C39171a.m159569b(th2);
            C39171a.m159569b(th2);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }
}
