package p1126yl;

import android.content.Context;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.core.util.C6782k;
import com.chaoxing.mobile.rss.RssChannelItemInfo;
import com.chaoxing.mobile.rss.RssNewsDetailInfo;
import com.fanzhou.document.RssFavoriteInfo;
import com.fanzhou.task.InterfaceC26057a;
import com.fanzhou.task.MyAsyncTask;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import org.json.JSONException;
import p1161zl.C41952e;
import p1161zl.C41954g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: yl.n */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C41658n extends MyAsyncTask<RssChannelItemInfo, RssNewsDetailInfo, RssNewsDetailInfo> {

    /* renamed from: h */
    public InterfaceC26057a f151191h;

    /* renamed from: i */
    public C41954g f151192i;

    /* renamed from: j */
    public C41952e f151193j;

    /* renamed from: k */
    public boolean f151194k = false;

    /* renamed from: l */
    public boolean f151195l = true;

    /* renamed from: m */
    public final String f151196m = C41658n.class.getSimpleName();

    /* renamed from: A */
    public void m168742A(C41952e favoriteDao) {
        this.f151193j = favoriteDao;
    }

    /* renamed from: B */
    public void m168743B(boolean isLoadLocal) {
        this.f151195l = isLoadLocal;
    }

    /* renamed from: C */
    public void m168744C(C41954g siteDao) {
        this.f151192i = siteDao;
    }

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: p */
    public void mo888p() {
        InterfaceC26057a interfaceC26057a = this.f151191h;
        if (interfaceC26057a != null) {
            interfaceC26057a.onPreExecute();
        }
    }

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: t */
    public void mo890t(InterfaceC26057a asyncTaskListener) {
        this.f151191h = asyncTaskListener;
    }

    /* renamed from: v */
    public final RssNewsDetailInfo m168746v(RssChannelItemInfo itemInfo) {
        RssNewsDetailInfo rssNewsDetailInfoM168674m;
        RssFavoriteInfo rssFavoriteInfoM169898g;
        if (!this.f151195l) {
            return null;
        }
        C41952e c41952e = this.f151193j;
        if (c41952e != null && (rssFavoriteInfoM169898g = c41952e.m169898g(itemInfo.getId())) != null) {
            RssNewsDetailInfo rssNewsDetailInfoM168670i = C41651g.m168670i(rssFavoriteInfoM169898g);
            rssNewsDetailInfoM168670i.setFavorite(true);
            return rssNewsDetailInfoM168670i;
        }
        C41954g c41954g = this.f151192i;
        if (c41954g != null && (rssNewsDetailInfoM168674m = C41651g.m168674m(c41954g.m169921i(itemInfo.getId()))) != null) {
            rssNewsDetailInfoM168674m.setChnlUuid(itemInfo.getChnlUuid());
            if (rssNewsDetailInfoM168674m.getVersion() == 0) {
                if (!C6782k.m24737l(rssNewsDetailInfoM168674m.getArticle())) {
                    rssNewsDetailInfoM168674m.setFavorite(false);
                    return rssNewsDetailInfoM168674m;
                }
            } else if (!C6782k.m24737l(rssNewsDetailInfoM168674m.getArticle())) {
                rssNewsDetailInfoM168674m.setFavorite(false);
                return rssNewsDetailInfoM168674m;
            }
        }
        return null;
    }

    /* renamed from: w */
    public boolean m168747w() {
        return this.f151194k;
    }

    /* renamed from: z */
    public void m168750z(boolean isFavorite) {
        this.f151194k = isFavorite;
    }

    public C41658n(Context context) {
    }

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: e */
    public /* bridge */ /* synthetic */ RssNewsDetailInfo mo886e(RssChannelItemInfo[] params) {
        NBSRunnableInstrumentation.preRunMethod(this);
        RssNewsDetailInfo rssNewsDetailInfoM168745u = m168745u(params);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return rssNewsDetailInfoM168745u;
    }

    /* renamed from: u */
    public RssNewsDetailInfo m168745u(RssChannelItemInfo... params) {
        NBSRunnableInstrumentation.preRunMethod(this);
        RssChannelItemInfo rssChannelItemInfo = params[0];
        RssNewsDetailInfo rssNewsDetailInfoM168746v = m168746v(rssChannelItemInfo);
        if (rssNewsDetailInfoM168746v != null) {
            rssNewsDetailInfoM168746v.setResourceType(rssChannelItemInfo.getResourceType());
            NBSRunnableInstrumentation.sufRunMethod(this);
            return rssNewsDetailInfoM168746v;
        }
        String link = rssChannelItemInfo.getLink();
        if (C6782k.m24737l(link)) {
            if (rssChannelItemInfo.getResourceType() == 2) {
                try {
                    if (C41654j.m168720x(rssChannelItemInfo)) {
                        link = rssChannelItemInfo.getLink();
                    }
                } catch (JSONException e11) {
                    e11.printStackTrace();
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return null;
                }
            } else {
                try {
                    if (C41654j.m168721y(rssChannelItemInfo)) {
                        link = rssChannelItemInfo.getLink();
                    }
                } catch (JSONException e12) {
                    e12.printStackTrace();
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return null;
                }
            }
        }
        if (C6782k.m24737l(link)) {
            NBSRunnableInstrumentation.sufRunMethod(this);
            return null;
        }
        C6335d.m22919d().mo22909i(this.f151196m, "article load url:" + link);
        RssNewsDetailInfo rssNewsDetailInfoM168708l = C41654j.m168708l(rssChannelItemInfo, link);
        if (this.f151192i != null) {
            this.f151192i.m169926n(C41651g.m168672k(rssNewsDetailInfoM168708l));
        }
        NBSRunnableInstrumentation.sufRunMethod(this);
        return rssNewsDetailInfoM168708l;
    }

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: x, reason: merged with bridge method [inline-methods] */
    public void mo887o(RssNewsDetailInfo result) {
        super.mo887o(result);
        if (this.f151191h != null) {
            if (result != null && !C6782k.m24737l(result.getArticle())) {
                this.f151191h.onPostExecute(result);
            } else {
                this.f151191h.onPostExecute(null);
            }
        }
        this.f151191h = null;
    }

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: y, reason: merged with bridge method [inline-methods] */
    public void mo889q(RssNewsDetailInfo... values) {
        m106460k();
    }
}
