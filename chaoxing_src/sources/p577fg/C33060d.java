package p577fg;

import android.content.Context;
import com.chaoxing.mobile.rss.RssCataInfo;
import com.fanzhou.task.InterfaceC26057a;
import com.fanzhou.task.MyAsyncTask;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.ArrayList;
import java.util.Iterator;
import p1126yl.C41654j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: fg.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C33060d extends MyAsyncTask<String, RssCataInfo, Void> {

    /* renamed from: h */
    public InterfaceC26057a f127241h;

    public C33060d(Context context) {
    }

    public C33060d() {
    }

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: p */
    public void mo888p() {
        InterfaceC26057a interfaceC26057a = this.f127241h;
        if (interfaceC26057a != null) {
            interfaceC26057a.onPreExecute();
        }
    }

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: t */
    public void mo890t(InterfaceC26057a asyncTaskListener) {
        this.f127241h = asyncTaskListener;
    }

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: e */
    public /* bridge */ /* synthetic */ Void mo886e(String[] params) {
        NBSRunnableInstrumentation.preRunMethod(this);
        Void voidM134328u = m134328u(params);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return voidM134328u;
    }

    /* renamed from: u */
    public Void m134328u(String... params) {
        NBSRunnableInstrumentation.preRunMethod(this);
        String str = params[0];
        if (str == null) {
            NBSRunnableInstrumentation.sufRunMethod(this);
            return null;
        }
        ArrayList arrayList = new ArrayList();
        C41654j.m168714r(str, arrayList);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            m106464s((RssCataInfo) it.next());
        }
        NBSRunnableInstrumentation.sufRunMethod(this);
        return null;
    }

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: v, reason: merged with bridge method [inline-methods] */
    public void mo887o(Void result) {
        super.mo887o(result);
        InterfaceC26057a interfaceC26057a = this.f127241h;
        if (interfaceC26057a != null) {
            interfaceC26057a.onPostExecute(result);
        }
        this.f127241h = null;
    }

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: w, reason: merged with bridge method [inline-methods] */
    public void mo889q(RssCataInfo... values) {
        InterfaceC26057a interfaceC26057a;
        if (!m106460k() && (interfaceC26057a = this.f127241h) != null) {
            interfaceC26057a.onUpdateProgress(values[0]);
        }
    }
}
