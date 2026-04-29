package uk;

import com.chaoxing.android.log.C6335d;
import com.chaoxing.mobile.C8510b0;
import com.fanzhou.document.NamedInfo;
import com.fanzhou.task.InterfaceC26057a;
import com.fanzhou.task.MyAsyncTask;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.ArrayList;
import java.util.Iterator;
import p694jt.C35200b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: uk.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C40543b extends MyAsyncTask<Void, NamedInfo, C35200b> {

    /* renamed from: i */
    public static final String f147912i = "b";

    /* renamed from: h */
    public InterfaceC26057a f147913h;

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: p */
    public void mo888p() {
        InterfaceC26057a interfaceC26057a = this.f147913h;
        if (interfaceC26057a != null) {
            interfaceC26057a.onPreExecute();
        }
    }

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: t */
    public void mo890t(InterfaceC26057a asyncTaskListener) {
        this.f147913h = asyncTaskListener;
    }

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: e */
    public /* bridge */ /* synthetic */ C35200b mo886e(Void[] params) {
        NBSRunnableInstrumentation.preRunMethod(this);
        C35200b c35200bM164943u = m164943u(params);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return c35200bM164943u;
    }

    /* renamed from: u */
    public C35200b m164943u(Void... params) {
        NBSRunnableInstrumentation.preRunMethod(this);
        ArrayList arrayList = new ArrayList();
        String str = String.format(C8510b0.f27957y0, 1, 1000);
        C6335d.m22919d().mo22909i(f147912i, "" + str);
        C35200b c35200bM164940a = C40542a.m164940a(str, arrayList);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            mo889q((NamedInfo) it.next());
        }
        NBSRunnableInstrumentation.sufRunMethod(this);
        return c35200bM164940a;
    }

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: v, reason: merged with bridge method [inline-methods] */
    public void mo887o(C35200b result) {
        super.mo887o(result);
        InterfaceC26057a interfaceC26057a = this.f147913h;
        if (interfaceC26057a != null) {
            interfaceC26057a.onPostExecute(result);
        }
    }

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: w, reason: merged with bridge method [inline-methods] */
    public void mo889q(NamedInfo... values) {
        InterfaceC26057a interfaceC26057a;
        if (!m106460k() && (interfaceC26057a = this.f147913h) != null) {
            interfaceC26057a.onUpdateProgress(values[0]);
        }
    }
}
