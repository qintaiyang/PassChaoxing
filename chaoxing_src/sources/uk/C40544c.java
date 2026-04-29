package uk;

import com.chaoxing.mobile.opencourse.OpenCourseRecommendInfo;
import com.fanzhou.task.InterfaceC26057a;
import com.fanzhou.task.MyAsyncTask;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.ArrayList;
import java.util.Iterator;
import p694jt.C35200b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: uk.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C40544c extends MyAsyncTask<String, OpenCourseRecommendInfo, C35200b> {

    /* renamed from: h */
    public InterfaceC26057a f147914h;

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: p */
    public void mo888p() {
        InterfaceC26057a interfaceC26057a = this.f147914h;
        if (interfaceC26057a != null) {
            interfaceC26057a.onPreExecute();
        }
    }

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: t */
    public void mo890t(InterfaceC26057a asyncTaskListener) {
        this.f147914h = asyncTaskListener;
    }

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: e */
    public /* bridge */ /* synthetic */ C35200b mo886e(String[] params) {
        NBSRunnableInstrumentation.preRunMethod(this);
        C35200b c35200bM164946u = m164946u(params);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return c35200bM164946u;
    }

    /* renamed from: u */
    public C35200b m164946u(String... params) {
        NBSRunnableInstrumentation.preRunMethod(this);
        ArrayList arrayList = new ArrayList();
        C35200b c35200bM164941b = C40542a.m164941b(params[0], arrayList);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            mo889q((OpenCourseRecommendInfo) it.next());
        }
        NBSRunnableInstrumentation.sufRunMethod(this);
        return c35200bM164941b;
    }

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: v, reason: merged with bridge method [inline-methods] */
    public void mo887o(C35200b result) {
        super.mo887o(result);
        InterfaceC26057a interfaceC26057a = this.f147914h;
        if (interfaceC26057a != null) {
            interfaceC26057a.onPostExecute(result);
        }
    }

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: w, reason: merged with bridge method [inline-methods] */
    public void mo889q(OpenCourseRecommendInfo... values) {
        InterfaceC26057a interfaceC26057a;
        if (!m106460k() && (interfaceC26057a = this.f147914h) != null) {
            interfaceC26057a.onUpdateProgress(values[0]);
        }
    }
}
