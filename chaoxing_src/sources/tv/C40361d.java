package tv;

import com.chaoxing.android.log.C6335d;
import com.fanzhou.bookstore.document.BookInfo;
import com.fanzhou.document.C25820b;
import com.fanzhou.task.InterfaceC26057a;
import com.fanzhou.task.MyAsyncTask;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.ArrayList;
import java.util.Iterator;
import p1000uv.C40576d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: tv.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C40361d extends MyAsyncTask<String, BookInfo, C25820b> {

    /* renamed from: i */
    public static final String f147136i = "d";

    /* renamed from: h */
    public InterfaceC26057a f147137h;

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: p */
    public void mo888p() {
        InterfaceC26057a interfaceC26057a = this.f147137h;
        if (interfaceC26057a != null) {
            interfaceC26057a.onPreExecute();
        }
    }

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: t */
    public void mo890t(InterfaceC26057a asyncTaskListener) {
        this.f147137h = asyncTaskListener;
    }

    public C40361d(InterfaceC26057a asyncTaskListener) {
        this.f147137h = asyncTaskListener;
    }

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: e */
    public /* bridge */ /* synthetic */ C25820b mo886e(String[] params) {
        NBSRunnableInstrumentation.preRunMethod(this);
        C25820b c25820bM163977u = m163977u(params);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return c25820bM163977u;
    }

    /* renamed from: u */
    public C25820b m163977u(String... params) {
        NBSRunnableInstrumentation.preRunMethod(this);
        String str = params[0];
        C6335d.m22919d().mo22909i(f147136i, "" + str);
        ArrayList arrayList = new ArrayList();
        C25820b c25820bM165105d = C40576d.m165105d(str, arrayList);
        if (arrayList.size() > 0) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                m106464s((BookInfo) it.next());
            }
        }
        NBSRunnableInstrumentation.sufRunMethod(this);
        return c25820bM165105d;
    }

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: v, reason: merged with bridge method [inline-methods] */
    public void mo887o(C25820b result) {
        super.mo887o(result);
        InterfaceC26057a interfaceC26057a = this.f147137h;
        if (interfaceC26057a != null) {
            interfaceC26057a.onPostExecute(result);
        }
    }

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: w, reason: merged with bridge method [inline-methods] */
    public void mo889q(BookInfo... values) {
        InterfaceC26057a interfaceC26057a;
        if (!m106460k() && (interfaceC26057a = this.f147137h) != null) {
            interfaceC26057a.onUpdateProgress(values[0]);
        }
    }
}
