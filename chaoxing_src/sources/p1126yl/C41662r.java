package p1126yl;

import com.chaoxing.mobile.rss.RssChannelItemInfo;
import com.chaoxing.mobile.rss.RssNewsDetailInfo;
import com.chaoxing.mobile.rss.RssSiteInfo;
import com.fanzhou.task.InterfaceC26057a;
import com.fanzhou.task.MyAsyncTask;
import com.fanzhou.util.C26115u;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.ArrayList;
import org.json.JSONException;
import p1161zl.C41954g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: yl.r */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C41662r extends MyAsyncTask<String, Object, Boolean> {

    /* renamed from: h */
    public C41954g f151220h;

    /* renamed from: i */
    public InterfaceC26057a f151221i;

    /* renamed from: j */
    public boolean f151222j = false;

    /* renamed from: k */
    public boolean f151223k = false;

    /* renamed from: l */
    public boolean f151224l = false;

    /* renamed from: u */
    public Boolean m168774u(String... params) throws NumberFormatException {
        NBSRunnableInstrumentation.preRunMethod(this);
        if (this.f151222j) {
            m106464s(-1);
            Boolean bool = Boolean.FALSE;
            NBSRunnableInstrumentation.sufRunMethod(this);
            return bool;
        }
        String str = params[0];
        int i11 = Integer.parseInt(params[1]);
        ArrayList<RssChannelItemInfo> arrayList = new ArrayList();
        if (i11 == 2) {
            C41654j.m168704h(str, arrayList);
        } else {
            C41654j.m168715s(str, arrayList);
        }
        int size = arrayList.size();
        int i12 = 0;
        for (RssChannelItemInfo rssChannelItemInfo : arrayList) {
            if (this.f151222j) {
                m106464s(-1);
                Boolean bool2 = Boolean.FALSE;
                NBSRunnableInstrumentation.sufRunMethod(this);
                return bool2;
            }
            m106464s(rssChannelItemInfo);
            RssSiteInfo rssSiteInfoM169921i = this.f151220h.m169921i(rssChannelItemInfo.getId());
            if (rssSiteInfoM169921i == null || rssSiteInfoM169921i.getArticle() == null) {
                String link = rssChannelItemInfo.getLink();
                if (C26115u.m106829l(link)) {
                    if (rssChannelItemInfo.getResourceType() == 2) {
                        try {
                            if (C41654j.m168720x(rssChannelItemInfo)) {
                                link = rssChannelItemInfo.getLink();
                            }
                        } catch (JSONException e11) {
                            e11.printStackTrace();
                            Boolean bool3 = Boolean.FALSE;
                            NBSRunnableInstrumentation.sufRunMethod(this);
                            return bool3;
                        }
                    } else {
                        try {
                            if (C41654j.m168721y(rssChannelItemInfo)) {
                                link = rssChannelItemInfo.getLink();
                            }
                        } catch (JSONException e12) {
                            e12.printStackTrace();
                            Boolean bool4 = Boolean.FALSE;
                            NBSRunnableInstrumentation.sufRunMethod(this);
                            return bool4;
                        }
                    }
                }
                if (C26115u.m106829l(link)) {
                    Boolean bool5 = Boolean.FALSE;
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return bool5;
                }
                RssNewsDetailInfo rssNewsDetailInfoM168708l = C41654j.m168708l(rssChannelItemInfo, link);
                if (this.f151220h != null) {
                    this.f151220h.m169926n(C41651g.m168672k(rssNewsDetailInfoM168708l));
                }
                i12++;
                m106464s(Integer.valueOf((i12 * 100) / size));
            } else {
                size--;
                if (i12 > 0) {
                    m106464s(Integer.valueOf((i12 * 100) / size));
                }
            }
        }
        if (i12 != 0) {
            Boolean bool6 = Boolean.TRUE;
            NBSRunnableInstrumentation.sufRunMethod(this);
            return bool6;
        }
        m106464s(100);
        Boolean bool7 = Boolean.FALSE;
        NBSRunnableInstrumentation.sufRunMethod(this);
        return bool7;
    }

    /* renamed from: A */
    public void m168772A(boolean stop) {
        this.f151222j = stop;
    }

    /* renamed from: B */
    public void m168773B(boolean stopDowning) {
        this.f151224l = stopDowning;
    }

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: p */
    public void mo888p() {
        InterfaceC26057a interfaceC26057a = this.f151221i;
        if (interfaceC26057a != null) {
            interfaceC26057a.onPreExecute();
        }
    }

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: q */
    public void mo889q(Object... values) {
        InterfaceC26057a interfaceC26057a = this.f151221i;
        if (interfaceC26057a != null) {
            interfaceC26057a.onUpdateProgress(values[0]);
        }
    }

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: t */
    public void mo890t(InterfaceC26057a listener) {
        this.f151221i = listener;
    }

    /* renamed from: v */
    public boolean m168775v() {
        return this.f151223k;
    }

    /* renamed from: w */
    public boolean m168776w() {
        return this.f151222j;
    }

    /* renamed from: x */
    public boolean m168777x() {
        return this.f151224l;
    }

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: y, reason: merged with bridge method [inline-methods] */
    public void mo887o(Boolean result) {
        InterfaceC26057a interfaceC26057a = this.f151221i;
        if (interfaceC26057a != null) {
            interfaceC26057a.onPostExecute(result);
        }
        this.f151221i = null;
    }

    /* renamed from: z */
    public void m168779z(boolean b11) {
        this.f151223k = b11;
    }

    public C41662r(C41954g siteDao) {
        this.f151220h = siteDao;
    }

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: e */
    public /* bridge */ /* synthetic */ Boolean mo886e(String[] params) throws NumberFormatException {
        NBSRunnableInstrumentation.preRunMethod(this);
        Boolean boolM168774u = m168774u(params);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return boolM168774u;
    }

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: m */
    public void mo93270m() {
        super.mo93270m();
        this.f151221i = null;
    }
}
