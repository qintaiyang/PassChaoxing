package p1126yl;

import android.content.Context;
import com.chaoxing.mobile.rss.RssChannelInfo;
import com.chaoxing.mobile.rss.RssCollectionsInfo;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.task.InterfaceC26057a;
import com.fanzhou.task.MyAsyncTask;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import p1161zl.C41951d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: yl.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C41647c extends MyAsyncTask<RssChannelInfo, Void, Void> {

    /* renamed from: h */
    public Context f151154h;

    /* renamed from: i */
    public InterfaceC26057a f151155i;

    /* renamed from: j */
    public C41951d f151156j;

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: t */
    public void mo890t(InterfaceC26057a asyncTaskListener) {
        this.f151155i = asyncTaskListener;
    }

    public C41647c(Context context, C41951d collectionsDao) {
        this.f151154h = context;
        this.f151156j = collectionsDao;
    }

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: e */
    public /* bridge */ /* synthetic */ Void mo886e(RssChannelInfo[] params) {
        NBSRunnableInstrumentation.preRunMethod(this);
        Void voidM168641u = m168641u(params);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return voidM168641u;
    }

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: p */
    public void mo888p() {
        super.mo888p();
    }

    /* renamed from: u */
    public Void m168641u(RssChannelInfo... params) {
        NBSRunnableInstrumentation.preRunMethod(this);
        RssChannelInfo rssChannelInfo = params[0];
        if (rssChannelInfo == null) {
            NBSRunnableInstrumentation.sufRunMethod(this);
            return null;
        }
        if (this.f151156j != null) {
            RssCollectionsInfo rssCollectionsInfo = new RssCollectionsInfo();
            rssCollectionsInfo.setSiteId(rssChannelInfo.getUuid());
            rssCollectionsInfo.setSiteName(rssChannelInfo.getChannel());
            rssCollectionsInfo.setLogoUrl(rssChannelInfo.getLogoUrl());
            rssCollectionsInfo.setCover(rssChannelInfo.getImgUrl());
            rssCollectionsInfo.setCateId(rssChannelInfo.getCataId());
            rssCollectionsInfo.setCateName(rssChannelInfo.getCataName());
            rssCollectionsInfo.setLastUpdate(System.currentTimeMillis());
            rssCollectionsInfo.setReadOffline(0);
            rssCollectionsInfo.setResourceType(rssChannelInfo.getResourceType());
            if (rssChannelInfo.getResourceType() != 2 && rssChannelInfo.getResourceType() == 3) {
                rssCollectionsInfo.setCateName(rssChannelInfo.getCataName());
                rssCollectionsInfo.setCover(rssChannelInfo.getImgUrl());
            } else {
                rssCollectionsInfo.setCover(rssChannelInfo.getImgUrl());
            }
            if (rssChannelInfo.getResourceType() == 4) {
                rssCollectionsInfo.setAudioEpisode(rssChannelInfo.getEpisode());
            }
            rssCollectionsInfo.setOwner(AccountManager.m97946E().m97969F().getUid());
            rssCollectionsInfo.setUnitId(AccountManager.m97946E().m97969F().getFid());
            this.f151156j.m169883s(rssCollectionsInfo);
        }
        NBSRunnableInstrumentation.sufRunMethod(this);
        return null;
    }

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: v, reason: merged with bridge method [inline-methods] */
    public void mo887o(Void result) {
        super.mo887o(result);
        InterfaceC26057a interfaceC26057a = this.f151155i;
        if (interfaceC26057a != null) {
            interfaceC26057a.onPostExecute(result);
        }
        this.f151154h = null;
        this.f151155i = null;
    }
}
