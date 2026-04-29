package p1126yl;

import com.chaoxing.core.util.C6782k;
import com.fanzhou.document.RssFavoriteInfo;
import com.fanzhou.task.InterfaceC26057a;
import com.fanzhou.task.MyAsyncTask;
import com.fanzhou.util.C26107m;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import p1161zl.C41952e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: yl.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C41646b extends MyAsyncTask<RssFavoriteInfo, Void, Boolean> {

    /* renamed from: h */
    public InterfaceC26057a f151151h;

    /* renamed from: i */
    public C41952e f151152i;

    /* renamed from: j */
    public boolean f151153j;

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: t */
    public void mo890t(InterfaceC26057a asyncTaskListener) {
        this.f151151h = asyncTaskListener;
    }

    public C41646b(C41952e favoriteDao, boolean add) {
        this.f151152i = favoriteDao;
        this.f151153j = add;
    }

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: e */
    public /* bridge */ /* synthetic */ Boolean mo886e(RssFavoriteInfo[] params) {
        NBSRunnableInstrumentation.preRunMethod(this);
        Boolean boolM168639u = m168639u(params);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return boolM168639u;
    }

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: p */
    public void mo888p() {
        super.mo888p();
    }

    /* renamed from: u */
    public Boolean m168639u(RssFavoriteInfo... params) {
        NBSRunnableInstrumentation.preRunMethod(this);
        RssFavoriteInfo rssFavoriteInfo = params[0];
        if (rssFavoriteInfo == null) {
            Boolean bool = Boolean.FALSE;
            NBSRunnableInstrumentation.sufRunMethod(this);
            return bool;
        }
        if (this.f151152i != null) {
            if (this.f151153j && rssFavoriteInfo.getResourceType() == 13 && !C6782k.m24737l(rssFavoriteInfo.getCover())) {
                String strM106675h = C26107m.m106675h(rssFavoriteInfo.getCover());
                if (C6782k.m24737l(rssFavoriteInfo.getTitle()) && strM106675h.contains("<title>")) {
                    rssFavoriteInfo.setTitle(strM106675h.substring(strM106675h.indexOf("<title>") + 7, strM106675h.indexOf("</title>")));
                }
                int i11 = -1;
                if (strM106675h.contains("<p>")) {
                    int iIndexOf = strM106675h.indexOf("<p>");
                    int iLastIndexOf = strM106675h.lastIndexOf("</p>");
                    if (iIndexOf > -1 && iLastIndexOf > -1) {
                        rssFavoriteInfo.setArticle(strM106675h.substring(iIndexOf, iLastIndexOf + 4));
                    }
                    i11 = iIndexOf;
                }
                if (i11 > 0) {
                    String strSubstring = strM106675h.substring(0, i11);
                    if (strSubstring.contains("</div>")) {
                        String strSubstring2 = strSubstring.substring(0, strSubstring.lastIndexOf("</div>"));
                        rssFavoriteInfo.setPubData(strSubstring2.substring(strSubstring2.lastIndexOf(">") + 1).trim().replaceAll("&nbsp;", ""));
                    }
                }
            }
            if (this.f151153j) {
                Boolean boolValueOf = Boolean.valueOf(this.f151152i.m169902l(rssFavoriteInfo));
                NBSRunnableInstrumentation.sufRunMethod(this);
                return boolValueOf;
            }
            Boolean boolValueOf2 = Boolean.valueOf(this.f151152i.m169892a(rssFavoriteInfo.getNewsId()));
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
        InterfaceC26057a interfaceC26057a = this.f151151h;
        if (interfaceC26057a != null) {
            interfaceC26057a.onPostExecute(result);
        }
        this.f151151h = null;
    }
}
