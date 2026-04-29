package p577fg;

import android.content.Context;
import com.chaoxing.mobile.C8510b0;
import com.chaoxing.mobile.rss.RssCataInfo;
import com.fanzhou.task.InterfaceC26057a;
import com.fanzhou.task.MyAsyncTask;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.ArrayList;
import p1126yl.C41654j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: fg.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C33057a extends MyAsyncTask<Void, RssCataInfo, Void> {

    /* renamed from: i */
    public static final String f127226i = "-1";

    /* renamed from: j */
    public static final String f127227j = "-2";

    /* renamed from: k */
    public static final String f127228k = "-3";

    /* renamed from: l */
    public static final String f127229l = "-4";

    /* renamed from: h */
    public InterfaceC26057a f127230h;

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: p */
    public void mo888p() {
        InterfaceC26057a interfaceC26057a = this.f127230h;
        if (interfaceC26057a != null) {
            interfaceC26057a.onPreExecute();
        }
    }

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: t */
    public void mo890t(InterfaceC26057a asyncTaskListener) {
        this.f127230h = asyncTaskListener;
    }

    public C33057a(Context context) {
    }

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: e */
    public /* bridge */ /* synthetic */ Void mo886e(Void[] params) {
        NBSRunnableInstrumentation.preRunMethod(this);
        Void voidM134316u = m134316u(params);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return voidM134316u;
    }

    /* renamed from: u */
    public Void m134316u(Void... params) {
        NBSRunnableInstrumentation.preRunMethod(this);
        ArrayList arrayList = new ArrayList();
        C41654j.m168714r(C8510b0.f27866E, arrayList);
        for (int i11 = 0; i11 < arrayList.size(); i11++) {
            m106464s((RssCataInfo) arrayList.get(i11));
        }
        NBSRunnableInstrumentation.sufRunMethod(this);
        return null;
    }

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: v, reason: merged with bridge method [inline-methods] */
    public void mo887o(Void result) {
        super.mo887o(result);
        InterfaceC26057a interfaceC26057a = this.f127230h;
        if (interfaceC26057a != null) {
            interfaceC26057a.onPostExecute(result);
        }
        this.f127230h = null;
    }

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: w, reason: merged with bridge method [inline-methods] */
    public void mo889q(RssCataInfo... values) {
        InterfaceC26057a interfaceC26057a;
        if (!m106460k() && (interfaceC26057a = this.f127230h) != null) {
            interfaceC26057a.onUpdateProgress(values[0]);
        }
    }
}
