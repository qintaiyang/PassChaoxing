package p1126yl;

import android.content.Context;
import com.chaoxing.mobile.rss.NPSiteInfo;
import com.chaoxing.mobile.rss.RssChannelItemInfo;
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
/* renamed from: yl.l */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C41656l extends MyAsyncTask<String, RssChannelItemInfo, Void> {

    /* renamed from: h */
    public Context f151184h;

    /* renamed from: i */
    public InterfaceC26057a f151185i;

    /* renamed from: j */
    public C41954g f151186j;

    /* renamed from: k */
    public C41663s f151187k;

    /* renamed from: l */
    public int f151188l = 1;

    /* renamed from: m */
    public boolean f151189m;

    /* renamed from: u */
    private boolean m168732u(String url, String site) {
        ArrayList<RssChannelItemInfo> arrayList = new ArrayList();
        this.f151187k = C41654j.m168704h(url, arrayList);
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
            if (this.f151186j != null) {
                NPSiteInfo nPSiteInfoM168664c = C41651g.m168664c(rssChannelItemInfo);
                if (!this.f151186j.m169917d(nPSiteInfoM168664c.getId())) {
                    this.f151186j.m169925m(nPSiteInfoM168664c);
                }
            }
        }
        arrayList.clear();
        return true;
    }

    /* renamed from: A */
    public void m168733A(C41954g siteDao) {
        this.f151186j = siteDao;
    }

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: p */
    public void mo888p() {
        InterfaceC26057a interfaceC26057a = this.f151185i;
        if (interfaceC26057a != null) {
            interfaceC26057a.onPreExecute();
        }
        this.f151189m = C33960f.m137136l(this.f151184h);
    }

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: t */
    public void mo890t(InterfaceC26057a asyncTaskListener) {
        this.f151185i = asyncTaskListener;
    }

    /* renamed from: w */
    public int m168735w() {
        return this.f151188l;
    }

    /* renamed from: z */
    public void m168738z(int pageNo) {
        this.f151188l = pageNo;
    }

    public C41656l(Context context) {
        this.f151184h = context;
    }

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: e */
    public /* bridge */ /* synthetic */ Void mo886e(String[] params) {
        NBSRunnableInstrumentation.preRunMethod(this);
        Void voidM168734v = m168734v(params);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return voidM168734v;
    }

    /* renamed from: v */
    public Void m168734v(String... params) {
        String str;
        NBSRunnableInstrumentation.preRunMethod(this);
        String str2 = params[0];
        if (params.length > 1) {
            str = params[1];
        } else {
            str = "";
        }
        if (this.f151189m) {
            m168732u(str2, str);
        }
        NBSRunnableInstrumentation.sufRunMethod(this);
        return null;
    }

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: x, reason: merged with bridge method [inline-methods] */
    public void mo887o(Void result) {
        super.mo887o(result);
        InterfaceC26057a interfaceC26057a = this.f151185i;
        if (interfaceC26057a != null) {
            interfaceC26057a.onPostExecute(this.f151187k);
        }
        this.f151184h = null;
        this.f151185i = null;
    }

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: y, reason: merged with bridge method [inline-methods] */
    public void mo889q(RssChannelItemInfo... values) {
        InterfaceC26057a interfaceC26057a;
        if (!m106460k() && (interfaceC26057a = this.f151185i) != null) {
            interfaceC26057a.onUpdateProgress(values[0]);
        }
    }
}
