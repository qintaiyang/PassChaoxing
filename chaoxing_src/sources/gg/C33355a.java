package gg;

import android.content.Context;
import com.chaoxing.mobile.rss.RssChannelInfo;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.video.document.AudioChannelInfo;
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
/* renamed from: gg.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C33355a extends MyAsyncTask<String, RssChannelInfo, Boolean> {

    /* renamed from: h */
    public Context f127920h;

    /* renamed from: i */
    public InterfaceC26057a f127921i;

    /* renamed from: j */
    public C41951d f127922j;

    /* renamed from: k */
    public C41663s f127923k;

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: p */
    public void mo888p() {
        InterfaceC26057a interfaceC26057a = this.f127921i;
        if (interfaceC26057a != null) {
            interfaceC26057a.onPreExecute();
        }
    }

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: t */
    public void mo890t(InterfaceC26057a asyncTaskListener) {
        this.f127921i = asyncTaskListener;
    }

    /* renamed from: y */
    public void m135187y(C41951d collectionsDao) {
        this.f127922j = collectionsDao;
    }

    public C33355a(Context context) {
        this.f127920h = context;
    }

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: e */
    public /* bridge */ /* synthetic */ Boolean mo886e(String[] params) {
        NBSRunnableInstrumentation.preRunMethod(this);
        Boolean boolM135184v = m135184v(params);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return boolM135184v;
    }

    /* renamed from: u */
    public final void m135183u(List<AudioChannelInfo> audioChannelList, List<RssChannelInfo> rssChannelList) {
        Iterator<AudioChannelInfo> it = audioChannelList.iterator();
        while (it.hasNext()) {
            rssChannelList.add(C41651g.m168662a(it.next()));
        }
    }

    /* renamed from: v */
    public Boolean m135184v(String... params) {
        NBSRunnableInstrumentation.preRunMethod(this);
        String str = params[0];
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        C41663s c41663sM168699c = C41654j.m168699c(str, arrayList2);
        this.f127923k = c41663sM168699c;
        if (c41663sM168699c == null) {
            Boolean bool = Boolean.FALSE;
            NBSRunnableInstrumentation.sufRunMethod(this);
            return bool;
        }
        c41663sM168699c.m168787h(20);
        m135183u(arrayList2, arrayList);
        if (arrayList.size() > 0) {
            for (RssChannelInfo rssChannelInfo : arrayList) {
                C41951d c41951d = this.f127922j;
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
        InterfaceC26057a interfaceC26057a = this.f127921i;
        if (interfaceC26057a != null) {
            interfaceC26057a.onPostExecute(this.f127923k);
        }
        this.f127921i = null;
        this.f127920h = null;
    }

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: x, reason: merged with bridge method [inline-methods] */
    public void mo889q(RssChannelInfo... values) {
        InterfaceC26057a interfaceC26057a;
        if (!m106460k() && (interfaceC26057a = this.f127921i) != null) {
            interfaceC26057a.onUpdateProgress(values[0]);
        }
    }
}
