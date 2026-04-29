package p1126yl;

import com.chaoxing.mobile.rss.RssNewsDetailInfo;
import com.fanzhou.document.RssFavoriteInfo;
import com.fanzhou.task.InterfaceC26057a;
import com.fanzhou.task.MyAsyncTask;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import p1161zl.C41952e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: yl.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C41645a extends MyAsyncTask<RssNewsDetailInfo, Void, Boolean> {

    /* renamed from: h */
    public InterfaceC26057a f151148h;

    /* renamed from: i */
    public C41952e f151149i;

    /* renamed from: j */
    public boolean f151150j;

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: t */
    public void mo890t(InterfaceC26057a asyncTaskListener) {
        this.f151148h = asyncTaskListener;
    }

    public C41645a(C41952e favoriteDao, boolean add) {
        this.f151149i = favoriteDao;
        this.f151150j = add;
    }

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: e */
    public /* bridge */ /* synthetic */ Boolean mo886e(RssNewsDetailInfo[] params) {
        NBSRunnableInstrumentation.preRunMethod(this);
        Boolean boolM168637u = m168637u(params);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return boolM168637u;
    }

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: p */
    public void mo888p() {
        super.mo888p();
    }

    /* renamed from: u */
    public Boolean m168637u(RssNewsDetailInfo... params) {
        NBSRunnableInstrumentation.preRunMethod(this);
        RssNewsDetailInfo rssNewsDetailInfo = params[0];
        if (rssNewsDetailInfo == null) {
            Boolean bool = Boolean.FALSE;
            NBSRunnableInstrumentation.sufRunMethod(this);
            return bool;
        }
        if (this.f151149i != null) {
            RssFavoriteInfo rssFavoriteInfoM168671j = C41651g.m168671j(rssNewsDetailInfo);
            if (this.f151150j) {
                Boolean boolValueOf = Boolean.valueOf(this.f151149i.m169902l(rssFavoriteInfoM168671j));
                NBSRunnableInstrumentation.sufRunMethod(this);
                return boolValueOf;
            }
            Boolean boolValueOf2 = Boolean.valueOf(this.f151149i.m169892a(rssFavoriteInfoM168671j.getNewsId()));
            NBSRunnableInstrumentation.sufRunMethod(this);
            return boolValueOf2;
        }
        Boolean bool2 = Boolean.FALSE;
        NBSRunnableInstrumentation.sufRunMethod(this);
        return bool2;
    }

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: v, reason: merged with bridge method [inline-methods] */
    public void mo887o(Boolean result) {
        super.mo887o(result);
        InterfaceC26057a interfaceC26057a = this.f151148h;
        if (interfaceC26057a != null) {
            interfaceC26057a.onPostExecute(result);
        }
        this.f151148h = null;
    }
}
