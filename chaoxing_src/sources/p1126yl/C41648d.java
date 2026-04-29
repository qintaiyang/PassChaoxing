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
/* renamed from: yl.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C41648d extends MyAsyncTask<String, RssChannelItemInfo, Void> {

    /* renamed from: h */
    public InterfaceC26057a f151157h;

    /* renamed from: i */
    public C41954g f151158i;

    /* renamed from: j */
    public C41663s f151159j;

    /* renamed from: k */
    public int f151160k = 1;

    /* renamed from: l */
    public int f151161l = 20;

    /* renamed from: A */
    public void m168643A(int limit) {
        this.f151161l = limit;
    }

    /* renamed from: B */
    public void m168644B(int pageNo) {
        this.f151160k = pageNo;
    }

    /* renamed from: C */
    public void m168645C(C41954g siteDao) {
        this.f151158i = siteDao;
    }

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: p */
    public void mo888p() {
        InterfaceC26057a interfaceC26057a = this.f151157h;
        if (interfaceC26057a != null) {
            interfaceC26057a.onPreExecute();
        }
    }

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: t */
    public void mo890t(InterfaceC26057a asyncTaskListener) {
        this.f151157h = asyncTaskListener;
    }

    /* renamed from: v */
    public final boolean m168647v() {
        C41954g c41954g = this.f151158i;
        if (c41954g == null) {
            return false;
        }
        if (this.f151159j == null) {
            int iM169919f = c41954g.m169919f();
            int i11 = this.f151161l;
            int i12 = iM169919f % i11;
            int i13 = iM169919f / i11;
            if (i12 != 0) {
                i13++;
            }
            C41663s c41663s = new C41663s();
            this.f151159j = c41663s;
            c41663s.m168789j(i13);
            this.f151159j.m168785f(iM169919f);
        }
        List<RssSiteInfo> listM169920h = this.f151158i.m169920h(this.f151160k - 1, this.f151161l);
        if (listM169920h == null || listM169920h.size() <= 0) {
            return false;
        }
        Iterator<RssSiteInfo> it = listM169920h.iterator();
        while (it.hasNext()) {
            m106464s(C41651g.m168673l(it.next()));
        }
        return true;
    }

    /* renamed from: w */
    public int m168648w() {
        return this.f151161l;
    }

    /* renamed from: x */
    public int m168649x() {
        return this.f151160k;
    }

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: e */
    public /* bridge */ /* synthetic */ Void mo886e(String[] params) {
        NBSRunnableInstrumentation.preRunMethod(this);
        Void voidM168646u = m168646u(params);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return voidM168646u;
    }

    /* renamed from: u */
    public Void m168646u(String... params) {
        NBSRunnableInstrumentation.preRunMethod(this);
        m168647v();
        NBSRunnableInstrumentation.sufRunMethod(this);
        return null;
    }

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: y, reason: merged with bridge method [inline-methods] */
    public void mo887o(Void result) {
        super.mo887o(result);
        InterfaceC26057a interfaceC26057a = this.f151157h;
        if (interfaceC26057a != null) {
            interfaceC26057a.onPostExecute(this.f151159j);
        }
        this.f151157h = null;
    }

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: z, reason: merged with bridge method [inline-methods] */
    public void mo889q(RssChannelItemInfo... values) {
        InterfaceC26057a interfaceC26057a;
        if (!m106460k() && (interfaceC26057a = this.f151157h) != null) {
            interfaceC26057a.onUpdateProgress(values[0]);
        }
    }
}
