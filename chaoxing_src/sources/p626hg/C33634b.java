package p626hg;

import com.chaoxing.android.log.C6335d;
import com.chaoxing.mobile.rss.NPAreaInfo;
import com.fanzhou.task.InterfaceC26057a;
import com.fanzhou.task.MyAsyncTask;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.ArrayList;
import java.util.List;
import p1126yl.C41654j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: hg.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C33634b extends MyAsyncTask<String, Void, List<NPAreaInfo>> {

    /* renamed from: j */
    public static final String f128496j = "b";

    /* renamed from: h */
    public int f128497h = 0;

    /* renamed from: i */
    public InterfaceC26057a f128498i;

    public C33634b(InterfaceC26057a asyncTaskListener) {
        this.f128498i = asyncTaskListener;
    }

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: e */
    public /* bridge */ /* synthetic */ List<NPAreaInfo> mo886e(String[] params) {
        NBSRunnableInstrumentation.preRunMethod(this);
        List<NPAreaInfo> listM135987u = m135987u(params);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return listM135987u;
    }

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: p */
    public void mo888p() {
        super.mo888p();
    }

    /* renamed from: u */
    public List<NPAreaInfo> m135987u(String... params) {
        NBSRunnableInstrumentation.preRunMethod(this);
        ArrayList arrayList = new ArrayList();
        int iM168703g = C41654j.m168703g(params[0], arrayList);
        this.f128497h = iM168703g;
        if (iM168703g == 0) {
            C6335d.m22919d().mo22909i(f128496j, "has no data");
            NBSRunnableInstrumentation.sufRunMethod(this);
            return null;
        }
        C6335d.m22919d().mo22909i(f128496j, "NP locations number : " + this.f128497h);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return arrayList;
    }

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: v, reason: merged with bridge method [inline-methods] */
    public void mo887o(List<NPAreaInfo> result) {
        super.mo887o(result);
        this.f128498i.onPostExecute(result);
    }
}
