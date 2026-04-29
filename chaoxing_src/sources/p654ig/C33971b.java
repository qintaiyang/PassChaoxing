package p654ig;

import android.content.Context;
import com.chaoxing.mobile.rss.RssChannelInfo;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.task.InterfaceC26057a;
import com.fanzhou.task.MyAsyncTask;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p1126yl.C41651g;
import p1126yl.C41654j;
import p1126yl.C41663s;
import p1161zl.C41951d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: ig.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C33971b extends MyAsyncTask<String, RssChannelInfo, Boolean> {

    /* renamed from: h */
    public Context f129440h;

    /* renamed from: i */
    public InterfaceC26057a f129441i;

    /* renamed from: j */
    public C41951d f129442j;

    /* renamed from: k */
    public C41663s f129443k;

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: p */
    public void mo888p() {
        InterfaceC26057a interfaceC26057a = this.f129441i;
        if (interfaceC26057a != null) {
            interfaceC26057a.onPreExecute();
        }
    }

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: t */
    public void mo890t(InterfaceC26057a asyncTaskListener) {
        this.f129441i = asyncTaskListener;
    }

    /* renamed from: y */
    public void m137230y(C41951d collectionsDao) {
        this.f129442j = collectionsDao;
    }

    public C33971b(Context context) {
        this.f129440h = context;
    }

    /* renamed from: u */
    private void m137226u(List<C33972c> videoChannelList, List<RssChannelInfo> rssChannelList) {
        Iterator<C33972c> it = videoChannelList.iterator();
        while (it.hasNext()) {
            rssChannelList.add(C41651g.m168675n(it.next()));
        }
    }

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: e */
    public /* bridge */ /* synthetic */ Boolean mo886e(String[] params) {
        NBSRunnableInstrumentation.preRunMethod(this);
        Boolean boolM137227v = m137227v(params);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return boolM137227v;
    }

    /* renamed from: v */
    public Boolean m137227v(String... params) {
        NBSRunnableInstrumentation.preRunMethod(this);
        String str = params[0];
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        C41663s c41663sM168719w = C41654j.m168719w(str, arrayList2);
        this.f129443k = c41663sM168719w;
        if (c41663sM168719w == null) {
            Boolean bool = Boolean.FALSE;
            NBSRunnableInstrumentation.sufRunMethod(this);
            return bool;
        }
        c41663sM168719w.m168787h(20);
        m137226u(arrayList2, arrayList);
        if (arrayList.size() > 0) {
            for (RssChannelInfo rssChannelInfo : arrayList) {
                C41951d c41951d = this.f129442j;
                if (c41951d != null) {
                    if (c41951d.m169881q(rssChannelInfo.getUuid(), AccountManager.m97946E().m97969F().getFid(), AccountManager.m97946E().m97969F().getUid()) != null) {
                        rssChannelInfo.setAddState(2);
                    } else {
                        rssChannelInfo.setAddState(0);
                    }
                }
                m106464s(rssChannelInfo);
            }
        }
        Boolean bool2 = Boolean.TRUE;
        NBSRunnableInstrumentation.sufRunMethod(this);
        return bool2;
    }

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: w, reason: merged with bridge method [inline-methods] */
    public void mo887o(Boolean result) {
        super.mo887o(result);
        InterfaceC26057a interfaceC26057a = this.f129441i;
        if (interfaceC26057a != null) {
            interfaceC26057a.onPostExecute(this.f129443k);
        }
        this.f129441i = null;
        this.f129440h = null;
    }

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: x, reason: merged with bridge method [inline-methods] */
    public void mo889q(RssChannelInfo... values) {
        InterfaceC26057a interfaceC26057a;
        if (!m106460k() && (interfaceC26057a = this.f129441i) != null) {
            interfaceC26057a.onUpdateProgress(values[0]);
        }
    }
}
