package tv;

import com.fanzhou.bookstore.document.C25733b;
import com.fanzhou.task.InterfaceC26057a;
import com.fanzhou.task.MyAsyncTask;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import p1000uv.C40576d;
import p932rv.C39619a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: tv.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C40383g extends MyAsyncTask<Void, Void, C25733b> {

    /* renamed from: h */
    public InterfaceC26057a f147142h;

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: p */
    public void mo888p() {
        InterfaceC26057a interfaceC26057a = this.f147142h;
        if (interfaceC26057a != null) {
            interfaceC26057a.onPreExecute();
        }
    }

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: t */
    public void mo890t(InterfaceC26057a asyncTaskListener) {
        this.f147142h = asyncTaskListener;
    }

    public C40383g(InterfaceC26057a asyncTaskListener) {
        this.f147142h = asyncTaskListener;
    }

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: e */
    public /* bridge */ /* synthetic */ C25733b mo886e(Void[] params) {
        NBSRunnableInstrumentation.preRunMethod(this);
        C25733b c25733bM163998u = m163998u(params);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return c25733bM163998u;
    }

    /* renamed from: u */
    public C25733b m163998u(Void... params) {
        NBSRunnableInstrumentation.preRunMethod(this);
        C25733b c25733b = new C25733b();
        if (C40576d.m165104c(C39619a.f143818b, c25733b)) {
            NBSRunnableInstrumentation.sufRunMethod(this);
            return c25733b;
        }
        NBSRunnableInstrumentation.sufRunMethod(this);
        return null;
    }

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: v, reason: merged with bridge method [inline-methods] */
    public void mo887o(C25733b result) {
        super.mo887o(result);
        InterfaceC26057a interfaceC26057a = this.f147142h;
        if (interfaceC26057a != null) {
            interfaceC26057a.onPostExecute(result);
        }
    }

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: w, reason: merged with bridge method [inline-methods] */
    public void mo889q(Void... values) {
        InterfaceC26057a interfaceC26057a;
        if (!m106460k() && (interfaceC26057a = this.f147142h) != null) {
            interfaceC26057a.onUpdateProgress(values[0]);
        }
    }
}
