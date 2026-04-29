package tv;

import com.fanzhou.bookstore.document.C25733b;
import com.fanzhou.task.InterfaceC26057a;
import com.fanzhou.task.MyAsyncTask;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.ArrayList;
import java.util.Iterator;
import p1000uv.C40576d;
import p932rv.C39619a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: tv.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C40358a extends MyAsyncTask<Void, C25733b, Boolean> {

    /* renamed from: h */
    public InterfaceC26057a f147118h;

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: p */
    public void mo888p() {
        InterfaceC26057a interfaceC26057a = this.f147118h;
        if (interfaceC26057a != null) {
            interfaceC26057a.onPreExecute();
        }
    }

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: t */
    public void mo890t(InterfaceC26057a asyncTaskListener) {
        this.f147118h = asyncTaskListener;
    }

    public C40358a(InterfaceC26057a asyncTaskListener) {
        this.f147118h = asyncTaskListener;
    }

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: e */
    public /* bridge */ /* synthetic */ Boolean mo886e(Void[] params) {
        NBSRunnableInstrumentation.preRunMethod(this);
        Boolean boolM163964u = m163964u(params);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return boolM163964u;
    }

    /* renamed from: u */
    public Boolean m163964u(Void... params) {
        NBSRunnableInstrumentation.preRunMethod(this);
        ArrayList arrayList = new ArrayList();
        boolean zM165103b = C40576d.m165103b(C39619a.f143819c, arrayList);
        if (zM165103b && arrayList.size() > 0) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                m106464s((C25733b) it.next());
            }
        }
        Boolean boolValueOf = Boolean.valueOf(zM165103b);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return boolValueOf;
    }

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: v, reason: merged with bridge method [inline-methods] */
    public void mo887o(Boolean result) {
        super.mo887o(result);
        InterfaceC26057a interfaceC26057a = this.f147118h;
        if (interfaceC26057a != null) {
            interfaceC26057a.onPostExecute(result);
        }
    }

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: w, reason: merged with bridge method [inline-methods] */
    public void mo889q(C25733b... values) {
        InterfaceC26057a interfaceC26057a;
        if (!m106460k() && (interfaceC26057a = this.f147118h) != null) {
            interfaceC26057a.onUpdateProgress(values[0]);
        }
    }
}
