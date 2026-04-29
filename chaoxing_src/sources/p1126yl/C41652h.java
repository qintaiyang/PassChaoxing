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
/* renamed from: yl.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C41652h extends MyAsyncTask<String, RssChannelItemInfo, Void> {

    /* renamed from: h */
    public InterfaceC26057a f151169h;

    /* renamed from: i */
    public C41952e f151170i;

    /* renamed from: j */
    public C41663s f151171j;

    /* renamed from: k */
    public int f151172k = 1;

    /* renamed from: l */
    public int f151173l = 20;

    /* renamed from: A */
    public void m168676A(C41952e favoriteDao) {
        this.f151170i = favoriteDao;
    }

    /* renamed from: B */
    public void m168677B(int limit) {
        this.f151173l = limit;
    }

    /* renamed from: C */
    public void m168678C(int pageNo) {
        this.f151172k = pageNo;
    }

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: p */
    public void mo888p() {
        InterfaceC26057a interfaceC26057a = this.f151169h;
        if (interfaceC26057a != null) {
            interfaceC26057a.onPreExecute();
        }
    }

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: t */
    public void mo890t(InterfaceC26057a asyncTaskListener) {
        this.f151169h = asyncTaskListener;
    }

    /* renamed from: v */
    public final void m168680v() {
        if (this.f151170i == null) {
            return;
        }
        this.f151171j = new C41663s();
        int iM169897f = this.f151170i.m169897f();
        int i11 = this.f151173l;
        int i12 = iM169897f % i11;
        int i13 = iM169897f / i11;
        if (i12 != 0) {
            i13++;
        }
        this.f151171j.m168785f(iM169897f);
        this.f151171j.m168789j(i13);
        Iterator<RssFavoriteInfo> it = this.f151170i.m169896e().iterator();
        while (it.hasNext()) {
            m106464s(C41651g.m168669h(it.next()));
        }
    }

    /* renamed from: w */
    public int m168681w() {
        return this.f151173l;
    }

    /* renamed from: x */
    public int m168682x() {
        return this.f151172k;
    }

    public C41652h(Context context) {
    }

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: e */
    public /* bridge */ /* synthetic */ Void mo886e(String[] params) {
        NBSRunnableInstrumentation.preRunMethod(this);
        Void voidM168679u = m168679u(params);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return voidM168679u;
    }

    /* renamed from: u */
    public Void m168679u(String... params) {
        NBSRunnableInstrumentation.preRunMethod(this);
        m168680v();
        NBSRunnableInstrumentation.sufRunMethod(this);
        return null;
    }

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: y, reason: merged with bridge method [inline-methods] */
    public void mo887o(Void result) {
        super.mo887o(result);
        InterfaceC26057a interfaceC26057a = this.f151169h;
        if (interfaceC26057a != null) {
            interfaceC26057a.onPostExecute(this.f151171j);
        }
    }

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: z, reason: merged with bridge method [inline-methods] */
    public void mo889q(RssChannelItemInfo... values) {
        InterfaceC26057a interfaceC26057a;
        if (!m106460k() && (interfaceC26057a = this.f151169h) != null) {
            interfaceC26057a.onUpdateProgress(values[0]);
        }
    }
}
