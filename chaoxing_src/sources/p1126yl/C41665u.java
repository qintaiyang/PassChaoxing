package p1126yl;

import android.content.Context;
import bw.C3030c;
import com.chaoxing.android.log.AbstractC6346o;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.mobile.rss.RssCollectionsInfo;
import com.chaoxing.reader.note.C23762d;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.task.InterfaceC26057a;
import com.fanzhou.task.MyAsyncTask;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.io.File;
import java.io.IOException;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import p1161zl.C41950c;
import p1161zl.C41951d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: yl.u */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C41665u extends MyAsyncTask<Integer, RssCollectionsInfo, List<RssCollectionsInfo>> {

    /* renamed from: m */
    public static final String f151238m = "u";

    /* renamed from: h */
    public Context f151239h;

    /* renamed from: i */
    public C41951d f151240i;

    /* renamed from: j */
    public InterfaceC26057a f151241j;

    /* renamed from: k */
    public boolean f151242k = false;

    /* renamed from: l */
    public boolean f151243l = false;

    /* renamed from: C */
    public void m168800C(C41951d collectionsDao) {
        this.f151240i = collectionsDao;
    }

    /* renamed from: D */
    public void m168801D(boolean isDesc) {
        this.f151243l = isDesc;
    }

    /* renamed from: E */
    public void m168802E(boolean isShowFavorite) {
        this.f151242k = isShowFavorite;
    }

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: p */
    public void mo888p() {
        InterfaceC26057a interfaceC26057a = this.f151241j;
        if (interfaceC26057a != null) {
            interfaceC26057a.onPreExecute();
        }
    }

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: t */
    public void mo890t(InterfaceC26057a asyncTaskListener) {
        this.f151241j = asyncTaskListener;
    }

    /* renamed from: v */
    public void m168804v() throws IOException {
        if (C41950c.m169855i(this.f151239h)) {
            return;
        }
        List<RssCollectionsInfo> listM169871f = this.f151240i.m169871f();
        AbstractC6346o abstractC6346oM22919d = C6335d.m22919d();
        String str = f151238m;
        abstractC6346oM22919d.mo22909i(str, "backUpAllSiteCover start");
        if (listM169871f == null) {
            C6335d.m22919d().mo22909i(str, "backUpAllSiteCover failed, collections is null");
            return;
        }
        Iterator<RssCollectionsInfo> it = listM169871f.iterator();
        while (it.hasNext()) {
            m168797w(it.next());
        }
        C6335d.m22919d().mo22909i(f151238m, "backUpAllSiteCover finish");
        C41950c.m169862p(this.f151239h);
    }

    /* renamed from: z */
    public boolean m168807z() {
        return this.f151242k;
    }

    public C41665u(Context context) {
        this.f151239h = context;
    }

    /* renamed from: w */
    public static void m168797w(RssCollectionsInfo rssCollectionsInfo) throws IOException {
        String siteId = rssCollectionsInfo.getSiteId();
        if (siteId != null && !siteId.startsWith("fixed_site_id")) {
            File file = new File(C3030c.m4702k(siteId));
            if (!file.exists()) {
                String strM4696e = C3030c.m4696e(siteId);
                File file2 = new File(strM4696e);
                if (file2.exists()) {
                    C6335d.m22919d().mo22909i(f151238m, "back up site cover success! path from:" + strM4696e + ", to" + file.getAbsolutePath());
                    C23762d.m96128d(file2, file.getParentFile(), file.getName());
                    return;
                }
                C6335d.m22919d().mo22909i(f151238m, "back up site cover failed! cover from not exist! path from:" + strM4696e);
                return;
            }
            C6335d.m22919d().mo22909i(f151238m, "back up site cover failed! cover to exist! path to:" + file.getAbsolutePath());
            return;
        }
        C6335d.m22919d().mo22909i(f151238m, "fixed site or siteid null, do not backup");
    }

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: A, reason: merged with bridge method [inline-methods] */
    public void mo887o(List<RssCollectionsInfo> collections) {
        super.mo887o(collections);
        InterfaceC26057a interfaceC26057a = this.f151241j;
        if (interfaceC26057a != null) {
            interfaceC26057a.onPostExecute(collections);
        }
        this.f151239h = null;
        this.f151241j = null;
    }

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: B, reason: merged with bridge method [inline-methods] */
    public void mo889q(RssCollectionsInfo... values) {
        if (!m106460k()) {
            RssCollectionsInfo rssCollectionsInfo = values[0];
            InterfaceC26057a interfaceC26057a = this.f151241j;
            if (interfaceC26057a != null) {
                interfaceC26057a.onUpdateProgress(rssCollectionsInfo);
            }
        }
    }

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: e */
    public /* bridge */ /* synthetic */ List<RssCollectionsInfo> mo886e(Integer[] params) throws IOException {
        NBSRunnableInstrumentation.preRunMethod(this);
        List<RssCollectionsInfo> listM168805x = m168805x(params);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return listM168805x;
    }

    /* renamed from: u */
    public void m168803u(RssCollectionsInfo rssCollectionsInfo) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        new Date(jCurrentTimeMillis);
        rssCollectionsInfo.setLastUpdate(jCurrentTimeMillis);
        rssCollectionsInfo.setReadOffline(0);
        rssCollectionsInfo.setUnitId(AccountManager.m97946E().m97969F().getFid());
        rssCollectionsInfo.setOwner(AccountManager.m97946E().m97969F().getUid());
        this.f151240i.m169883s(rssCollectionsInfo);
    }

    /* renamed from: x */
    public List<RssCollectionsInfo> m168805x(Integer... params) throws IOException {
        List<RssCollectionsInfo> listM169874i;
        NBSRunnableInstrumentation.preRunMethod(this);
        if (params != null && params.length != 0) {
            int[] iArr = new int[params.length];
            for (int i11 = 0; i11 < params.length; i11++) {
                Integer num = params[i11];
                num.intValue();
                iArr[i11] = num.intValue();
            }
            if (AccountManager.m97946E().m98012c0()) {
                listM169874i = this.f151240i.m169879n(iArr, AccountManager.m97946E().m97969F().getFid(), this.f151243l);
            } else {
                listM169874i = this.f151240i.m169874i(iArr, AccountManager.m97946E().m97969F().getFid(), AccountManager.m97946E().m97969F().getUid(), this.f151243l);
            }
            if (listM169874i != null) {
                if (listM169874i.size() > 0) {
                    for (RssCollectionsInfo rssCollectionsInfo : listM169874i) {
                        if (m106460k()) {
                            break;
                        }
                        m106464s(rssCollectionsInfo);
                    }
                } else {
                    for (RssCollectionsInfo rssCollectionsInfo2 : listM169874i) {
                        m168803u(rssCollectionsInfo2);
                        m106464s(rssCollectionsInfo2);
                    }
                }
            }
            m168804v();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return listM169874i;
        }
        NBSRunnableInstrumentation.sufRunMethod(this);
        return null;
    }

    /* renamed from: y */
    public final boolean m168806y(List<RssCollectionsInfo> collections, String id2, String siteName) {
        for (RssCollectionsInfo rssCollectionsInfo : collections) {
            if (id2.equals(rssCollectionsInfo.getSiteId())) {
                if (siteName != null && !siteName.equals(rssCollectionsInfo.getSiteName())) {
                    rssCollectionsInfo.setSiteName(siteName);
                    this.f151240i.m169886v(rssCollectionsInfo, rssCollectionsInfo);
                    return true;
                }
                return true;
            }
        }
        return false;
    }
}
