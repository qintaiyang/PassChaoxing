package p1126yl;

import com.chaoxing.mobile.C8510b0;
import com.fanzhou.task.InterfaceC26057a;
import com.fanzhou.task.MyAsyncTask;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: yl.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C41650f extends MyAsyncTask<String, Void, C41659o> {

    /* renamed from: h */
    public InterfaceC26057a f151168h;

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: t */
    public void mo890t(InterfaceC26057a asyncTaskListener) {
        this.f151168h = asyncTaskListener;
    }

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: e */
    public /* bridge */ /* synthetic */ C41659o mo886e(String[] params) {
        NBSRunnableInstrumentation.preRunMethod(this);
        C41659o c41659oM168659u = m168659u(params);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return c41659oM168659u;
    }

    /* renamed from: u */
    public C41659o m168659u(String... params) {
        NBSRunnableInstrumentation.preRunMethod(this);
        C41659o c41659oM168701e = C41654j.m168701e(String.format(C8510b0.f27878K, params[0]));
        NBSRunnableInstrumentation.sufRunMethod(this);
        return c41659oM168701e;
    }

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: v, reason: merged with bridge method [inline-methods] */
    public void mo887o(C41659o result) {
        super.mo887o(result);
        InterfaceC26057a interfaceC26057a = this.f151168h;
        if (interfaceC26057a != null) {
            interfaceC26057a.onPostExecute(result);
        }
        this.f151168h = null;
    }

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: w, reason: merged with bridge method [inline-methods] */
    public void mo889q(Void... values) {
        super.mo889q(values);
        InterfaceC26057a interfaceC26057a = this.f151168h;
        if (interfaceC26057a != null) {
            interfaceC26057a.onUpdateProgress(values);
        }
    }
}
