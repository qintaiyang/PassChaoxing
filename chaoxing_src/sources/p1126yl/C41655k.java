package p1126yl;

import com.chaoxing.mobile.rss.RssChannelItemInfo;
import com.chaoxing.mobile.rss.RssSiteInfo;
import com.fanzhou.task.InterfaceC26057a;
import com.fanzhou.task.MyAsyncTask;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.Iterator;
import java.util.List;
import p1161zl.C41954g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: yl.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C41655k extends MyAsyncTask<String, RssChannelItemInfo, Void> {

    /* renamed from: h */
    public InterfaceC26057a f151179h;

    /* renamed from: i */
    public C41954g f151180i;

    /* renamed from: j */
    public C41663s f151181j;

    /* renamed from: k */
    public int f151182k = 1;

    /* renamed from: l */
    public int f151183l = 20;

    /* renamed from: v */
    private boolean m168723v() {
        C41954g c41954g = this.f151180i;
        if (c41954g == null) {
            return false;
        }
        if (this.f151181j == null) {
            int iM169919f = c41954g.m169919f();
            int i11 = this.f151183l;
            int i12 = iM169919f % i11;
            int i13 = iM169919f / i11;
            if (i12 != 0) {
                i13++;
            }
            C41663s c41663s = new C41663s();
            this.f151181j = c41663s;
            c41663s.m168789j(i13);
            this.f151181j.m168785f(iM169919f);
        }
        List<RssSiteInfo> listM169920h = this.f151180i.m169920h(this.f151182k - 1, this.f151183l);
        if (listM169920h == null || listM169920h.size() <= 0) {
            return false;
        }
        Iterator<RssSiteInfo> it = listM169920h.iterator();
        while (it.hasNext()) {
            m106464s(C41651g.m168673l(it.next()));
        }
        return true;
    }

    /* renamed from: A */
    public void m168724A(int limit) {
        this.f151183l = limit;
    }

    /* renamed from: B */
    public void m168725B(int pageNo) {
        this.f151182k = pageNo;
    }

    /* renamed from: C */
    public void m168726C(C41954g siteDao) {
        this.f151180i = siteDao;
    }

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: p */
    public void mo888p() {
        InterfaceC26057a interfaceC26057a = this.f151179h;
        if (interfaceC26057a != null) {
            interfaceC26057a.onPreExecute();
        }
    }

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: t */
    public void mo890t(InterfaceC26057a asyncTaskListener) {
        this.f151179h = asyncTaskListener;
    }

    /* renamed from: w */
    public int m168728w() {
        return this.f151183l;
    }

    /* renamed from: x */
    public int m168729x() {
        return this.f151182k;
    }

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: e */
    public /* bridge */ /* synthetic */ Void mo886e(String[] params) {
        NBSRunnableInstrumentation.preRunMethod(this);
        Void voidM168727u = m168727u(params);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return voidM168727u;
    }

    /* renamed from: u */
    public Void m168727u(String... params) {
        NBSRunnableInstrumentation.preRunMethod(this);
        m168723v();
        NBSRunnableInstrumentation.sufRunMethod(this);
        return null;
    }

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: y, reason: merged with bridge method [inline-methods] */
    public void mo887o(Void result) {
        super.mo887o(result);
        InterfaceC26057a interfaceC26057a = this.f151179h;
        if (interfaceC26057a != null) {
            interfaceC26057a.onPostExecute(this.f151181j);
        }
        this.f151179h = null;
    }

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: z, reason: merged with bridge method [inline-methods] */
    public void mo889q(RssChannelItemInfo... values) {
        InterfaceC26057a interfaceC26057a;
        if (!m106460k() && (interfaceC26057a = this.f151179h) != null) {
            interfaceC26057a.onUpdateProgress(values[0]);
        }
    }
}
