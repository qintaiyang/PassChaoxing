package p1126yl;

import android.content.Context;
import com.chaoxing.mobile.rss.RssChannelItemInfo;
import com.chaoxing.mobile.rss.RssSiteInfo;
import com.fanzhou.task.InterfaceC26057a;
import com.fanzhou.task.MyAsyncTask;
import com.fanzhou.util.C26115u;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import ie.C33960f;
import java.util.ArrayList;
import p1161zl.C41954g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: yl.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C41649e extends MyAsyncTask<String, RssChannelItemInfo, Void> {

    /* renamed from: h */
    public Context f151162h;

    /* renamed from: i */
    public InterfaceC26057a f151163i;

    /* renamed from: j */
    public C41954g f151164j;

    /* renamed from: k */
    public C41663s f151165k;

    /* renamed from: l */
    public int f151166l = 1;

    /* renamed from: m */
    public boolean f151167m;

    /* renamed from: A */
    public void m168652A(C41954g siteDao) {
        this.f151164j = siteDao;
    }

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: p */
    public void mo888p() {
        InterfaceC26057a interfaceC26057a = this.f151163i;
        if (interfaceC26057a != null) {
            interfaceC26057a.onPreExecute();
        }
        this.f151167m = C33960f.m137136l(this.f151162h);
    }

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: t */
    public void mo890t(InterfaceC26057a asyncTaskListener) {
        this.f151163i = asyncTaskListener;
    }

    /* renamed from: u */
    public final boolean m168653u(String url, String site) {
        ArrayList<RssChannelItemInfo> arrayList = new ArrayList();
        this.f151165k = C41654j.m168715s(url, arrayList);
        if (arrayList.size() == 0) {
            return false;
        }
        for (RssChannelItemInfo rssChannelItemInfo : arrayList) {
            if (m106460k()) {
                return false;
            }
            if (C26115u.m106829l(rssChannelItemInfo.getSource())) {
                rssChannelItemInfo.setSource(site);
            }
            rssChannelItemInfo.setVersion(1);
            m106464s(rssChannelItemInfo);
            if (this.f151164j != null) {
                RssSiteInfo rssSiteInfoM168665d = C41651g.m168665d(rssChannelItemInfo);
                if (!this.f151164j.m169917d(rssSiteInfoM168665d.getId())) {
                    this.f151164j.m169925m(rssSiteInfoM168665d);
                }
            }
        }
        arrayList.clear();
        return true;
    }

    /* renamed from: w */
    public int m168655w() {
        return this.f151166l;
    }

    /* renamed from: z */
    public void m168658z(int pageNo) {
        this.f151166l = pageNo;
    }

    public C41649e(Context context) {
        this.f151162h = context;
    }

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: e */
    public /* bridge */ /* synthetic */ Void mo886e(String[] params) {
        NBSRunnableInstrumentation.preRunMethod(this);
        Void voidM168654v = m168654v(params);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return voidM168654v;
    }

    /* renamed from: v */
    public Void m168654v(String... params) {
        String str;
        NBSRunnableInstrumentation.preRunMethod(this);
        String str2 = params[0];
        if (params.length > 1) {
            str = params[1];
        } else {
            str = "";
        }
        if (this.f151167m) {
            m168653u(str2, str);
        }
        NBSRunnableInstrumentation.sufRunMethod(this);
        return null;
    }

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: x, reason: merged with bridge method [inline-methods] */
    public void mo887o(Void result) {
        super.mo887o(result);
        InterfaceC26057a interfaceC26057a = this.f151163i;
        if (interfaceC26057a != null) {
            interfaceC26057a.onPostExecute(this.f151165k);
        }
        this.f151162h = null;
        this.f151163i = null;
    }

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: y, reason: merged with bridge method [inline-methods] */
    public void mo889q(RssChannelItemInfo... values) {
        InterfaceC26057a interfaceC26057a;
        if (!m106460k() && (interfaceC26057a = this.f151163i) != null) {
            interfaceC26057a.onUpdateProgress(values[0]);
        }
    }
}
