package p577fg;

import android.content.Context;
import com.chaoxing.mobile.C8510b0;
import com.chaoxing.mobile.rss.RssChannelInfo;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.task.InterfaceC26057a;
import com.fanzhou.task.MyAsyncTask;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.ArrayList;
import p1126yl.C41654j;
import p1126yl.C41663s;
import p1161zl.C41951d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: fg.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C33058b extends MyAsyncTask<String, RssChannelInfo, Boolean> {

    /* renamed from: h */
    public Context f127231h;

    /* renamed from: i */
    public InterfaceC26057a f127232i;

    /* renamed from: j */
    public C41951d f127233j;

    /* renamed from: k */
    public int f127234k;

    /* renamed from: l */
    public C41663s f127235l;

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: p */
    public void mo888p() {
        InterfaceC26057a interfaceC26057a = this.f127232i;
        if (interfaceC26057a != null) {
            interfaceC26057a.onPreExecute();
        }
    }

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: t */
    public void mo890t(InterfaceC26057a asyncTaskListener) {
        this.f127232i = asyncTaskListener;
    }

    /* renamed from: x */
    public void m134322x(C41951d collectionsDao) {
        this.f127233j = collectionsDao;
    }

    public C33058b(Context context) {
        this.f127231h = context;
    }

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: e */
    public /* bridge */ /* synthetic */ Boolean mo886e(String[] params) {
        NBSRunnableInstrumentation.preRunMethod(this);
        Boolean boolM134319u = m134319u(params);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return boolM134319u;
    }

    /* renamed from: u */
    public Boolean m134319u(String... params) {
        NBSRunnableInstrumentation.preRunMethod(this);
        String str = params[0];
        ArrayList<RssChannelInfo> arrayList = new ArrayList();
        this.f127235l = new C41663s();
        int iM168716t = C41654j.m168716t(str, arrayList);
        this.f127234k = iM168716t;
        this.f127235l.m168789j(iM168716t);
        this.f127235l.m168787h(arrayList.size());
        for (RssChannelInfo rssChannelInfo : arrayList) {
            C41951d c41951d = this.f127233j;
            if (c41951d != null) {
                if (c41951d.m169881q(rssChannelInfo.getUuid(), AccountManager.m97946E().m97969F().getFid(), AccountManager.m97946E().m97969F().getUid()) != null) {
                    rssChannelInfo.setAddState(2);
                } else {
                    rssChannelInfo.setAddState(0);
                }
            }
            String logoUrl = rssChannelInfo.getLogoUrl();
            if (!C26117w.m106867s(logoUrl) && !C26117w.m106871w(logoUrl)) {
                rssChannelInfo.setLogoUrl(C8510b0.f27864D + logoUrl);
            }
            m106464s(rssChannelInfo);
        }
        Boolean bool = Boolean.TRUE;
        NBSRunnableInstrumentation.sufRunMethod(this);
        return bool;
    }

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: v, reason: merged with bridge method [inline-methods] */
    public void mo887o(Boolean result) {
        super.mo887o(result);
        InterfaceC26057a interfaceC26057a = this.f127232i;
        if (interfaceC26057a != null) {
            interfaceC26057a.onPostExecute(this.f127235l);
        }
        this.f127232i = null;
        this.f127231h = null;
    }

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: w, reason: merged with bridge method [inline-methods] */
    public void mo889q(RssChannelInfo... values) {
        InterfaceC26057a interfaceC26057a;
        if (!m106460k() && (interfaceC26057a = this.f127232i) != null) {
            interfaceC26057a.onUpdateProgress(values[0]);
        }
    }
}
