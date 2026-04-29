package p577fg;

import android.content.Context;
import com.chaoxing.mobile.C8510b0;
import com.chaoxing.mobile.IResourceInfo;
import com.chaoxing.mobile.app.AppInfo;
import com.chaoxing.mobile.rss.RssChannelInfo;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.task.InterfaceC26057a;
import com.fanzhou.task.MyAsyncTask;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.ArrayList;
import me.C37736a;
import p1126yl.C41654j;
import p1126yl.C41663s;
import p1161zl.C41951d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: fg.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C33059c extends MyAsyncTask<String, IResourceInfo, Void> {

    /* renamed from: h */
    public Context f127236h;

    /* renamed from: i */
    public InterfaceC26057a f127237i;

    /* renamed from: j */
    public C41951d f127238j;

    /* renamed from: k */
    public int f127239k;

    /* renamed from: l */
    public C41663s f127240l;

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: p */
    public void mo888p() {
        InterfaceC26057a interfaceC26057a = this.f127237i;
        if (interfaceC26057a != null) {
            interfaceC26057a.onPreExecute();
        }
    }

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: t */
    public void mo890t(InterfaceC26057a asyncTaskListener) {
        this.f127237i = asyncTaskListener;
    }

    /* renamed from: v */
    public C41951d m134324v() {
        return this.f127238j;
    }

    /* renamed from: y */
    public void m134327y(C41951d collectionsDao) {
        this.f127238j = collectionsDao;
    }

    public C33059c(Context context) {
        this.f127236h = context;
    }

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: e */
    public /* bridge */ /* synthetic */ Void mo886e(String[] params) throws NumberFormatException {
        NBSRunnableInstrumentation.preRunMethod(this);
        Void voidM134323u = m134323u(params);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return voidM134323u;
    }

    /* renamed from: u */
    public Void m134323u(String... params) throws NumberFormatException {
        NBSRunnableInstrumentation.preRunMethod(this);
        String str = params[0];
        int i11 = Integer.parseInt(params[1]);
        int i12 = Integer.parseInt(params[2]);
        ArrayList arrayList = new ArrayList();
        this.f127239k = C41654j.m168713q(str, arrayList, i11, i12);
        C41663s c41663s = new C41663s();
        this.f127240l = c41663s;
        c41663s.m168789j(this.f127239k);
        this.f127240l.m168787h(arrayList.size());
        for (int i13 = 0; i13 < arrayList.size(); i13++) {
            IResourceInfo iResourceInfo = (IResourceInfo) arrayList.get(i13);
            C41951d c41951d = this.f127238j;
            if (c41951d != null) {
                if (iResourceInfo instanceof RssChannelInfo) {
                    RssChannelInfo rssChannelInfo = (RssChannelInfo) iResourceInfo;
                    if (c41951d.m169881q(rssChannelInfo.getUuid(), AccountManager.m97946E().m97969F().getFid(), AccountManager.m97946E().m97969F().getUid()) != null) {
                        rssChannelInfo.setAddState(2);
                    } else {
                        rssChannelInfo.setAddState(0);
                    }
                    String logoUrl = rssChannelInfo.getLogoUrl();
                    if (!C26117w.m106867s(logoUrl) && !C26117w.m106871w(logoUrl)) {
                        rssChannelInfo.setLogoUrl(C8510b0.f27864D + logoUrl);
                    }
                } else if (iResourceInfo instanceof AppInfo) {
                    AppInfo appInfo = (AppInfo) iResourceInfo;
                    if (!C26117w.m106865q(appInfo.getCataId())) {
                        if (C37736a.m155211o(this.f127236h, appInfo.getCataId()).m155222r(appInfo.getAid(), AccountManager.m97946E().m97969F().getUid(), AccountManager.m97946E().m97969F().getFid())) {
                            appInfo.setAdded(true);
                        } else {
                            appInfo.setAdded(false);
                        }
                    }
                }
            }
            m106464s(iResourceInfo);
        }
        NBSRunnableInstrumentation.sufRunMethod(this);
        return null;
    }

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: w, reason: merged with bridge method [inline-methods] */
    public void mo887o(Void result) {
        super.mo887o(result);
        InterfaceC26057a interfaceC26057a = this.f127237i;
        if (interfaceC26057a != null) {
            interfaceC26057a.onPostExecute(this.f127240l);
        }
        this.f127237i = null;
    }

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: x, reason: merged with bridge method [inline-methods] */
    public void mo889q(IResourceInfo... values) {
        InterfaceC26057a interfaceC26057a;
        if (!m106460k() && (interfaceC26057a = this.f127237i) != null) {
            interfaceC26057a.onUpdateProgress(values[0]);
        }
    }
}
