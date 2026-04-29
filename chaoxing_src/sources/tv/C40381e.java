package tv;

import com.chaoxing.android.log.C6335d;
import com.fanzhou.bookstore.document.RssCataInfo;
import com.fanzhou.task.InterfaceC26057a;
import com.fanzhou.task.MyAsyncTask;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.Iterator;
import java.util.List;
import p1000uv.C40576d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: tv.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C40381e extends MyAsyncTask<String, RssCataInfo, Integer> {

    /* renamed from: i */
    public static final String f147138i = "e";

    /* renamed from: h */
    public InterfaceC26057a f147139h;

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: p */
    public void mo888p() {
        InterfaceC26057a interfaceC26057a = this.f147139h;
        if (interfaceC26057a != null) {
            interfaceC26057a.onPreExecute();
        }
    }

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: t */
    public void mo890t(InterfaceC26057a asyncTaskListener) {
        this.f147139h = asyncTaskListener;
    }

    public C40381e(InterfaceC26057a asyncTaskListener) {
        this.f147139h = asyncTaskListener;
    }

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: e */
    public /* bridge */ /* synthetic */ Integer mo886e(String[] params) {
        NBSRunnableInstrumentation.preRunMethod(this);
        Integer numM163990u = m163990u(params);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return numM163990u;
    }

    /* renamed from: u */
    public Integer m163990u(String... params) {
        NBSRunnableInstrumentation.preRunMethod(this);
        String str = params[0];
        C6335d.m22919d().mo22909i(f147138i, "" + str);
        List<RssCataInfo> listM165102a = C40576d.m165102a(str);
        if (listM165102a != null) {
            Iterator<RssCataInfo> it = listM165102a.iterator();
            while (it.hasNext()) {
                m106464s(it.next());
            }
            Integer numValueOf = Integer.valueOf(listM165102a.size());
            NBSRunnableInstrumentation.sufRunMethod(this);
            return numValueOf;
        }
        NBSRunnableInstrumentation.sufRunMethod(this);
        return 0;
    }

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: v, reason: merged with bridge method [inline-methods] */
    public void mo887o(Integer result) {
        super.mo887o(result);
        InterfaceC26057a interfaceC26057a = this.f147139h;
        if (interfaceC26057a != null) {
            interfaceC26057a.onPostExecute(result);
        }
    }

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: w, reason: merged with bridge method [inline-methods] */
    public void mo889q(RssCataInfo... values) {
        InterfaceC26057a interfaceC26057a;
        if (!m106460k() && (interfaceC26057a = this.f147139h) != null) {
            interfaceC26057a.onUpdateProgress(values[0]);
        }
    }
}
