package p626hg;

import android.content.Context;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.mobile.rss.NPChannelInfo;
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
/* renamed from: hg.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C33633a extends MyAsyncTask<String, RssChannelInfo, Boolean> {

    /* renamed from: l */
    public static final String f128491l = "a";

    /* renamed from: h */
    public Context f128492h;

    /* renamed from: i */
    public InterfaceC26057a f128493i;

    /* renamed from: j */
    public C41951d f128494j;

    /* renamed from: k */
    public C41663s f128495k;

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: p */
    public void mo888p() {
        InterfaceC26057a interfaceC26057a = this.f128493i;
        if (interfaceC26057a != null) {
            interfaceC26057a.onPreExecute();
        }
    }

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: t */
    public void mo890t(InterfaceC26057a asyncTaskListener) {
        this.f128493i = asyncTaskListener;
    }

    /* renamed from: y */
    public void m135986y(C41951d collectionsDao) {
        this.f128494j = collectionsDao;
    }

    public C33633a(Context context) {
        this.f128492h = context;
    }

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: e */
    public /* bridge */ /* synthetic */ Boolean mo886e(String[] params) {
        NBSRunnableInstrumentation.preRunMethod(this);
        Boolean boolM135983v = m135983v(params);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return boolM135983v;
    }

    /* renamed from: u */
    public final void m135982u(List<NPChannelInfo> npChannelList, List<RssChannelInfo> rssChannelList, int curPage) {
        Iterator<NPChannelInfo> it = npChannelList.iterator();
        while (it.hasNext()) {
            rssChannelList.add(C41651g.m168663b(it.next()));
        }
    }

    /* renamed from: v */
    public Boolean m135983v(String... params) {
        NBSRunnableInstrumentation.preRunMethod(this);
        String str = params[0];
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        C41663s c41663sM168706j = C41654j.m168706j(str, arrayList2);
        this.f128495k = c41663sM168706j;
        if (c41663sM168706j == null) {
            C6335d.m22919d().mo22909i(f128491l, "has no data");
            Boolean bool = Boolean.FALSE;
            NBSRunnableInstrumentation.sufRunMethod(this);
            return bool;
        }
        m135982u(arrayList2, arrayList, Integer.valueOf(params[1]).intValue());
        if (arrayList.size() > 0) {
            for (RssChannelInfo rssChannelInfo : arrayList) {
                C41951d c41951d = this.f128494j;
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
        InterfaceC26057a interfaceC26057a = this.f128493i;
        if (interfaceC26057a != null) {
            interfaceC26057a.onPostExecute(this.f128495k);
        }
        this.f128493i = null;
        this.f128492h = null;
    }

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: x, reason: merged with bridge method [inline-methods] */
    public void mo889q(RssChannelInfo... values) {
        InterfaceC26057a interfaceC26057a;
        if (!m106460k() && (interfaceC26057a = this.f128493i) != null) {
            interfaceC26057a.onUpdateProgress(values[0]);
        }
    }
}
