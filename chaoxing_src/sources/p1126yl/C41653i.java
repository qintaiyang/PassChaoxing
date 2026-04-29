package p1126yl;

import android.content.Context;
import com.chaoxing.mobile.rss.RssChannelItemInfo;
import com.fanzhou.document.RssFavoriteInfo;
import com.fanzhou.task.InterfaceC26057a;
import com.fanzhou.task.MyAsyncTask;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.Iterator;
import p1161zl.C41952e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: yl.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C41653i extends MyAsyncTask<String, RssChannelItemInfo, Void> {

    /* renamed from: h */
    public C41952e f151174h;

    /* renamed from: i */
    public C41663s f151175i;

    /* renamed from: j */
    public InterfaceC26057a f151176j;

    /* renamed from: k */
    public int f151177k = 20;

    /* renamed from: l */
    public int f151178l = 1;

    /* renamed from: v */
    private void m168685v() {
        if (this.f151174h == null) {
            return;
        }
        this.f151175i = new C41663s();
        int iM169897f = this.f151174h.m169897f();
        int i11 = this.f151177k;
        int i12 = iM169897f % i11;
        int i13 = iM169897f / i11;
        if (i12 != 0) {
            i13++;
        }
        this.f151175i.m168785f(iM169897f);
        this.f151175i.m168789j(i13);
        Iterator<RssFavoriteInfo> it = this.f151174h.m169896e().iterator();
        while (it.hasNext()) {
            m106464s(C41651g.m168669h(it.next()));
        }
    }

    /* renamed from: A */
    public void m168686A(C41952e favoriteDao) {
        this.f151174h = favoriteDao;
    }

    /* renamed from: B */
    public void m168687B(int limit) {
        this.f151177k = limit;
    }

    /* renamed from: C */
    public void m168688C(int pageNo) {
        this.f151178l = pageNo;
    }

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: p */
    public void mo888p() {
        InterfaceC26057a interfaceC26057a = this.f151176j;
        if (interfaceC26057a != null) {
            interfaceC26057a.onPreExecute();
        }
    }

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: t */
    public void mo890t(InterfaceC26057a asyncTaskListener) {
        this.f151176j = asyncTaskListener;
    }

    /* renamed from: w */
    public int m168690w() {
        return this.f151177k;
    }

    /* renamed from: x */
    public int m168691x() {
        return this.f151178l;
    }

    public C41653i(Context context) {
    }

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: e */
    public /* bridge */ /* synthetic */ Void mo886e(String[] params) {
        NBSRunnableInstrumentation.preRunMethod(this);
        Void voidM168689u = m168689u(params);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return voidM168689u;
    }

    /* renamed from: u */
    public Void m168689u(String... params) {
        NBSRunnableInstrumentation.preRunMethod(this);
        m168685v();
        NBSRunnableInstrumentation.sufRunMethod(this);
        return null;
    }

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: y, reason: merged with bridge method [inline-methods] */
    public void mo887o(Void result) {
        super.mo887o(result);
        InterfaceC26057a interfaceC26057a = this.f151176j;
        if (interfaceC26057a != null) {
            interfaceC26057a.onPostExecute(this.f151175i);
        }
        this.f151176j = null;
    }

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: z, reason: merged with bridge method [inline-methods] */
    public void mo889q(RssChannelItemInfo... values) {
        InterfaceC26057a interfaceC26057a;
        if (!m106460k() && (interfaceC26057a = this.f151176j) != null) {
            interfaceC26057a.onUpdateProgress(values[0]);
        }
    }
}
