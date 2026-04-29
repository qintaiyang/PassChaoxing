package p1126yl;

import com.chaoxing.mobile.rss.RssChannelInfo;
import com.fanzhou.task.InterfaceC26057a;
import com.fanzhou.task.MyAsyncTask;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.ArrayList;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: yl.m */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C41657m extends MyAsyncTask<String, RssChannelInfo, Boolean> {

    /* renamed from: h */
    public InterfaceC26057a f151190h;

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: p */
    public void mo888p() {
        InterfaceC26057a interfaceC26057a = this.f151190h;
        if (interfaceC26057a != null) {
            interfaceC26057a.onPreExecute();
        }
    }

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: t */
    public void mo890t(InterfaceC26057a asyncTaskListener) {
        this.f151190h = asyncTaskListener;
    }

    public C41657m(InterfaceC26057a asyncTaskListener) {
        this.f151190h = asyncTaskListener;
    }

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: e */
    public /* bridge */ /* synthetic */ Boolean mo886e(String[] params) {
        NBSRunnableInstrumentation.preRunMethod(this);
        Boolean boolM168739u = m168739u(params);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return boolM168739u;
    }

    /* renamed from: u */
    public Boolean m168739u(String... params) {
        NBSRunnableInstrumentation.preRunMethod(this);
        ArrayList<RssChannelInfo> arrayList = new ArrayList();
        C41654j.m168712p(params[0], arrayList);
        if (arrayList.size() > 0) {
            for (RssChannelInfo rssChannelInfo : arrayList) {
                rssChannelInfo.setResourceType(2);
                m106464s(rssChannelInfo);
            }
            Boolean bool = Boolean.TRUE;
            NBSRunnableInstrumentation.sufRunMethod(this);
            return bool;
        }
        Boolean bool2 = Boolean.FALSE;
        NBSRunnableInstrumentation.sufRunMethod(this);
        return bool2;
    }

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: v, reason: merged with bridge method [inline-methods] */
    public void mo887o(Boolean result) {
        super.mo887o(result);
        InterfaceC26057a interfaceC26057a = this.f151190h;
        if (interfaceC26057a != null) {
            interfaceC26057a.onPostExecute(result);
        }
        this.f151190h = null;
    }

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: w, reason: merged with bridge method [inline-methods] */
    public void mo889q(RssChannelInfo... values) {
        InterfaceC26057a interfaceC26057a;
        if (!m106460k() && (interfaceC26057a = this.f151190h) != null) {
            interfaceC26057a.onUpdateProgress(values[0]);
        }
    }
}
